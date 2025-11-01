package p000X;

/* renamed from: X.1ZO, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1ZO {
    public static final C1ZP A00 = new C1ZP("FbFragmentActivity$OnAttachBaseContext", new String[]{"call_delegate_on_base_context_attached", "inject_fields", "update_resources"});
    public static final C1ZP A01;
    public static final C1ZP A02;
    public static final C1ZP A03;
    public static final C1ZP A04;
    public static final C1ZP A05;
    public static final C1ZP A06;
    public static final C1ZP A07;

    static {
        String[] strArr = new String[29];
        System.arraycopy(new String[]{"wait_for_init", "androidx_explicit_init", "recursive_class_loader_fix", "activity_perform_injections", "background_startup_detector", "configure_orientation_lock", "fresco_startup_configuration", "litho_startup_configuration", "dispatch_on_before_activity_listeners", "fb_activity_listener_before_super_on_create", "module_load", "before_super_on_create", "super_on_create", "cache_window_dimensions", "maybe_finish_oncreate_early_on_activity_finish", "maybe_override_supported_orientations", "surface_manager_setup", "fb_bloks_startup_configuration", "add_on_back_pressed_callback", "before_activity_create", "fb_activity_listener_before_activity_create", "activity_create", "fb_activity_listener_activity_create", "error_reporter_setup", "task_description_setup", "override_animation_for_intent", "set_up_status_bar_overlay"}, 0, strArr, 0, 27);
        System.arraycopy(new String[]{"meta_ai_voice_banner_on_create", "meta_ai_voice_banner_on_create_tracker"}, 0, strArr, 27, 2);
        A01 = new C1ZP("FbFragmentActivity$OnCreate", strArr);
        A04 = new C1ZP("FbFragmentActivity$OnPostCreate", new String[]{"super_on_post_create", "dispatch_on_post_create", "navigation_observer_post_create", "app_compat_delegate_post_create", "maybe_suppress_activity_restoration"});
        A06 = new C1ZP("FbFragmentActivity$OnStart", new String[]{"super_on_start", "dispatch_on_start", "app_compat_delegate_start"});
        A05 = new C1ZP("FbFragmentActivity$OnResume", new String[]{"resume_update_resources", "super_on_resume", "recreate_if_window_size_changed", "dispatch_on_resume", "recreate_activity_if_dark_mode_changed", "meta_ai_voice_mini_view_on_resume"});
        A03 = new C1ZP("FbFragmentActivity$OnPause", new String[]{"store_window_size_class", "call_super_on_pause", "dispatch_listeners_on_pause", "meta_ai_voice_mini_view_on_pause"});
        A07 = new C1ZP("FbFragmentActivity$OnStop", new String[]{"call_super_on_stop", "dispatch_listeners_on_stop", "call_delegate_on_stop"});
        A02 = new C1ZP("FbFragmentActivity$OnDestroy", new String[]{"call_overridden_on_activity_destroy", "dispose_disposable_context_helper", "dispatch_on_destroy_to_listeners", "call_delegate_on_destroy", "call_super_on_destroy", "schedule_post_destroy_cleanup", "meta_ai_voice_banner_on_destroy_tracker"});
    }

    public static C1ZP A00() {
        return new C1ZP("FbFragmentActivity$DispatchTouchEvent", new String[]{"start_tracing_dispatch_touch_event", "dispatch_touch_event_listeners", "dispatch_unscoped_touch_event_listeners", "dispatch_user_scoped_touch_event_listeners", "dispatch_touch_up_listener", "stop_tracing_dispatch_touch_event", "call_super_dispatch_touch_event"});
    }

    public static C1ZP A01() {
        return A00;
    }

    public static C1ZP A02() {
        return A01;
    }

    public static C1ZP A03() {
        return A02;
    }

    public static C1ZP A04() {
        return A03;
    }

    public static C1ZP A05() {
        return A04;
    }

    public static C1ZP A06() {
        return A05;
    }

    public static C1ZP A07() {
        return A06;
    }

    public static C1ZP A08() {
        return A07;
    }
}
