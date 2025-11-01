package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.model.doc.Doc;

/* renamed from: X.5Ad */
/* loaded from: classes4.dex */
public final class C109085Ad implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) throws Resources.NotFoundException {
        AnonymousClass273 anonymousClass273A01;
        C109095Ae c109095Ae = (C109095Ae) interfaceC163557ke;
        C24750yX.A0G(fbUserSession, 0);
        C18P.A1I(c41681s6, c109095Ae);
        InterfaceC164647mX interfaceC164647mX = c109095Ae.A03;
        C24750yX.A0K(interfaceC164647mX, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.doc.DocumentMessage");
        Doc doc = (Doc) AbstractC12100Xa.A0U(((C6BV) interfaceC164647mX).A00);
        String str = doc.A03;
        C24750yX.A0C(str);
        if (str.length() == 0) {
            anonymousClass273A01 = AbstractC474926y.A00(c41681s6);
        } else {
            C138526eC c138526eC = (C138526eC) C272118f.A01(49496);
            anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            AbstractC93744aC.A1D(anonymousClass273A01, EnumC45451zD.A03);
            anonymousClass273A01.A0x(EnumC45451zD.A05.A00());
            String strA01 = c138526eC.A01((int) doc.A01);
            C24750yX.A0C(strA01);
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A2k;
            Resources resources = c41681s6.A0C.getResources();
            anonymousClass273A01.A2P(new C25221BsY(null, fbUserSession, enumC34131dQ, EnumC34131dQ.A31, new DQR(c109095Ae, doc), c109095Ae.A02, str, strA01, AbstractC93744aC.A0k(resources, 2132035071), AbstractC93744aC.A0k(resources, 2132035073), false));
        }
        return anonymousClass273A01.A00;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C109095Ae.class;
    }
}
