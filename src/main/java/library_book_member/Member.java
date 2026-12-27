package library_book_member;

public class Member {
    private String name;

    /**
     * @param name name of member
     */
    public Member(String name) {
        this.name = name;
    }

    /**
     * Name of member.
     * 
     * @return name of member
     */
    public String getName() {
        return this.name;
    }

    /**
     * Member borrows book from library.
     * 
     * @param book book to borrow
     * @return true if borrow succeeds, makes this member book borrower;
     *         false if book is already borrowed, leaves borrower unchanged
     */
    public boolean borrowBook(LibraryBook book) {
        return book.borrowBy(this);
    }

    /**
     * Member returns book to library.
     * 
     * @param book book to return
     * @return true if return succeeds, clears borrower;
     *         false if it is not the borrowing member who returns it, leaves
     *         borrower unchanged
     */
    public boolean returnBook(LibraryBook book) {
        return book.returnBy(this);
    }

}