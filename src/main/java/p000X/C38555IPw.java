package p000X;

/* renamed from: X.IPw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38555IPw extends C1H4 {
    public final long A00;
    public final long A01;
    public final S2E A02;
    public final C29X A03;
    public final EnumC65342xb A04;
    public final CharSequence A05;
    public final Integer A06;

    public C38555IPw(S2E s2e, C29X c29x, EnumC65342xb enumC65342xb, CharSequence charSequence, Integer num, long j, long j2) {
        C18P.A1I(charSequence, num);
        this.A05 = charSequence;
        this.A06 = num;
        this.A02 = s2e;
        this.A04 = enumC65342xb;
        this.A01 = j;
        this.A00 = j2;
        this.A03 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        CharSequence charSequence = this.A05;
        C42756KKd c42756KKd = new C42756KKd(this.A02, this.A06);
        EnumC65342xb enumC65342xb = this.A04;
        C39409IoZ c39409IoZ = new C39409IoZ(this.A01, this.A00);
        C29X c29x = this.A03;
        if (c29x == null) {
            c29x = C29X.A02;
        }
        return new IQW(null, c29x, enumC65342xb, null, EnumC36706Hbu.TOP, c42756KKd, c39409IoZ, charSequence, null, null, 0, 0, false);
    }
}
