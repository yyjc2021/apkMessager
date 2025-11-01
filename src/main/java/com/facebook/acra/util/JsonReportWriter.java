package com.facebook.acra.util;

import android.util.JsonWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import p000X.AnonymousClass001;
import p000X.C18960nH;

/* loaded from: classes.dex */
public class JsonReportWriter {
    public static String LOG_TAG = "JsonReportWriter";

    public static void writeJsonReport(Map map, Map map2, OutputStream outputStream) throws IOException {
        JsonWriter jsonWriter = new JsonWriter(new OutputStreamWriter(outputStream, "UTF-8"));
        jsonWriter.setIndent("  ");
        jsonWriter.beginObject();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (entryA13.getValue() == null) {
                C18960nH.A0N(LOG_TAG, "Ignoring NULL Field %s", entryA13.getKey());
            } else {
                jsonWriter.name(AnonymousClass001.A0j(entryA13)).value(AnonymousClass001.A0i(entryA13));
            }
        }
        Iterator itA122 = AnonymousClass001.A12(map2);
        while (itA122.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA122);
            entryA132.getKey();
            entryA132.getValue();
            InputStreamField inputStreamField = (InputStreamField) entryA132.getValue();
            InputStream inputStream = inputStreamField.mInputStream;
            if (inputStream instanceof FileInputStream) {
                ((FileInputStream) inputStream).getChannel().position(0L);
            }
            try {
                jsonWriter.name(AnonymousClass001.A0j(entryA132)).value(AttachmentUtil.loadAttachment(inputStream, (int) inputStreamField.mLength));
            } catch (Throwable th) {
                jsonWriter.name(AnonymousClass001.A0j(entryA132)).value("");
                C18960nH.A0L(LOG_TAG, "Attachment skipped len %d ", th, Long.valueOf(inputStreamField.mLength));
            }
        }
        jsonWriter.endObject();
        jsonWriter.close();
    }

    public static boolean writeGzipJsonReport(Map map, Map map2, File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        System.currentTimeMillis();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                writeGzipJsonReport(map, map2, fileOutputStream);
                fileOutputStream.close();
                System.currentTimeMillis();
                file.length();
                return true;
            } finally {
            }
        } catch (IOException e) {
            C18960nH.A0K(LOG_TAG, "Could not write report %s", e, file.getPath());
            return false;
        }
    }

    public static void writeGzipJsonReport(Map map, Map map2, OutputStream outputStream) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
        try {
            writeJsonReport(map, map2, gZIPOutputStream);
            gZIPOutputStream.close();
        } catch (Throwable th) {
            try {
                gZIPOutputStream.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }
}
