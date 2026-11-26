package br.com.maintenance.model;

public class LocalizacaoSetor {
    private String building;
    private Integer floor;
    private String area;

    public LocalizacaoSetor() {}
    public String getBuilding() { return building; }
    public void setBuilding(String building) { this.building = building; }
    public Integer getFloor() { return floor; }
    public void setFloor(Integer floor) { this.floor = floor; }
    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }
}
