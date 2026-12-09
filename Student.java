public class Student {
    public static void main(String[] args) {
        class main {
            String name;
            double score;

            String calculateGrade() {
                if (score >= 80)
                    return "A";
                else if (score >= 70)
                    return "B";
                else if (score >= 60)
                    return "C";
                else if (score >= 50)
                    return "D";
                else
                    return "F";
            }
        }

        main student1 = new main();
        student1.name = "Alice";
        student1.score = 85;
        System.out.println(student1.name);
        System.out.println(student1.calculateGrade());
    }

}