package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.tigon.tigonhuc.HucClient;

/* renamed from: X.641, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class AnonymousClass641 {
    public static final C23941BRs A00;
    public static final C23941BRs A05;
    public static final C23941BRs A06;
    public static final C23941BRs A07;
    public static final C23941BRs A08;
    public static final C23941BRs A09;
    public static final C23941BRs A0A;
    public static final C23941BRs A0B;
    public static final C23941BRs A0C;
    public static final C23941BRs A0D;
    public static final C23941BRs A0E;
    public static final C23941BRs A0F;
    public static final C23941BRs A0G;
    public static final C23941BRs A0H;
    public static final C23941BRs A0I;
    public static final C23941BRs A0J;
    public static final C23941BRs A0K;
    public static final C23941BRs A0L;
    public static final C23941BRs A0M;
    public static final C23941BRs A0N;
    public static final C23941BRs A0O;
    public static final C23941BRs A0P;
    public static final C23941BRs A0Q;
    public static final C23941BRs A0R;
    public static final C23941BRs A0S;
    public static final C23941BRs A0T;
    public static final C23941BRs A0U = new C23941BRs(1, "not_suppressed", 1);
    public static final C23941BRs A04 = new C23941BRs(100, "null_thread_key", 1);
    public static final C23941BRs A02 = new C23941BRs(101, "no_user_found", 1);
    public static final C23941BRs A01 = new C23941BRs(102, "logged_out_user", 1);
    public static final C23941BRs A03 = new C23941BRs(103, "null_message", 1);

    static {
        new C23941BRs(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, "m_lite_takeover", 1);
        A0M = new C23941BRs(105, "skip_showed_status_bar", 1);
        new C23941BRs(106, "disabled_by_in_app", 1);
        A0L = new C23941BRs(107, "should_not_show", 1);
        A0A = new C23941BRs(MinidumpReader.MODULE_FULL_SIZE, "disable_for_montage", 1);
        A0B = new C23941BRs(109, "disabled_for_secondary_mode", 1);
        A0C = new C23941BRs(110, "global_disabled", 1);
        A0K = new C23941BRs(111, "scheduled_break", 1);
        A0H = new C23941BRs(112, "read_locally", 1);
        A0P = new C23941BRs(113, "too_old_to_show", 1);
        A0N = new C23941BRs(114, "thread_disabled", 1);
        A0O = new C23941BRs(115, "thread_disabled_group_setting", 1);
        A0Q = new C23941BRs(116, "wc_user_opt_notif_in_wp", 1);
        A0S = new C23941BRs(117, "wp_user_opted_out_from_notif", 1);
        A0R = new C23941BRs(118, "wp_user_opted_notif_in_wc", 1);
        A0T = new C23941BRs(119, "xapp_suppress", 1);
        A08 = new C23941BRs(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS, "disabled_by_channel", 1);
        A09 = new C23941BRs(121, "disabled_by_dma_consent_check", 1);
        new C23941BRs(122, "reaction_notification_skip_showing", 1);
        A0G = new C23941BRs(123, "reaction_notification_currently_viewing_thread", 1);
        new C23941BRs(124, "notes_notification_skip_showing", 1);
        A05 = new C23941BRs(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS, "realled_not_found", 1);
        A0J = new C23941BRs(126, "recalled_by_clearing", 1);
        A0I = new C23941BRs(StringTreeSet.OFFSET_BASE_ENCODING, "recalled", 1);
        A06 = new C23941BRs(128, "check_failed", 1);
        A00 = new C23941BRs(129, "handler_null_thread_key", 1);
        A0D = new C23941BRs(130, "handler_edited_message", 1);
        A0E = new C23941BRs(130, "handler_placeholder_message", 1);
        new C23941BRs(131, "skip_showing_notification", 1);
        A07 = new C23941BRs(132, "daily_time_limit", 1);
        A0F = new C23941BRs(133, "mentions_disabled", 1);
    }
}
