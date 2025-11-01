package p000X;

import java.util.Map;
import java.util.Set;

/* renamed from: X.Mbd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47059Mbd {
    public static final boolean A00(NG9 ng9) {
        String strA03 = NQ1.A03(ng9.A07.A0O.A01);
        C99424kh c99424kh = ng9.A0D;
        if (strA03 == null) {
            C24750yX.A0G(c99424kh, 0);
            return true;
        }
        C24750yX.A0G(c99424kh, 0);
        BTQ btq = ng9.A07.A0I;
        if (((Set) btq.A02).contains(strA03)) {
            return true;
        }
        Object obj = ((Map) btq.A01).get(strA03);
        if (obj == null) {
            obj = true;
        }
        return AnonymousClass001.A1U(obj);
    }
}
