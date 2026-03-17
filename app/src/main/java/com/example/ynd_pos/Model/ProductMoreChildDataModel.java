package com.example.ynd_pos.Model;

public class ProductMoreChildDataModel {

    long idProductMore;
    String titleProduct;
    double priceProductMore;
    Boolean checkStatusProductMore;

    public ProductMoreChildDataModel(long idProductMore, String titleProduct, double priceProductMore, Boolean checkStatusProductMore) {
//        this.idProductMore = idProductMore;
//        this.titleProduct = titleProduct;
//        this.priceProductMore = priceProductMore;
//        this.checkStatusProductMore = checkStatusProductMore;
        this.setIdProductMore(idProductMore);
        this.setTitleProduct(titleProduct);
        this.setPriceProductMore(priceProductMore);
        this.setCheckStatusProductMore(checkStatusProductMore);
    }

    public long getIdProductMore() {
        return idProductMore;
    }

    public void setIdProductMore(long idProductMore) {
        this.idProductMore = idProductMore;
    }

    public String getTitleProduct() {
        return titleProduct;
    }

    public void setTitleProduct(String titleProduct) {
        this.titleProduct = titleProduct;
    }

    public double getPriceProductMore() {
        return priceProductMore;
    }

    public void setPriceProductMore(double priceProductMore) {
        this.priceProductMore = priceProductMore;
    }

    public Boolean getCheckStatusProductMore() {
        return checkStatusProductMore;
    }

    public void setCheckStatusProductMore(Boolean checkStatusProductMore) {
        this.checkStatusProductMore = checkStatusProductMore;
    }

}
