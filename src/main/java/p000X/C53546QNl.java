package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.QNl */
/* loaded from: classes10.dex */
public final class C53546QNl {
    public static final ConcurrentHashMap A03 = AbstractC50863Ofy.A15();
    public int A00;
    public int A01;
    public C4KU A02;

    public final C50924Oh6 A00(InterfaceC55951Rt7 interfaceC55951Rt7, C152267Aj c152267Aj, String str) {
        AbstractC93764aE.A13(str, c152267Aj, interfaceC55951Rt7);
        ConcurrentHashMap concurrentHashMap = A03;
        synchronized (concurrentHashMap) {
            PnN pnN = (PnN) concurrentHashMap.get(str);
            if (pnN != null) {
                concurrentHashMap.remove(str);
                return pnN.A00;
            }
            C4KU c4ku = this.A02;
            int i = this.A01;
            C52368Pm6 c52368Pm6 = new C52368Pm6();
            c52368Pm6.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            int i2 = this.A00;
            C24750yX.A0G(c4ku, 1);
            C50924Oh6 c50924Oh6 = new C50924Oh6();
            c50924Oh6.A06 = c4ku;
            c50924Oh6.A05 = c152267Aj;
            c50924Oh6.A03 = c52368Pm6;
            c50924Oh6.A02 = interfaceC55951Rt7;
            int iA00 = (C50924Oh6.A00(interfaceC55951Rt7) * i2) / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
            if (iA00 < 1) {
                iA00 = 1;
            }
            c50924Oh6.A00 = iA00;
            c50924Oh6.A09 = AbstractC50863Ofy.A15();
            int frameCount = c50924Oh6.A02.getFrameCount();
            C52369Pm7 c52369Pm7 = new C52369Pm7();
            c52369Pm7.A00 = frameCount;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c50924Oh6.A04 = c52369Pm7;
            c50924Oh6.A01 = -1;
            c50924Oh6.A07 = C05A.A0E();
            c50924Oh6.A08 = C18170lm.A00;
            c50924Oh6.A02(C50924Oh6.A00(c50924Oh6.A02));
            c50924Oh6.A0A = (int) (iA00 * 0.5f);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c50924Oh6;
        }
    }
}
