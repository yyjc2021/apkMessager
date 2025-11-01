package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import java.util.ArrayList;

/* renamed from: X.7wO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169697wO extends C1H4 {
    public final FbUserSession A00;
    public final InterfaceC22130AgG A01;
    public final C169547w8 A02;
    public final int A03;
    public final C1GB A04;
    public final InterfaceC22058Aeu A05;
    public final InterfaceC22208Ahj A06;
    public final InterfaceC22184AhD A07;
    public final String A08;

    public C169697wO(FbUserSession fbUserSession, C1GB c1gb, InterfaceC22130AgG interfaceC22130AgG, C169547w8 c169547w8, InterfaceC22058Aeu interfaceC22058Aeu, InterfaceC22208Ahj interfaceC22208Ahj, InterfaceC22184AhD interfaceC22184AhD, String str, int i) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(str, 3);
        this.A00 = fbUserSession;
        this.A04 = c1gb;
        this.A08 = str;
        this.A05 = interfaceC22058Aeu;
        this.A07 = interfaceC22184AhD;
        this.A06 = interfaceC22208Ahj;
        this.A02 = c169547w8;
        this.A01 = interfaceC22130AgG;
        this.A03 = i;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C94F c94f = new C94F(this, 3);
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(null, new C61672qw(C0RG.A0C, 1.0f, 1));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        C41681s6 c41681s62 = c2h4.A00;
        C2GO c2goA00 = C2GL.A00(c41681s62);
        c2goA00.A2P(this.A04);
        c2goA00.A20(AnonymousClass277.BOTTOM, C2H6.A00(AbstractC480329m.A01(c2h4), AbstractC480029j.A05(c2h4, C01882._name_removed__res_0x7f190014)));
        c2h4.A00(c2goA00.A2N());
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num = C0RG.A0Y;
        C29X c29x2 = new C29X(new C29X(new C29X(null, new C61692qy(num, c2gd, 1)), new C61682qx(num, 1, this.A03 | 9221401712017801216L)), new C61682qx(C0RG.A0j, 1, AbstractC480029j.A05(c2h4, 2132344911)));
        String str = this.A08;
        InterfaceC22058Aeu interfaceC22058Aeu = this.A05;
        Context context = c41681s62.A0C;
        C24750yX.A0C(context);
        c2h4.A00(new C170667xy(interfaceC22058Aeu.AWd(context, this.A06, false), this.A07.AXm(context), c29x2, c94f, str, AbstractC480029j.A08(c2h4, 2132031400), C01882._name_removed__res_0x7f19000a, C01882._name_removed__res_0x7f19000a));
        return C2H5.A0H(c41681s6, c2h4, c29x, null, null, null, null, null, false);
    }
}
