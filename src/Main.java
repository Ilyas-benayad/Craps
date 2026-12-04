/*On vous demande de réaliser un programme permettant à un utilisateur de jouer à une version
simplifée du jeu de Craps.
Pour ce faire, vous ne pouvez utiliser que la matière vue au cours jusqu’aux boucles. En particulier,
vous ne pouvez pas utiliser de fonctions. Pour cette raison, votre programme ressemblera à une
« Grande boule de boue ».
On joue au Craps à l'aide de deux dés. Chaque fois qu'on lance les dés, on prend la somme des deux
        chiffres affichés, un entier de 2 à 12. Au premier tour, le joueur gagne immédiatement s'il fait 7 ou
        11 et perd immédiatement s'il fait 2, 3 ou 12. S'il fait un autre nombre, ce nombre devient son but et
il peut alors relancer les dés jusqu'à ce qu'il gagne la partie en reproduisant son but ou qu'il perde en
faisant 7.
Pour pimenter le jeu, le joueur mise des jetons avant de commencer une partie, sa mise allant de 1
au nombre de jetons qu'il possède. S'il gagne, il double sa mise, sinon, sa mise est perdue. Votre
programme doit permettre à l'utilisateur de jouer, de façon répétée, plusieurs parties en suivant. Le
jeu s'arrête, soit quand le joueur le décide en misant 0, soit quand ses jetons sont épuisés. Nous
supposons qu'il commence avec 10 jetons.
Pour mieux comprendre, voir les exemples d'exécution du jeu à la page suivante.
Pour ce problème, vous aurez besoin de générer des nombres pseudo-aléatoires. Voici un exemple.
Il affiche 10 nombres pseudo-aléatoires de 1 à 6 */

//Lancer de 7 ou 11 au premier tour = victoire
//lancer 2,3,12 au premier tour = défaite
// si autre, le nombre devient le but
// relance jusqu'a la victoire
// 7 = défaite
//0 fin du jeu ou plus de jetons
//mise de jetons avant chaque lancé de dé
//victoire=double la mise


void main() {
    Scanner s = new Scanner(System.in);
    Random generateur = new Random();
    for (int i = 0; i < 10; ++i){
        System.out.print(generateur.nextInt(6) + 1 + " ");
        System.out.println();
    }
    int nombreJetons = 10;
    int mise;
    int D1;
    int D2;
    int totalD;
    System.out.println("===============================");
    System.out.println("Bienvenue dans le jeux de craps");
    System.out.println("===============================");
    System.out.println("vous avez "+nombreJetons+" jetons");


        System.out.print("combien voulez vous miser (0 pour arreter) : ");
        mise = s.nextInt();
        if (mise==0)
            System.out.println("A Bientot");
        else {
            nombreJetons -= mise;
            D1 = generateur.nextInt(7);
            D2 = generateur.nextInt(7);
            totalD = D1 + D2;
            System.out.println("vous avez lancé " + D1 + " et " + D2 + " la somme est " + totalD);
            if (totalD == 7 || totalD == 11) {
                mise *= 2;
                nombreJetons = mise;
                System.out.println("gagné");
            }
            else
                System.out.println("Perdu");
        }
        while (mise!=0 || nombreJetons>0){
            System.out.println("Vous avez "+nombreJetons+" jetons");
            System.out.print("combien de jetons voulez vous miser (0 pour arreter):");
            mise = s.nextInt();
        }
    }


//moult correction a faire
// je commenterai mes lignes plus tard



