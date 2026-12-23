package com.ithema.work1;

public class manager extends Worker{
    private double bonus;
    public manager() {
    }
    public manager(int ID, String name, double salary, double bonus) {
        super(ID, name, salary);
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
    @Override
    public void work() {
        System.out.println(this.getName()+"经理的工作是管理奖金:"+this.getBonus()+"元。");
    }
}
