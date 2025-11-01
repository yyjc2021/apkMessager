package p000X;

import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5Ab */
/* loaded from: classes4.dex */
public final class C109065Ab implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) throws Resources.NotFoundException {
        C109075Ac c109075Ac = (C109075Ac) interfaceC163557ke;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0H(c41681s6, 1, c109075Ac);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        AbstractC93744aC.A1D(anonymousClass273A00, EnumC45451zD.A03);
        anonymousClass273A00.A0x(EnumC45451zD.A05.A00());
        C23948BRz c23948BRz = c109075Ac.A00;
        String strValueOf = String.valueOf(c23948BRz.A05);
        String strValueOf2 = String.valueOf(c23948BRz.A04);
        Uri uri = (Uri) c23948BRz.A02;
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A4j;
        boolean zA1Y = C18O.A1Y(c23948BRz.A01, true);
        Resources resources = c41681s6.A0C.getResources();
        anonymousClass273A00.A2P(new C25221BsY(uri, fbUserSession, enumC34131dQ, EnumC34131dQ.A31, new DQQ(c109075Ac), c109075Ac.A02, strValueOf, strValueOf2, AbstractC93744aC.A0k(resources, 2132035072), AbstractC93744aC.A0k(resources, 2132035073), zA1Y));
        return anonymousClass273A00.A00;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C109075Ac.class;
    }
}
