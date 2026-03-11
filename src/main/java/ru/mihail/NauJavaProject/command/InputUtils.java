package ru.mihail.NauJavaProject.command;

public final class InputUtils {

    private InputUtils(){
    }

    public static boolean isIdValid(String id){
        if(id == null || id.isEmpty()){
            return false;
        }

        try{
            Long bookId = Long.parseLong(id);
            return bookId > 0;
        } catch (NumberFormatException e){
            return false;
        }
    }

    public static boolean isTitleValid(String title){
        return !(title == null || title.trim().isEmpty());
    }

    public static boolean isPagesCountValid(String pagesCount){
        if (pagesCount == null || pagesCount.trim().isEmpty()){
            return false;
        }

        try{
            int bookPagesCount = Integer.parseInt(pagesCount);
            return bookPagesCount > 0;
        } catch (NumberFormatException e){
            return false;
        }
    }
}
