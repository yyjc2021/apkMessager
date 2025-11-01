package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: X.4oe */
/* loaded from: classes4.dex */
public final class C101624oe extends AbstractC34183GBg {
    public static final C101654oh A01;
    public C0M4 A00;

    static {
        C101634of c101634of = new C101634of();
        c101634of.A00("_id", "messages", "_id");
        c101634of.A00("thread_key", "messages", "thread_key");
        c101634of.A00(TraceFieldType.MsgId, "messages", TraceFieldType.MsgId);
        c101634of.A00("text", "messages", "text");
        c101634of.A00("snippet", "messages", "snippet");
        c101634of.A00("sender", "messages", "sender");
        c101634of.A00("is_not_forwardable", "messages", "is_not_forwardable");
        c101634of.A00("timestamp_ms", "messages", "timestamp_ms");
        c101634of.A00("timestamp_sent_ms", "messages", "timestamp_sent_ms");
        c101634of.A00(TraceFieldType.MsgType, "messages", TraceFieldType.MsgType);
        c101634of.A00("affected_users", "messages", "affected_users");
        c101634of.A00("attachments", "messages", "attachments");
        c101634of.A00("shares", "messages", "shares");
        c101634of.A00("sticker_id", "messages", "sticker_id");
        c101634of.A00("sticker_size", "messages", "sticker_size");
        c101634of.A00("offline_threading_id", "messages", "offline_threading_id");
        c101634of.A00(Property.SYMBOL_Z_ORDER_SOURCE, "messages", Property.SYMBOL_Z_ORDER_SOURCE);
        c101634of.A00("channel_source", "messages", "channel_source");
        c101634of.A00("is_non_authoritative", "messages", "is_non_authoritative");
        c101634of.A00("pending_send_media_attachment", "messages", "pending_send_media_attachment");
        c101634of.A00("sent_share_attachment", "messages", "sent_share_attachment");
        c101634of.A00("client_tags", "messages", "client_tags");
        c101634of.A00("extensible_message_data", "messages", "extensible_message_data");
        c101634of.A00("send_error", "messages", "send_error");
        c101634of.A00("send_error_message", "messages", "send_error_message");
        c101634of.A00("send_error_detail", "messages", "send_error_detail");
        c101634of.A00("send_error_original_exception", "messages", "send_error_original_exception");
        c101634of.A00("send_error_number", "messages", "send_error_number");
        c101634of.A00("send_error_timestamp_ms", "messages", "send_error_timestamp_ms");
        c101634of.A00("send_error_error_url", "messages", "send_error_error_url");
        c101634of.A00("send_channel", "messages", "send_channel");
        c101634of.A00("publicity", "messages", "publicity");
        c101634of.A00("send_queue_type", "messages", "send_queue_type");
        c101634of.A00("payment_transaction", "messages", "payment_transaction");
        c101634of.A00("payment_request", "messages", "payment_request");
        c101634of.A00("has_unavailable_attachment", "messages", "has_unavailable_attachment");
        c101634of.A00("app_attribution", "messages", "app_attribution");
        c101634of.A00("content_app_attribution", "messages", "content_app_attribution");
        c101634of.A00("tree_xma", "messages", "tree_xma");
        c101634of.A00("admin_text_type", "messages", "admin_text_type");
        c101634of.A00("admin_text_theme_color", "messages", "admin_text_theme_color");
        c101634of.A00("admin_text_should_show_theme_icon", "messages", "admin_text_should_show_theme_icon");
        c101634of.A00("admin_text_gradient_colors", "messages", "admin_text_gradient_colors");
        c101634of.A00("admin_text_thread_icon_emoji", "messages", "admin_text_thread_icon_emoji");
        c101634of.A00("admin_text_nickname", "messages", "admin_text_nickname");
        c101634of.A00("admin_text_target_id", "messages", "admin_text_target_id");
        c101634of.A00("admin_text_thread_message_lifetime", "messages", "admin_text_thread_message_lifetime");
        c101634of.A00("message_lifetime", "messages", "message_lifetime");
        c101634of.A00("admin_text_thread_rtc_event", "messages", "admin_text_thread_rtc_event");
        c101634of.A00("admin_text_thread_rtc_server_info_data", "messages", "admin_text_thread_rtc_server_info_data");
        c101634of.A00("admin_text_thread_rtc_is_video_call", "messages", "admin_text_thread_rtc_is_video_call");
        c101634of.A00(TraceFieldType.isSponsored, "messages", TraceFieldType.isSponsored);
        c101634of.A00("unsent_timestamp_ms", "messages", "unsent_timestamp_ms");
        c101634of.A00("unsendability_status", "messages", "unsendability_status");
        c101634of.A00("admin_text_thread_ad_properties", "messages", "admin_text_thread_ad_properties");
        c101634of.A00("admin_text_game_score_data", "messages", "admin_text_game_score_data");
        c101634of.A00("commerce_message_type", "messages", "commerce_message_type");
        c101634of.A00("admin_text_joinable_event_type", "messages", "admin_text_joinable_event_type");
        c101634of.A00("metadata_at_text_ranges", "messages", "metadata_at_text_ranges");
        c101634of.A00("platform_metadata", "messages", "platform_metadata");
        c101634of.A00("admin_text_is_joinable_promo", "messages", "admin_text_is_joinable_promo");
        c101634of.A00("montage_reply_message_id", "messages", "montage_reply_message_id");
        c101634of.A00("montage_reply_action", "messages", "montage_reply_action");
        c101634of.A00("montage_reply_message_media_type", "messages", "montage_reply_message_media_type");
        c101634of.A00("montage_reply_story_media_type", "messages", "montage_reply_story_media_type");
        c101634of.A00("montage_reply_story_name", "messages", "montage_reply_story_name");
        c101634of.A00("montage_reply_story_type", "messages", "montage_reply_story_type");
        c101634of.A00("montage_story_type", "messages", "montage_story_type");
        c101634of.A00("montage_branded_camera_share_attribution", "messages", "montage_branded_camera_share_attribution");
        c101634of.A00("montage_attribution", "messages", "montage_attribution");
        c101634of.A00("generic_admin_message_extensible_data", "messages", "generic_admin_message_extensible_data");
        c101634of.A00("folder", "threads", "folder");
        c101634of.A00("reactions", "message_reactions", "reactions");
        c101634of.A00("profile_ranges", "messages", "profile_ranges");
        c101634of.A00("tree_message_replied_to_data", "messages", "tree_message_replied_to_data");
        c101634of.A00("copy_message_id", "messages", "copy_message_id");
        c101634of.A00("montage_metadata", "messages", "montage_metadata");
        c101634of.A00("work_bot_should_show_get_started_cta", "messages", "work_bot_should_show_get_started_cta");
        c101634of.A00("message_replied_to_id", "messages", "message_replied_to_id");
        c101634of.A00("message_replied_to_status", "messages", "message_replied_to_status");
        c101634of.A00("genie_original_sender", "messages", "genie_original_sender");
        c101634of.A00("ad_client_token", "messages", "ad_client_token");
        c101634of.A00("powerup_type", "messages", "powerup_type");
        c101634of.A00("magic_word_ranges", "messages", "magic_word_ranges");
        c101634of.A00("admin_text_notification_messages_token_ent_id", "messages", "admin_text_notification_messages_token_ent_id");
        c101634of.A00("admin_text_notification_messages_user_action_type", "messages", "admin_text_notification_messages_user_action_type");
        c101634of.A00("pinned_message_metadata", "messages", "pinned_message_metadata");
        c101634of.A00("forward_score", "messages", "forward_score");
        c101634of.A00("admin_text_cta_text", "messages", "admin_text_cta_text");
        c101634of.A00("admin_text_game_bot_message_management_user_action", "messages", "admin_text_game_bot_message_management_user_action");
        c101634of.A00("admin_text_custom_update_mute_management_game_id", "messages", "admin_text_custom_update_mute_management_game_id");
        c101634of.A00("is_takedown", "messages", "is_takedown");
        c101634of.A00("admin_text_custom_update_mute_management_user_action", "messages", "admin_text_custom_update_mute_management_user_action");
        A01 = new C101654oh(c101634of.A00.build());
    }

    public static String A00(String str, String str2, String[] strArr) {
        LinkedHashSet<String> linkedHashSet;
        String strA0x;
        String str3;
        if (strArr != null) {
            List listAsList = Arrays.asList(strArr);
            if (listAsList instanceof Collection) {
                linkedHashSet = new LinkedHashSet(listAsList);
            } else {
                linkedHashSet = new LinkedHashSet();
                AbstractC53412Zr.A0C(listAsList, linkedHashSet);
            }
        } else {
            linkedHashSet = new LinkedHashSet();
        }
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        ImmutableMap immutableMap = A01.A00;
        C4GG it = immutableMap.keySet().iterator();
        while (it.hasNext()) {
            String str4 = (String) it.next();
            if (str.contains(str4) || str2.contains(str4)) {
                linkedHashSet.add(str4);
            }
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        sb.append("m._ROWID_ AS _id");
        sb2.append("messages AS m");
        boolean z = false;
        boolean z2 = false;
        for (String str5 : linkedHashSet) {
            if (!"_id".equals(str5)) {
                C101644og c101644og = (C101644og) immutableMap.get(str5);
                if (c101644og == null) {
                    throw AbstractC10760Rg.A04("Unknown field: ", str5);
                }
                String str6 = c101644og.A02;
                if ("messages".equals(str6)) {
                    strA0x = AbstractC10760Rg.A0x(", m.", c101644og.A01, " AS ", c101644og.A00);
                } else {
                    if ("threads".equals(str6)) {
                        if (!z) {
                            sb2.append(" INNER JOIN ");
                            sb2.append("threads");
                            sb2.append(" AS t ON m.");
                            sb2.append("thread_key");
                            sb2.append("= t.");
                            sb2.append("thread_key");
                            z = true;
                        }
                        str3 = ", t.";
                    } else if ("message_reactions".equals(str6)) {
                        if (!z2) {
                            sb2.append(" LEFT JOIN (SELECT ");
                            sb2.append(TraceFieldType.MsgId);
                            sb2.append(", GROUP_CONCAT((");
                            sb2.append("user_key");
                            sb2.append(" || '");
                            sb2.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
                            sb2.append("' || ");
                            sb2.append("reaction");
                            sb2.append(" || '");
                            sb2.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
                            sb2.append("' || ");
                            sb2.append("reaction_timestamp");
                            sb2.append(" || '");
                            sb2.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
                            sb2.append("' || ");
                            sb2.append("reaction_style");
                            sb2.append("), '");
                            sb2.append(";");
                            sb2.append("') AS ");
                            sb2.append("reactions");
                            sb2.append(" FROM ");
                            sb2.append("message_reactions");
                            sb2.append(" GROUP BY ");
                            sb2.append(TraceFieldType.MsgId);
                            sb2.append(") AS mr ON m.");
                            sb2.append(TraceFieldType.MsgId);
                            sb2.append("= mr.");
                            sb2.append(TraceFieldType.MsgId);
                            z2 = true;
                        }
                        str3 = ", mr.";
                    }
                    sb.append(str3);
                    sb.append(c101644og.A01);
                    sb.append(" AS ");
                    strA0x = c101644og.A00;
                }
                sb.append(strA0x);
            }
        }
        return AbstractC10760Rg.A12("(SELECT ", sb.toString(), " FROM ", sb2.toString(), ")");
    }

    @Override // p000X.AbstractC34183GBg
    public Cursor A04(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables(A00(str, str2, strArr));
        return sQLiteQueryBuilder.query(AbstractC93754aD.A0F(this.A00), strArr, str, strArr2, null, null, str2, null);
    }
}
