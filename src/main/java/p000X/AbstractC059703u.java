package p000X;

import android.util.JsonWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;

/* renamed from: X.03u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC059703u {
    public static final String A00(Throwable th) {
        if (th == null) {
            return "";
        }
        try {
            StringWriter stringWriter = new StringWriter();
            try {
                PrintWriter printWriter = new PrintWriter((Writer) stringWriter, true);
                try {
                    th.printStackTrace(printWriter);
                    printWriter.close();
                    String string = stringWriter.toString();
                    C24750yX.A0C(string);
                    stringWriter.close();
                    return string;
                } finally {
                }
            } finally {
            }
        } catch (IOException e) {
            throw AnonymousClass001.A0U(e);
        } catch (NullPointerException unused) {
            return "";
        }
    }

    public static final Throwable A01(Class cls, Throwable th) {
        while (th != null) {
            if (cls.isInstance(th)) {
                return th;
            }
            th = th.getCause();
        }
        return null;
    }

    public static final void A02(JsonWriter jsonWriter, Throwable th) throws IOException {
        jsonWriter.beginObject();
        jsonWriter.name("excls").value(AnonymousClass001.A0Y(th));
        jsonWriter.name("msg").value(th.getMessage());
        jsonWriter.name("stack");
        jsonWriter.beginArray();
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            jsonWriter.beginObject();
            jsonWriter.name("cls").value(stackTraceElement.getClassName());
            jsonWriter.name("method").value(stackTraceElement.getMethodName());
            jsonWriter.name("ln").value(stackTraceElement.getLineNumber());
            jsonWriter.endObject();
        }
        jsonWriter.endArray();
        Throwable cause = th.getCause();
        if (cause != null) {
            jsonWriter.name("cause");
            A02(jsonWriter, cause);
        }
        jsonWriter.endObject();
    }
}
