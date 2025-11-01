package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Jks, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41636Jks {
    public static final AtomicInteger A0B = AbstractC36437HSs.A16();
    public long A00;
    public long A01;
    public FbUserSession A02;
    public C95214d3 A03;
    public InterfaceC44261Kti A04;
    public JW4 A05;
    public QuickPerformanceLogger A06;
    public String A07;
    public List A08;
    public boolean A09;
    public boolean A0A;

    public static void A00(C41636Jks c41636Jks) {
        JW4 jw4;
        C44101wk c44101wk;
        synchronized (c41636Jks) {
            if (c41636Jks.A0A) {
                return;
            }
            c41636Jks.A0A = true;
            int iIncrementAndGet = A0B.incrementAndGet();
            QuickPerformanceLogger quickPerformanceLogger = c41636Jks.A06;
            quickPerformanceLogger.markerStart(9043996, iIncrementAndGet);
            C84793wt c84793wtAqW = c41636Jks.A04.AqW();
            quickPerformanceLogger.markerAnnotate(9043996, iIncrementAndGet, "store", "graph_service_query");
            quickPerformanceLogger.markerAnnotate(9043996, iIncrementAndGet, "query_name", c84793wtAqW.A03().A08);
            long j = c41636Jks.A00;
            if (j >= 0) {
                c84793wtAqW.A0C(j);
            }
            long j2 = c41636Jks.A01;
            if (j2 >= 0) {
                c84793wtAqW.A0B(j2);
            }
            c84793wtAqW.A0F(c41636Jks.A09);
            FbUserSession fbUserSession = c41636Jks.A02;
            C37814Hxw c37814Hxw = new C37814Hxw(iIncrementAndGet, 0, c41636Jks);
            synchronized (c41636Jks) {
                jw4 = c41636Jks.A05;
            }
            if (jw4 != null) {
                synchronized (jw4) {
                    c44101wk = jw4.A01;
                }
                if (c44101wk != null) {
                    EnumC46569MFw enumC46569MFw = EnumC46569MFw.DOWNLOADING_STATE;
                    EnumC36982HgW enumC36982HgW = EnumC36982HgW.UNSET;
                    if (c44101wk.A0V() != null) {
                        c44101wk.A0T(AbstractC22352AkD.A0U(new Object[]{enumC46569MFw, null, enumC36982HgW, null, null}, 0), "updateState:GraphQLRootQuerySection.updateState");
                    }
                    AbstractC90174Ip.A0L(c44101wk, C0RG.A01, null, false);
                }
            }
            C95214d3 c95214d3 = c41636Jks.A03;
            String str = c41636Jks.A07;
            C1E5 c1e5 = C1E5.A01;
            C1E6.A0E(c37814Hxw, c95214d3.A0B(fbUserSession, c84793wtAqW, c37814Hxw, str, c1e5), c1e5);
        }
    }
}
