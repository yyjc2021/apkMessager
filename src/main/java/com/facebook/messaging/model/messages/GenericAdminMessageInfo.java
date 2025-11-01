package com.facebook.messaging.model.messages;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.RegularImmutableBiMap;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22354AkF;
import p000X.AbstractC33086Fji;
import p000X.AbstractC33088Fjk;
import p000X.C0RG;
import p000X.C184698mQ;
import p000X.EDQ;
import p000X.FLW;
import p000X.FiL;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GenericAdminMessageInfo implements Parcelable {
    public static final ImmutableBiMap A0P;
    public static final ImmutableBiMap A0Q;
    public static final Parcelable.Creator CREATOR;
    public int A00;
    public int A01;
    public int A02;
    public GenericAdminMessageExtensibleData A03;
    public AdProperties A04;
    public FLW A05;
    public Integer A06;
    public Integer A07;
    public Integer A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;

    public class AdProperties implements Parcelable {
        public static final Parcelable.Creator CREATOR = EDQ.A00(27);

        @JsonProperty("ad_client_token")
        public String adClientToken;

        @JsonProperty("ad_help_uri")
        public String adHelpUri;

        @JsonProperty("ad_hide_uri")
        public String adHideUri;

        @JsonProperty("ad_id")
        public String adId;

        @JsonProperty("ad_reporting_uri")
        public String adReportUri;

        @JsonProperty("is_offsite_ad")
        public boolean isOffsiteAd;

        @JsonProperty("preference_link")
        public String preferenceLink;

        @JsonCreator
        public AdProperties(@JsonProperty("preference_link") String str, @JsonProperty("ad_hide_uri") String str2, @JsonProperty("ad_reporting_uri") String str3, @JsonProperty("ad_help_uri") String str4, @JsonProperty("ad_client_token") String str5, @JsonProperty("ad_id") String str6, @JsonProperty("is_offsite_ad") boolean z) {
            this.preferenceLink = str;
            this.adHideUri = str2;
            this.adReportUri = str3;
            this.adHelpUri = str4;
            this.adClientToken = str5;
            this.adId = str6;
            this.isOffsiteAd = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.preferenceLink);
            parcel.writeString(this.adHideUri);
            parcel.writeString(this.adReportUri);
            parcel.writeString(this.adHelpUri);
            parcel.writeString(this.adClientToken);
            parcel.writeString(this.adId);
            parcel.writeInt(this.isOffsiteAd ? 1 : 0);
        }
    }

    static {
        C184698mQ c184698mQ = new C184698mQ();
        c184698mQ.A02("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", AbstractC22354AkF.A0r());
        c184698mQ.A02("CONFIRM_FRIEND_REQUEST", 0);
        c184698mQ.A02("ACCEPT_PENDING_THREAD", 1);
        c184698mQ.A02("RAMP_UP_WELCOME_MESSAGE", AbstractC22354AkF.A0s());
        c184698mQ.A02("CHANGE_THREAD_THEME", AbstractC165607oQ.A11());
        c184698mQ.A02("CHANGE_THREAD_ICON", 4);
        c184698mQ.A02("GROUP_THREAD_CREATED", 5);
        c184698mQ.A02("THREAD_EPHEMERAL_SEND_MODE", 6);
        c184698mQ.A02("INVITE_ACCEPTED", 7);
        c184698mQ.A02("MESSENGER_INVITE_SENT", 8);
        c184698mQ.A02("TURN_ON_PUSH", 9);
        c184698mQ.A02("RTC_CALL_LOG", 14);
        c184698mQ.A02("CHANGE_THREAD_NICKNAME", 15);
        c184698mQ.A02("AD_MANAGE_MESSAGE", 18);
        c184698mQ.A02("GAME_SCORE", 19);
        c184698mQ.A02("CHANGE_JOINABLE_SETTING", 27);
        c184698mQ.A02("THREAD_JOINABLE_PROMOTION_TEXT", 28);
        c184698mQ.A02("INSTANT_GAME_UPDATE", 29);
        c184698mQ.A02("JOINABLE_GROUP_THREAD_CREATED", 30);
        c184698mQ.A02("ADD_CONTACT", 31);
        c184698mQ.A02("GROUP_POLL", 37);
        c184698mQ.A02("MEDIA_SUBSCRIPTION_MANAGE", 38);
        c184698mQ.A02("POKE_RECEIVED", 40);
        c184698mQ.A02("MESSENGER_EXTENSION_ADD_CART", 41);
        c184698mQ.A02("MESSENGER_EXTENSION_ADD_FAVORITE", 43);
        c184698mQ.A02("STARTED_SHARING_VIDEO", 44);
        c184698mQ.A02("PARTICIPANT_JOINED_GROUP_CALL", 45);
        c184698mQ.A02("GROUP_PAYMENT_REQUEST", 49);
        c184698mQ.A02("THREAD_CUSTOMIZATION_UPSELL", 51);
        c184698mQ.A02("P2P_PAYMENT_REQUEST_REMINDER", 52);
        c184698mQ.A02("ALOHA_CALL_INVITE", 54);
        c184698mQ.A02("INSTANT_GAME_BOT_INTRO", 56);
        c184698mQ.A02("MESSENGER_CALL_LOG", 57);
        c184698mQ.A02("ALOHA_USER_JOINED_CALL_ON_ALOHA", 58);
        c184698mQ.A02("MESSENGER_AD_CONTEXT", 59);
        c184698mQ.A02("PAGES_MARK_AS_PAID", 60);
        c184698mQ.A02("MESSENGER_GROUP_EVENT_STATUS_UPDATE", 61);
        c184698mQ.A02("NEO_APPROVED_USER_REMOVED_FROM_GROUP", 62);
        c184698mQ.A02("GROUP_ADMIN_MODEL_NUX", 64);
        c184698mQ.A02("MESSENGER_GROUP_SYNC_OPT_IN", 65);
        c184698mQ.A02("SERVICES_VERTICAL_OPT_OUT_REQUESTS", 67);
        c184698mQ.A02("PAGES_CALL_DEFLECTION_UPSELL", 68);
        c184698mQ.A02("MESSENGER_RESPOND_REMINDER_CONFIRMATION", 72);
        c184698mQ.A02("MESSENGER_RESPOND_REMINDER", 73);
        c184698mQ.A02("MESSENGER_RESPOND_REMINDER_USER_CANCEL", 74);
        c184698mQ.A02("MESSENGER_RESPOND_REMINDER_CANCEL_SUGGESTION", 75);
        c184698mQ.A02("MN_REF_SEND_TEXT", 76);
        c184698mQ.A02("MESSENGER_GROUP_DESCRIPTION_UPDATE_V2", 77);
        c184698mQ.A02("MESSENGER_GROWTH_GENERIC_ADMIN_TEXT", 78);
        c184698mQ.A02("LINK_CTA", 80);
        c184698mQ.A02("NEO_APPROVED_CONNECTION_ADDED", 81);
        c184698mQ.A02("PAGES_MARK_AS_PAID_NEW", 84);
        c184698mQ.A02("MESSENGER_PRECHECKED_PLUGIN", 85);
        c184698mQ.A02("PAYMENT_INCENTIVE_RECEIVED", 86);
        c184698mQ.A02("MENTORSHIP_PROGRAM_LEAVE_PROMPT", 87);
        c184698mQ.A02("MESSENGER_THREAD_RESURRECTION_NOTICE", 88);
        c184698mQ.A02("PAGE_THREAD_ACTION_SYSTEM_ADD_DETAILS", 89);
        c184698mQ.A02("INSTANT_GAME_BOT_FEEDBACK", 90);
        c184698mQ.A02("PAYMENTS_CARE_B2C_MESSENGER_ESCALATION_XMAT", 91);
        c184698mQ.A02("MAGIC_WORDS", 92);
        c184698mQ.A02("NOTIFICATION_MESSAGES", 93);
        c184698mQ.A02("PIN_MESSAGES_V2", 94);
        c184698mQ.A02("UNPIN_MESSAGES_V2", 95);
        c184698mQ.A02("JOINABLE_GROUP_LINK_RESET", 96);
        c184698mQ.A02("JOINABLE_GROUP_LINK_MODE_CHANGE", 97);
        c184698mQ.A02("MESSENGER_P2B_PRIVACY_DISCLOSURE", 98);
        c184698mQ.A02("CHANGE_THREAD_THEME_TO_LOCATION_THEME", 99);
        c184698mQ.A02("INSTANT_GAME_BOT_MESSAGE_SUBSCRIPTION_MANAGEMENT", 100);
        c184698mQ.A02("MESSENGER_FAQ_RESPONSE_RESOLUTION_SIGNAL_COLLECTION_XMAT", 101);
        c184698mQ.A02("INSTANT_GAME_CUSTOM_UPDATE_MUTE_MANAGEMENT", 102);
        c184698mQ.A02("SERVICE_BOOKING_LEGAL_DISCLAIMER_ADMIN_TEXT", 103);
        c184698mQ.A02("BMC_SELLER_REVIEW_POST_SUBMISSION_TEXT", Integer.valueOf(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1));
        c184698mQ.A02("MESSAGING_OFFERS_REMINDER", 105);
        c184698mQ.A02("RTC_PAGE_CALLBACK", 107);
        c184698mQ.A02("BIZ_INBOX_DETECTED_OUTCOMES_ACTIVITY", Integer.valueOf(MinidumpReader.MODULE_FULL_SIZE));
        c184698mQ.A02("MESSENGER_LEAD_FORM_RECEIVED", 109);
        c184698mQ.A02("GENAI_UGC_AI_PROFILE", 110);
        RegularImmutableBiMap regularImmutableBiMapA00 = C184698mQ.A00(c184698mQ);
        A0P = regularImmutableBiMapA00;
        A0Q = regularImmutableBiMapA00.A00;
        CREATOR = EDQ.A00(26);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A09);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0I);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0H);
        parcel.writeInt(this.A02);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0G);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeParcelable(this.A04, i);
        parcel.writeString(this.A0C);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeSerializable(this.A05);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeParcelable(this.A03, i);
        parcel.writeInt(this.A0N ? 1 : 0);
        parcel.writeString(this.A0J);
        Integer num = this.A08;
        if (num == null) {
            num = C0RG.A0j;
        }
        parcel.writeInt(FiL.A00(num));
        parcel.writeString(this.A0A);
        Integer num2 = this.A06;
        if (num2 == null) {
            num2 = C0RG.A0C;
        }
        parcel.writeInt(AbstractC33086Fji.A00(num2));
        Integer num3 = this.A07;
        if (num3 == null) {
            num3 = C0RG.A01;
        }
        parcel.writeInt(AbstractC33088Fjk.A00(num3));
        parcel.writeString(this.A0B);
    }
}
