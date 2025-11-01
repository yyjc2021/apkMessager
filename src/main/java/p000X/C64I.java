package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.64I */
/* loaded from: classes4.dex */
public final class C64I {
    public static final C28061Ce A01;
    public static final C28061Ce A02;
    public static final C28061Ce A03;
    public static final C28061Ce A04;
    public static final C28061Ce A05;
    public static final C28061Ce A06;
    public static final C28061Ce A07;
    public static final C28061Ce A08;
    public static final C28061Ce A09;
    public static final C28061Ce A0A;
    public static final C28061Ce A0B;
    public static final C28061Ce A0C;
    public static final C28061Ce A0D;
    public static final C28061Ce A0E;
    public final C273418w A00 = C273518x.A00(65663);

    static {
        C28061Ce c28061Ce = AbstractC28041Cc.A0B;
        A08 = c28061Ce.A06("messenger/").A06("cutover_enabled");
        A0E = c28061Ce.A06("read_only_open_thread");
        A0C = c28061Ce.A06("migration_task_on_thread_navigation");
        A09 = c28061Ce.A06("cutover_navigation_redirection");
        A02 = c28061Ce.A06("cutover_group_in_people_tab");
        A0A = c28061Ce.A06("cutover_profile_action_sheet_entrypoint");
        A07 = c28061Ce.A06("cutover_contact_list_entrypoint");
        A0B = c28061Ce.A06("message_copy_echo_integration");
        A06 = c28061Ce.A06("cascading_message_deletion");
        A05 = c28061Ce.A06("cascade_delete_to_armadillo");
        A0D = c28061Ce.A06("more_unread_message");
        A01 = c28061Ce.A06("cutover_education_interstitial_thread_view_first_entry_shown");
        A03 = c28061Ce.A06("secret_conversation_open_thread_banner_shown");
        A04 = c28061Ce.A06("secret_conversation_post_cutover_thread_banner_shown");
    }

    public final int A00(C28051Cd c28051Cd) {
        return ((FbSharedPreferences) this.A00.A00.get()).Atr(c28051Cd, 0);
    }

    public final void A01(C28051Cd c28051Cd, int i) {
        C48c c48cA0A = C273418w.A0A(this.A00);
        c48cA0A.Ck8(c28051Cd, i);
        c48cA0A.commit();
    }
}
