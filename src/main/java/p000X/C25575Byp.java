package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.Byp */
/* loaded from: classes6.dex */
public final class C25575Byp extends AbstractC64162vT {

    @Comparable(type = 13)
    public String A00;

    @Comparable(type = 13)
    public String A01;

    @Comparable(type = 3)
    public boolean A02;

    @Comparable(type = 3)
    public boolean A03;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            Boolean bool = (Boolean) objArr[0];
            String str = (String) objArr[1];
            this.A03 = bool.booleanValue();
            this.A00 = str;
            return;
        }
        if (i == 1) {
            this.A02 = AbstractC165617oR.A1b(objArr, 0);
        } else if (i == 2) {
            this.A01 = (String) objArr[0];
        }
    }
}
