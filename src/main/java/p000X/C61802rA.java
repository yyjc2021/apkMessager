package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.C0424R;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2rA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61802rA extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f112$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61802rA(C28991He c28991He, int i) {
        super(0);
        this.f112$t = i;
        this.A00 = c28991He;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        String str;
        int i = this.f112$t;
        C28051Cd c28051CdA00 = ((C28991He) this.A00).A00();
        switch (i) {
            case 0:
                str = "easy_dogfooding_auto_config_enabled";
                break;
            case 1:
                str = "external_zbd_state";
                break;
            case 2:
                str = "flex_zero_balance_detection_reset_time";
                break;
            case 3:
                str = "flex_zero_balance_detection_state";
                break;
            case 4:
                str = "force_torque_init";
                break;
            case 5:
                str = "freemium_fup_interstitial_reset_time";
                break;
            case 6:
                str = "freemium_zero_balance_detection_reset_time";
                break;
            case 7:
                str = "carrier_bottom_banner_data_key";
                break;
            case 8:
                str = "last_updated_dogfooding_setting";
                break;
            case 9:
                str = "lightswitch_optin/";
                break;
            case 10:
                str = TraceFieldType.NetworkType;
                break;
            case 11:
                str = "next_zbd_upsell_scheduled_reminder_time";
                break;
            case 12:
                str = "periodic_zbd_upsell_reminder_suppressed";
                break;
            case 13:
                str = "semi_free_optout_interstitial_admin_text_shown";
                break;
            case 14:
                str = "semi_free_upgrade_without_interstitial_admin_text_shown";
                break;
            case 15:
                str = "semi_free_upgrade_without_interstitial_count";
                break;
            case 16:
                str = "sp_interstitial_suppressed_carriers";
                break;
            case 17:
                str = "status_update_content_history";
                break;
            case 18:
                str = "switch_mode_join_id";
                break;
            case 19:
                str = "switch_mode_join_id_expiry";
                break;
            case 20:
                str = "upgrade_message_id";
                break;
            case 21:
                str = "upsell_mc_nux_tooltip_impression";
                break;
            case 22:
                str = "zero_balance_configs";
                break;
            case 23:
                str = "zero_balance_free_to_paid_interstitial_snooze_timestamp";
                break;
            case 24:
                str = "zero_balance_host_regexes_refresh_interval";
                break;
            case 25:
                str = "zero_balance_prefetch_recommendations_cool_down";
                break;
            case 26:
                str = "zero_balance_prefetch_recommendations_last_call";
                break;
            case 27:
                str = "zero_balance_url_configs";
                break;
            case 28:
                str = "cms_carrier_id";
                break;
            case 29:
                str = "cms_client_hash";
                break;
            case 30:
                str = "cms_data";
                break;
            case 31:
                str = "cms_locale";
                break;
            case 32:
                str = "zero_fup_interstitial_interstitial_timestamp";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                str = "zero_messenger_balance_detection_upsell_reset_time";
                break;
            case 34:
                str = "zero_messenger_dialog_snooze_end_time";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                str = "zero_messenger_dialog_upgrade_count";
                break;
            case 36:
                str = "zero_messenger_fup_interstitial_interstitial_timestamp";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                str = "zero_messenger_user_balance_state";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                str = "zero_messenger_balance_detection_expire_time";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                str = "optin_api_response_time";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                str = "optin_api_response_type_name";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                str = "optin_api_cache_carrier_id";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                str = "optin_interstitial_shown_time";
                break;
            default:
                str = "zero_unknown_state";
                break;
        }
        C4JC c4jcA06 = c28051CdA00.A06(str);
        C24750yX.A0C(c4jcA06);
        return c4jcA06;
    }
}
