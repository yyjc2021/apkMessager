package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import java.util.ArrayList;

/* renamed from: X.3s9 */
/* loaded from: classes3.dex */
public final class C82473s9 extends C1H4 {
    public final C89744Gn A00;
    public final MigColorScheme A01;
    public final FbUserSession A02;

    public C82473s9(FbUserSession fbUserSession, C89744Gn c89744Gn, MigColorScheme migColorScheme) {
        this.A02 = fbUserSession;
        this.A01 = migColorScheme;
        this.A00 = c89744Gn;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        AbstractC272018e.A05(83179);
        C24750yX.A0G(this.A02, 0);
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341328168885019L);
        int i = C01882._name_removed__res_0x7f19009a;
        int i2 = C01882._name_removed__res_0x7f190066;
        int i3 = C01882._name_removed__res_0x7f19016a;
        if (zAc4) {
            i = C01882._name_removed__res_0x7f190015;
            i2 = C01882._name_removed__res_0x7f19010c;
            i3 = C01882._name_removed__res_0x7f19016b;
        }
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(null, new C61692qy(C0RG.A1G, new C4MC(this, 7), 2));
        Context contextA00 = AbstractC480329m.A00(c479229a);
        MigColorScheme migColorScheme = this.A01;
        C82483sA c82483sA = new C82483sA(contextA00, migColorScheme, contextA00.getResources().getDimension(C01882._name_removed__res_0x7f190047), migColorScheme.AeB(), true);
        Integer num = C0RG.A00;
        C29X c29x2 = new C29X(new C29X(new C29X(c29x, new C61692qy(num, c82483sA, 2)), new C61682qx(num, 0, AbstractC480029j.A05(c479229a, i))), new C61682qx(C0RG.A0C, 0, AbstractC480029j.A05(c479229a, i)));
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num2 = C0RG.A0Y;
        C29X c29x3 = new C29X(new C29X(new C29X(c29x2, new C61692qy(num2, c2gd, 1)), new C61682qx(num2, 1, AbstractC480029j.A05(c479229a, i2))), new C61682qx(C0RG.A0j, 1, AbstractC480029j.A05(c479229a, i3)));
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
        C2GG c2ggA05 = C2GF.A05(c2h4.A00);
        c2ggA05.A2T(c45761zk.A0B(EnumC34131dQ.A5n, EnumC45771zl.SIZE_32, migColorScheme.B7P()));
        c2ggA05.A1A(C01882._name_removed__res_0x7f190014);
        c2ggA05.A1K(C01882._name_removed__res_0x7f190014);
        c2ggA05.A2P(migColorScheme.B7P());
        c2ggA05.A1o(c28u);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c2ggA05.A0D();
        }
        C2GF c2gf = c2ggA05.A00;
        C24750yX.A0C(c2gf);
        c2h4.A00(c2gf);
        return C2H5.A0H(c41681s6, c2h4, c29x3, null, null, c28u, enumC49622Gn, null, false);
    }
}
