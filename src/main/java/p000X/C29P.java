package p000X;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.29P */
/* loaded from: classes2.dex */
public final class C29P extends C1H4 {
    public static final C29T A08 = C29T.A06;
    public static final C33331bj A09;
    public final int A00;
    public final TextUtils.TruncateAt A01;
    public final FbUserSession A02;
    public final C29X A03;
    public final C29W A04;
    public final C4CU A05;
    public final U9Q A06;
    public final MigColorScheme A07;

    static {
        C33291be c33291be = new C33291be();
        c33291be.A01 = Integer.valueOf(C01892.messenger_wordmark__light);
        c33291be.A00 = Integer.valueOf(C01892.messenger_wordmark__dark);
        A09 = c33291be.A00();
    }

    public C29P(TextUtils.TruncateAt truncateAt, FbUserSession fbUserSession, C29X c29x, C29W c29w, C4CU c4cu, U9Q u9q, MigColorScheme migColorScheme, int i) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 2);
        this.A02 = fbUserSession;
        this.A07 = migColorScheme;
        this.A05 = c4cu;
        this.A06 = u9q;
        this.A00 = i;
        this.A01 = truncateAt;
        this.A04 = c29w;
        this.A03 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C4CU c4cu = this.A05;
        if (c4cu instanceof C29U) {
            Drawable drawableA07 = AbstractC480029j.A07(c479229a, ((Number) this.A07.CsK(A09)).intValue());
            C29X c29x = this.A03;
            C29X c29xA00 = null;
            if (c29x != null) {
                C29Y c29y = C29X.A02;
                C29X c29x2 = new C29X(null, new C61672qw(C0RG.A01, 100.0f, 0));
                C28u c28u = C28u.CENTER;
                Integer num = C0RG.A00;
                c29xA00 = c29x.A00(new C29X(new C29X(new C29X(new C29X(c29x2, new C61692qy(num, c28u, 1)), new C61692qy(num, true, 0)), new C61692qy(C0RG.A08, true, 0)), new C61692qy(C0RG.A0N, c479229a.A06.A0P(2132026342), 0)));
            }
            ImageView.ScaleType scaleType = AbstractC49292Ff.A00(AbstractC480329m.A00(c479229a)) ? ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_START;
            C49312Fh c49312FhA05 = C49302Fg.A05(c479229a.A06, 0);
            c49312FhA05.A2S(drawableA07);
            c49312FhA05.A2T(scaleType);
            c49312FhA05.A2P();
            AbstractC49322Fi.A00(c49312FhA05, c29xA00);
            return c49312FhA05.A2N();
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2HW c2hwA05 = C2HO.A05(c41681s6);
        FbUserSession fbUserSession = this.A02;
        C2HO c2ho = c2hwA05.A01;
        c2ho.A0K = fbUserSession;
        C24750yX.A0K(c4cu, "null cannot be cast to non-null type com.facebook.mds.litho.custom.text.fbsans.TextStyle.Default");
        c2hwA05.A2Q(((C64372vr) c4cu).A00);
        c2ho.A0G = !C24750yX.areEqual(((C1D3) C272118f.A01(16469)).A04().getLanguage(), "en") ? AbstractC49822Hj.A04(A08).A00(AbstractC480329m.A00(c479229a)) : C0NA.A01(c41681s6.A0C, R.font.FacebookSans_Bd);
        c2ho.A03 = AbstractC49822Hj.A03(A08).textSizeSp;
        c2hwA05.A2P(this.A07.CsG(this.A06));
        c2ho.A00 = ((AbstractC88894Cm) c2hwA05).A02.A01(0.36f);
        c2ho.A0A = this.A00;
        c2ho.A0I = this.A01;
        c2ho.A0L = this.A04;
        AbstractC49322Fi.A00(c2hwA05, this.A03);
        c2hwA05.A2D(true);
        C2HO c2hoA2N = c2hwA05.A2N();
        C24750yX.A0F(c2hoA2N);
        return c2hoA2N;
    }
}
