package p000X;

import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.PathShape;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BfJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24408BfJ extends C1H4 {
    public float A00;
    public long A01;
    public MigColorScheme A02;
    public Function0 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        long j = this.A01;
        float fA01 = AbstractC22358AkJ.A01(c479229a, j);
        float fA012 = AbstractC22358AkJ.A01(c479229a, j);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new PathShape(JFU.A00(AbstractC165617oR.A02(c479229a, j)), fA01, fA012));
        shapeDrawable.setIntrinsicWidth((int) fA01);
        shapeDrawable.setIntrinsicHeight((int) fA012);
        Paint paint = shapeDrawable.getPaint();
        MigColorScheme migColorScheme = this.A02;
        paint.setColor(migColorScheme.BOd());
        shapeDrawable.setAlpha(31);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        Integer num2 = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(c29xA0d, num2, 100.0f, 0), num, c28u, 1);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num3 = C0RG.A0Y;
        C29X c29xA012 = C61692qy.A01(C61692qy.A01(c29xA01, num3, c2gd, 1), C0RG.A1G, C22690Apq.A01(this, 20), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA00 = C61672qw.A00(AbstractC165637oT.A0R(C61692qy.A01(C61692qy.A01(AbstractC165647oU.A0Q(C61692qy.A01(null, num, shapeDrawable, 2), num, num2, 100.0f, 0), num, c28u, 1), num3, c2gd, 1), C0RG.A0C, 2, false), num2, this.A00, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(C2H5.A0Q(c41681s62, c29xA00), c41681s62, c2h4A0V);
        String strA0P = AbstractC22352AkD.A0M(new C4A4(ImageView.ScaleType.CENTER_INSIDE, EnumC34131dQ.A6J, EnumC45771zl.SIZE_32, null, EnumC45781zm.A0J, migColorScheme, num2), c2h4A0P).A0P(2132031355);
        C29T c29t = C29T.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A03;
        C29V c29v = C29V.A09;
        long jA0F = AbstractC165627oS.A0F();
        C29X c29xA002 = C61682qx.A00(null, C0RG.A09, 0, jA0F);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        AbstractC22359AkK.A1H(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA002, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA0P, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s62, c2h4A0P, c2h4A0V);
        String strA0P2 = c41681s62.A0P(2132031354);
        return AbstractC165607oQ.A0a(new C2H1(Layout.Alignment.ALIGN_CENTER, truncateAt, interfaceC90634Ku, null, C61682qx.A00(null, C0RG.A0A, 0, jA0F), null, EnumC49722Gy.A04, c29v, null, C29T.A08, migColorScheme, null, strA0P2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s6, c2h4A0V, c29xA012);
    }
}
