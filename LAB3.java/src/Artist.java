public interface Artist {
    // Defines a method that any implementing class must provide.
    public void performArt();

    // An optional default method, typical in modern Java interfaces
    default void displayArtisticSkill() {
        System.out.println("-> This person possesses an artistic skill.");
    }
}
