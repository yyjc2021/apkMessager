package p000X;

import com.facebook.messaging.aibot.digest.model.MetaAiDigestBackgroundMedia;

/* renamed from: X.Bmv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24880Bmv extends C1H4 {
    public MetaAiDigestBackgroundMedia A00;
    public static final long A02 = AbstractC22356AkH.A05();
    public static final long A01 = Double.doubleToRawLongBits(270.0d);

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String str = this.A00.A00;
        if (str == null) {
            return null;
        }
        C53E c53eA06 = C53C.A06(c479229a.A06);
        AbstractC22354AkF.A1E(c53eA06, str);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        long j = A02;
        ((HTF) c53gA0E).A05 = C53U.A01(AbstractC22358AkJ.A01(c479229a, j), AbstractC22358AkJ.A01(c479229a, j), 0.0f, 0.0f);
        AbstractC22352AkD.A1F(c53gA0E);
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        c53eA06.A2T("DigestBackgroundComponent");
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0P(null, C0RG.A00, 0), C0RG.A0Y, C2GD.ABSOLUTE, 1);
        long jA04 = AbstractC165617oR.A04();
        AbstractC49322Fi.A00(c53eA06, AbstractC22362AkN.A0V(c29xA01, AbstractC165607oQ.A0s(C0RG.A0N, 1, jA04), 1, A01));
        return AbstractC22352AkD.A0F(c53eA06);
    }
}
