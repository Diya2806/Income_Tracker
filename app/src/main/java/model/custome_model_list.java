package model;

public class custome_model_list {
    private String name;
    private int ID;
    private String category;
    private String account;
    private String notes;
    private double amount;
    private String date;

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public custome_model_list(int ID,String name, String category,  String account, String notes, String date, double amount) {
        this.ID = ID;
        this.name = name;

        this.category = category;
        this.account = account;
        this.notes = notes;
        this.date = date;
        this.amount = amount;

    }
}
