package p000X;

import android.R;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.2Qd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C51582Qd extends C1H4 {
    public final C0X0 A00;
    public final FbUserSession A01;
    public final C34631eO A02;
    public final AbstractC90674Kz A03;
    public final InterfaceC88804Cb A04;
    public final C37311jI A05;
    public final C29B A06;
    public final C51562Qb A07;
    public final MigColorScheme A08;
    public final C4AX A09;

    public C51582Qd(C0X0 c0x0, FbUserSession fbUserSession, C34631eO c34631eO, AbstractC90674Kz abstractC90674Kz, InterfaceC88804Cb interfaceC88804Cb, C4AX c4ax, C37311jI c37311jI, C29B c29b, C51562Qb c51562Qb, MigColorScheme migColorScheme) {
        C24750yX.A0G(c29b, 2);
        C24750yX.A0G(c37311jI, 6);
        this.A01 = fbUserSession;
        this.A06 = c29b;
        this.A08 = migColorScheme;
        this.A07 = c51562Qb;
        this.A09 = c4ax;
        this.A05 = c37311jI;
        this.A00 = c0x0;
        this.A04 = interfaceC88804Cb;
        this.A03 = abstractC90674Kz;
        this.A02 = c34631eO;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A01;
        C29B c29b = this.A06;
        C3d3 c3d3 = (C3d3) C2J4.A00(c479229a, new C61862rG(22, c479229a, this), new Object[]{fbUserSession, c29b});
        AbstractC90674Kz abstractC90674Kz = this.A03;
        C0X0 c0x0 = this.A00;
        InterfaceC88804Cb interfaceC88804Cb = this.A04;
        MigColorScheme migColorScheme = this.A08;
        C2Y4 c2y4 = (C2Y4) C2J4.A00(c479229a, new C61862rG(21, c479229a, this), new Object[]{fbUserSession, abstractC90674Kz, c0x0, interfaceC88804Cb, migColorScheme, c29b});
        C29Y c29y = C29X.A02;
        C61882rI c61882rI = new C61882rI(8, this, c479229a);
        Integer num = C0RG.A1G;
        C29X c29x = new C29X(new C29X(new C29X(new C29X(null, new C61692qy(num, c61882rI, 2)), new C61692qy(C0RG.A03, new C61882rI(9, this, c479229a), 2)), new C61692qy(C0RG.A01, "android.widget.Button", 0)), new C61692qy(C0RG.A00, C0DE.A09(AbstractC480329m.A00(c479229a), R.attr.selectableItemBackground).get(), 2));
        int i = C2Y8.A09;
        C4AX c4ax = this.A09;
        TriState triState = c29b.A00;
        C2Y8 c2y8 = new C2Y8(c0x0, fbUserSession, triState.isSet() ? new C29X(C61682qx.A00(null, num, 0, C18O.A05(EnumC45451zD.A05)), new C61682qx(C0RG.A02, 0, C18O.A05(EnumC45451zD.A06))) : c29x, interfaceC88804Cb, c4ax, c2y4, c29b, migColorScheme, c3d3);
        return new C2YA(triState.isSet() ? new C25027BpI(fbUserSession, c2y8, c29x, this.A05, c29b, migColorScheme) : c2y8, null, new C03R[]{new C03R(C2Y9.A00(AbstractC90674Kz.class), abstractC90674Kz)});
    }
}
