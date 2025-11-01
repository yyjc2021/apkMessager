package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.ILz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38454ILz extends C1H4 {
    public KP3 A00;
    public Function1 A01;
    public C0WF A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C42023Ju0 c42023Ju0 = (C42023Ju0) AbstractC51082Nu.A00(c479229a, this.A02);
        EnumC40033Iyx enumC40033Iyx = c42023Ju0.A07;
        Integer numA0B = enumC40033Iyx != null ? AbstractC42038JuL.A0B(c479229a, enumC40033Iyx, null) : null;
        Object objA06 = c42023Ju0.A01;
        if (objA06 == null) {
            objA06 = numA0B != null ? AbstractC22352AkD.A06(numA0B.intValue()) : null;
        }
        boolean z = c42023Ju0.A0F;
        C2JI.A00(c479229a, C43754Kkc.A00(objA06, this, 28), new Object[]{objA06});
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (z) {
            c2h4A0V.A00(new IOZ(c42023Ju0, this.A00));
        }
        return AbstractC165617oR.A0H((C1GB) this.A01.invoke(this.A00), c41681s6, c2h4A0V);
    }
}
