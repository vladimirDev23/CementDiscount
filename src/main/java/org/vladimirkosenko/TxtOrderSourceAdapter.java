public class TxtOrderSourceAdapter extends AbstractFileOrderSource {

    @Override
    protected String[] splitLine(String line) {
        return line.split("\\|", -1);
      
    }
}



