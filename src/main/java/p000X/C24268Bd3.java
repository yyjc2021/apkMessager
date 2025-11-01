package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bd3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24268Bd3 extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public List A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(120.0d * 1.1d);
        Integer num = C0RG.A00;
        C29X c29xA0T = AbstractC165637oT.A0T(C61692qy.A01(C61692qy.A01(AbstractC165647oU.A0P(null, num, 0, jDoubleToRawLongBits), num, C28u.CENTER, 1), C0RG.A0Y, C2GD.RELATIVE, 1), C0RG.A0D, "msgr_quicksnap_preview_card");
        float[] fArr = {-12.0f, 12.0f, 0.0f};
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        List list = this.A02;
        int iMin = Math.min(3, list.size());
        for (int i = 0; i < iMin; i++) {
            String str = ((C23926BRd) list.get(i)).A03;
            float f = fArr[i];
            String strA0V = AbstractC10760Rg.A0V("msgr_quicksnap_preview_card_", i);
            MigColorScheme migColorScheme = this.A01;
            AbstractC22361AkM.A0y(1, str, strA0V, migColorScheme);
            C24533BhK c24533BhK = new C24533BhK();
            c24533BhK.A03 = str;
            c24533BhK.A00 = f;
            c24533BhK.A01 = HucClient.BODY_UPLOAD_TIMEOUT_SECONDS;
            c24533BhK.A04 = strA0V;
            c24533BhK.A02 = migColorScheme;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c24533BhK);
        }
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA0T);
    }
}
