package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Bdo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24315Bdo extends C1H4 {
    public NG9 A00;
    public Object A01;
    public Function1 A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0Q = AbstractC22361AkM.A0Q(C0RG.A08, zA1b ? 1 : 0, AbstractC165627oS.A0G());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00((C1GB) this.A02.invoke(this.A01));
        c2h4A0V.A00(AbstractC41926Jrr.A02(this.A00, c2h4A0V.A00, AbstractC165627oS.A0E(), this.A03));
        return C2H5.A0b(c41681s6, c2h4A0V, c29xA0Q);
    }
}
