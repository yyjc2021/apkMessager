package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.83L, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C83L extends C1H4 {
    public final float A00;
    public final C29X A01;
    public final C83K A02;
    public final MigColorScheme A03;

    public C83L(C29X c29x, C83K c83k, MigColorScheme migColorScheme) {
        C24750yX.A0G(c83k, 1);
        C24750yX.A0G(migColorScheme, 2);
        this.A02 = c83k;
        this.A03 = migColorScheme;
        this.A00 = 32.0f;
        this.A01 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C140516hm c140516hmA05 = C140506hl.A05(c41681s6);
        c140516hmA05.A2P(fbUserSessionA06);
        c140516hmA05.A2Q(this.A02);
        float f = this.A00;
        c140516hmA05.A01.A00 = ((AbstractC88894Cm) c140516hmA05).A02.A01(f);
        c140516hmA05.A2R(this.A03);
        AbstractC49322Fi.A00(c140516hmA05, this.A01);
        return c140516hmA05.A2N();
    }
}
