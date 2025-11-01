package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GqO, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35342GqO implements HNZ {
    public Context A00;
    public FbUserSession A01;
    public InterfaceC36293HMu A02;
    public GCt A03;
    public MigColorScheme A04;
    public HT1 A05;
    public String A06;

    @Override // p000X.HNZ
    public ImmutableList DFf(G65 g65, ImmutableList immutableList) {
        String string;
        ImmutableList.Builder builderA0i = ECI.A0i(immutableList);
        C4GG c4ggA0e = C18N.A0e(immutableList);
        User user = null;
        while (c4ggA0e.hasNext()) {
            User userA0Z = C18N.A0Z(c4ggA0e);
            MigColorScheme migColorScheme = this.A04;
            C24750yX.A0F(userA0Z);
            FbUserSession fbUserSession = this.A01;
            GCt gCt = this.A03;
            InterfaceC162287iU interfaceC162287iUA00 = gCt.A00(fbUserSession, userA0Z);
            if (interfaceC162287iUA00 != null) {
                if (!C24750yX.areEqual(userA0Z.A17, this.A06)) {
                    C273418w c273418wA00 = C273518x.A00(65554);
                    C36571hz c36571hz = (C36571hz) AbstractC29061Hl.A04(this.A00, fbUserSession, 16670);
                    C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                    c1083656wA0c.A00 = AbstractC93744aC.A03(r12, "search");
                    c1083656wA0c.A05(migColorScheme);
                    AnonymousClass572 anonymousClass572 = new AnonymousClass572();
                    anonymousClass572.A03(c36571hz.A0Q(userA0Z));
                    c1083656wA0c.A03 = anonymousClass572.A00();
                    c1083656wA0c.A03(interfaceC162287iUA00);
                    c1083656wA0c.A07(userA0Z.A0C() ? gCt.A01(fbUserSession, (C56862gg) C273418w.A0D(c273418wA00), userA0Z) : null);
                    Gv2.A00(c1083656wA0c, userA0Z, this, 16);
                    InterfaceC163557ke interfaceC163557keA00 = c1083656wA0c.A00();
                    if (interfaceC163557keA00 != null) {
                        if ((user == null || user.A0C() != userA0Z.A0C()) && userA0Z.A0C() && (string = this.A05.getString(2132026208)) != null) {
                            C27789D4g c27789D4g = new C27789D4g();
                            c27789D4g.A00 = string.hashCode();
                            c27789D4g.A06 = string;
                            c27789D4g.A03 = migColorScheme;
                            builderA0i.add((Object) c27789D4g.A01());
                        }
                        builderA0i.add((Object) interfaceC163557keA00);
                    }
                }
            }
            user = userA0Z;
        }
        return C1C4.A01(builderA0i);
    }
}
