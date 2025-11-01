package p000X;

import android.graphics.Color;
import java.util.Arrays;

/* loaded from: classes7.dex */
public abstract class GGL {
    public static final Integer A00(String str) {
        C24750yX.A0G(str, 0);
        try {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append('#');
            sbA0k.append(AbstractC93734aB.A18(str, 6));
            return Integer.valueOf(Color.parseColor(AnonymousClass001.A0e(C24750yX.A05(str, 0, 6), sbA0k)));
        } catch (Exception e) {
            C18960nH.A0H("ParsingExtensions", AbstractC10760Rg.A0Z("Failed to parse color: ", str), e);
            return null;
        }
    }

    public static final String A01(int i) {
        String strA0v = AbstractC93744aC.A0v("%08X", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
        return AbstractC10760Rg.A0Z(AbstractC93734aB.A18(strA0v, 2), C24750yX.A05(strA0v, 0, 2));
    }
}
