package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* renamed from: X.5AZ */
/* loaded from: classes4.dex */
public final class C5AZ implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) throws Resources.NotFoundException {
        AnonymousClass273 anonymousClass273A00;
        C109055Aa c109055Aa = (C109055Aa) interfaceC163557ke;
        AbstractC93764aE.A13(fbUserSession, c41681s6, c109055Aa);
        MediaResource mediaResource = c109055Aa.A02;
        String str = mediaResource.A0s;
        if (str == null || str.length() == 0) {
            anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        } else {
            C138526eC c138526eC = (C138526eC) C272118f.A01(49496);
            anonymousClass273A00 = AbstractC474926y.A01(c41681s6, null);
            AbstractC93744aC.A1D(anonymousClass273A00, EnumC45451zD.A03);
            anonymousClass273A00.A0x(EnumC45451zD.A05.A00());
            String strA01 = c138526eC.A01((int) mediaResource.A07);
            C24750yX.A0C(strA01);
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A2k;
            boolean z = c109055Aa.A03;
            Resources resources = c41681s6.A0C.getResources();
            anonymousClass273A00.A2P(new C25221BsY(null, fbUserSession, enumC34131dQ, EnumC34131dQ.A31, new DQP(c109055Aa), c109055Aa.A01, str, strA01, AbstractC93744aC.A0k(resources, 2132035071), AbstractC93744aC.A0k(resources, 2132035073), z));
        }
        return anonymousClass273A00.A00;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C109055Aa.class;
    }
}
