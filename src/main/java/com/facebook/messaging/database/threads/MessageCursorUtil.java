package com.facebook.messaging.database.threads;

import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC272018e;
import p000X.C0M4;
import p000X.C100664n4;
import p000X.C100674n6;
import p000X.C100684n7;
import p000X.C100714nA;
import p000X.C100734nC;
import p000X.C100744nD;
import p000X.C100754nE;
import p000X.C100764nF;
import p000X.C100794nI;
import p000X.C100804nJ;
import p000X.C100844nN;
import p000X.C100854nO;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C37991kY;
import p000X.C82893st;

/* loaded from: classes4.dex */
public final class MessageCursorUtil {
    public static final String[] A0H;
    public final C100664n4 A0A = (C100664n4) AbstractC272018e.A05(49169);
    public final C100754nE A06 = (C100754nE) AbstractC272018e.A05(49177);
    public final C100674n6 A05 = (C100674n6) AbstractC272018e.A05(49170);
    public final C100684n7 A0E = (C100684n7) AbstractC272018e.A05(49171);
    public final C100714nA A0D = (C100714nA) AbstractC272018e.A05(49173);
    public final C100734nC A07 = (C100734nC) AbstractC272018e.A05(49175);
    public final C100744nD A08 = (C100744nD) AbstractC272018e.A05(49176);
    public final C100804nJ A0B = (C100804nJ) AbstractC272018e.A05(49180);
    public final C100794nI A0C = (C100794nI) AbstractC272018e.A05(49179);
    public final C100764nF A04 = (C100764nF) AbstractC272018e.A05(49178);
    public final C0M4 A01 = new C271918d(67206);
    public final C0M4 A02 = new C271918d(67205);
    public final C0M4 A03 = new C271818c(100412);
    public final C37991kY A00 = (C37991kY) AbstractC272018e.A05(98420);
    public final C100854nO A0G = (C100854nO) AbstractC272018e.A05(65557);
    public final C82893st A0F = (C82893st) C272118f.A01(32874);
    public final C100844nN A09 = (C100844nN) AbstractC272018e.A05(BackgroundStartupDetector.COLDSTART_QUEUE_DRAINED);

    static {
        String[] strArr = new String[90];
        System.arraycopy(new String[]{"thread_key", TraceFieldType.MsgId, "text", "is_not_forwardable", "sender", "timestamp_ms", "timestamp_sent_ms", TraceFieldType.MsgType, "affected_users", "attachments", "shares", "sticker_id", "sticker_size", "offline_threading_id", Property.SYMBOL_Z_ORDER_SOURCE, "channel_source", "is_non_authoritative", "pending_send_media_attachment", "sent_share_attachment", "client_tags", "extensible_message_data", "send_error", "send_error_message", "send_error_detail", "send_error_original_exception", "send_error_number", "send_error_timestamp_ms"}, 0, strArr, 0, 27);
        System.arraycopy(new String[]{"send_error_error_url", "send_channel", "publicity", "copy_message_id", "send_queue_type", "payment_transaction", "payment_request", "has_unavailable_attachment", "app_attribution", "content_app_attribution", "tree_xma", "admin_text_type", "admin_text_theme_color", "admin_text_should_show_theme_icon", "admin_text_gradient_colors", "admin_text_thread_icon_emoji", "admin_text_nickname", "admin_text_target_id", "admin_text_thread_message_lifetime", "message_lifetime", "admin_text_thread_rtc_event", "admin_text_thread_rtc_server_info_data", "admin_text_thread_rtc_is_video_call", TraceFieldType.isSponsored, "unsent_timestamp_ms", "unsendability_status", "admin_text_thread_ad_properties"}, 0, strArr, 27, 27);
        System.arraycopy(new String[]{"admin_text_game_score_data", "commerce_message_type", "admin_text_joinable_event_type", "metadata_at_text_ranges", "platform_metadata", "admin_text_is_joinable_promo", "montage_reply_message_id", "montage_reply_action", "montage_reply_message_media_type", "montage_reply_story_media_type", "montage_reply_story_name", "montage_reply_story_type", "montage_story_type", "generic_admin_message_extensible_data", "reactions", "profile_ranges", "tree_message_replied_to_data", "message_replied_to_id", "message_replied_to_status", "montage_attribution", "montage_metadata", "work_bot_should_show_get_started_cta", "snippet", "genie_original_sender", "ad_client_token", "powerup_type", "magic_word_ranges"}, 0, strArr, 54, 27);
        System.arraycopy(new String[]{"admin_text_notification_messages_token_ent_id", "admin_text_notification_messages_user_action_type", "pinned_message_metadata", "forward_score", "admin_text_cta_text", "admin_text_game_bot_message_management_user_action", "is_takedown", "admin_text_custom_update_mute_management_game_id", "admin_text_custom_update_mute_management_user_action"}, 0, strArr, 81, 9);
        A0H = strArr;
    }
}
