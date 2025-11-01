package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.PjC, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52257PjC implements InterfaceC55649RmC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52257PjC[] A01;
    public static final EnumC52257PjC A02;
    public static final EnumC52257PjC A03;
    public static final EnumC52257PjC A04;
    public static final EnumC52257PjC A05;
    public static final EnumC52257PjC A06;
    public static final EnumC52257PjC A07;
    public static final EnumC52257PjC A08;
    public static final EnumC52257PjC A09;
    public static final EnumC52257PjC A0A;
    public static final EnumC52257PjC A0B;
    public static final EnumC52257PjC A0C;
    public static final EnumC52257PjC A0D;
    public static final EnumC52257PjC A0E;
    public static final EnumC52257PjC A0F;
    public static final EnumC52257PjC A0G;
    public static final EnumC52257PjC A0H;
    public static final EnumC52257PjC A0I;
    public static final EnumC52257PjC A0J;
    public static final EnumC52257PjC A0K;
    public static final EnumC52257PjC A0L;
    public static final EnumC52257PjC A0M;
    public static final EnumC52257PjC A0N;
    public static final EnumC52257PjC A0O;
    public static final EnumC52257PjC A0P;
    public static final EnumC52257PjC A0Q;
    public static final EnumC52257PjC A0R;
    public static final EnumC52257PjC A0S;
    public final String reasonName;

    static {
        EnumC52257PjC enumC52257PjC = new EnumC52257PjC("CAMERA_CAPTURE", 0, "camera_capture");
        A02 = enumC52257PjC;
        EnumC52257PjC enumC52257PjC2 = new EnumC52257PjC("DECLINE_PERMISSION", 1, "decline_permission");
        A03 = enumC52257PjC2;
        EnumC52257PjC enumC52257PjC3 = new EnumC52257PjC("DOUBLE_TAP_ON_SCREEN", 2, "double_tap_on_screen");
        A04 = enumC52257PjC3;
        EnumC52257PjC enumC52257PjC4 = new EnumC52257PjC("ENTER_COUNTDOWN_MODE", 3, "enter_countdown_mode");
        A05 = enumC52257PjC4;
        EnumC52257PjC enumC52257PjC5 = new EnumC52257PjC("ENTER_PEOPLE_TAGGING_MODE", 4, "enter_people_tagging_mode");
        A06 = enumC52257PjC5;
        EnumC52257PjC enumC52257PjC6 = new EnumC52257PjC("FLING_DOWN", 5, "fling_down");
        A07 = enumC52257PjC6;
        EnumC52257PjC enumC52257PjC7 = new EnumC52257PjC("GALLERY_SELECT", 6, "gallery_select");
        A08 = enumC52257PjC7;
        EnumC52257PjC enumC52257PjC8 = new EnumC52257PjC("INTERACTIVE_EFFECT_TEXT_EDITING", 7, "interactive_effect_text_editing");
        A09 = enumC52257PjC8;
        EnumC52257PjC enumC52257PjC9 = new EnumC52257PjC("LIVE_CLOSE_TRAY", 8, "live_close_tray");
        A0A = enumC52257PjC9;
        EnumC52257PjC enumC52257PjC10 = new EnumC52257PjC("OPEN_OTHER_TRAY", 9, "open_other_tray");
        A0B = enumC52257PjC10;
        EnumC52257PjC enumC52257PjC11 = new EnumC52257PjC("PROCESSING_COMPLETED_AND_BACK_TO_MULTIMEDIA_VIEW", 10, "processing_completed_and_back_to_multimedia_view");
        A0C = enumC52257PjC11;
        EnumC52257PjC enumC52257PjC12 = new EnumC52257PjC("REMIX_LAYOUT_SELECTED", 11, "remix_layout_selected");
        A0D = enumC52257PjC12;
        EnumC52257PjC enumC52257PjC13 = new EnumC52257PjC("SHOWING_BOTTOM_SHEET", 12, "showing_bottom_sheet");
        A0E = enumC52257PjC13;
        EnumC52257PjC enumC52257PjC14 = new EnumC52257PjC("STICKER_SELECTED", 13, "sticker_selected");
        A0F = enumC52257PjC14;
        EnumC52257PjC enumC52257PjC15 = new EnumC52257PjC("SWIPE_DOWN", 14, "swipe_down");
        A0G = enumC52257PjC15;
        EnumC52257PjC enumC52257PjC16 = new EnumC52257PjC("SWIPE_GALLERY_DRAWER", 15, "swipe_gallery_drawer");
        A0H = enumC52257PjC16;
        EnumC52257PjC enumC52257PjC17 = new EnumC52257PjC("TAP_ADD_YOURS_TRAY_CLOSE_BUTTON", 16, "tap_add_yours_tray_close_button");
        A0I = enumC52257PjC17;
        EnumC52257PjC enumC52257PjC18 = new EnumC52257PjC("TAP_BACK_BUTTON", 17, "tap_back_button");
        A0J = enumC52257PjC18;
        EnumC52257PjC enumC52257PjC19 = new EnumC52257PjC("TAP_CANCEL_BUTTON", 18, "tap_cancel_button");
        A0K = enumC52257PjC19;
        EnumC52257PjC enumC52257PjC20 = new EnumC52257PjC("TAP_COLLAGE_EDITOR_BUTTON", 19, "tap_collage_editor_button");
        A0M = enumC52257PjC20;
        EnumC52257PjC enumC52257PjC21 = new EnumC52257PjC("TAP_RETRY_BUTTON", 20, "tap_retry_button");
        A0Q = enumC52257PjC21;
        EnumC52257PjC enumC52257PjC22 = new EnumC52257PjC("TAP_CHEVRON_BUTTON", 21, "tap_chevron_button");
        A0L = enumC52257PjC22;
        EnumC52257PjC enumC52257PjC23 = new EnumC52257PjC("TAP_DONE_BUTTON", 22, "tap_done_button");
        A0N = enumC52257PjC23;
        EnumC52257PjC enumC52257PjC24 = new EnumC52257PjC("TAP_POSTCAPTURE_GALLERY_CANCEL_BUTTON", 23, "tap_post_capture_gallery_cancel_button");
        A0O = enumC52257PjC24;
        EnumC52257PjC enumC52257PjC25 = new EnumC52257PjC("TAP_POSTCAPTURE_GALLERY_NEXT_BUTTON", 24, "tap_post_capture_gallery_next_button");
        A0P = enumC52257PjC25;
        EnumC52257PjC enumC52257PjC26 = new EnumC52257PjC("TAP_SCREEN", 25, "tap_screen");
        A0R = enumC52257PjC26;
        EnumC52257PjC enumC52257PjC27 = new EnumC52257PjC(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 26, XplatRemoteAsset.UNKNOWN);
        A0S = enumC52257PjC27;
        EnumC52257PjC[] enumC52257PjCArr = {enumC52257PjC, enumC52257PjC2, enumC52257PjC3, enumC52257PjC4, enumC52257PjC5, enumC52257PjC6, enumC52257PjC7, enumC52257PjC8, enumC52257PjC9, enumC52257PjC10, enumC52257PjC11, enumC52257PjC12, enumC52257PjC13, enumC52257PjC14, enumC52257PjC15, enumC52257PjC16, enumC52257PjC17, enumC52257PjC18, enumC52257PjC19, enumC52257PjC20, enumC52257PjC21, enumC52257PjC22, enumC52257PjC23, enumC52257PjC24, enumC52257PjC25, enumC52257PjC26, enumC52257PjC27};
        A01 = enumC52257PjCArr;
        A00 = AbstractC269016z.A00(enumC52257PjCArr);
    }

    public EnumC52257PjC(String str, int i, String str2) {
        this.reasonName = str2;
    }

    public static EnumC52257PjC valueOf(String str) {
        return (EnumC52257PjC) Enum.valueOf(EnumC52257PjC.class, str);
    }

    public static EnumC52257PjC[] values() {
        return (EnumC52257PjC[]) A01.clone();
    }

    @Override // p000X.InterfaceC55649RmC
    public String B8w() {
        return this.reasonName;
    }
}
