package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.NEo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48650NEo {
    public final C273418w A00 = AbstractC22354AkF.A0B();
    public final Map A01 = new ConcurrentHashMap();

    @NeverInline
    public C48650NEo() {
    }

    public static final UserFlowLogger A00(C48650NEo c48650NEo) {
        return AbstractC93744aC.A0O(c48650NEo.A00);
    }

    public void A01(String str, String str2) {
        C24750yX.A0G(str2, 1);
        Map map = this.A01;
        Number numberA0m = C18N.A0m(str, map);
        if (numberA0m != null) {
            UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A00);
            long jLongValue = numberA0m.longValue();
            userFlowLoggerA0O.flowMarkPoint(jLongValue, "error");
            AbstractC93744aC.A0O(this.A00).flowAnnotate(jLongValue, "error_type", str2);
            map.remove(str);
            AbstractC93744aC.A0O(this.A00).flowEndFail(jLongValue, "error", null);
        }
    }
}
