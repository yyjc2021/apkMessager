package p000X;

import android.os.Bundle;
import com.facebook.dsp.core.ColorData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsBottomSheetTopSpan;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import com.meta.foa.cds.CdsOpenScreenDismissCallback;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class N4M {
    public static final C49946O5f A00(Bundle bundle) {
        EnumC39955Ixc enumC39955IxcValueOf;
        LG4 lg4 = null;
        HYD hyd = (HYD) AbstractC42008Jth.A03(HYD.class, AbstractC22356AkH.A0h(bundle, "BK_SCREEN_INITIAL_CONTENT_KEY"));
        HTZ htz = (HTZ) AbstractC42008Jth.A03(HTZ.class, AbstractC22356AkH.A0h(bundle, "MSG_MDS_SCREEN_IMPL_COMPONENT_KEY"));
        HTZ htz2 = (HTZ) AbstractC42008Jth.A03(HTZ.class, AbstractC22356AkH.A0h(bundle, "BK_SCREEN_COMPONENT_KEY"));
        OZE oze = (OZE) AbstractC42008Jth.A03(OZE.class, AbstractC22356AkH.A0h(bundle, "MSG_LIFECYCLE_KEY"));
        boolean z = bundle.getBoolean("NO_DEFAULT_NAV_BAR", false);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC42008Jth.A03(MigColorScheme.class, AbstractC22356AkH.A0h(bundle, "MDS_COLOR_SCHEME"));
        int i = bundle.getInt("MSG_TTI_MARKER_ID", 0);
        Bundle bundle2 = bundle.getBundle("CDS_OPEN_SCREEN_CONFIG");
        if (bundle2 != null) {
            EnumC44982LFw enumC44982LFw = LG4.A0c;
            AbstractC44810L6p.A17(bundle2, LG4.class);
            int i2 = bundle2.getInt("container_id");
            String string = bundle2.getString("dark_mode_config");
            if (string == null || (enumC39955IxcValueOf = EnumC39955Ixc.valueOf(string)) == null) {
                enumC39955IxcValueOf = EnumC39955Ixc.A02;
            }
            LFq lFqA00 = AbstractC44979LFr.A00(AbstractC44810L6p.A0i(bundle2, "drag_to_dismiss", LFq.A03.toString()));
            EnumC44982LFw enumC44982LFwA00 = AbstractC44983LFx.A00(AbstractC44810L6p.A0i(bundle2, "mode", EnumC44982LFw.A08.toString()));
            MJA mjaA00 = AbstractC47442MiC.A00(AbstractC44810L6p.A0i(bundle2, "background_mode", MJA.A07.toString()));
            LEA leaA00 = AbstractC47443MiD.A00(AbstractC44810L6p.A0i(bundle2, "corner_style", LEA.A03.toString()));
            Float fValueOf = bundle2.containsKey("corner_radius") ? Float.valueOf(bundle2.getFloat("corner_radius")) : null;
            MJ6 mj6A00 = AbstractC47444MiE.A00(AbstractC44810L6p.A0i(bundle2, "dimmed_background_tap_to_dismiss", MJ6.A03.toString()));
            Integer numA0h = bundle2.containsKey("keyboard_soft_input_mode") ? AbstractC22356AkH.A0h(bundle2, "keyboard_soft_input_mode") : null;
            String string2 = EnumC36980HgU.A02.toString();
            EnumC36980HgU enumC36980HgUA00 = AbstractC36981HgV.A00(AbstractC44810L6p.A0i(bundle2, "animation_type", string2));
            EnumC36980HgU enumC36980HgUA002 = AbstractC36981HgV.A00(AbstractC44810L6p.A0i(bundle2, "dismiss_animation_type", string2));
            int i3 = bundle2.getInt("on_dismiss_callback", -1);
            CdsOpenScreenDismissCallback cdsOpenScreenDismissCallback = (CdsOpenScreenDismissCallback) (i3 == -1 ? null : AbstractC42008Jth.A03(CdsOpenScreenDismissCallback.class, Integer.valueOf(i3)));
            int i4 = bundle2.getInt("custom_loading_view_resolver", -1);
            if (i4 != -1) {
                AbstractC42008Jth.A03(OSW.class, Integer.valueOf(i4));
            }
            boolean z2 = bundle2.getBoolean("custom_loading_view_resolver", false);
            boolean z3 = bundle2.getBoolean("native_disable_cancel_button_on_loading_screen", false);
            boolean z4 = bundle2.getBoolean("clear_top_activity", false);
            boolean z5 = bundle2.getBoolean("activity_clear_task", false);
            ColorData colorData = (ColorData) bundle2.getParcelable("dimmed_background_color");
            ColorData colorData2 = (ColorData) bundle2.getParcelable("background_overlay_color");
            CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = (CdsOpenScreenConfig$BottomSheetMargins) bundle2.getParcelable("bottom_sheet_margins");
            String string3 = bundle2.getString("bloks_screen_id", null);
            CdsBottomSheetTopSpan cdsBottomSheetTopSpan = (CdsBottomSheetTopSpan) bundle2.getParcelable("bottom_sheet_top_span");
            boolean z6 = bundle2.getBoolean("slide_to_anchor_immediately");
            boolean z7 = bundle2.getBoolean("render_behind_navbar");
            boolean z8 = bundle2.getBoolean("disable_fade_out_gradient_background");
            boolean z9 = bundle2.getBoolean("remove_gradient_background");
            CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour = (CdsBottomSheetDimmingBehaviour) bundle2.getParcelable("key_dimming_behaviour");
            if (cdsBottomSheetDimmingBehaviour == null) {
                cdsBottomSheetDimmingBehaviour = CdsBottomSheetDimmingBehaviour.Default.A00;
            }
            Integer numA00 = bundle2.containsKey("keyboard_mode") ? AbstractC48468N6i.A00(AbstractC44810L6p.A0i(bundle2, "keyboard_mode", "None")) : null;
            ColorData colorData3 = bundle2.containsKey("solid_background_color") ? (ColorData) bundle2.getParcelable("solid_background_color") : null;
            boolean z10 = bundle2.getBoolean("skip_exit_animation", false);
            boolean z11 = bundle2.getBoolean("disable_bottom_sheet_top_margins", false);
            boolean z12 = bundle2.getBoolean("enable_edge_to_edge", false);
            boolean z13 = bundle2.getBoolean("use_underlay_background", false);
            boolean z14 = bundle2.getBoolean("wrap_in_activity", false);
            int i5 = bundle2.getInt("on_back_pressed", -1);
            lg4 = new LG4(enumC36980HgUA00, enumC36980HgUA002, colorData, colorData2, colorData3, cdsBottomSheetDimmingBehaviour, cdsBottomSheetTopSpan, mjaA00, cdsOpenScreenConfig$BottomSheetMargins, leaA00, mj6A00, lFqA00, enumC44982LFwA00, cdsOpenScreenDismissCallback, enumC39955IxcValueOf, fValueOf, numA0h, numA00, string3, (Function1) (i5 == -1 ? null : AbstractC42008Jth.A03(Function1.class, Integer.valueOf(i5))), i2, z4, z5, z2, z3, z6, z7, z8, z9, z10, z11, z12, z13, z14);
        }
        C49946O5f c49946O5f = new C49946O5f();
        c49946O5f.A06 = htz2;
        c49946O5f.A05 = htz;
        c49946O5f.A04 = hyd;
        c49946O5f.A01 = oze;
        c49946O5f.A0B = z;
        c49946O5f.A03 = migColorScheme;
        c49946O5f.A00 = i;
        c49946O5f.A07 = lg4;
        c49946O5f.A02 = null;
        c49946O5f.A0A = null;
        c49946O5f.A08 = null;
        c49946O5f.A09 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c49946O5f;
    }

    public static final void A01(Bundle bundle, C49946O5f c49946O5f) {
        bundle.putInt("BK_SCREEN_COMPONENT_KEY", AbstractC42008Jth.A00(c49946O5f.A06));
        bundle.putInt("MSG_MDS_SCREEN_IMPL_COMPONENT_KEY", AbstractC42008Jth.A00(c49946O5f.A05));
        bundle.putInt("BK_SCREEN_INITIAL_CONTENT_KEY", AbstractC42008Jth.A00(c49946O5f.A04));
        bundle.putInt("MSG_LIFECYCLE_KEY", AbstractC42008Jth.A00(c49946O5f.A01));
        bundle.putBoolean("NO_DEFAULT_NAV_BAR", c49946O5f.A0B);
        bundle.putInt("MDS_COLOR_SCHEME", AbstractC42008Jth.A00(c49946O5f.A03));
        bundle.putInt("MSG_TTI_MARKER_ID", c49946O5f.A00);
        bundle.putString("MSG_SCREEN_ID", c49946O5f.A0A);
        LG4 lg4 = c49946O5f.A07;
        if (lg4 != null) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putInt("container_id", lg4.A06);
            bundleA0G.putString("drag_to_dismiss", lg4.A02.value);
            bundleA0G.putString("mode", lg4.A0G.value);
            bundleA0G.putString("background_mode", lg4.A0C.value);
            bundleA0G.putString("dimmed_background_tap_to_dismiss", lg4.A0F.value);
            Integer num = lg4.A0K;
            if (num != null) {
                bundleA0G.putInt("keyboard_soft_input_mode", num.intValue());
            }
            EnumC36980HgU enumC36980HgU = lg4.A00;
            if (enumC36980HgU != null) {
                bundleA0G.putString("animation_type", String.valueOf(enumC36980HgU));
            }
            EnumC36980HgU enumC36980HgU2 = lg4.A01;
            if (enumC36980HgU2 != null) {
                bundleA0G.putString("dismiss_animation_type", String.valueOf(enumC36980HgU2));
            }
            CdsOpenScreenDismissCallback cdsOpenScreenDismissCallback = lg4.A03;
            if (cdsOpenScreenDismissCallback != null) {
                bundleA0G.putInt("on_dismiss_callback", AbstractC42008Jth.A00(cdsOpenScreenDismissCallback));
            }
            bundleA0G.putBoolean("native_use_slide_animation_for_full_screen", lg4.A0R);
            bundleA0G.putBoolean("native_disable_cancel_button_on_loading_screen", lg4.A0Q);
            bundleA0G.putBoolean("clear_top_activity", lg4.A0S);
            bundleA0G.putBoolean("activity_clear_task", lg4.A0P);
            bundleA0G.putParcelable("dimmed_background_color", lg4.A08);
            bundleA0G.putParcelable("background_overlay_color", lg4.A07);
            bundleA0G.putParcelable("bottom_sheet_margins", lg4.A0D);
            bundleA0G.putString("corner_style", lg4.A0E.value);
            Float f = lg4.A0I;
            if (f != null) {
                bundleA0G.putFloat("corner_radius", f.floatValue());
            }
            AbstractC44810L6p.A17(bundleA0G, LG4.class);
            String str = lg4.A0L;
            if (str != null) {
                bundleA0G.putString("bloks_screen_id", str);
            }
            bundleA0G.putString("dark_mode_config", lg4.A0H.name());
            bundleA0G.putParcelable("bottom_sheet_top_span", lg4.A0B);
            bundleA0G.putBoolean("slide_to_anchor_immediately", lg4.A0T);
            bundleA0G.putBoolean("render_behind_navbar", lg4.A0V);
            bundleA0G.putBoolean("disable_fade_out_gradient_background", lg4.A0N);
            bundleA0G.putBoolean("remove_gradient_background", lg4.A0U);
            bundleA0G.putParcelable("key_dimming_behaviour", lg4.A0A);
            Integer num2 = lg4.A0J;
            if (num2 != null) {
                bundleA0G.putString("keyboard_mode", AbstractC48468N6i.A01(num2));
            }
            ColorData colorData = lg4.A09;
            if (colorData != null) {
                bundleA0G.putParcelable("solid_background_color", colorData);
            }
            bundleA0G.putBoolean("skip_exit_animation", lg4.A0W);
            bundleA0G.putBoolean("disable_bottom_sheet_top_margins", lg4.A0M);
            bundleA0G.putBoolean("enable_edge_to_edge", lg4.A0O);
            bundleA0G.putBoolean("use_underlay_background", lg4.A0X);
            bundleA0G.putBoolean("wrap_in_activity", lg4.A05);
            Function1 function1 = lg4.A04;
            if (function1 != null) {
                bundleA0G.putInt("on_back_pressed", AbstractC42008Jth.A00(function1));
            }
            bundle.putBundle("CDS_OPEN_SCREEN_CONFIG", bundleA0G);
        }
    }
}
