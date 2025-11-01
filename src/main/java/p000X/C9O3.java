package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.9O3 */
/* loaded from: classes5.dex */
public final class C9O3 extends C1H4 {
    public static final CallerContext A03 = CallerContext.A0B("AudioAvatarComposerButtonComponent");
    public int A00 = C01882._name_removed__res_0x7f190015;
    public C89744Gn A01;
    public C147186tn A02;

    public C9O3(C89744Gn c89744Gn, C147186tn c147186tn) {
        this.A02 = c147186tn;
        this.A01 = c89744Gn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        C208949wR c208949wR = (C208949wR) AbstractC29061Hl.A06(AbstractC165637oT.A0G(context), 69369);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C29675DwU(c208949wR, 20));
        if (((CharSequence) c2jgA00.A00()).length() == 0 && c208949wR != null) {
            c208949wR.A01(new C21360AIq(c2jgA00));
        }
        Resources resources = context.getResources();
        int i = this.A00;
        float dimension = resources.getDimension(i) * 0.15f;
        float dimension2 = resources.getDimension(i);
        float dimension3 = resources.getDimension(i) + dimension;
        OvalShape ovalShape = new OvalShape();
        ovalShape.resize(16.0f, 16.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        C147186tn c147186tn = this.A02;
        Integer num = c147186tn.A04;
        shapeDrawable.setColorFilter(C7AU.A00(C0RG.A0N, num != null ? num.intValue() : -1));
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0C, 0, AbstractC165617oR.A07((int) resources.getDimension(i)));
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(44.0d);
        Integer num2 = C0RG.A00;
        C29X c29xA0T = AbstractC165637oT.A0T(C61682qx.A00(C61682qx.A00(c29xA00, num2, 0, jDoubleToRawLongBits), C0RG.A09, 0, AbstractC165627oS.A0H()), C0RG.A1G, new C22611AoV(this, 30));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C2GD c2gd = C2GD.ABSOLUTE;
        C29X c29xA002 = C61682qx.A00(AbstractC165637oT.A0S(null, C0RG.A0Y, c2gd), num2, 0, jDoubleToRawLongBits);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C195319Je c195319JeA05 = C9PW.A05(c41681s63);
        int i2 = c147186tn.A00;
        c195319JeA05.A2Q(i2);
        c195319JeA05.A2P(3.0f);
        c195319JeA05.A2S(9);
        c195319JeA05.A0p(4.0f);
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s63);
        c195319JeA05.A19((int) resourcesA09.getDimension(i));
        c195319JeA05.A0D();
        c2h4A0V2.A00(c195319JeA05.A00);
        C195319Je c195319JeA052 = C9PW.A05(c41681s63);
        c195319JeA052.A2Q(i2);
        c195319JeA052.A2P(9.0f);
        c195319JeA052.A2S(6);
        c195319JeA052.A1J(((int) resourcesA09.getDimension(i)) - AbstractC165637oT.A05(c2h4A0V2, 4.0d));
        c195319JeA052.A19((int) resourcesA09.getDimension(i));
        c195319JeA052.A0D();
        AbstractC165627oS.A1H(c195319JeA052.A00, c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        C53E c53eA06 = C53C.A06(c41681s62);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04((String) c2jgA00.A00());
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c53eA06.A2P(uriA04);
        c53eA06.A2T(A03);
        c53eA06.A25(c2gd);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        c53eA06.A22(anonymousClass277, 0);
        c53eA06.A19((int) dimension3);
        c53eA06.A1J((int) dimension2);
        c53eA06.A0D();
        c2h4A0V.A00(c53eA06.A00);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
        c49312FhA05.A0p(16.0f);
        c49312FhA05.A0a(16.0f);
        c49312FhA05.A25(c2gd);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.END;
        c49312FhA05.A1v(anonymousClass2772, -3.0f);
        c49312FhA05.A1v(anonymousClass277, -3.0f);
        c49312FhA05.A2S(shapeDrawable);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        C49312Fh c49312FhA052 = C49302Fg.A05(c41681s62, 0);
        c49312FhA052.A0p(16.0f);
        c49312FhA052.A0a(16.0f);
        c49312FhA052.A25(c2gd);
        c49312FhA052.A1v(anonymousClass2772, -3.0f);
        c49312FhA052.A1v(anonymousClass277, -3.0f);
        c49312FhA052.A2S(c208949wR != null ? AbstractC93754aD.A0O().A0A(EnumC34131dQ.A5n, i2) : null);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA052);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0T);
    }
}
