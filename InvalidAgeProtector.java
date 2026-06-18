//pemajurmey

interface Searchable {
    void search(String keyword);
}

class EBook implements Searchable {
    private String title;

    public EBook(String title) {
        this.title = title;
    }

    @Override
    public void search(String keyword) {
        if (title.toLowerCase().contains(keyword.toLowerCase())) {
            System.out.println("EBook match found (instant digital search): " + title);
        } else {
            System.out.println("No EBook match for: " + keyword);
        }
    }
}

class PhysicalBook implements Searchable {
    private String title;
    private String shelfLocation;

    public PhysicalBook(String title, String shelfLocation) {
        this.title = title;
        this.shelfLocation = shelfLocation;
    }

    @Override
    public void search(String keyword) {
        if (title.toLowerCase().contains(keyword.toLowerCase())) {
            System.out.println("PhysicalBook match found: " + title + " -> Shelf: " + shelfLocation);
        } else {
            System.out.println("No PhysicalBook match for: " + keyword);
        }
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Searchable[] catalog = {
                new EBook("Java Programming Essentials"),
                new PhysicalBook("The Great Gatsby", "Shelf A-12")
        };

        for (Searchable item : catalog) {
            item.search("java");
        }
        for (Searchable item : catalog) {
            item.search("gatsby");
        }
    }
}
