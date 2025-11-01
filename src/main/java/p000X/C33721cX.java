package p000X;

import java.io.IOException;
import java.util.Arrays;

/* renamed from: X.1cX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C33721cX {
    public final C02I A00;

    public C33721cX(C02I c02i) {
        C24750yX.A0G(c02i, 1);
        this.A00 = c02i;
    }

    public void A00(String str) {
        C24750yX.A0G(str, 0);
        String strA1B = AbstractC066707j.A1B(str);
        if (strA1B != null) {
            try {
                this.A00.A03(strA1B);
            } catch (IOException e) {
                String str2 = String.format("Unable to load module %s for class %s", Arrays.copyOf(new Object[]{strA1B, str}, 2));
                C24750yX.A0C(str2);
                C18960nH.A0H("Voltron", str2, e);
                throw C18N.A0r(str2, e);
            }
        }
    }
}
