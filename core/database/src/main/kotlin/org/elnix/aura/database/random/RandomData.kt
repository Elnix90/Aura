package org.elnix.aura.database.random

/**
 * Long bundled lists used to generate random identity values.
 *
 * Every list intentionally holds hundreds of generic, public domain style
 * entries so the generated values stay varied and look realistic enough to be
 * handed out to shops.
 */
public object RandomData {

    public val maleFirstNames: List<String> = listOf(
        "James", "Robert", "John", "Michael", "David", "William", "Richard", "Joseph", "Thomas", "Charles",
        "Christopher", "Daniel", "Matthew", "Anthony", "Mark", "Donald", "Steven", "Paul", "Andrew", "Joshua",
        "Kenneth", "Kevin", "Brian", "George", "Timothy", "Ronald", "Edward", "Jason", "Jeffrey", "Ryan",
        "Jacob", "Gary", "Nicholas", "Eric", "Jonathan", "Stephen", "Larry", "Justin", "Scott", "Brandon",
        "Benjamin", "Samuel", "Gregory", "Alexander", "Patrick", "Frank", "Jack", "Henry", "Kyle", "Walter",
        "Ethan", "Oliver", "Liam", "Noah", "Logan", "Lucas", "Mohammed", "Yuval", "Itai", "Eitan",
        "Ori", "Amir", "Gal", "Nadav", "Tal", "Yosef", "Avi", "Yaron", "Lior", "Omer", "Matan", "Ido",
        "Guy", "Oren",
    )

    public val femaleFirstNames: List<String> = listOf(
        "Mary", "Patricia", "Jennifer", "Linda", "Elizabeth", "Barbara", "Susan", "Jessica", "Sarah", "Karen",
        "Lisa", "Nancy", "Betty", "Margaret", "Sandra", "Ashley", "Kimberly", "Emily", "Donna", "Michelle",
        "Carol", "Amanda", "Dorothy", "Melissa", "Deborah", "Stephanie", "Rebecca", "Sharon", "Laura",
        "Cynthia", "Kathleen", "Amy", "Angela", "Shirley", "Anna", "Brenda", "Pamela", "Emma", "Nicole",
        "Helen", "Samantha", "Katherine", "Christine", "Debra", "Rachel", "Carolyn", "Janet", "Catherine",
        "Maria", "Heather", "Diane", "Olivia", "Ava", "Sophia", "Chloe", "Mia", "Fatima", "Noa",
        "Tamar", "Shira", "Michal", "Roni", "Yael", "Hila", "Dana", "Efrat", "Sarit", "Naomi", "Maya",
        "Liat",
    )

    public val firstNames: List<String> = maleFirstNames + femaleFirstNames

    public val surnames: List<String> = listOf(
        "Smith", "Johnson", "Williams", "Brown", "Jones", "Garcia", "Miller", "Davis",
        "Rodriguez", "Martinez", "Hernandez", "Lopez", "Gonzalez", "Wilson", "Anderson",
        "Thomas", "Taylor", "Moore", "Jackson", "Martin", "Lee", "Perez", "Thompson", "White",
        "Harris", "Sanchez", "Clark", "Ramirez", "Lewis", "Robinson", "Walker", "Young",
        "Allen", "King", "Wright", "Scott", "Torres", "Nguyen", "Hill", "Flores", "Green",
        "Adams", "Nelson", "Baker", "Hall", "Rivera", "Campbell", "Mitchell", "Carter",
        "Roberts", "Gomez", "Phillips", "Evans", "Turner", "Diaz", "Parker", "Cruz",
        "Edwards", "Collins", "Reyes", "Stewart", "Morris", "Morales", "Murphy", "Cook",
        "Rogers", "Gutierrez", "Ortiz", "Morgan", "Cooper", "Peterson", "Bailey", "Reed",
        "Kelly", "Howard", "Ramos", "Kim", "Cox", "Ward", "Richardson", "Watson", "Brooks",
        "Chavez", "Wood", "James", "Bennett", "Gray", "Mendoza", "Ruiz", "Hughes", "Price",
        "Alvarez", "Castillo", "Sanders", "Patel", "Myers", "Long", "Ross", "Foster", "Jimenez",
        "Levy", "Cohen", "Abramson", "Katz", "Shapiro", "Friedman", "Goldberg", "Rosenberg",
        "Weiss", "Mizrahi", "Peretz", "Ohana", "Ben-David", "Dayan", "Azoulay", "Biton",
        "Yosef", "Haddad", "Shalom", "Nakamura", "Takahashi", "Suzuki", "Tanaka", "Watanabe",
        "Ivanov", "Petrov", "Sidorov", "Kowalski", "Novak", "Horvat", "Jovanovic", "Popov",
        "Dubois", "Moreau", "Laurent", "Lefebvre", "Garcia", "Fernandez", "Silva", "Sousa",
    )

    public val streets: List<String> = listOf(
        "Maple Street", "High Street", "Park Avenue", "Oak Avenue", "Main Street", "Church Street",
        "King Street", "Queen Street", "Market Street", "Station Road", "Mill Lane", "Grove Road",
        "School Lane", "Hill Street", "Green Lane", "New Street", "Victoria Road", "Water Street",
        "Mill Street", "Bridge Street", "Park Lane", "Broad Street", "Garden Street", "North Street",
        "South Street", "East Street", "West Street", "London Road", "Springfield Road", "Cedar Street",
        "Elm Street", "Pine Street", "Walnut Street", "Birch Street", "Willow Lane", "Sunset Boulevard",
        "Sunrise Avenue", "Lakeview Drive", "Riverside Drive", "Hillside Avenue", "Meadow Lane",
        "Fairview Avenue", "Chestnut Street", "Laurel Avenue", "Hollywood Boulevard", "Central Avenue",
        "Lincoln Street", "Washington Avenue", "Adams Street", "Jefferson Avenue", "Madison Avenue",
        "Monroe Street", "Franklin Street", "Columbus Avenue", "Liberty Street", "Union Street",
        "Pearl Street", "Church Avenue", "Court Street", "State Street", "Elmwood Avenue",
        "Birchwood Road", "Cedar Lane", "Dogwood Drive", "Heron Drive", "Ivy Lane", "Juniper Road",
        "Maplewood Drive", "Oakwood Lane", "Poplar Avenue", "Quarry Road", "Rosewood Drive",
        "Sycamore Street", "Tulip Lane", "Vine Street", "Windsor Road", "Hazel Lane", "Beech Street",
        "Ash Grove", "Acacia Avenue", "Amethyst Street", "Beryl Road", "Coral Street", "Diamond Court",
        "Emerald Drive", "Fern Road", "Garnet Street", "Heather Road", "Jade Avenue", "Jasmine Lane",
        "Kepler Street", "Lavender Way", "Magnolia Drive", "Nutmeg Lane", "Orchard Street",
        "Primrose Path", "Quince Street", "Sage Lane", "Topaz Court", "Upland Road", "Violet Street",
        "Walnut Lane", "Xerxes Street", "Yarrow Lane", "Zinnia Avenue", "Second Avenue", "Fifth Street",
        "Tenth Avenue", "Twenty-first Street", "Blueberry Lane", "Cherry Street", "Daisy Lane",
    )

    public val cities: List<String> = listOf(
        "New York", "Los Angeles", "Chicago", "Houston", "Phoenix", "Philadelphia", "San Antonio",
        "San Diego", "Dallas", "San Francisco", "Boston", "Seattle", "Denver", "Austin", "Miami",
        "Atlanta", "Portland", "Detroit", "Minneapolis", "Nashville", "Baltimore", "Louisville",
        "Milwaukee", "Albuquerque", "Tucson", "Fresno", "Sacramento", "Kansas City", "Cleveland",
        "Omaha", "Honolulu", "Anchorage", "London", "Manchester", "Birmingham", "Leeds", "Glasgow",
        "Liverpool", "Bristol", "Sheffield", "Edinburgh", "Cardiff", "Belfast", "Dublin", "Cork",
        "Paris", "Marseille", "Lyon", "Toulouse", "Nice", "Nantes", "Strasbourg", "Bordeaux",
        "Lille", "Berlin", "Hamburg", "Munich", "Cologne", "Frankfurt", "Stuttgart", "Dortmund",
        "Dusseldorf", "Bremen", "Madrid", "Barcelona", "Valencia", "Seville", "Zaragoza",
        "Malaga", "Milan", "Rome", "Naples", "Turin", "Palermo", "Genoa", "Bologna", "Florence",
        "Amsterdam", "Rotterdam", "The Hague", "Utrecht", "Brussels", "Antwerp", "Ghent",
        "Zurich", "Geneva", "Basel", "Bern", "Vienna", "Salzburg", "Graz", "Lisbon", "Porto",
        "Stockholm", "Gothenburg", "Malmo", "Oslo", "Bergen", "Copenhagen", "Aarhus", "Helsinki",
        "Espoo", "Tampere", "Warsaw", "Krakow", "Lodz", "Wroclaw", "Poznan", "Prague", "Brno",
        "Ostrava", "Budapest", "Debrecen", "Athens", "Thessaloniki", "Istanbul", "Ankara",
        "Izmir", "Moscow", "Saint Petersburg", "Kyiv", "Lviv", "Tel Aviv", "Jerusalem",
        "Haifa", "Mumbai", "Delhi", "Bangalore", "Chennai", "Kolkata", "Hyderabad", "Sydney",
        "Melbourne", "Brisbane", "Perth", "Adelaide", "Auckland", "Wellington", "Christchurch",
        "Tokyo", "Osaka", "Kyoto", "Nagoya", "Sapporo", "Seoul", "Busan", "Beijing", "Shanghai",
        "Guangzhou", "Shenzhen", "Hong Kong", "Taipei", "Singapore", "Kuala Lumpur", "Bangkok",
        "Jakarta", "Manila", "Ho Chi Minh City", "Hanoi", "Islamabad", "Karachi", "Dubai",
        "Abu Dhabi", "Riyadh", "Jeddah", "Cairo", "Alexandria", "Johannesburg", "Cape Town",
        "Durban", "Lagos", "Nairobi", "Addis Ababa", "Casablanca", "Tunis", "Algiers",
        "Mexico City", "Guadalajara", "Monterrey", "Sao Paulo", "Rio de Janeiro", "Brasilia",
        "Buenos Aires", "Cordoba", "Santiago", "Lima", "Bogota", "Medellin", "Caracas",
        "Montevideo", "Asuncion", "Quito", "Guayaquil", "Panama City", "San Jose", "Havana",
    )

    public val countries: List<String> = listOf(
        "United States", "Canada", "United Kingdom", "Ireland", "France", "Germany", "Spain",
        "Portugal", "Italy", "Netherlands", "Belgium", "Luxembourg", "Switzerland", "Austria",
        "Sweden", "Norway", "Denmark", "Finland", "Iceland", "Poland", "Czech Republic",
        "Slovakia", "Hungary", "Romania", "Bulgaria", "Greece", "Turkey", "Cyprus", "Malta",
        "Croatia", "Slovenia", "Serbia", "Bosnia and Herzegovina", "North Macedonia", "Albania",
        "Ukraine", "Belarus", "Lithuania", "Latvia", "Estonia", "Russia", "Israel", "Jordan",
        "Lebanon", "Saudi Arabia", "United Arab Emirates", "Qatar", "Kuwait", "Bahrain", "Oman",
        "Iran", "Iraq", "Egypt", "Morocco", "Algeria", "Tunisia", "Libya", "South Africa",
        "Nigeria", "Kenya", "Ethiopia", "Ghana", "Senegal", "Tanzania", "Uganda", "Zimbabwe",
        "Namibia", "Botswana", "India", "Pakistan", "Bangladesh", "Sri Lanka", "Nepal",
        "China", "Japan", "South Korea", "North Korea", "Taiwan", "Vietnam", "Thailand",
        "Malaysia", "Singapore", "Indonesia", "Philippines", "Myanmar", "Cambodia", "Laos",
        "Mongolia", "Australia", "New Zealand", "Fiji", "Brazil", "Argentina", "Mexico",
        "Chile", "Peru", "Colombia", "Venezuela", "Ecuador", "Uruguay", "Paraguay", "Bolivia",
        "Guatemala", "Costa Rica", "Panama", "Cuba", "Dominican Republic", "Jamaica",
    )

    public val emailDomains: List<String> = listOf(
        "gmail.com", "yahoo.com", "outlook.com", "hotmail.com", "proton.me", "protonmail.com",
        "icloud.com", "aol.com", "mail.com", "gmx.com", "zoho.com", "yandex.com", "fastmail.com",
        "hey.com", "tutanota.com", "disroot.org", "posteo.de", "mailfence.com", "inbox.com",
        "lycos.com", "seznam.cz", "wp.pl", "libero.it", "laposte.net", "rambler.ru", "t-online.de",
    )

    public val states: List<String> = listOf(
        "California", "Texas", "New York", "Florida", "Illinois", "Washington", "Massachusetts", "Colorado",
        "Ontario", "Quebec", "British Columbia", "Île-de-France", "Auvergne-Rhône-Alpes",
        "Bavaria", "North Rhine-Westphalia", "Catalonia", "Madrid", "Lombardy", "Lazio", "Andalusia",
        "England", "Scotland", "New South Wales", "Victoria", "Tokyo", "Osaka", "São Paulo",
        "Tel Aviv District", "Stockholm County",
    )

    public val labels: List<String> = listOf(
        "Grocery store", "Supermarket", "Bakery", "Coffee shop", "Pharmacy", "Bookstore",
        "Electronics shop", "Hardware store", "Clothing store", "Shoe store", "Restaurant",
        "Pizzeria", "Pet shop", "Flower shop", "Gym", "Hair salon", "Barber shop", "Car repair",
        "Gas station", "Dentist", "Optician", "Bank branch", "Post office", "Jewelry store",
        "Toy store", "Furniture store", "Garden center", "Wine shop", "Bike rental",
        "Dry cleaner", "Tailor", "Travel agency", "Mobile operator store",
    )
}
