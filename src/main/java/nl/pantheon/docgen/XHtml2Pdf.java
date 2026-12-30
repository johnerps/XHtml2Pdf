
package nl.pantheon.docgen;


import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import com.openhtmltopdf.util.XRLog;

import java.io.OutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;


public class XHtml2Pdf {


    public static StringBuilder Html = new StringBuilder();


    private XHtml2Pdf() {}


    public static void main(String[] args) {

        System.out.println("\n\n--- Convert XHTML to PDF ---\n");

        if (args.length < 2) {
            System.out.println(
                "Usage: Arg 1 = Path to input html file (mandatory).\n" +
                "           2 = Path to output pdf file (mandatory).\n" +
                "           3 = Base path (optional, must be absolute like \"C:\\web\\html\").\n\n" +
                "Note:  Supports XHTML 1.0 only (2015 era)."
            );
            exit(0);
        }

        System.out.println("\nInput html file: " + args[0]);
        System.out.println("Output pdf file: " + args[1]);
        if (args.length > 2) {
            System.out.println("Base path:       " + args[2]);
        }
        System.out.println("\n");

        String html = "";

        try {
            html = new String(java.nio.file.Files.readAllBytes(java.nio.file.Paths.get(args[0]))
                                ,java.nio.charset.StandardCharsets.UTF_8);
        } catch (IOException e) {
            e.printStackTrace();
            exit(1);
        }

        htmlConvert(html, args[1], args.length > 2 ? args[2] : null);

        System.out.println("\n\n--- Done ---");

        exit(0);

    }


    public static void HtmlInit(final String initialHtml) {
        Html = new StringBuilder(initialHtml);
    }


    public static void HtmlInit(final StringBuilder initialHtml) {
        Html = new StringBuilder(initialHtml.toString());
    }


    public static void HtmlAppend(final String html) {
        Html.append(html);
    }


    public static void HtmlAppend(final StringBuilder html) {
        Html.append(html.toString());
    }


    public static void HtmlConvert(final String pdfPath, final String basePath) {
        htmlConvert(Html.toString(), pdfPath, basePath);
    }


    public static void HtmlConvert(final char[] pdfPath, final char[] basePath) {
        htmlConvert(new String(pdfPath), new String(basePath));
    }


    public static void SetLogOnlyWarnings() {
        XRLog.listRegisteredLoggers().forEach(name -> XRLog.setLevel(name, java.util.logging.Level.WARNING));
    }


    private static void htmlConvert(final String html, final String pdfPath) {
        htmlConvert(html, pdfPath, null);
    }


    private static void htmlConvert(final String html, final String pdfPath, final String basePath) {

        try (OutputStream os = new FileOutputStream(pdfPath)) {
            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.useFastMode();
            builder.withHtmlContent(html, basePath == null || basePath.length() == 0 ? null : new File(basePath).toURI().toString());
            builder.toStream(os);
            builder.run();
        } catch (IOException e) {
            e.printStackTrace();
            exit(1);
        }

    }


    private static void exit(final int code) {
        System.out.println("\n");
        System.exit(code);
    }


}
