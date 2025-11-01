package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.7E4 */
/* loaded from: classes4.dex */
public final class C7E4 extends AbstractC34183GBg {
    public static final C101654oh A02;
    public static final ImmutableMap A03;
    public static final ImmutableMap A04;
    public static final String A05;
    public static final String A06;
    public InterfaceC17960lN A00;
    public C0M4 A01;

    static {
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        builder.put("latest_montage_preview_message_id", TraceFieldType.MsgId);
        builder.put("latest_montage_preview_attachments", "attachments");
        builder.put("latest_montage_preview_pending_send_attachment", "pending_send_media_attachment");
        builder.put("latest_montage_preview_sticker_id", "sticker_id");
        builder.put("latest_montage_preview_text", "text");
        builder.put("latest_montage_message_timestamp_ms", "timestamp_ms");
        builder.put("latest_montage_message_sender", "sender");
        builder.put("latest_montage_preview_message_type", TraceFieldType.MsgType);
        ImmutableMap immutableMapBuild = builder.build();
        A04 = immutableMapBuild;
        ImmutableMap.Builder builder2 = new ImmutableMap.Builder(4);
        builder2.put("inbox_to_montage_preview_message_id", TraceFieldType.MsgId);
        builder2.put("inbox_to_montage_preview_attachments", "attachments");
        builder2.put("inbox_to_montage_preview_sticker_id", "sticker_id");
        builder2.put("inbox_to_montage_preview_text", "text");
        builder2.put("inbox_to_montage_latest_message_timestamp_ms", "timestamp_ms");
        builder2.put("inbox_to_montage_sender", "sender");
        ImmutableMap immutableMapBuild2 = builder2.build();
        A03 = immutableMapBuild2;
        C101634of c101634of = new C101634of();
        c101634of.A00("_id", "threads", "_id");
        c101634of.A00("thread_key", "threads", "thread_key");
        c101634of.A00("legacy_thread_id", "threads", "legacy_thread_id");
        c101634of.A00("sequence_id", "threads", "sequence_id");
        c101634of.A00("name", "threads", "name");
        c101634of.A00("senders", "threads", "senders");
        c101634of.A00("snippet", "threads", "snippet");
        c101634of.A00("snippet_sender", "threads", "snippet_sender");
        c101634of.A00("admin_snippet", "threads", "admin_snippet");
        c101634of.A00("timestamp_ms", "threads", "timestamp_ms");
        c101634of.A00("last_read_timestamp_ms", "threads", "last_read_timestamp_ms");
        c101634of.A00("approx_total_message_count", "threads", "approx_total_message_count");
        c101634of.A00("unread_message_count", "threads", "unread_message_count");
        c101634of.A00("pic_hash", "threads", "pic_hash");
        c101634of.A00("can_reply_to", "threads", "can_reply_to");
        c101634of.A00("cannot_reply_reason", "threads", "cannot_reply_reason");
        c101634of.A00("last_message_admin_text_type", "threads", "last_message_admin_text_type");
        c101634of.A00("job_application_time", "threads", "job_application_time");
        c101634of.A00("pic", "threads", "pic");
        c101634of.A00("is_subscribed", "threads", "is_subscribed");
        c101634of.A00("folder", "threads", "folder");
        c101634of.A00("draft", "threads", "draft");
        c101634of.A00("last_fetch_time_ms", "threads", "last_fetch_time_ms");
        c101634of.A00("missed_call_status", "threads", "missed_call_status");
        c101634of.A00("mute_until", "threads", "mute_until");
        c101634of.A00("mute_calls_until", "threads", "mute_calls_until");
        c101634of.A00("timestamp_in_folder_ms", "folders", "timestamp_ms");
        c101634of.A00("timestamp_in_virtual_folder_ms", "virtual_folders", "timestamp_ms");
        c101634of.A00("group_chat_rank", "threads", "group_chat_rank");
        c101634of.A00("initial_fetch_complete", "threads", "initial_fetch_complete");
        c101634of.A00("custom_like_emoji", "threads", "custom_like_emoji");
        c101634of.A00("custom_like_avatar_sticker_ikid", "threads", "custom_like_avatar_sticker_ikid");
        c101634of.A00("outgoing_message_lifetime", "threads", "outgoing_message_lifetime");
        c101634of.A00("custom_nicknames", "threads", "custom_nicknames");
        c101634of.A00("invite_uri", "threads", "invite_uri");
        c101634of.A00("last_message_id_if_sponsored", "threads", "last_message_id_if_sponsored");
        c101634of.A00("is_joinable", "threads", "is_joinable");
        c101634of.A00("requires_approval", "threads", "requires_approval");
        c101634of.A00("rtc_call_info", "threads", "rtc_call_info");
        c101634of.A00("rtc_room_info", "threads", "rtc_room_info");
        c101634of.A00("last_message_commerce_message_type", "threads", "last_message_commerce_message_type");
        c101634of.A00("is_thread_queue_enabled", "threads", "is_thread_queue_enabled");
        c101634of.A00("group_description", "threads", "group_description");
        c101634of.A00("media_preview", "threads", "media_preview");
        c101634of.A00("booking_requests", "threads", "booking_requests");
        c101634of.A00("last_call_ms", "threads", "last_call_ms");
        c101634of.A00("is_discoverable", "threads", "is_discoverable");
        c101634of.A00("last_sponsored_message_call_to_action", "threads", "last_sponsored_message_call_to_action");
        c101634of.A00("montage_thread_key", "threads", "montage_thread_key");
        c101634of.A00("inbox_to_montage_thread_read_watermark_timestamp_ms", "inbox_to_montage_threads", "last_read_timestamp_ms");
        c101634of.A00("room_privacy_mode", "threads", "room_privacy_mode");
        c101634of.A00("room_associated_fb_group_id", "threads", "room_associated_fb_group_id");
        c101634of.A00("room_associated_fb_group_name", "threads", "room_associated_fb_group_name");
        c101634of.A00("room_associated_photo_uri", "threads", "room_associated_photo_uri");
        c101634of.A00("group_associated_fb_group_visibility", "threads", "group_associated_fb_group_visibility");
        c101634of.A00("has_work_multi_company_associated_group", "threads", "has_work_multi_company_associated_group");
        c101634of.A00("approval_toggleable", "threads", "approval_toggleable");
        c101634of.A00("video_room_mode", "threads", "video_room_mode");
        c101634of.A00("marketplace_data", "threads", "marketplace_data");
        c101634of.A00("new_friend_bump_data", "threads", "new_friend_bump_data");
        c101634of.A00("room_creation_time", "threads", "room_creation_time");
        c101634of.A00("group_thread_category", "threads", "group_thread_category");
        c101634of.A00("are_admins_supported", "threads", "are_admins_supported");
        c101634of.A00("group_thread_add_mode", "threads", "group_thread_add_mode");
        c101634of.A00("group_thread_offline_threading_id", "threads", "group_thread_offline_threading_id");
        c101634of.A00("personal_group_invite_link", "threads", "personal_group_invite_link");
        c101634of.A00("optimistic_group_state", "threads", "optimistic_group_state");
        c101634of.A00("ad_context_data", "threads", "ad_context_data");
        c101634of.A00("use_existing_group", "threads", "use_existing_group");
        c101634of.A00("thread_associated_object_type", "threads", "thread_associated_object_type");
        c101634of.A00("thread_streak_data", "threads", "thread_streak_data");
        c101634of.A00("games_push_notification_settings", "threads", "games_push_notification_settings");
        c101634of.A00("can_participants_claim_admin", "threads", "can_participants_claim_admin");
        c101634of.A00("group_approval_mode", "threads", "group_approval_mode");
        c101634of.A00("synced_fb_group_id", "threads", "synced_fb_group_id");
        c101634of.A00("synced_fb_group_status", "threads", "synced_fb_group_status");
        c101634of.A00("synced_fb_group_is_work_multi_company_group", "threads", "synced_fb_group_is_work_multi_company_group");
        c101634of.A00("theme_id", "threads", "theme_id");
        c101634of.A00("theme_fallback_color", "threads", "theme_fallback_color");
        c101634of.A00("theme_gradient_colors", "threads", "theme_gradient_colors");
        c101634of.A00("theme_accessibility_label", "threads", "theme_accessibility_label");
        c101634of.A00("is_fuss_red_page", "threads", "is_fuss_red_page");
        c101634of.A00("is_disappearing_mode", "threads", "is_disappearing_mode");
        c101634of.A00("proactive_warning_dismiss_time", "threads", "proactive_warning_dismiss_time");
        c101634of.A00("vanish_mode_selected_mode", "threads", "vanish_mode_selected_mode");
        c101634of.A00("is_thread_pinned", "threads", "is_thread_pinned");
        c101634of.A00("thread_pin_timestamp", "threads", "thread_pin_timestamp");
        c101634of.A00("animated_thread_activity_banner", "threads", "animated_thread_activity_banner");
        c101634of.A00("last_message_breadcrumb_type", "threads", "last_message_breadcrumb_type");
        c101634of.A00("last_message_breadcrumb_cta", "threads", "last_message_breadcrumb_cta");
        c101634of.A00("thread_connectivity_data", "threads", "thread_connectivity_data");
        c101634of.A00("unsendability_status", "threads", "unsendability_status");
        c101634of.A00("work_sync_group_data", "threads", "work_sync_group_data");
        c101634of.A00("group_thread_subtype", "threads", "group_thread_subtype");
        c101634of.A00("is_page_follow_up", "threads", "is_page_follow_up");
        c101634of.A00("last_message_id", "threads", "last_message_id");
        c101634of.A00("ads_qp_update_data", "threads", "ads_qp_update_data");
        c101634of.A00("last_message_timestamp_ms", "threads", "last_message_timestamp_ms");
        c101634of.A00("related_page_thread_data", "threads", "related_page_thread_data");
        c101634of.A00("has_non_admin_message", "threads", "has_non_admin_message");
        c101634of.A00("ad_client_token", "threads", "ad_client_token");
        c101634of.A00("message_suggestion", "threads", "message_suggestion");
        c101634of.A00("unbounded_unsend_limit_sec", "threads", "unbounded_unsend_limit_sec");
        c101634of.A00("vanishing_mode_paired_timestamp_ms", "threads", "vanishing_mode_paired_timestamp_ms");
        c101634of.A00("is_ignored_by_viewer", "threads", "is_ignored_by_viewer");
        c101634of.A00("reported_timestamp_ms", "threads", "reported_timestamp_ms");
        c101634of.A00("reviewed_timestamp_ms", "threads", "reviewed_timestamp_ms");
        c101634of.A00("policy_violation_content_visibility_value", "threads", "policy_violation_content_visibility_value");
        c101634of.A00("is_viewer_allowed_to_add_members", "threads", "is_viewer_allowed_to_add_members");
        c101634of.A00("should_open_disappearing_mode", "threads", "should_open_disappearing_mode");
        c101634of.A00("disappearing_thread_key", "threads", "disappearing_thread_key");
        c101634of.A00("last_seen_super_react_timestamp_sec", "threads", "last_seen_super_react_timestamp_sec");
        c101634of.A00("magic_words", "threads", "magic_words");
        c101634of.A00("pinned_message_id", "threads", "pinned_message_id");
        c101634of.A00("pinned_message_snippet", "threads", "pinned_message_snippet");
        c101634of.A00("parent_thread_key", "threads", "parent_thread_key");
        c101634of.A00("last_missed_call_timestamp_ms", "threads", "last_missed_call_timestamp_ms");
        c101634of.A00("is_last_missed_call_video", "threads", "is_last_missed_call_video");
        c101634of.A00("last_snippet_update_timestamp_ms", "threads", "last_snippet_update_timestamp_ms");
        c101634of.A00("is_xac_thread", "threads", "is_xac_thread");
        c101634of.A00("last_missed_call_participant_ids", "threads", "last_missed_call_participant_ids");
        c101634of.A00("is_all_unread_message_missed_call_xma", "threads", "is_all_unread_message_missed_call_xma");
        c101634of.A00("theme_payload_data", "threads", "theme_payload_data");
        c101634of.A00("thread_takedown_state", "threads", "thread_takedown_state");
        c101634of.A00("community_chat_flags", "threads", "community_chat_flags");
        c101634of.A00("community_chat_direct_invite_permission", "threads", "community_chat_direct_invite_permission");
        c101634of.A00("is_viewer_thread_creator", "threads", "is_viewer_thread_creator");
        c101634of.A00("professional_metadata", "threads", "professional_metadata");
        c101634of.A00("smcta_post_id", "threads", "smcta_post_id");
        c101634of.A00("is_ai_agent_active", "threads", "is_ai_agent_active");
        Iterator<E> it = immutableMapBuild.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            c101634of.A00(AnonymousClass001.A0j(entryA13), "montage_latest_messages", AnonymousClass001.A0i(entryA13));
        }
        Iterator<E> it2 = immutableMapBuild2.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(it2);
            c101634of.A00(AnonymousClass001.A0j(entryA132), "inbox_to_montage_messages", AnonymousClass001.A0i(entryA132));
        }
        A02 = new C101654oh(c101634of.A00.build());
        ImmutableCollection immutableCollectionValues = immutableMapBuild.values();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        C4GG it3 = immutableCollectionValues.iterator();
        while (it3.hasNext()) {
            sbA0k.append(AnonymousClass001.A0h(it3));
            if (it3.hasNext()) {
                sbA0k.append(',');
            }
        }
        A06 = sbA0k.toString();
        ImmutableCollection immutableCollectionValues2 = immutableMapBuild2.values();
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        C4GG it4 = immutableCollectionValues2.iterator();
        while (it4.hasNext()) {
            sbA0k2.append(AnonymousClass001.A0h(it4));
            if (it4.hasNext()) {
                sbA0k2.append(',');
            }
        }
        A05 = sbA0k2.toString();
    }

    public static final C7E4 A00(Object obj) {
        C7E4 c7e4 = new C7E4();
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        c7e4.A01 = AbstractC93734aB.A0L((AnonymousClass473) obj, 32933);
        c7e4.A00 = interfaceC17960lN;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7e4;
    }

    private String A01(String str, String str2, String[] strArr) {
        StringBuilder sbA0k;
        String str3;
        String strA0x;
        String str4 = str2;
        String str5 = str;
        C1F6 c1f6 = new C1F6();
        if (strArr != null) {
            c1f6.A09(strArr);
        }
        if (str == null) {
            str5 = "";
        }
        if (str2 == null) {
            str4 = "";
        }
        ImmutableMap immutableMap = A02.A00;
        C4GG it = immutableMap.keySet().iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (str5.contains(strA0h) || str4.contains(strA0h)) {
                c1f6.A08(strA0h);
            }
        }
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        StringBuilder sbA0k3 = AnonymousClass001.A0k();
        sbA0k2.append("t._ROWID_ AS _id");
        sbA0k3.append("threads AS t");
        C4GG it2 = c1f6.build().iterator();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (it2.hasNext()) {
            String strA0h2 = AnonymousClass001.A0h(it2);
            if (!"_id".equals(strA0h2)) {
                C101644og c101644og = (C101644og) immutableMap.get(strA0h2);
                if (c101644og == null) {
                    throw AbstractC10760Rg.A04("Unknown field: ", strA0h2);
                }
                String str6 = c101644og.A02;
                if ("threads".equals(str6)) {
                    sbA0k = AnonymousClass001.A0k();
                    str3 = ", t.";
                } else if ("folders".equals(str6)) {
                    if (!z) {
                        sbA0k3.append(" INNER JOIN folders AS f ON t.thread_key = f.thread_key");
                        z = true;
                    }
                    sbA0k = AnonymousClass001.A0k();
                    str3 = ", f.";
                } else if ("virtual_folders".equals(str6)) {
                    if (!z2) {
                        sbA0k3.append(" INNER JOIN virtual_folders AS vf ON t.thread_key = vf.thread_key AND vf.virtual_folder = ?");
                        z2 = true;
                    }
                    sbA0k = AnonymousClass001.A0k();
                    str3 = ", vf.";
                } else if (AbstractC76793hO.A00(503).equals(str6)) {
                    if (!z3) {
                        sbA0k3.append(" INNER JOIN group_conversations AS g ON t.thread_key = g.thread_key");
                        z3 = true;
                    }
                    sbA0k = AnonymousClass001.A0k();
                    str3 = ", g.";
                } else {
                    boolean zEquals = "inbox_to_montage_messages".equals(str6);
                    if (zEquals || "inbox_to_montage_threads".equals(str6)) {
                        if (!z4) {
                            sbA0k3.append(" LEFT JOIN ");
                            sbA0k3.append("threads");
                            sbA0k3.append(" AS mt ON mt.thread_key = t.");
                            sbA0k3.append("montage_thread_key");
                            StringBuilder sbA0k4 = AnonymousClass001.A0k();
                            sbA0k4.append(" AND mt.folder='");
                            sbA0k4.append(EnumC28011By.A0Q);
                            sbA0k4.append("'");
                            AnonymousClass001.A1H(sbA0k3, sbA0k4);
                            sbA0k3.append(" LEFT JOIN");
                            sbA0k3.append(" (SELECT ");
                            AnonymousClass001.A1F(A05, ",thread_key, max(timestamp_ms) FROM ", "messages", sbA0k3);
                            sbA0k3.append(" WHERE msg_type=");
                            sbA0k3.append(C2A9.A0N.dbKeyValue);
                            sbA0k3.append(" AND timestamp_ms > ");
                            sbA0k3.append(this.A00.now() - 86400000);
                            sbA0k3.append(" AND (montage_story_type IS NULL OR montage_story_type NOT IN('group', 'event')) ");
                            sbA0k3.append(" GROUP BY thread_key)");
                            sbA0k3.append(" AS mm ON mm.thread_key = mt.thread_key");
                            z4 = true;
                        }
                        sbA0k2.append(zEquals ? ", mm" : ", mt");
                        strA0x = AbstractC10760Rg.A0x(".", c101644og.A01, " AS ", c101644og.A00);
                        sbA0k2.append(strA0x);
                    } else if ("montage_latest_messages".equals(str6)) {
                        if (!z5) {
                            sbA0k3.append(" LEFT JOIN (SELECT ");
                            AnonymousClass001.A1F(A06, ",thread_key, max(timestamp_ms) FROM ", "messages", sbA0k3);
                            sbA0k3.append(" WHERE msg_type IN(");
                            sbA0k3.append(C2A9.A0N.dbKeyValue);
                            sbA0k3.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            sbA0k3.append(C2A9.A0M.dbKeyValue);
                            sbA0k3.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            sbA0k3.append(C2A9.A0A.dbKeyValue);
                            sbA0k3.append(") AND timestamp_ms > ");
                            sbA0k3.append(this.A00.now() - 86400000);
                            AnonymousClass001.A1F(" AND (montage_story_type IS NULL OR montage_story_type NOT IN('group', 'event')) ", " GROUP BY thread_key)", " AS ", sbA0k3);
                            sbA0k3.append("latest");
                            sbA0k3.append(" ON ");
                            sbA0k3.append("latest");
                            sbA0k3.append(".thread_key = t.thread_key");
                            z5 = true;
                        }
                        AnonymousClass001.A1F(", ", "latest", ".", sbA0k2);
                        sbA0k2.append(c101644og.A01);
                        sbA0k2.append(" AS ");
                        strA0x = c101644og.A00;
                        sbA0k2.append(strA0x);
                    }
                }
                sbA0k.append(str3);
                sbA0k.append(c101644og.A01);
                sbA0k.append(" AS ");
                sbA0k.append(c101644og.A00);
                AnonymousClass001.A1H(sbA0k2, sbA0k);
            }
        }
        return AbstractC10760Rg.A12("(SELECT ", sbA0k2.toString(), " FROM ", sbA0k3.toString(), ")");
    }

    @Override // p000X.AbstractC34183GBg
    public Cursor A03(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables(A01(str, str2, strArr));
        return sQLiteQueryBuilder.query(AbstractC93754aD.A0F(this.A01), strArr, str, strArr2, null, null, str2);
    }

    public Cursor A05(SQLiteDatabase sQLiteDatabase, String str, String str2, String[] strArr, String[] strArr2) {
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables(A01(str, str2, strArr));
        return sQLiteQueryBuilder.query(sQLiteDatabase, strArr, str, strArr2, null, null, str2, null);
    }
}
