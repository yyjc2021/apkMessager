package p000X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.sharedalbum.viewstate.SharedAlbumViewState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Bpz */
/* loaded from: classes6.dex */
public final class C25070Bpz extends C1H4 {
    public final int A00;
    public final SharedAlbumViewState A01;
    public final MigColorScheme A02;
    public final Function2 A03;
    public final FbUserSession A04;
    public final C1GB A05;
    public final C29X A06;
    public final boolean A07;

    public C25070Bpz(FbUserSession fbUserSession, C1GB c1gb, C29X c29x, SharedAlbumViewState sharedAlbumViewState, MigColorScheme migColorScheme, Function2 function2, int i, boolean z) {
        AbstractC93764aE.A0k(1, fbUserSession, migColorScheme, sharedAlbumViewState);
        C24750yX.A0G(function2, 6);
        this.A04 = fbUserSession;
        this.A00 = i;
        this.A02 = migColorScheme;
        this.A01 = sharedAlbumViewState;
        this.A05 = c1gb;
        this.A03 = function2;
        this.A06 = c29x;
        this.A07 = z;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        String strA00;
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A06;
        Integer num = C0RG.A01;
        C61672qw c61672qwA0q = AbstractC165607oQ.A0q(num, 1.0f, 1);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61672qwA0q);
        long jA08 = AbstractC22358AkJ.A08();
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA0N = AbstractC22362AkN.A0N(c29xA0d, 4.0d, 0);
        Integer num2 = C0RG.A1G;
        C29X c29xA01 = C61692qy.A01(AbstractC22362AkN.A0U(c29xA0N, AbstractC165607oQ.A0s(num2, 0, jA08), 0, jA0G), num2, C22540AnK.A01(this, 31), 2);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        SharedAlbumViewState sharedAlbumViewState = this.A01;
        List list = sharedAlbumViewState.A06;
        if (!list.isEmpty()) {
            c2h4A0V.A00(new C9OG(this.A04, this.A02, EnumC190538yA.A04, String.valueOf(sharedAlbumViewState.A02), null, list, false));
        }
        C28u c28u2 = C28u.STRETCH;
        EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.CENTER;
        C29X c29xA0I = AbstractC22362AkN.A0I(AbstractC165637oT.A0P(C61672qw.A00(null, num, 1.0f, 1), C0RG.A00, 0), 24.0d, 0);
        Integer num3 = C0RG.A0u;
        C29X c29xA012 = C61692qy.A01(c29xA0I, num3, true, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String str = sharedAlbumViewState.A05;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(17.0d);
        MigColorScheme migColorScheme = this.A02;
        int iB7S = migColorScheme.B7S();
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s63, str, 0, iB7S);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, 0, jDoubleToRawLongBits);
        AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC22364AkP.A14(c2imA0Y, true);
        AbstractC22361AkM.A1M(c2h4A0V2, c2imA0Y, jA04);
        c2imA0Y.A2Z(0.0f);
        AbstractC165637oT.A1J(c2imA0Y, true, false);
        AbstractC165627oS.A1K(c2h4A0V2, c2imA0Y);
        long j = sharedAlbumViewState.A01;
        long j2 = sharedAlbumViewState.A03;
        if (j2 > j) {
            i = 2132018537;
            strA00 = D4B.A00.A00(AbstractC480329m.A00(c2h4A0V2), j2);
        } else {
            i = 2132018536;
            strA00 = D4B.A00.A00(AbstractC480329m.A00(c2h4A0V2), j);
        }
        String strA09 = AbstractC480029j.A09(c2h4A0V2, strA00 != null ? strA00 : "", i);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(13.0d);
        C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s63, strA09, 0, migColorScheme.BCT());
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y2, 0, jDoubleToRawLongBits2);
        AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y2, jA04);
        c2imA0Y2.A30(null);
        AbstractC165647oU.A18(c2imA0Y2, false);
        AbstractC22361AkM.A1M(c2h4A0V2, c2imA0Y2, jA04);
        c2imA0Y2.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y2, false);
        AbstractC165627oS.A1K(c2h4A0V2, c2imA0Y2);
        c2h4A0V.A00(C2H5.A0L(c41681s62, c2h4A0V2, c29xA012, c28u2, enumC49622Gn2));
        C1GB c1gbA0Y = this.A05;
        if (c1gbA0Y == null) {
            int i2 = sharedAlbumViewState.A00;
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            String strA08 = i2 > 999 ? AbstractC480029j.A08(c2h4A0V, 2132018535) : String.valueOf(i2);
            Drawable drawableA0A = c45761zkA0O.A0A(EnumC34131dQ.A1u, migColorScheme.BCT());
            C29X c29xA0N2 = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0q(C0RG.A0C, 0.0f, 1), num3, true, 2);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            int iBCT = migColorScheme.BCT();
            C41681s6 c41681s64 = c2h4A0V3.A00;
            C2IM c2imA0Y3 = AbstractC165637oT.A0Y(c41681s64, strA08, 0, iBCT);
            AbstractC165637oT.A1D(c2h4A0V3, c2imA0Y3, 0, jDoubleToRawLongBits);
            AbstractC165647oU.A0r(typeface, c2h4A0V3, c2imA0Y3, jA04);
            c2imA0Y3.A30(null);
            AbstractC22364AkP.A14(c2imA0Y3, true);
            AbstractC22361AkM.A1M(c2h4A0V3, c2imA0Y3, jA04);
            c2imA0Y3.A2Z(0.0f);
            AbstractC165637oT.A1I(c2imA0Y3, false);
            AbstractC165627oS.A1K(c2h4A0V3, c2imA0Y3);
            C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableA0A, c41681s64, 0);
            AbstractC22356AkH.A1C(c49312FhA0g);
            c49312FhA0g.A17(2132018534);
            c49312FhA0g.A1s(AnonymousClass277.LEFT, 4.0f);
            c49312FhA0g.A2Q();
            AbstractC165607oQ.A1Q(c2h4A0V3, c49312FhA0g);
            c1gbA0Y = C2H5.A0Y(c41681s62, c2h4A0V3, c29xA0N2);
        }
        c2h4A0V.A00(c1gbA0Y);
        AnonymousClass271 anonymousClass271A0k = C2H5.A0k(c41681s6, c2h4A0V, c29xA01, c28u, c28u, enumC49622Gn);
        if (this.A07) {
            AbstractC37926I0w abstractC37926I0wA0q = AbstractC40391JCi.A00(c41681s6).A0q(anonymousClass271A0k);
            abstractC37926I0wA0q.A06 = C22540AnK.A00(this, 30);
            abstractC37926I0wA0q.A08 = "view-album-button";
            C37911I0e c37911I0eA00 = AbstractC41931Jrw.A00(c41681s6);
            c37911I0eA00.A02 = EnumC39736Iu5.A03;
            abstractC37926I0wA0q.A0s(c37911I0eA00);
            abstractC37926I0wA0q.A09 = "android.widget.Button";
            C1GB c1gbA0T = abstractC37926I0wA0q.A0T(CallerContext.A08);
            if (c1gbA0T != null) {
                return c1gbA0T;
            }
        }
        return anonymousClass271A0k;
    }
}
