package p000X;

import com.google.common.collect.ImmutableSet;

/* renamed from: X.1Hn */
/* loaded from: classes2.dex */
public final class C29081Hn {
    public final ImmutableSet A01;
    public final ImmutableSet A02;
    public final ImmutableSet A03;
    public final ImmutableSet A04;
    public final ImmutableSet A05;
    public final ImmutableSet A06;
    public final C273418w A00 = C273518x.A00(131090);
    public final C0K4 A0B = AnonymousClass016.A01(new C61762r5(this, 14));
    public final C0K4 A09 = AnonymousClass016.A01(new C61762r5(this, 12));
    public final C0K4 A08 = AnonymousClass016.A01(new C61762r5(this, 11));
    public final C0K4 A07 = AnonymousClass016.A01(new C61762r5(this, 10));
    public final C0K4 A0A = AnonymousClass016.A01(new C61762r5(this, 13));

    public C29081Hn() {
        C28061Ce c28061Ce = AbstractC28041Cc.A0B;
        ImmutableSet immutableSetA07 = ImmutableSet.A07(c28061Ce.A06("contacts_upload/phone_address_book_version_hash"), c28061Ce.A06("contacts_upload/continuous_import_upsell_decline_ms"), c28061Ce.A06("contacts_upload/last_full_upload_success_timestamp"), c28061Ce.A06("contacts_upload/last_phone_address_book_update"), c28061Ce.A06("contacts_upload/continuous_import_upsell_decline_count"), c28061Ce.A06("contacts_upload/continuous_import_upsell_completed_version"), c28061Ce.A06("contacts_upload/contacts_upload_import_id"), c28061Ce.A06("contacts_upload/last_upload_client_root_hash"));
        C24750yX.A0C(immutableSetA07);
        this.A05 = immutableSetA07;
        ImmutableSet immutableSetA03 = ImmutableSet.A03(AbstractC28041Cc.A0C.A06("services/admin_nux_last_seen"), c28061Ce.A06("growth/user_account_nux_shown"));
        C24750yX.A0C(immutableSetA03);
        this.A03 = immutableSetA03;
        ImmutableSet immutableSetA072 = ImmutableSet.A07(c28061Ce.A06("settings/appointment_calendar_export/"), c28061Ce.A06("phone_reconfirmation/phone_reconfirmation_info"), c28061Ce.A06("invite_friends/"), c28061Ce.A06("users_messaged_after_friend_request/"), c28061Ce.A06("users_messaged_from_gen_composer_profile/"), c28061Ce.A06("settings/sms_integration/defaultapp/sms_local_spam_and_ranking_next_update_time"), new C28051Cd[0]);
        C24750yX.A0C(immutableSetA072);
        this.A02 = immutableSetA072;
        ImmutableSet immutableSetA032 = ImmutableSet.A03(c28061Ce.A06("browserextensions/autofill/"), c28061Ce.A06("browser_reporting/"));
        C24750yX.A0C(immutableSetA032);
        this.A01 = immutableSetA032;
        ImmutableSet immutableSetA06 = ImmutableSet.A06(c28061Ce.A06("fx_product_foundation/"), c28061Ce.A06("arfx_persistence/"), c28061Ce.A06("config/neue/logged_platform_event/"), c28061Ce.A06("featurelimits/"), c28061Ce.A06("live_collection_and_storage/"));
        C24750yX.A0C(immutableSetA06);
        this.A04 = immutableSetA06;
        C1F6 c1f6 = new C1F6();
        c1f6.A07(immutableSetA07);
        c1f6.A07(immutableSetA032);
        c1f6.A07(immutableSetA072);
        c1f6.A07(immutableSetA03);
        c1f6.A07(immutableSetA06);
        ImmutableSet immutableSetBuild = c1f6.build();
        C24750yX.A0C(immutableSetBuild);
        this.A06 = immutableSetBuild;
    }
}
