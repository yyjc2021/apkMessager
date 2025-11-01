package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GA6 {
    public C56862gg A00;
    public C1Ae A01;
    public GCt A02;

    public static final InterfaceC163557ke A00(FbUserSession fbUserSession, InterfaceC36293HMu interfaceC36293HMu, GA6 ga6, MigColorScheme migColorScheme, User user, String str) {
        GCt gCt = ga6.A02;
        InterfaceC162287iU interfaceC162287iUA00 = gCt.A00(fbUserSession, user);
        if (interfaceC162287iUA00 == null) {
            return null;
        }
        C36571hz c36571hz = (C36571hz) AbstractC93754aD.A0m(ga6.A01, fbUserSession, 16670);
        AnonymousClass572 anonymousClass572 = new AnonymousClass572();
        anonymousClass572.A03(c36571hz.A0Q(user));
        anonymousClass572.A02(migColorScheme);
        AnonymousClass573 anonymousClass573A00 = anonymousClass572.A00();
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A00 = AbstractC93744aC.A03(user.A17, str);
        c1083656wA0c.A03 = anonymousClass573A00;
        c1083656wA0c.A03(interfaceC162287iUA00);
        c1083656wA0c.A05(migColorScheme);
        c1083656wA0c.A04 = str != null ? new Gv4(user, interfaceC36293HMu, str, 3) : null;
        if (user.A0C()) {
            c1083656wA0c.A07(gCt.A01(fbUserSession, ga6.A00, user));
        }
        return c1083656wA0c.A00();
    }

    public final ImmutableList A01(FbUserSession fbUserSession, InterfaceC36293HMu interfaceC36293HMu, MigColorScheme migColorScheme, ImmutableList immutableList) {
        AbstractC93754aD.A1L(fbUserSession, migColorScheme);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            User user = (User) c4ggA0e.next();
            C24750yX.A0F(user);
            InterfaceC163557ke interfaceC163557keA00 = A00(fbUserSession, interfaceC36293HMu, this, migColorScheme, user, "suggestions");
            if (interfaceC163557keA00 != null) {
                builderA0x.add((Object) interfaceC163557keA00);
            }
        }
        return C1C4.A01(builderA0x);
    }
}
