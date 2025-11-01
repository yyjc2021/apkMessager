package p000X;

import com.facebook.user.model.User;

/* renamed from: X.GPq */
/* loaded from: classes7.dex */
public final class C34402GPq {
    public static final C28061Ce A0A;
    public static final C28061Ce A0B;
    public static final C28061Ce A0C;
    public static final C28061Ce A0D;
    public static final C28061Ce A0E;
    public static final C28061Ce A0F;
    public static final C28061Ce A0G;
    public static final C28061Ce A0H;
    public static final C28061Ce A0I;
    public static final C28061Ce A0J;
    public static final C28061Ce A0K;
    public static final C28061Ce A0L;
    public static final C28061Ce A0M;
    public static final C28061Ce A0N;
    public static final C28061Ce A0O;
    public static final C28061Ce A0P;
    public static final C28061Ce A0Q;
    public static final C28061Ce A0R;
    public static final C28061Ce A0S;
    public static final C28061Ce A0T;
    public static final C28061Ce A0U;
    public static final C28061Ce A0V;
    public final C273418w A00 = C18N.A0L();
    public final C273418w A01 = C273318u.A00(66265);
    public final C273418w A02 = C273518x.A00(98704);
    public final C28061Ce A03;
    public final C28061Ce A04;
    public final C28061Ce A05;
    public final C28061Ce A06;
    public final C28061Ce A07;
    public final C28061Ce A08;
    public final C28061Ce A09;

    static {
        C28061Ce c28061Ce = AbstractC28041Cc.A0A;
        A0C = C28081Cg.A02(c28061Ce, "mib_cloud_backup_need_to_show_result_preferences");
        A0G = C28081Cg.A02(c28061Ce, "mib_cloud_backup_eb_created_before_preferences");
        A0Q = C28081Cg.A02(c28061Ce, "mib_cloud_backup_on_boarding_rejected_by_user_preferences");
        A0U = C28081Cg.A02(c28061Ce, "mib_cloud_backup_store_on_device_only_success_toast_preferences");
        A0A = C28081Cg.A02(c28061Ce, "mib_cloud_backup_has_opted_out_preferences");
        A0L = C28081Cg.A02(c28061Ce, "mib_cloud_backup_need_to_reset_msys_instance_preferences");
        A0F = C28081Cg.A02(c28061Ce, "mib_cloud_backup_current_nux_entry_point_preferences");
        A0B = C28081Cg.A02(c28061Ce, "mib_cloud_backup_message_expiration_nux_accepted");
        A0V = C28081Cg.A02(c28061Ce, "mib_cloud_backup_valid_async_flow_preferences");
        A0H = C28081Cg.A02(c28061Ce, "mib_cloud_backup_eb_state_preferences");
        A0P = C28081Cg.A02(c28061Ce, "mib_cloud_backup_no_backups_present_opt_out_preferences");
        A0S = C28081Cg.A02(c28061Ce, "mib_cloud_backup_skip_server_opt_out_value_preferences");
        A0R = C28081Cg.A02(c28061Ce, "mib_cloud_backup_reset_nux_parameter_event_preferences");
        A0J = C28081Cg.A02(c28061Ce, "mib_cloud_backup_hard_block_impression_count_preferences");
        A0T = C28081Cg.A02(c28061Ce, "mib_cloud_backup_skip_storage_size_check_preferences");
        A0N = C28081Cg.A02(c28061Ce, "mib_cloud_backup_new_user_onboarding_flow_last_touch_point_preferences");
        A0O = C28081Cg.A02(c28061Ce, "mib_cloud_backup_new_user_onboarding_flow_soft_block_nux_preferences");
        A0K = C28081Cg.A02(c28061Ce, "mib_cloud_backup_is_new_user_nux_preferences");
        A0I = C28081Cg.A02(c28061Ce, "mib_cloud_backup_first_seen_contextual_restore_inbox_banner_preferences");
        A0E = C28081Cg.A02(c28061Ce, "mib_cloud_backup_contextual_restore_inbox_banner_impression_completed_preferences");
        A0M = C28081Cg.A02(c28061Ce, "mib_cloud_backup_need_to_run_default_eb_app_job_preferences");
        A0D = C28081Cg.A02(c28061Ce, "mib_cloud_backup_blockstore_sync_on_startup_retry_count_preferences");
    }

    public C34402GPq() {
        C28061Ce c28061Ce = AbstractC28041Cc.A0A;
        this.A03 = C28081Cg.A02(c28061Ce, "mib_cloud_backup_blockstore_rc_sync_on_startup_was_success_preferences");
        this.A08 = C28081Cg.A02(c28061Ce, "mib_cloud_backup_integrity_startup_cooldown_preferences");
        this.A04 = C28081Cg.A02(c28061Ce, "mib_eb_nux_complete_preferences");
        this.A07 = C28081Cg.A02(c28061Ce, "mib_eb_inactive_eb_triggered_preferences");
        this.A06 = C28081Cg.A02(c28061Ce, "mib_eb_inactive_eb_soft_block_seen_timestamp_preferences");
        this.A05 = C28081Cg.A02(c28061Ce, "mib_cloud_backup_first_seen_inactive_eb_hard_block_nux_preferences");
        this.A09 = C28081Cg.A02(c28061Ce, "mib_cloud_backup_most_recent_seen_inactive_eb_evergreen_nux_preferences");
    }

    public static final C28061Ce A00(C34402GPq c34402GPq, C28061Ce c28061Ce, String str) {
        User userA0i = ECH.A0i(c34402GPq.A01);
        if (userA0i != null) {
            return C28061Ce.A01.A03(c28061Ce, userA0i.A17);
        }
        InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(((C33982FzL) C273418w.A0D(c34402GPq.A02)).A00)).ACl("loggedInUser is null", 817895850);
        interfaceC09250JqACl.A8c("method_name", str);
        interfaceC09250JqACl.report();
        return null;
    }
}
