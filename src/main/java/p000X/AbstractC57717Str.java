package p000X;

import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Str */
/* loaded from: classes11.dex */
public abstract class AbstractC57717Str {
    public static SRB A00(TGZ tgz, Integer num, Long l, Long l2, String str, Map map) {
        String strA0Z = l == null ? AbstractC10760Rg.A0Z("", " eventMillis") : "";
        if (l2 == null) {
            strA0Z = AbstractC10760Rg.A0Z(strA0Z, " uptimeMillis");
        }
        if (!strA0Z.isEmpty()) {
            throw C18O.A0W("Missing required properties:", strA0Z);
        }
        long jLongValue = l.longValue();
        long jLongValue2 = l2.longValue();
        SRB srb = new SRB();
        srb.A04 = str;
        srb.A03 = num;
        srb.A02 = tgz;
        srb.A00 = jLongValue;
        srb.A01 = jLongValue2;
        srb.A05 = map;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return srb;
    }
}
