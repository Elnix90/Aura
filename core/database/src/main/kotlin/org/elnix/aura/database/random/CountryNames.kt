package org.elnix.aura.database.random

import org.elnix.aura.enumsui.onboarding.Country

public data class CountryNames(
    public val maleFirstNames: List<String>,
    public val femaleFirstNames: List<String>,
    public val surnames: List<String>,
) {
    public val firstNames: List<String> = maleFirstNames + femaleFirstNames
}

public fun countryNames(country: Country): CountryNames = when (country) {
    Country.France -> frenchNames

    Country.Germany, Country.Austria, Country.Switzerland -> germanNames

    Country.Spain, Country.Mexico, Country.Argentina -> spanishNames

    Country.Portugal, Country.Brazil -> portugueseNames

    Country.Italy -> italianNames

    Country.Netherlands, Country.Belgium -> dutchNames

    Country.Sweden, Country.Norway, Country.Denmark, Country.Finland -> nordicNames

    Country.Poland -> polishNames

    Country.CzechRepublic -> czechNames

    Country.Greece -> greekNames

    Country.Turkey -> turkishNames

    Country.Ukraine -> ukrainianNames

    Country.Israel -> hebrewNames

    Country.India -> indianNames

    Country.Japan -> japaneseNames

    Country.SouthKorea -> koreanNames

    Country.China -> chineseNames

    Country.Singapore -> singaporeNames

    Country.Egypt, Country.SaudiArabia, Country.UnitedArabEmirates -> arabicNames

    Country.Nigeria -> nigerianNames

    Country.SouthAfrica -> southAfricanNames

    Country.UnitedStates,
    Country.Canada,
    Country.UnitedKingdom,
    Country.Ireland,
    Country.Australia,
    Country.NewZealand,
    -> englishNames
}

private val englishNames = CountryNames(
    maleFirstNames = listOf(
        "James", "Robert", "John", "Michael", "David", "William", "Richard", "Joseph", "Thomas", "Charles",
        "Daniel", "Matthew", "Andrew", "Joshua", "Ethan", "Oliver", "Liam", "Noah", "Lucas", "Jack",
    ),
    femaleFirstNames = listOf(
        "Mary", "Patricia", "Jennifer", "Linda", "Elizabeth", "Barbara", "Susan", "Jessica", "Sarah", "Karen",
        "Emily", "Emma", "Olivia", "Ava", "Sophia", "Chloe", "Mia", "Charlotte", "Amelia", "Grace",
    ),
    surnames = listOf(
        "Smith", "Johnson", "Williams", "Brown", "Jones", "Garcia", "Miller", "Davis", "Wilson", "Anderson",
        "Thomas", "Taylor", "Moore", "Jackson", "Martin", "White", "Harris", "Clark", "Lewis", "Walker",
    ),
)

private val frenchNames = CountryNames(
    maleFirstNames = listOf(
        "Lucas", "Louis", "Hugo", "Gabriel", "Nathan", "Théo", "Arthur", "Jules", "Léo", "Adam",
        "Raphaël", "Paul", "Maxime", "Antoine", "Baptiste", "Clément", "Mathis", "Enzo", "Noé", "Victor",
        "Ethan", "Tom", "Sacha", "Eliott", "Noah", "Timéo", "Maël", "Gaspard", "Marius", "Augustin",
        "Côme", "Basile", "Aloïs", "Achille", "Léon", "Marcel", "Lucien", "Félix", "Simon", "Martin",
        "Thomas", "Pierre", "Jean", "Jacques", "Michel", "Philippe", "Alain", "Bernard", "André", "Claude",
        "Daniel", "Éric", "François", "Gérard", "Gilles", "Grégoire", "Guillaume", "Henri", "Julien", "Laurent",
        "Marc", "Nicolas", "Olivier", "Patrick", "Rémi", "René", "Roger", "Romain", "Sébastien", "Stéphane",
        "Sylvain", "Vincent", "Xavier", "Yann", "Yves", "Charles", "Benoît", "Bruno", "Cédric", "Christophe",
        "Damien", "Denis", "Didier", "Dominique", "Emmanuel", "Étienne", "Fabien", "Florent", "Francis", "Frédéric",
        "Gautier", "Geoffroy", "Georges", "Hervé", "Hubert", "Igor", "Joël", "Jonathan", "Joris", "Kevin",
        "Loïc", "Ludovic", "Mathieu", "Matthias", "Maurice", "Maxence", "Morgan", "Gaël", "Gauthier", "Corentin",
        "Quentin", "Thibault", "Thibaut", "Valentin", "Alexis", "Anthony", "Arnaud", "Aurélien", "Bastien", "Benjamin",
        "Boris", "Brice", "Cyril", "David", "Dimitri", "Eddy", "Evan", "Fabrice", "Florian", "Franck",
        "Gaétan", "Gilbert", "Ismaël", "Jérémy", "Jocelyn", "Jordan", "Josué", "Killian", "Kylian", "Landry",
        "Léandre", "Léonard", "Lilian", "Lorenzo", "Lou", "Lubin", "Luc", "Malo", "Manuel", "Marvin",
        "Matéo", "Mathéo", "Matteo", "Mickaël", "Milan", "Moïse", "Naël", "Nathanaël", "Nino", "Noa",
        "Nolan", "Octave", "Paolo", "Régis", "Robin", "Rodrigue", "Roland", "Samuel", "Serge", "Séverin",
        "Stanislas", "Swann", "Tao", "Térence", "Thibaud", "Thierry", "Titouan", "Ulysse", "Vadim", "Virgile",
        "Wassim", "William", "Yanis", "Yoann", "Yohan", "Younes", "Yvan", "Zacharie", "Abel", "Adrien",
        "Albert", "Alexandre", "Alfred", "Alphonse", "Amaury", "Anatole", "Armand", "Arsène", "Aubin", "Aurèle",
    ),
    femaleFirstNames = listOf(
        "Emma", "Léa", "Chloé", "Manon", "Camille", "Sarah", "Louise", "Jade", "Alice", "Lina",
        "Juliette", "Zoé", "Clara", "Inès", "Eva", "Anaïs", "Margaux", "Élise", "Mathilde", "Charlotte",
        "Ambre", "Rose", "Anna", "Mia", "Mila", "Lucie", "Nina", "Lola", "Romane", "Océane",
        "Pauline", "Justine", "Marion", "Laurine", "Maëlle", "Maëlys", "Elsa", "Éloïse", "Alix", "Agathe",
        "Apolline", "Aurore", "Axelle", "Bérénice", "Blanche", "Capucine", "Caroline", "Cassandre", "Célia", "Céline",
        "Clémence", "Coline", "Constance", "Coralie", "Daphné", "Delphine", "Diane", "Éléonore", "Élisa", "Élodie",
        "Émilie", "Emeline", "Émeline", "Estelle", "Eulalie", "Fanny", "Faustine", "Flavie", "Fleur", "Gabrielle",
        "Gaëlle", "Garance", "Geneviève", "Georgette", "Gisèle", "Hélène", "Hortense", "Ida", "Ilona", "Iris",
        "Isabelle", "Jacqueline", "Jeanne", "Jocelyne", "Joëlle", "Joséphine", "Judith", "Julie", "Karine", "Katia",
        "Laëtitia", "Laure", "Laurence", "Léonie", "Lise", "Lisette", "Lorène", "Lorie", "Lucille", "Ludivine",
        "Maëva", "Magali", "Maïa", "Maïwenn", "Malika", "Margot", "Marie", "Marlène", "Marthe", "Maryse",
        "Maurine", "Mélanie", "Mélissa", "Meriem", "Micheline", "Mireille", "Morgane", "Muriel", "Myriam", "Nadège",
        "Nadia", "Naomi", "Nathalie", "Nell", "Noémie", "Nolwenn", "Odette", "Olivia", "Ophélie", "Oriane",
        "Ornella", "Perrine", "Philippine", "Rachel", "Raphaëlle", "Rebecca", "Régine", "Réjane", "Renée", "Rosalie",
        "Roxane", "Sabine", "Salomé", "Samantha", "Sandrine", "Séverine", "Sidonie", "Simone", "Solène", "Soline",
        "Tessa", "Thaïs", "Thérèse", "Tiffany", "Valentine", "Valérie", "Vanina", "Véronique", "Victoire", "Violette",
        "Virginie", "Viviane", "Yasmine", "Yvette", "Yvonne", "Zélie", "Amélie", "Ana", "Angèle", "Anouk",
        "Ariane", "Aude", "Bénédicte", "Blandine", "Brigitte", "Cécile", "Chantal", "Christelle", "Christine", "Colette",
        "Danielle", "Denise", "Dorothée", "Édith", "Elora", "Enora", "Eugénie", "Fiona", "Florence", "Françoise",
        "Frédérique", "Ghislaine", "Gwenaëlle", "Gwladys", "Harmonie", "Héloïse", "Imane", "Jessie", "Johanna", "Julia",
    ),
    surnames = listOf(
        "Martin", "Bernard", "Dubois", "Thomas", "Robert", "Richard", "Petit", "Durand", "Leroy", "Moreau",
        "Simon", "Laurent", "Lefebvre", "Michel", "Fournier", "Girard", "Bonnet", "Dupont", "Lambert", "Fontaine",
        "Rousseau", "Vincent", "Muller", "Lefèvre", "Faure", "André", "Mercier", "Blanc", "Guérin", "Boyer",
        "Garnier", "Chevalier", "François", "Legrand", "Gauthier", "Garcia", "Perrin", "Robin", "Clément", "Morin",
        "Nicolas", "Henry", "Roussel", "Mathieu", "Gautier", "Masson", "Marchand", "Duval", "Denis", "Dumont",
        "Marie", "Lemaire", "Noël", "Meyer", "Dufour", "Blanchard", "Meunier", "Brunet", "Schmitt", "Leroux",
        "Colin", "Fernandez", "Pierre", "Renard", "Arnaud", "Rolland", "Caron", "Aubert", "Giraud", "Leclerc",
        "Vidal", "Bourgeois", "Renaud", "Lemoine", "Picard", "Gaillard", "Philippe", "Leclercq", "Lacroix", "Fabre",
        "Léger", "Bouvier", "Morel", "Hernandez", "Martinez", "Berger", "Joly", "Rivière", "Louis", "Barre",
        "Leblanc", "Roux", "Poirier", "Marty", "Chevallier", "Roche", "Benoît", "Boulanger", "Charpentier", "Moulin",
    ),
)

private val germanNames = CountryNames(
    maleFirstNames = listOf(
        "Lukas", "Leon", "Finn", "Jonas", "Felix", "Maximilian", "Paul", "Elias", "Noah", "Ben",
        "Luca", "David", "Jan", "Moritz", "Tim", "Niklas", "Julian", "Fabian", "Simon", "Tobias",
    ),
    femaleFirstNames = listOf(
        "Mia", "Emma", "Hannah", "Lena", "Lea", "Anna", "Sophie", "Marie", "Laura", "Julia",
        "Lisa", "Clara", "Johanna", "Leonie", "Lina", "Amelie", "Emilia", "Nele", "Paula", "Ida",
    ),
    surnames = listOf(
        "Müller", "Schmidt", "Schneider", "Fischer", "Weber", "Meyer", "Wagner", "Becker", "Schulz", "Hoffmann",
        "Koch", "Bauer", "Richter", "Klein", "Wolf", "Schröder", "Neumann", "Schwarz", "Zimmermann", "Braun",
    ),
)

private val spanishNames = CountryNames(
    maleFirstNames = listOf(
        "Alejandro", "Daniel", "Pablo", "Javier", "Sergio", "Carlos", "Diego", "Mateo", "Lucas", "Martín",
        "Santiago", "Juan", "Miguel", "Andrés", "Álvaro", "Adrián", "Hugo", "Ignacio", "Raúl", "Fernando",
    ),
    femaleFirstNames = listOf(
        "Lucía", "María", "Sofía", "Paula", "Marta", "Laura", "Carmen", "Elena", "Valentina", "Camila",
        "Isabella", "Ana", "Clara", "Julia", "Alba", "Irene", "Natalia", "Patricia", "Sara", "Andrea",
    ),
    surnames = listOf(
        "García", "Rodríguez", "González", "Fernández", "López", "Martínez", "Sánchez", "Pérez", "Gómez", "Martín",
        "Jiménez", "Ruiz", "Hernández", "Díaz", "Moreno", "Álvarez", "Romero", "Alonso", "Gutiérrez", "Navarro",
    ),
)

private val portugueseNames = CountryNames(
    maleFirstNames = listOf(
        "João", "Miguel", "Pedro", "Lucas", "Gabriel", "Rafael", "Tiago", "Duarte", "Gonçalo", "André",
        "Bruno", "Ricardo", "Filipe", "Gustavo", "Henrique", "Diogo", "Nuno", "Vasco", "Francisco", "Salvador",
    ),
    femaleFirstNames = listOf(
        "Maria", "Beatriz", "Ana", "Sofia", "Inês", "Leonor", "Mariana", "Clara", "Matilde", "Lara",
        "Carolina", "Joana", "Rita", "Gabriela", "Alice", "Helena", "Diana", "Catarina", "Raquel", "Mafalda",
    ),
    surnames = listOf(
        "Silva", "Santos", "Ferreira", "Pereira", "Oliveira", "Costa", "Rodrigues", "Martins", "Jesus", "Sousa",
        "Fernandes", "Gonçalves", "Gomes", "Lopes", "Marques", "Almeida", "Ribeiro", "Pinto", "Carvalho", "Teixeira",
    ),
)

private val italianNames = CountryNames(
    maleFirstNames = listOf(
        "Leonardo", "Francesco", "Alessandro", "Lorenzo", "Mattia", "Andrea", "Gabriele", "Riccardo", "Tommaso", "Edoardo",
        "Matteo", "Giuseppe", "Marco", "Luca", "Davide", "Simone", "Federico", "Pietro", "Antonio", "Daniele",
    ),
    femaleFirstNames = listOf(
        "Sofia", "Giulia", "Aurora", "Alice", "Ginevra", "Emma", "Giorgia", "Greta", "Beatrice", "Anna",
        "Chiara", "Martina", "Elena", "Francesca", "Sara", "Vittoria", "Matilde", "Camilla", "Elisa", "Ilaria",
    ),
    surnames = listOf(
        "Rossi", "Russo", "Ferrari", "Esposito", "Bianchi", "Romano", "Colombo", "Ricci", "Marino", "Greco",
        "Bruno", "Gallo", "Conti", "De Luca", "Costa", "Giordano", "Mancini", "Rizzo", "Lombardi", "Moretti",
    ),
)

private val dutchNames = CountryNames(
    maleFirstNames = listOf(
        "Daan", "Sem", "Lucas", "Finn", "Bram", "Jesse", "Sven", "Thijs", "Ruben", "Thomas",
        "Niels", "Stijn", "Wout", "Lars", "Milan", "Jan", "Pieter", "Willem", "Joost", "Koen",
    ),
    femaleFirstNames = listOf(
        "Emma", "Julia", "Sophie", "Lotte", "Lieke", "Anna", "Eva", "Fleur", "Sanne", "Femke",
        "Noor", "Elise", "Maud", "Lise", "Roos", "Ella", "Nina", "Anouk", "Iris", "Saar",
    ),
    surnames = listOf(
        "De Jong", "Jansen", "De Vries", "Van den Berg", "Van Dijk", "Bakker", "Janssen", "Visser", "Smit", "Meijer",
        "De Boer", "Mulder", "De Groot", "Bos", "Vos", "Peters", "Hendriks", "Van Leeuwen", "Dekker", "Brouwer",
    ),
)

private val nordicNames = CountryNames(
    maleFirstNames = listOf(
        "William", "Oscar", "Liam", "Noah", "Hugo", "Lucas", "Elias", "Adam", "Axel", "Emil",
        "Erik", "Jonas", "Kasper", "Mikkel", "Antti", "Lauri", "Sander", "Henrik", "Olav", "Mads",
    ),
    femaleFirstNames = listOf(
        "Alice", "Maja", "Elsa", "Astrid", "Freja", "Clara", "Ella", "Wilma", "Ingrid", "Nora",
        "Sara", "Sofie", "Aino", "Emilia", "Helmi", "Mette", "Ida", "Elin", "Signe", "Thea",
    ),
    surnames = listOf(
        "Andersson", "Johansson", "Karlsson", "Nilsson", "Eriksson", "Larsson", "Olsen", "Hansen", "Johansen", "Nielsen",
        "Jensen", "Sørensen", "Virtanen", "Korhonen", "Mäkinen", "Lindholm", "Berg", "Dahl", "Strand", "Holm",
    ),
)

private val polishNames = CountryNames(
    maleFirstNames = listOf(
        "Jakub", "Jan", "Antoni", "Szymon", "Franciszek", "Filip", "Mikołaj", "Wojciech", "Kacper", "Piotr",
        "Paweł", "Tomasz", "Michał", "Adam", "Marcin", "Łukasz", "Mateusz", "Bartosz", "Krzysztof", "Rafał",
    ),
    femaleFirstNames = listOf(
        "Zofia", "Julia", "Zuzanna", "Hanna", "Maja", "Amelia", "Alicja", "Aleksandra", "Natalia", "Magdalena",
        "Karolina", "Agnieszka", "Anna", "Katarzyna", "Oliwia", "Wiktoria", "Emilia", "Lena", "Pola", "Maria",
    ),
    surnames = listOf(
        "Nowak", "Kowalski", "Wiśniewski", "Wójcik", "Kowalczyk", "Kamiński", "Zieliński", "Szymański", "Woźniak", "Dąbrowski",
        "Kozłowski", "Jankowski", "Mazur", "Wojciechowski", "Kwiatkowski", "Krawczyk", "Piotrowski", "Grabowski", "Nowicki", "Pawłowski",
    ),
)

private val czechNames = CountryNames(
    maleFirstNames = listOf(
        "Jakub", "Jan", "Tomáš", "Adam", "Matyáš", "Vojtěch", "Ondřej", "Lukáš", "Marek", "Filip",
        "Petr", "Martin", "David", "Michal", "Daniel", "Pavel", "Josef", "Radek", "Karel", "Šimon",
    ),
    femaleFirstNames = listOf(
        "Eliška", "Anna", "Tereza", "Adéla", "Natálie", "Karolína", "Kristýna", "Lucie", "Veronika", "Barbora",
        "Klára", "Petra", "Jana", "Markéta", "Aneta", "Nikola", "Michaela", "Simona", "Šárka", "Vendula",
    ),
    surnames = listOf(
        "Novák", "Svoboda", "Novotný", "Dvořák", "Černý", "Procházka", "Kučera", "Veselý", "Horák", "Němec",
        "Marek", "Pospíšil", "Pokorný", "Hájek", "Král", "Jelínek", "Růžička", "Beneš", "Fiala", "Sedláček",
    ),
)

private val greekNames = CountryNames(
    maleFirstNames = listOf(
        "Giorgos", "Dimitris", "Nikos", "Kostas", "Giannis", "Andreas", "Vasilis", "Petros", "Stelios", "Christos",
        "Alexandros", "Michalis", "Panagiotis", "Thanasis", "Yiannis", "Spyros", "Manolis", "Haris", "Theo", "Leonidas",
    ),
    femaleFirstNames = listOf(
        "Maria", "Eleni", "Katerina", "Sofia", "Dimitra", "Anna", "Ioanna", "Elena", "Vasiliki", "Christina",
        "Georgia", "Nefeli", "Zoe", "Marina", "Despina", "Panagiota", "Evangelia", "Chrysa", "Foteini", "Kalliopi",
    ),
    surnames = listOf(
        "Papadopoulos", "Nikolaidis", "Georgiou", "Ioannou", "Konstantinidis", "Dimitriou", "Christodoulou", "Karagiannis", "Oikonomou", "Papadakis",
        "Athanasiou", "Pappas", "Angelopoulos", "Vasilakis", "Antoniou", "Makris", "Stavrou", "Petridis", "Kotsis", "Alexiou",
    ),
)

private val turkishNames = CountryNames(
    maleFirstNames = listOf(
        "Mehmet", "Mustafa", "Ahmet", "Emre", "Burak", "Can", "Kerem", "Mert", "Ali", "Hakan",
        "Serkan", "Efe", "Kaan", "Baran", "Onur", "Cem", "Deniz", "Yusuf", "Murat", "Tolga",
    ),
    femaleFirstNames = listOf(
        "Ayşe", "Fatma", "Zeynep", "Elif", "Emine", "Merve", "Esra", "Burcu", "Derya", "Selin",
        "Ece", "Defne", "İrem", "Ceren", "Buse", "Gamze", "Melis", "Sude", "Aslı", "Pelin",
    ),
    surnames = listOf(
        "Yılmaz", "Kaya", "Demir", "Şahin", "Çelik", "Yıldız", "Yıldırım", "Öztürk", "Aydın", "Özdemir",
        "Arslan", "Doğan", "Kılıç", "Aslan", "Çetin", "Kara", "Koç", "Kurt", "Özkan", "Şimşek",
    ),
)

private val ukrainianNames = CountryNames(
    maleFirstNames = listOf(
        "Oleksandr", "Andriy", "Serhiy", "Dmytro", "Vitaliy", "Taras", "Bohdan", "Maksym", "Ivan", "Mykola",
        "Volodymyr", "Petro", "Yuriy", "Nazar", "Oleg", "Ruslan", "Denys", "Artem", "Ihor", "Vasyl",
    ),
    femaleFirstNames = listOf(
        "Olena", "Iryna", "Oksana", "Nataliya", "Yuliya", "Kateryna", "Tetyana", "Sofiia", "Anna", "Mariya",
        "Viktoriya", "Alina", "Anastasiia", "Daryna", "Lesya", "Halyna", "Lyudmyla", "Nadiya", "Solomiya", "Zoriana",
    ),
    surnames = listOf(
        "Shevchenko", "Kovalenko", "Bondarenko", "Tkachenko", "Kravchenko", "Melnyk", "Boyko", "Kovalchuk", "Oliinyk", "Shevchuk",
        "Polishchuk", "Lysenko", "Marchenko", "Savchenko", "Rudenko", "Moroz", "Petrenko", "Klymenko", "Hrytsenko", "Pavlenko",
    ),
)

private val hebrewNames = CountryNames(
    maleFirstNames = listOf(
        "Yosef", "David", "Moshe", "Avraham", "Yitzhak", "Yaakov", "Noam", "Ariel", "Eitan", "Yuval",
        "Itai", "Ori", "Amir", "Gal", "Nadav", "Tal", "Omer", "Matan", "Ido", "Guy",
    ),
    femaleFirstNames = listOf(
        "Noa", "Tamar", "Shira", "Michal", "Roni", "Yael", "Hila", "Dana", "Efrat", "Sarit",
        "Naomi", "Maya", "Liat", "Talia", "Avigail", "Esther", "Rivka", "Sarah", "Adi", "Yardena",
    ),
    surnames = listOf(
        "Cohen", "Levy", "Mizrahi", "Peretz", "Biton", "Dahan", "Avraham", "Friedman", "Katz", "Malka",
        "Azoulay", "Yosef", "Ohayon", "Haddad", "Shalom", "Ben-David", "Dayan", "Amar", "Ben Ami", "Gabbay",
    ),
)

private val indianNames = CountryNames(
    maleFirstNames = listOf(
        "Aarav", "Vivaan", "Aditya", "Vihaan", "Arjun", "Reyansh", "Sai", "Ayaan", "Krishna", "Ishaan",
        "Rohan", "Rahul", "Akash", "Vikram", "Ravi", "Arnav", "Karan", "Nikhil", "Siddharth", "Yash",
    ),
    femaleFirstNames = listOf(
        "Aadhya", "Ananya", "Diya", "Saanvi", "Aaradhya", "Kiara", "Myra", "Anika", "Navya", "Avni",
        "Priya", "Neha", "Pooja", "Kavya", "Meera", "Riya", "Isha", "Shreya", "Nisha", "Tanvi",
    ),
    surnames = listOf(
        "Sharma", "Verma", "Patel", "Kumar", "Singh", "Gupta", "Das", "Reddy", "Nair", "Iyer",
        "Rao", "Joshi", "Mehta", "Shah", "Kulkarni", "Desai", "Choudhary", "Yadav", "Mishra", "Bose",
    ),
)

private val japaneseNames = CountryNames(
    maleFirstNames = listOf(
        "Ren", "Hiroto", "Yuki", "Haruto", "Sota", "Yuto", "Riku", "Kaito", "Takumi", "Daiki",
        "Kenji", "Sho", "Kazuki", "Ryota", "Akira", "Naoki", "Sora", "Kenta", "Tsubasa", "Hayato",
    ),
    femaleFirstNames = listOf(
        "Yui", "Aoi", "Hina", "Sakura", "Rin", "Mei", "Yuna", "Mio", "Akari", "Honoka",
        "Emi", "Kaori", "Aya", "Nanami", "Riko", "Saki", "Kana", "Momo", "Haruka", "Chihiro",
    ),
    surnames = listOf(
        "Sato", "Suzuki", "Takahashi", "Tanaka", "Watanabe", "Ito", "Yamamoto", "Nakamura", "Kobayashi", "Kato",
        "Yoshida", "Yamada", "Sasaki", "Yamaguchi", "Matsumoto", "Inoue", "Kimura", "Hayashi", "Shimizu", "Saito",
    ),
)

private val koreanNames = CountryNames(
    maleFirstNames = listOf(
        "Min-jun", "Ji-ho", "Seo-jun", "Do-yun", "Ha-jun", "Si-woo", "Jun-woo", "Hyun-woo", "Ji-hoon", "Seung-min",
        "Tae-hyun", "Joon-ho", "Sang-hoon", "Dong-hyun", "Jae-won", "Woo-jin", "Sung-min", "Ye-jun", "Chan-woo", "Jin-woo",
    ),
    femaleFirstNames = listOf(
        "Seo-yeon", "Ji-woo", "Min-seo", "Ha-eun", "Soo-ah", "Ye-rin", "Chae-won", "Ji-min", "Eun-ji", "Hye-jin",
        "Soo-jin", "Na-yeon", "Da-eun", "Yu-na", "Seo-ah", "Ha-yoon", "Eun-seo", "Ji-yu", "Ye-eun", "Hye-won",
    ),
    surnames = listOf(
        "Kim", "Lee", "Park", "Choi", "Jung", "Kang", "Cho", "Yoon", "Jang", "Lim",
        "Han", "Oh", "Seo", "Shin", "Kwon", "Hwang", "Ahn", "Song", "Ryu", "Hong",
    ),
)

private val chineseNames = CountryNames(
    maleFirstNames = listOf(
        "Wei", "Jun", "Hao", "Ming", "Lei", "Chen", "Yang", "Tao", "Zhi", "Feng",
        "Peng", "Xiang", "Kai", "Bo", "Jian", "Qiang", "Yong", "Chao", "Bin", "Long",
    ),
    femaleFirstNames = listOf(
        "Mei", "Ling", "Xia", "Yan", "Jing", "Li", "Na", "Hui", "Fang", "Xin",
        "Ting", "Juan", "Qing", "Lan", "Ying", "Yue", "Xue", "Jia", "Qian", "Rong",
    ),
    surnames = listOf(
        "Wang", "Li", "Zhang", "Liu", "Chen", "Yang", "Huang", "Zhao", "Wu", "Zhou",
        "Xu", "Sun", "Ma", "Zhu", "Hu", "Guo", "He", "Lin", "Gao", "Luo",
    ),
)

private val singaporeNames = CountryNames(
    maleFirstNames = listOf(
        "Wei", "Jun", "Arjun", "Rohan", "Muhammad", "Irfan", "Daniel", "Ryan", "Ethan", "Hafiz",
        "Kai", "Jian", "Vikram", "Aditya", "Adam", "Aiman", "John", "Marcus", "Zhi", "Haris",
    ),
    femaleFirstNames = listOf(
        "Mei", "Ling", "Priya", "Ananya", "Nurul", "Siti", "Chloe", "Emma", "Aisha", "Dewi",
        "Xin", "Hui", "Kavya", "Diya", "Farah", "Nadia", "Rachel", "Sophia", "Jia", "Aisyah",
    ),
    surnames = listOf(
        "Wang", "Tan", "Lim", "Lee", "Ng", "Kumar", "Nair", "Rahman", "Ismail", "Chan",
        "Goh", "Ong", "Teo", "Chua", "Menon", "Pillai", "Abdullah", "Hassan", "Yeo", "Sim",
    ),
)

private val arabicNames = CountryNames(
    maleFirstNames = listOf(
        "Ahmed", "Mohamed", "Mahmoud", "Mostafa", "Omar", "Ali", "Hassan", "Hussein", "Khaled", "Tarek",
        "Youssef", "Karim", "Ibrahim", "Amr", "Abdullah", "Faisal", "Sultan", "Salem", "Rashid", "Hamdan",
    ),
    femaleFirstNames = listOf(
        "Fatima", "Aisha", "Mariam", "Sara", "Nour", "Salma", "Hana", "Yasmin", "Layla", "Dina",
        "Rania", "Mona", "Huda", "Amira", "Reem", "Dana", "Shaima", "Lina", "Farida", "Nadia",
    ),
    surnames = listOf(
        "Ahmed", "Mohamed", "Mahmoud", "Hassan", "Ali", "Ibrahim", "Mostafa", "Abdelaziz", "El-Sayed", "Mansour",
        "Khalil", "Farouk", "Nasser", "Saleh", "Al-Mansouri", "Al-Suwaidi", "Al-Mazrouei", "Al-Hashimi", "Al-Qasimi", "Al-Nuaimi",
    ),
)

private val nigerianNames = CountryNames(
    maleFirstNames = listOf(
        "Chinedu", "Emeka", "Tunde", "Ade", "Kunle", "Segun", "Chukwuemeka", "Ifeanyi", "Babatunde", "Olumide",
        "Uche", "Nnamdi", "Abiodun", "Olawale", "Musa", "Ibrahim", "Yusuf", "Sadiq", "Femi", "Kayode",
    ),
    femaleFirstNames = listOf(
        "Ngozi", "Chioma", "Ama", "Funke", "Bisi", "Folake", "Nneka", "Adaeze", "Yetunde", "Titilayo",
        "Ifeoma", "Zainab", "Amina", "Blessing", "Chiamaka", "Aisha", "Halima", "Tolu", "Kemi", "Nkechi",
    ),
    surnames = listOf(
        "Okafor", "Okonkwo", "Adeyemi", "Adebayo", "Balogun", "Ogunleye", "Eze", "Nwosu", "Abubakar", "Ibrahim",
        "Bello", "Musa", "Ojo", "Oladipo", "Chukwu", "Umeh", "Akinola", "Oyelaran", "Danjuma", "Yusuf",
    ),
)

private val southAfricanNames = CountryNames(
    maleFirstNames = listOf(
        "Sipho", "Thabo", "Lungile", "Bongani", "Johan", "Pieter", "Daniel", "Michael", "Siyabonga", "Mandla",
        "Andile", "Ryan", "Ethan", "Lucas", "Themba", "Sibusiso", "Willem", "Hendrik", "Liam", "Kyle",
    ),
    femaleFirstNames = listOf(
        "Nomsa", "Thandiwe", "Lerato", "Zanele", "Anika", "Marlene", "Emma", "Chloe", "Naledi", "Ayanda",
        "Palesa", "Sarah", "Megan", "Zinhle", "Lindiwe", "Mpho", "Elna", "Mia", "Anele", "Nandi",
    ),
    surnames = listOf(
        "Nkosi", "Dlamini", "Ndlovu", "Khumalo", "Mokoena", "Botha", "Van der Merwe", "Pretorius", "Smith", "Jacobs",
        "Mthembu", "Zulu", "Mahlangu", "Sithole", "Naidoo", "Govender", "Pillay", "Joubert", "Fourie", "Cele",
    ),
)
