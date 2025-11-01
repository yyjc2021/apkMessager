package p000X;

import android.content.res.Resources;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.resharehub.model.ReshareHubTabModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.EvI, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31891EvI extends C1H4 {
    public FbUserSession A00;
    public ReshareHubTabModel A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        ReshareHubTabModel reshareHubTabModel = this.A01;
        String str = reshareHubTabModel.A07;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str2 = reshareHubTabModel.A06;
        if (str2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        HTD htd = (HTD) C272118f.A01(67301);
        Object objA05 = AbstractC272018e.A05(98361);
        int iA05 = htd.A05();
        C41681s6 c41681s6 = c479229a.A06;
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
        int dimensionPixelSize = (((iA05 - resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f190039)) - resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f190029)) - resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f190025)) / 2;
        int i = 0 < dimensionPixelSize ? dimensionPixelSize : 0;
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C61672qw(C0RG.A00, 100.0f, 0));
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C29T c29t = C29T.A08;
        C29V c29v = C29V.A09;
        MigColorScheme migColorScheme = this.A02;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(20.0d);
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jDoubleToRawLongBits);
        long j = i | 9221401712017801216L;
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA002 = C61682qx.A00(c29xA00, C0RG.A0A, 0, j);
        Integer num2 = C0RG.A0D;
        C29X c29xA003 = C61682qx.A00(c29xA002, num2, 0, jA0G);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A00.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA003, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false));
        c2h4A00.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(C61682qx.A00(null, num, 0, Double.doubleToRawLongBits(40.0d)), num2, 0, jA0G), null, enumC49722Gy, C29V.A0B, null, C29T.A02, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false));
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c2h4A00.A00);
        c24067BZoA05.A2P(2132031711);
        c24067BZoA05.A2R(migColorScheme);
        AbstractC165617oR.A1L(c24067BZoA05, new C22549AnT(21, objA05, c2h4A00, this));
        return AbstractC165607oQ.A0Z(c24067BZoA05.A2N(), c41681s6, c2h4A00, c29xA0d);
    }
}
