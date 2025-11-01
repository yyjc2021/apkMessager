package p000X;

import com.facebook.messaging.aibot.digest.model.MetaAiDigestBackgroundMedia;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bmr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24876Bmr extends C1H4 {
    public static final long A01 = AbstractC22356AkH.A05();
    public MetaAiDigestBackgroundMedia A00;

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
        long j = A01;
        ((HTF) c53gA0E).A05 = C53U.A01(0.0f, 0.0f, AbstractC22358AkJ.A01(c479229a, j), AbstractC22358AkJ.A01(c479229a, j));
        AbstractC22352AkD.A1F(c53gA0E);
        ((HTF) c53gA0E).A08 = new C49272Fd(180, false);
        AbstractC22364AkP.A0w(c53gA0E);
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        c53eA06.A2T("DigestBackgroundMirrorComponent");
        C53C c53cA0E = AbstractC165617oR.A0E(c53eA06);
        C29Y c29y = C29X.A02;
        C29X c29xA0Q = AbstractC22363AkO.A0Q(AbstractC165637oT.A0I(C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1), 0.0d, 1), C0RG.A00, 100.0f, 0);
        C25250Bt5 c25250Bt5 = new C25250Bt5();
        c25250Bt5.A01 = c53cA0E;
        c25250Bt5.A00 = 0.3f;
        c25250Bt5.A02 = c29xA0Q;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25250Bt5;
    }
}
