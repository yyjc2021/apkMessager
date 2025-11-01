package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.Bxo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25512Bxo extends AbstractC64162vT {

    @Comparable(type = 13)
    public String A00;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 == 0) {
            String str = this.A00;
            String str2 = (String) objArr[0];
            if (!str.equals(str2)) {
                str = str2;
            }
            this.A00 = str;
        }
    }
}
