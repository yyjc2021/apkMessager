package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.Map;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.N4k, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48422N4k {
    public static void A00(NG9 ng9, C48389N2c c48389N2c) {
        A01(ng9, c48389N2c.A01());
    }

    public static final void A01(NG9 ng9, MYN myn) {
        if (ng9 != null) {
            if (!C18N.A1V(C1DO.A0A, ng9.A0D.A00, 36311727999487700L)) {
                NOT.A00().A07(ng9.A01, myn.A00());
                return;
            }
            String strA0Z = myn.A0E;
            C24750yX.A0Q(0, strA0Z, "_V2");
            if (!strA0Z.endsWith("_V2")) {
                strA0Z = AbstractC10760Rg.A0Z(strA0Z, "_V2");
            }
            String strValueOf = String.valueOf(myn.A0D);
            Map map = myn.A0H;
            ImmutableMap immutableMapCopyOf = map != null ? ImmutableMap.copyOf(map) : null;
            NHE.A01(new C46101LqC(0, Integer.valueOf(myn.A00), 0, Long.valueOf(myn.A01), null, null, myn.A09, null, null, myn.A0A, immutableMapCopyOf, myn.A0K), ng9, null, strA0Z, strValueOf);
        }
    }
}
