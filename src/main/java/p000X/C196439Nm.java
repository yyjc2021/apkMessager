package p000X;

import android.view.ActionMode;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.highlightstab.xsharelibraries.composer.layouts.HighlightsTabComposerMode;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Nm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196439Nm extends C1H4 {
    public FbUserSession A00;
    public C89744Gn A01;
    public HighlightsFeedContent A02;
    public DX6 A03;
    public C137236bs A04;
    public C4H5 A05;
    public C1509170k A06;
    public AnonymousClass705 A07;
    public C146356sR A08;
    public C147186tn A09;

    private final C168937v6 A05(InterfaceC881248q interfaceC881248q) {
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C137236bs c137236bs = this.A04;
        C146356sR c146356sR = this.A08;
        AnonymousClass705 anonymousClass705 = this.A07;
        C147186tn c147186tn = this.A09;
        C24750yX.A0G(c41681s6AgU, 0);
        String strA0P = c41681s6AgU.A0P(2132023842);
        int i = C01882._name_removed__res_0x7f19001b;
        ActionMode.Callback callback = null;
        int i2 = -3670528;
        byte b = 0 == true ? 1 : 0;
        byte b2 = 0 == true ? 1 : 0;
        byte b3 = 0 == true ? 1 : 0;
        byte b4 = 0 == true ? 1 : 0;
        byte b5 = 0 == true ? 1 : 0;
        byte b6 = 0 == true ? 1 : 0;
        byte b7 = 0 == true ? 1 : 0;
        byte b8 = 0 == true ? 1 : 0;
        byte b9 = 0 == true ? 1 : 0;
        byte b10 = 0 == true ? 1 : 0;
        return new C168937v6(callback, 0 == true ? 1 : 0, fbUserSession, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, c41681s6AgU, this.A01, 0 == true ? 1 : 0, 0 == true ? 1 : 0, c137236bs, anonymousClass705, c146356sR, c147186tn, 0 == true ? 1 : 0, 0 == true ? 1 : 0, strA0P, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0, b, b2, b3, i, i, C01882._name_removed__res_0x7f19000c, b4, b5, b6, b7, i2, 7, b8, b9, b10);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C9OP c9op;
        AnonymousClass271 anonymousClass271A0J;
        C24750yX.A0G(c479229a, 0);
        DX6 dx6 = this.A03;
        if ((dx6 != null ? dx6.A00 : null) == HighlightsTabComposerMode.A02) {
            return null;
        }
        C147186tn c147186tn = this.A09;
        InterfaceC22548AnS interfaceC22548AnS = c147186tn.A03;
        C24750yX.A0K(interfaceC22548AnS, "null cannot be cast to non-null type com.facebook.xapp.bolt.theme.mds.MdsBoltTheme");
        C5NW c5nw = (C5NW) interfaceC22548AnS;
        C29Y c29y = C29X.A02;
        int iCsH = interfaceC22548AnS.CsH(C0RG.A0u);
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165637oT.A0R(C61692qy.A01(null, num, AbstractC165607oQ.A0f(iCsH), 2), C0RG.A01, 2, true), num, new C22370AkW(this, 41));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C1509170k c1509170k = this.A06;
        C87V c87v = c1509170k.A00;
        if (c87v != null) {
            c9op = new C9OP(null, this.A00, C6BA.A00, c5nw.A00, this.A05, c87v, C21465ANt.A00, c1509170k.A03, c1509170k.A02, null, null, c147186tn.A00, false);
        } else {
            c9op = null;
        }
        c2h4A0V.A00(c9op);
        HighlightsTabComposerMode highlightsTabComposerMode = dx6 != null ? dx6.A00 : null;
        HighlightsTabComposerMode highlightsTabComposerMode2 = HighlightsTabComposerMode.A03;
        C29X c29xA0d = AbstractC165607oQ.A0d(C61672qw.A00(null, C0RG.A0C, 0.0f, 1), AbstractC165607oQ.A0t(num, C28u.STRETCH, 1));
        long jA03 = AbstractC480029j.A03(c2h4A0V);
        long jA05 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190008);
        C61682qx c61682qxA0r = AbstractC165607oQ.A0r(0, jA03);
        if (highlightsTabComposerMode == highlightsTabComposerMode2) {
            C29X c29xA0K = AbstractC165637oT.A0K(c29xA0d, c61682qxA0r, 0, jA05);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            C49312Fh c49312FhA05 = C49302Fg.A05(c2h4A0V2.A00, 0);
            c49312FhA05.A2R(c45761zkA0O.A04(EnumC34131dQ.A0K));
            c49312FhA05.A0p(32.0f);
            c49312FhA05.A0a(32.0f);
            c49312FhA05.A28("android.widget.ImageView");
            c49312FhA05.A0t(8.0f);
            AbstractC165607oQ.A1Q(c2h4A0V2, c49312FhA05);
            c2h4A0V2.A00(A05(c2h4A0V2));
            FbUserSession fbUserSession = this.A00;
            AnonymousClass705 anonymousClass705 = this.A07;
            C24750yX.A0G(fbUserSession, 1);
            C24750yX.A0G(anonymousClass705, 2);
            C195459Js c195459Js = new C195459Js();
            c195459Js.A00 = fbUserSession;
            c195459Js.A01 = anonymousClass705;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            anonymousClass271A0J = AbstractC165607oQ.A0c(c195459Js, c41681s62, c2h4A0V2, c29xA0K);
        } else {
            C29X c29xA0K2 = AbstractC165637oT.A0K(c29xA0d, c61682qxA0r, 0, jA05);
            C41681s6 c41681s63 = c2h4A0V.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            c2h4A0V3.A00(A05(c2h4A0V3));
            FbUserSession fbUserSession2 = this.A00;
            AnonymousClass705 anonymousClass7052 = this.A07;
            C147186tn c147186tn2 = this.A09;
            C89744Gn c89744Gn = this.A01;
            C24750yX.A0G(fbUserSession2, 1);
            AbstractC93764aE.A0k(2, anonymousClass7052, c147186tn2, c89744Gn);
            C195669Kn c195669Kn = new C195669Kn();
            c195669Kn.A00 = fbUserSession2;
            c195669Kn.A02 = anonymousClass7052;
            c195669Kn.A03 = c147186tn2;
            c195669Kn.A01 = c89744Gn;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            anonymousClass271A0J = AbstractC165617oR.A0J(c195669Kn, c41681s63, c2h4A0V3, c29xA0K2);
        }
        return AbstractC165607oQ.A0Y(anonymousClass271A0J, c41681s6, c2h4A0V, c29xA0Y);
    }
}
