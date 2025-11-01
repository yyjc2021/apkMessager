package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GroupPollingInfoProperties;
import com.facebook.messaging.model.messages.MessagingOffersReminderAdminTextProperties;
import com.facebook.messaging.model.messages.MessengerCallLogProperties;
import com.facebook.messaging.model.messages.P2BSellerReviewPostSubmissionAdminTextProperties;
import com.facebook.messaging.model.messages.PaymentsSupportCaseProperties;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class A7A implements Parcelable.Creator, InterfaceC36415HRq {

    /* renamed from: $t */
    public final int f719$t;

    public A7A(int i) {
        this.f719$t = i;
    }

    @Override // p000X.InterfaceC36415HRq
    public /* bridge */ /* synthetic */ GenericAdminMessageExtensibleData AKS(Map map) throws JSONException {
        String str;
        String string;
        boolean z;
        boolean zEquals;
        String string2;
        switch (this.f719$t) {
            case 0:
                String string3 = "";
                int i = -1;
                boolean z2 = false;
                try {
                    Object obj = map.get("question_json");
                    Preconditions.checkNotNull(obj);
                    JSONObject jSONObjectA18 = C18N.A18((String) obj);
                    string2 = jSONObjectA18.getString("id");
                    try {
                        string = jSONObjectA18.getString("text");
                        try {
                            i = jSONObjectA18.getInt("total_count");
                            z = jSONObjectA18.getBoolean("viewer_has_voted");
                            try {
                                string3 = jSONObjectA18.getJSONArray("options").toString();
                                zEquals = "MOST_LIKELY_TO".equals(jSONObjectA18.getString("question_type"));
                                try {
                                    z2 = jSONObjectA18.getBoolean("is_closed");
                                    str = string3;
                                } catch (JSONException e) {
                                    e = e;
                                    str = string3;
                                    string3 = string2;
                                    AbstractC19000nL.A04("GroupPollingInfoProperties", "Failed to parse question JSON from untyped data", e);
                                    string2 = string3;
                                    return GroupPollingInfoProperties.A00(string2, string, str, i, z, zEquals, z2);
                                }
                            } catch (JSONException e2) {
                                e = e2;
                                zEquals = false;
                                str = string3;
                                string3 = string2;
                                AbstractC19000nL.A04("GroupPollingInfoProperties", "Failed to parse question JSON from untyped data", e);
                                string2 = string3;
                                return GroupPollingInfoProperties.A00(string2, string, str, i, z, zEquals, z2);
                            }
                        } catch (JSONException e3) {
                            e = e3;
                            z = false;
                        }
                    } catch (JSONException e4) {
                        e = e4;
                        string = "";
                        z = false;
                        zEquals = false;
                        string3 = string2;
                        str = string;
                    }
                } catch (JSONException e5) {
                    e = e5;
                    str = "";
                    string = "";
                    z = false;
                    zEquals = false;
                }
                return GroupPollingInfoProperties.A00(string2, string, str, i, z, zEquals, z2);
            case 1:
                return new MessagingOffersReminderAdminTextProperties(AnonymousClass001.A0c("offer_id", map), AnonymousClass001.A0c("cta_text", map));
            case 2:
                String strA0c = AnonymousClass001.A0c("call_duration", map);
                H5C h5cA01 = MessengerCallLogProperties.A01(AnonymousClass001.A0c("call_capture_attachments", map));
                ImmutableMap immutableMapA03 = MessengerCallLogProperties.A03(AnonymousClass001.A0c("participant_app_ids_json", map));
                return MessengerCallLogProperties.A00(h5cA01, MessengerCallLogProperties.A02(AnonymousClass001.A0c("missed_call_participant_ids", map)), immutableMapA03, AbstractC93744aC.A0t("event", map), AbstractC93744aC.A0t("caller_id", map), AbstractC93744aC.A0t("callee_id", map), AbstractC93744aC.A0t("conference_name", map), AbstractC93744aC.A0t("server_info", map), strA0c != null ? Long.parseLong(strA0c) : 0L, ConstantsKt.CAMERA_ID_BACK.equals(map.get("video")));
            case 3:
                return new P2BSellerReviewPostSubmissionAdminTextProperties(AnonymousClass001.A0c("order_id", map), AnonymousClass001.A0c("seller_review_xmat_edit_cta_text", map));
            case 4:
                return new PaymentsSupportCaseProperties(Boolean.valueOf(Boolean.parseBoolean(AnonymousClass001.A0c("is_enabled", map))), AbstractC93744aC.A0t("order_id", map), AbstractC93744aC.A0t("order_item_id", map), AbstractC93744aC.A0t("text", map), AbstractC93744aC.A0t("link_text", map));
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC36415HRq
    public /* bridge */ /* synthetic */ GenericAdminMessageExtensibleData ANt(JSONObject jSONObject) throws JSONException {
        Class cls;
        String str;
        String string;
        switch (this.f719$t) {
            case 0:
                try {
                    return GroupPollingInfoProperties.A00(jSONObject.getString("id"), jSONObject.getString("text"), jSONObject.getString("options"), jSONObject.getInt("total_count"), jSONObject.getBoolean("viewer_has_voted"), "MOST_LIKELY_TO".equals(jSONObject.getString("question_type")), jSONObject.getBoolean("is_closed"));
                } catch (JSONException e) {
                    AbstractC19000nL.A04("GroupPollingInfoProperties", "Failed to deserialize GroupPollingInfoProperties from JSON", e);
                    return null;
                }
            case 1:
                try {
                    return new MessagingOffersReminderAdminTextProperties(jSONObject.getString("offer_id"), jSONObject.getString("cta_text"));
                } catch (JSONException e2) {
                    e = e2;
                    cls = MessagingOffersReminderAdminTextProperties.class;
                    str = "Failed to deserialize MessagingOffersReminderAdminTextProperties from Json";
                    break;
                }
            case 2:
                try {
                    string = jSONObject.getString("missed_call_participant_ids");
                } catch (JSONException e3) {
                    AbstractC19000nL.A04("MessengerCallLogProperties", "Failed to get missed call participant IDs from JSON", e3);
                    string = null;
                }
                try {
                    String string2 = jSONObject.getString("event");
                    String string3 = jSONObject.getString("caller_id");
                    String string4 = jSONObject.getString("callee_id");
                    String string5 = jSONObject.getString("conference_name");
                    String string6 = jSONObject.getString("server_info");
                    boolean z = jSONObject.getBoolean("video");
                    return MessengerCallLogProperties.A00(MessengerCallLogProperties.A01(jSONObject.getString("call_capture_attachments")), MessengerCallLogProperties.A02(string), MessengerCallLogProperties.A03(jSONObject.getString("participant_app_ids_json")), string2, string3, string4, string5, string6, jSONObject.getLong("call_duration"), z);
                } catch (JSONException e4) {
                    AbstractC19000nL.A04("MessengerCallLogProperties", "Failed to deserialize from JSON", e4);
                    return null;
                }
            case 3:
                try {
                    return new P2BSellerReviewPostSubmissionAdminTextProperties(jSONObject.getString("order_id"), jSONObject.getString("seller_review_xmat_edit_cta_text"));
                } catch (JSONException e5) {
                    e = e5;
                    cls = P2BSellerReviewPostSubmissionAdminTextProperties.class;
                    str = "Failed to deserialize P2BSellerReviewPostSubmissionAdminTextProperties from Json";
                    break;
                }
            case 4:
                try {
                    return new PaymentsSupportCaseProperties(Boolean.valueOf(jSONObject.getBoolean("is_enabled")), jSONObject.getString("order_id"), jSONObject.getString("order_item_id"), jSONObject.getString("text"), jSONObject.getString("link_text"));
                } catch (JSONException unused) {
                    return null;
                }
            default:
                return null;
        }
        C18960nH.A05(cls, str, e);
        return null;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Object paymentsSupportCaseProperties;
        switch (this.f719$t) {
            case 0:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Preconditions.checkNotNull(string2);
                paymentsSupportCaseProperties = GroupPollingInfoProperties.A00(string, string2, parcel.readString(), parcel.readInt(), AnonymousClass001.A1N(parcel.readByte()), AnonymousClass001.A1N(parcel.readByte()), parcel.readByte() != 0);
                Preconditions.checkNotNull(paymentsSupportCaseProperties);
                break;
            case 1:
                paymentsSupportCaseProperties = new MessagingOffersReminderAdminTextProperties(parcel.readString(), parcel.readString());
                break;
            case 2:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                boolean zA0L = C51T.A0L(parcel);
                long j = parcel.readLong();
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                paymentsSupportCaseProperties = MessengerCallLogProperties.A00(MessengerCallLogProperties.A01(string8), MessengerCallLogProperties.A02(parcel.readString()), MessengerCallLogProperties.A03(string9), string3, string4, string5, string6, string7, j, zA0L);
                break;
            case 3:
                paymentsSupportCaseProperties = new P2BSellerReviewPostSubmissionAdminTextProperties(parcel.readString(), parcel.readString());
                break;
            case 4:
                paymentsSupportCaseProperties = new PaymentsSupportCaseProperties(Boolean.valueOf(Boolean.parseBoolean(parcel.readString())), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                break;
            default:
                return null;
        }
        synchronized (AnonymousClass085.A00) {
        }
        return paymentsSupportCaseProperties;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f719$t) {
            case 0:
                return new GroupPollingInfoProperties[i];
            case 1:
                return new MessagingOffersReminderAdminTextProperties[i];
            case 2:
                return new MessengerCallLogProperties[i];
            case 3:
                return new P2BSellerReviewPostSubmissionAdminTextProperties[i];
            case 4:
                return new PaymentsSupportCaseProperties[i];
            default:
                return C18N.A1Z();
        }
    }
}
