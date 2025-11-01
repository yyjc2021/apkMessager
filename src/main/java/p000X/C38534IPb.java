package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IPb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38534IPb extends C1H4 {
    public static final CallerContext A05 = CallerContext.A0B("GeoPrivateButton");
    public Drawable A00;
    public EnumC39900Iwj A01;
    public Integer A02;
    public String A03;
    public Function1 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean z;
        boolean z2;
        long jA0G = 0;
        long jA0G2 = 0;
        Object objA0M = AbstractC22352AkD.A0N(c479229a).A0M(EnumC32460FLc.class);
        if (objA0M == null) {
            objA0M = EnumC32460FLc.A04;
        }
        EnumC39900Iwj enumC39900Iwj = this.A01;
        Object objA00 = C2J4.A00(c479229a, new L8D(10, objA0M, c479229a, this), new Object[]{objA0M, false, enumC39900Iwj});
        int iA00 = AbstractC22359AkK.A00(c479229a, new HTR(26, c479229a, this), new Object[]{null, enumC39900Iwj});
        C28u c28u = C28u.CENTER;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29xA0R = AbstractC165637oT.A0R(C61692qy.A01(null, C0RG.A00, objA00, 2), C0RG.A0F, 2, true);
        float f = 1 - this.A02.intValue() != 0 ? 36.0f : 44.0f;
        C29X c29xA00 = C61682qx.A00(c29xA0R, C0RG.A0Y, 0, AbstractC22352AkD.A04(f));
        long jA06 = AbstractC165617oR.A06();
        if (this.A00 != null || this.A03 == null) {
            jA0G2 = AbstractC165627oS.A0G();
            z = true;
        } else {
            z = false;
        }
        if (this.A03 == null) {
            jA0G = AbstractC165627oS.A0G();
            z2 = true;
        } else {
            z2 = false;
        }
        C29X c29xA0T = AbstractC22360AkL.A0T(c29xA00, 0, jA06);
        if (z) {
            c29xA0T = C61682qx.A00(c29xA0T, C0RG.A1G, 0, jA0G2);
        }
        if (z2) {
            c29xA0T = C61682qx.A00(c29xA0T, C0RG.A02, 0, jA0G);
        }
        if (f < 44.0f) {
            c29xA0T = C80U.A00(c29xA0T, C0RG.A1G, AbstractC22352AkD.A04(AbstractC36436HSr.A00(44.0f, f)));
        }
        Function1 function1 = this.A04;
        if (function1 != null) {
            c29xA0T = AbstractC22360AkL.A0W(c29xA0T, AbstractC36435HSq.A1L(function1, 0), 2);
        }
        return new C38539IPg(c29xA0T, c28u, enumC49622Gn, C0RG.A01, new C22691Apr(iA00, 3, this), AbstractC165617oR.A04());
    }
}
