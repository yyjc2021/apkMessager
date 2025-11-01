package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Buf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25317Buf extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C124755u4 A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC78183kB A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A03;

    public C25317Buf() {
        super("InstantGameArcadeToastComponent");
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        C51932Rw c51932RwA02 = AbstractC51872Rq.A02("show_toast");
        AbstractC22352AkD.A1L(c51932RwA02);
        AbstractC22358AkJ.A1J(c51932RwA02);
        c51932RwA02.A03(C2IU.A07);
        Integer num = C0RG.A0C;
        c51932RwA02.A04(new C125505vU(num, 200.0f));
        c51932RwA02.A05(new C125505vU(num, 200.0f));
        c51932RwA02.A02 = new C51912Ru(300.0d, 35.0d);
        return c51932RwA02;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        C124755u4 c124755u4 = this.A01;
        String str = this.A03;
        InterfaceC78183kB interfaceC78183kB = this.A02;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        Context context = c41681s6.A0C;
        EnumC41571rt enumC41571rt = EnumC41571rt.A1F;
        C41611rx c41611rx = C41601rw.A02;
        int iA03 = c41611rx.A03(context, enumC41571rt);
        int iA032 = c41611rx.A03(context, EnumC41571rt.A2H);
        C24750yX.A0C(context);
        float fA00 = C0CS.A00(context, 2.132345E9f);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A0S();
        anonymousClass273A00.A2C("show_toast");
        anonymousClass273A00.A2U();
        anonymousClass273A00.A2V();
        anonymousClass273A00.A0R();
        anonymousClass273A00.A1A(C01882._name_removed__res_0x7f190015);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.VERTICAL;
        anonymousClass273A00.A1z(anonymousClass277, 2132344837);
        if (c124755u4 != null) {
            anonymousClass273A00.A23(AnonymousClass277.LEFT, 2132344832);
            C38393IJq c38393IJqA05 = C38677IUs.A05(c41681s6);
            c38393IJqA05.A2P(c124755u4);
            c38393IJqA05.A0q(100.0f);
            anonymousClass273A00.A2P(c38393IJqA05.A2N());
        } else {
            if (str == null || interfaceC78183kB == null) {
                AnonymousClass273 anonymousClass273A002 = AbstractC474926y.A00(c41681s6);
                anonymousClass273A002.A0R();
                anonymousClass273A002.A23(AnonymousClass277.RIGHT, 2132344837);
                anonymousClass273A002.A0a(1.0f);
                anonymousClass273A002.A0p(1.0f);
                anonymousClass273A002.A1z(anonymousClass277, 2132344837);
                return anonymousClass273A002.A00;
            }
            anonymousClass273A00.A0F();
            AnonymousClass277 anonymousClass2772 = AnonymousClass277.RIGHT;
            anonymousClass273A00.A1q(anonymousClass2772);
            anonymousClass273A00.A0f(60.0f);
            anonymousClass273A00.A25(C2GD.RELATIVE);
            AnonymousClass273 anonymousClass273A003 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A003.A0b(100.0f);
            AnonymousClass277 anonymousClass2773 = AnonymousClass277.LEFT;
            anonymousClass273A003.A21(anonymousClass2773, 2132344837);
            AnonymousClass273 anonymousClass273A004 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A004.A1Q(AbstractC26566Cfp.A00(fA00, iA03));
            anonymousClass273A004.A1t(anonymousClass2773, 4.0f);
            anonymousClass273A004.A1t(anonymousClass2772, 12.0f);
            AnonymousClass273 anonymousClass273A005 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A005.A1s(anonymousClass2772, 6.0f);
            anonymousClass273A005.A2U();
            AnonymousClass334 anonymousClass334A05 = C2KA.A05(c41681s6);
            anonymousClass334A05.A2O(fbUserSession);
            anonymousClass334A05.A0Y(1.0f);
            anonymousClass334A05.A0L();
            anonymousClass334A05.A2P(interfaceC78183kB);
            anonymousClass334A05.A1A(C01882._name_removed__res_0x7f190009);
            anonymousClass334A05.A1K(C01882._name_removed__res_0x7f190009);
            anonymousClass334A05.A1P(C01882._name_removed__res_0x7f190008);
            anonymousClass273A005.A2O(anonymousClass334A05);
            C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s6, str, 0);
            c2imA0h.A2i(14.0f);
            c2imA0h.A2o(iA032);
            c2imA0h.A37(zA0Q);
            c2imA0h.A2R();
            anonymousClass273A005.A2P(c2imA0h.A2N());
            anonymousClass273A004.A2O(anonymousClass273A005);
            anonymousClass273A003.A2O(anonymousClass273A004);
            anonymousClass273A00.A2O(anonymousClass273A003);
        }
        C1GB c1gbA2N = anonymousClass273A00.A2N();
        C24750yX.A0C(c1gbA2N);
        return c1gbA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A03, this.A01, this.A02};
    }
}
