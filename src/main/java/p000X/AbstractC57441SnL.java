package p000X;

import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.SnL, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57441SnL {
    public static final C57102Sdt A00(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isDigit(str.charAt(i))) {
                return null;
            }
        }
        char[] charArray = str.toCharArray();
        C24750yX.A0C(charArray);
        ArrayList arrayListA0u = AnonymousClass001.A0u(charArray.length);
        for (char c : charArray) {
            int iDigit = Character.digit((int) c, 10);
            if (iDigit < 0) {
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0b("Char ", " is not a decimal digit", c));
            }
            arrayListA0u.add(String.valueOf(iDigit));
        }
        String strA0b = AbstractC12100Xa.A0b("", "", "", arrayListA0u, null, -1);
        C57102Sdt c57102Sdt = new C57102Sdt();
        c57102Sdt.A00 = strA0b;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57102Sdt;
    }
}
