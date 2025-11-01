package p000X;

import com.facebook.litho.annotations.Comparable;

/* loaded from: classes8.dex */
public final class IX3 extends AbstractC64162vT {

    @Comparable(type = 13)
    public InterfaceC44304KuP A00;

    @Comparable(type = 13)
    public C4JB A01;

    @Comparable(type = 13)
    public Runnable A02;

    @Comparable(type = 13)
    public String A03;

    @Comparable(type = 13)
    public String A04;

    @Comparable(type = 3)
    public boolean A05;

    @Comparable(type = 3)
    public boolean A06;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            Boolean boolValueOf = Boolean.valueOf(this.A05);
            Boolean bool = (Boolean) objArr[0];
            boolean zBooleanValue = bool.booleanValue();
            if (boolValueOf == null || !boolValueOf.equals(bool)) {
                boolValueOf = Boolean.valueOf(zBooleanValue);
            }
            this.A05 = boolValueOf.booleanValue();
            return;
        }
        if (i == 1) {
            Boolean boolValueOf2 = Boolean.valueOf(this.A06);
            Boolean bool2 = (Boolean) objArr[0];
            boolean zBooleanValue2 = bool2.booleanValue();
            if (boolValueOf2 == null || !boolValueOf2.equals(bool2)) {
                boolValueOf2 = Boolean.valueOf(zBooleanValue2);
            }
            this.A06 = boolValueOf2.booleanValue();
            return;
        }
        if (i == 2) {
            Boolean boolValueOf3 = Boolean.valueOf(this.A06);
            Object objA02 = this.A03;
            String strA03 = this.A04;
            C6J9 c6j9 = (C6J9) objArr[0];
            C24750yX.A0G(c6j9, 3);
            if (strA03 == null || !strA03.equals(c6j9.A03())) {
                strA03 = c6j9.A03();
                boolValueOf3 = true;
                objA02 = c6j9.A02("CoWatchContentRating");
            }
            this.A06 = boolValueOf3.booleanValue();
            this.A03 = (String) objA02;
            this.A04 = strA03;
        }
    }
}
