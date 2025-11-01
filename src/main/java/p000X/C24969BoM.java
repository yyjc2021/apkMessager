package p000X;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.animation.AccelerateInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.avatar.style2.p027ui.AutoMigrationBannerFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Map;

/* renamed from: X.BoM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24969BoM extends C1H4 {
    public static final int[] A04 = {Color.parseColor("#EAD0D3"), Color.parseColor("#85E3E0E6"), Color.parseColor("#E1E4ED")};
    public FbUserSession A00;
    public AutoMigrationBannerFragment A01;
    public MigColorScheme A02;
    public String A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JI.A00(c479229a, new C22445All(this, 30), AbstractC22352AkD.A1a());
        C51932Rw c51932RwA0P = AbstractC22359AkK.A0P("key_image_transition");
        c51932RwA0P.A01(0.0f);
        AbstractC22358AkJ.A14(new AccelerateInterpolator(), c479229a, c51932RwA0P, 200);
        C28u c28u = C28u.CENTER;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A06, 0, C18O.A05(enumC45451zD));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C79063lu c79063luA0f = AbstractC22354AkF.A0f(fbUserSession, c41681s62);
        c79063luA0f.A2Y(this.A02);
        c79063luA0f.A2S(EnumC34141dR.A14);
        c79063luA0f.A2L("");
        c79063luA0f.A2V(EnumC45781zm.A0J);
        c79063luA0f.A2Q();
        C28u c28u2 = C28u.FLEX_END;
        Integer num = C0RG.A00;
        AbstractC22361AkM.A1D(c79063luA0f, null, num, c28u2, 1);
        AbstractC22356AkH.A1L(c79063luA0f, C22557Anc.A01(this, 27));
        AbstractC22353AkE.A1L(c2h4A0V, c79063luA0f);
        String str = this.A03;
        Uri uriA01 = str != null ? C0C4.A01(new AnonymousClass154(), str) : null;
        GradientDrawable gradientDrawableA09 = AbstractC22355AkG.A09(1);
        gradientDrawableA09.setColors(A04);
        gradientDrawableA09.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        C53E c53eA06 = C53C.A06(c41681s62);
        c53eA06.A1o(c28u);
        c53eA06.A2P(uriA01);
        c53eA06.A0a(176.0f);
        c53eA06.A0p(176.0f);
        c53eA06.A1Q(gradientDrawableA09);
        Class<?> cls = c2h4A0V.getClass();
        Map map = C08O.A03;
        C24750yX.A0G(cls, 1);
        AbstractC22354AkF.A1F(c53eA06, AbstractC069208n.A01(cls));
        C53G c53gA0E = AbstractC165607oQ.A0E();
        ((HTF) c53gA0E).A0A = new BPB(true);
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        long jA0A = AbstractC22357AkI.A0A();
        Integer num2 = C0RG.A0A;
        AbstractC49322Fi.A00(c53eA06, AbstractC165627oS.A0X(c41681s62, AbstractC22363AkO.A0O(C61682qx.A00(null, num2, 0, jA0A), num, 176.0d, 0), EnumC51922Rv.LOCAL, "key_image_transition"));
        AbstractC165627oS.A1E(c53eA06, c2h4A0V);
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        c2heA05.A2h(2132033613);
        c2heA05.A2a();
        c2heA05.A2U();
        c2heA05.A2D(true);
        c2heA05.A2p(this.A02);
        c2heA05.A2Q();
        AbstractC49322Fi.A00(c2heA05, AbstractC22362AkN.A0c(null, EnumC45451zD.A06, num2, 0));
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s62, c2h4A0V, c2heA05, 0);
        c2heA0e.A2h(2132033612);
        c2heA0e.A2c();
        c2heA0e.A2V();
        c2heA0e.A2p(this.A02);
        c2heA0e.A2Q();
        AbstractC49322Fi.A00(c2heA0e, AbstractC22362AkN.A0c(null, enumC45451zD, num2, 0));
        AbstractC93744aC.A1H(c2h4A0V, c2heA0e);
        AutoMigrationBannerFragment autoMigrationBannerFragment = this.A01;
        C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(autoMigrationBannerFragment, 77);
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s62);
        c24067BZoA05.A2P(2132033610);
        c24067BZoA05.A2R(this.A02);
        c24067BZoA05.A0T();
        c24067BZoA05.A0a(44.0f);
        C29X c29xA0O = AbstractC165637oT.A0O(null, num2, 32.0d, 0);
        C22557Anc c22557AncA01 = C22557Anc.A01(c22615AoZA0w, 28);
        Integer num3 = C0RG.A1G;
        AbstractC22361AkM.A1D(c24067BZoA05, c29xA0O, num3, c22557AncA01, 2);
        C25457Bwv c25457BwvA2N = c24067BZoA05.A2N();
        C24750yX.A0C(c25457BwvA2N);
        c2h4A0V.A00(c25457BwvA2N);
        C22615AoZ c22615AoZA0w2 = AbstractC22352AkD.A0w(autoMigrationBannerFragment, 78);
        C22934Au6 c22934Au6A05 = C22933Au5.A05(c41681s62);
        c22934Au6A05.A2P(2132033611);
        c22934Au6A05.A2R(this.A02);
        AbstractC22361AkM.A1D(c22934Au6A05, AbstractC22363AkO.A0I(null, EnumC45451zD.A05, 0), num3, C22557Anc.A01(c22615AoZA0w2, 29), 2);
        c2h4A0V.A00(c22934Au6A05.A2N());
        return C2H5.A0K(c41681s6, c2h4A0V, c29xA00, c28u, c28u, enumC49622Gn);
    }
}
