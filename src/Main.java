//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    PrinterInterface someSender = new Printer.Message("Someone", "long long text");
    PrinterInterface anonimWithText = new Printer.Message(null, "short text");
    PrinterInterface noOneAndNothing = new Printer.Message(null, null) {
        public void print(){
                System.out.printf("""
            Опрацьовується пусте повідомлення від анонімного користувача...
            """);
        }
    };

    PrinterInterface[] arrayOfPrinters = {someSender,anonimWithText,noOneAndNothing};

    for(PrinterInterface printer : arrayOfPrinters){
        printer.print();
    }
}
