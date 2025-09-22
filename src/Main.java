//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    int numToExamine = 2;
    int evenOdd = 1;
    evenOdd = numToExamine % 2;
    if (evenOdd == 0) {
        System.out.println(numToExamine + " is Even.");
    } else {
        System.out.println(numToExamine + " is Odd.");
    }
}
