package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.Amo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22510Amo extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 13)
    public C40193J4h A01;

    @Comparable(type = 13)
    public String A02;

    @Comparable(type = 3)
    public boolean A03;

    @Comparable(type = 3)
    public boolean A04;

    @Comparable(type = 3)
    public boolean A05;

    @Comparable(type = 3)
    public boolean A06;

    @Comparable(type = 3)
    public boolean A07;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    @Override // p000X.AbstractC64162vT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(C52122Sr c52122Sr) {
        boolean z;
        boolean z2;
        Boolean boolValueOf;
        Object[] objArr = c52122Sr.A01;
        switch (c52122Sr.A00) {
            case 0:
                z2 = !AbstractC22359AkK.A1Y(Boolean.valueOf(this.A05));
                boolValueOf = Boolean.valueOf(z2);
                this.A05 = boolValueOf.booleanValue();
                break;
            case 1:
                boolValueOf = false;
                this.A05 = boolValueOf.booleanValue();
                break;
            case 2:
                z2 = true;
                boolValueOf = Boolean.valueOf(z2);
                this.A05 = boolValueOf.booleanValue();
                break;
            case 3:
                boolean z3 = this.A04;
                if (Boolean.valueOf(z3) != null) {
                    z = z3 ? false : true;
                }
                this.A04 = Boolean.valueOf(z).booleanValue();
                break;
            case 4:
                this.A06 = AbstractC165617oR.A1b(objArr, 0);
                break;
            case 5:
                this.A07 = AbstractC165617oR.A1b(objArr, 0);
                break;
            case 6:
                Boolean boolValueOf2 = Boolean.valueOf(this.A03);
                int iA01 = AnonymousClass001.A01(objArr[0]);
                boolean zA1O = AnonymousClass001.A1O(iA01);
                if (boolValueOf2 == null || !boolValueOf2.equals(Boolean.valueOf(zA1O))) {
                    boolValueOf2 = Boolean.valueOf(iA01 == 0);
                }
                this.A03 = boolValueOf2.booleanValue();
                break;
            case 7:
                this.A00 = AnonymousClass001.A01(objArr[0]);
                break;
            case 8:
                String str = this.A02;
                String strA0w = AbstractC22356AkH.A0w(objArr[0]);
                if (!strA0w.equals(str)) {
                    str = strA0w;
                }
                this.A02 = str;
                break;
        }
    }
}
