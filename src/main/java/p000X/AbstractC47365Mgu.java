package p000X;

import com.facebook.common.dextricks.OdexSchemeArtXdex;
import java.nio.charset.Charset;

/* renamed from: X.Mgu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47365Mgu {
    public static final String A00(String str, long j) {
        C24750yX.A0G(str, 0);
        Charset charset = AnonymousClass062.A05;
        int length = AbstractC93744aC.A1Z(str, charset).length;
        if (j <= 0) {
            j = OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_FINISHED;
        }
        while (length > j) {
            str = C24750yX.A05(str, 0, (int) (str.length() / (length / j)));
            length = AbstractC93744aC.A1Z(str, charset).length;
        }
        return str;
    }
}
