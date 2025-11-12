public class Victima {

 // 0 no, 1 si

    private String PassengerId;
    private String Survived;
    private String Pclass;
    private String  Name;
    private String Sex;
    private double Age;
    private String SibSp;
    private String Parch;
    private String Ticket;
    private String Fare;
    private String Cabin;
    private String Embarked;


    public Victima(String passengerId, String survived, String pclass, String name, String sex, String age, String sibSp, String parch, String ticket, String fare, String cabin, String embarked) {
        PassengerId = passengerId;
        Survived = survived;
        Pclass = pclass;
        Name = name;
        Sex = sex;
        this.setAge(age);
        SibSp = sibSp;
        Parch = parch;
        Ticket = ticket;
        Fare = fare;
        Cabin = cabin;
        Embarked = embarked;
    }

    @Override
    public String toString() {
        return "Victima{" +
                "PassengerId='" + PassengerId + '\'' +
                ", Survived='" + Survived + '\'' +
                ", Pclass='" + Pclass + '\'' +
                ", Name='" + Name + '\'' +
                ", Sex='" + Sex + '\'' +
                ", Age='" + Age + '\'' +
                ", SibSp='" + SibSp + '\'' +
                ", Parch='" + Parch + '\'' +
                ", Ticket='" + Ticket + '\'' +
                ", Fare='" + Fare + '\'' +
                ", Cabin='" + Cabin + '\'' +
                ", Embarked='" + Embarked + '\'' +
                '}';
    }


    public String getSurvived() {
        return Survived;
    }

    public void setSurvived(String survived) {
        Survived = survived;
    }

    public String getPassengerId() {
        return PassengerId;
    }

    public void setPassengerId(String passengerId) {
        PassengerId = passengerId;
    }

    public String getPclass() {
        return Pclass;
    }

    public void setPclass(String pclass) {
        Pclass = pclass;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getSex() {
        return Sex;
    }

    public void setSex(String sex) {
        Sex = sex;
    }

    public Double getAge() {
        return Age;
    }

    public void setAge(String age) {
        if (age.isEmpty() || age.isBlank()) {
            Age = 0;
        } else {
            Age = Double.parseDouble(age);
        }
    }

    public String getSibSp() {
        return SibSp;
    }

    public void setSibSp(String sibSp) {
        SibSp = sibSp;
    }

    public String getParch() {
        return Parch;
    }

    public void setParch(String parch) {
        Parch = parch;
    }

    public String getTicket() {
        return Ticket;
    }

    public void setTicket(String ticket) {
        Ticket = ticket;
    }

    public String getFare() {
        return Fare;
    }

    public void setFare(String fare) {
        Fare = fare;
    }

    public String getCabin() {
        return Cabin;
    }

    public void setCabin(String cabin) {
        Cabin = cabin;
    }

    public String getEmbarked() {
        return Embarked;
    }

    public void setEmbarked(String embarked) {
        Embarked = embarked;
    }

}
