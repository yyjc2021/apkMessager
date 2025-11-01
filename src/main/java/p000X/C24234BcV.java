package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.BcV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24234BcV extends C1H4 {
    public MigColorScheme A00;
    public E8T A01;
    public boolean A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        C24750yX.A0G(c479229a, 0);
        C120685mW c120685mW = new C120685mW();
        C41681s6 c41681s6 = c479229a.A06;
        C24750yX.A0C(AbstractC165607oQ.A09(c41681s6));
        if (this.A02) {
            c120685mW.A03(AbstractC480029j.A08(c479229a, 2132021748));
            i = 2132021746;
        } else {
            c120685mW.A03(AbstractC480029j.A08(c479229a, 2132021746));
            i = 2132021748;
        }
        c120685mW.A03(AbstractC480029j.A08(c479229a, i));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        ImmutableList immutableListA00 = c120685mW.A00();
        MigColorScheme migColorScheme = this.A00;
        C57162hE c57162hEA0Q = AbstractC22352AkD.A0Q();
        E8T e8t = this.A01;
        C29Y c29y = C29X.A02;
        return AbstractC22354AkF.A0Y(new C120725mb(c57162hEA0Q, AbstractC165637oT.A0P(null, C0RG.A00, 0), EnumC44251wz.A04, null, migColorScheme, EnumC120715ma.A03, e8t, immutableListA00, 0, true, false, false), c41681s6, c2h4A0V);
    }
}
