package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01925;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bqg */
/* loaded from: classes6.dex */
public final class C25113Bqg extends C1H4 {
    public final int A00;
    public final ImageView.ScaleType A01;
    public final C29X A02;
    public final C29T A03;
    public final MigColorScheme A04;
    public final Function0 A05;
    public final Function0 A06;
    public final boolean A07;
    public final FbUserSession A08;
    public final boolean A09;
    public final boolean A0A;

    public C25113Bqg(ImageView.ScaleType scaleType, FbUserSession fbUserSession, C29X c29x, C29T c29t, MigColorScheme migColorScheme, Function0 function0, Function0 function02, int i, boolean z, boolean z2, boolean z3) {
        AbstractC165617oR.A1U(fbUserSession, 1, migColorScheme);
        this.A08 = fbUserSession;
        this.A02 = c29x;
        this.A00 = i;
        this.A06 = function0;
        this.A05 = function02;
        this.A0A = z;
        this.A01 = scaleType;
        this.A04 = migColorScheme;
        this.A09 = z2;
        this.A07 = z3;
        this.A03 = c29t;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0E;
        C24750yX.A0G(c479229a, 0);
        C51932Rw c51932RwA0P = AbstractC22359AkK.A0P("TALK_LABEL_KEY");
        c51932RwA0P.A01(0.0f);
        c51932RwA0P.A03(C2IU.A06);
        c51932RwA0P.A01(0.0f);
        C2S1.A00(c479229a, c51932RwA0P);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C29960E3b.A00(this, 31));
        Function1 function1A012 = AbstractC76923hg.A01(c479229a, C29960E3b.A00(this, 30));
        int i = this.A00;
        Object objA00 = C2J4.A00(c479229a, new C22392Aks(this, 31), AnonymousClass001.A1Z(i));
        C24750yX.A0C(objA00);
        Drawable drawable = (Drawable) objA00;
        if (this.A0A) {
            FbUserSession fbUserSession = this.A08;
            Object objA01 = C272118f.A01(67762);
            C24070BZr c24070BZrA05 = C22537AnH.A05(c479229a.A06);
            c24070BZrA05.A2O(C01925.f3789xfbb2ed2e);
            C29Y c29y = C29X.A02;
            AbstractC22360AkL.A1D(c24070BZrA05, AbstractC22361AkM.A0P(null, function1A012), C0RG.A00, function1A01);
            AbstractC22356AkH.A1E(c24070BZrA05);
            c24070BZrA05.A0t(4.0f);
            c24070BZrA05.A0r(6.0f);
            c24070BZrA05.A0G();
            AbstractC165607oQ.A1M(c24070BZrA05);
            c24070BZrA05.A2P(new SH6(objA01, fbUserSession, 0));
            c24070BZrA05.A0D();
            c1gbA0E = c24070BZrA05.A00;
        } else {
            if (this.A09) {
                String strA08 = AbstractC480029j.A08(c479229a, this.A07 ? 2132026789 : 2132034762);
                C29Y c29y2 = C29X.A02;
                C29X c29xA0V = AbstractC22360AkL.A0V(null, function1A01);
                Integer num = C0RG.A1G;
                C29X c29xA00 = C80U.A00(AbstractC165637oT.A0T(c29xA0V, num, function1A012), num, AbstractC480029j.A04(c479229a));
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                C41681s6 c41681s62 = c2h4A0V.A00;
                C2GG c2ggA05 = C2GF.A05(c41681s62);
                AbstractC49322Fi.A00(c2ggA05, this.A02);
                c2ggA05.A2U(this.A01);
                AbstractC22353AkE.A1H(c2ggA05, c2h4A0V, 2132026799);
                c2ggA05.A2P(i);
                c2ggA05.A0t(2.0f);
                c2ggA05.A2T(drawable);
                AbstractC165617oR.A17(c2ggA05, c2h4A0V);
                C2HE c2heA05 = C2H9.A05(c41681s62, 0);
                c2heA05.A2p(this.A04);
                c2heA05.A2q(strA08);
                c2heA05.A2o(this.A03);
                c2heA05.A2T();
                c2heA05.A2C("TALK_LABEL_KEY");
                c2heA05.A0G();
                c2heA05.A2g(1);
                AbstractC93744aC.A1H(c2h4A0V, c2heA05);
                return C2H5.A0Y(c41681s6, c2h4A0V, c29xA00);
            }
            C2GG c2ggA052 = C2GF.A05(c479229a.A06);
            C29X c29x = this.A02;
            C29Y c29y3 = C29X.A02;
            C29X c29xA0V2 = AbstractC22360AkL.A0V(null, function1A01);
            Integer num2 = C0RG.A1G;
            AbstractC49322Fi.A00(c2ggA052, c29x.A00(C80U.A00(AbstractC165637oT.A0T(c29xA0V2, num2, function1A012), num2, AbstractC480029j.A04(c479229a))));
            c2ggA052.A0G();
            c2ggA052.A2U(this.A01);
            AbstractC22353AkE.A1H(c2ggA052, c479229a, 2132026799);
            c2ggA052.A2P(i);
            c2ggA052.A2T(drawable);
            c1gbA0E = AbstractC22352AkD.A0E(c2ggA052);
        }
        C24750yX.A0C(c1gbA0E);
        return c1gbA0E;
    }
}
