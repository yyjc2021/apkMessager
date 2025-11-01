package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5w6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC125845w6 implements AnonymousClass088 {
    public static final /* synthetic */ EnumC125845w6[] A00;
    public static final EnumC125845w6 A01;
    public static final EnumC125845w6 A02;
    public static final EnumC125845w6 A03;
    public static final EnumC125845w6 A04;
    public static final EnumC125845w6 A05;
    public static final EnumC125845w6 A06;
    public static final EnumC125845w6 A07;
    public static final EnumC125845w6 A08;
    public static final EnumC125845w6 A09;
    public static final EnumC125845w6 A0A;
    public static final EnumC125845w6 A0B;
    public static final EnumC125845w6 A0C;
    public static final EnumC125845w6 A0D;
    public static final EnumC125845w6 A0E;
    public static final EnumC125845w6 A0F;
    public static final EnumC125845w6 A0G;
    public static final EnumC125845w6 A0H;
    public static final EnumC125845w6 A0I;
    public static final EnumC125845w6 A0J;
    public static final EnumC125845w6 A0K;
    public static final EnumC125845w6 A0L;
    public static final EnumC125845w6 A0M;
    public static final EnumC125845w6 A0N;
    public static final EnumC125845w6 A0O;
    public static final EnumC125845w6 A0P;
    public static final EnumC125845w6 A0Q;
    public static final EnumC125845w6 A0R;
    public static final EnumC125845w6 A0S;
    public static final EnumC125845w6 A0T;
    public static final EnumC125845w6 A0U;
    public static final EnumC125845w6 A0V;
    public static final EnumC125845w6 A0W;
    public static final EnumC125845w6 A0X;
    public static final EnumC125845w6 A0Y;
    public static final EnumC125845w6 A0Z;
    public final long mValue;

    static {
        EnumC125845w6[] enumC125845w6Arr = new EnumC125845w6[AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS];
        EnumC125845w6 enumC125845w6 = new EnumC125845w6("CYMK_ADD", 0, -1L);
        EnumC125845w6 enumC125845w62 = new EnumC125845w6("CYMK_VIEW_PROFILE", 1, 0L);
        EnumC125845w6 enumC125845w63 = new EnumC125845w6("CYMK_WAVE", 2, 1L);
        EnumC125845w6 enumC125845w64 = new EnumC125845w6("INBOXLEFT", 3, 2L);
        EnumC125845w6 enumC125845w65 = new EnumC125845w6("INBOXLEFT_CALL", 4, 3L);
        EnumC125845w6 enumC125845w66 = new EnumC125845w6("INBOXLEFT_CAMERA", 5, 4L);
        EnumC125845w6 enumC125845w67 = new EnumC125845w6("INBOXLEFT_RTC", 6, 5L);
        EnumC125845w6 enumC125845w68 = new EnumC125845w6("INBOXRIGHT", 7, 6L);
        EnumC125845w6 enumC125845w69 = new EnumC125845w6("INBOXRIGHT_DELETE", 8, 7L);
        EnumC125845w6 enumC125845w610 = new EnumC125845w6("INBOXRIGHT_MORE", 9, 8L);
        EnumC125845w6 enumC125845w611 = new EnumC125845w6("INBOXRIGHT_MUTE", 10, 9L);
        EnumC125845w6 enumC125845w612 = new EnumC125845w6("INBOXRIGHT_UNMUTE", 11, 10L);
        EnumC125845w6 enumC125845w613 = new EnumC125845w6("INSTANT_GAME_PLAY_GAME", 12, 11L);
        EnumC125845w6 enumC125845w614 = new EnumC125845w6("MESSAGE_REQUEST_ACCEPT", 13, 12L);
        EnumC125845w6 enumC125845w615 = new EnumC125845w6("MESSAGE_REQUEST_DECLINE", 14, 13L);
        EnumC125845w6 enumC125845w616 = new EnumC125845w6("MESSENGER_ADS_CTA", 15, 14L);
        EnumC125845w6 enumC125845w617 = new EnumC125845w6("RTC_CANONICAL_CALL_AGAIN", 16, 15L);
        EnumC125845w6 enumC125845w618 = new EnumC125845w6("RTC_CANONICAL_CALL_BACK", 17, 16L);
        EnumC125845w6 enumC125845w619 = new EnumC125845w6("RTC_GROUP_CALL_JOIN_CALL", 18, 17L);
        A0G = enumC125845w619;
        EnumC125845w6 enumC125845w620 = new EnumC125845w6("RTC_GROUP_JOIN_VIDEO_CHAT", 19, 18L);
        A0H = enumC125845w620;
        EnumC125845w6 enumC125845w621 = new EnumC125845w6("RTC_SCHEDULED_CALL", 20, 19L);
        EnumC125845w6 enumC125845w622 = new EnumC125845w6("SEE_ALL", 21, 20L);
        EnumC125845w6 enumC125845w623 = new EnumC125845w6("REACTION", 22, 21L);
        EnumC125845w6 enumC125845w624 = new EnumC125845w6("REACTION_PLUS", 23, 22L);
        A0E = enumC125845w624;
        EnumC125845w6 enumC125845w625 = new EnumC125845w6("MENTION", 24, 23L);
        A08 = enumC125845w625;
        EnumC125845w6 enumC125845w626 = new EnumC125845w6("REPLY_MESSAGE", 25, 24L);
        A0F = enumC125845w626;
        System.arraycopy(new EnumC125845w6[]{enumC125845w6, enumC125845w62, enumC125845w63, enumC125845w64, enumC125845w65, enumC125845w66, enumC125845w67, enumC125845w68, enumC125845w69, enumC125845w610, enumC125845w611, enumC125845w612, enumC125845w613, enumC125845w614, enumC125845w615, enumC125845w616, enumC125845w617, enumC125845w618, enumC125845w619, enumC125845w620, enumC125845w621, enumC125845w622, enumC125845w623, enumC125845w624, enumC125845w625, enumC125845w626, new EnumC125845w6("REPLY_BUTTON", 26, 25L)}, 0, enumC125845w6Arr, 0, 27);
        EnumC125845w6 enumC125845w627 = new EnumC125845w6(PaymentDetailChangeTypes$Companion.PHONE_NUMBER, 27, 26L);
        A0C = enumC125845w627;
        EnumC125845w6 enumC125845w628 = new EnumC125845w6("ATTACHMENT_VIDEO", 28, 27L);
        A04 = enumC125845w628;
        EnumC125845w6 enumC125845w629 = new EnumC125845w6("ATTACHMENT_IMAGE", 29, 28L);
        A03 = enumC125845w629;
        EnumC125845w6 enumC125845w630 = new EnumC125845w6("ATTACHMENT_GIF", 30, 29L);
        A02 = enumC125845w630;
        EnumC125845w6 enumC125845w631 = new EnumC125845w6("VOICE_CLIP", 31, 30L);
        EnumC125845w6 enumC125845w632 = new EnumC125845w6("TOMBSTONE_VIEW", 32, 31L);
        A0J = enumC125845w632;
        EnumC125845w6 enumC125845w633 = new EnumC125845w6("MESSAGE_BUBBLE", 33, 32L);
        A0A = enumC125845w633;
        EnumC125845w6 enumC125845w634 = new EnumC125845w6("ATTACHMENT_AUDIO", 34, 33L);
        A01 = enumC125845w634;
        EnumC125845w6 enumC125845w635 = new EnumC125845w6("ATTACHMENT_KEYFRAME", 35, 34L);
        EnumC125845w6 enumC125845w636 = new EnumC125845w6("XMA_WEB_URL", 36, 35L);
        A0Y = enumC125845w636;
        EnumC125845w6 enumC125845w637 = new EnumC125845w6("XMA_RTC_MISSED_VIDEO", 37, 36L);
        A0S = enumC125845w637;
        EnumC125845w6 enumC125845w638 = new EnumC125845w6("XMA_RTC_MISSED_AUDIO", 38, 37L);
        A0R = enumC125845w638;
        EnumC125845w6 enumC125845w639 = new EnumC125845w6("XMA_LIVE_LOCATION", 39, 38L);
        A0N = enumC125845w639;
        EnumC125845w6 enumC125845w640 = new EnumC125845w6("XMA_LOCATION_SHARING", 40, 39L);
        A0O = enumC125845w640;
        EnumC125845w6 enumC125845w641 = new EnumC125845w6("FORWARD_ICON", 41, 40L);
        A07 = enumC125845w641;
        EnumC125845w6 enumC125845w642 = new EnumC125845w6("XMA_OPEN_NATIVE", 42, 41L);
        EnumC125845w6 enumC125845w643 = new EnumC125845w6("STICKER", 43, 42L);
        A0I = enumC125845w643;
        EnumC125845w6 enumC125845w644 = new EnumC125845w6("ADDRESS", 44, 43L);
        EnumC125845w6 enumC125845w645 = new EnumC125845w6("FORWARD_BUTTON", 45, 44L);
        EnumC125845w6 enumC125845w646 = new EnumC125845w6("REMOVE_BUTTON", 46, 45L);
        EnumC125845w6 enumC125845w647 = new EnumC125845w6("REMOVE_FOR_YOUSELF", 47, 46L);
        EnumC125845w6 enumC125845w648 = new EnumC125845w6("REMOVE_FOR_EVERYONE", 48, 47L);
        EnumC125845w6 enumC125845w649 = new EnumC125845w6("MORE_BUTTON", 49, 48L);
        EnumC125845w6 enumC125845w650 = new EnumC125845w6("COPY_BUTTON", 50, 49L);
        EnumC125845w6 enumC125845w651 = new EnumC125845w6("CALL_PHONE_NUMBER", 51, 50L);
        A05 = enumC125845w651;
        EnumC125845w6 enumC125845w652 = new EnumC125845w6("COPY_PHONE_NUMBER", 52, 51L);
        A06 = enumC125845w652;
        System.arraycopy(new EnumC125845w6[]{enumC125845w627, enumC125845w628, enumC125845w629, enumC125845w630, enumC125845w631, enumC125845w632, enumC125845w633, enumC125845w634, enumC125845w635, enumC125845w636, enumC125845w637, enumC125845w638, enumC125845w639, enumC125845w640, enumC125845w641, enumC125845w642, enumC125845w643, enumC125845w644, enumC125845w645, enumC125845w646, enumC125845w647, enumC125845w648, enumC125845w649, enumC125845w650, enumC125845w651, enumC125845w652, new EnumC125845w6("MESSAGE_PROFILE_ICON", 53, 52L)}, 0, enumC125845w6Arr, 27, 27);
        EnumC125845w6 enumC125845w653 = new EnumC125845w6("VIEW_FACEBOOK_PROFILE", 54, 53L);
        EnumC125845w6 enumC125845w654 = new EnumC125845w6("VIEW_IG_PROFILE", 55, 54L);
        EnumC125845w6 enumC125845w655 = new EnumC125845w6("GOT_TO_CHAT", 56, 55L);
        EnumC125845w6 enumC125845w656 = new EnumC125845w6("XMA_RTC_VIDEO_ENDED", 57, 56L);
        A0U = enumC125845w656;
        EnumC125845w6 enumC125845w657 = new EnumC125845w6("XMA_RTX_AUDIO_ENDED", 58, 57L);
        A0V = enumC125845w657;
        EnumC125845w6 enumC125845w658 = new EnumC125845w6("SAVE_BUTTON", 59, 58L);
        EnumC125845w6 enumC125845w659 = new EnumC125845w6("CONFIRM_REMOVE", 60, 59L);
        EnumC125845w6 enumC125845w660 = new EnumC125845w6("CANCEL_REMOVE", 61, 60L);
        EnumC125845w6 enumC125845w661 = new EnumC125845w6("XMA_SHOPS_PDP", 62, 61L);
        EnumC125845w6 enumC125845w662 = new EnumC125845w6("INBOXRIGHT_ARCHIVE", 63, 62L);
        EnumC125845w6 enumC125845w663 = new EnumC125845w6("REACTION_ICON", 64, 63L);
        EnumC125845w6 enumC125845w664 = new EnumC125845w6("XMA_CONTACT_SHARE", 65, 64L);
        EnumC125845w6 enumC125845w665 = new EnumC125845w6("XMA_CUSTOMER_INFORMATION_TEMPLATE", 66, 65L);
        EnumC125845w6 enumC125845w666 = new EnumC125845w6("XMA_RTC_MISSED_GROUP_VIDEO", 67, 66L);
        EnumC125845w6 enumC125845w667 = new EnumC125845w6("XMA_RTC_MISSED_GROUP_AUDIO", 68, 67L);
        EnumC125845w6 enumC125845w668 = new EnumC125845w6("XMA_RTC_NEW_AUDIO_DEFAULT", 69, 68L);
        A0T = enumC125845w668;
        System.arraycopy(new EnumC125845w6[]{enumC125845w653, enumC125845w654, enumC125845w655, enumC125845w656, enumC125845w657, enumC125845w658, enumC125845w659, enumC125845w660, enumC125845w661, enumC125845w662, enumC125845w663, enumC125845w664, enumC125845w665, enumC125845w666, enumC125845w667, enumC125845w668, new EnumC125845w6("XMA_APPOINTMENT_REQUESTED", 70, 69L), new EnumC125845w6("XMA_APPOINTMENT_CONFIRMED", 71, 70L), new EnumC125845w6("MESSENGER_THREAD", 72, 71L), new EnumC125845w6("INBOXRIGHT_FAVORITE", 73, 72L), new EnumC125845w6("INBOXRIGHT_UNFAVORITE", 74, 73L), new EnumC125845w6("INBOXRIGHT_UNBUMP", 75, 74L), new EnumC125845w6("LONGPRESSINBOX_UNBUMP", 76, 75L), new EnumC125845w6("LONGPRESSINBOX_MUTE", 77, 76L), new EnumC125845w6("LONGPRESSINBOX_FAVORITE", 78, 77L), new EnumC125845w6("LONGPRESSINBOX_UNFAVORITE", 79, 78L), new EnumC125845w6("DISMISS_MAX_FAVORITE", 80, 79L)}, 0, enumC125845w6Arr, 54, 27);
        EnumC125845w6 enumC125845w669 = new EnumC125845w6("XMA_POLL_PREVIEW", 81, 80L);
        EnumC125845w6 enumC125845w670 = new EnumC125845w6("XMA_FB_VIDEO_MEDIA_VIEWER", 82, 81L);
        EnumC125845w6 enumC125845w671 = new EnumC125845w6("XMA_MONTAGE_SHARE", 83, 82L);
        EnumC125845w6 enumC125845w672 = new EnumC125845w6("XMA_YOUTUBE_PREVIEW", 84, 83L);
        A0Z = enumC125845w672;
        EnumC125845w6 enumC125845w673 = new EnumC125845w6("XMA_AUDIO_PLAYER", 85, 84L);
        A0M = enumC125845w673;
        EnumC125845w6 enumC125845w674 = new EnumC125845w6("NOTE_FRIEND", 86, 85L);
        EnumC125845w6 enumC125845w675 = new EnumC125845w6("NOTE_SELF", 87, 86L);
        EnumC125845w6 enumC125845w676 = new EnumC125845w6("TRAY_NOTE_TOP_TAP", 88, 87L);
        EnumC125845w6 enumC125845w677 = new EnumC125845w6("TRAY_NOTE_BOTTOM_TAP", 89, 88L);
        EnumC125845w6 enumC125845w678 = new EnumC125845w6("REACTION_QUICK_ADD", 90, 89L);
        EnumC125845w6 enumC125845w679 = new EnumC125845w6("REACTION_INSTANT_ADD", 91, 90L);
        EnumC125845w6 enumC125845w680 = new EnumC125845w6("REACTION_INSTANT_REMOVE", 92, 91L);
        EnumC125845w6 enumC125845w681 = new EnumC125845w6("ACTIVE_NOW_BACK_BUTTON", 93, 92L);
        EnumC125845w6 enumC125845w682 = new EnumC125845w6("WHATSAPP_MESSAGE_PHONE_NUMBER", 94, 93L);
        A0K = enumC125845w682;
        EnumC125845w6 enumC125845w683 = new EnumC125845w6("WHATSAPP_CALL_PHONE_NUMBER", 95, 94L);
        EnumC125845w6 enumC125845w684 = new EnumC125845w6("PHONE_NUMBER_CONTEXT_MENU", 96, 95L);
        A0D = enumC125845w684;
        EnumC125845w6 enumC125845w685 = new EnumC125845w6("XMA_THREADS_UPSELL_NUX", 97, 96L);
        A0X = enumC125845w685;
        EnumC125845w6 enumC125845w686 = new EnumC125845w6("XMA_THREADS_SHARE", 98, 97L);
        A0W = enumC125845w686;
        System.arraycopy(new EnumC125845w6[]{enumC125845w669, enumC125845w670, enumC125845w671, enumC125845w672, enumC125845w673, enumC125845w674, enumC125845w675, enumC125845w676, enumC125845w677, enumC125845w678, enumC125845w679, enumC125845w680, enumC125845w681, enumC125845w682, enumC125845w683, enumC125845w684, enumC125845w685, enumC125845w686, new EnumC125845w6("STORY_SELF", 99, 98L), new EnumC125845w6("STORY_FRIEND", 100, 99L), new EnumC125845w6("CREATE_STORY", 101, 100L), new EnumC125845w6("RESULT_CLICK", 102, 101L), new EnumC125845w6("GENAI_SUBSCRIPTION_XMA_ROW", 103, 102L), new EnumC125845w6("GENAI_SUBSCRIPTION_XMA_SEE_ALL", EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, 103L), new EnumC125845w6("GENAI_REMINDER_XMA_ROW", 105, 104L), new EnumC125845w6("GENAI_REMINDER_XMA_SEE_ALL", 106, 105L), new EnumC125845w6("ADD_FRIEND", 107, 106L)}, 0, enumC125845w6Arr, 81, 27);
        EnumC125845w6 enumC125845w687 = new EnumC125845w6("CANCEL_FRIEND_REQUEST", MinidumpReader.MODULE_FULL_SIZE, 107L);
        EnumC125845w6 enumC125845w688 = new EnumC125845w6("CONFIRM_INCOMING_FRIEND_REQUEST", 109, 108L);
        EnumC125845w6 enumC125845w689 = new EnumC125845w6("MESSAGE", 110, 109L);
        EnumC125845w6 enumC125845w690 = new EnumC125845w6("FOLLOW", 111, 110L);
        EnumC125845w6 enumC125845w691 = new EnumC125845w6("FOLLOWING", 112, 111L);
        EnumC125845w6 enumC125845w692 = new EnumC125845w6("JOIN", 113, 112L);
        EnumC125845w6 enumC125845w693 = new EnumC125845w6("REQUEST", 114, 113L);
        EnumC125845w6 enumC125845w694 = new EnumC125845w6("VISIT", 115, 114L);
        EnumC125845w6 enumC125845w695 = new EnumC125845w6("POKE", 116, 115L);
        EnumC125845w6 enumC125845w696 = new EnumC125845w6("POKED", 117, 116L);
        EnumC125845w6 enumC125845w697 = new EnumC125845w6("META_AI_CITATION", 118, 117L);
        A0B = enumC125845w697;
        EnumC125845w6 enumC125845w698 = new EnumC125845w6("LONGPRESSINBOX", 119, 119L);
        EnumC125845w6 enumC125845w699 = new EnumC125845w6("WORD_EFFECTS_SPAN_CLICK", HucClient.BODY_UPLOAD_TIMEOUT_SECONDS, 120L);
        A0L = enumC125845w699;
        EnumC125845w6 enumC125845w6100 = new EnumC125845w6("MENTIONS_SPAN_CLICK", 121, 121L);
        A09 = enumC125845w6100;
        EnumC125845w6 enumC125845w6101 = new EnumC125845w6("LINK_SPAN_CLICK", 122, 122L);
        EnumC125845w6 enumC125845w6102 = new EnumC125845w6("XMA_MENTION_RESHARE_CLICK", 123, 123L);
        A0P = enumC125845w6102;
        EnumC125845w6 enumC125845w6103 = new EnumC125845w6("XMA_MUSIC_STICKER_CLICK", 124, 124L);
        System.arraycopy(new EnumC125845w6[]{enumC125845w687, enumC125845w688, enumC125845w689, enumC125845w690, enumC125845w691, enumC125845w692, enumC125845w693, enumC125845w694, enumC125845w695, enumC125845w696, enumC125845w697, enumC125845w698, enumC125845w699, enumC125845w6100, enumC125845w6101, enumC125845w6102, enumC125845w6103}, 0, enumC125845w6Arr, MinidumpReader.MODULE_FULL_SIZE, 17);
        A0Q = enumC125845w6103;
        A00 = enumC125845w6Arr;
    }

    public EnumC125845w6(String str, int i, long j) {
        this.mValue = j;
    }

    public static EnumC125845w6 valueOf(String str) {
        return (EnumC125845w6) Enum.valueOf(EnumC125845w6.class, str);
    }

    public static EnumC125845w6[] values() {
        return (EnumC125845w6[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
