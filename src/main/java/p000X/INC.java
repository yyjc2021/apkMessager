package p000X;

import android.widget.ImageView;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class INC extends C1H4 {
    public C29X A00;
    public C40343JAm A01;
    public ImagineVideoViewModel A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;

    /* JADX WARN: Removed duplicated region for block: B:31:0x013f  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        Integer num;
        Integer num2;
        C29X c29xA0T;
        InterfaceC44335Kuv interfaceC44335Kuv;
        Function0 function0;
        boolean z;
        C24750yX.A0G(c479229a, 0);
        C42034JuE c42034JuE = (C42034JuE) AbstractC51082Nu.A00(c479229a, this.A02.A0Q);
        long jA0C = AbstractC36439HSu.A0C(c479229a, new C43364KeC(c479229a, 0, AbstractC165627oS.A0E()), new Object[0]);
        Object objA00 = C2J4.A00(c479229a, C43760Kki.A01(c479229a, 19), new Object[0]);
        long jA08 = AbstractC22358AkJ.A08();
        C29X c29x = this.A00;
        C29X c29x2 = c29x;
        Integer num3 = C0RG.A03;
        C61682qx c61682qxA0s = AbstractC165607oQ.A0s(num3, 0, jA0C);
        C29Y c29y = C29X.A02;
        if (c29x == c29y) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61682qxA0s);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        EnumC40025Iyp enumC40025Iyp = EnumC40025Iyp.A0f;
        if (AbstractC42038JuL.A0E(c2h4A0V, enumC40025Iyp)) {
            num = C0RG.A00;
            C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
            long jA06 = AbstractC165617oR.A06();
            num2 = C0RG.A0D;
            c29xA0T = C61682qx.A00(c29xA00, num2, 0, jA06);
        } else {
            num = C0RG.A00;
            C29X c29xA002 = C61672qw.A00(null, num, 100.0f, 0);
            long jA07 = AbstractC22357AkI.A07();
            long jA062 = AbstractC165617oR.A06();
            C29X c29xA003 = C61682qx.A00(c29xA002, C0RG.A0A, 0, jA07);
            num2 = C0RG.A0D;
            c29xA0T = AbstractC22360AkL.A0T(C61682qx.A00(c29xA003, num2, 0, jA062), 0, jA08);
        }
        C29X c29xA0U = AbstractC42038JuL.A0E(c2h4A0V, enumC40025Iyp) ? c29y : AbstractC36439HSu.A0U(null, C0RG.A05, objA00);
        Integer num4 = C0RG.A0Y;
        C61672qw c61672qwA0q = AbstractC165607oQ.A0q(num4, 1.7777778f, 1);
        if (c29xA0U == c29y) {
            c29xA0U = null;
        }
        C29X c29xA0d2 = AbstractC165607oQ.A0d(c29xA0U, c61672qwA0q);
        C40343JAm c40343JAm = this.A01;
        String str = c40343JAm.A05;
        if (str == null || str.length() == 0) {
            interfaceC44335Kuv = null;
            c2h4A0V.A00(new C38594IRl(null, null, null, ImageView.ScaleType.CENTER_CROP, null, AbstractC42038JuL.A0E(c2h4A0V, enumC40025Iyp) ? null : C53U.A00(AbstractC22358AkJ.A01(c2h4A0V, jA08)), C5LL.A02(c40343JAm.A03, null), null, c29xA0T.A00(c29xA0d2), "PromptPieceLandscapeAssetPreviewComponent", 0, false, true));
        } else {
            C41681s6 c41681s62 = c2h4A0V.A00;
            interfaceC44335Kuv = null;
            AbstractC165627oS.A1I(new IQV(null, c29xA0d2, null, C0RG.A0C, str, c40343JAm.A02, null, 0L, true, true), c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, c29xA0T);
        }
        C61682qx c61682qxA0r = AbstractC165607oQ.A0r(0, jA08);
        if (c29x2 == c29y) {
            c29x2 = null;
        }
        C29X c29xA0d3 = AbstractC165607oQ.A0d(c29x2, c61682qxA0r);
        C41681s6 c41681s63 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
        String str2 = c40343JAm.A01;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0R;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA004 = C61682qx.A00(null, num3, 0, jA0G);
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        C39687ItF c39687ItF = C39687ItF.A00;
        c2h4A0V2.A00(new IQY(null, c29xA004, enumC65342xb, interfaceC44335Kuv, enumC40033Iyx, enumC40028Iys, c39687ItF, str2, null, null, null, 0, 0, false));
        String str3 = c40343JAm.A00;
        EnumC40028Iys enumC40028Iys2 = EnumC40028Iys.A16;
        EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A3u;
        EnumC65342xb enumC65342xb2 = EnumC65342xb.CENTER;
        c2h4A0V2.A00(new IQY(null, C61682qx.A00(null, num2, 0, jA08), enumC65342xb2, interfaceC44335Kuv, enumC40033Iyx2, enumC40028Iys2, c39687ItF, str3, null, null, null, 0, 0, false));
        CharSequence charSequence = c42034JuE.A07;
        int iIntValue = c42034JuE.A0B.intValue();
        if (iIntValue == 2) {
            function0 = this.A04;
        } else if (iIntValue == 1) {
            function0 = this.A05;
        } else {
            if (iIntValue != 0) {
                throw C18N.A16();
            }
            function0 = this.A03;
        }
        C29X c29xA005 = C61682qx.A00(C61672qw.A00(null, num, 100.0f, 0), num2, 0, jA0G);
        if (c42034JuE.A0M) {
            z = c42034JuE.A0O ? false : true;
        }
        c2h4A0V2.A00(new IPY(c29xA005, EnumC40029Iyt.A1V, charSequence, function0, z));
        c2h4A0V.A00(AbstractC36439HSu.A0R(new IQY(null, AbstractC165637oT.A0O(null, num2, 8.0d, 0), enumC65342xb2, null, EnumC40033Iyx.A2w, EnumC40028Iys.A0i, C39688ItG.A00(AbstractC165617oR.A03()), c42034JuE.A08, null, null, null, 0, 0, false), c41681s63, c2h4A0V2, c29xA0d3));
        if (AbstractC42038JuL.A0E(c2h4A0V, EnumC40025Iyp.A0e)) {
            Function0 function02 = this.A03;
            C29X c29xA01 = C61692qy.A01(null, num4, C2GD.ABSOLUTE, 1);
            long jA04 = AbstractC165617oR.A04();
            c2h4A0V.A00(JHF.A00(c2h4A0V, C61682qx.A00(C61682qx.A00(c29xA01, C0RG.A0N, 1, jA04), num4, 1, jA04), function02));
        }
        return C2H5.A07(c41681s6, c2h4A0V, c29xA0d);
    }
}
