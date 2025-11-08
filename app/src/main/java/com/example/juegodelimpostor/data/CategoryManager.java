package com.example.juegodelimpostor.data;

import android.content.Context;
import com.example.juegodelimpostor.R;
import com.example.juegodelimpostor.model.Category;
import java.util.ArrayList;
import java.util.List;

public class CategoryManager {
    private Context context;
    private List<Category> categories;
    
    public CategoryManager(Context context) {
        this.context = context;
        initializeCategories();
    }
    
    private void initializeCategories() {
        categories = new ArrayList<>();
        
        // Football Players (Spanish)
        String[] footballPlayersEs = {
            "Messi", "Cristiano Ronaldo", "Neymar", "Mbappé", "Haaland",
            "Benzema", "Modric", "De Bruyne", "Lewandowski", "Salah",
            "Mané", "Van Dijk", "Ramos", "Piqué", "Iniesta",
            "Xavi", "Ronaldinho", "Kaká", "Zidane", "Pelé",
            "Maradona", "Cruyff", "Beckham", "Henry", "Totti",
            "Gerrard", "Lampard", "Pirlo", "Buffon", "Casillas"
        };
        
        // Football Players (English)
        String[] footballPlayersEn = {
            "Messi", "Cristiano Ronaldo", "Neymar", "Mbappé", "Haaland",
            "Benzema", "Modric", "De Bruyne", "Lewandowski", "Salah",
            "Mané", "Van Dijk", "Ramos", "Piqué", "Iniesta",
            "Xavi", "Ronaldinho", "Kaká", "Zidane", "Pelé",
            "Maradona", "Cruyff", "Beckham", "Henry", "Totti",
            "Gerrard", "Lampard", "Pirlo", "Buffon", "Casillas"
        };
        
        // Movies (Spanish)
        String[] moviesEs = {
            "Titanic", "Avatar", "Los Vengadores", "Star Wars", "Jurassic Park",
            "El Padrino", "Forrest Gump", "Matrix", "Pulp Fiction", "El Señor de los Anillos",
            "Harry Potter", "Toy Story", "Frozen", "El Rey León", "Shrek",
            "Piratas del Caribe", "Transformers", "Fast & Furious", "Misión Imposible", "James Bond",
            "Indiana Jones", "Terminator", "Alien", "Gladiador", "Buscando a Nemo",
            "Coco", "Moana", "Up", "Wall-E", "Los Increíbles"
        };
        
        // Movies (English)
        String[] moviesEn = {
            "Titanic", "Avatar", "Avengers", "Star Wars", "Jurassic Park",
            "The Godfather", "Forrest Gump", "The Matrix", "Pulp Fiction", "Lord of the Rings",
            "Harry Potter", "Toy Story", "Frozen", "The Lion King", "Shrek",
            "Pirates of the Caribbean", "Transformers", "Fast & Furious", "Mission Impossible", "James Bond",
            "Indiana Jones", "Terminator", "Alien", "Gladiator", "Finding Nemo",
            "Coco", "Moana", "Up", "Wall-E", "The Incredibles"
        };
        
        // Actors (Spanish)
        String[] actorsEs = {
            "Leonardo DiCaprio", "Brad Pitt", "Tom Cruise", "Will Smith", "Robert Downey Jr",
            "Johnny Depp", "Dwayne Johnson", "Chris Evans", "Chris Hemsworth", "Scarlett Johansson",
            "Jennifer Lawrence", "Emma Stone", "Natalie Portman", "Angelina Jolie", "Meryl Streep",
            "Tom Hanks", "Morgan Freeman", "Denzel Washington", "Samuel L. Jackson", "Harrison Ford",
            "Matt Damon", "Mark Wahlberg", "Ryan Reynolds", "Hugh Jackman", "Christian Bale",
            "Ryan Gosling", "Jake Gyllenhaal", "Matthew McConaughey", "Joaquin Phoenix", "Oscar Isaac"
        };
        
        String[] actorsEn = actorsEs; // Same for English
        
        // Anime Characters (Spanish)
        String[] animeCharactersEs = {
            "Goku", "Naruto", "Luffy", "Ichigo", "Natsu",
            "Edward Elric", "Saitama", "Senku", "Tanjiro", "Eren Yeager",
            "Light Yagami", "L", "Vegeta", "Sasuke", "Zoro",
            "Sanji", "Kakashi", "All Might", "Deku", "Bakugo",
            "Todoroki", "Levi", "Mikasa", "Armin", "Killua",
            "Gon", "Yusuke", "Inuyasha", "Alucard", "Spike"
        };
        
        String[] animeCharactersEn = animeCharactersEs; // Same for English
        
        // Anime Series (Spanish)
        String[] animeEs = {
            "Dragon Ball", "Naruto", "One Piece", "Attack on Titan", "Death Note",
            "Fullmetal Alchemist", "My Hero Academia", "Demon Slayer", "Hunter x Hunter", "Bleach",
            "One Punch Man", "Fairy Tail", "Tokyo Ghoul", "Sword Art Online", "Mob Psycho 100",
            "Dr. Stone", "Jujutsu Kaisen", "Chainsaw Man", "Spy x Family", "Overlord",
            "Re:Zero", "Konosuba", "Your Name", "Spirited Away", "Princess Mononoke",
            "Akira", "Ghost in the Shell", "Cowboy Bebop", "Evangelion", "JoJo's Bizarre Adventure"
        };
        
        String[] animeEn = animeEs; // Same for English
        
        // Sports (Spanish)
        String[] sportsEs = {
            "Fútbol", "Baloncesto", "Tenis", "Natación", "Atletismo",
            "Voleibol", "Béisbol", "Golf", "Boxeo", "Ciclismo",
            "Esquí", "Hockey", "Rugby", "Bádminton", "Ping Pong",
            "Karate", "Judo", "Taekwondo", "Gimnasia", "Halterofilia",
            "Escalada", "Surf", "Snowboard", "Patinaje", "Esgrima",
            "Polo", "Cricket", "Lacrosse", "Softbol", "Waterpolo"
        };
        
        // Sports (English)
        String[] sportsEn = {
            "Football", "Basketball", "Tennis", "Swimming", "Athletics",
            "Volleyball", "Baseball", "Golf", "Boxing", "Cycling",
            "Skiing", "Hockey", "Rugby", "Badminton", "Ping Pong",
            "Karate", "Judo", "Taekwondo", "Gymnastics", "Weightlifting",
            "Climbing", "Surfing", "Snowboarding", "Skating", "Fencing",
            "Polo", "Cricket", "Lacrosse", "Softball", "Water Polo"
        };
        
        // Countries (Spanish)
        String[] countriesEs = {
            "España", "Francia", "Italia", "Alemania", "Reino Unido",
            "Estados Unidos", "Canadá", "México", "Brasil", "Argentina",
            "Chile", "Colombia", "Perú", "Venezuela", "Uruguay",
            "Paraguay", "Ecuador", "Bolivia", "Japón", "China",
            "Corea del Sur", "India", "Australia", "Rusia", "Turquía",
            "Egipto", "Sudáfrica", "Nigeria", "Marruecos", "Grecia"
        };
        
        // Countries (English)
        String[] countriesEn = {
            "Spain", "France", "Italy", "Germany", "United Kingdom",
            "United States", "Canada", "Mexico", "Brazil", "Argentina",
            "Chile", "Colombia", "Peru", "Venezuela", "Uruguay",
            "Paraguay", "Ecuador", "Bolivia", "Japan", "China",
            "South Korea", "India", "Australia", "Russia", "Turkey",
            "Egypt", "South Africa", "Nigeria", "Morocco", "Greece"
        };
        
        // Food (Spanish)
        String[] foodEs = {
            "Pizza", "Hamburguesa", "Pasta", "Sushi", "Tacos",
            "Paella", "Lasaña", "Empanadas", "Asado", "Ceviche",
            "Ramen", "Curry", "Pad Thai", "Fish and Chips", "Hot Dog",
            "Sandwich", "Ensalada", "Sopa", "Arroz", "Pollo",
            "Carne", "Pescado", "Mariscos", "Verduras", "Frutas",
            "Chocolate", "Helado", "Torta", "Galletas", "Pan"
        };
        
        // Food (English)
        String[] foodEn = {
            "Pizza", "Hamburger", "Pasta", "Sushi", "Tacos",
            "Paella", "Lasagna", "Empanadas", "BBQ", "Ceviche",
            "Ramen", "Curry", "Pad Thai", "Fish and Chips", "Hot Dog",
            "Sandwich", "Salad", "Soup", "Rice", "Chicken",
            "Beef", "Fish", "Seafood", "Vegetables", "Fruits",
            "Chocolate", "Ice Cream", "Cake", "Cookies", "Bread"
        };
        
        // Video Games (Same for both languages)
        String[] videoGames = {
            "Minecraft", "Fortnite", "Call of Duty", "FIFA", "Grand Theft Auto",
            "The Legend of Zelda", "Mario", "Pokémon", "Assassin's Creed", "Red Dead Redemption",
            "God of War", "The Witcher", "Cyberpunk", "Apex Legends", "Valorant",
            "League of Legends", "Dota", "Counter-Strike", "Overwatch", "World of Warcraft",
            "Final Fantasy", "Dark Souls", "Mortal Kombat", "Street Fighter", "Tekken",
            "Resident Evil", "Silent Hill", "Metal Gear Solid", "Halo", "Gears of War"
        };
        
        // Musicians (Same for both languages)
        String[] musicians = {
            "Michael Jackson", "Madonna", "Elvis Presley", "The Beatles", "Queen",
            "Led Zeppelin", "Pink Floyd", "Bob Dylan", "Johnny Cash", "Prince",
            "David Bowie", "Elton John", "Whitney Houston", "Aretha Franklin", "Stevie Wonder",
            "Eminem", "Jay-Z", "Beyoncé", "Taylor Swift", "Ed Sheeran",
            "Adele", "Bruno Mars", "Rihanna", "Drake", "Kanye West",
            "Lady Gaga", "Justin Bieber", "Ariana Grande", "The Weeknd", "Billie Eilish"
        };
        
        // Car Brands (Same for both languages)
        String[] carBrands = {
            "Toyota", "Honda", "Ford", "Chevrolet", "Volkswagen",
            "BMW", "Mercedes-Benz", "Audi", "Nissan", "Hyundai",
            "Kia", "Mazda", "Subaru", "Lexus", "Infiniti",
            "Acura", "Cadillac", "Jeep", "Ram", "Dodge",
            "Chrysler", "Buick", "GMC", "Lincoln", "Volvo",
            "Jaguar", "Land Rover", "Porsche", "Ferrari", "Lamborghini"
        };
        
        // Brands (Same for both languages)
        String[] brands = {
            "Apple", "Samsung", "Google", "Microsoft", "Amazon",
            "Nike", "Adidas", "Coca-Cola", "Pepsi", "McDonald's",
            "KFC", "Subway", "Starbucks", "Netflix", "Disney",
            "Sony", "LG", "Canon", "Nikon", "Dell",
            "HP", "Lenovo", "Asus", "Acer", "Intel",
            "AMD", "Nvidia", "Tesla", "Uber", "Spotify"
        };
        
        // Add categories based on current locale
        boolean isSpanish = isSpanishLocale();
        
        if (isSpanish) {
            categories.add(new Category(context.getString(R.string.category_football), footballPlayersEs));
            categories.add(new Category(context.getString(R.string.category_movies), moviesEs));
            categories.add(new Category(context.getString(R.string.category_actors), actorsEs));
            categories.add(new Category(context.getString(R.string.category_anime_characters), animeCharactersEs));
            categories.add(new Category(context.getString(R.string.category_anime), animeEs));
            categories.add(new Category(context.getString(R.string.category_sports), sportsEs));
            categories.add(new Category(context.getString(R.string.category_countries), countriesEs));
            categories.add(new Category(context.getString(R.string.category_food), foodEs));
        } else {
            categories.add(new Category(context.getString(R.string.category_football), footballPlayersEn));
            categories.add(new Category(context.getString(R.string.category_movies), moviesEn));
            categories.add(new Category(context.getString(R.string.category_actors), actorsEn));
            categories.add(new Category(context.getString(R.string.category_anime_characters), animeCharactersEn));
            categories.add(new Category(context.getString(R.string.category_anime), animeEn));
            categories.add(new Category(context.getString(R.string.category_sports), sportsEn));
            categories.add(new Category(context.getString(R.string.category_countries), countriesEn));
            categories.add(new Category(context.getString(R.string.category_food), foodEn));
        }
        
        // These are the same in both languages
        categories.add(new Category(context.getString(R.string.category_video_games), videoGames));
        categories.add(new Category(context.getString(R.string.category_music), musicians));
        categories.add(new Category(context.getString(R.string.category_cars), carBrands));
        categories.add(new Category(context.getString(R.string.category_brands), brands));
    }
    
    private boolean isSpanishLocale() {
        return context.getResources().getConfiguration().locale.getLanguage().equals("es");
    }
    
    public List<Category> getCategories() {
        return categories;
    }
    
    public Category getCategoryByName(String name) {
        for (Category category : categories) {
            if (category.getName().equals(name)) {
                return category;
            }
        }
        return null;
    }
}