package p000X;

import com.facebook.common.dextricks.Constants;
import java.io.Reader;
import java.io.StringWriter;

/* renamed from: X.063, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class AnonymousClass063 {
    public static final String A00(Reader reader) {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED];
        while (true) {
            int i = reader.read(cArr);
            if (i < 0) {
                String string = stringWriter.toString();
                C24750yX.A0C(string);
                return string;
            }
            stringWriter.write(cArr, 0, i);
        }
    }
}
