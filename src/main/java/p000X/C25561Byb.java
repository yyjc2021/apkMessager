package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.Byb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25561Byb extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 3)
    public boolean A01;

    @Comparable(type = 3)
    public boolean A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        int i = c52122Sr.A00;
        if (i != 0) {
            if (i == 1) {
                this.A01 = false;
            }
        } else {
            Integer numValueOf = Integer.valueOf(this.A00);
            Integer numValueOf2 = Integer.valueOf(numValueOf != null ? numValueOf.intValue() + 1 : 1);
            this.A01 = true;
            this.A00 = numValueOf2.intValue();
            this.A02 = true;
        }
    }
}
