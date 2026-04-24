import ghidra.app.script.GhidraScript;
import ghidra.app.util.exporter.CppExporter;
import java.io.File;

public class Decompile extends GhidraScript {
    @Override
    public void run() throws Exception {
        // This saves the .c file in your current home directory
        File output = new File("/home/codespace/busybox_decompiled.c");
        CppExporter exporter = new CppExporter();
        exporter.export(output, currentProgram, null, monitor);
        println("DECOMPILATION SUCCESS! File saved to: " + output.getAbsolutePath());
    }
}
