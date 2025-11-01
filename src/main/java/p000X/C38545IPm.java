package p000X;

import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.widget.ImageView;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import kotlin.jvm.functions.Function0;

/* renamed from: X.IPm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38545IPm extends C1H4 {
    public C29X A00;
    public C40343JAm A01;
    public ImagineVideoViewModel A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;

    public static final GradientDrawable A05(InterfaceC881248q interfaceC881248q) {
        GradientDrawable gradientDrawableA0Q = AbstractC36438HSt.A0Q();
        gradientDrawableA0Q.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        if (Build.VERSION.SDK_INT >= 29) {
            gradientDrawableA0Q.setColors(new int[]{AbstractC42038JuL.A03(interfaceC881248q, EnumC40033Iyx.A0L, null), AbstractC42038JuL.A03(interfaceC881248q, EnumC40033Iyx.A0K, null), AbstractC42038JuL.A03(interfaceC881248q, EnumC40033Iyx.A0J, null), AbstractC42038JuL.A03(interfaceC881248q, EnumC40033Iyx.A3m, null)}, new float[]{0.0f, 0.2f, 0.4f, 1.0f});
        }
        return gradientDrawableA0Q;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0169  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C24750yX.A0G(c479229a, 0);
        C42034JuE c42034JuE = (C42034JuE) AbstractC51082Nu.A00(c479229a, this.A02.A0Q);
        Object objA00 = C2J4.A00(c479229a, C43752Kka.A00(c479229a, this, 49), new Object[0]);
        long jA0B = AbstractC165627oS.A0B();
        long jA0C = AbstractC36439HSu.A0C(c479229a, new C43364KeC(c479229a, AbstractC165617oR.A02(c479229a, jA0B), AbstractC165627oS.A0E()), new Object[0]);
        C29X c29x = this.A00;
        Integer num = C0RG.A01;
        C61672qw c61672qwA0q = AbstractC165607oQ.A0q(num, 100.0f, 0);
        C29Y c29y = C29X.A02;
        if (c29x == c29y) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61672qwA0q);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
        Integer num2 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(c29xA00, num2, 100.0f, 0), C0RG.A0Y, C2GD.ABSOLUTE, 1);
        long jA04 = AbstractC165617oR.A04();
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(c29xA01, C0RG.A1G, 1, jA04), C0RG.A0N, 1, jA04);
        C40343JAm c40343JAm = this.A01;
        String str = c40343JAm.A05;
        if (str == null || str.length() == 0) {
            c2h4A0V.A00(new C38594IRl(null, null, null, ImageView.ScaleType.CENTER_CROP, null, null, C5LL.A02(c40343JAm.A03, null), null, c29xA002, "PromptPiecePreviewComponent", 0, false, true));
        } else {
            c2h4A0V.A00(new IQV(null, c29xA002, null, C0RG.A0C, str, c40343JAm.A02, null, 0L, true, true));
        }
        Function0 function0 = this.A03;
        c2h4A0V.A00(JHF.A00(c2h4A0V, c29y, function0));
        C29X c29xA012 = C61692qy.A01(null, num2, objA00, 2);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(100.0d);
        long jA08 = AbstractC22358AkJ.A08();
        C29X c29xA0W = AbstractC22362AkN.A0W(c29xA012, AbstractC165607oQ.A0r(0, jA08), 0, jDoubleToRawLongBits);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String str2 = c40343JAm.A01;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0R;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A1M;
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        C39687ItF c39687ItF = C39687ItF.A00;
        c2h4A0V2.A00(new IQY(null, null, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, str2, null, null, null, 0, 0, false));
        String str3 = c40343JAm.A00;
        EnumC40028Iys enumC40028Iys2 = EnumC40028Iys.A06;
        EnumC65342xb enumC65342xb2 = EnumC65342xb.CENTER;
        c2h4A0V2.A00(new IQY(null, null, enumC65342xb2, null, enumC40033Iyx, enumC40028Iys2, c39687ItF, str3, null, null, null, 0, 0, false));
        C29X c29xA003 = C61672qw.A00(null, num2, 100.0f, 0);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        CharSequence charSequence = c42034JuE.A07;
        int iIntValue = c42034JuE.A0B.intValue();
        if (iIntValue == 2) {
            function0 = this.A04;
        } else if (iIntValue == 1) {
            function0 = this.A05;
        } else if (iIntValue != 0) {
            throw C18N.A16();
        }
        C29X c29xA004 = C61672qw.A00(null, num2, 100.0f, 0);
        Integer num3 = C0RG.A0A;
        C29X c29xA005 = C61682qx.A00(c29xA004, num3, 0, jA08);
        if (c42034JuE.A0M) {
            z = c42034JuE.A0O ? false : true;
        }
        AbstractC165627oS.A1H(new IPY(c29xA005, EnumC40029Iyt.A1V, charSequence, function0, z), c41681s63, c2h4A0V3, c2h4A0V2, c29xA003);
        c2h4A0V.A00(AbstractC165607oQ.A0Z(new IQY(null, AbstractC165637oT.A0K(null, AbstractC165607oQ.A0s(num3, 0, jA0B), 0, jA0C), enumC65342xb2, null, EnumC40033Iyx.A2w, enumC40028Iys2, C39688ItG.A00(AbstractC165617oR.A03()), c42034JuE.A08, null, null, null, 0, 0, false), c41681s62, c2h4A0V2, c29xA0W));
        return C2H5.A0A(c41681s6, c2h4A0V, c29xA0d);
    }
}
