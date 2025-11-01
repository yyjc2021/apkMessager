package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.7vj */
/* loaded from: classes5.dex */
public final class C169307vj {
    public final C273418w A01 = C273518x.A00(16494);
    public final C273418w A00 = C273518x.A00(131160);
    public final AtomicBoolean A03 = new AtomicBoolean();
    public final Map A02 = new LinkedHashMap();

    @NeverInline
    public static final void A00(C169307vj c169307vj, String str, int i) {
        C273418w c273418w = c169307vj.A01;
        if (C273418w.A0C(c273418w).isMarkerOn(730604276, i)) {
            C273418w.A0C(c273418w).markerPoint(730604276, i, str);
        }
    }

    public final void A01(InterfaceC164647mX interfaceC164647mX, String str) {
        C5W2 c5w2;
        String str2;
        if (this.A03.get() && (interfaceC164647mX instanceof C5W2) && (str2 = (c5w2 = (C5W2) interfaceC164647mX).A0A) != null) {
            String str3 = c5w2.A03;
            long jA00 = C273418w.A00(this.A00);
            Long lValueOf = Long.valueOf(jA00);
            int iHashCode = str2.hashCode();
            C273418w c273418w = this.A01;
            if (!C273418w.A0C(c273418w).isMarkerOn(730604276, iHashCode)) {
                Map map = this.A02;
                C9HJ c9hj = new C9HJ();
                c9hj.A04 = "user_message";
                c9hj.A02 = str3;
                c9hj.A03 = str;
                c9hj.A01 = str2;
                c9hj.A00 = iHashCode;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                map.put(str2, c9hj);
                C0M4 c0m4 = c273418w.A00;
                Object obj = c0m4.get();
                if (str != null) {
                    AbstractC85643yp.A00((QuickPerformanceLogger) obj, new C85633yo(str, true), TimeUnit.NANOSECONDS, 730604276, iHashCode, -1L, true);
                } else {
                    ((LightweightQuickPerformanceLogger) obj).markerStartWithCancelPolicy(730604276, true, iHashCode);
                }
                if (lValueOf != null) {
                    String strA00 = AbstractC50862Ofx.A00(11);
                    String strValueOf = String.valueOf(jA00);
                    if (C273418w.A0C(c273418w).isMarkerOn(730604276, iHashCode) && strValueOf != null) {
                        C18N.A0W(c0m4).markerAnnotate(730604276, iHashCode, strA00, strValueOf);
                    }
                }
            }
            AbstractC85643yp.A01(C273418w.A0C(c273418w), C0RG.A00, "default_id", TimeUnit.NANOSECONDS, 730604276, iHashCode);
            A00(this, "flow_user_message_start", iHashCode);
            if (C273418w.A0C(c273418w).isMarkerOn(730604276, iHashCode)) {
                C273418w.A0C(c273418w).markerAnnotate(730604276, iHashCode, "user_offline_threading_id", str2);
            }
            C273418w.A0C(c273418w).isMarkerOn(730604276, iHashCode);
        }
    }
}
