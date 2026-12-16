public class BrowserHistory {
    private LinkedStack<String> backStack;
    private LinkedStack<String> forwardStack;
    private String currentPage;

    public BrowserHistory(String initialUrl) {
        validateUrl(initialUrl);
        this.backStack = new LinkedStack<>();
        this.forwardStack = new LinkedStack<>();
        this.currentPage = initialUrl;
    }

    private void validateUrl(String url) {
        if (url == null || !url.startsWith("https://")) {
            throw new IllegalArgumentException("Geçersiz adres: '" + url + "'. Adres null olamaz ve 'https://' ile başlamalıdır.");
        }
    }

    public void visit(String url) {
        validateUrl(url);
        backStack.push(currentPage);
        forwardStack.clear();
        currentPage = url;
    }

    public boolean back() {
        if (backStack.isEmpty()) {
            return false;
        }
        forwardStack.push(currentPage);
        currentPage = backStack.pop();
        return true;
    }

    public boolean forward() {
        if (forwardStack.isEmpty()) {
            return false;
        }
        backStack.push(currentPage);
        currentPage = forwardStack.pop();
        return true;
    }

    public void printState() {
        System.out.println("Aktif: " + currentPage + " | Geri: " + backStack + " | İleri: " + forwardStack);
    }
}