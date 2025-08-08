package com.example.quizapp.data

object QuestionBank {
    fun getQuestions(category: String?, difficulty: String?): List<Question> {
        val all = listOf(
            Question(1,"What is the capital of France?", listOf("Paris", "Berlin", "Rome", "Madrid"), 0, "Geography", "Easy"),
            Question(2,"Which country is known as the Land of the Rising Sun?", listOf("Japan", "China", "South Korea", "Thailand"), 0, "Geography", "Easy"),
            Question(3,"What is the largest ocean in the world?", listOf("Pacific Ocean", "Atlantic Ocean", "Indian Ocean", "Arctic Ocean"), 0, "Geography", "Easy"),
            Question(4,"Which continent is Egypt located in?", listOf("Africa", "Asia", "Europe", "South America"), 0, "Geography", "Easy"),
            Question(5,"Which river flows through London?", listOf("Thames", "Seine", "Danube", "Rhine"), 0, "Geography", "Easy"),
            Question(6,"Which country has the city of Sydney?", listOf("Australia", "New Zealand", "USA", "Canada"), 0, "Geography", "Easy"),
            Question(7,"Mount Everest is located in which mountain range?", listOf("Himalayas", "Andes", "Rockies", "Alps"), 0, "Geography", "Easy"),

            Question(8,"Which country has the longest coastline?", listOf("Canada", "Russia", "USA", "Australia"), 0, "Geography", "Medium"),
            Question(9,"What is the capital of Argentina?", listOf("Buenos Aires", "Santiago", "Lima", "Montevideo"), 0, "Geography", "Medium"),
            Question(10,"Which desert is the largest in the world?", listOf("Antarctic Desert", "Sahara", "Gobi", "Arctic Desert"), 0, "Geography", "Medium"),
            Question(11,"What is the smallest country in the world?", listOf("Vatican City", "Monaco", "Nauru", "San Marino"), 0, "Geography", "Medium"),
            Question(12,"The Amazon River mainly flows through which country?", listOf("Brazil", "Peru", "Colombia", "Venezuela"), 0, "Geography", "Medium"),
            Question(13,"Which US state has the most volcanoes?", listOf("Alaska", "California", "Hawaii", "Washington"), 0, "Geography", "Medium"),
            Question(14,"What is the capital of South Korea?", listOf("Seoul", "Busan", "Incheon", "Daejeon"), 0, "Geography", "Medium"),

            Question(15,"Which African country has Portuguese as its official language?", listOf("Mozambique", "Kenya", "Ghana", "Senegal"), 0, "Geography", "Hard"),
            Question(16,"What is the capital of Kazakhstan?", listOf("Astana", "Almaty", "Tashkent", "Bishkek"), 0, "Geography", "Hard"),
            Question(17,"Which country is home to Lake Baikal?", listOf("Russia", "Mongolia", "China", "Kazakhstan"), 0, "Geography", "Hard"),
            Question(18,"Which country does the island of Borneo not belong to?", listOf("Thailand", "Indonesia", "Malaysia", "Brunei"), 0, "Geography", "Hard"),
            Question(19,"Which is the highest capital city in the world?", listOf("La Paz", "Quito", "Kathmandu", "Thimphu"), 0, "Geography", "Hard"),
            Question(20,"What is the southernmost country in the world?", listOf("Chile", "New Zealand", "Argentina", "South Africa"), 0, "Geography", "Hard"),




            Question(21,"What is 12 x 12?", listOf("124", "144", "134", "154"), 1, "Math", "Easy"),
            Question(22,"What is 15 + 6?", listOf("21", "20", "19", "22"), 0, "Math", "Easy"),
            Question(23,"What is 50 ÷ 5?", listOf("10", "5", "15", "8"), 0, "Math", "Easy"),
            Question(24,"What is the square root of 81?", listOf("9", "8", "7", "6"), 0, "Math", "Easy"),
            Question(25,"What is 100 - 45?", listOf("55", "50", "45", "60"), 0, "Math", "Easy"),
            Question(26,"How many sides does a hexagon have?", listOf("6", "5", "8", "7"), 0, "Math", "Easy"),
            Question(27,"What is 7 x 8?", listOf("56", "48", "64", "49"), 0, "Math", "Easy"),


            Question(28,"What is the value of π (up to 2 decimal places)?", listOf("3.14", "3.13", "3.15", "3.16"), 0, "Math", "Medium"),
            Question(29,"Solve: 2x + 3 = 11. What is x?", listOf("4", "5", "3", "6"), 0, "Math", "Medium"),
            Question(30,"What is the area of a triangle with base 10 and height 5?", listOf("25", "50", "30", "20"), 0, "Math", "Medium"),
            Question(31,"What is 15% of 200?", listOf("30", "25", "35", "40"), 0, "Math", "Medium"),
            Question(32,"What is the cube root of 64?", listOf("4", "6", "3", "8"), 0, "Math", "Medium"),
            Question(33,"What is the result of 3² + 4²?", listOf("25", "16", "9", "12"), 0, "Math", "Medium"),
            Question(34,"What is the median of the numbers 3, 7, 9, 10, 12?", listOf("9", "10", "7", "8"), 0, "Math", "Medium"),


            Question(35,"What is the derivative of x²?", listOf("2x", "x", "x²", "1"), 0, "Math", "Hard"),
            Question(36,"If sin(θ) = 1/2, what is θ in degrees?", listOf("30", "45", "60", "90"), 0, "Math", "Hard"),
            Question(37,"What is the sum of internal angles of a hexagon?", listOf("720", "540", "360", "600"), 0, "Math", "Hard"),
            Question(38,"If log₂(8) = x, what is x?", listOf("3", "2", "4", "1"), 0, "Math", "Hard"),
            Question(39,"What is the solution to x² - 5x + 6 = 0?", listOf("2 and 3", "1 and 6", "3 and 4", "2 and 4"), 0, "Math", "Hard"),
            Question(40,"What is the integral of 1/x dx?", listOf("ln|x| + C", "1/x + C", "x + C", "x²/2 + C"), 0, "Math", "Hard"),




            Question(41,"What planet is known as the Red Planet?", listOf("Mars", "Venus", "Jupiter", "Saturn"), 0, "Science", "Easy"),
            Question(42,"How many legs does an insect have?", listOf("6", "8", "4", "10"), 0, "Science", "Easy"),
            Question(43,"What gas do humans need to breathe to survive?", listOf("Oxygen", "Carbon Dioxide", "Nitrogen", "Hydrogen"), 0, "Science", "Easy"),
            Question(44,"Which organ pumps blood throughout the body?", listOf("Heart", "Liver", "Lungs", "Kidneys"), 0, "Science", "Easy"),
            Question(45,"What is H2O more commonly known as?", listOf("Water", "Hydrogen", "Oxygen", "Salt"), 0, "Science", "Easy"),
            Question(46,"How many planets are in the solar system?", listOf("8", "9", "7", "10"), 0, "Science", "Easy"),
            Question(47,"Which sense is associated with the nose?", listOf("Smell", "Sight", "Taste", "Touch"), 0, "Science", "Easy"),


            Question(48,"Who discovered gravity?", listOf("Einstein", "Newton", "Tesla", "Curie"), 1, "Science", "Medium"),
            Question(49,"What part of the cell contains DNA?", listOf("Nucleus", "Mitochondria", "Cytoplasm", "Ribosome"), 0, "Science", "Medium"),
            Question(50,"What is the boiling point of water in Celsius?", listOf("100", "90", "80", "120"), 0, "Science", "Medium"),
            Question(51,"Which gas is most abundant in Earth's atmosphere?", listOf("Nitrogen", "Oxygen", "Carbon Dioxide", "Hydrogen"), 0, "Science", "Medium"),
            Question(52,"Which vitamin is produced by sunlight?", listOf("Vitamin D", "Vitamin C", "Vitamin B", "Vitamin A"), 0, "Science", "Medium"),
            Question(53,"What is the unit of electric current?", listOf("Ampere", "Volt", "Watt", "Ohm"), 0, "Science", "Medium"),
            Question(54,"What is the hardest natural substance on Earth?", listOf("Diamond", "Gold", "Iron", "Quartz"), 0, "Science", "Medium"),


            Question(55,"What is the chemical symbol for gold?", listOf("Au", "Ag", "Pb", "Fe"), 0, "Science", "Hard"),
            Question(56,"Which planet has the most moons?", listOf("Saturn", "Jupiter", "Mars", "Neptune"), 0, "Science", "Hard"),
            Question(57,"Who developed the theory of relativity?", listOf("Einstein", "Newton", "Bohr", "Galileo"), 0, "Science", "Hard"),
            Question(58,"Which particle carries a negative charge?", listOf("Electron", "Proton", "Neutron", "Quark"), 0, "Science", "Hard"),
            Question(59,"What is the powerhouse of the cell?", listOf("Mitochondria", "Nucleus", "Ribosome", "Chloroplast"), 0, "Science", "Hard"),
            Question(60,"What is the speed of light in vacuum (km/s)?", listOf("300000", "150000", "100000", "200000"), 0, "Science", "Hard"),




            Question(61,"Who was the first President of the United States?", listOf("George Washington", "Abraham Lincoln", "Thomas Jefferson", "John Adams"), 0, "History", "Easy"),
            Question(62,"Who discovered America in 1492?", listOf("Christopher Columbus", "Marco Polo", "Leif Erikson", "Amerigo Vespucci"), 0, "History", "Easy"),
            Question(63,"What ancient civilization built the pyramids?", listOf("Egyptians", "Greeks", "Romans", "Mayans"), 0, "History", "Easy"),
            Question(64,"Which war was fought between the North and South regions in the United States?", listOf("Civil War", "World War I", "Revolutionary War", "Vietnam War"), 0, "History", "Easy"),
            Question(65,"Who was the famous non-violent leader of India’s independence?", listOf("Mahatma Gandhi", "Jawaharlal Nehru", "Sardar Patel", "Bhagat Singh"), 0, "History", "Easy"),
            Question(66,"The Great Wall is located in which country?", listOf("China", "India", "Japan", "Mongolia"), 0, "History", "Easy"),
            Question(67,"In which city was the Titanic built?", listOf("Belfast", "Liverpool", "New York", "London"), 0, "History", "Easy"),


            Question(68,"What year did World War II end?", listOf("1945", "1939", "1918", "1942"), 0, "History", "Medium"),
            Question(69,"Who was the British Prime Minister during most of World War II?", listOf("Winston Churchill", "Neville Chamberlain", "Tony Blair", "Margaret Thatcher"), 0, "History", "Medium"),
            Question(70,"Which empire was ruled by Julius Caesar?", listOf("Roman Empire", "Ottoman Empire", "Mongol Empire", "Greek Empire"), 0, "History", "Medium"),
            Question(71,"Who painted the ceiling of the Sistine Chapel?", listOf("Michelangelo", "Leonardo da Vinci", "Raphael", "Donatello"), 0, "History", "Medium"),
            Question(72,"What revolution began in 1789?", listOf("French Revolution", "Russian Revolution", "American Revolution", "Industrial Revolution"), 0, "History", "Medium"),
            Question(73,"Which war ended with the Treaty of Versailles?", listOf("World War I", "World War II", "Cold War", "Vietnam War"), 0, "History", "Medium"),
            Question(74,"Which country gifted the Statue of Liberty to the USA?", listOf("France", "England", "Germany", "Italy"), 0, "History", "Medium"),


            Question(75,"Which king signed the Magna Carta in 1215?", listOf("King John", "King Henry VIII", "King Richard", "King Edward"), 0, "History", "Hard"),
            Question(76,"Who was the last emperor of Russia?", listOf("Nicholas II", "Peter the Great", "Ivan the Terrible", "Alexander III"), 0, "History", "Hard"),
            Question(77,"In which year did the Berlin Wall fall?", listOf("1989", "1991", "1985", "1990"), 0, "History", "Hard"),
            Question(78,"Who was the first female Prime Minister of the UK?", listOf("Margaret Thatcher", "Theresa May", "Angela Merkel", "Indira Gandhi"), 0, "History", "Hard"),
            Question(79,"What was the name of the ship on which the Pilgrims traveled to America?", listOf("Mayflower", "Santa Maria", "Endeavour", "Victoria"), 0, "History", "Hard"),
            Question(80,"Who led the Salt March in India?", listOf("Mahatma Gandhi", "Subhas Chandra Bose", "Jawaharlal Nehru", "Rajendra Prasad"), 0, "History", "Hard"),



            )

        return all.filter {
            (category == null || it.category.equals(category, ignoreCase = true)) &&
                    (difficulty == null || it.difficulty.equals(difficulty, ignoreCase = true))
        }
    }
}