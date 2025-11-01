package p000X;

import android.content.Context;

/* renamed from: X.IQn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38571IQn extends C1H4 {
    public final int A00;
    public final HTO A01;
    public final EnumC39868IwD A02;
    public final Integer A03;

    public C38571IQn(HTO hto, EnumC39868IwD enumC39868IwD, Integer num, int i) {
        C24750yX.A0G(num, 2);
        this.A02 = enumC39868IwD;
        this.A03 = num;
        this.A00 = i;
        this.A01 = hto;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x005a A[PHI: r0 r1 r6
      0x005a: PHI (r0v16 X.HTO) = (r0v12 X.HTO), (r0v25 X.HTO) binds: [B:14:0x009e, B:7:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r1v5 X.29X) = (r1v2 X.29X), (r1v7 X.29X) binds: [B:14:0x009e, B:7:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r6v3 X.1s6) = (r6v1 X.1s6), (r6v4 X.1s6) binds: [B:14:0x009e, B:7:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6;
        C29X c29xA0f;
        HTO hto;
        C24750yX.A0G(c479229a, 0);
        long jA04 = AbstractC22352AkD.A04(Math.max(0.0f, AbstractC36436HSr.A00(this.A00, 0.5f)));
        long jA042 = AbstractC165617oR.A04();
        Integer num = this.A03;
        Integer num2 = C0RG.A00;
        C29X c29x = null;
        C29Y c29y = C29X.A02;
        if (num == num2) {
            Integer num3 = C0RG.A0C;
            C29X c29xA0M = AbstractC22361AkM.A0M(AbstractC22362AkN.A0Z(C61672qw.A00(null, num3, 0.0f, 1), AbstractC22353AkE.A0n(0, jA042), 0, jA04), AbstractC165607oQ.A0s(num3, 0, Double.doubleToRawLongBits(0.5d)), num2, 100.0f, 0);
            c41681s6 = c479229a.A06;
            Context context = c41681s6.A0C;
            EnumC41571rt enumC41571rt = this.A02.backgroundColor;
            C41611rx c41611rx = C41601rw.A02;
            if (enumC41571rt == null) {
                throw AnonymousClass001.A0O();
            }
            c29xA0f = AbstractC22362AkN.A0f(c29xA0M, num2, c41611rx.A03(context, enumC41571rt));
            hto = this.A01;
            if (hto != null) {
                c29x = hto.A01;
            }
        } else {
            C29X c29xA0S = AbstractC22362AkN.A0S(AbstractC22362AkN.A0Z(C61672qw.A00(null, C0RG.A0C, 0.0f, 1), AbstractC22353AkE.A0n(0, jA04), 0, jA042), AbstractC165607oQ.A0s(num2, 0, Double.doubleToRawLongBits(0.5d)), 100.0f, 0);
            c41681s6 = c479229a.A06;
            Context context2 = c41681s6.A0C;
            EnumC41571rt enumC41571rt2 = this.A02.backgroundColor;
            C41611rx c41611rx2 = C41601rw.A02;
            if (enumC41571rt2 == null) {
                throw AnonymousClass001.A0O();
            }
            c29xA0f = AbstractC22362AkN.A0f(c29xA0S, num2, c41611rx2.A03(context2, enumC41571rt2));
            hto = this.A01;
            if (hto != null) {
            }
        }
        return AbstractC41013Jak.A01(C2H5.A0Q(c41681s6, c29xA0f.A00(c29x)), c41681s6, "FDSDivider");
    }

    public C38571IQn() {
        this(null, EnumC39868IwD.A03, C0RG.A00, 1);
    }
}
