package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.8bp */
/* loaded from: classes5.dex */
public final class C179308bp implements InterfaceC22171Agz {
    @Override // p000X.InterfaceC22171Agz
    public C1GB ALE(C0X0 c0x0, FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC141096ir interfaceC141096ir, C181488gO c181488gO) {
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, fbUserSession, c181488gO, interfaceC187048r6, c0x0);
        EnumC179428c2 enumC179428c2A00 = AbstractC179418c1.A00(c181488gO.A04.A01("avatarNuxType", ""));
        if (enumC179428c2A00 == null) {
            throw AnonymousClass001.A0O();
        }
        Context context = c41681s6.A0C;
        String strA0t = C18N.A0t(context, enumC179428c2A00.testResId);
        Integer num = enumC179428c2A00.clickableTextResId;
        String string = num != null ? context.getString(num.intValue()) : null;
        MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(interfaceC187048r6);
        C196049Lz c196049Lz = new C196049Lz();
        c196049Lz.A01 = fbUserSession;
        c196049Lz.A06 = strA0t;
        c196049Lz.A02 = enumC179428c2A00;
        c196049Lz.A03 = c181488gO;
        c196049Lz.A00 = c0x0;
        c196049Lz.A05 = string;
        c196049Lz.A04 = migColorSchemeA0m;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c196049Lz;
    }

    @Override // p000X.InterfaceC22171Agz
    public void BgH(FbUserSession fbUserSession, C181488gO c181488gO) {
    }

    @Override // p000X.InterfaceC22171Agz
    public boolean D8m(FbUserSession fbUserSession, C181488gO c181488gO) {
        C24750yX.A0G(c181488gO, 1);
        return AbstractC179418c1.A00(c181488gO.A04.A01("avatarNuxType", "")) != null;
    }
}
