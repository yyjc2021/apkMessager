package p000X;

/* renamed from: X.Bb5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24146Bb5 extends C1H4 {
    public C1GB A00;
    public C5EA A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AnonymousClass271 anonymousClass271A0Y;
        C24750yX.A0G(c479229a, 0);
        C5EA c5ea = this.A01;
        Object objA00 = C2J4.A00(c479229a, new C22371AkX(37, c479229a, this), new Object[]{c5ea});
        int[] iArr = c5ea.A02;
        int i = 0;
        while (true) {
            anonymousClass271A0Y = null;
            if (i >= 4) {
                break;
            }
            if (iArr[i] > 0) {
                C29Y c29y = C29X.A02;
                Integer num = C0RG.A00;
                C29X c29xA0L = AbstractC22361AkM.A0L(AbstractC165647oU.A0Q(AbstractC165637oT.A0T(null, num, objA00), C0RG.A01, num, 100.0f, 0), 1);
                C41681s6 c41681s6 = c479229a.A06;
                anonymousClass271A0Y = C2H5.A0Y(c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA0L);
                break;
            }
            i++;
        }
        C29Y c29y2 = C29X.A02;
        if (anonymousClass271A0Y == null) {
            AbstractC50172Iv.A06(c5ea.A01, c5ea.A00);
            C24750yX.A0G(C0RG.A00, 1);
        }
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        if (anonymousClass271A0Y != null) {
            c2h4A0V.A00(anonymousClass271A0Y);
        }
        return AbstractC165617oR.A0J(this.A00, c41681s62, c2h4A0V, c29y2);
    }
}
