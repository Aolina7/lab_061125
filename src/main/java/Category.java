public class Category {
    public String name;
    public String img;
    public String comment;

    public Category(String name) {
        this.name = name; // this - ссылка на текущий объект(public class Category {), с которым мы работаем // . - оператор доступа

    }

    public void setName() {
        this.name = name;
    }

    public void setImg() {
        this.img = img;
    }

    public void setComment() {
        this.comment = comment;
    }
}
