package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3kx */
/* loaded from: classes3.dex */
public final class C78593kx {
    public final C273418w A01 = C273518x.A00(65663);
    public final C273418w A05 = C273318u.A00(67220);
    public final C273418w A02 = C273518x.A00(67219);
    public final C273418w A03 = C273518x.A00(82167);
    public final C273418w A00 = C273518x.A00(131160);
    public final C273418w A04 = C273318u.A00(67914);

    @NeverInline
    public static final long A00(C78593kx c78593kx) {
        return C273418w.A0B(c78593kx.A01).AxM(AbstractC462821t.A01((C462721s) C273418w.A0D(c78593kx.A05), C1DM.A6R), -1L);
    }

    @NeverInline
    public static final long A01(C78593kx c78593kx) {
        InterfaceC90164Io interfaceC90164IoA06 = ((AnonymousClass223) c78593kx.A02.A00.get()).A06();
        C1DO c1do = C1DO.A07;
        C24750yX.A0D(c1do);
        return ((MobileConfigUnsafeContext) interfaceC90164IoA06).AxU(c1do, 36597201588719305L) * 60000;
    }

    @NeverInline
    public static final void A02(C78593kx c78593kx, long j) {
        C48c c48cA0A = C273418w.A0A(c78593kx.A01);
        c48cA0A.CkB(AbstractC462821t.A01((C462721s) C273418w.A0D(c78593kx.A05), C1DM.A6R), j);
        c48cA0A.commitImmediately();
    }
}
