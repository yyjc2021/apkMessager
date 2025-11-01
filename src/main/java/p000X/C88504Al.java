package p000X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.google.gson.Gson;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.4Al */
/* loaded from: classes3.dex */
public final class C88504Al extends AbstractC88994Cz {
    public final C4LC A00;
    public final C4ZU A01;
    public final C0M4 A02;
    public final C4G7 A03;
    public final C4HO A04;

    public C88504Al() {
        super(ImmutableList.m410of(), "threads", 309);
        this.A02 = new C271818c(49188);
        this.A03 = (C4G7) C272118f.A01(32950);
        this.A04 = (C4HO) AbstractC272018e.A05(32952);
        this.A01 = new C89524Fp();
        this.A00 = new C4LC();
    }

    public static C275219w A00() {
        return new C275219w("group_chat_rank", "FLOAT");
    }

    public static C275219w A01(String str, String str2) {
        return new C275219w(str, str2);
    }

    public static void A02(SQLiteDatabase sQLiteDatabase, C88504Al c88504Al, boolean z) {
        C90004Ht c90004Ht = new C90004Ht(sQLiteDatabase, c88504Al.A00, c88504Al.A01, z);
        C4ZZ c4w9 = c88504Al.A04;
        C90644Kw c90644Kw = c90004Ht.A00;
        if (c4w9 == null) {
            c4w9 = new C4W9();
        }
        c90644Kw.A0A(c4w9);
    }

    public static void A03(SQLiteDatabase sQLiteDatabase, ImmutableList immutableList, Object obj) {
        AbstractC877546r.A06(sQLiteDatabase, immutableList, ImmutableList.m411of((Object) new C36701iC(ImmutableList.m411of(obj))), "threads");
    }

    public static void A04(SQLiteDatabase sQLiteDatabase, ImmutableList immutableList, Object obj) {
        AbstractC877546r.A06(sQLiteDatabase, immutableList, ImmutableList.m411of((Object) new C36701iC(ImmutableList.m411of(obj))), "messages");
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // p000X.AbstractC88994Cz, p000X.C44x
    public void A08(SQLiteDatabase sQLiteDatabase) throws SQLException {
        AbstractC058503g.A01(sQLiteDatabase, 751016211);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        try {
            A02(sQLiteDatabase, this, false);
            sQLiteDatabase.setTransactionSuccessful();
            AbstractC058503g.A03(sQLiteDatabase, -543056132);
            super.A08(sQLiteDatabase);
            if (sQLiteDatabase.isReadOnly()) {
                return;
            }
            AbstractC058503g.A00(-330618298);
            sQLiteDatabase.execSQL("PRAGMA foreign_keys=ON;");
            AbstractC058503g.A00(-1992165322);
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314309264941418L)) {
                return;
            }
            C101524oU c101524oU = (C101524oU) this.A02.get();
            synchronized (c101524oU) {
                if (!c101524oU.A00) {
                    AbstractC058503g.A01(sQLiteDatabase, -1328961365);
                    AbstractC272018e.A0F(c101524oU.A01);
                    AbstractC272018e.A0D();
                    try {
                        for (C101544oW c101544oW : c101524oU.A02) {
                            C101534oV c101534oV = (C101534oV) C101524oU.A03.A06("montage_thread_type");
                            String str = null;
                            Cursor cursorQuery = sQLiteDatabase.query("properties", C41J.A04, "key = ?", new String[]{c101534oV.A01()}, null, null, null);
                            try {
                                if (cursorQuery.moveToNext()) {
                                    String string = cursorQuery.getString(0);
                                    if (string != null) {
                                        str = string;
                                    }
                                }
                                boolean zEquals = "montage".equals(str);
                                if (!zEquals) {
                                    AbstractC058503g.A00(-2043561603);
                                    sQLiteDatabase.execSQL("DELETE FROM messages WHERE thread_key IN (SELECT thread_key FROM folders WHERE folder IN ('montage', 'montage_groups'))");
                                    AbstractC058503g.A00(580188916);
                                    EnumC28011By enumC28011By = EnumC28011By.A0Q;
                                    sQLiteDatabase.delete("threads", "folder = ?", new String[]{enumC28011By.dbName});
                                    sQLiteDatabase.delete("folders", "folder IN ('montage', 'montage_groups')", null);
                                    AbstractC272018e.A0F(c101544oW.A00);
                                    AbstractC272018e.A0D();
                                    sQLiteDatabase.delete("properties", "key = ?", new String[]{AbstractC101554oX.A01(enumC28011By).A01()});
                                    String str2 = zEquals ? "inbox" : "montage";
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("key", c101534oV.A01());
                                    contentValues.put("value", str2);
                                    AbstractC058503g.A00(354932196);
                                    sQLiteDatabase.replaceOrThrow("properties", null, contentValues);
                                    AbstractC058503g.A00(-1318522462);
                                }
                            } finally {
                                cursorQuery.close();
                            }
                        }
                        sQLiteDatabase.setTransactionSuccessful();
                        AbstractC058503g.A03(sQLiteDatabase, -158011579);
                        c101524oU.A00 = true;
                    } catch (Throwable th) {
                        AbstractC058503g.A03(sQLiteDatabase, -16806869);
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            AbstractC058503g.A03(sQLiteDatabase, -923075294);
            throw th2;
        }
    }

    @Override // p000X.AbstractC88994Cz, p000X.C44x
    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) throws IllegalAccessException, SQLException, IllegalArgumentException, InvocationTargetException {
        int i3;
        int i4;
        int i5;
        ImmutableList immutableListM422of;
        C36701iC c36701iC;
        String str;
        int i6 = i;
        C1BN.A06(C18Q.A09());
        while (i6 < 300) {
            int i7 = i2;
            int i8 = i6 + 1;
            if (i6 < (C18N.A1X(C1CO.A08(), 36314309264941418L) ? 233 : 205)) {
                String strA0Z = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "users");
                AbstractC058503g.A00(-376937270);
                sQLiteDatabase.execSQL(strA0Z);
                AbstractC058503g.A00(1714080385);
                String strA0Z2 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "friends");
                AbstractC058503g.A00(1743021280);
                sQLiteDatabase.execSQL(strA0Z2);
                AbstractC058503g.A00(-884310112);
                String strA0Z3 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "archived_sms_mms_threads");
                AbstractC058503g.A00(1580415193);
                sQLiteDatabase.execSQL(strA0Z3);
                AbstractC058503g.A00(-896882091);
                String strA0Z4 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "unread_mms_sms_threads");
                AbstractC058503g.A00(1069002663);
                sQLiteDatabase.execSQL(strA0Z4);
                AbstractC058503g.A00(1440761948);
                String strA0Z5 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "group_clusters");
                AbstractC058503g.A00(936254714);
                sQLiteDatabase.execSQL(strA0Z5);
                AbstractC058503g.A00(-769856287);
                String strA0Z6 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "pinned_threads");
                AbstractC058503g.A00(1673914210);
                sQLiteDatabase.execSQL(strA0Z6);
                AbstractC058503g.A00(637972450);
                String strA0Z7 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "event_reminder_members");
                AbstractC058503g.A00(1579520608);
                sQLiteDatabase.execSQL(strA0Z7);
                AbstractC058503g.A00(-696300691);
                String strA0Z8 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "event_reminders");
                AbstractC058503g.A00(-1206660113);
                sQLiteDatabase.execSQL(strA0Z8);
                AbstractC058503g.A00(2007523574);
                String strA0Z9 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "properties");
                AbstractC058503g.A00(-1375198787);
                sQLiteDatabase.execSQL(strA0Z9);
                AbstractC058503g.A00(293271976);
                String strA0Z10 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "folder_counts");
                AbstractC058503g.A00(78911892);
                sQLiteDatabase.execSQL(strA0Z10);
                AbstractC058503g.A00(-1238042616);
                String strA0Z11 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "folders");
                AbstractC058503g.A00(-1662653402);
                sQLiteDatabase.execSQL(strA0Z11);
                AbstractC058503g.A00(873574391);
                String strA0Z12 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "threads");
                AbstractC058503g.A00(1956609009);
                sQLiteDatabase.execSQL(strA0Z12);
                AbstractC058503g.A00(334616655);
                String strA0Z13 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "threads_metadata");
                AbstractC058503g.A00(-1382618046);
                sQLiteDatabase.execSQL(strA0Z13);
                AbstractC058503g.A00(964025005);
                String strA0Z14 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "messages");
                AbstractC058503g.A00(-1436899384);
                sQLiteDatabase.execSQL(strA0Z14);
                AbstractC058503g.A00(1453939525);
                String strA0Z15 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "thread_users");
                AbstractC058503g.A00(-1595157805);
                sQLiteDatabase.execSQL(strA0Z15);
                AbstractC058503g.A00(136574905);
                String strA0Z16 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "group_conversations");
                AbstractC058503g.A00(146001222);
                sQLiteDatabase.execSQL(strA0Z16);
                AbstractC058503g.A00(1702771000);
                String strA0Z17 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "ranked_threads");
                AbstractC058503g.A00(-1976252192);
                sQLiteDatabase.execSQL(strA0Z17);
                AbstractC058503g.A00(-1127497134);
                String strA0Z18 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "thread_participants");
                AbstractC058503g.A00(-424255118);
                sQLiteDatabase.execSQL(strA0Z18);
                AbstractC058503g.A00(1561036044);
                String strA0Z19 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "message_reactions");
                AbstractC058503g.A00(-1177072298);
                sQLiteDatabase.execSQL(strA0Z19);
                AbstractC058503g.A00(709094722);
                String strA0Z20 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "montage_message_reactions");
                AbstractC058503g.A00(628645776);
                sQLiteDatabase.execSQL(strA0Z20);
                AbstractC058503g.A00(521414117);
                String strA0Z21 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "fb_events");
                AbstractC058503g.A00(1475579175);
                sQLiteDatabase.execSQL(strA0Z21);
                AbstractC058503g.A00(154565471);
                String strA0Z22 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "fb_event_members");
                AbstractC058503g.A00(1528553948);
                sQLiteDatabase.execSQL(strA0Z22);
                AbstractC058503g.A00(-898783725);
                String strA0Z23 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "montage_directs");
                AbstractC058503g.A00(891451422);
                sQLiteDatabase.execSQL(strA0Z23);
                AbstractC058503g.A00(-2066227308);
                String strA0Z24 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "montage_message_poll");
                AbstractC058503g.A00(1060334796);
                sQLiteDatabase.execSQL(strA0Z24);
                AbstractC058503g.A00(-464474267);
                String strA0Z25 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "montage_message_poll_options");
                AbstractC058503g.A00(-24526526);
                sQLiteDatabase.execSQL(strA0Z25);
                AbstractC058503g.A00(244960084);
                String strA0Z26 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "montage_message_interactive_overlays");
                AbstractC058503g.A00(568075477);
                sQLiteDatabase.execSQL(strA0Z26);
                AbstractC058503g.A00(154531245);
                String strA0Z27 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "thread_themes");
                AbstractC058503g.A00(1833078627);
                sQLiteDatabase.execSQL(strA0Z27);
                AbstractC058503g.A00(523696144);
                A05(sQLiteDatabase);
            } else {
                if (i6 == 205) {
                    AbstractC058503g.A00(-647987093);
                    sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN video_room_mode INTEGER");
                    i3 = 1020226445;
                } else if (i6 == 206) {
                    AbstractC058503g.A00(-1026363503);
                    sQLiteDatabase.execSQL("ALTER TABLE thread_users ADD COLUMN nested_menu_call_to_actions TEXT");
                    i3 = -1712905235;
                } else if (i6 == 207) {
                    AbstractC058503g.A00(1740010135);
                    sQLiteDatabase.execSQL("ALTER TABLE messages ADD COLUMN send_error_detail TEXT");
                    AbstractC058503g.A00(-757867148);
                    AbstractC058503g.A00(-1032657549);
                    sQLiteDatabase.execSQL("ALTER TABLE messages ADD COLUMN send_error_original_exception TEXT");
                    i3 = -52100475;
                } else if (i6 == 208) {
                    AbstractC058503g.A00(-485470076);
                    sQLiteDatabase.execSQL("ALTER TABLE thread_users ADD COLUMN is_broadcast_recipient_holdout INTEGER");
                    i3 = 1899682144;
                } else if (i6 == 209) {
                    AbstractC058503g.A00(-889406395);
                    sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN marketplace_data TEXT");
                    i3 = -1047654268;
                } else if (i6 == 210) {
                    AbstractC058503g.A00(1851234307);
                    sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN room_creation_time INTEGER");
                    i3 = -1160648659;
                } else if (i6 == 211) {
                    C275219w c275219wA01 = A01("thread_key", "TEXT");
                    C275219w c275219wA012 = A01("user_key", "TEXT");
                    C275219w c275219wA013 = A01("type", "TEXT NOT NULL");
                    ImmutableList immutableListM421of = ImmutableList.m421of(c275219wA01, c275219wA012, A01("phone", "TEXT"), A01("sms_participant_fbid", "TEXT"), c275219wA013, A01("is_admin", "INTEGER"), A01("last_read_receipt_time", "INTEGER"), A01("last_read_receipt_watermark_time", "INTEGER"), A01("last_delivered_receipt_time", "INTEGER"), A01("last_delivered_receipt_id", "TEXT"), A01("request_timestamp_ms", "INTEGER"));
                    ImmutableList immutableListM413of = ImmutableList.m413of((Object) c275219wA01, (Object) c275219wA012, (Object) c275219wA013);
                    ImmutableList immutableListM411of = ImmutableList.m411of((Object) c275219wA01);
                    C4GG it = immutableListM411of.iterator();
                    while (it.hasNext()) {
                        String str2 = ((C275219w) it.next()).A00;
                        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("DELETE FROM %s where %s NOT IN (SELECT %s FROM %s)", "thread_participants", str2, str2, "threads");
                        AbstractC058503g.A00(887488074);
                        sQLiteDatabase.execSQL(strLocaleSafe);
                        AbstractC058503g.A00(424113740);
                    }
                    C112875Qx c112875Qx = new C112875Qx(immutableListM411of, immutableListM411of, "threads", "ON DELETE CASCADE");
                    ImmutableMap immutableMap = RegularImmutableMap.A03;
                    ImmutableList immutableListM412of = ImmutableList.m412of((Object) new C36701iC(immutableListM413of), (Object) c112875Qx);
                    String strA0Z28 = AbstractC10760Rg.A0Z("thread_participants", "_temp");
                    String strJoin = new Joiner(", ").join(new C36721iF(C275219w.A03, immutableListM421of));
                    String strJoin2 = new Joiner(", ").join(new C36721iF(new C4NM(immutableMap), immutableListM421of));
                    String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("INSERT INTO %s SELECT %s FROM %s", strA0Z28, strJoin, "thread_participants");
                    String strLocaleSafe3 = StringFormatUtil.formatStrLocaleSafe("INSERT INTO %s SELECT %s FROM %s", "thread_participants", strJoin2, strA0Z28);
                    String strA02 = AbstractC877546r.A02(immutableListM421of, immutableListM412of, strA0Z28, "CREATE TEMPORARY TABLE");
                    AbstractC058503g.A00(473449026);
                    sQLiteDatabase.execSQL(strA02);
                    AbstractC058503g.A00(-1605506033);
                    AbstractC058503g.A00(-979498907);
                    sQLiteDatabase.execSQL(strLocaleSafe2);
                    AbstractC058503g.A00(1446436650);
                    String strA0Z29 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "thread_participants");
                    AbstractC058503g.A00(-1085276998);
                    sQLiteDatabase.execSQL(strA0Z29);
                    AbstractC058503g.A00(-53664751);
                    String strA022 = AbstractC877546r.A02(immutableListM421of, immutableListM412of, "thread_participants", "CREATE TABLE");
                    AbstractC058503g.A00(171421176);
                    sQLiteDatabase.execSQL(strA022);
                    AbstractC058503g.A00(731399037);
                    AbstractC058503g.A00(1619715909);
                    sQLiteDatabase.execSQL(strLocaleSafe3);
                    AbstractC058503g.A00(232419042);
                    String strA0Z30 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", strA0Z28);
                    AbstractC058503g.A00(-1317361625);
                    sQLiteDatabase.execSQL(strA0Z30);
                    i3 = 1744157989;
                } else if (i6 == 212) {
                    AbstractC058503g.A00(-830631728);
                    sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN group_thread_category TEXT");
                    i3 = -935988931;
                } else {
                    if (i6 == 213) {
                        AbstractC058503g.A00(-423853423);
                        sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN are_admins_supported INTEGER DEFAULT 0");
                        AbstractC058503g.A00(-398984578);
                        AbstractC058503g.A00(-1844229552);
                        sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN group_thread_add_mode TEXT");
                        AbstractC058503g.A00(-817484379);
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("are_admins_supported", (Integer) 1);
                        contentValues.put("group_thread_add_mode", "INVITE");
                        contentValues.put("group_thread_category", "ROOM");
                        sQLiteDatabase.updateWithOnConflict("threads", contentValues, "is_joinable = ?", new String[]{ConstantsKt.CAMERA_ID_BACK}, 5);
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("group_thread_add_mode", "ADD");
                        contentValues2.put("group_thread_category", "GROUP");
                        sQLiteDatabase.updateWithOnConflict("threads", contentValues2, "is_joinable = ?", new String[]{ConstantsKt.CAMERA_ID_FRONT}, 5);
                    } else if (i6 == 214) {
                        C275219w c275219wA014 = A01(TraceFieldType.MsgId, "TEXT");
                        String strA023 = AbstractC877546r.A02(ImmutableList.m415of((Object) c275219wA014, (Object) A01("user_key", "TEXT"), (Object) A01("emoji", "TEXT"), (Object) A01("offset", "INTEGER"), (Object) A01("timestamp", "INTEGER")), ImmutableList.m411of((Object) new C112875Qx(ImmutableList.m411of((Object) c275219wA014), ImmutableList.m411of((Object) c275219wA014), "messages", "ON DELETE CASCADE")), "montage_message_reactions", "CREATE TABLE");
                        AbstractC058503g.A00(1207143015);
                        sQLiteDatabase.execSQL(strA023);
                        AbstractC058503g.A00(2106009772);
                        AbstractC058503g.A00(1644812326);
                        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS unique_reaction_on_message_by_user_at_offset ON montage_message_reactions(msg_id, user_key, emoji, offset)");
                        i3 = -546362744;
                    } else if (i6 == 215) {
                        C275219w c275219wA015 = A01(TraceFieldType.MsgId, "TEXT");
                        C275219w c275219wA016 = A01("thread_key", "TEXT");
                        C275219w c275219wA017 = A01("action_id", "INTEGER");
                        C275219w c275219wA018 = A01("text", "TEXT");
                        C275219w c275219wA019 = A01("sender", "TEXT");
                        C275219w c275219wA0110 = A01("is_not_forwardable", "INTEGER");
                        C275219w c275219wA0111 = A01("timestamp_ms", "INTEGER");
                        C275219w c275219wA0112 = A01("timestamp_sent_ms", "INTEGER");
                        C275219w c275219wA0113 = A01("attachments", "TEXT");
                        C275219w c275219wA0114 = A01("shares", "TEXT");
                        C275219w c275219wA0115 = A01("sticker_id", "TEXT");
                        C275219w c275219wA0116 = A01(TraceFieldType.MsgType, "INTEGER");
                        C275219w[] c275219wArr = new C275219w[50];
                        System.arraycopy(new C275219w[]{A01("admin_text_target_id", "TEXT"), A01("admin_text_thread_message_lifetime", "INTEGER"), A01("message_lifetime", "INTEGER"), A01("admin_text_thread_rtc_event", "TEXT"), A01("admin_text_thread_rtc_server_info_data", "TEXT"), A01("admin_text_thread_rtc_is_video_call", "INTEGER"), A01("admin_text_thread_ride_provider_name", "TEXT"), A01(TraceFieldType.isSponsored, "INTEGER"), A01("admin_text_thread_ad_properties", "TEXT"), A01("admin_text_game_score_data", "TEXT"), A01("admin_text_thread_event_reminder_properties", "TEXT"), A01("commerce_message_type", "TEXT"), A01("customizations", "TEXT"), A01("admin_text_joinable_event_type", "TEXT"), A01("metadata_at_text_ranges", "TEXT"), A01("platform_metadata", "TEXT"), A01("admin_text_is_joinable_promo", "INTEGER"), A01("admin_text_agent_intent_id", "TEXT"), A01("montage_reply_message_id", "TEXT"), A01("generic_admin_message_extensible_data", "TEXT"), A01("profile_ranges", "TEXT"), A01("send_error_detail", "TEXT"), A01("send_error_original_exception", "TEXT")}, C18O.A1X(new C275219w[]{A01("affected_users", "TEXT"), A01("coordinates", "TEXT"), A01("offline_threading_id", "TEXT"), A01(Property.SYMBOL_Z_ORDER_SOURCE, "TEXT"), A01("channel_source", "TEXT"), A01("send_channel", "TEXT"), A01("is_non_authoritative", "INTEGER"), A01("pending_send_media_attachment", "STRING"), A01("sent_share_attachment", "STRING"), A01("client_tags", "TEXT"), A01("send_error", "STRING"), A01("send_error_message", "STRING"), A01("send_error_number", "INTEGER"), A01("send_error_timestamp_ms", "INTEGER"), A01("send_error_error_url", "STRING"), A01("publicity", "TEXT"), A01("send_queue_type", "TEXT"), A01("payment_transaction", "TEXT"), A01("payment_request", "TEXT"), A01("has_unavailable_attachment", "INTEGER"), A01("app_attribution", "TEXT"), A01("content_app_attribution", "TEXT"), A01("xma", "TEXT"), A01("admin_text_type", "INTEGER"), A01("admin_text_theme_color", "INTEGER"), A01("admin_text_thread_icon_emoji", "TEXT"), A01("admin_text_nickname", "TEXT")}, c275219wArr) ? 1 : 0, c275219wArr, 27, 23);
                        A04(sQLiteDatabase, ImmutableList.m422of(c275219wA015, c275219wA016, c275219wA017, c275219wA018, c275219wA019, c275219wA0110, c275219wA0111, c275219wA0112, c275219wA0113, c275219wA0114, c275219wA0115, c275219wA0116, c275219wArr), c275219wA015);
                        AbstractC058503g.A00(-1165001223);
                        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS messages_timestamp_index ON messages(thread_key, timestamp_ms DESC)");
                        AbstractC058503g.A00(-712955338);
                        AbstractC058503g.A00(1148543760);
                        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS messages_offline_threading_id_index ON messages(offline_threading_id)");
                        AbstractC058503g.A00(-115796587);
                        AbstractC058503g.A00(-395551864);
                        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS messages_type_index ON messages(thread_key, msg_type, timestamp_ms)");
                        i3 = -1746565567;
                    } else if (i6 == 216) {
                        C275219w c275219wA0117 = A01("thread_key", "TEXT");
                        C275219w c275219wA0118 = A01("legacy_thread_id", "TEXT");
                        C275219w c275219wA0119 = A01("action_id", "INTEGER");
                        C275219w c275219wA0120 = A01("refetch_action_id", "INTEGER");
                        C275219w c275219wA0121 = A01("last_visible_action_id", "INTEGER");
                        C275219w c275219wA0122 = A01("sequence_id", "INTEGER");
                        C275219w c275219wA0123 = A01("name", "TEXT");
                        C275219w c275219wA0124 = A01("senders", "TEXT");
                        C275219w c275219wA0125 = A01("snippet", "TEXT");
                        C275219w c275219wA0126 = A01("snippet_sender", "TEXT");
                        C275219w c275219wA0127 = A01("admin_snippet", "TEXT");
                        C275219w c275219wA0128 = A01("timestamp_ms", "INTEGER");
                        C275219w[] c275219wArr2 = new C275219w[48];
                        System.arraycopy(new C275219w[]{A01("rtc_call_info", "TEXT"), A01("last_message_commerce_message_type", "TEXT"), A01("is_thread_queue_enabled", "INTEGER"), A01("group_description", "TEXT"), A01("media_preview", "TEXT"), A01("booking_requests", "TEXT"), A01("last_call_ms", "INTEGER"), A01("is_discoverable", "INTEGER"), A01("last_sponsored_message_call_to_action", "TEXT"), A01("montage_thread_key", "TEXT"), A01("room_privacy_mode", "INTEGER"), A01("room_associated_fb_group_id", "INTEGER"), A01("room_associated_fb_group_name", "TEXT"), A01("room_associated_photo_uri", "TEXT"), A01("approval_toggleable", "INTEGER"), A01("video_room_mode", "INTEGER"), A01("marketplace_data", "TEXT"), A01("room_creation_time", "INTEGER"), A01("group_thread_category", "TEXT"), A01("are_admins_supported", "INTEGER DEFAULT 0"), A01("group_thread_add_mode", "TEXT")}, C18O.A1X(new C275219w[]{A01("last_read_timestamp_ms", "INTEGER"), A01("approx_total_message_count", "INTEGER"), A01("unread_message_count", "INTEGER"), A01("last_fetch_time_ms", "INTEGER"), A01("pic_hash", "TEXT"), A01("pic", "TEXT"), A01("can_reply_to", "INTEGER"), A01("cannot_reply_reason", "TEXT"), A01("last_message_admin_text_type", "TEXT"), A01("mute_until", "INTEGER"), A01("is_subscribed", "INTEGER"), A01("folder", "TEXT"), A01("draft", "TEXT"), A01("missed_call_status", "INTEGER DEFAULT 0"), A01("me_bubble_color", "INTEGER"), A01("other_bubble_color", "INTEGER"), A01("wallpaper_color", "INTEGER"), A01("initial_fetch_complete", "INTEGER"), A01("custom_like_emoji", "TEXT"), A01("outgoing_message_lifetime", "INTEGER"), A01("custom_nicknames", "TEXT"), A01("invite_uri", "TEXT"), A01("is_last_message_sponsored", "INTEGER"), A00(), A01("game_data", "TEXT"), A01("is_joinable", "INTEGER DEFAULT 0"), A01("requires_approval", "INTEGER DEFAULT 0")}, c275219wArr2) ? 1 : 0, c275219wArr2, 27, 21);
                        A03(sQLiteDatabase, ImmutableList.m422of(c275219wA0117, c275219wA0118, c275219wA0119, c275219wA0120, c275219wA0121, c275219wA0122, c275219wA0123, c275219wA0124, c275219wA0125, c275219wA0126, c275219wA0127, c275219wA0128, c275219wArr2), c275219wA0117);
                        AbstractC058503g.A00(-394081248);
                        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS threads_legacy_thread_id_index ON threads(legacy_thread_id)");
                        AbstractC058503g.A00(-245475089);
                        AbstractC058503g.A00(45108021);
                        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS threads_montage_thread_key_index ON threads(montage_thread_key)");
                        i3 = -684540888;
                    } else if (i6 == 217) {
                        AbstractC058503g.A00(-245637844);
                        sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN group_thread_offline_threading_id INTEGER");
                        i3 = -91170990;
                    } else if (i6 == 218) {
                        AbstractC058503g.A00(1024534005);
                        sQLiteDatabase.execSQL("ALTER TABLE messages ADD COLUMN montage_reply_action TEXT");
                        i3 = -1222083550;
                    } else if (i6 == 219) {
                        AbstractC058503g.A00(-1560309654);
                        sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN had_messenger_call INTEGER DEFAULT 0");
                        i3 = -1639560008;
                    } else if (i6 == 220) {
                        AbstractC058503g.A00(-11797647);
                        sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN personal_group_invite_link TEXT");
                        i3 = 1770515986;
                    } else if (i6 == 221) {
                        AbstractC058503g.A00(-1854758856);
                        sQLiteDatabase.execSQL("ALTER TABLE messages ADD COLUMN extensible_message_data TEXT");
                        i3 = -618428979;
                    } else if (i6 == 222) {
                        C275219w c275219wA0129 = A01("thread_key", "TEXT");
                        C275219w c275219wA0130 = A01("legacy_thread_id", "TEXT");
                        C275219w c275219wA0131 = A01("action_id", "INTEGER");
                        C275219w c275219wA0132 = A01("last_visible_action_id", "INTEGER");
                        C275219w c275219wA0133 = A01("sequence_id", "INTEGER");
                        C275219w c275219wA0134 = A01("name", "TEXT");
                        C275219w c275219wA0135 = A01("senders", "TEXT");
                        C275219w c275219wA0136 = A01("snippet", "TEXT");
                        C275219w c275219wA0137 = A01("snippet_sender", "TEXT");
                        C275219w c275219wA0138 = A01("admin_snippet", "TEXT");
                        C275219w c275219wA0139 = A01("timestamp_ms", "INTEGER");
                        C275219w c275219wA0140 = A01("last_read_timestamp_ms", "INTEGER");
                        C275219w[] c275219wArr3 = new C275219w[50];
                        System.arraycopy(new C275219w[]{A01("last_message_commerce_message_type", "TEXT"), A01("is_thread_queue_enabled", "INTEGER"), A01("group_description", "TEXT"), A01("media_preview", "TEXT"), A01("booking_requests", "TEXT"), A01("last_call_ms", "INTEGER"), A01("is_discoverable", "INTEGER"), A01("last_sponsored_message_call_to_action", "TEXT"), A01("montage_thread_key", "TEXT"), A01("room_privacy_mode", "INTEGER"), A01("room_associated_fb_group_id", "INTEGER"), A01("room_associated_fb_group_name", "TEXT"), A01("room_associated_photo_uri", "TEXT"), A01("approval_toggleable", "INTEGER"), A01("video_room_mode", "INTEGER"), A01("marketplace_data", "TEXT"), A01("room_creation_time", "INTEGER"), A01("group_thread_category", "TEXT"), A01("are_admins_supported", "INTEGER DEFAULT 0"), A01("group_thread_add_mode", "TEXT"), A01("group_thread_offline_threading_id", "INTEGER"), A01("had_messenger_call", "INTEGER DEFAULT 0"), A01("personal_group_invite_link", "TEXT")}, C18O.A1X(new C275219w[]{A01("approx_total_message_count", "INTEGER"), A01("unread_message_count", "INTEGER"), A01("last_fetch_time_ms", "INTEGER"), A01("pic_hash", "TEXT"), A01("pic", "TEXT"), A01("can_reply_to", "INTEGER"), A01("cannot_reply_reason", "TEXT"), A01("last_message_admin_text_type", "TEXT"), A01("mute_until", "INTEGER"), A01("is_subscribed", "INTEGER"), A01("folder", "TEXT"), A01("draft", "TEXT"), A01("missed_call_status", "INTEGER DEFAULT 0"), A01("me_bubble_color", "INTEGER"), A01("other_bubble_color", "INTEGER"), A01("wallpaper_color", "INTEGER"), A01("initial_fetch_complete", "INTEGER"), A01("custom_like_emoji", "TEXT"), A01("outgoing_message_lifetime", "INTEGER"), A01("custom_nicknames", "TEXT"), A01("invite_uri", "TEXT"), A01("is_last_message_sponsored", "INTEGER"), A00(), A01("game_data", "TEXT"), A01("is_joinable", "INTEGER DEFAULT 0"), A01("requires_approval", "INTEGER DEFAULT 0"), A01("rtc_call_info", "TEXT")}, c275219wArr3) ? 1 : 0, c275219wArr3, 27, 23);
                        A03(sQLiteDatabase, ImmutableList.m422of(c275219wA0129, c275219wA0130, c275219wA0131, c275219wA0132, c275219wA0133, c275219wA0134, c275219wA0135, c275219wA0136, c275219wA0137, c275219wA0138, c275219wA0139, c275219wA0140, c275219wArr3), c275219wA0129);
                        AbstractC058503g.A00(-996047012);
                        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS threads_legacy_thread_id_index ON threads(legacy_thread_id)");
                        AbstractC058503g.A00(644921278);
                        AbstractC058503g.A00(-1381172746);
                        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS threads_montage_thread_key_index ON threads(montage_thread_key)");
                        i3 = 942114638;
                    } else {
                        if (i6 == 223) {
                            C275219w c275219wA0141 = A01("folder", "TEXT");
                            immutableListM422of = ImmutableList.m414of((Object) c275219wA0141, (Object) A01("unread_count", "INTEGER"), (Object) A01("unseen_count", "INTEGER"), (Object) A01("last_seen_time", "INTEGER"));
                            c36701iC = new C36701iC(ImmutableList.m411of((Object) c275219wA0141));
                            str = "folder_counts";
                        } else if (i6 == 224) {
                            C275219w c275219wA0142 = A01("thread_key", "TEXT");
                            C275219w c275219wA0143 = A01("legacy_thread_id", "TEXT");
                            C275219w c275219wA0144 = A01("action_id", "INTEGER");
                            C275219w c275219wA0145 = A01("sequence_id", "INTEGER");
                            C275219w c275219wA0146 = A01("name", "TEXT");
                            C275219w c275219wA0147 = A01("senders", "TEXT");
                            C275219w c275219wA0148 = A01("snippet", "TEXT");
                            C275219w c275219wA0149 = A01("snippet_sender", "TEXT");
                            C275219w c275219wA0150 = A01("admin_snippet", "TEXT");
                            C275219w c275219wA0151 = A01("timestamp_ms", "INTEGER");
                            C275219w c275219wA0152 = A01("last_read_timestamp_ms", "INTEGER");
                            C275219w c275219wA0153 = A01("approx_total_message_count", "INTEGER");
                            C275219w[] c275219wArr4 = new C275219w[49];
                            System.arraycopy(new C275219w[]{A01("is_thread_queue_enabled", "INTEGER"), A01("group_description", "TEXT"), A01("media_preview", "TEXT"), A01("booking_requests", "TEXT"), A01("last_call_ms", "INTEGER"), A01("is_discoverable", "INTEGER"), A01("last_sponsored_message_call_to_action", "TEXT"), A01("montage_thread_key", "TEXT"), A01("room_privacy_mode", "INTEGER"), A01("room_associated_fb_group_id", "INTEGER"), A01("room_associated_fb_group_name", "TEXT"), A01("room_associated_photo_uri", "TEXT"), A01("approval_toggleable", "INTEGER"), A01("video_room_mode", "INTEGER"), A01("marketplace_data", "TEXT"), A01("room_creation_time", "INTEGER"), A01("group_thread_category", "TEXT"), A01("are_admins_supported", "INTEGER DEFAULT 0"), A01("group_thread_add_mode", "TEXT"), A01("group_thread_offline_threading_id", "INTEGER"), A01("had_messenger_call", "INTEGER DEFAULT 0"), A01("personal_group_invite_link", "TEXT")}, C18O.A1X(new C275219w[]{A01("unread_message_count", "INTEGER"), A01("last_fetch_time_ms", "INTEGER"), A01("pic_hash", "TEXT"), A01("pic", "TEXT"), A01("can_reply_to", "INTEGER"), A01("cannot_reply_reason", "TEXT"), A01("last_message_admin_text_type", "TEXT"), A01("mute_until", "INTEGER"), A01("is_subscribed", "INTEGER"), A01("folder", "TEXT"), A01("draft", "TEXT"), A01("missed_call_status", "INTEGER DEFAULT 0"), A01("me_bubble_color", "INTEGER"), A01("other_bubble_color", "INTEGER"), A01("wallpaper_color", "INTEGER"), A01("initial_fetch_complete", "INTEGER"), A01("custom_like_emoji", "TEXT"), A01("outgoing_message_lifetime", "INTEGER"), A01("custom_nicknames", "TEXT"), A01("invite_uri", "TEXT"), A01("is_last_message_sponsored", "INTEGER"), A00(), A01("game_data", "TEXT"), A01("is_joinable", "INTEGER DEFAULT 0"), A01("requires_approval", "INTEGER DEFAULT 0"), A01("rtc_call_info", "TEXT"), A01("last_message_commerce_message_type", "TEXT")}, c275219wArr4) ? 1 : 0, c275219wArr4, 27, 22);
                            A03(sQLiteDatabase, ImmutableList.m422of(c275219wA0142, c275219wA0143, c275219wA0144, c275219wA0145, c275219wA0146, c275219wA0147, c275219wA0148, c275219wA0149, c275219wA0150, c275219wA0151, c275219wA0152, c275219wA0153, c275219wArr4), c275219wA0142);
                            AbstractC058503g.A00(-213871752);
                            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS threads_legacy_thread_id_index ON threads(legacy_thread_id)");
                            AbstractC058503g.A00(-1228345207);
                            AbstractC058503g.A00(461551945);
                            sQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS threads_montage_thread_key_index ON threads(montage_thread_key)");
                            i3 = 1840601416;
                        } else if (i6 == 225) {
                            C275219w c275219wA0154 = A01(TraceFieldType.MsgId, "TEXT");
                            C275219w c275219wA0155 = A01("thread_key", "TEXT");
                            C275219w c275219wA0156 = A01("action_id", "INTEGER");
                            C275219w c275219wA0157 = A01("text", "TEXT");
                            C275219w c275219wA0158 = A01("sender", "TEXT");
                            C275219w c275219wA0159 = A01("is_not_forwardable", "INTEGER");
                            C275219w c275219wA0160 = A01("timestamp_ms", "INTEGER");
                            C275219w c275219wA0161 = A01("timestamp_sent_ms", "INTEGER");
                            C275219w c275219wA0162 = A01("attachments", "TEXT");
                            C275219w c275219wA0163 = A01("shares", "TEXT");
                            C275219w c275219wA0164 = A01("sticker_id", "TEXT");
                            C275219w c275219wA0165 = A01(TraceFieldType.MsgType, "INTEGER");
                            C275219w[] c275219wArr5 = new C275219w[51];
                            System.arraycopy(new C275219w[]{A01("admin_text_target_id", "TEXT"), A01("admin_text_thread_message_lifetime", "INTEGER"), A01("message_lifetime", "INTEGER"), A01("admin_text_thread_rtc_event", "TEXT"), A01("admin_text_thread_rtc_server_info_data", "TEXT"), A01("admin_text_thread_rtc_is_video_call", "INTEGER"), A01("admin_text_thread_ride_provider_name", "TEXT"), A01(TraceFieldType.isSponsored, "INTEGER"), A01("admin_text_thread_ad_properties", "TEXT"), A01("admin_text_game_score_data", "TEXT"), A01("admin_text_thread_event_reminder_properties", "TEXT"), A01("commerce_message_type", "TEXT"), A01("admin_text_joinable_event_type", "TEXT"), A01("metadata_at_text_ranges", "TEXT"), A01("platform_metadata", "TEXT"), A01("admin_text_is_joinable_promo", "INTEGER"), A01("admin_text_agent_intent_id", "TEXT"), A01("montage_reply_message_id", "TEXT"), A01("generic_admin_message_extensible_data", "TEXT"), A01("profile_ranges", "TEXT"), A01("send_error_detail", "TEXT"), A01("send_error_original_exception", "TEXT"), A01("montage_reply_action", "TEXT"), A01("extensible_message_data", "TEXT")}, C18O.A1X(new C275219w[]{A01("affected_users", "TEXT"), A01("coordinates", "TEXT"), A01("offline_threading_id", "TEXT"), A01(Property.SYMBOL_Z_ORDER_SOURCE, "TEXT"), A01("channel_source", "TEXT"), A01("send_channel", "TEXT"), A01("is_non_authoritative", "INTEGER"), A01("pending_send_media_attachment", "STRING"), A01("sent_share_attachment", "STRING"), A01("client_tags", "TEXT"), A01("send_error", "STRING"), A01("send_error_message", "STRING"), A01("send_error_number", "INTEGER"), A01("send_error_timestamp_ms", "INTEGER"), A01("send_error_error_url", "STRING"), A01("publicity", "TEXT"), A01("send_queue_type", "TEXT"), A01("payment_transaction", "TEXT"), A01("payment_request", "TEXT"), A01("has_unavailable_attachment", "INTEGER"), A01("app_attribution", "TEXT"), A01("content_app_attribution", "TEXT"), A01("xma", "TEXT"), A01("admin_text_type", "INTEGER"), A01("admin_text_theme_color", "INTEGER"), A01("admin_text_thread_icon_emoji", "TEXT"), A01("admin_text_nickname", "TEXT")}, c275219wArr5) ? 1 : 0, c275219wArr5, 27, 24);
                            A04(sQLiteDatabase, ImmutableList.m422of(c275219wA0154, c275219wA0155, c275219wA0156, c275219wA0157, c275219wA0158, c275219wA0159, c275219wA0160, c275219wA0161, c275219wA0162, c275219wA0163, c275219wA0164, c275219wA0165, c275219wArr5), c275219wA0154);
                            AbstractC058503g.A00(747282301);
                            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS messages_timestamp_index ON messages(thread_key, timestamp_ms DESC)");
                            AbstractC058503g.A00(-824556452);
                            AbstractC058503g.A00(1895864621);
                            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS messages_offline_threading_id_index ON messages(offline_threading_id)");
                            AbstractC058503g.A00(-96202015);
                            AbstractC058503g.A00(49782462);
                            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS messages_type_index ON messages(thread_key, msg_type, timestamp_ms)");
                            i3 = -414624760;
                        } else if (i6 == 226) {
                            C275219w c275219wA0166 = A01("thread_key", "TEXT");
                            C275219w c275219wA0167 = A01("legacy_thread_id", "TEXT");
                            C275219w c275219wA0168 = A01("sequence_id", "INTEGER");
                            C275219w c275219wA0169 = A01("name", "TEXT");
                            C275219w c275219wA0170 = A01("senders", "TEXT");
                            C275219w c275219wA0171 = A01("snippet", "TEXT");
                            C275219w c275219wA0172 = A01("snippet_sender", "TEXT");
                            C275219w c275219wA0173 = A01("admin_snippet", "TEXT");
                            C275219w c275219wA0174 = A01("timestamp_ms", "INTEGER");
                            C275219w c275219wA0175 = A01("last_read_timestamp_ms", "INTEGER");
                            C275219w c275219wA0176 = A01("approx_total_message_count", "INTEGER");
                            C275219w c275219wA0177 = A01("unread_message_count", "INTEGER");
                            C275219w[] c275219wArr6 = new C275219w[48];
                            System.arraycopy(new C275219w[]{A01("group_description", "TEXT"), A01("media_preview", "TEXT"), A01("booking_requests", "TEXT"), A01("last_call_ms", "INTEGER"), A01("is_discoverable", "INTEGER"), A01("last_sponsored_message_call_to_action", "TEXT"), A01("montage_thread_key", "TEXT"), A01("room_privacy_mode", "INTEGER"), A01("room_associated_fb_group_id", "INTEGER"), A01("room_associated_fb_group_name", "TEXT"), A01("room_associated_photo_uri", "TEXT"), A01("approval_toggleable", "INTEGER"), A01("video_room_mode", "INTEGER"), A01("marketplace_data", "TEXT"), A01("room_creation_time", "INTEGER"), A01("group_thread_category", "TEXT"), A01("are_admins_supported", "INTEGER DEFAULT 0"), A01("group_thread_add_mode", "TEXT"), A01("group_thread_offline_threading_id", "INTEGER"), A01("had_messenger_call", "INTEGER DEFAULT 0"), A01("personal_group_invite_link", "TEXT")}, C18O.A1X(new C275219w[]{A01("last_fetch_time_ms", "INTEGER"), A01("pic_hash", "TEXT"), A01("pic", "TEXT"), A01("can_reply_to", "INTEGER"), A01("cannot_reply_reason", "TEXT"), A01("last_message_admin_text_type", "TEXT"), A01("mute_until", "INTEGER"), A01("is_subscribed", "INTEGER"), A01("folder", "TEXT"), A01("draft", "TEXT"), A01("missed_call_status", "INTEGER DEFAULT 0"), A01("me_bubble_color", "INTEGER"), A01("other_bubble_color", "INTEGER"), A01("wallpaper_color", "INTEGER"), A01("initial_fetch_complete", "INTEGER"), A01("custom_like_emoji", "TEXT"), A01("outgoing_message_lifetime", "INTEGER"), A01("custom_nicknames", "TEXT"), A01("invite_uri", "TEXT"), A01("is_last_message_sponsored", "INTEGER"), A00(), A01("game_data", "TEXT"), A01("is_joinable", "INTEGER DEFAULT 0"), A01("requires_approval", "INTEGER DEFAULT 0"), A01("rtc_call_info", "TEXT"), A01("last_message_commerce_message_type", "TEXT"), A01("is_thread_queue_enabled", "INTEGER")}, c275219wArr6) ? 1 : 0, c275219wArr6, 27, 21);
                            A03(sQLiteDatabase, ImmutableList.m422of(c275219wA0166, c275219wA0167, c275219wA0168, c275219wA0169, c275219wA0170, c275219wA0171, c275219wA0172, c275219wA0173, c275219wA0174, c275219wA0175, c275219wA0176, c275219wA0177, c275219wArr6), c275219wA0166);
                            AbstractC058503g.A00(498625528);
                            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS threads_legacy_thread_id_index ON threads(legacy_thread_id)");
                            AbstractC058503g.A00(-1767696946);
                            AbstractC058503g.A00(-1732520909);
                            sQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS threads_montage_thread_key_index ON threads(montage_thread_key)");
                            i3 = -833347616;
                        } else if (i6 == 227) {
                            AbstractC058503g.A00(1850134634);
                            sQLiteDatabase.execSQL("ALTER TABLE event_reminders ADD COLUMN event_reminder_creator_user_key TEXT");
                            i3 = 68108680;
                        } else if (i6 == 228) {
                            C275219w c275219wA0178 = A01(TraceFieldType.MsgId, "TEXT");
                            C275219w c275219wA0179 = A01("thread_key", "TEXT");
                            C275219w c275219wA0180 = A01("text", "TEXT");
                            C275219w c275219wA0181 = A01("sender", "TEXT");
                            C275219w c275219wA0182 = A01("is_not_forwardable", "INTEGER");
                            C275219w c275219wA0183 = A01("timestamp_ms", "INTEGER");
                            C275219w c275219wA0184 = A01("timestamp_sent_ms", "INTEGER");
                            C275219w c275219wA0185 = A01("attachments", "TEXT");
                            C275219w c275219wA0186 = A01("shares", "TEXT");
                            C275219w c275219wA0187 = A01("sticker_id", "TEXT");
                            C275219w c275219wA0188 = A01(TraceFieldType.MsgType, "INTEGER");
                            C275219w c275219wA0189 = A01("affected_users", "TEXT");
                            C275219w[] c275219wArr7 = new C275219w[50];
                            System.arraycopy(new C275219w[]{A01("admin_text_thread_message_lifetime", "INTEGER"), A01("message_lifetime", "INTEGER"), A01("admin_text_thread_rtc_event", "TEXT"), A01("admin_text_thread_rtc_server_info_data", "TEXT"), A01("admin_text_thread_rtc_is_video_call", "INTEGER"), A01("admin_text_thread_ride_provider_name", "TEXT"), A01(TraceFieldType.isSponsored, "INTEGER"), A01("admin_text_thread_ad_properties", "TEXT"), A01("admin_text_game_score_data", "TEXT"), A01("admin_text_thread_event_reminder_properties", "TEXT"), A01("commerce_message_type", "TEXT"), A01("admin_text_joinable_event_type", "TEXT"), A01("metadata_at_text_ranges", "TEXT"), A01("platform_metadata", "TEXT"), A01("admin_text_is_joinable_promo", "INTEGER"), A01("admin_text_agent_intent_id", "TEXT"), A01("montage_reply_message_id", "TEXT"), A01("generic_admin_message_extensible_data", "TEXT"), A01("profile_ranges", "TEXT"), A01("send_error_detail", "TEXT"), A01("send_error_original_exception", "TEXT"), A01("montage_reply_action", "TEXT"), A01("extensible_message_data", "TEXT")}, C18O.A1X(new C275219w[]{A01("coordinates", "TEXT"), A01("offline_threading_id", "TEXT"), A01(Property.SYMBOL_Z_ORDER_SOURCE, "TEXT"), A01("channel_source", "TEXT"), A01("send_channel", "TEXT"), A01("is_non_authoritative", "INTEGER"), A01("pending_send_media_attachment", "STRING"), A01("sent_share_attachment", "STRING"), A01("client_tags", "TEXT"), A01("send_error", "STRING"), A01("send_error_message", "STRING"), A01("send_error_number", "INTEGER"), A01("send_error_timestamp_ms", "INTEGER"), A01("send_error_error_url", "STRING"), A01("publicity", "TEXT"), A01("send_queue_type", "TEXT"), A01("payment_transaction", "TEXT"), A01("payment_request", "TEXT"), A01("has_unavailable_attachment", "INTEGER"), A01("app_attribution", "TEXT"), A01("content_app_attribution", "TEXT"), A01("xma", "TEXT"), A01("admin_text_type", "INTEGER"), A01("admin_text_theme_color", "INTEGER"), A01("admin_text_thread_icon_emoji", "TEXT"), A01("admin_text_nickname", "TEXT"), A01("admin_text_target_id", "TEXT")}, c275219wArr7) ? 1 : 0, c275219wArr7, 27, 23);
                            A04(sQLiteDatabase, ImmutableList.m422of(c275219wA0178, c275219wA0179, c275219wA0180, c275219wA0181, c275219wA0182, c275219wA0183, c275219wA0184, c275219wA0185, c275219wA0186, c275219wA0187, c275219wA0188, c275219wA0189, c275219wArr7), c275219wA0178);
                            AbstractC058503g.A00(-107767482);
                            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS messages_timestamp_index ON messages(thread_key, timestamp_ms DESC)");
                            AbstractC058503g.A00(-42742186);
                            AbstractC058503g.A00(-905201750);
                            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS messages_offline_threading_id_index ON messages(offline_threading_id)");
                            AbstractC058503g.A00(-176716081);
                            AbstractC058503g.A00(1661989663);
                            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS messages_type_index ON messages(thread_key, msg_type, timestamp_ms)");
                            i3 = 1253976571;
                        } else if (i6 == 229) {
                            AbstractC058503g.A00(97660484);
                            sQLiteDatabase.execSQL("ALTER TABLE thread_users ADD COLUMN maximum_messenger_version TEXT");
                            i3 = 2119518429;
                        } else if (i6 == 230) {
                            AbstractC058503g.A00(731470508);
                            sQLiteDatabase.execSQL("ALTER TABLE thread_users ADD COLUMN managing_ps TEXT");
                            i3 = 1048174969;
                        } else if (i6 == 231) {
                            AbstractC058503g.A00(1868724676);
                            sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN is_draft INTEGER");
                            i3 = -490172537;
                        } else if (i6 == 232) {
                            AbstractC058503g.A00(1585674834);
                            sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN ad_context_data TEXT");
                            i3 = -95597302;
                        } else if (i6 == 233) {
                            AbstractC058503g.A00(-1488063501);
                            sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN use_existing_group INTEGER");
                            i3 = -1102768379;
                        } else if (i6 == 234) {
                            AbstractC058503g.A00(-1033554571);
                            sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN thread_associated_object_type TEXT");
                            AbstractC058503g.A00(-382689832);
                            AbstractC058503g.A00(676400997);
                            sQLiteDatabase.execSQL("UPDATE threads SET thread_associated_object_type='Group' WHERE room_associated_fb_group_id != 0");
                            i3 = -1973784121;
                        } else if (i6 == 235) {
                            C275219w c275219wA0190 = A01("fb_event_id", "INTEGER");
                            String strA024 = AbstractC877546r.A02(ImmutableList.m421of(c275219wA0190, A01("fb_event_name", "TEXT"), A01("fb_event_start_timestamp", "INTEGER"), A01("fb_event_end_timestamp", "INTEGER"), A01("fb_event_cover_photo_uri", "TEXT"), A01("fb_event_full_address", "TEXT"), A01("fb_event_location_latitude", "REAL"), A01("fb_event_location_longitude", "REAL"), A01("fb_event_is_all_day", "INTEGER"), A01("fb_event_time_zone", "TEXT"), A01("fb_event_privacy", "TEXT")), ImmutableList.m411of((Object) new C36701iC(ImmutableList.m411of((Object) c275219wA0190))), "fb_events", "CREATE TABLE");
                            AbstractC058503g.A00(-1145807628);
                            sQLiteDatabase.execSQL(strA024);
                            AbstractC058503g.A00(-545211253);
                            C275219w c275219wA0191 = A01("fb_event_id", "INTEGER");
                            C275219w c275219wA0192 = A01("user_key", "TEXT");
                            String strA025 = AbstractC877546r.A02(ImmutableList.m413of((Object) c275219wA0191, (Object) c275219wA0192, (Object) A01("member_event_watch_status", "TEXT")), ImmutableList.m412of((Object) new C36701iC(ImmutableList.m412of((Object) c275219wA0191, (Object) c275219wA0192)), (Object) new C112875Qx(ImmutableList.m411of((Object) c275219wA0191), ImmutableList.m411of((Object) c275219wA0190), "fb_events", "ON DELETE CASCADE")), "fb_event_members", "CREATE TABLE");
                            AbstractC058503g.A00(-1796264093);
                            sQLiteDatabase.execSQL(strA025);
                            i3 = 1350659362;
                        } else if (i6 == 236) {
                            AbstractC058503g.A00(2126938990);
                            sQLiteDatabase.execSQL("ALTER TABLE thread_users ADD COLUMN is_aloha_proxy_confirmed INTEGER");
                            i3 = 1626651312;
                        } else if (i6 == 237) {
                            AbstractC058503g.A00(-641141332);
                            sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN optimistic_group_state INTEGER DEFAULT 0");
                            AbstractC058503g.A00(-1656483856);
                            AbstractC058503g.A00(338201062);
                            sQLiteDatabase.execSQL("UPDATE threads SET optimistic_group_state = 3 WHERE is_draft = 1");
                            AbstractC058503g.A00(369102772);
                            C275219w c275219wA0193 = A01("thread_key", "TEXT");
                            C275219w c275219wA0194 = A01("legacy_thread_id", "TEXT");
                            C275219w c275219wA0195 = A01("sequence_id", "INTEGER");
                            C275219w c275219wA0196 = A01("name", "TEXT");
                            C275219w c275219wA0197 = A01("senders", "TEXT");
                            C275219w c275219wA0198 = A01("snippet", "TEXT");
                            C275219w c275219wA0199 = A01("snippet_sender", "TEXT");
                            C275219w c275219wA01100 = A01("admin_snippet", "TEXT");
                            C275219w c275219wA01101 = A01("timestamp_ms", "INTEGER");
                            C275219w c275219wA01102 = A01("last_read_timestamp_ms", "INTEGER");
                            C275219w c275219wA01103 = A01("approx_total_message_count", "INTEGER");
                            C275219w c275219wA01104 = A01("unread_message_count", "INTEGER");
                            C275219w[] c275219wArr8 = new C275219w[52];
                            System.arraycopy(new C275219w[]{A01("group_description", "TEXT"), A01("media_preview", "TEXT"), A01("booking_requests", "TEXT"), A01("last_call_ms", "INTEGER"), A01("is_discoverable", "INTEGER"), A01("last_sponsored_message_call_to_action", "TEXT"), A01("montage_thread_key", "TEXT"), A01("room_privacy_mode", "INTEGER"), A01("room_associated_fb_group_id", "INTEGER"), A01("room_associated_fb_group_name", "TEXT"), A01("room_associated_photo_uri", "TEXT"), A01("approval_toggleable", "INTEGER"), A01("video_room_mode", "INTEGER"), A01("marketplace_data", "TEXT"), A01("room_creation_time", "INTEGER"), A01("group_thread_category", "TEXT"), A01("are_admins_supported", "INTEGER DEFAULT 0"), A01("group_thread_add_mode", "TEXT"), A01("group_thread_offline_threading_id", "INTEGER"), A01("had_messenger_call", "INTEGER DEFAULT 0"), A01("personal_group_invite_link", "TEXT"), A01("optimistic_group_state", "INTEGER"), A01("ad_context_data", "TEXT"), A01("use_existing_group", "INTEGER"), A01("thread_associated_object_type", "TEXT")}, C18O.A1X(new C275219w[]{A01("last_fetch_time_ms", "INTEGER"), A01("pic_hash", "TEXT"), A01("pic", "TEXT"), A01("can_reply_to", "INTEGER"), A01("cannot_reply_reason", "TEXT"), A01("last_message_admin_text_type", "TEXT"), A01("mute_until", "INTEGER"), A01("is_subscribed", "INTEGER"), A01("folder", "TEXT"), A01("draft", "TEXT"), A01("missed_call_status", "INTEGER"), A01("me_bubble_color", "INTEGER"), A01("other_bubble_color", "INTEGER"), A01("wallpaper_color", "INTEGER"), A01("initial_fetch_complete", "INTEGER"), A01("custom_like_emoji", "TEXT"), A01("outgoing_message_lifetime", "INTEGER"), A01("custom_nicknames", "TEXT"), A01("invite_uri", "TEXT"), A01("is_last_message_sponsored", "INTEGER"), A00(), A01("game_data", "TEXT"), A01("is_joinable", "INTEGER DEFAULT 0"), A01("requires_approval", "INTEGER DEFAULT 0"), A01("rtc_call_info", "TEXT"), A01("last_message_commerce_message_type", "TEXT"), A01("is_thread_queue_enabled", "INTEGER")}, c275219wArr8) ? 1 : 0, c275219wArr8, 27, 25);
                            immutableListM422of = ImmutableList.m422of(c275219wA0193, c275219wA0194, c275219wA0195, c275219wA0196, c275219wA0197, c275219wA0198, c275219wA0199, c275219wA01100, c275219wA01101, c275219wA01102, c275219wA01103, c275219wA01104, c275219wArr8);
                            c36701iC = new C36701iC(ImmutableList.m411of((Object) A01("thread_key", "TEXT")));
                            str = "threads";
                        } else if (i6 == 238) {
                            AbstractC058503g.A00(-1617696037);
                            sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN last_aloha_call_conference_id TEXT");
                            i3 = -1680501818;
                        } else if (i6 == 239) {
                            AbstractC058503g.A00(-313023093);
                            sQLiteDatabase.execSQL("ALTER TABLE thread_participants ADD COLUMN can_viewer_message INTEGER DEFAULT 1");
                            i3 = -589035954;
                        } else if (i6 == 240) {
                            AbstractC058503g.A00(-600263739);
                            sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN thread_streak_data TEXT");
                            i3 = 927024832;
                        } else if (i6 == 241) {
                            AbstractC058503g.A00(1044990730);
                            sQLiteDatabase.execSQL("ALTER TABLE thread_users ADD COLUMN aloha_proxy_user_owners TEXT");
                            i3 = 1732597586;
                        } else if (i6 == 242) {
                            AbstractC058503g.A00(-2002194551);
                            sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN page_comm_item_data TEXT");
                            i3 = -1484897222;
                        } else {
                            if (i6 == 243) {
                                AbstractC058503g.A00(478312834);
                                sQLiteDatabase.execSQL("ALTER TABLE fb_events ADD COLUMN fb_event_url TEXT");
                                i5 = 1539190069;
                            } else if (i6 == 244) {
                                AbstractC058503g.A00(916316624);
                                sQLiteDatabase.execSQL("ALTER TABLE thread_users ADD COLUMN instant_game_channel TEXT");
                                i3 = 1324519214;
                            } else if (i6 == 245) {
                                AbstractC058503g.A00(-1883791358);
                                sQLiteDatabase.execSQL("ALTER TABLE thread_users ADD COLUMN is_messenger_welcome_page_cta_enabled INTEGER");
                                i3 = -968253515;
                            } else if (i6 == 246) {
                                AbstractC058503g.A00(1023059564);
                                sQLiteDatabase.execSQL("ALTER TABLE thread_users ADD COLUMN is_message_ignored_by_viewer INTEGER DEFAULT 0");
                                i3 = 306534023;
                            } else if (i6 == 247) {
                                AbstractC058503g.A00(-1186698143);
                                sQLiteDatabase.execSQL("ALTER TABLE thread_users ADD COLUMN aloha_proxy_users_owned TEXT");
                                i3 = 1165413454;
                            } else if (i6 == 248) {
                                AbstractC058503g.A00(-1474033030);
                                sQLiteDatabase.execSQL("ALTER TABLE thread_users ADD COLUMN is_viewer_subscribed_to_message_updates INTEGER DEFAULT 0");
                                i3 = 1389626387;
                            } else if (i6 == 249) {
                                AbstractC058503g.A00(729712045);
                                sQLiteDatabase.execSQL("ALTER TABLE thread_users ADD COLUMN is_conversation_ice_breaker_enabled INTEGER DEFAULT 0");
                                i3 = 292413932;
                            } else if (i6 == 250) {
                                AbstractC058503g.A00(-489442859);
                                sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN games_push_notification_settings TEXT");
                                i3 = -615086870;
                            } else if (i6 == 251) {
                                C275219w c275219wA01105 = A01("thread_key", "TEXT");
                                C275219w c275219wA01106 = A01("legacy_thread_id", "TEXT");
                                C275219w c275219wA01107 = A01("sequence_id", "INTEGER");
                                C275219w c275219wA01108 = A01("name", "TEXT");
                                C275219w c275219wA01109 = A01("senders", "TEXT");
                                C275219w c275219wA01110 = A01("snippet", "TEXT");
                                C275219w c275219wA01111 = A01("snippet_sender", "TEXT");
                                C275219w c275219wA01112 = A01("admin_snippet", "TEXT");
                                C275219w c275219wA01113 = A01("timestamp_ms", "INTEGER");
                                C275219w c275219wA01114 = A01("last_read_timestamp_ms", "INTEGER");
                                C275219w c275219wA01115 = A01("approx_total_message_count", "INTEGER");
                                C275219w c275219wA01116 = A01("unread_message_count", "INTEGER");
                                C275219w[] c275219wArr9 = new C275219w[55];
                                System.arraycopy(new C275219w[]{A01("last_fetch_time_ms", "INTEGER"), A01("pic_hash", "TEXT"), A01("pic", "TEXT"), A01("can_reply_to", "INTEGER"), A01("cannot_reply_reason", "TEXT"), A01("last_message_admin_text_type", "TEXT"), A01("mute_until", "INTEGER"), A01("is_subscribed", "INTEGER"), A01("folder", "TEXT"), A01("draft", "TEXT"), A01("missed_call_status", "INTEGER DEFAULT 0"), A01("me_bubble_color", "INTEGER"), A01("other_bubble_color", "INTEGER"), A01("wallpaper_color", "INTEGER"), A01("initial_fetch_complete", "INTEGER"), A01("custom_like_emoji", "TEXT"), A01("outgoing_message_lifetime", "INTEGER"), A01("custom_nicknames", "TEXT"), A01("invite_uri", "TEXT"), A00(), A01("game_data", "TEXT"), A01("is_joinable", "INTEGER DEFAULT 0"), A01("requires_approval", "INTEGER DEFAULT 0"), A01("rtc_call_info", "TEXT"), A01("last_message_commerce_message_type", "TEXT"), A01("is_thread_queue_enabled", "INTEGER"), A01("group_description", "TEXT")}, 0, c275219wArr9, 0, 27);
                                System.arraycopy(new C275219w[]{A01("media_preview", "TEXT"), A01("booking_requests", "TEXT"), A01("last_call_ms", "INTEGER"), A01("is_discoverable", "INTEGER"), A01("last_sponsored_message_call_to_action", "TEXT"), A01("montage_thread_key", "TEXT"), A01("room_privacy_mode", "INTEGER"), A01("room_associated_fb_group_id", "INTEGER"), A01("room_associated_fb_group_name", "TEXT"), A01("room_associated_photo_uri", "TEXT"), A01("approval_toggleable", "INTEGER"), A01("video_room_mode", "INTEGER"), A01("marketplace_data", "TEXT"), A01("room_creation_time", "INTEGER"), A01("group_thread_category", "TEXT"), A01("are_admins_supported", "INTEGER DEFAULT 0"), A01("group_thread_add_mode", "TEXT"), A01("group_thread_offline_threading_id", "INTEGER"), A01("had_messenger_call", "INTEGER DEFAULT 0"), A01("personal_group_invite_link", "TEXT"), A01("optimistic_group_state", "INTEGER DEFAULT 0"), A01("ad_context_data", "TEXT"), A01("use_existing_group", "INTEGER"), A01("thread_associated_object_type", "TEXT"), A01("last_aloha_call_conference_id", "TEXT"), A01("thread_streak_data", "TEXT"), A01("page_comm_item_data", "TEXT")}, 0, c275219wArr9, 27, 27);
                                System.arraycopy(new C275219w[]{A01("games_push_notification_settings", "TEXT")}, 0, c275219wArr9, 54, 1);
                                A03(sQLiteDatabase, ImmutableList.m422of(c275219wA01105, c275219wA01106, c275219wA01107, c275219wA01108, c275219wA01109, c275219wA01110, c275219wA01111, c275219wA01112, c275219wA01113, c275219wA01114, c275219wA01115, c275219wA01116, c275219wArr9), c275219wA01105);
                                AbstractC058503g.A00(166430916);
                                sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS threads_legacy_thread_id_index ON threads(legacy_thread_id)");
                                AbstractC058503g.A00(-1006586488);
                                AbstractC058503g.A00(-318838858);
                                sQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS threads_montage_thread_key_index ON threads(montage_thread_key)");
                                AbstractC058503g.A00(-1376254479);
                                AbstractC058503g.A00(1063297237);
                                sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN last_message_id_if_sponsored TEXT");
                                i3 = -1868876943;
                            } else if (i6 == 252) {
                                AbstractC058503g.A00(855241954);
                                sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN can_participants_claim_admin INTEGER DEFAULT 0");
                                AbstractC058503g.A00(1066693607);
                                AbstractC058503g.A00(-131008957);
                                sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN group_approval_mode INTEGER DEFAULT 0");
                                i5 = 1867350488;
                            } else if (i6 == 253) {
                                AbstractC058503g.A00(-1580518741);
                                sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN unopened_montage_directs TEXT");
                                i3 = 340696361;
                            } else if (i6 == 254) {
                                AbstractC058503g.A00(807869952);
                                sQLiteDatabase.execSQL("ALTER TABLE thread_participants ADD COLUMN inviter_user_key TEXT");
                                AbstractC058503g.A00(536323594);
                                AbstractC058503g.A00(1530991622);
                                sQLiteDatabase.execSQL("ALTER TABLE thread_participants ADD COLUMN request_source INTEGER");
                                i3 = -1626568048;
                            } else if (i6 == 255) {
                                String strA026 = AbstractC877546r.A02(ImmutableList.m422of(A01(TraceFieldType.MsgId, "TEXT"), A01("thread_key", "TEXT"), A01("sender", "TEXT"), A01("timestamp_ms", "INTEGER"), A01("timestamp_sent_ms", "INTEGER"), A01("attachments", "TEXT"), A01(TraceFieldType.MsgType, "INTEGER"), A01("offline_threading_id", "TEXT"), A01(Property.SYMBOL_Z_ORDER_SOURCE, "TEXT"), A01("channel_source", "TEXT"), A01("send_channel", "TEXT"), A01("pending_send_media_attachment", "STRING"), A01("sent_share_attachment", "STRING"), A01("client_tags", "TEXT"), A01("extensible_message_data", "TEXT"), A01("xma", "TEXT"), A01("message_lifetime", "INTEGER"), A01("montage_reply_message_id", "TEXT"), A01("montage_reply_action", "TEXT")), ImmutableList.m411of((Object) new C36701iC(ImmutableList.m411of((Object) A01(TraceFieldType.MsgId, "TEXT")))), "montage_directs", "CREATE TABLE");
                                AbstractC058503g.A00(-1214199763);
                                sQLiteDatabase.execSQL(strA026);
                                i3 = -1522208797;
                            } else if (i6 == 256) {
                                AbstractC058503g.A00(54274449);
                                sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN synced_fb_group_id INTEGER");
                                AbstractC058503g.A00(446515875);
                                AbstractC058503g.A00(1899449885);
                                sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN synced_fb_group_status TEXT");
                                i3 = -1868092084;
                            } else {
                                if (i6 != 257) {
                                    if (i6 == 258) {
                                        AbstractC058503g.A00(2055874899);
                                        sQLiteDatabase.execSQL("ALTER TABLE thread_users ADD COLUMN is_work_user INTEGER");
                                        AbstractC058503g.A00(540626161);
                                        AbstractC058503g.A00(-14029981);
                                        sQLiteDatabase.execSQL("ALTER TABLE thread_users ADD COLUMN is_viewer_coworker INTEGER");
                                        i3 = -1431795363;
                                    } else if (i6 == 259) {
                                        AbstractC058503g.A00(2135736215);
                                        sQLiteDatabase.execSQL("ALTER TABLE messages ADD COLUMN montage_reply_message_media_type TEXT");
                                        AbstractC058503g.A00(1111484720);
                                        AbstractC058503g.A00(1542193324);
                                        sQLiteDatabase.execSQL("ALTER TABLE messages ADD COLUMN montage_reply_story_media_type TEXT");
                                        AbstractC058503g.A00(-1773164982);
                                        AbstractC058503g.A00(1576842958);
                                        sQLiteDatabase.execSQL("ALTER TABLE messages ADD COLUMN montage_reply_story_name TEXT");
                                        AbstractC058503g.A00(-1375375158);
                                        AbstractC058503g.A00(746031810);
                                        sQLiteDatabase.execSQL("ALTER TABLE messages ADD COLUMN montage_reply_story_type TEXT");
                                        i3 = -462694445;
                                    } else if (i6 != 260) {
                                        if (i6 == 261) {
                                            sQLiteDatabase.delete("threads", "optimistic_group_state=?", new String[]{"3"});
                                        } else if (i6 == 262) {
                                            AbstractC058503g.A00(1487009543);
                                            sQLiteDatabase.execSQL("ALTER TABLE thread_users ADD COLUMN favorite_color TEXT");
                                            i3 = 2055833029;
                                        } else {
                                            if (i6 == 263) {
                                                C275219w c275219wA01117 = A01("thread_key", "TEXT");
                                                String strA027 = AbstractC877546r.A02(ImmutableList.m412of((Object) c275219wA01117, (Object) A01("game_data", "TEXT")), ImmutableList.m412of((Object) new C36701iC(ImmutableList.m411of((Object) c275219wA01117)), (Object) new C112875Qx(ImmutableList.m411of((Object) c275219wA01117), ImmutableList.m411of((Object) c275219wA01117), "threads", "ON DELETE CASCADE")), "threads_metadata", "CREATE TABLE");
                                                AbstractC058503g.A00(975111070);
                                                sQLiteDatabase.execSQL(strA027);
                                                AbstractC058503g.A00(1815005758);
                                                try {
                                                    AbstractC058503g.A01(sQLiteDatabase, -735436618);
                                                    AbstractC058503g.A00(-1306398531);
                                                    sQLiteDatabase.execSQL("INSERT INTO threads_metadata (thread_key, game_data) SELECT thread_key, game_data FROM threads");
                                                    AbstractC058503g.A00(-1816416543);
                                                    C275219w c275219wA01118 = A01("thread_key", "TEXT");
                                                    C275219w c275219wA01119 = A01("legacy_thread_id", "TEXT");
                                                    C275219w c275219wA01120 = A01("sequence_id", "INTEGER");
                                                    C275219w c275219wA01121 = A01("name", "TEXT");
                                                    C275219w c275219wA01122 = A01("senders", "TEXT");
                                                    C275219w c275219wA01123 = A01("snippet", "TEXT");
                                                    C275219w c275219wA01124 = A01("snippet_sender", "TEXT");
                                                    C275219w c275219wA01125 = A01("admin_snippet", "TEXT");
                                                    C275219w c275219wA01126 = A01("timestamp_ms", "INTEGER");
                                                    C275219w c275219wA01127 = A01("last_read_timestamp_ms", "INTEGER");
                                                    C275219w c275219wA01128 = A01("approx_total_message_count", "INTEGER");
                                                    C275219w c275219wA01129 = A01("unread_message_count", "INTEGER");
                                                    C275219w[] c275219wArr10 = new C275219w[60];
                                                    System.arraycopy(new C275219w[]{A01("last_fetch_time_ms", "INTEGER"), A01("pic_hash", "TEXT"), A01("pic", "TEXT"), A01("can_reply_to", "INTEGER"), A01("cannot_reply_reason", "TEXT"), A01("last_message_admin_text_type", "TEXT"), A01("mute_until", "INTEGER"), A01("is_subscribed", "INTEGER"), A01("folder", "TEXT"), A01("draft", "TEXT"), A01("missed_call_status", "INTEGER"), A01("me_bubble_color", "INTEGER"), A01("other_bubble_color", "INTEGER"), A01("wallpaper_color", "INTEGER"), A01("initial_fetch_complete", "INTEGER"), A01("custom_like_emoji", "TEXT"), A01("outgoing_message_lifetime", "INTEGER"), A01("custom_nicknames", "TEXT"), A01("invite_uri", "TEXT"), A01("last_message_id_if_sponsored", "TEXT"), A00(), A01("is_joinable", "INTEGER DEFAULT 0"), A01("requires_approval", "INTEGER DEFAULT 0"), A01("rtc_call_info", "TEXT"), A01("last_message_commerce_message_type", "TEXT"), A01("is_thread_queue_enabled", "INTEGER"), A01("group_description", "TEXT")}, 0, c275219wArr10, 0, 27);
                                                    System.arraycopy(new C275219w[]{A01("media_preview", "TEXT"), A01("booking_requests", "TEXT"), A01("last_call_ms", "INTEGER"), A01("is_discoverable", "INTEGER"), A01("last_sponsored_message_call_to_action", "TEXT"), A01("montage_thread_key", "TEXT"), A01("room_privacy_mode", "INTEGER"), A01("room_associated_fb_group_id", "INTEGER"), A01("room_associated_fb_group_name", "TEXT"), A01("room_associated_photo_uri", "TEXT"), A01("approval_toggleable", "INTEGER"), A01("video_room_mode", "INTEGER"), A01("marketplace_data", "TEXT"), A01("room_creation_time", "INTEGER"), A01("group_thread_category", "TEXT"), A01("are_admins_supported", "INTEGER DEFAULT 0"), A01("group_thread_add_mode", "TEXT"), A01("group_thread_offline_threading_id", "INTEGER"), A01("had_messenger_call", "INTEGER DEFAULT 0"), A01("personal_group_invite_link", "TEXT"), A01("optimistic_group_state", "INTEGER DEFAULT 0"), A01("ad_context_data", "TEXT"), A01("use_existing_group", "INTEGER"), A01("thread_associated_object_type", "TEXT"), A01("last_aloha_call_conference_id", "TEXT"), A01("thread_streak_data", "TEXT"), A01("page_comm_item_data", "TEXT")}, 0, c275219wArr10, 27, 27);
                                                    System.arraycopy(new C275219w[]{A01("games_push_notification_settings", "TEXT"), A01("can_participants_claim_admin", "INTEGER DEFAULT 0"), A01("group_approval_mode", "INTEGER DEFAULT 0"), A01("unopened_montage_directs", "TEXT"), A01("synced_fb_group_id", "INTEGER"), A01("synced_fb_group_status", "TEXT")}, 0, c275219wArr10, 54, 6);
                                                    AbstractC877546r.A06(sQLiteDatabase, ImmutableList.m422of(c275219wA01118, c275219wA01119, c275219wA01120, c275219wA01121, c275219wA01122, c275219wA01123, c275219wA01124, c275219wA01125, c275219wA01126, c275219wA01127, c275219wA01128, c275219wA01129, c275219wArr10), ImmutableList.m411of((Object) new C36701iC(ImmutableList.m411of((Object) c275219wA01118))), "threads");
                                                    AbstractC058503g.A00(-160040058);
                                                    sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS threads_legacy_thread_id_index ON threads(legacy_thread_id)");
                                                    AbstractC058503g.A00(-215712470);
                                                    AbstractC058503g.A00(1544627172);
                                                    sQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS threads_montage_thread_key_index ON threads(montage_thread_key)");
                                                    AbstractC058503g.A00(-1331185829);
                                                    sQLiteDatabase.setTransactionSuccessful();
                                                    i4 = -1426031573;
                                                } catch (Throwable th) {
                                                    AbstractC058503g.A03(sQLiteDatabase, -1208856306);
                                                    throw th;
                                                }
                                            } else if (i6 == 264) {
                                                String strLocaleSafe4 = StringFormatUtil.formatStrLocaleSafe("ALTER TABLE %s ADD COLUMN %s TEXT", "messages", "admin_relationship_message_title");
                                                AbstractC058503g.A00(-1539015924);
                                                sQLiteDatabase.execSQL(strLocaleSafe4);
                                                i3 = 922849099;
                                            } else if (i6 == 265) {
                                                C275219w c275219wA01130 = A01(TraceFieldType.MsgId, "TEXT");
                                                C275219w c275219wA01131 = A01("thread_key", "TEXT");
                                                C275219w c275219wA01132 = A01("text", "TEXT");
                                                C275219w c275219wA01133 = A01("sender", "TEXT");
                                                C275219w c275219wA01134 = A01("is_not_forwardable", "INTEGER");
                                                C275219w c275219wA01135 = A01("timestamp_ms", "INTEGER");
                                                C275219w c275219wA01136 = A01("timestamp_sent_ms", "INTEGER");
                                                C275219w c275219wA01137 = A01("attachments", "TEXT");
                                                C275219w c275219wA01138 = A01("shares", "TEXT");
                                                C275219w c275219wA01139 = A01("sticker_id", "TEXT");
                                                C275219w c275219wA01140 = A01(TraceFieldType.MsgType, "INTEGER");
                                                C275219w c275219wA01141 = A01("affected_users", "TEXT");
                                                C275219w[] c275219wArr11 = new C275219w[54];
                                                System.arraycopy(new C275219w[]{A01("coordinates", "TEXT"), A01("offline_threading_id", "TEXT"), A01(Property.SYMBOL_Z_ORDER_SOURCE, "TEXT"), A01("channel_source", "TEXT"), A01("send_channel", "TEXT"), A01("is_non_authoritative", "INTEGER"), A01("pending_send_media_attachment", "STRING"), A01("sent_share_attachment", "STRING"), A01("client_tags", "TEXT"), A01("send_error", "STRING"), A01("send_error_message", "STRING"), A01("send_error_number", "INTEGER"), A01("send_error_timestamp_ms", "INTEGER"), A01("send_error_error_url", "STRING"), A01("publicity", "TEXT"), A01("send_queue_type", "TEXT"), A01("payment_transaction", "TEXT"), A01("payment_request", "TEXT"), A01("has_unavailable_attachment", "INTEGER"), A01("app_attribution", "TEXT"), A01("content_app_attribution", "TEXT"), A01("xma", "TEXT"), A01("admin_text_type", "INTEGER"), A01("admin_text_theme_color", "INTEGER"), A01("admin_text_thread_icon_emoji", "TEXT"), A01("admin_text_nickname", "TEXT"), A01("admin_text_target_id", "TEXT")}, 0, c275219wArr11, 0, 27);
                                                System.arraycopy(new C275219w[]{A01("admin_text_thread_message_lifetime", "INTEGER"), A01("message_lifetime", "INTEGER"), A01("admin_text_thread_rtc_event", "TEXT"), A01("admin_text_thread_rtc_server_info_data", "TEXT"), A01("admin_text_thread_rtc_is_video_call", "INTEGER"), A01(TraceFieldType.isSponsored, "INTEGER"), A01("admin_text_thread_ad_properties", "TEXT"), A01("admin_text_game_score_data", "TEXT"), A01("admin_text_thread_event_reminder_properties", "TEXT"), A01("commerce_message_type", "TEXT"), A01("admin_text_joinable_event_type", "TEXT"), A01("metadata_at_text_ranges", "TEXT"), A01("platform_metadata", "TEXT"), A01("admin_text_is_joinable_promo", "INTEGER"), A01("admin_text_agent_intent_id", "TEXT"), A01("montage_reply_message_id", "TEXT"), A01("generic_admin_message_extensible_data", "TEXT"), A01("profile_ranges", "TEXT"), A01("send_error_detail", "TEXT"), A01("send_error_original_exception", "TEXT"), A01("montage_reply_action", "TEXT"), A01("montage_reply_message_media_type", "TEXT"), A01("montage_reply_story_media_type", "TEXT"), A01("montage_reply_story_name", "TEXT"), A01("montage_reply_story_type", "TEXT"), A01("extensible_message_data", "TEXT"), A01("admin_relationship_message_title", "TEXT")}, 0, c275219wArr11, 27, 27);
                                                A04(sQLiteDatabase, ImmutableList.m422of(c275219wA01130, c275219wA01131, c275219wA01132, c275219wA01133, c275219wA01134, c275219wA01135, c275219wA01136, c275219wA01137, c275219wA01138, c275219wA01139, c275219wA01140, c275219wA01141, c275219wArr11), c275219wA01130);
                                                AbstractC058503g.A00(1377516818);
                                                sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS messages_timestamp_index ON messages(thread_key, timestamp_ms DESC)");
                                                AbstractC058503g.A00(-985682094);
                                                AbstractC058503g.A00(-1878166964);
                                                sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS messages_offline_threading_id_index ON messages(offline_threading_id)");
                                                AbstractC058503g.A00(-1075717079);
                                                AbstractC058503g.A00(-973329129);
                                                sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS messages_type_index ON messages(thread_key, msg_type, timestamp_ms)");
                                                i3 = 112188621;
                                            } else if (i6 == 266) {
                                                AbstractC058503g.A00(-1445848684);
                                                sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN has_work_multi_company_associated_group INTEGER");
                                                i3 = 864227743;
                                            } else if (i6 == 267) {
                                                AbstractC058503g.A00(-719625188);
                                                sQLiteDatabase.execSQL("ALTER TABLE messages ADD COLUMN montage_story_type TEXT");
                                                i3 = 364893009;
                                            } else if (i6 != 268) {
                                                if (i6 == 269) {
                                                    AbstractC058503g.A00(1529168984);
                                                    sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN synced_fb_group_is_work_multi_company_group INTEGER DEFAULT 0");
                                                    i5 = 1095030284;
                                                } else if (i6 == 270) {
                                                    AbstractC058503g.A00(-1144472378);
                                                    sQLiteDatabase.execSQL("ALTER TABLE threads_metadata ADD COLUMN mentorship_data TEXT");
                                                    i3 = 1932497894;
                                                } else if (i6 == 271) {
                                                    C275219w c275219wA01142 = A01("poll_id", "TEXT");
                                                    C275219w c275219wA01143 = A01(TraceFieldType.MsgId, "TEXT");
                                                    String strA028 = AbstractC877546r.A02(ImmutableList.m421of(c275219wA01143, c275219wA01142, A01("style", "TEXT"), A01("question_text", "TEXT"), A01("url", "TEXT"), A01("can_viewer_vote", "INTEGER"), A01("bound_x", "REAL"), A01("bound_y", "REAL"), A01("bound_width", "REAL"), A01("bound_height", "REAL"), A01("bound_rotation", "REAL")), ImmutableList.m412of((Object) new C36701iC(ImmutableList.m411of((Object) c275219wA01142)), (Object) new C112875Qx(ImmutableList.m411of((Object) c275219wA01143), ImmutableList.m411of((Object) c275219wA01143), "messages", "ON DELETE CASCADE")), "montage_message_poll", "CREATE TABLE");
                                                    AbstractC058503g.A00(3014262);
                                                    sQLiteDatabase.execSQL(strA028);
                                                    AbstractC058503g.A00(1020842082);
                                                    String strA029 = AbstractC877546r.A02(ImmutableList.m414of((Object) c275219wA01142, (Object) A01("option_index", "INTEGER"), (Object) A01("option_text", "TEXT"), (Object) A01("vote_count", "INTEGER")), ImmutableList.m411of((Object) new C112875Qx(ImmutableList.m411of((Object) c275219wA01142), ImmutableList.m411of((Object) c275219wA01142), "montage_message_poll", "ON DELETE CASCADE")), "montage_message_poll_options", "CREATE TABLE");
                                                    AbstractC058503g.A00(-1550531418);
                                                    sQLiteDatabase.execSQL(strA029);
                                                    i3 = -2090154965;
                                                } else if (i6 == 272) {
                                                    AbstractC058503g.A00(-778434037);
                                                    sQLiteDatabase.execSQL("ALTER TABLE threads_metadata ADD COLUMN room_associated_group_can_viewer_create_chats INTEGER");
                                                    AbstractC058503g.A00(-473936302);
                                                    AbstractC058503g.A00(-601137504);
                                                    sQLiteDatabase.execSQL("ALTER TABLE threads_metadata ADD COLUMN room_associated_group_rooms_count INTEGER");
                                                    i3 = 186251780;
                                                } else if (i6 == 273) {
                                                    AbstractC058503g.A00(648655528);
                                                    sQLiteDatabase.execSQL("ALTER TABLE montage_message_poll ADD COLUMN viewer_vote_index INTEGER");
                                                    i3 = -1372504043;
                                                } else if (i6 == 274) {
                                                    AbstractC058503g.A00(-181392351);
                                                    sQLiteDatabase.execSQL("ALTER TABLE thread_users ADD COLUMN is_viewer_managing_parent INTEGER DEFAULT 0");
                                                    i3 = -1370838784;
                                                } else if (i6 == 275) {
                                                    AbstractC058503g.A00(-1910609922);
                                                    sQLiteDatabase.execSQL("ALTER TABLE thread_users ADD COLUMN is_page_callable INTEGER");
                                                    i3 = 1082640851;
                                                } else if (i6 == 276) {
                                                    AbstractC058503g.A00(-2069817830);
                                                    sQLiteDatabase.execSQL("ALTER TABLE messages ADD COLUMN montage_branded_camera_share_attribution TEXT");
                                                    i3 = 1136165275;
                                                } else if (i6 == 277) {
                                                    AbstractC058503g.A00(1842427651);
                                                    sQLiteDatabase.execSQL("ALTER TABLE messages ADD COLUMN message_replied_to_data TEXT");
                                                    i3 = -1247055855;
                                                } else if (i6 == 278) {
                                                    AbstractC058503g.A00(-2070524455);
                                                    sQLiteDatabase.execSQL("ALTER TABLE messages ADD COLUMN copy_message_id TEXT");
                                                    i3 = -1157611604;
                                                } else if (i6 == 279) {
                                                    C275219w c275219wA01144 = A01(TraceFieldType.MsgId, "TEXT");
                                                    String strA0210 = AbstractC877546r.A02(ImmutableList.m413of((Object) c275219wA01144, (Object) A01("overlay_type", "TEXT"), (Object) A01("overlay_data", "TEXT")), ImmutableList.m411of((Object) new C112875Qx(ImmutableList.m411of((Object) c275219wA01144), ImmutableList.m411of((Object) c275219wA01144), "messages", "ON DELETE CASCADE")), "montage_message_interactive_overlays", "CREATE TABLE");
                                                    AbstractC058503g.A00(-1452194130);
                                                    sQLiteDatabase.execSQL(strA0210);
                                                    i3 = 313848844;
                                                } else if (i6 == 280) {
                                                    AbstractC058503g.A00(1640705317);
                                                    sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN video_chat_link TEXT");
                                                    i3 = 1606216023;
                                                } else if (i6 == 281) {
                                                    AbstractC058503g.A00(-159074008);
                                                    sQLiteDatabase.execSQL("ALTER TABLE messages ADD COLUMN montage_attribution TEXT");
                                                    i3 = 1376420700;
                                                } else if (i6 == 282) {
                                                    AbstractC058503g.A00(-1033813586);
                                                    sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN theme_id LONG DEFAULT -1");
                                                    AbstractC058503g.A00(389474640);
                                                    AbstractC058503g.A00(-763974466);
                                                    sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN theme_fallback_color INTEGER DEFAULT 0");
                                                    AbstractC058503g.A00(2057377313);
                                                    AbstractC058503g.A00(-732120720);
                                                    sQLiteDatabase.execSQL("UPDATE threads SET theme_fallback_color = me_bubble_color");
                                                    AbstractC058503g.A00(1044834942);
                                                    AbstractC058503g.A00(913278816);
                                                    sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN theme_gradient_colors TEXT");
                                                    AbstractC058503g.A00(1280923949);
                                                    AbstractC058503g.A00(-1705613834);
                                                    sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN theme_accessibility_label TEXT");
                                                    i3 = -1933162320;
                                                } else if (i6 == 283) {
                                                    AbstractC058503g.A00(347957017);
                                                    sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN is_thread_pinned INTEGER DEFAULT 0");
                                                    i3 = -1752729643;
                                                } else if (i6 == 284) {
                                                    AbstractC058503g.A00(-908245118);
                                                    sQLiteDatabase.execSQL("ALTER TABLE thread_users ADD COLUMN inbox_profile_pic_uri TEXT");
                                                    AbstractC058503g.A00(-610580789);
                                                    AbstractC058503g.A00(666445895);
                                                    sQLiteDatabase.execSQL("ALTER TABLE thread_users ADD COLUMN inbox_profile_pic_file_path TEXT");
                                                    i3 = 1470971220;
                                                } else if (i6 == 285) {
                                                    AbstractC058503g.A00(-1781483601);
                                                    sQLiteDatabase.execSQL("ALTER TABLE thread_users ADD COLUMN work_info TEXT");
                                                    i3 = -303808917;
                                                } else if (i6 == 286) {
                                                    AbstractC058503g.A00(400753905);
                                                    sQLiteDatabase.execSQL("ALTER TABLE messages ADD COLUMN admin_text_gradient_colors TEXT");
                                                    i3 = -931684658;
                                                } else if (i6 == 287) {
                                                    AbstractC058503g.A00(941988566);
                                                    sQLiteDatabase.execSQL("ALTER TABLE event_reminders ADD COLUMN event_reminder_end_time INTEGER DEFAULT 0");
                                                    i3 = 1853518205;
                                                } else if (i6 == 288) {
                                                    AbstractC058503g.A00(1594494923);
                                                    sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN thread_pin_timestamp INTEGER DEFAULT 0");
                                                    i3 = 902615447;
                                                } else if (i6 == 289) {
                                                    AbstractC058503g.A00(-2102964861);
                                                    sQLiteDatabase.execSQL("ALTER TABLE messages ADD COLUMN montage_metadata TEXT");
                                                    i3 = -1617970863;
                                                } else if (i6 == 290) {
                                                    AbstractC058503g.A00(555054978);
                                                    sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN bonfire_user_id TEXT");
                                                    i3 = 2081277651;
                                                } else if (i6 == 291) {
                                                    AbstractC058503g.A00(218063945);
                                                    sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN room_associated_group_type TEXT");
                                                    i3 = -818794644;
                                                } else if (i6 == 292) {
                                                    AbstractC058503g.A00(296392001);
                                                    sQLiteDatabase.execSQL("ALTER TABLE thread_participants ADD COLUMN admin_type INTEGER DEFAULT -1");
                                                    i5 = -450322472;
                                                } else if (i6 == 293) {
                                                    AbstractC058503g.A00(442584710);
                                                    sQLiteDatabase.execSQL("ALTER TABLE messages ADD COLUMN work_bot_should_show_get_started_cta INTEGER");
                                                    i3 = 1852433798;
                                                } else if (i6 == 294) {
                                                    AbstractC058503g.A00(-1279355676);
                                                    sQLiteDatabase.execSQL("ALTER TABLE messages ADD COLUMN translations TEXT");
                                                    i3 = 610198048;
                                                } else if (i6 == 295) {
                                                    AbstractC058503g.A00(991330379);
                                                    sQLiteDatabase.execSQL("ALTER TABLE threads ADD COLUMN animated_thread_activity_banner TEXT");
                                                    i3 = -402055253;
                                                } else if (i6 == 296) {
                                                    C275219w c275219wA01145 = A01("thread_key", "TEXT");
                                                    C275219w c275219wA01146 = A01("legacy_thread_id", "TEXT");
                                                    C275219w c275219wA01147 = A01("sequence_id", "INTEGER");
                                                    C275219w c275219wA01148 = A01("name", "TEXT");
                                                    C275219w c275219wA01149 = A01("senders", "TEXT");
                                                    C275219w c275219wA01150 = A01("snippet", "TEXT");
                                                    C275219w c275219wA01151 = A01("snippet_sender", "TEXT");
                                                    C275219w c275219wA01152 = A01("admin_snippet", "TEXT");
                                                    C275219w c275219wA01153 = A01("timestamp_ms", "INTEGER");
                                                    C275219w c275219wA01154 = A01("last_read_timestamp_ms", "INTEGER");
                                                    C275219w c275219wA01155 = A01("approx_total_message_count", "INTEGER");
                                                    C275219w c275219wA01156 = A01("unread_message_count", "INTEGER");
                                                    C275219w[] c275219wArr12 = new C275219w[71];
                                                    System.arraycopy(new C275219w[]{A01("last_fetch_time_ms", "INTEGER"), A01("pic_hash", "TEXT"), A01("pic", "TEXT"), A01("can_reply_to", "INTEGER"), A01("cannot_reply_reason", "TEXT"), A01("last_message_admin_text_type", "TEXT"), A01("mute_until", "INTEGER"), A01("is_subscribed", "INTEGER"), A01("folder", "TEXT"), A01("draft", "TEXT"), A01("missed_call_status", "INTEGER"), A01("me_bubble_color", "INTEGER"), A01("other_bubble_color", "INTEGER"), A01("wallpaper_color", "INTEGER"), A01("initial_fetch_complete", "INTEGER"), A01("custom_like_emoji", "TEXT"), A01("outgoing_message_lifetime", "INTEGER"), A01("custom_nicknames", "TEXT"), A01("invite_uri", "TEXT"), A01("last_message_id_if_sponsored", "TEXT"), A00(), A01("is_joinable", "INTEGER DEFAULT 0"), A01("requires_approval", "INTEGER DEFAULT 0"), A01("rtc_call_info", "TEXT"), A01("last_message_commerce_message_type", "TEXT"), A01("is_thread_queue_enabled", "INTEGER"), A01("group_description", "TEXT")}, 0, c275219wArr12, 0, 27);
                                                    System.arraycopy(new C275219w[]{A01("media_preview", "TEXT"), A01("booking_requests", "TEXT"), A01("last_call_ms", "INTEGER"), A01("is_discoverable", "INTEGER"), A01("last_sponsored_message_call_to_action", "TEXT"), A01("montage_thread_key", "TEXT"), A01("room_privacy_mode", "INTEGER"), A01("room_associated_fb_group_id", "INTEGER"), A01("room_associated_fb_group_name", "TEXT"), A01("room_associated_photo_uri", "TEXT"), A01("approval_toggleable", "INTEGER"), A01("video_room_mode", "INTEGER"), A01("marketplace_data", "TEXT"), A01("room_creation_time", "INTEGER"), A01("group_thread_category", "TEXT"), A01("are_admins_supported", "INTEGER DEFAULT 0"), A01("group_thread_add_mode", "TEXT"), A01("group_thread_offline_threading_id", "INTEGER"), A01("had_messenger_call", "INTEGER DEFAULT 0"), A01("personal_group_invite_link", "TEXT"), A01("optimistic_group_state", "INTEGER DEFAULT 0"), A01("ad_context_data", "TEXT"), A01("use_existing_group", "INTEGER"), A01("thread_associated_object_type", "TEXT"), A01("last_aloha_call_conference_id", "TEXT"), A01("thread_streak_data", "TEXT"), A01("page_comm_item_data", "TEXT")}, 0, c275219wArr12, 27, 27);
                                                    System.arraycopy(new C275219w[]{A01("games_push_notification_settings", "TEXT"), A01("can_participants_claim_admin", "INTEGER DEFAULT 0"), A01("group_approval_mode", "INTEGER DEFAULT 0"), A01("unopened_montage_directs", "TEXT"), A01("synced_fb_group_id", "INTEGER"), A01("synced_fb_group_status", "TEXT"), A01("has_work_multi_company_associated_group", "INTEGER"), A01("synced_fb_group_is_work_multi_company_group", "INTEGER DEFAULT 0"), A01("video_chat_link", "TEXT"), A01("theme_id", "LONG DEFAULT -1"), A01("theme_fallback_color", "INTEGER DEFAULT 0"), A01("theme_gradient_colors", "TEXT"), A01("theme_accessibility_label", "TEXT"), A01("is_thread_pinned", "INTEGER DEFAULT 0"), A01("thread_pin_timestamp", "INTEGER DEFAULT 0"), A01("bonfire_user_id", "TEXT"), A01("animated_thread_activity_banner", "TEXT")}, 0, c275219wArr12, 54, 17);
                                                    A03(sQLiteDatabase, ImmutableList.m422of(c275219wA01145, c275219wA01146, c275219wA01147, c275219wA01148, c275219wA01149, c275219wA01150, c275219wA01151, c275219wA01152, c275219wA01153, c275219wA01154, c275219wA01155, c275219wA01156, c275219wArr12), c275219wA01145);
                                                    AbstractC058503g.A00(733075704);
                                                    sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS threads_legacy_thread_id_index ON threads(legacy_thread_id)");
                                                    AbstractC058503g.A00(-937768233);
                                                    AbstractC058503g.A00(-1849340872);
                                                    sQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS threads_montage_thread_key_index ON threads(montage_thread_key)");
                                                    i3 = 2113435174;
                                                } else if (i6 == 297) {
                                                    AbstractC058503g.A00(-1495296591);
                                                    sQLiteDatabase.execSQL("ALTER TABLE event_reminders ADD COLUMN event_reminder_guest_rsvps TEXT");
                                                    AbstractC058503g.A00(1684562384);
                                                    Cursor cursorRawQuery = null;
                                                    try {
                                                        AbstractC058503g.A01(sQLiteDatabase, -462459246);
                                                        cursorRawQuery = sQLiteDatabase.rawQuery("SELECT event_reminder_key, user_key, member_guest_status FROM event_reminder_members", null);
                                                        HashMap mapA0w = AnonymousClass001.A0w();
                                                        while (cursorRawQuery.moveToNext()) {
                                                            String string = cursorRawQuery.getString(0);
                                                            String string2 = cursorRawQuery.getString(1);
                                                            if (string != null && string2 != null) {
                                                                Map mapA0w2 = mapA0w.containsKey(string) ? (Map) mapA0w.get(string) : AnonymousClass001.A0w();
                                                                if (!mapA0w2.containsKey(string2)) {
                                                                    mapA0w2.put(string2, cursorRawQuery.getString(2));
                                                                    mapA0w.put(string, mapA0w2);
                                                                }
                                                            }
                                                        }
                                                        Iterator it2 = mapA0w.keySet().iterator();
                                                        while (it2.hasNext()) {
                                                            String strA0h = AnonymousClass001.A0h(it2);
                                                            String strA08 = new Gson().A08((Map) mapA0w.get(strA0h));
                                                            ContentValues contentValues3 = new ContentValues();
                                                            contentValues3.put("event_reminder_guest_rsvps", strA08);
                                                            C38171l0 c38171l0 = new C38171l0("event_reminder_key", strA0h);
                                                            sQLiteDatabase.update("event_reminders", contentValues3, c38171l0.A01(), c38171l0.A02());
                                                        }
                                                        sQLiteDatabase.setTransactionSuccessful();
                                                        cursorRawQuery.close();
                                                        i4 = -923603061;
                                                    } catch (Throwable th2) {
                                                        if (cursorRawQuery != null) {
                                                            cursorRawQuery.close();
                                                        }
                                                        AbstractC058503g.A03(sQLiteDatabase, 671871536);
                                                        throw th2;
                                                    }
                                                } else if (i6 == 298) {
                                                    String strA0Z31 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "event_reminder_members");
                                                    AbstractC058503g.A00(-1194213362);
                                                    sQLiteDatabase.execSQL(strA0Z31);
                                                    i3 = -2146775804;
                                                } else {
                                                    C90644Kw.A03(sQLiteDatabase, "sqliteproc_metadata", InterfaceC101174nv.A00, InterfaceC101174nv.A01);
                                                    C90644Kw.A03(sQLiteDatabase, "sqliteproc_schema", InterfaceC101204ny.A00, InterfaceC101204ny.A01);
                                                    C4WB c4wb = new C4WB();
                                                    int i9 = 0;
                                                    do {
                                                        String str3 = c4wb.BHi()[i9].A01;
                                                        C101184nw[] c101184nwArrAf9 = c4wb.Af9(i9);
                                                        C101194nx[] c101194nxArrAsv = c4wb.Asv(i9);
                                                        Cursor cursorRawQuery2 = sQLiteDatabase.rawQuery(AbstractC10760Rg.A0Z(AnonymousClass000.A00(185), str3), null);
                                                        try {
                                                            String strJoin3 = TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, cursorRawQuery2.getColumnNames());
                                                            cursorRawQuery2.close();
                                                            if (strJoin3 != null) {
                                                                String strA0Z32 = AbstractC10760Rg.A0Z(str3, "_temp");
                                                                C90644Kw.A03(sQLiteDatabase, strA0Z32, c101184nwArrAf9, c101194nxArrAsv);
                                                                String strLocaleSafe5 = StringFormatUtil.formatStrLocaleSafe("INSERT OR IGNORE INTO %s (%s) SELECT %s FROM %s", strA0Z32, strJoin3, strJoin3, str3);
                                                                AbstractC058503g.A00(580801109);
                                                                sQLiteDatabase.execSQL(strLocaleSafe5);
                                                                AbstractC058503g.A00(1895683170);
                                                                String strLocaleSafe6 = StringFormatUtil.formatStrLocaleSafe("DROP TABLE IF EXISTS %s", str3);
                                                                AbstractC058503g.A00(-736564127);
                                                                sQLiteDatabase.execSQL(strLocaleSafe6);
                                                                AbstractC058503g.A00(1841907823);
                                                                C90644Kw.A03(sQLiteDatabase, str3, c101184nwArrAf9, c101194nxArrAsv);
                                                                String strLocaleSafe7 = StringFormatUtil.formatStrLocaleSafe("INSERT OR IGNORE INTO %s (%s) SELECT %s FROM %s", str3, strJoin3, strJoin3, strA0Z32);
                                                                AbstractC058503g.A00(1316257371);
                                                                sQLiteDatabase.execSQL(strLocaleSafe7);
                                                                AbstractC058503g.A00(71701821);
                                                                String strLocaleSafe8 = StringFormatUtil.formatStrLocaleSafe("DROP TABLE IF EXISTS %s", strA0Z32);
                                                                AbstractC058503g.A00(-1739476836);
                                                                sQLiteDatabase.execSQL(strLocaleSafe8);
                                                                AbstractC058503g.A00(-1708156759);
                                                            }
                                                            i9++;
                                                        } catch (Throwable th3) {
                                                            if (cursorRawQuery2 == null) {
                                                                throw th3;
                                                            }
                                                            try {
                                                                cursorRawQuery2.close();
                                                                throw th3;
                                                            } catch (Throwable th4) {
                                                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                                                                throw th3;
                                                            }
                                                        }
                                                    } while (i9 < 19);
                                                    C4WB c4wb2 = new C4WB();
                                                    sQLiteDatabase.delete("sqliteproc_schema", null, null);
                                                    sQLiteDatabase.delete("sqliteproc_metadata", null, null);
                                                    int i10 = 0;
                                                    while (true) {
                                                        c4wb2.BHi();
                                                        if (i10 >= 19) {
                                                            break;
                                                        }
                                                        C101214nz c101214nz = c4wb2.BHi()[i10];
                                                        C4I2.A03(sQLiteDatabase, c101214nz.A01, c4wb2.Af9(i10));
                                                        C4I2.A02(sQLiteDatabase, c101214nz.A01, ((C47Y) c101214nz).A00, c101214nz.A00);
                                                        i10++;
                                                    }
                                                    c4wb2.Aih();
                                                    C4I2.A02(sQLiteDatabase, "__database__", "9ff464f5f34d69692fd58bfc5ce406c0f46a6d74-93ce81ce28eee8c1093d8c7c354d289e961e0a3d-1bcd6e9eb62fa38b51ac5dcdbe02508f74a80905-4bd15e32e3591c2cd65213c0bbf674799bd74553-74258ec0806a0f06ce08da84db4bea147aef32c6-66437661a5b6b13d1312072364abac71d2b88aa4-335d12e42bc56ef4e6dbbbf91833b3ad0efd393d-efc9b2c77e1a69ac9c25cdf0366374674c09e316-4549b13a33bacd9d5b68d6524b322bef39abf61e-b784809f5ba6efe7074768912c7aa9f1ca33e9dd-e4dcdfa8c294779f7d8ba2d3d1df563fc3d853e4-eb2facd304027b174a690bd03089f5e5a3834b72-c282eb5c1f138b982184c8490afae07908ee3120-7fb935bec2f57c04195fcf07f13bc8c5a3bfc70e-bfca8c2dd6016bb448482485c59db360678022f4-80b77938b727e4a963cb365fc7e5a757aacc5141-3601d7152a6b75e6c333dac94e62b13fec752bc5-9f86e768b309462c3e7b0cacd44256bf656e3953-59db128999f5c4193df5f5ca9cef6f031093e417-", null);
                                                }
                                            }
                                            AbstractC058503g.A03(sQLiteDatabase, i4);
                                        }
                                    }
                                }
                                i7 = i8;
                            }
                            AbstractC058503g.A00(i5);
                        }
                        AbstractC877546r.A06(sQLiteDatabase, immutableListM422of, ImmutableList.m411of((Object) c36701iC), str);
                        i7 = i8;
                    }
                    sQLiteDatabase.updateWithOnConflict("threads", AbstractC76803hP.A02(), "thread_key LIKE ?", new String[]{"GROUP:%"}, 5);
                    i7 = i8;
                }
                AbstractC058503g.A00(i3);
                i7 = i8;
            }
            i6 = i7;
        }
        A02(sQLiteDatabase, this, false);
    }
}
