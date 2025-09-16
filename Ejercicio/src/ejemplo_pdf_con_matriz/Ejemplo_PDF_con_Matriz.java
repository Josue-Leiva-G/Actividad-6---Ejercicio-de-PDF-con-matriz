/*
 * Genera un PDF con una tabla de países, sus capitales y población (en millones)
 */
package ejemplo_pdf_con_matriz;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;

public class Ejemplo_PDF_con_Matriz {

    public static void main(String[] args) {
        try {
            // Crear documento
            Document documento = new Document();
            PdfWriter.getInstance(documento, new FileOutputStream("ejercicio_matriz.pdf"));
            documento.open();

            // Fuentes
            Font tituloFuente = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, BaseColor.BLACK);
            Font fuenteEncabezado = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.WHITE);
            Font fuenteCelda = FontFactory.getFont(FontFactory.HELVETICA, 12, BaseColor.BLACK);

            // Título
            Paragraph titulo = new Paragraph("Tabla de Países", tituloFuente);
            titulo.setAlignment(Element.ALIGN_CENTER);
            titulo.setSpacingAfter(25);
            documento.add(titulo);

            // Crear tabla con 3 columnas
            PdfPTable tabla = new PdfPTable(3);
            tabla.setWidthPercentage(100);
            tabla.setWidths(new float[]{3, 3, 2});

            // Colores
            BaseColor colorEncabezado = new BaseColor(76, 175, 80);   // Verde
            BaseColor colorFila1 = new BaseColor(232, 245, 233);     // Verde muy claro
            BaseColor colorFila2 = BaseColor.WHITE;
            BaseColor bordeCelda = new BaseColor(150, 150, 150);

            // Encabezados
            String[] encabezados = {"País", "Capital", "Población (millones)"};
            for (String encabezado : encabezados) {
                PdfPCell celda = new PdfPCell(new Paragraph(encabezado, fuenteEncabezado));
                celda.setBackgroundColor(colorEncabezado);
                celda.setHorizontalAlignment(Element.ALIGN_CENTER);
                celda.setVerticalAlignment(Element.ALIGN_MIDDLE);
                celda.setPadding(8);
                celda.setBorderWidth(1f);
                celda.setBorderColor(bordeCelda);
                tabla.addCell(celda);
            }

            // Datos de la matriz
            String[][] paises = {
                {"Guatemala", "Ciudad de Guatemala", "17"},
                {"México", "Ciudad de México", "126"},
                {"España", "Madrid", "47"},
                {"Japón", "Tokio", "125"}
            };

            // Agregar filas con colores alternos
            for (int i = 0; i < paises.length; i++) {
                BaseColor fondo = (i % 2 == 0) ? colorFila1 : colorFila2;
                for (String datos : paises[i]) {
                    PdfPCell celda = new PdfPCell(new Paragraph(datos, fuenteCelda));
                    celda.setBackgroundColor(fondo);
                    celda.setHorizontalAlignment(Element.ALIGN_CENTER);
                    celda.setVerticalAlignment(Element.ALIGN_MIDDLE);
                    celda.setPadding(6);
                    celda.setBorderWidth(1f);
                    celda.setBorderColor(bordeCelda);
                    tabla.addCell(celda);
                }
            }

            // Agregar tabla al documento
            documento.add(tabla);

            // Cerrar documento
            documento.close();
            System.out.println("PDF creado: ejercicio_matriz.pdf");

        } catch (DocumentException | FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}

