package com.facebook.messaging.model.messages;

import android.os.Parcelable;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.google.common.collect.ImmutableMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC165597oP;
import p000X.AbstractC19000nL;
import p000X.AbstractC34427GQy;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.ECF;
import p000X.InterfaceC36415HRq;

/* loaded from: classes7.dex */
public abstract class GenericAdminMessageExtensibleData implements Parcelable {
    public static ImmutableMap A00;

    public static InterfaceC36415HRq A07(String str) {
        ImmutableMap immutableMapA16 = A00;
        if (immutableMapA16 == null) {
            ImmutableMap.Builder builderA15 = ECF.A15();
            builderA15.put("INSTANT_GAME_UPDATE", InstantGameInfoProperties.CREATOR);
            builderA15.put("GROUP_POLL", GroupPollingInfoProperties.CREATOR);
            builderA15.put("MEDIA_SUBSCRIPTION_MANAGE", MediaSubscriptionManageInfoProperties.CREATOR);
            builderA15.put("MESSENGER_EXTENSION_ADD_CART", MessengerCartInfoProperties.CREATOR);
            builderA15.put("MESSENGER_EXTENSION_ADD_FAVORITE", MessengerCallToActionProperties.CREATOR);
            builderA15.put("GROUP_PAYMENT_REQUEST", GroupPaymentInfoProperties.CREATOR);
            builderA15.put("P2P_PAYMENT_REQUEST_REMINDER", P2pPaymentRequestReminderProperties.CREATOR);
            builderA15.put("MESSENGER_CALL_LOG", MessengerCallLogProperties.CREATOR);
            builderA15.put("PAGES_MARK_AS_PAID", MessengerPagesMarkPaidProperties.CREATOR);
            builderA15.put("MESSENGER_GROWTH_GENERIC_ADMIN_TEXT", GrowthGenericAdminMessageProperties.CREATOR);
            builderA15.put("LINK_CTA", LinkCTAAdminTextProperties.CREATOR);
            builderA15.put("CONFIRM_FRIEND_REQUEST", ConfirmFriendRequestInfoProperties.CREATOR);
            builderA15.put("NEO_APPROVED_CONNECTION_ADDED", ParentApprovedUserAddedAdminTextProperties.CREATOR);
            builderA15.put("MENTORSHIP_PROGRAM_LEAVE_PROMPT", MentorshipProgramLeavePromptProperties.CREATOR);
            builderA15.put("PAGES_MARK_AS_PAID_NEW", MessengerNewPagesMarkAsPaidProperties.CREATOR);
            builderA15.put("PAGE_THREAD_ACTION_SYSTEM_ADD_DETAILS", MessengerPageThreadActionSystemAddDetailsProperty.CREATOR);
            builderA15.put("PAYMENTS_CARE_B2C_MESSENGER_ESCALATION_XMAT", PaymentsSupportCaseProperties.CREATOR);
            builderA15.put("MESSENGER_P2B_PRIVACY_DISCLOSURE", P2BPrivacyDisclosureAdminTextProperties.CREATOR);
            builderA15.put("MESSENGER_FAQ_RESPONSE_RESOLUTION_SIGNAL_COLLECTION_XMAT", MessengerFAQResponseResolutionSignalCollectionXMATProperties.CREATOR);
            builderA15.put("SERVICE_BOOKING_LEGAL_DISCLAIMER_ADMIN_TEXT", ServiceBookingLegalDisclaimerXMATProperties.CREATOR);
            builderA15.put("BMC_SELLER_REVIEW_POST_SUBMISSION_TEXT", P2BSellerReviewPostSubmissionAdminTextProperties.CREATOR);
            builderA15.put("MESSAGING_OFFERS_REMINDER", MessagingOffersReminderAdminTextProperties.CREATOR);
            builderA15.put("MESSENGER_LEAD_FORM_RECEIVED", LeadFormsOptOutAdminMessageProperties.CREATOR);
            immutableMapA16 = ECF.A16(builderA15, "GENAI_UGC_AI_PROFILE", UGCAIProfileXMATProperties.CREATOR);
            A00 = immutableMapA16;
        }
        return (InterfaceC36415HRq) immutableMapA16.get(str);
    }

    public static GrowthGenericAdminMessageProperties A08(String str, String str2, String str3, String str4, String str5) {
        GrowthGenericAdminMessageProperties growthGenericAdminMessageProperties = new GrowthGenericAdminMessageProperties();
        growthGenericAdminMessageProperties.A02 = str;
        growthGenericAdminMessageProperties.A08 = str2;
        growthGenericAdminMessageProperties.A05 = str3;
        growthGenericAdminMessageProperties.A06 = str4;
        growthGenericAdminMessageProperties.A07 = str5;
        return growthGenericAdminMessageProperties;
    }

    public String A09() {
        return this instanceof UGCAIProfileXMATProperties ? "GENAI_UGC_AI_PROFILE" : this instanceof ServiceBookingLegalDisclaimerXMATProperties ? "SERVICE_BOOKING_LEGAL_DISCLAIMER_ADMIN_TEXT" : this instanceof ParentApprovedUserAddedAdminTextProperties ? "NEO_APPROVED_CONNECTION_ADDED" : this instanceof P2pPaymentRequestReminderProperties ? "P2P_PAYMENT_REQUEST_REMINDER" : this instanceof P2BPrivacyDisclosureAdminTextProperties ? "MESSENGER_P2B_PRIVACY_DISCLOSURE" : this instanceof MessengerPagesMarkPaidProperties ? "PAGES_MARK_AS_PAID" : this instanceof MessengerPageThreadActionSystemAddDetailsProperty ? "PAGE_THREAD_ACTION_SYSTEM_ADD_DETAILS" : this instanceof MessengerNewPagesMarkAsPaidProperties ? "PAGES_MARK_AS_PAID_NEW" : this instanceof MessengerFAQResponseResolutionSignalCollectionXMATProperties ? "MESSENGER_FAQ_RESPONSE_RESOLUTION_SIGNAL_COLLECTION_XMAT" : this instanceof MessengerCartInfoProperties ? "MESSENGER_EXTENSION_ADD_CART" : this instanceof MessengerCallToActionProperties ? "MESSENGER_EXTENSION_ADD_FAVORITE" : this instanceof MentorshipProgramLeavePromptProperties ? "MENTORSHIP_PROGRAM_LEAVE_PROMPT" : this instanceof MediaSubscriptionManageInfoProperties ? "MEDIA_SUBSCRIPTION_MANAGE" : this instanceof LinkCTAAdminTextProperties ? "LINK_CTA" : this instanceof LeadFormsOptOutAdminMessageProperties ? "MESSENGER_LEAD_FORM_RECEIVED" : this instanceof GrowthGenericAdminMessageProperties ? "MESSENGER_GROWTH_GENERIC_ADMIN_TEXT" : "CONFIRM_FRIEND_REQUEST";
    }

    public JSONObject A0A() throws JSONException {
        JSONObject jSONObjectA15;
        JSONObject jSONObjectA152;
        Class cls;
        String str;
        Object[] objArr;
        String str2;
        String strA00;
        if (this instanceof UGCAIProfileXMATProperties) {
            UGCAIProfileXMATProperties uGCAIProfileXMATProperties = (UGCAIProfileXMATProperties) this;
            jSONObjectA152 = AnonymousClass001.A15();
            try {
                jSONObjectA152.put("genai_ugc_ai_profile_cta_text", uGCAIProfileXMATProperties.A00);
                jSONObjectA152.put("genai_ugc_ai_profile", uGCAIProfileXMATProperties.A01);
                return jSONObjectA152;
            } catch (JSONException e) {
                e = e;
                cls = UGCAIProfileXMATProperties.class;
                str = "Failed to serialize UGCAIProfileXMATProperties to Json";
            }
        } else {
            if (!(this instanceof ServiceBookingLegalDisclaimerXMATProperties)) {
                if (this instanceof ParentApprovedUserAddedAdminTextProperties) {
                    ParentApprovedUserAddedAdminTextProperties parentApprovedUserAddedAdminTextProperties = (ParentApprovedUserAddedAdminTextProperties) this;
                    jSONObjectA152 = AnonymousClass001.A15();
                    try {
                        jSONObjectA152.put("is_wave_enabled", parentApprovedUserAddedAdminTextProperties.A00);
                        return jSONObjectA152;
                    } catch (JSONException e2) {
                        objArr = new Object[]{e2};
                        str2 = "ParentApprovedUserAddedAdminTextProperties";
                        strA00 = AbstractC165597oP.A00(333);
                    }
                } else {
                    if (this instanceof P2pPaymentRequestReminderProperties) {
                        P2pPaymentRequestReminderProperties p2pPaymentRequestReminderProperties = (P2pPaymentRequestReminderProperties) this;
                        JSONObject jSONObjectA153 = AnonymousClass001.A15();
                        try {
                            jSONObjectA153.put("request_fbid", p2pPaymentRequestReminderProperties.A00);
                            return jSONObjectA153;
                        } catch (JSONException e3) {
                            AbstractC19000nL.A05("P2pPaymentRequestReminderProperties", e3, "Failed to serialize payment request reminder to JSON");
                            return jSONObjectA153;
                        }
                    }
                    if (this instanceof P2BPrivacyDisclosureAdminTextProperties) {
                        P2BPrivacyDisclosureAdminTextProperties p2BPrivacyDisclosureAdminTextProperties = (P2BPrivacyDisclosureAdminTextProperties) this;
                        jSONObjectA152 = AnonymousClass001.A15();
                        try {
                            jSONObjectA152.put("p2b_privacy_disclosure_xmat_cta_text", p2BPrivacyDisclosureAdminTextProperties.A00);
                            return jSONObjectA152;
                        } catch (JSONException e4) {
                            e = e4;
                            cls = P2BPrivacyDisclosureAdminTextProperties.class;
                            str = "Failed to serialize P2BPrivacyDisclosureAdminTextProperties to Json";
                        }
                    } else {
                        if (!(this instanceof MessengerPagesMarkPaidProperties)) {
                            try {
                                if (this instanceof MessengerPageThreadActionSystemAddDetailsProperty) {
                                    MessengerPageThreadActionSystemAddDetailsProperty messengerPageThreadActionSystemAddDetailsProperty = (MessengerPageThreadActionSystemAddDetailsProperty) this;
                                    jSONObjectA15 = AnonymousClass001.A15();
                                    String str3 = messengerPageThreadActionSystemAddDetailsProperty.A01;
                                    if (str3 != null) {
                                        jSONObjectA15.put("interaction_type", str3);
                                        jSONObjectA15.put("interaction_id", messengerPageThreadActionSystemAddDetailsProperty.A00);
                                        return jSONObjectA15;
                                    }
                                } else {
                                    if (this instanceof MessengerNewPagesMarkAsPaidProperties) {
                                        MessengerNewPagesMarkAsPaidProperties messengerNewPagesMarkAsPaidProperties = (MessengerNewPagesMarkAsPaidProperties) this;
                                        JSONObject jSONObjectA154 = AnonymousClass001.A15();
                                        String str4 = messengerNewPagesMarkAsPaidProperties.A01;
                                        if (str4 != null) {
                                            jSONObjectA154.put("currency_code", str4);
                                        }
                                        String str5 = messengerNewPagesMarkAsPaidProperties.A02;
                                        if (str5 != null) {
                                            jSONObjectA154.put("detection_type", str5);
                                        }
                                        jSONObjectA154.put("cta_text", messengerNewPagesMarkAsPaidProperties.A00);
                                        return jSONObjectA154;
                                    }
                                    if (this instanceof MessengerFAQResponseResolutionSignalCollectionXMATProperties) {
                                        MessengerFAQResponseResolutionSignalCollectionXMATProperties messengerFAQResponseResolutionSignalCollectionXMATProperties = (MessengerFAQResponseResolutionSignalCollectionXMATProperties) this;
                                        jSONObjectA152 = AnonymousClass001.A15();
                                        try {
                                            jSONObjectA152.put("positive_cta_text", messengerFAQResponseResolutionSignalCollectionXMATProperties.A00);
                                            return jSONObjectA152;
                                        } catch (JSONException e5) {
                                            e = e5;
                                            cls = MessengerFAQResponseResolutionSignalCollectionXMATProperties.class;
                                            str = "Failed to serialize MessengerFAQResponseResolutionSignalCollectionXMATProperties to Json";
                                        }
                                    } else if (this instanceof MessengerCartInfoProperties) {
                                        MessengerCartInfoProperties messengerCartInfoProperties = (MessengerCartInfoProperties) this;
                                        jSONObjectA152 = AnonymousClass001.A15();
                                        try {
                                            jSONObjectA152.put("item_count", messengerCartInfoProperties.A00);
                                            CallToAction callToAction = messengerCartInfoProperties.A01;
                                            if (callToAction != null) {
                                                jSONObjectA152.put("call_to_action", AbstractC34427GQy.A01(callToAction));
                                                return jSONObjectA152;
                                            }
                                            return jSONObjectA152;
                                        } catch (JSONException e6) {
                                            objArr = new Object[]{e6};
                                            str2 = "MessengerCartInfoProperties";
                                            strA00 = "Failed to serialize cart info to JSON";
                                        }
                                    } else {
                                        if (this instanceof MessengerCallToActionProperties) {
                                            MessengerCallToActionProperties messengerCallToActionProperties = (MessengerCallToActionProperties) this;
                                            JSONObject jSONObjectA155 = AnonymousClass001.A15();
                                            try {
                                                jSONObjectA155.put("item_title", messengerCallToActionProperties.A01);
                                                jSONObjectA155.put("call_to_action", AbstractC34427GQy.A01(messengerCallToActionProperties.A00));
                                                return jSONObjectA155;
                                            } catch (JSONException e7) {
                                                C18960nH.A0J("MessengerCallToActionProperties", "Could not serialize to JSON", e7);
                                                return jSONObjectA155;
                                            }
                                        }
                                        if (this instanceof MentorshipProgramLeavePromptProperties) {
                                            MentorshipProgramLeavePromptProperties mentorshipProgramLeavePromptProperties = (MentorshipProgramLeavePromptProperties) this;
                                            JSONObject jSONObjectA156 = AnonymousClass001.A15();
                                            jSONObjectA156.put("mentorship_program_id", mentorshipProgramLeavePromptProperties.A01);
                                            jSONObjectA156.put("num_days_after_program_create", mentorshipProgramLeavePromptProperties.A00);
                                            return jSONObjectA156;
                                        }
                                        if (this instanceof MediaSubscriptionManageInfoProperties) {
                                            MediaSubscriptionManageInfoProperties mediaSubscriptionManageInfoProperties = (MediaSubscriptionManageInfoProperties) this;
                                            jSONObjectA152 = AnonymousClass001.A15();
                                            try {
                                                jSONObjectA152.put("page_name", mediaSubscriptionManageInfoProperties.A03);
                                                jSONObjectA152.put("page_profile_pic_url", mediaSubscriptionManageInfoProperties.A04);
                                                jSONObjectA152.put("ctas_json", AbstractC34427GQy.A03(mediaSubscriptionManageInfoProperties.A00));
                                                jSONObjectA152.put("collapsed_manage_description", mediaSubscriptionManageInfoProperties.A01);
                                                jSONObjectA152.put("message_state", mediaSubscriptionManageInfoProperties.A02);
                                                return jSONObjectA152;
                                            } catch (JSONException e8) {
                                                objArr = new Object[]{e8};
                                                str2 = "MediaSubscriptionManageInfoProperties";
                                                strA00 = "Failed to serialize MediaSubscriptionManageInfoProperties to JSON";
                                            }
                                        } else if (this instanceof LinkCTAAdminTextProperties) {
                                            LinkCTAAdminTextProperties linkCTAAdminTextProperties = (LinkCTAAdminTextProperties) this;
                                            jSONObjectA152 = AnonymousClass001.A15();
                                            try {
                                                jSONObjectA152.put("link_cta_xmat_primary_text", linkCTAAdminTextProperties.A04);
                                                jSONObjectA152.put("link_cta_xmat_cta_text", linkCTAAdminTextProperties.A01);
                                                jSONObjectA152.put("link_cta_xmat_cta_url", linkCTAAdminTextProperties.A02);
                                                jSONObjectA152.put("android_uri", linkCTAAdminTextProperties.A00);
                                                jSONObjectA152.put("identifier_name", linkCTAAdminTextProperties.A03);
                                                return jSONObjectA152;
                                            } catch (JSONException e9) {
                                                objArr = new Object[]{e9};
                                                str2 = "LinkCTAAdminTextProperties";
                                                strA00 = "Failed to serialize LinkCTAAdminTextProperties to JSON";
                                            }
                                        } else if (this instanceof LeadFormsOptOutAdminMessageProperties) {
                                            LeadFormsOptOutAdminMessageProperties leadFormsOptOutAdminMessageProperties = (LeadFormsOptOutAdminMessageProperties) this;
                                            jSONObjectA152 = AnonymousClass001.A15();
                                            try {
                                                jSONObjectA152.put("messenger_lead_form_opt_out_xmat_text", leadFormsOptOutAdminMessageProperties.A00);
                                                return jSONObjectA152;
                                            } catch (JSONException e10) {
                                                e = e10;
                                                cls = LeadFormsOptOutAdminMessageProperties.class;
                                                str = "Failed to serialize LeadFormsOptOutAdminMessageProperties to Json";
                                            }
                                        } else {
                                            if (!(this instanceof GrowthGenericAdminMessageProperties)) {
                                                ConfirmFriendRequestInfoProperties confirmFriendRequestInfoProperties = (ConfirmFriendRequestInfoProperties) this;
                                                JSONObject jSONObjectA157 = AnonymousClass001.A15();
                                                try {
                                                    jSONObjectA157.put("friend_request_recipient", confirmFriendRequestInfoProperties.A00);
                                                    jSONObjectA157.put("friend_request_sender", confirmFriendRequestInfoProperties.A01);
                                                    String str6 = confirmFriendRequestInfoProperties.A02;
                                                    if (str6 == null) {
                                                        str6 = null;
                                                    }
                                                    jSONObjectA157.put("friend_request_subtype", str6);
                                                    jSONObjectA157.put("subtype_title", confirmFriendRequestInfoProperties.A09);
                                                    jSONObjectA157.put("subtype_cta_title", confirmFriendRequestInfoProperties.A06);
                                                    jSONObjectA157.put("subtype_cta_url", confirmFriendRequestInfoProperties.A07);
                                                    jSONObjectA157.put("subtype_image_url", confirmFriendRequestInfoProperties.A08);
                                                    jSONObjectA157.put("icebreaker_type", confirmFriendRequestInfoProperties.A05);
                                                    jSONObjectA157.put("icebreaker_title", confirmFriendRequestInfoProperties.A04);
                                                    jSONObjectA157.put("icebreaker_subtitle", confirmFriendRequestInfoProperties.A03);
                                                    return jSONObjectA157;
                                                } catch (JSONException unused) {
                                                    return null;
                                                }
                                            }
                                            GrowthGenericAdminMessageProperties growthGenericAdminMessageProperties = (GrowthGenericAdminMessageProperties) this;
                                            jSONObjectA15 = AnonymousClass001.A15();
                                            JSONArray jSONArrayA02 = GrowthGenericAdminMessageProperties.A02(growthGenericAdminMessageProperties.A01);
                                            jSONObjectA15.putOpt("bump_type", growthGenericAdminMessageProperties.A02).putOpt("title", growthGenericAdminMessageProperties.A08).putOpt("description", growthGenericAdminMessageProperties.A05).putOpt("icon_uri", growthGenericAdminMessageProperties.A06).putOpt("image_uri", growthGenericAdminMessageProperties.A07).putOpt("facepile_ids", jSONArrayA02).putOpt("cta_title", growthGenericAdminMessageProperties.A03).putOpt("cta_uri", growthGenericAdminMessageProperties.A04).putOpt("is_two_way", Boolean.valueOf(growthGenericAdminMessageProperties.A09)).putOpt("conversation_starter", GrowthGenericAdminMessageProperties.A02(growthGenericAdminMessageProperties.A00));
                                        }
                                    }
                                }
                            } catch (JSONException unused2) {
                            }
                            return jSONObjectA15;
                        }
                        MessengerPagesMarkPaidProperties messengerPagesMarkPaidProperties = (MessengerPagesMarkPaidProperties) this;
                        jSONObjectA152 = AnonymousClass001.A15();
                        try {
                            jSONObjectA152.put("currency_code", messengerPagesMarkPaidProperties.A00);
                            return jSONObjectA152;
                        } catch (JSONException e11) {
                            objArr = new Object[]{e11};
                            str2 = "MessengerPagesMarkPaidProperties";
                            strA00 = "Failed to serialize MessengerPagesMarkPaidProperties to JSON";
                        }
                    }
                }
                AbstractC19000nL.A04(str2, strA00, objArr);
                return jSONObjectA152;
            }
            ServiceBookingLegalDisclaimerXMATProperties serviceBookingLegalDisclaimerXMATProperties = (ServiceBookingLegalDisclaimerXMATProperties) this;
            jSONObjectA152 = AnonymousClass001.A15();
            try {
                jSONObjectA152.put("service_booking_legal_disclaimer_admin_text", serviceBookingLegalDisclaimerXMATProperties.A00);
                return jSONObjectA152;
            } catch (JSONException e12) {
                e = e12;
                cls = ServiceBookingLegalDisclaimerXMATProperties.class;
                str = "Failed to serialize ServiceBookingLegalDisclaimerXMATProperties to Json";
            }
        }
        C18960nH.A05(cls, str, e);
        return jSONObjectA152;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
