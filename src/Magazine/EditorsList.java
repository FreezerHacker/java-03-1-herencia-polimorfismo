package Magazine;

import java.util.ArrayList;

public class EditorsList{
    ArrayList<Editor> editorList = new ArrayList<Editor>();

    public Editor findEditor(String thedni) {
        for (Editor editor : editorList) {
            if (editor.dni.equals(thedni)){
                return editor;
            }
        }
        System.out.println("Any Editor with this DNI");
        return null;
    }

    public void addEditor(Editor editor) {
        editorList.add(editor);

    }

    public Editor removeEditor(String thedni) {
        for (Editor editor : editorList) {
            if (editor.dni.equals(thedni)){

                editorList.remove(editor);
                return editor;
            }
        }
        System.out.println("Any editor find with this DNI");
        return null;
    }

}
