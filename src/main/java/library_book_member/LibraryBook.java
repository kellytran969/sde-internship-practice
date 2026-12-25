package library_book_member;

public class LibraryBook {
    private Member borrower;
    private String bookTitle;

    /**
     * @param bookTitle book's title
     */
    public LibraryBook(String bookTitle) {
        this.bookTitle = bookTitle;
        this.borrower = null;
    }

    /**
     * To know title of a book.
     * 
     * @return book's title
     */
    public String bookTitle() {
        return this.bookTitle;
    }

    /**
     * Check whether a book is available to borrow.
     * 
     * @return true if book is available; false when someone already
     *         borrowed it
     */
    public boolean isAvailable() {
        if (this.borrower == null) {
            return true;
        }
        return false;
    }

    /**
     * Current borrower
     * 
     * @return borrower's member or null
     */
    public Member borrower() {
        return this.borrower;
    }

    /**
     * A member wants to borrow book.
     * 
     * @param member who want to borrow
     * @return true if borrow succeeds, update member to borrower;
     *         false if book is already borrowed, borrower unchanged
     */
    public boolean borrowBy(Member member) {
        if (this.borrower == null) {
            this.borrower = member;
            return true;
        }

        return false;
    }

    /**
     * A borrower wants to return book.
     * 
     * @param borrower who want to return book
     * @return true if return succeeds, update borrower to null;
     *         false if this brower doesn't match with input borrower,
     *         borrower unchanged
     */
    public boolean returnBy(Member borrower) {
        if (this.borrower == borrower) {
            this.borrower = null;
            return true;
        }

        return false;
    }

}
