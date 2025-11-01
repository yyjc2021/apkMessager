package p000X;

import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mhk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47415Mhk {
    public static final C46905MVr A00(C47993Mrj c47993Mrj, Object obj, String str, String str2, String str3, String str4, String str5, Map map, Set set) {
        if (set == null) {
            set = C18170lm.A00;
        }
        C46905MVr c46905MVr = new C46905MVr();
        c46905MVr.A02 = str;
        c46905MVr.A01 = obj;
        c46905MVr.A08 = set;
        c46905MVr.A00 = c47993Mrj;
        c46905MVr.A07 = map;
        c46905MVr.A03 = str2;
        c46905MVr.A04 = str3;
        c46905MVr.A05 = str4;
        c46905MVr.A06 = str5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46905MVr;
    }
}
