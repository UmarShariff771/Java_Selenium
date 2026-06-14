class fibonacci {
    public static void main(String[] args) {
        int number = 8;
        int a = 0;
        int b = 1;
        int temp;
        if (number == 1) {
            System.out.println(a);
        } else if (number == 2) {
            System.out.println(b);
        } else {
            System.out.println(a);
            System.out.println(b);
            int num = 3;
            while (number > num) {
                temp = a + b;
                System.out.println(temp);
                a = b;
                b = temp;
                num++;
            }
        }
    }
}