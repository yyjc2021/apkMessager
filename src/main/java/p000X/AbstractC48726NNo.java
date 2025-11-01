package p000X;

import android.content.Context;
import com.facebook.orca.R;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* renamed from: X.NNo */
/* loaded from: classes9.dex */
public abstract class AbstractC48726NNo {
    public static final String A00(NG9 ng9) {
        Context context;
        int i;
        String strA0v = C18N.A0v(ng9.A0D.A00, 36874677961687464L);
        C24750yX.A0F(strA0v);
        if (C24750yX.areEqual(strA0v, "with_meta_pay")) {
            context = ng9.A00;
            i = R.string._name_removed__res_0x7f1401de;
        } else {
            C24750yX.areEqual(strA0v, "simple");
            context = ng9.A00;
            i = R.string._name_removed__res_0x7f1401dd;
        }
        return C18N.A0t(context, i);
    }

    public static final boolean A01(C48213Mw2 c48213Mw2, C99424kh c99424kh) {
        String strA0h = AbstractC44815L6u.A0h(c99424kh);
        return (C24750yX.areEqual(strA0h, AbstractC47050MbU.A00(C0RG.A00)) || C24750yX.areEqual(strA0h, AbstractC47050MbU.A00(C0RG.A01))) && NQC.A0B(c48213Mw2, c99424kh);
    }

    public static final boolean A02(C48213Mw2 c48213Mw2, C99424kh c99424kh, boolean z) {
        if (!C99424kh.A00(c99424kh, AbstractC99644l3.A0C, z) && !C99424kh.A00(c99424kh, AbstractC99644l3.A0D, z)) {
            return false;
        }
        List<BTS> list = (List) c48213Mw2.A0E.A00;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (BTS bts : list) {
            Object obj = bts.A00;
            if (obj == C0RG.A01 && bts.A01 == C0RG.A0u) {
                return true;
            }
            Integer num = C0RG.A00;
            if (obj == num && bts.A01 == C0RG.A0N) {
                return true;
            }
            if (obj == num && bts.A01 == C0RG.A0Y) {
                return true;
            }
        }
        return false;
    }

    public static final boolean A03(C48213Mw2 c48213Mw2, C99424kh c99424kh, boolean z) {
        if (!C99424kh.A00(c99424kh, AbstractC99644l3.A0C, z) && !C99424kh.A00(c99424kh, AbstractC99644l3.A0D, z)) {
            return false;
        }
        List<BTS> list = (List) c48213Mw2.A0E.A00;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (BTS bts : list) {
            Object obj = bts.A00;
            Integer num = C0RG.A00;
            if (obj == num && bts.A01 == C0RG.A01) {
                return true;
            }
            if (obj == num && bts.A01 == C0RG.A0Y) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A04(NG9 ng9) {
        boolean z;
        C99424kh c99424kh = ng9.A0D;
        C48213Mw2 c48213Mw2 = ng9.A07;
        boolean zA02 = NHH.A02(c48213Mw2, c99424kh);
        Map map = c48213Mw2.A04.A08;
        String strA0c = map != null ? AnonymousClass001.A0c("selectedFieldValue", map) : null;
        if (strA0c != null) {
            z = strA0c.length() == 0;
        }
        return (zA02 || z || !C18N.A1X(c99424kh.A00, 36311728010104649L)) ? false : true;
    }
}
