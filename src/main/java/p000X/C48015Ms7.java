package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.Ms7, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48015Ms7 {
    public MYG A00;
    public NjK A01;
    public QuickPerformanceLogger A02;

    public static final NiJ A00(C48015Ms7 c48015Ms7, InterfaceC44080Kql interfaceC44080Kql, OW7 ow7, C48168MvA c48168MvA, String str) throws Exception {
        int iHashCode = C18O.A0e().hashCode();
        c48015Ms7.A02.markerStart(22414396, iHashCode);
        AtomicReference atomicReference = new AtomicReference();
        c48015Ms7.A00.A00(new LVv(c48015Ms7, interfaceC44080Kql, ow7, c48168MvA, atomicReference, iHashCode), str);
        return new NiJ(c48015Ms7, atomicReference, iHashCode);
    }
}
