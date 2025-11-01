package p000X;

import com.facebook.litho.annotations.Comparable;

/* loaded from: classes8.dex */
public final class IWY extends AbstractC64162vT {

    @Comparable(type = 3)
    public boolean A00;

    @Comparable(type = 3)
    public boolean A01;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            NM5 nm5 = (NM5) objArr[1];
            C24750yX.A0G(nm5, 2);
            NM5.A02(nm5, null, null);
            this.A00 = true;
            return;
        }
        if (i == 1) {
            Runnable runnable = (Runnable) objArr[0];
            C1CI c1ci = (C1CI) objArr[1];
            C24750yX.A0H(runnable, 1, c1ci);
            c1ci.A06(new RunnableC42948KSa(runnable));
            this.A01 = true;
        }
    }
}
