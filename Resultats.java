import java.io.File;
import java.util.Arrays;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/**
 * Affiche, pour chaque classe de test du dernier "mvn test", les tests reussis et echoues.
 *
 * Usage (depuis le dossier du projet, apres mvn test) :
 *   java Resultats.java                      -> toutes les classes de test
 *   java Resultats.java BinarySearchTreeTest -> seulement les classes dont le nom contient ce texte
 */
public class Resultats {

    public static void main(String[] args) throws Exception {
        String filtre = args.length > 0 ? args[0] : "";
        File dossier = new File("target/surefire-reports");
        File[] rapports = dossier.listFiles((d, nom) -> nom.startsWith("TEST-") && nom.endsWith(".xml"));
        if (rapports == null || rapports.length == 0) {
            System.out.println("Aucun rapport dans " + dossier + " : lancez d'abord mvn test");
            return;
        }
        Arrays.sort(rapports);
        int totalReussis = 0, totalEchoues = 0, classes = 0;
        for (File rapport : rapports) {
            Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(rapport);
            NodeList tests = doc.getElementsByTagName("testcase");
            if (tests.getLength() == 0) {
                continue;
            }
            // Nom de la classe de test : attribut classname du premier testcase (sans le package)
            String complet = ((Element) tests.item(0)).getAttribute("classname");
            String classe = complet.substring(complet.lastIndexOf('.') + 1);
            if (!classe.contains(filtre)) {
                continue;
            }
            classes++;
            System.out.println("=== " + classe + " ===");
            int reussis = 0, echoues = 0;
            for (int i = 0; i < tests.getLength(); i++) {
                Element test = (Element) tests.item(i);
                String nom = test.getAttribute("name");
                Element probleme = premier(test, "failure");
                if (probleme == null) {
                    probleme = premier(test, "error");
                }
                if (premier(test, "skipped") != null) {
                    System.out.println("  IGNORE  " + nom);
                } else if (probleme == null) {
                    System.out.println("  REUSSI  " + nom);
                    reussis++;
                } else {
                    System.out.println("  ECHEC   " + nom + "  ->  " + probleme.getAttribute("message"));
                    echoues++;
                }
            }
            System.out.println("  --> " + classe + " : " + reussis + " reussi(s), " + echoues + " echoue(s)");
            System.out.println();
            totalReussis += reussis;
            totalEchoues += echoues;
        }
        if (classes == 0) {
            System.out.println("Aucune classe de test ne correspond a \"" + filtre + "\"");
            return;
        }
        System.out.println("TOTAL : " + totalReussis + " reussi(s), " + totalEchoues + " echoue(s)");
    }

    private static Element premier(Element parent, String balise) {
        NodeList liste = parent.getElementsByTagName(balise);
        return liste.getLength() == 0 ? null : (Element) liste.item(0);
    }
}
