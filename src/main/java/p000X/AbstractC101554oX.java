package p000X;

/* renamed from: X.4oX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC101554oX {
    public static final C101534oV A00;
    public static final C101534oV A01;
    public static final C101534oV A02;
    public static final C101534oV A03;
    public static final C101534oV A04;
    public static final C101534oV A05;
    public static final C101534oV A06;
    public static final C101534oV A07;
    public static final C101534oV A08;
    public static final C101534oV A09;

    static {
        C101534oV c101534oV = new C101534oV("/sync/");
        A06 = c101534oV;
        A09 = (C101534oV) c101534oV.A06("user_info_fetch_latest_thread_timestamp");
        A07 = (C101534oV) c101534oV.A06("sync_latest_user_info_fetch_timestamp_ms");
        A01 = (C101534oV) c101534oV.A06("last_fetch_room_threads_time_ms");
        A08 = new C101534oV("sync_token");
        A03 = new C101534oV("last_sequence_id");
        A04 = new C101534oV("last_sync_full_refresh_ms");
        A05 = new C101534oV("needs_full_refresh");
        A00 = new C101534oV("full_refresh_reason");
        A02 = new C101534oV("missed_delta_exception_seq_id");
    }

    public static C101534oV A00(EnumC28011By enumC28011By) {
        return (C101534oV) A06.A06(enumC28011By.dbName).A06("/threads_table_out_of_date");
    }

    public static C101534oV A01(EnumC28011By enumC28011By) {
        return (C101534oV) A06.A06(enumC28011By.dbName).A06("/last_get_threads_client_time_ms");
    }
}
