package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;

/* renamed from: X.9MR, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9MR extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public FbUserSession A04;
    public BT5 A05;
    public C89744Gn A06;
    public MigColorScheme A07;
    public EnumC139026fD A08;
    public List A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        EnumC34141dR enumC34141dR;
        C2JK c2jk;
        int i;
        int iA06;
        int i2;
        C24750yX.A0G(c479229a, 0);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        EnumC139026fD enumC139026fD = this.A08;
        EnumC139026fD enumC139026fD2 = EnumC139026fD.A05;
        if (enumC139026fD == enumC139026fD2) {
            enumC34141dR = EnumC34141dR.A2e;
            c2jk = this.A05.A00 ? C2JK.SIZE_24 : C2JK.SIZE_32;
            iA06 = this.A03;
            i = this.A02;
            i2 = 2132030098;
        } else {
            enumC34141dR = EnumC34141dR.A2N;
            c2jk = C2JK.SIZE_32;
            i = this.A00;
            iA06 = this.A01;
            i2 = 2132031813;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C79083lw c79083lwA05 = C79073lv.A05(c41681s6);
        c79083lwA05.A2T(this.A07);
        c79083lwA05.A2S(c45761zkA0O.A07(enumC34141dR, c2jk));
        c79083lwA05.A2U("");
        List list = this.A09;
        if (list != null && enumC139026fD == enumC139026fD2) {
            iA06 = AbstractC93754aD.A06(list, 1);
        }
        C2O6 c2o6 = new C2O6(iA06, iA06);
        C79073lv c79073lv = c79083lwA05.A01;
        c79073lv.A04 = c2o6;
        AbstractC165617oR.A1O(c79083lwA05, C0RG.A0Y);
        boolean z = !this.A0A;
        c79083lwA05.A2M(z);
        BT5 bt5 = this.A05;
        if (bt5.A00 && enumC139026fD == enumC139026fD2) {
            c79073lv.A05 = EnumC44601xd.A04;
        } else {
            c79083lwA05.A15(0);
        }
        C29Y c29y = C29X.A02;
        Context contextA00 = AbstractC480329m.A00(c479229a);
        C9Ro c9Ro = new C9Ro();
        Object obj = bt5.A03;
        Integer num = C0RG.A01;
        Resources resources = contextA00.getResources();
        int dimensionPixelSize = obj == num ? resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190039) / 2 : resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000a);
        int dimensionPixelSize2 = contextA00.getResources().getDimensionPixelSize(2132344832);
        C1290065y c1290065y = new C1290065y(AbstractC204249mj.A00(contextA00) ? AbstractC165647oU.A0T(dimensionPixelSize, dimensionPixelSize2) : AbstractC165647oU.A0T(dimensionPixelSize2, dimensionPixelSize));
        if (list != null) {
            C21060A0n c21060A0n = new C21060A0n(C0RG.A00, AbstractC12100Xa.A18(list));
            if (c9Ro.A01 != c21060A0n) {
                c9Ro.A01 = c21060A0n;
                c9Ro.invalidateSelf();
            }
        } else {
            c9Ro.A05(i, false);
        }
        c9Ro.setAlpha(Color.alpha(i));
        c9Ro.A06(c1290065y);
        Integer num2 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0U(AbstractC165637oT.A0R(C61692qy.A01(C61682qx.A00(C61682qx.A00(C61682qx.A00(AbstractC165637oT.A0V(num2, c9Ro, 2), num2, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190039)), C0RG.A0C, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190039)), C0RG.A02, 0, Double.doubleToRawLongBits(obj == num ? 2.0f : 0.0f)), C0RG.A1G, new C22611AoV(this, 31), 2), C0RG.A0F, 2, z), AbstractC480029j.A08(c479229a, i2), 0), num, "android.widget.Button", 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(c79083lwA05.A2O());
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA01);
    }
}
