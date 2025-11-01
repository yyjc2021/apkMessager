package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.88a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1734588a extends AbstractC64162vT {

    @Comparable(type = 13)
    public C167327sI A00;

    @Comparable(type = 13)
    public C89A A01;

    @Comparable(type = 13)
    public C167227rv A02;

    @Comparable(type = 13)
    public C88b A03;

    @Comparable(type = 13)
    public C6IC A04;

    @Comparable(type = 13)
    public C186198pb A05;

    @Comparable(type = 13)
    public AnonymousClass899 A06;

    @Comparable(type = 13)
    public C89C A07;

    @Comparable(type = 13)
    public C89D A08;

    @Comparable(type = 13)
    public Exception A09;

    @Comparable(type = 13)
    public Integer A0A;

    @Comparable(type = 3)
    public boolean A0B;

    @Comparable(type = 3)
    public boolean A0C;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            Integer num = (Integer) objArr[0];
            C02M.A05("GrootComponentSpec.updatePlaybackState", 682665560);
            C02M.A00(-440364415);
            this.A0A = num;
            return;
        }
        if (i == 1) {
            this.A0C = AbstractC165617oR.A1b(objArr, 0);
        } else if (i == 2) {
            this.A09 = (Exception) objArr[0];
        } else if (i == 3) {
            this.A08 = (C89D) objArr[0];
        }
    }
}
