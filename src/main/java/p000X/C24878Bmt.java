package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bmt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24878Bmt extends C1H4 {
    public static final long A01 = Double.doubleToRawLongBits(0.5d);
    public MigColorScheme A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        int iAw9 = this.A00.Aw9();
        Integer numValueOf = Integer.valueOf(iAw9);
        long j = A01;
        C41681s6 c41681s6 = c479229a.A06;
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s6, zA1b ? 1 : 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        AbstractC22355AkG.A1B(c1287564uA0K, AbstractC22359AkK.A0o(c1287564uA0K, c479229a, anonymousClass277, numValueOf, iAw9), anonymousClass277, j);
        return C2H5.A0Y(c41681s6, AbstractC165627oS.A0V(c41681s6), AbstractC165637oT.A0S(null, C0RG.A01, c1287564uA0K.A01()));
    }
}
