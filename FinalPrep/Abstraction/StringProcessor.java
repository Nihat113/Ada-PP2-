package FinalPrep.Abstraction;

public abstract class StringProcessor{

    private String text;

    public StringProcessor(String text){
        this.text = text;
    }

    public String getText(){
        return text;
    }

    public void setText(String text){
        this.text = text;
    }

    abstract void process();

    public static void display(String text){

        System.out.println();
    }


    public static void main(String[] args){ 

    }

    abstract class ReverseProcessor extends StringProcessor{

        ReverseProcessor(String text){
            super(text);
        }

        @Override
        void process(){
            setText(new StringBuilder(getText()).reverse().toString());
        }

    }

    abstract class UppercaseProcessor extends StringProcessor{

        UppercaseProcessor(String text){
            super(text);
        }
        @Override
        void process(){
            setText(new StringBuilder(getText()).reverse().toString());
        }
    }

    abstract class VowelCounter extends StringProcessor{

        private int size;
        VowelCounter(String text, int size){
            super(text);
            this.size = size;
        }

        public int setSize(int size){
            return this.size;
        }

        @Override
        void process(){
            size = getText().length();
        }
    }

}

