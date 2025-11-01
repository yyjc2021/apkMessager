package p000X;

import com.facebook.common.dextricks.OdexSchemeArtXdex;
import java.text.StringCharacterIterator;
import java.util.Locale;

/* renamed from: X.CdT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26438CdT {
    public static String A00(long j) {
        long jAbs;
        if (j == Long.MIN_VALUE) {
            jAbs = Long.MAX_VALUE;
        } else {
            jAbs = Math.abs(j);
            if (jAbs < OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED) {
                return AbstractC10760Rg.A0K(j, "B");
            }
        }
        StringCharacterIterator stringCharacterIterator = new StringCharacterIterator("KMGTPE");
        int i = 40;
        long j2 = jAbs;
        while (jAbs > (1152865209611504844 >> i)) {
            j2 >>= 10;
            stringCharacterIterator.next();
            i -= 10;
            if (i < 0) {
                break;
            }
        }
        return String.format(Locale.ENGLISH, "%.1f%cB", Double.valueOf((j2 * Long.signum(j)) / 1024.0d), Character.valueOf(stringCharacterIterator.current()));
    }
}
