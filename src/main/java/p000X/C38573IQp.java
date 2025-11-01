package p000X;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.util.TypedValue;
import android.widget.ImageView;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.IQp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38573IQp extends C1H4 {
    public static final Integer A04 = C0RG.A0C;
    public AbstractC189058vW A00;
    public J94 A01;
    public C41780JnQ A02;
    public boolean A03;

    @NeverInline
    public C38573IQp(AbstractC189058vW abstractC189058vW, J94 j94) {
        boolean zA1W = AbstractC93744aC.A1W(j94);
        this.A01 = j94;
        this.A02 = null;
        this.A00 = abstractC189058vW;
        this.A03 = zA1W;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Uri uri;
        C24750yX.A0G(c479229a, 0);
        C40344JAn c40344JAn = this.A01.A00;
        Float f = c40344JAn.A01;
        float fFloatValue = f != null ? f.floatValue() : 0.0f;
        int iA03 = C18P.A03(c40344JAn.A03);
        int iA032 = C18P.A03(c40344JAn.A04);
        EnumC40033Iyx enumC40033Iyx = this.A03 ? EnumC40033Iyx.A2U : EnumC40033Iyx.A2Q;
        C2JG c2jgA00 = C2JB.A00(c479229a, C43682KjQ.A00);
        if (fFloatValue == 0.0f || iA03 == 0 || iA032 == 0 || (uri = c40344JAn.A00) == null || AbstractC165627oS.A1Y(c2jgA00)) {
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            C29Y c29y = C29X.A02;
            C29X c29xA0P = AbstractC165637oT.A0P(null, C0RG.A00, 0);
            String str = c40344JAn.A07;
            if (str == null) {
                str = "";
            }
            return AbstractC22355AkG.A0K(new IQY(null, c29xA0P, EnumC65342xb.CENTER, null, enumC40033Iyx, EnumC40028Iys.A06, C39687ItF.A00, str, null, null, null, 0, 0, false), c41681s6, c2h4A0V);
        }
        C41681s6 c41681s62 = c479229a.A06;
        Context contextA00 = C41681s6.A00(c41681s62);
        int iApplyDimension = fFloatValue > 0.0f ? (int) ((iA03 * TypedValue.applyDimension(2, AbstractC42038JuL.A01(c479229a, EnumC40029Iyt.A0j), C18O.A08(contextA00))) / fFloatValue) : iA03;
        int i = (iA032 * iApplyDimension) / iA03;
        float fA05 = iApplyDimension / AbstractC36438HSt.A05(contextA00);
        float fA052 = i / AbstractC36438HSt.A05(contextA00);
        C41780JnQ c41780JnQ = this.A02;
        int iA033 = AbstractC42038JuL.A03(c479229a, enumC40033Iyx, c41780JnQ != null ? c41780JnQ.A04 : null);
        C29Y c29y2 = C29X.A02;
        Float f2 = c40344JAn.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A08, 0, AbstractC165617oR.A07((int) (f2 != null ? f2.floatValue() : 0.0f)));
        C43987Koe c43987KoeA00 = C43987Koe.A00(c479229a, this, 46);
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(c29xA00, num, c43987KoeA00);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        long jA0P = AbstractC36437HSs.A0P();
        c2h4A0V2.A00(new BtZ(new C38594IRl(new PorterDuffColorFilter(iA033, PorterDuff.Mode.SRC_IN), null, null, ImageView.ScaleType.FIT_CENTER, new C42427K7d(c479229a, c2jgA00, 1), null, C5LL.A01(uri, C05A.A0D(C18O.A0y("meta_ai_max_width", i), C18O.A0y("meta_ai_max_height", iApplyDimension))), null, AbstractC165637oT.A0J(AbstractC165637oT.A0O(null, num, fA052, 0), fA05, 0), c40344JAn.A06, 0, false, true), null, null, null, null, 1, AbstractC165617oR.A04(), jA0P, false, false));
        return C2H5.A0a(c41681s62, c2h4A0V2, c29xA0Y);
    }
}
