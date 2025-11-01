package p000X;

import android.os.Bundle;
import com.facebook.dsp.core.ColorData;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsBottomSheetTopSpan;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import com.meta.foa.cds.CdsOpenScreenDismissCallback;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class NH1 {
    public EnumC36980HgU A00;
    public EnumC36980HgU A01;
    public CdsOpenScreenDismissCallback A02;
    public Function1 A03;
    public final ColorData A04;
    public final ColorData A05;
    public final ColorData A06;
    public final ColorData A07;
    public final MI1 A08;
    public final CdsBottomSheetDimmingBehaviour A09;
    public final CdsBottomSheetTopSpan A0A;
    public final MJA A0B;
    public final CdsOpenScreenConfig$BottomSheetMargins A0C;
    public final LEA A0D;
    public final MJ6 A0E;
    public final LFq A0F;
    public final OYW A0G;
    public final EnumC39955Ixc A0H;
    public final Float A0I;
    public final Float A0J;
    public final Integer A0K;
    public final String A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;
    public final boolean A0V;

    public NH1(EnumC36980HgU enumC36980HgU, EnumC36980HgU enumC36980HgU2, ColorData colorData, ColorData colorData2, ColorData colorData3, ColorData colorData4, MI1 mi1, CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour, CdsBottomSheetTopSpan cdsBottomSheetTopSpan, MJA mja, CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins, LEA lea, MJ6 mj6, LFq lFq, CdsOpenScreenDismissCallback cdsOpenScreenDismissCallback, OYW oyw, EnumC39955Ixc enumC39955Ixc, Float f, Float f2, Integer num, String str, Function1 function1, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        C24750yX.A0G(oyw, 1);
        this.A0G = oyw;
        this.A0H = enumC39955Ixc;
        this.A0F = lFq;
        this.A0B = mja;
        this.A0E = mj6;
        this.A00 = enumC36980HgU;
        this.A01 = enumC36980HgU2;
        this.A0T = z;
        this.A0M = z2;
        this.A05 = colorData;
        this.A04 = colorData2;
        this.A0C = cdsOpenScreenConfig$BottomSheetMargins;
        this.A0D = lea;
        this.A0I = f;
        this.A02 = cdsOpenScreenDismissCallback;
        this.A0Q = z3;
        this.A0O = z4;
        this.A0L = str;
        this.A0A = cdsBottomSheetTopSpan;
        this.A0V = z5;
        this.A0S = z6;
        this.A0N = z7;
        this.A0R = z8;
        this.A09 = cdsBottomSheetDimmingBehaviour;
        this.A0K = num;
        this.A07 = colorData3;
        this.A0P = z9;
        this.A06 = colorData4;
        this.A0J = f2;
        this.A0U = z10;
        this.A08 = mi1;
        this.A03 = function1;
    }

    public final Bundle A00() {
        Bundle bundleA0G = C18N.A0G();
        OYW oyw = this.A0G;
        bundleA0G.putString("layout_config_type", oyw.getName());
        Bundle bundleDF0 = oyw.DF0();
        if (bundleDF0 != null) {
            bundleA0G.putBundle("layout_config", bundleDF0);
        }
        bundleA0G.putString("drag_to_dismiss", this.A0F.value);
        bundleA0G.putString("background_mode", this.A0B.value);
        bundleA0G.putString("dimmed_background_tap_to_dismiss", this.A0E.value);
        EnumC36980HgU enumC36980HgU = this.A00;
        if (enumC36980HgU != null) {
            bundleA0G.putString("animation_type", String.valueOf(enumC36980HgU));
        }
        EnumC36980HgU enumC36980HgU2 = this.A01;
        if (enumC36980HgU2 != null) {
            bundleA0G.putString("dismiss_animation_type", String.valueOf(enumC36980HgU2));
        }
        N4H.A00(bundleA0G, this.A02, "on_dismiss_callback");
        bundleA0G.putBoolean("native_use_slide_animation_for_full_screen", this.A0Q);
        bundleA0G.putBoolean("disable_loading_screen_cancel_button", this.A0O);
        bundleA0G.putBoolean("should_clear_top_activity", this.A0T);
        bundleA0G.putBoolean("activity_clear_task", this.A0M);
        bundleA0G.putParcelable("dimmed_background_color", this.A05);
        bundleA0G.putParcelable("background_overlay_color", this.A04);
        bundleA0G.putParcelable("bottom_sheet_margins", this.A0C);
        bundleA0G.putString("corner_style", this.A0D.value);
        Float f = this.A0I;
        if (f != null) {
            bundleA0G.putFloat("corner_radius", f.floatValue());
        }
        AbstractC44810L6p.A17(bundleA0G, NH1.class);
        String str = this.A0L;
        if (str != null) {
            bundleA0G.putString("bloks_screen_id", str);
        }
        bundleA0G.putString("dark_mode", this.A0H.name());
        bundleA0G.putParcelable("bottom_sheet_top_span", this.A0A);
        bundleA0G.putBoolean("slide_to_anchor_immediately", this.A0V);
        bundleA0G.putBoolean("render_behind_navbar", this.A0S);
        bundleA0G.putBoolean("disable_fade_out_gradient_background", this.A0N);
        bundleA0G.putBoolean("remove_gradient_background", this.A0R);
        bundleA0G.putParcelable("dimming_behaviour", this.A09);
        bundleA0G.putBoolean("skip_exit_animation", this.A0U);
        bundleA0G.putString("keyboard_mode", AbstractC48468N6i.A01(this.A0K));
        ColorData colorData = this.A07;
        if (colorData != null) {
            bundleA0G.putParcelable("solid_background_color", colorData);
        }
        bundleA0G.putBoolean("enable_full_screen_edge_to_edge", this.A0P);
        ColorData colorData2 = this.A06;
        if (colorData2 != null) {
            bundleA0G.putParcelable("drag_handle_color", colorData2);
        }
        Float f2 = this.A0J;
        if (f2 != null) {
            bundleA0G.putFloat("drag_handle_top_bound_px", f2.floatValue());
        }
        bundleA0G.putString("bottom_sheet_top_margins", this.A08.name());
        N4H.A00(bundleA0G, this.A03, "on_back_pressed");
        return bundleA0G;
    }

    public final NH1 A01(C48399N2r c48399N2r) {
        NH1 nh1;
        ColorData colorData = c48399N2r.A01;
        if (colorData != null) {
            OYW oyw = this.A0G;
            EnumC39955Ixc enumC39955Ixc = this.A0H;
            LFq lFq = this.A0F;
            MJA mja = this.A0B;
            MJ6 mj6 = this.A0E;
            EnumC36980HgU enumC36980HgU = this.A00;
            EnumC36980HgU enumC36980HgU2 = this.A01;
            boolean z = this.A0T;
            boolean z2 = this.A0M;
            ColorData colorData2 = this.A05;
            ColorData colorData3 = this.A04;
            CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = this.A0C;
            LEA lea = this.A0D;
            Float f = this.A0I;
            CdsOpenScreenDismissCallback cdsOpenScreenDismissCallback = this.A02;
            boolean z3 = this.A0Q;
            boolean z4 = this.A0O;
            String str = this.A0L;
            CdsBottomSheetTopSpan cdsBottomSheetTopSpan = this.A0A;
            boolean z5 = this.A0V;
            boolean z6 = this.A0S;
            boolean z7 = this.A0N;
            boolean z8 = this.A0R;
            CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour = this.A09;
            Integer num = this.A0K;
            boolean z9 = this.A0P;
            nh1 = new NH1(enumC36980HgU, enumC36980HgU2, colorData2, colorData3, colorData, this.A06, this.A08, cdsBottomSheetDimmingBehaviour, cdsBottomSheetTopSpan, mja, cdsOpenScreenConfig$BottomSheetMargins, lea, mj6, lFq, cdsOpenScreenDismissCallback, oyw, enumC39955Ixc, f, this.A0J, num, str, this.A03, z, z2, z3, z4, z5, z6, z7, z8, z9, this.A0U);
        } else {
            nh1 = this;
        }
        ColorData colorData4 = c48399N2r.A00;
        if (colorData4 == null) {
            return nh1;
        }
        OYW oyw2 = nh1.A0G;
        EnumC39955Ixc enumC39955Ixc2 = nh1.A0H;
        LFq lFq2 = nh1.A0F;
        MJA mja2 = nh1.A0B;
        MJ6 mj62 = nh1.A0E;
        EnumC36980HgU enumC36980HgU3 = nh1.A00;
        EnumC36980HgU enumC36980HgU4 = nh1.A01;
        boolean z10 = nh1.A0T;
        boolean z11 = nh1.A0M;
        ColorData colorData5 = nh1.A04;
        CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins2 = nh1.A0C;
        LEA lea2 = nh1.A0D;
        Float f2 = nh1.A0I;
        CdsOpenScreenDismissCallback cdsOpenScreenDismissCallback2 = nh1.A02;
        boolean z12 = nh1.A0Q;
        boolean z13 = nh1.A0O;
        String str2 = nh1.A0L;
        CdsBottomSheetTopSpan cdsBottomSheetTopSpan2 = nh1.A0A;
        boolean z14 = nh1.A0V;
        boolean z15 = nh1.A0S;
        boolean z16 = nh1.A0N;
        boolean z17 = nh1.A0R;
        CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour2 = nh1.A09;
        Integer num2 = nh1.A0K;
        ColorData colorData6 = nh1.A07;
        boolean z18 = nh1.A0P;
        return new NH1(enumC36980HgU3, enumC36980HgU4, colorData4, colorData5, colorData6, nh1.A06, nh1.A08, cdsBottomSheetDimmingBehaviour2, cdsBottomSheetTopSpan2, mja2, cdsOpenScreenConfig$BottomSheetMargins2, lea2, mj62, lFq2, cdsOpenScreenDismissCallback2, oyw2, enumC39955Ixc2, f2, nh1.A0J, num2, str2, nh1.A03, z10, z11, z12, z13, z14, z15, z16, z17, z18, nh1.A0U);
    }

    public final NH1 A02(MZS mzs) {
        OYW oyw = mzs.A01;
        EnumC39955Ixc enumC39955Ixc = this.A0H;
        LFq lFq = this.A0F;
        MJA mja = this.A0B;
        MJ6 mj6 = this.A0E;
        EnumC36980HgU enumC36980HgU = this.A00;
        EnumC36980HgU enumC36980HgU2 = this.A01;
        boolean z = this.A0T;
        boolean z2 = this.A0M;
        ColorData colorData = this.A05;
        ColorData colorData2 = this.A04;
        CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = this.A0C;
        LEA lea = this.A0D;
        Float f = this.A0I;
        CdsOpenScreenDismissCallback cdsOpenScreenDismissCallback = this.A02;
        boolean z3 = this.A0Q;
        boolean z4 = this.A0O;
        String str = this.A0L;
        CdsBottomSheetTopSpan cdsBottomSheetTopSpan = this.A0A;
        boolean z5 = this.A0V;
        boolean z6 = this.A0S;
        boolean z7 = this.A0N;
        boolean z8 = this.A0R;
        CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour = this.A09;
        Integer num = this.A0K;
        ColorData colorData3 = this.A07;
        boolean z9 = this.A0P;
        ColorData colorData4 = this.A06;
        Float f2 = this.A0J;
        boolean z10 = this.A0U;
        MI1 mi1 = this.A08;
        Function1 function1 = this.A03;
        C24750yX.A0G(oyw, 0);
        return new NH1(enumC36980HgU, enumC36980HgU2, colorData, colorData2, colorData3, colorData4, mi1, cdsBottomSheetDimmingBehaviour, cdsBottomSheetTopSpan, mja, cdsOpenScreenConfig$BottomSheetMargins, lea, mj6, lFq, cdsOpenScreenDismissCallback, oyw, enumC39955Ixc, f, f2, num, str, function1, z, z2, z3, z4, z5, z6, z7, z8, z9, z10);
    }

    public final boolean A03() {
        LFq lFq = this.A0F;
        if (lFq != LFq.A03) {
            return lFq == LFq.A04;
        }
        OYW oyw = this.A0G;
        if (oyw instanceof InterfaceC50854OfQ) {
            return ((InterfaceC50854OfQ) oyw).AaM();
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NH1) {
                NH1 nh1 = (NH1) obj;
                if (!C24750yX.areEqual(this.A0G, nh1.A0G) || this.A0H != nh1.A0H || this.A0F != nh1.A0F || this.A0B != nh1.A0B || this.A0E != nh1.A0E || this.A00 != nh1.A00 || this.A01 != nh1.A01 || this.A0T != nh1.A0T || this.A0M != nh1.A0M || !C24750yX.areEqual(this.A05, nh1.A05) || !C24750yX.areEqual(this.A04, nh1.A04) || !C24750yX.areEqual(this.A0C, nh1.A0C) || this.A0D != nh1.A0D || !C24750yX.areEqual(this.A0I, nh1.A0I) || !C24750yX.areEqual(this.A02, nh1.A02) || this.A0Q != nh1.A0Q || this.A0O != nh1.A0O || !C24750yX.areEqual(this.A0L, nh1.A0L) || !C24750yX.areEqual(this.A0A, nh1.A0A) || this.A0V != nh1.A0V || this.A0S != nh1.A0S || this.A0N != nh1.A0N || this.A0R != nh1.A0R || !C24750yX.areEqual(this.A09, nh1.A09) || this.A0K != nh1.A0K || !C24750yX.areEqual(this.A07, nh1.A07) || this.A0P != nh1.A0P || !C24750yX.areEqual(this.A06, nh1.A06) || !C24750yX.areEqual(this.A0J, nh1.A0J) || this.A0U != nh1.A0U || this.A08 != nh1.A08 || !C24750yX.areEqual(this.A03, nh1.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AnonymousClass002.A03(this.A09, AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((((AbstractC56782gY.A01(AbstractC56782gY.A01((((AnonymousClass002.A03(this.A0D, (((((AbstractC56782gY.A01(AbstractC56782gY.A01((((AnonymousClass002.A03(this.A0E, AnonymousClass002.A03(this.A0B, AnonymousClass002.A03(this.A0F, AnonymousClass002.A03(this.A0H, C18N.A06(this.A0G))))) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A01)) * 31, this.A0T), this.A0M) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A0C)) * 31) + AnonymousClass001.A00(this.A0I)) * 31) + AnonymousClass001.A00(this.A02)) * 31 * 31, this.A0Q), this.A0O) + C18P.A05(this.A0L)) * 31) + AnonymousClass001.A00(this.A0A)) * 31, this.A0V), this.A0S), this.A0N), this.A0R));
        Integer num = this.A0K;
        return AnonymousClass002.A03(this.A08, AbstractC56782gY.A01((((AbstractC56782gY.A01((AbstractC36440HSv.A0A(num, AbstractC48468N6i.A01(num), iA03) + AnonymousClass001.A00(this.A07)) * 31, this.A0P) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A0J)) * 31, this.A0U)) + AbstractC93734aB.A02(this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FoaBottomSheetConfig(layoutConfig=");
        sbA0k.append(this.A0G);
        sbA0k.append(AbstractC36434HSp.A00(148));
        sbA0k.append(this.A0H);
        sbA0k.append(", dragToDismiss=");
        sbA0k.append(this.A0F);
        sbA0k.append(", backgroundMode=");
        sbA0k.append(this.A0B);
        sbA0k.append(", dimmedBackgroundTapToDismiss=");
        sbA0k.append(this.A0E);
        sbA0k.append(AbstractC36434HSp.A00(139));
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC36434HSp.A00(151));
        sbA0k.append(this.A01);
        sbA0k.append(", shouldClearTopActivity=");
        sbA0k.append(this.A0T);
        sbA0k.append(", activityClearTask=");
        sbA0k.append(this.A0M);
        sbA0k.append(", dimmedBackgroundColor=");
        sbA0k.append(this.A05);
        sbA0k.append(", backgroundOverlayColor=");
        sbA0k.append(this.A04);
        sbA0k.append(", bottomSheetMargins=");
        sbA0k.append(this.A0C);
        sbA0k.append(", cornerStyle=");
        sbA0k.append(this.A0D);
        sbA0k.append(AbstractC36434HSp.A00(11));
        sbA0k.append(this.A0I);
        sbA0k.append(", onDismissCallback=");
        sbA0k.append(this.A02);
        sbA0k.append(", nativeCustomLoadingViewResolver=");
        sbA0k.append((Object) null);
        sbA0k.append(", nativeUseSlideAnimationForFullScreenOpen=");
        sbA0k.append(this.A0Q);
        sbA0k.append(", disableLoadingScreenCancelButton=");
        sbA0k.append(this.A0O);
        sbA0k.append(", bloksScreenId=");
        sbA0k.append(this.A0L);
        sbA0k.append(", bottomSheetTopSpan=");
        sbA0k.append(this.A0A);
        sbA0k.append(", slideToAnchorImmediately=");
        sbA0k.append(this.A0V);
        sbA0k.append(", renderBehindNavbar=");
        sbA0k.append(this.A0S);
        sbA0k.append(", disableFadeOutGradientBackground=");
        sbA0k.append(this.A0N);
        sbA0k.append(AbstractC36434HSp.A00(166));
        sbA0k.append(this.A0R);
        sbA0k.append(AbstractC36434HSp.A00(MapboxConstants.ANIMATION_DURATION_SHORT));
        sbA0k.append(this.A09);
        sbA0k.append(", keyboardMode=");
        sbA0k.append(AbstractC48468N6i.A01(this.A0K));
        sbA0k.append(", solidBackgroundColor=");
        sbA0k.append(this.A07);
        sbA0k.append(AbstractC36434HSp.A00(154));
        sbA0k.append(this.A0P);
        sbA0k.append(AbstractC36434HSp.A00(152));
        sbA0k.append(this.A06);
        sbA0k.append(", dragHandleTopBoundOffsetPx=");
        sbA0k.append(this.A0J);
        sbA0k.append(AbstractC36434HSp.A00(168));
        sbA0k.append(this.A0U);
        sbA0k.append(", bottomSheetTopMargin=");
        sbA0k.append(this.A08);
        sbA0k.append(", onBackPressed=");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }

    public NH1() {
        LES les = new LES(null, false, false);
        EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
        LFq lFq = LFq.A03;
        MJA mja = MJA.A07;
        MJ6 mj6 = MJ6.A03;
        EnumC36980HgU enumC36980HgU = EnumC36980HgU.A02;
        LEA lea = LEA.A03;
        this(enumC36980HgU, enumC36980HgU, null, null, null, null, MI1.A02, CdsBottomSheetDimmingBehaviour.Default.A00, null, mja, null, lea, mj6, lFq, null, les, enumC39955Ixc, null, null, C0RG.A00, null, null, false, false, false, false, false, false, false, false, false, false);
    }
}
