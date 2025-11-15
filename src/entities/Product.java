package entities;

public  class  Product {
        private int id;
        private String name;
        private double price;
        private String type;
        private int qte;

    public Product() {
    }

    public Product(int id, String name, double price, String type, int qte) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.type=type;
            this.qte=qte;

        }
        public Product(String name, double price,String type,int qte) {
            this.name = name;
            this.price = price;
            this.type=type;
            this.qte=qte;

        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

    public int getQte() {
        return qte;
    }

    public void setQte(int qte) {
        this.qte = qte;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
        public boolean equals(Object o){
            if(this==o)
                return true;
            if(o==null)
                return false;
            if(getClass()!=o.getClass())
                return false;
            Product other=(Product) o;
            return (id==other.id);
        }


}
