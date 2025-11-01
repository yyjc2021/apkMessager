package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.model.messages.ConfirmFriendRequestInfoProperties;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GrowthGenericAdminMessageProperties;
import com.facebook.messaging.model.messages.LeadFormsOptOutAdminMessageProperties;
import com.facebook.messaging.model.messages.LinkCTAAdminTextProperties;
import com.facebook.messaging.model.messages.MediaSubscriptionManageInfoProperties;
import com.facebook.messaging.model.messages.MentorshipProgramLeavePromptProperties;
import com.facebook.messaging.model.messages.MessengerCallToActionProperties;
import com.facebook.messaging.model.messages.MessengerCartInfoProperties;
import com.facebook.messaging.model.messages.MessengerFAQResponseResolutionSignalCollectionXMATProperties;
import com.facebook.messaging.model.messages.MessengerNewPagesMarkAsPaidProperties;
import com.facebook.messaging.model.messages.MessengerPageThreadActionSystemAddDetailsProperty;
import com.facebook.messaging.model.messages.MessengerPagesMarkPaidProperties;
import com.facebook.messaging.model.messages.P2BPrivacyDisclosureAdminTextProperties;
import com.facebook.messaging.model.messages.P2pPaymentRequestReminderProperties;
import com.facebook.messaging.model.messages.ParentApprovedUserAddedAdminTextProperties;
import com.facebook.messaging.model.messages.ServiceBookingLegalDisclaimerXMATProperties;
import com.facebook.messaging.model.messages.UGCAIProfileXMATProperties;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.GUa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34471GUa implements Parcelable.Creator, InterfaceC36415HRq {

    /* renamed from: $t */
    public final int f1774$t;

    public C34471GUa(int i) {
        this.f1774$t = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC36415HRq
    public /* bridge */ /* synthetic */ GenericAdminMessageExtensibleData AKS(Map map) throws NumberFormatException {
        UGCAIProfileXMATProperties uGCAIProfileXMATProperties;
        switch (this.f1774$t) {
            case 0:
                String strA0c = AnonymousClass001.A0c("friend_request_recipient", map);
                String strA0c2 = AnonymousClass001.A0c("friend_request_sender", map);
                String strA0c3 = AnonymousClass001.A0c("friend_request_subtype", map);
                String strA0c4 = AnonymousClass001.A0c("subtype_title", map);
                String strA0c5 = AnonymousClass001.A0c("subtype_cta_title", map);
                String strA0c6 = AnonymousClass001.A0c("subtype_cta_url", map);
                String strA0c7 = AnonymousClass001.A0c("subtype_image_url", map);
                String strA0c8 = AnonymousClass001.A0c("icebreaker_type", map);
                String strA0c9 = AnonymousClass001.A0c("icebreaker_title", map);
                String strA0c10 = AnonymousClass001.A0c("icebreaker_subtitle", map);
                ConfirmFriendRequestInfoProperties confirmFriendRequestInfoProperties = new ConfirmFriendRequestInfoProperties();
                confirmFriendRequestInfoProperties.A00 = strA0c;
                confirmFriendRequestInfoProperties.A01 = strA0c2;
                confirmFriendRequestInfoProperties.A02 = strA0c3;
                confirmFriendRequestInfoProperties.A09 = strA0c4;
                confirmFriendRequestInfoProperties.A06 = strA0c5;
                confirmFriendRequestInfoProperties.A07 = strA0c6;
                confirmFriendRequestInfoProperties.A08 = strA0c7;
                confirmFriendRequestInfoProperties.A05 = strA0c8;
                confirmFriendRequestInfoProperties.A04 = strA0c9;
                confirmFriendRequestInfoProperties.A03 = strA0c10;
                uGCAIProfileXMATProperties = confirmFriendRequestInfoProperties;
                break;
            case 1:
                String strA0t = AbstractC93744aC.A0t("bump_type", map);
                String strA0t2 = AbstractC93744aC.A0t("title", map);
                String strA0t3 = AbstractC93744aC.A0t("description", map);
                String strA0t4 = AbstractC93744aC.A0t("icon_uri", map);
                String strA0t5 = AbstractC93744aC.A0t("image_uri", map);
                ImmutableList immutableListA00 = GrowthGenericAdminMessageProperties.A00(AnonymousClass001.A0c("facepile_ids", map));
                String strA0t6 = AbstractC93744aC.A0t("cta_title", map);
                String strA0t7 = AbstractC93744aC.A0t("cta_uri", map);
                boolean z = Boolean.parseBoolean(AnonymousClass001.A0c("is_two_way", map));
                ImmutableList immutableListA002 = GrowthGenericAdminMessageProperties.A00(AnonymousClass001.A0c("conversation_starter", map));
                GrowthGenericAdminMessageProperties growthGenericAdminMessagePropertiesA08 = GenericAdminMessageExtensibleData.A08(strA0t, strA0t2, strA0t3, strA0t4, strA0t5);
                growthGenericAdminMessagePropertiesA08.A01 = immutableListA00;
                growthGenericAdminMessagePropertiesA08.A03 = strA0t6;
                growthGenericAdminMessagePropertiesA08.A04 = strA0t7;
                growthGenericAdminMessagePropertiesA08.A09 = z;
                growthGenericAdminMessagePropertiesA08.A00 = immutableListA002;
                uGCAIProfileXMATProperties = growthGenericAdminMessagePropertiesA08;
                break;
            case 2:
                String strA0c11 = AnonymousClass001.A0c("messenger_lead_form_opt_out_xmat_text", map);
                LeadFormsOptOutAdminMessageProperties leadFormsOptOutAdminMessageProperties = new LeadFormsOptOutAdminMessageProperties();
                leadFormsOptOutAdminMessageProperties.A00 = strA0c11;
                uGCAIProfileXMATProperties = leadFormsOptOutAdminMessageProperties;
                break;
            case 3:
                return LinkCTAAdminTextProperties.A00(AnonymousClass001.A0c("link_cta_xmat_primary_text", map), AnonymousClass001.A0c("link_cta_xmat_cta_text", map), AnonymousClass001.A0c("link_cta_xmat_cta_url", map), AnonymousClass001.A0c("android_uri", map), AnonymousClass001.A0c("identifier_name", map));
            case 4:
                return MediaSubscriptionManageInfoProperties.A00(AnonymousClass001.A0c("page_name", map), AnonymousClass001.A0c("page_profile_pic_url", map), AnonymousClass001.A0c("ctas_json", map), AnonymousClass001.A0c("collapsed_manage_description", map), AnonymousClass001.A0c("message_state", map));
            case 5:
                String strA0c12 = AnonymousClass001.A0c("mentorship_program_id", map);
                Object obj = map.get("num_days_after_program_create");
                Preconditions.checkNotNull(obj);
                int i = Integer.parseInt((String) obj);
                MentorshipProgramLeavePromptProperties mentorshipProgramLeavePromptProperties = new MentorshipProgramLeavePromptProperties();
                mentorshipProgramLeavePromptProperties.A01 = strA0c12;
                mentorshipProgramLeavePromptProperties.A00 = i;
                return mentorshipProgramLeavePromptProperties;
            case 6:
                return MessengerCallToActionProperties.A00(AnonymousClass001.A0c("item_title", map), AnonymousClass001.A0c("call_to_action", map));
            case 7:
                if (map.containsKey("item_count")) {
                    return MessengerCartInfoProperties.A00(AnonymousClass001.A0c("item_count", map), AnonymousClass001.A0c("call_to_action", map));
                }
                return null;
            case 8:
                String strA0c13 = AnonymousClass001.A0c("positive_cta_text", map);
                MessengerFAQResponseResolutionSignalCollectionXMATProperties messengerFAQResponseResolutionSignalCollectionXMATProperties = new MessengerFAQResponseResolutionSignalCollectionXMATProperties();
                messengerFAQResponseResolutionSignalCollectionXMATProperties.A00 = strA0c13;
                uGCAIProfileXMATProperties = messengerFAQResponseResolutionSignalCollectionXMATProperties;
                break;
            case 9:
                String strA0c14 = AnonymousClass001.A0c("currency_code", map);
                String strA0c15 = AnonymousClass001.A0c("detection_type", map);
                String strA0c16 = AnonymousClass001.A0c("cta_text", map);
                MessengerNewPagesMarkAsPaidProperties messengerNewPagesMarkAsPaidProperties = new MessengerNewPagesMarkAsPaidProperties();
                messengerNewPagesMarkAsPaidProperties.A01 = strA0c14;
                messengerNewPagesMarkAsPaidProperties.A02 = strA0c15;
                messengerNewPagesMarkAsPaidProperties.A00 = strA0c16;
                return messengerNewPagesMarkAsPaidProperties;
            case 10:
                String strA0c17 = AnonymousClass001.A0c("interaction_type", map);
                String strA0c18 = AnonymousClass001.A0c("interaction_id", map);
                MessengerPageThreadActionSystemAddDetailsProperty messengerPageThreadActionSystemAddDetailsProperty = new MessengerPageThreadActionSystemAddDetailsProperty();
                messengerPageThreadActionSystemAddDetailsProperty.A01 = strA0c17;
                messengerPageThreadActionSystemAddDetailsProperty.A00 = strA0c18;
                return messengerPageThreadActionSystemAddDetailsProperty;
            case 11:
                String strA0c19 = AnonymousClass001.A0c("currency_code", map);
                MessengerPagesMarkPaidProperties messengerPagesMarkPaidProperties = new MessengerPagesMarkPaidProperties();
                messengerPagesMarkPaidProperties.A00 = strA0c19;
                return messengerPagesMarkPaidProperties;
            case 12:
                String strA0c20 = AnonymousClass001.A0c("p2b_privacy_disclosure_xmat_cta_text", map);
                P2BPrivacyDisclosureAdminTextProperties p2BPrivacyDisclosureAdminTextProperties = new P2BPrivacyDisclosureAdminTextProperties();
                p2BPrivacyDisclosureAdminTextProperties.A00 = strA0c20;
                uGCAIProfileXMATProperties = p2BPrivacyDisclosureAdminTextProperties;
                break;
            case 13:
                return P2pPaymentRequestReminderProperties.A00(AnonymousClass001.A0c("request_fbid", map));
            case 14:
                boolean z2 = Boolean.parseBoolean(AnonymousClass001.A0c("is_wave_enabled", map));
                ParentApprovedUserAddedAdminTextProperties parentApprovedUserAddedAdminTextProperties = new ParentApprovedUserAddedAdminTextProperties();
                parentApprovedUserAddedAdminTextProperties.A00 = z2;
                return parentApprovedUserAddedAdminTextProperties;
            case 15:
                String strA0c21 = AnonymousClass001.A0c("service_booking_legal_disclaimer_admin_text", map);
                ServiceBookingLegalDisclaimerXMATProperties serviceBookingLegalDisclaimerXMATProperties = new ServiceBookingLegalDisclaimerXMATProperties();
                serviceBookingLegalDisclaimerXMATProperties.A00 = strA0c21;
                uGCAIProfileXMATProperties = serviceBookingLegalDisclaimerXMATProperties;
                break;
            case 16:
                String strA0c22 = AnonymousClass001.A0c("genai_ugc_ai_profile_cta_text", map);
                String strA0c23 = AnonymousClass001.A0c("genai_ugc_ai_profile", map);
                UGCAIProfileXMATProperties uGCAIProfileXMATProperties2 = new UGCAIProfileXMATProperties();
                uGCAIProfileXMATProperties2.A00 = strA0c22;
                uGCAIProfileXMATProperties2.A01 = strA0c23;
                uGCAIProfileXMATProperties = uGCAIProfileXMATProperties2;
                break;
            default:
                return null;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return uGCAIProfileXMATProperties;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC36415HRq
    public /* bridge */ /* synthetic */ GenericAdminMessageExtensibleData ANt(JSONObject jSONObject) throws JSONException {
        Class cls;
        String str;
        Object[] objArr;
        String str2;
        String strA00;
        LeadFormsOptOutAdminMessageProperties leadFormsOptOutAdminMessageProperties;
        try {
            switch (this.f1774$t) {
                case 0:
                    String string = jSONObject.getString("friend_request_recipient");
                    String string2 = jSONObject.getString("friend_request_sender");
                    String string3 = jSONObject.getString("friend_request_subtype");
                    String string4 = jSONObject.getString("subtype_title");
                    String string5 = jSONObject.getString("subtype_cta_title");
                    String string6 = jSONObject.getString("subtype_cta_url");
                    String string7 = jSONObject.getString("subtype_image_url");
                    String string8 = jSONObject.getString("icebreaker_type");
                    String string9 = jSONObject.getString("icebreaker_title");
                    String string10 = jSONObject.getString("icebreaker_subtitle");
                    ConfirmFriendRequestInfoProperties confirmFriendRequestInfoProperties = new ConfirmFriendRequestInfoProperties();
                    confirmFriendRequestInfoProperties.A00 = string;
                    confirmFriendRequestInfoProperties.A01 = string2;
                    confirmFriendRequestInfoProperties.A02 = string3;
                    confirmFriendRequestInfoProperties.A09 = string4;
                    confirmFriendRequestInfoProperties.A06 = string5;
                    confirmFriendRequestInfoProperties.A07 = string6;
                    confirmFriendRequestInfoProperties.A08 = string7;
                    confirmFriendRequestInfoProperties.A05 = string8;
                    confirmFriendRequestInfoProperties.A04 = string9;
                    confirmFriendRequestInfoProperties.A03 = string10;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return confirmFriendRequestInfoProperties;
                case 1:
                    String strOptString = jSONObject.optString("bump_type");
                    String strOptString2 = jSONObject.optString("title");
                    String strOptString3 = jSONObject.optString("description");
                    String strOptString4 = jSONObject.optString("icon_uri");
                    String strOptString5 = jSONObject.optString("image_uri");
                    ImmutableList immutableListA01 = GrowthGenericAdminMessageProperties.A01(jSONObject.optJSONArray("facepile_ids"));
                    String strOptString6 = jSONObject.optString("cta_title");
                    String strOptString7 = jSONObject.optString("cta_uri");
                    boolean zOptBoolean = jSONObject.optBoolean("is_two_way");
                    ImmutableList immutableListA012 = jSONObject.optJSONArray("conversation_starter") != null ? GrowthGenericAdminMessageProperties.A01(jSONObject.optJSONArray("conversation_starter")) : ImmutableList.m410of();
                    GrowthGenericAdminMessageProperties growthGenericAdminMessagePropertiesA08 = GenericAdminMessageExtensibleData.A08(strOptString, strOptString2, strOptString3, strOptString4, strOptString5);
                    growthGenericAdminMessagePropertiesA08.A01 = immutableListA01;
                    growthGenericAdminMessagePropertiesA08.A03 = strOptString6;
                    growthGenericAdminMessagePropertiesA08.A04 = strOptString7;
                    growthGenericAdminMessagePropertiesA08.A09 = zOptBoolean;
                    growthGenericAdminMessagePropertiesA08.A00 = immutableListA012;
                    leadFormsOptOutAdminMessageProperties = growthGenericAdminMessagePropertiesA08;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return leadFormsOptOutAdminMessageProperties;
                case 2:
                    try {
                        String string11 = jSONObject.getString("messenger_lead_form_opt_out_xmat_text");
                        LeadFormsOptOutAdminMessageProperties leadFormsOptOutAdminMessageProperties2 = new LeadFormsOptOutAdminMessageProperties();
                        leadFormsOptOutAdminMessageProperties2.A00 = string11;
                        leadFormsOptOutAdminMessageProperties = leadFormsOptOutAdminMessageProperties2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return leadFormsOptOutAdminMessageProperties;
                    } catch (JSONException e) {
                        e = e;
                        cls = LeadFormsOptOutAdminMessageProperties.class;
                        str = "Failed to deserialize LeadFormsOptOutAdminMessageProperties from Json";
                        C18960nH.A05(cls, str, e);
                        return null;
                    }
                case 3:
                    try {
                        return LinkCTAAdminTextProperties.A00(jSONObject.getString("link_cta_xmat_primary_text"), jSONObject.getString("link_cta_xmat_cta_text"), jSONObject.getString("link_cta_xmat_cta_url"), jSONObject.getString("android_uri"), jSONObject.getString("identifier_name"));
                    } catch (JSONException e2) {
                        objArr = new Object[]{e2};
                        str2 = "LinkCTAAdminTextProperties";
                        strA00 = "Failed to deserialize LinkCTAAdminTextProperties from JSON";
                        AbstractC19000nL.A04(str2, strA00, objArr);
                        return null;
                    }
                case 4:
                    try {
                        return MediaSubscriptionManageInfoProperties.A00(jSONObject.getString("page_name"), jSONObject.getString("page_profile_pic_url"), jSONObject.getString("ctas_json"), jSONObject.getString("collapsed_manage_description"), jSONObject.getString("message_state"));
                    } catch (JSONException e3) {
                        objArr = new Object[]{e3};
                        str2 = "MediaSubscriptionManageInfoProperties";
                        strA00 = "Failed to deserialize MediaSubscriptionManageInfoProperties from JSON";
                        AbstractC19000nL.A04(str2, strA00, objArr);
                        return null;
                    }
                case 5:
                    String string12 = jSONObject.getString("mentorship_program_id");
                    int i = jSONObject.getInt("num_days_after_program_create");
                    MentorshipProgramLeavePromptProperties mentorshipProgramLeavePromptProperties = new MentorshipProgramLeavePromptProperties();
                    mentorshipProgramLeavePromptProperties.A01 = string12;
                    mentorshipProgramLeavePromptProperties.A00 = i;
                    return mentorshipProgramLeavePromptProperties;
                case 6:
                    try {
                        return MessengerCallToActionProperties.A00(jSONObject.getString("item_title"), jSONObject.getString("call_to_action"));
                    } catch (JSONException e4) {
                        C18960nH.A0J("MessengerCallToActionProperties", "Could not deserialize from JSON", e4);
                        return null;
                    }
                case 7:
                    try {
                        return MessengerCartInfoProperties.A00(jSONObject.getString("item_count"), jSONObject.getString("call_to_action"));
                    } catch (JSONException e5) {
                        objArr = new Object[]{e5};
                        str2 = "MessengerCartInfoProperties";
                        strA00 = "Failed to deserialize MessengerCartInfoProperties from JSON";
                        AbstractC19000nL.A04(str2, strA00, objArr);
                        return null;
                    }
                case 8:
                    try {
                        String string13 = jSONObject.getString("positive_cta_text");
                        MessengerFAQResponseResolutionSignalCollectionXMATProperties messengerFAQResponseResolutionSignalCollectionXMATProperties = new MessengerFAQResponseResolutionSignalCollectionXMATProperties();
                        messengerFAQResponseResolutionSignalCollectionXMATProperties.A00 = string13;
                        leadFormsOptOutAdminMessageProperties = messengerFAQResponseResolutionSignalCollectionXMATProperties;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return leadFormsOptOutAdminMessageProperties;
                    } catch (JSONException e6) {
                        e = e6;
                        cls = MessengerFAQResponseResolutionSignalCollectionXMATProperties.class;
                        str = "Failed to deserialize MessengerFAQResponseResolutionSignalCollectionXMATProperties from Json";
                        C18960nH.A05(cls, str, e);
                        return null;
                    }
                case 9:
                    String string14 = jSONObject.getString("currency_code");
                    String string15 = jSONObject.getString("detection_type");
                    String string16 = jSONObject.getString("cta_text");
                    MessengerNewPagesMarkAsPaidProperties messengerNewPagesMarkAsPaidProperties = new MessengerNewPagesMarkAsPaidProperties();
                    messengerNewPagesMarkAsPaidProperties.A01 = string14;
                    messengerNewPagesMarkAsPaidProperties.A02 = string15;
                    messengerNewPagesMarkAsPaidProperties.A00 = string16;
                    return messengerNewPagesMarkAsPaidProperties;
                case 10:
                    String string17 = jSONObject.getString("interaction_type");
                    String string18 = jSONObject.getString("interaction_id");
                    MessengerPageThreadActionSystemAddDetailsProperty messengerPageThreadActionSystemAddDetailsProperty = new MessengerPageThreadActionSystemAddDetailsProperty();
                    messengerPageThreadActionSystemAddDetailsProperty.A01 = string17;
                    messengerPageThreadActionSystemAddDetailsProperty.A00 = string18;
                    return messengerPageThreadActionSystemAddDetailsProperty;
                case 11:
                    try {
                        String string19 = jSONObject.getString("currency_code");
                        MessengerPagesMarkPaidProperties messengerPagesMarkPaidProperties = new MessengerPagesMarkPaidProperties();
                        messengerPagesMarkPaidProperties.A00 = string19;
                        return messengerPagesMarkPaidProperties;
                    } catch (JSONException e7) {
                        objArr = new Object[]{e7};
                        str2 = "MessengerPagesMarkPaidProperties";
                        strA00 = "Failed to deserialize MessengerPagesMarkPaidProperties from JSON";
                        AbstractC19000nL.A04(str2, strA00, objArr);
                        return null;
                    }
                case 12:
                    try {
                        String string20 = jSONObject.getString("p2b_privacy_disclosure_xmat_cta_text");
                        P2BPrivacyDisclosureAdminTextProperties p2BPrivacyDisclosureAdminTextProperties = new P2BPrivacyDisclosureAdminTextProperties();
                        p2BPrivacyDisclosureAdminTextProperties.A00 = string20;
                        leadFormsOptOutAdminMessageProperties = p2BPrivacyDisclosureAdminTextProperties;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return leadFormsOptOutAdminMessageProperties;
                    } catch (JSONException e8) {
                        e = e8;
                        cls = P2BPrivacyDisclosureAdminTextProperties.class;
                        str = "Failed to deserialize P2BPrivacyDisclosureAdminTextProperties from Json";
                        C18960nH.A05(cls, str, e);
                        return null;
                    }
                case 13:
                    try {
                        return P2pPaymentRequestReminderProperties.A00(jSONObject.getString("request_fbid"));
                    } catch (JSONException e9) {
                        AbstractC19000nL.A05("P2pPaymentRequestReminderProperties", e9, "Failed to deserialize payment request reminder from JSON");
                        return null;
                    }
                case 14:
                    try {
                        boolean z = jSONObject.getBoolean("is_wave_enabled");
                        ParentApprovedUserAddedAdminTextProperties parentApprovedUserAddedAdminTextProperties = new ParentApprovedUserAddedAdminTextProperties();
                        parentApprovedUserAddedAdminTextProperties.A00 = z;
                        return parentApprovedUserAddedAdminTextProperties;
                    } catch (JSONException e10) {
                        objArr = new Object[]{e10};
                        str2 = "ParentApprovedUserAddedAdminTextProperties";
                        strA00 = AbstractC165597oP.A00(325);
                        AbstractC19000nL.A04(str2, strA00, objArr);
                        return null;
                    }
                case 15:
                    try {
                        String string21 = jSONObject.getString("service_booking_legal_disclaimer_admin_text");
                        ServiceBookingLegalDisclaimerXMATProperties serviceBookingLegalDisclaimerXMATProperties = new ServiceBookingLegalDisclaimerXMATProperties();
                        serviceBookingLegalDisclaimerXMATProperties.A00 = string21;
                        leadFormsOptOutAdminMessageProperties = serviceBookingLegalDisclaimerXMATProperties;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return leadFormsOptOutAdminMessageProperties;
                    } catch (JSONException e11) {
                        e = e11;
                        cls = ServiceBookingLegalDisclaimerXMATProperties.class;
                        str = "Failed to deserialize ServiceBookingLegalDisclaimerXMATProperties from Json";
                        C18960nH.A05(cls, str, e);
                        return null;
                    }
                case 16:
                    try {
                        String string22 = jSONObject.getString("genai_ugc_ai_profile_cta_text");
                        String string23 = jSONObject.getString("genai_ugc_ai_profile");
                        UGCAIProfileXMATProperties uGCAIProfileXMATProperties = new UGCAIProfileXMATProperties();
                        uGCAIProfileXMATProperties.A00 = string22;
                        uGCAIProfileXMATProperties.A01 = string23;
                        leadFormsOptOutAdminMessageProperties = uGCAIProfileXMATProperties;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return leadFormsOptOutAdminMessageProperties;
                    } catch (JSONException e12) {
                        e = e12;
                        cls = UGCAIProfileXMATProperties.class;
                        str = "Failed to deserialize UGCAIProfileXMATProperties from Json";
                        C18960nH.A05(cls, str, e);
                        return null;
                    }
                default:
                    return null;
            }
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x01a1 A[DONT_GENERATE] */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Parcelable parcelableA00;
        Parcelable parcelable;
        switch (this.f1774$t) {
            case 0:
                ConfirmFriendRequestInfoProperties confirmFriendRequestInfoProperties = new ConfirmFriendRequestInfoProperties();
                confirmFriendRequestInfoProperties.A00 = parcel.readString();
                confirmFriendRequestInfoProperties.A01 = parcel.readString();
                String string = parcel.readString();
                confirmFriendRequestInfoProperties.A02 = string != null ? GraphQLStringDefUtil.A00().AVe("GraphQLMessengerGrowthNewFriendBumpSubtype", string) : "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                confirmFriendRequestInfoProperties.A09 = parcel.readString();
                confirmFriendRequestInfoProperties.A06 = parcel.readString();
                confirmFriendRequestInfoProperties.A07 = parcel.readString();
                confirmFriendRequestInfoProperties.A08 = parcel.readString();
                confirmFriendRequestInfoProperties.A05 = parcel.readString();
                confirmFriendRequestInfoProperties.A04 = parcel.readString();
                confirmFriendRequestInfoProperties.A03 = parcel.readString();
                parcelable = confirmFriendRequestInfoProperties;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableA00 = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                return parcelableA00;
            case 1:
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                boolean zA1S = C18P.A1S(parcel);
                String string10 = parcel.readString();
                ImmutableList immutableListA00 = GrowthGenericAdminMessageProperties.A00(string7);
                ImmutableList immutableListA002 = GrowthGenericAdminMessageProperties.A00(string10);
                GrowthGenericAdminMessageProperties growthGenericAdminMessagePropertiesA08 = GenericAdminMessageExtensibleData.A08(string2, string3, string4, string5, string6);
                growthGenericAdminMessagePropertiesA08.A01 = immutableListA00;
                growthGenericAdminMessagePropertiesA08.A03 = string8;
                growthGenericAdminMessagePropertiesA08.A04 = string9;
                growthGenericAdminMessagePropertiesA08.A09 = zA1S;
                growthGenericAdminMessagePropertiesA08.A00 = immutableListA002;
                parcelable = growthGenericAdminMessagePropertiesA08;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableA00 = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 2:
                String string11 = parcel.readString();
                LeadFormsOptOutAdminMessageProperties leadFormsOptOutAdminMessageProperties = new LeadFormsOptOutAdminMessageProperties();
                leadFormsOptOutAdminMessageProperties.A00 = string11;
                parcelable = leadFormsOptOutAdminMessageProperties;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableA00 = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 3:
                parcelableA00 = LinkCTAAdminTextProperties.A00(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 4:
                parcelableA00 = MediaSubscriptionManageInfoProperties.A00(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 5:
                String string12 = parcel.readString();
                int i = parcel.readInt();
                MentorshipProgramLeavePromptProperties mentorshipProgramLeavePromptProperties = new MentorshipProgramLeavePromptProperties();
                mentorshipProgramLeavePromptProperties.A01 = string12;
                mentorshipProgramLeavePromptProperties.A00 = i;
                parcelableA00 = mentorshipProgramLeavePromptProperties;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 6:
                String string13 = parcel.readString();
                CallToAction callToAction = (CallToAction) C18O.A07(parcel, CallToAction.class);
                MessengerCallToActionProperties messengerCallToActionProperties = new MessengerCallToActionProperties();
                messengerCallToActionProperties.A01 = string13;
                messengerCallToActionProperties.A00 = callToAction;
                parcelable = messengerCallToActionProperties;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableA00 = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 7:
                int i2 = parcel.readInt();
                CallToAction callToAction2 = (CallToAction) C18O.A07(parcel, CallToAction.class);
                MessengerCartInfoProperties messengerCartInfoProperties = new MessengerCartInfoProperties();
                messengerCartInfoProperties.A00 = i2;
                messengerCartInfoProperties.A01 = callToAction2;
                parcelable = messengerCartInfoProperties;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableA00 = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 8:
                String string14 = parcel.readString();
                MessengerFAQResponseResolutionSignalCollectionXMATProperties messengerFAQResponseResolutionSignalCollectionXMATProperties = new MessengerFAQResponseResolutionSignalCollectionXMATProperties();
                messengerFAQResponseResolutionSignalCollectionXMATProperties.A00 = string14;
                parcelable = messengerFAQResponseResolutionSignalCollectionXMATProperties;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableA00 = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 9:
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                String string17 = parcel.readString();
                MessengerNewPagesMarkAsPaidProperties messengerNewPagesMarkAsPaidProperties = new MessengerNewPagesMarkAsPaidProperties();
                messengerNewPagesMarkAsPaidProperties.A01 = string15;
                messengerNewPagesMarkAsPaidProperties.A02 = string16;
                messengerNewPagesMarkAsPaidProperties.A00 = string17;
                parcelableA00 = messengerNewPagesMarkAsPaidProperties;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 10:
                String string18 = parcel.readString();
                String string19 = parcel.readString();
                MessengerPageThreadActionSystemAddDetailsProperty messengerPageThreadActionSystemAddDetailsProperty = new MessengerPageThreadActionSystemAddDetailsProperty();
                messengerPageThreadActionSystemAddDetailsProperty.A01 = string18;
                messengerPageThreadActionSystemAddDetailsProperty.A00 = string19;
                parcelableA00 = messengerPageThreadActionSystemAddDetailsProperty;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 11:
                String string20 = parcel.readString();
                MessengerPagesMarkPaidProperties messengerPagesMarkPaidProperties = new MessengerPagesMarkPaidProperties();
                messengerPagesMarkPaidProperties.A00 = string20;
                parcelableA00 = messengerPagesMarkPaidProperties;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 12:
                String string21 = parcel.readString();
                P2BPrivacyDisclosureAdminTextProperties p2BPrivacyDisclosureAdminTextProperties = new P2BPrivacyDisclosureAdminTextProperties();
                p2BPrivacyDisclosureAdminTextProperties.A00 = string21;
                parcelable = p2BPrivacyDisclosureAdminTextProperties;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableA00 = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 13:
                parcelableA00 = P2pPaymentRequestReminderProperties.A00(parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 14:
                boolean zA1S2 = C18P.A1S(parcel);
                ParentApprovedUserAddedAdminTextProperties parentApprovedUserAddedAdminTextProperties = new ParentApprovedUserAddedAdminTextProperties();
                parentApprovedUserAddedAdminTextProperties.A00 = zA1S2;
                parcelableA00 = parentApprovedUserAddedAdminTextProperties;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 15:
                String string22 = parcel.readString();
                ServiceBookingLegalDisclaimerXMATProperties serviceBookingLegalDisclaimerXMATProperties = new ServiceBookingLegalDisclaimerXMATProperties();
                serviceBookingLegalDisclaimerXMATProperties.A00 = string22;
                parcelable = serviceBookingLegalDisclaimerXMATProperties;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableA00 = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 16:
                String string23 = parcel.readString();
                String string24 = parcel.readString();
                UGCAIProfileXMATProperties uGCAIProfileXMATProperties = new UGCAIProfileXMATProperties();
                uGCAIProfileXMATProperties.A00 = string23;
                uGCAIProfileXMATProperties.A01 = string24;
                parcelable = uGCAIProfileXMATProperties;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableA00 = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f1774$t) {
            case 0:
                return new ConfirmFriendRequestInfoProperties[i];
            case 1:
                return new GrowthGenericAdminMessageProperties[i];
            case 2:
                return new LeadFormsOptOutAdminMessageProperties[i];
            case 3:
                return new LinkCTAAdminTextProperties[i];
            case 4:
                return new MediaSubscriptionManageInfoProperties[i];
            case 5:
                return new MentorshipProgramLeavePromptProperties[i];
            case 6:
                return new MessengerCallToActionProperties[i];
            case 7:
                return new MessengerCartInfoProperties[i];
            case 8:
                return new MessengerFAQResponseResolutionSignalCollectionXMATProperties[i];
            case 9:
                return new MessengerNewPagesMarkAsPaidProperties[i];
            case 10:
                return new MessengerPageThreadActionSystemAddDetailsProperty[i];
            case 11:
                return new MessengerPagesMarkPaidProperties[i];
            case 12:
                return new P2BPrivacyDisclosureAdminTextProperties[i];
            case 13:
                return new P2pPaymentRequestReminderProperties[i];
            case 14:
                return new ParentApprovedUserAddedAdminTextProperties[i];
            case 15:
                return new ServiceBookingLegalDisclaimerXMATProperties[i];
            case 16:
                return new UGCAIProfileXMATProperties[i];
            default:
                return C18N.A1Z();
        }
    }
}
