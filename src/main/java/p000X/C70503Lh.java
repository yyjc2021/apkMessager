package p000X;

import android.content.Context;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.3Lh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70503Lh {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final int A00(Context context, PhX phX, Integer num, Integer num2, Integer num3) {
        EnumC41571rt enumC41571rt;
        int i;
        C24750yX.A0G(context, 0);
        C24750yX.A0G(num3, 4);
        if (phX == PhX.A19 && num == null) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (phX == PhX.A18 && num2 == null) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        switch (phX.ordinal()) {
            case 1:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case 58:
                enumC41571rt = EnumC41571rt.A0R;
                return C41601rw.A02.A03(context, enumC41571rt);
            case 6:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case 60:
                i = C01872._name_removed__res_0x7f18026b;
                return context.getColor(i);
            case 8:
                enumC41571rt = EnumC41571rt.A0T;
                return C41601rw.A02.A03(context, enumC41571rt);
            case 17:
            case 31:
            case 51:
                i = C01872._name_removed__res_0x7f180092;
                return context.getColor(i);
            case 20:
                return -10002204;
            case 21:
            case 45:
                int iIntValue = num3.intValue();
                if (iIntValue == 0) {
                    return -15419240;
                }
                if (iIntValue != 1) {
                    return iIntValue != 2 ? -4637008 : -10725422;
                }
                return -2291851;
            case 26:
                enumC41571rt = EnumC41571rt.A0j;
                return C41601rw.A02.A03(context, enumC41571rt);
            case 30:
                i = C01872._name_removed__res_0x7f180273;
                return context.getColor(i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                i = C01872._name_removed__res_0x7f18026c;
                return context.getColor(i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return -16735247;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                i = C01872._name_removed__res_0x7f18026f;
                return context.getColor(i);
            case 49:
                enumC41571rt = EnumC41571rt.A14;
                return C41601rw.A02.A03(context, enumC41571rt);
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                i = C01872._name_removed__res_0x7f180275;
                return context.getColor(i);
            case 62:
                enumC41571rt = EnumC41571rt.A04;
                return C41601rw.A02.A03(context, enumC41571rt);
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                enumC41571rt = EnumC41571rt.A0S;
                return C41601rw.A02.A03(context, enumC41571rt);
            case 65:
                i = C01872._name_removed__res_0x7f180277;
                return context.getColor(i);
            case 68:
                if (num2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                int iIntValue2 = num2.intValue();
                if (iIntValue2 == 0) {
                    i = C01872._name_removed__res_0x7f180031;
                } else {
                    if (iIntValue2 != 1) {
                        throw C18N.A16();
                    }
                    i = C01872._name_removed__res_0x7f18027a;
                }
                return context.getColor(i);
            case 69:
                if (num == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                int iIntValue3 = num.intValue();
                if (iIntValue3 == 1) {
                    return -5188123;
                }
                if (iIntValue3 == 0) {
                    enumC41571rt = EnumC41571rt.A0h;
                    return C41601rw.A02.A03(context, enumC41571rt);
                }
                if (iIntValue3 != 3) {
                    if (iIntValue3 != 2) {
                        throw C18N.A16();
                    }
                    i = C01872._name_removed__res_0x7f180276;
                    return context.getColor(i);
                }
                enumC41571rt = EnumC41571rt.A14;
                return C41601rw.A02.A03(context, enumC41571rt);
            case 72:
                enumC41571rt = EnumC41571rt.A0W;
                return C41601rw.A02.A03(context, enumC41571rt);
            default:
                enumC41571rt = EnumC41571rt.A29;
                return C41601rw.A02.A03(context, enumC41571rt);
        }
    }

    public static final int A01(PhX phX, Integer num) {
        C24750yX.A0G(phX, 0);
        if (phX == PhX.A19 && num == null) {
            throw C18N.A0k();
        }
        switch (phX.ordinal()) {
            case 1:
            case 20:
            case 58:
                return C01892.fb_ic_camera_filled_24;
            case 6:
                return C01892.fb_ic_closed_caption_filled_24;
            case 17:
                return C01892.fb_ic_comment_dots_filled_12;
            case 21:
            case 45:
                return C01892.fb_ic_at_sign_filled_24;
            case 26:
                return C01892.camera_programmatic_sticker_glyphs_stickerglyph_event;
            case 30:
                return C01892.camera_programmatic_sticker_glyphs_stickerglyph_feeling;
            case 31:
                return C01892.fb_ic_fundraiser_filled_24;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return C01892.camera_programmatic_sticker_glyphs_stickerglyph_gif;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return C01892.fb_ic_link_filled_24;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return C01892.fb_ic_text_filled_24;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return C01892.camera_programmatic_sticker_glyphs_stickerglyph_location;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return C01892.camera_programmatic_sticker_glyphs_stickerglyph_music;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return C01892.fb_ic_photo_filled_24;
            case 49:
                return C01892.camera_programmatic_sticker_glyphs_stickerglyph_poll;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return C01892.fb_ic_shops_filled_20;
            case 51:
                return C01892.camera_programmatic_sticker_glyphs_stickerglyph_question;
            case 60:
                return C01892.fb_ic_gen_ai_star_filled_16;
            case 62:
                return C01892.fb_ic_heart_banner_filled_24;
            case 65:
                return C01892.camera_programmatic_sticker_glyphs_stickerglyph_time;
            case 68:
                return C01892.fb_ic_vote_filled_24;
            case 69:
                if (num == null) {
                    throw AnonymousClass001.A0O();
                }
                int iIntValue = num.intValue();
                if (iIntValue == 1) {
                    return C01892.camera_programmatic_sticker_glyphs_stickerglyph_rainy;
                }
                if (iIntValue == 0) {
                    return C01892.camera_programmatic_sticker_glyphs_stickerglyph_cloudy;
                }
                if (iIntValue == 3) {
                    return C01892.camera_programmatic_sticker_glyphs_stickerglyph_sunny;
                }
                if (iIntValue == 2) {
                    return C01892.camera_programmatic_sticker_glyphs_stickerglyph_snow;
                }
                throw C18N.A16();
            default:
                throw AnonymousClass002.A05(phX, "Unknown sticker type ", AnonymousClass001.A0k());
        }
    }
}
