package p000X;

import android.content.Context;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9Lg */
/* loaded from: classes5.dex */
public final class C195859Lg extends C1H4 {
    public C0X0 A00;
    public FbUserSession A01;
    public InterfaceC187048r6 A02;
    public ThreadKey A03;
    public C9wM A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29X c29xA0S;
        long jA05;
        Integer num;
        C24750yX.A0G(c479229a, 0);
        EFW efwA0p = AbstractC165627oS.A0p();
        Context contextA00 = AbstractC480329m.A00(c479229a);
        InterfaceC187048r6 interfaceC187048r6 = this.A02;
        MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(interfaceC187048r6);
        A8B a8bA00 = A8B.A00(this, 67);
        Integer num2 = C0RG.A00;
        AbstractC30254EFd abstractC30254EFdA01 = efwA0p.A01(contextA00, a8bA00, migColorSchemeA0m, num2);
        C0DK c0dkA0H = AbstractC165637oT.A0H(AbstractC480329m.A00(c479229a));
        c0dkA0H.A02(2132033158);
        c0dkA0H.A06(abstractC30254EFdA01, "[[sidechat]]", AbstractC480029j.A08(c479229a, 2132033159), 33);
        SpannableString spannableStringA00 = c0dkA0H.A00();
        C41681s6 c41681s6 = c479229a.A06;
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        AbstractC165627oS.A1O(c2heA05, spannableStringA00);
        InterfaceC187048r6.A00(interfaceC187048r6, c2heA05);
        C2H9 c2h9A2N = c2heA05.A2N();
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0A, 0, AbstractC165617oR.A03());
        if (this.A05) {
            c29xA0S = AbstractC165637oT.A0S(c29xA00, num2, C28u.FLEX_END);
            jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190009);
            num = C0RG.A0B;
        } else {
            c29xA0S = AbstractC165637oT.A0S(c29xA00, num2, C28u.FLEX_START);
            jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190043);
            num = C0RG.A09;
        }
        return AbstractC165647oU.A0O(c2h9A2N, c41681s6, C61682qx.A00(c29xA0S, num, 0, jA05), new C50192Ix(num2, new C22439Ald(this, 29)));
    }
}
