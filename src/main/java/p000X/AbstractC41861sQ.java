package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.zero.common.ZeroUrlRewriteRule;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.1sQ */
/* loaded from: classes2.dex */
public abstract class AbstractC41861sQ {
    public static C1O2 A00() {
        return A01((String) AbstractC272018e.A05(98317));
    }

    public static C1O2 A01(String str) {
        if (str.equals("normal")) {
            return C1O2.NORMAL;
        }
        if (str.equals("dialtone")) {
            return C1O2.DIALTONE;
        }
        throw AnonymousClass001.A0T("calling stringToType() with unsupported FbZeroToken.Type");
    }

    public static C30441Nv A02(ImmutableList immutableList) {
        C30441Nv c30441Nv = new C30441Nv();
        if (immutableList != null) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                ZeroUrlRewriteRule zeroUrlRewriteRule = (ZeroUrlRewriteRule) it.next();
                String str = zeroUrlRewriteRule.A02;
                String str2 = zeroUrlRewriteRule.A03;
                C68633Cc c68633Cc = new C68633Cc();
                c68633Cc.A00 = str;
                c68633Cc.A01 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c30441Nv.A00(c68633Cc);
            }
        }
        return c30441Nv;
    }

    public static String A03(String str) {
        if (str != null) {
            if (!str.startsWith("2,")) {
                return str;
            }
            String[] strArrSplit = str.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            if (strArrSplit.length == 3) {
                return strArrSplit[1];
            }
        }
        return "";
    }
}
