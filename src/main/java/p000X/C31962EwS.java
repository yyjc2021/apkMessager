package p000X;

import android.graphics.RectF;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.EwS */
/* loaded from: classes7.dex */
public final class C31962EwS extends C1H4 {
    public final EJK A00;
    public final C27501CwE A01;
    public final FbUserSession A02;
    public final EKY A03;
    public final InterfaceC36408HRi A04;

    public C31962EwS(FbUserSession fbUserSession, EJK ejk, EKY eky, C27501CwE c27501CwE, InterfaceC36408HRi interfaceC36408HRi) {
        C24750yX.A0G(eky, 5);
        this.A02 = fbUserSession;
        this.A04 = interfaceC36408HRi;
        this.A00 = ejk;
        this.A01 = c27501CwE;
        this.A03 = eky;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C58462jc c58462jcAcP;
        C24750yX.A0G(c479229a, 0);
        EIM eimAyG = this.A04.AyG();
        if (eimAyG == null || (c58462jcAcP = this.A00.AcP()) == null) {
            return C2H5.A00(c479229a.A06);
        }
        IFC ifc = new IFC(eimAyG.A02, eimAyG.A01, 0);
        EKY eky = this.A03;
        FbUserSession fbUserSession = this.A02;
        C41681s6 c41681s6 = c479229a.A06;
        EKZ ekzA03 = eky.A03(fbUserSession, c58462jcAcP, ifc, null, AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f19002f) * 2);
        C29Y c29y = C29X.A02;
        RectF rectF = ekzA03.A01;
        Integer num = C0RG.A0C;
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(C61682qx.A00(C61672qw.A00(C61682qx.A00(C61682qx.A00(null, num, 0, ((int) rectF.height()) | 9221401712017801216L), C0RG.A00, 0, ((int) rectF.width()) | 9221401712017801216L), C0RG.A01, (float) ekzA03.A00, 2), num, 1, ((int) rectF.left) | 9221401712017801216L), C0RG.A0N, 1, 9221401712017801216L | ((int) rectF.top)), C0RG.A1G, new C29965E3g(this, 49), 2);
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        return AbstractC165607oQ.A0Y(C2H5.A0R(c2h4A00.A00), c41681s6, c2h4A00, c29xA01);
    }
}
