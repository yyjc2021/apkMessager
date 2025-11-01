package p000X;

import android.net.Uri;
import com.facebook.litho.annotations.Comparable;

/* renamed from: X.9QZ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9QZ extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 3)
    public int A01;

    @Comparable(type = 3)
    public int A02;

    @Comparable(type = 3)
    public int A03;

    @Comparable(type = 13)
    public Uri A04;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            Number number = (Number) objArr[0];
            Number number2 = (Number) objArr[1];
            this.A01 = number.intValue();
            this.A00 = number2.intValue();
            return;
        }
        if (i == 1) {
            C200289du c200289du = (C200289du) objArr[0];
            C24750yX.A0G(c200289du, 0);
            Uri uri = c200289du.A02;
            Integer numValueOf = Integer.valueOf(c200289du.A01);
            Integer numValueOf2 = Integer.valueOf(c200289du.A00);
            this.A04 = uri;
            this.A03 = numValueOf.intValue();
            this.A02 = numValueOf2.intValue();
        }
    }
}
