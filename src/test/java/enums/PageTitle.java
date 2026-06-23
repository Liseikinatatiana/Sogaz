package enums;

public enum PageTitle {
    TRAVEL("Путешествие"),
    ABROAD("Туристическая страховка за рубеж"),
    LOGIN("Авторизация"),
    POLICY_SEARCH("Поиск полиса");

    private final String displayName;

    PageTitle(String displayName) {
        this.displayName =displayName;
    }

    public String getDisplayName(){
        return displayName;
    }
}