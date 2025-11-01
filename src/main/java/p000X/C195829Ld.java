package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Ld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195829Ld extends C1H4 {
    public FbUserSession A00;
    public C89744Gn A01;
    public C137236bs A02;
    public AnonymousClass705 A03;
    public C146356sR A04;
    public C147186tn A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C147186tn c147186tn = this.A05;
        int iCsH = c147186tn.A03.CsH(C0RG.A0k);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(num, AbstractC165607oQ.A0f(iCsH)));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(null, C0RG.A0C, 0.0f, 1), num, C28u.STRETCH, 1);
        int i = C01882._name_removed__res_0x7f19001b;
        long jA04 = AbstractC480029j.A04(c2h4A0V);
        int i2 = C01882._name_removed__res_0x7f19000c;
        C29X c29xA0K = AbstractC165637oT.A0K(c29xA01, AbstractC165607oQ.A0r(zA1b ? 1 : 0, jA04), zA1b ? 1 : 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f19000c));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C137236bs c137236bs = this.A02;
        C146356sR c146356sR = this.A04;
        AnonymousClass705 anonymousClass705 = this.A03;
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132031352);
        C89744Gn c89744Gn = this.A01;
        AbstractC165637oT.A11(1, fbUserSession, anonymousClass705, c89744Gn);
        C195709Kr c195709Kr = new C195709Kr();
        c195709Kr.A00 = fbUserSession;
        c195709Kr.A02 = anonymousClass705;
        c195709Kr.A03 = c147186tn;
        c195709Kr.A01 = c89744Gn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int i3 = zA1b ? 1 : 0;
        int i4 = zA1b ? 1 : 0;
        int i5 = zA1b ? 1 : 0;
        int i6 = zA1b ? 1 : 0;
        int i7 = zA1b ? 1 : 0;
        int i8 = zA1b ? 1 : 0;
        int i9 = zA1b ? 1 : 0;
        byte b = 0 == true ? 1 : 0;
        byte b2 = 0 == true ? 1 : 0;
        byte b3 = 0 == true ? 1 : 0;
        byte b4 = 0 == true ? 1 : 0;
        byte b5 = 0 == true ? 1 : 0;
        byte b6 = 0 == true ? 1 : 0;
        byte b7 = 0 == true ? 1 : 0;
        byte b8 = 0 == true ? 1 : 0;
        byte b9 = 0 == true ? 1 : 0;
        AbstractC165627oS.A1H(new C168937v6(null, b, fbUserSession, b2, c195709Kr, b3, b4, c41681s63, c89744Gn, b5, b6, c137236bs, anonymousClass705, c146356sR, c147186tn, true, b7, strA08, b8, b9, 1476395007, i3, i4, i5, i, i, i2, i6, i7, i8, i9, -3720640, 7, zA1b, zA1b, zA1b), c41681s62, c2h4A0V2, c2h4A0V, c29xA0K);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0d);
    }
}
