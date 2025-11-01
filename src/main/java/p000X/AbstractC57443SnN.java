package p000X;

import android.util.Base64;
import redex.C$StoreFenceHelper;

/* renamed from: X.SnN, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57443SnN {
    public static final C57321SlK A00(Integer num, String str, String str2, String str3, String str4) {
        C57321SlK c57321SlK = new C57321SlK();
        c57321SlK.A01 = false;
        c57321SlK.A02 = null;
        c57321SlK.A05 = null;
        c57321SlK.A03 = null;
        c57321SlK.A04 = null;
        c57321SlK.A00 = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (str == null || str2 == null || str3 == null || str4 == null || !(num == null || num.intValue() == 1)) {
            return c57321SlK;
        }
        byte[] bArrDecode = Base64.decode(str, 8);
        byte[] bArrDecode2 = Base64.decode(str2, 8);
        byte[] bArrDecode3 = Base64.decode(str3, 8);
        byte[] bArrDecode4 = Base64.decode(str4, 8);
        C57321SlK c57321SlK2 = new C57321SlK();
        c57321SlK2.A01 = true;
        c57321SlK2.A02 = bArrDecode;
        c57321SlK2.A05 = bArrDecode2;
        c57321SlK2.A03 = bArrDecode3;
        c57321SlK2.A04 = bArrDecode4;
        c57321SlK2.A00 = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57321SlK2;
    }
}
