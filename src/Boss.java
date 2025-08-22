public class Boss extends GameEntity {
    private Weapon weapon;

    public Boss(int health, int damage)  {
        super(health, damage);
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public void printInfo(){
        System.out.println("Health: " + getHealth());
        System.out.println("Damage: " +  getDamage());
        System.out.println("Weapon Type: " + getWeapon());
    }
}
