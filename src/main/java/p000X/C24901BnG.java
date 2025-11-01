package p000X;

import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.BnG */
/* loaded from: classes6.dex */
public final class C24901BnG extends C1H4 {
    public static final CallerContext A02 = CallerContext.A0B("MetaAiComposerPreviewComponent");
    public BTH A00;
    public InterfaceC22548AnS A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        float fA05 = AbstractC165637oT.A05(c479229a, 6.0d);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        AbstractC165607oQ.A1J(c53gA0E, fA05);
        C53F c53fA0G = AbstractC22352AkD.A0G(c53gA0E);
        C41681s6 c41681s6 = c479229a.A06;
        C53E c53eA06 = C53C.A06(c41681s6);
        BTH bth = this.A00;
        c53eA06.A2P((Uri) bth.A01);
        c53eA06.A0p(56.0f);
        c53eA06.A0a(56.0f);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A0C;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 0.0f, 1));
        C28u c28u = C28u.CENTER;
        Integer num2 = C0RG.A00;
        AbstractC22361AkM.A1D(c53eA06, c29xA0d, num2, c28u, 1);
        c53eA06.A2G(true);
        c53eA06.A2R(c53fA0G);
        c53eA06.A2O(1.0f);
        c53eA06.A2T(A02);
        C53C c53cA0E = AbstractC165617oR.A0E(c53eA06);
        float fA052 = AbstractC165637oT.A05(c479229a, 18.0d);
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        float[] fArr = new float[8];
        int i = 0;
        do {
            fArr[i] = fA052;
            i++;
        } while (i < 8);
        shapeDrawable.setShape(new RoundRectShape(fArr, null, null));
        shapeDrawable.getPaint().setColor(this.A01.CsH(C0RG.A0Y));
        C29X c29xA01 = C61692qy.A01(null, num2, shapeDrawable, 2);
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA0L = AbstractC165637oT.A0L(AbstractC165637oT.A0M(C61682qx.A00(c29xA01, C0RG.A09, 0, jA0G), AbstractC22353AkE.A0m(0, jA0G), 0, jA0G), AbstractC165607oQ.A0r(0, jA0G), 0, AbstractC165617oR.A05());
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c53cA0E, c41681s6);
        Integer num3 = C0RG.A1G;
        C29X c29xA00 = C61672qw.A00(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0s(num3, 0, jA0G), num, 1.0f, 1), num, 20.0f, 0);
        Integer num4 = C0RG.A0u;
        C29X c29xA0R = AbstractC165637oT.A0R(c29xA00, num4, 2, true);
        C41681s6 c41681s62 = c2h4A0O.A00;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        String str = bth.A04;
        if (str == null) {
            str = "";
        }
        Integer num5 = C0RG.A0c;
        Integer num6 = C0RG.A15;
        C29W c29w = C29W.A08;
        c2h4A0V.A00(new C9NZ(null, c29w, str, num6, num5, 1, true));
        String str2 = bth.A02;
        if (str2 == null) {
            str2 = "";
        }
        c2h4A0V.A00(new C9NZ(null, c29w, str2, num4, num5, 1, true));
        String str3 = bth.A03;
        c2h4A0V.A00(new C9NZ(null, c29w, str3 != null ? str3 : "", num3, C0RG.A0e, 1, true));
        return AbstractC165617oR.A0J(C2H5.A09(c41681s62, c2h4A0V, c29xA0R), c41681s6, c2h4A0O, c29xA0L);
    }
}
