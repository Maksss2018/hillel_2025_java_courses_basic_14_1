 interface PrinterInterface {
  void print();
}

public class Printer{
    private static final String templateForValidParameters = """
            Користувач %s відправив повідомлення:
            %s
            """;
    private static final String templateForUnkownUser = """
            Анонімний Користувач відправив повідомлення:
            %s
            """;
    private static final String templateForUnknownUserWithNoText = """
            Опрацьовується пусте повідомлення від анонімного користувача...
            """;

    public static class Message implements PrinterInterface {
        private String sender;
        private String text;
        public Message(String newSender, String newText) {
            this.sender = newSender;
            this.text = newText;
        }
        public void print() {
            if(this.sender == null&&this.text!=null) {
                System.out.printf(templateForUnkownUser, this.text);
            }
            if(this.sender!=null&&this.text!=null) {
                System.out.printf(templateForValidParameters, this.sender, this.text);
            }
        };
        public String getSender(){
            return this.sender;
        }
        public String getText(){
            return this.text;
        }
        public void setSender(String sender){
            this.sender = sender;
        }
        public void setText(String text){
            this.sender = text;
        }
    }


}
