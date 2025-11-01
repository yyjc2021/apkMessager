package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dbm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28496Dbm implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00 = EnumC149266xR.A0s;

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        AbstractC93764aE.A0j(1, c6ba, c1gb, interfaceC21908AcS);
        C24750yX.A0G(list, 5);
        Context context = c44101wk.A0C;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(context, 66203);
        String strA0t = C18N.A0t(context, 2132030941);
        boolean z = ((AbstractC187088rA) ((C131016Ek) interfaceC21908AcS).A00).A0F;
        C18O.A1Q(fbUserSessionA0G, 5, migColorSchemeA0Z);
        C24819Blw c24819Blw = new C24819Blw();
        c24819Blw.A04 = strA0t;
        c24819Blw.A08 = z;
        c24819Blw.A02 = c1gb;
        c24819Blw.A00 = C01872._name_removed__res_0x7f1800df;
        c24819Blw.A01 = fbUserSessionA0G;
        c24819Blw.A09 = false;
        c24819Blw.A0A = true;
        c24819Blw.A03 = migColorSchemeA0Z;
        c24819Blw.A05 = null;
        c24819Blw.A06 = null;
        c24819Blw.A07 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24819Blw;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
