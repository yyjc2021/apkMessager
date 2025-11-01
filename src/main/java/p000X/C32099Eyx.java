package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.Eyx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32099Eyx extends AbstractC64162vT {

    @Comparable(type = 13)
    public Boolean A00;

    @Comparable(type = 13)
    public Boolean A01;

    @Comparable(type = 13)
    public Integer A02;

    @Comparable(type = 13)
    public String A03;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            Integer num = (Integer) objArr[0];
            Boolean bool = (Boolean) objArr[1];
            this.A02 = num;
            this.A00 = bool;
            return;
        }
        if (i == 1) {
            this.A03 = (String) objArr[0];
        } else if (i == 2) {
            this.A01 = (Boolean) objArr[0];
        }
    }
}
