package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.JpM */
/* loaded from: classes8.dex */
public abstract class AbstractC41831JpM {
    public static final C17340kF A00 = new C17340kF(A00());

    public static final int A00() {
        long jFreeMemory = Runtime.getRuntime().freeMemory() / 1048576;
        long j = 200 * jFreeMemory;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C41868Jqo.A00();
        if (!mobileConfigUnsafeContext.Ac4(72339167814156550L)) {
            return Math.min(Math.max((int) j, 1), 2000);
        }
        int iA04 = (int) AbstractC066207a.A04(mobileConfigUnsafeContext.AxI(72620642790735920L), 200L, 2000L);
        float fA04 = AbstractC066207a.A04(mobileConfigUnsafeContext.AxI(72620642790801457L), 25L, 200L) / 100.0f;
        float f = jFreeMemory / (r11.totalMemory() / 1048576);
        if (f < 0.1f) {
            iA04 = Math.max(iA04 / 2, 200);
        } else if (f < 0.2f) {
            iA04 = Math.max((int) (iA04 * 0.75d), 400);
        }
        int i = (int) (iA04 * fA04);
        if (i < 200) {
            return 200;
        }
        if (i > 2000) {
            return 2000;
        }
        return i;
    }

    public static final I1T A01(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        return new I1T(c41681s6);
    }
}
