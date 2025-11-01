package p000X;

import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.BfM */
/* loaded from: classes6.dex */
public final class C24411BfM extends C1H4 {
    public LifecycleOwner A00;
    public FbUserSession A01;
    public C27542Cx3 A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29440Dsf.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29442Dsh.A00);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29441Dsg.A00);
        C2JI.A00(c479229a, new C22687Apn(2, c1075453gA00, this, c2jgA00, c2jgA002), new Object[]{C0Es.A00});
        boolean zA1a = AbstractC22353AkE.A1a(c2jgA00.A00());
        C29Y c29y = C29X.A02;
        FbUserSession fbUserSession = this.A01;
        C29X c29xA01 = C61692qy.A01(AbstractC22360AkL.A0W(C61692qy.A01(AbstractC165637oT.A0P(AbstractC22361AkM.A0Q(C0RG.A00, 0, AbstractC22352AkD.A05(D24.A00(fbUserSession))), C0RG.A01, 0), C0RG.A0Y, C2GD.RELATIVE, 1), C22690Apq.A01(this, 23), 2), C0RG.A0D, "msgr_quicksnap_preview_card", 2);
        if (zA1a) {
            C27542Cx3 c27542Cx3 = this.A02;
            if (c27542Cx3 != null) {
                c27542Cx3.A01 = true;
            }
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            MigColorScheme migColorScheme = this.A03;
            C24750yX.A0G(migColorScheme, 1);
            C24750yX.A0G(fbUserSession, 2);
            C24123Bai c24123Bai = new C24123Bai();
            c24123Bai.A01 = migColorScheme;
            c24123Bai.A00 = fbUserSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return AbstractC22355AkG.A0I(c24123Bai, c41681s6, c2h4A0V, c29xA01);
        }
        float[] fArr = {-12.0f, 12.0f, 0.0f};
        C27542Cx3 c27542Cx32 = this.A02;
        if (c27542Cx32 != null) {
            c27542Cx32.A01 = false;
        }
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        int iMin = Math.min(3, AbstractC22352AkD.A02(c2jgA00.A00()));
        for (int i = 0; i < iMin; i++) {
            String str = ((C23926BRd) AbstractC22352AkD.A0o(c2jgA00.A00(), i)).A03;
            float f = fArr[i];
            int iA00 = D24.A00(fbUserSession);
            String strA0V = AbstractC10760Rg.A0V("msgr_quicksnap_preview_card_", i);
            MigColorScheme migColorScheme2 = this.A03;
            AbstractC22361AkM.A0y(1, str, strA0V, migColorScheme2);
            C24533BhK c24533BhK = new C24533BhK();
            c24533BhK.A03 = str;
            c24533BhK.A00 = f;
            c24533BhK.A01 = iA00;
            c24533BhK.A04 = strA0V;
            c24533BhK.A02 = migColorScheme2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V2.A00(c24533BhK);
        }
        return C2H5.A0C(c41681s62, c2h4A0V2, c29xA01);
    }
}
