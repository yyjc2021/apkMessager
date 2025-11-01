package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.4UX, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4UX {
    public int A00;
    public AbstractC72713Vx A01;
    public AbstractC65052x4 A02;
    public C92184Sr[] A03;

    public static C4UX A00(AbstractC72713Vx abstractC72713Vx, AbstractC65052x4 abstractC65052x4, AbstractC65082x7[] abstractC65082x7Arr) {
        int iA0F = abstractC65052x4.A0F();
        C92184Sr[] c92184SrArr = new C92184Sr[iA0F];
        for (int i = 0; i < iA0F; i++) {
            C1085257t c1085257tA0H = abstractC65052x4.A0H(i);
            C72703Vw c72703VwA05 = abstractC72713Vx.A05(c1085257tA0H);
            AbstractC65082x7 abstractC65082x7 = abstractC65082x7Arr == null ? null : abstractC65082x7Arr[i];
            C92184Sr c92184Sr = new C92184Sr();
            c92184Sr.A01 = c1085257tA0H;
            c92184Sr.A02 = abstractC65082x7;
            c92184Sr.A00 = c72703VwA05;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c92184SrArr[i] = c92184Sr;
        }
        C4UX c4ux = new C4UX();
        c4ux.A01 = abstractC72713Vx;
        c4ux.A02 = abstractC65052x4;
        c4ux.A03 = c92184SrArr;
        c4ux.A00 = iA0F;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4ux;
    }

    public String toString() {
        return this.A02.toString();
    }
}
