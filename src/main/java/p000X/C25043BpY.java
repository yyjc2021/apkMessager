package p000X;

import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.BpY */
/* loaded from: classes6.dex */
public final class C25043BpY extends C1H4 {
    public final int A00;
    public final ImmutableList A01;
    public final float A02;
    public final FbUserSession A03;
    public final C29X A04;
    public final MigColorScheme A05;
    public final String A06;

    public C25043BpY(FbUserSession fbUserSession, C29X c29x, MigColorScheme migColorScheme, ImmutableList immutableList, String str, float f, int i) {
        C18P.A1I(fbUserSession, immutableList);
        C24750yX.A0G(migColorScheme, 7);
        this.A03 = fbUserSession;
        this.A01 = immutableList;
        this.A04 = c29x;
        this.A06 = str;
        this.A02 = f;
        this.A00 = i;
        this.A05 = migColorScheme;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        float f = this.A02;
        C41681s6 c41681s6 = c479229a.A06;
        int iApplyDimension = (int) TypedValue.applyDimension(1, f, AbstractC22358AkJ.A0J(c41681s6));
        C29T c29t = C29T.A07;
        EnumC25949CKv enumC25949CKv = EnumC25949CKv.WRAP;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0e(C0RG.A0C, 1));
        String str = this.A06;
        if (str != null) {
            c29xA0d = AbstractC165637oT.A0U(c29xA0d, str, 0);
        }
        C29X c29xA00 = c29xA0d.A00(this.A04);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setSize(iApplyDimension, iApplyDimension);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setColors(AbstractC12100Xa.A18(this.A01));
        int i = this.A00;
        if (i != 0) {
            gradientDrawable.setStroke(2, i);
        }
        gradientDrawable.setCornerRadius(iApplyDimension / 2.0f);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(gradientDrawable, c41681s62, 0);
        c49312FhA0g.A2T(ImageView.ScaleType.CENTER);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA0g);
        if (str != null) {
            C2HW c2hwA05 = C2HO.A05(c41681s62);
            FbUserSession fbUserSession = this.A03;
            C2HO c2ho = c2hwA05.A01;
            c2ho.A0K = fbUserSession;
            c2hwA05.A2Q(str);
            c2hwA05.A2P(this.A05.B7S());
            c2ho.A0N = AbstractC49822Hj.A04(c29t);
            c2ho.A03 = f / 2.0f;
            c2hwA05.A0R();
            c2hwA05.A0G();
            c2h4A0V.A00(c2hwA05.A2N());
        }
        return C2H5.A0g(c41681s6, c2h4A0V, c29xA00, null, null, null, enumC49622Gn, enumC25949CKv, false);
    }
}
