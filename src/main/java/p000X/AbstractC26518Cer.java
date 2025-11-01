package p000X;

import com.facebook.common.util.StringLocaleUtil;
import java.text.StringCharacterIterator;

/* renamed from: X.Cer, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26518Cer {
    public static final String A00(long j) {
        Object[] objArrA1a;
        String str;
        if (j == Long.MIN_VALUE) {
            j++;
        }
        long jAbs = Math.abs(j);
        if (0 > jAbs || jAbs >= 1000) {
            StringCharacterIterator stringCharacterIterator = new StringCharacterIterator("KMGTPE");
            while (jAbs >= 1000000) {
                jAbs = AbstractC93734aB.A07(jAbs);
                stringCharacterIterator.next();
            }
            objArrA1a = new Object[]{Float.valueOf(jAbs / 1000.0f), Character.valueOf(stringCharacterIterator.current())};
            str = "%.1f %cB";
        } else {
            objArrA1a = C18N.A1a(jAbs);
            str = "%d b";
        }
        return StringLocaleUtil.A00(str, objArrA1a);
    }
}
