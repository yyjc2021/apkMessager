package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.Html;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GroupPaymentInfoProperties;
import com.facebook.messaging.model.messages.InstantGameInfoProperties;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Jvr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42124Jvr implements Parcelable.Creator, InterfaceC36415HRq {

    /* renamed from: $t */
    public final int f2302$t;

    public C42124Jvr(int i) {
        this.f2302$t = i;
    }

    @Override // p000X.InterfaceC36415HRq
    public /* bridge */ /* synthetic */ GenericAdminMessageExtensibleData AKS(Map map) throws JSONException {
        String str;
        String string;
        String string2;
        String string3;
        String string4;
        C45909LmF c45909LmFA01;
        MJ7 mj7;
        C58462jc c58462jcA00;
        boolean zBooleanValue;
        String string5;
        JSONObject jSONObjectA18;
        switch (this.f2302$t) {
            case 0:
                String string6 = "";
                ImmutableList immutableListA03 = null;
                try {
                    jSONObjectA18 = C18N.A18(AnonymousClass001.A0c("group_payment_request", map));
                    String strA0c = AnonymousClass001.A0c("content", map);
                    string = strA0c != null ? Html.fromHtml(strA0c).toString() : "";
                } catch (JSONException e) {
                    e = e;
                    str = "";
                    string = "";
                }
                try {
                    zBooleanValue = Boolean.valueOf(AnonymousClass001.A0c("is_last_action", map)).booleanValue();
                    try {
                        string5 = jSONObjectA18.getString("id");
                        try {
                            c45909LmFA01 = GroupPaymentInfoProperties.A01(jSONObjectA18.getJSONObject("amount"));
                        } catch (JSONException e2) {
                            e = e2;
                            str = "";
                            string2 = null;
                            string3 = null;
                            string4 = null;
                            c45909LmFA01 = null;
                            mj7 = null;
                        }
                    } catch (JSONException e3) {
                        e = e3;
                        str = "";
                        string2 = null;
                        string3 = null;
                        string4 = null;
                        c45909LmFA01 = null;
                        mj7 = null;
                        c58462jcA00 = null;
                    }
                    try {
                        mj7 = (MJ7) EnumHelper.A00(jSONObjectA18.getString("request_status"), MJ7.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                        try {
                            string6 = jSONObjectA18.getString("memo_text");
                            string4 = jSONObjectA18.has("theme_id") ? jSONObjectA18.getString("theme_id") : null;
                            try {
                                string3 = jSONObjectA18.has("theme_name") ? jSONObjectA18.getString("theme_name") : null;
                                try {
                                    string2 = jSONObjectA18.has("gift_type") ? jSONObjectA18.getString("gift_type") : null;
                                    try {
                                        c58462jcA00 = GroupPaymentInfoProperties.A00(jSONObjectA18.getJSONObject("requester"));
                                        try {
                                            immutableListA03 = GroupPaymentInfoProperties.A03(jSONObjectA18.getJSONArray("individual_requests"));
                                            str = string6;
                                        } catch (JSONException e4) {
                                            e = e4;
                                            str = string6;
                                            string6 = string5;
                                            AbstractC19000nL.A04("GroupPaymentInfoProperties", "Failed to parse group payment request JSON", e);
                                            string5 = string6;
                                            return GroupPaymentInfoProperties.A02(mj7, c58462jcA00, c45909LmFA01, immutableListA03, string5, string, str, string4, string3, string2, zBooleanValue);
                                        }
                                    } catch (JSONException e5) {
                                        e = e5;
                                        str = string6;
                                        c58462jcA00 = null;
                                    }
                                } catch (JSONException e6) {
                                    e = e6;
                                    str = string6;
                                    string2 = null;
                                    c58462jcA00 = null;
                                }
                            } catch (JSONException e7) {
                                e = e7;
                                str = string6;
                                string2 = null;
                                string3 = null;
                                c58462jcA00 = null;
                            }
                        } catch (JSONException e8) {
                            e = e8;
                            str = string6;
                            string2 = null;
                            string3 = null;
                            string4 = null;
                            c58462jcA00 = null;
                        }
                    } catch (JSONException e9) {
                        e = e9;
                        str = "";
                        string2 = null;
                        string3 = null;
                        string4 = null;
                        mj7 = null;
                        c58462jcA00 = null;
                        string6 = string5;
                        AbstractC19000nL.A04("GroupPaymentInfoProperties", "Failed to parse group payment request JSON", e);
                        string5 = string6;
                        return GroupPaymentInfoProperties.A02(mj7, c58462jcA00, c45909LmFA01, immutableListA03, string5, string, str, string4, string3, string2, zBooleanValue);
                    }
                } catch (JSONException e10) {
                    e = e10;
                    str = "";
                    string2 = null;
                    string3 = null;
                    string4 = null;
                    c45909LmFA01 = null;
                    mj7 = null;
                    c58462jcA00 = null;
                    zBooleanValue = false;
                    AbstractC19000nL.A04("GroupPaymentInfoProperties", "Failed to parse group payment request JSON", e);
                    string5 = string6;
                    return GroupPaymentInfoProperties.A02(mj7, c58462jcA00, c45909LmFA01, immutableListA03, string5, string, str, string4, string3, string2, zBooleanValue);
                }
                return GroupPaymentInfoProperties.A02(mj7, c58462jcA00, c45909LmFA01, immutableListA03, string5, string, str, string4, string3, string2, zBooleanValue);
            case 1:
                return InstantGameInfoProperties.A00(C8ZK.A00(AnonymousClass001.A0c("leaderboard_moment", map)), InstantGameInfoProperties.A01(AnonymousClass001.A0c("leaderboard", map)), InstantGameInfoProperties.A01(AnonymousClass001.A0c("leaderboard_json", map)), AbstractC93744aC.A0t("game_id", map), AbstractC93744aC.A0t("update_type", map), AbstractC93744aC.A0t("game_name", map), AbstractC93744aC.A0t("game_icon", map), AbstractC93744aC.A0t("score", map), AbstractC93744aC.A0t("collapsed_text", map), AbstractC93744aC.A0t("expanded_text", map), AbstractC93744aC.A0t("custom_image_url", map), AbstractC93744aC.A0t("cta_title", map), AbstractC93744aC.A0t("cta_url", map), AbstractC93744aC.A0t("template_id", map));
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC36415HRq
    public /* bridge */ /* synthetic */ GenericAdminMessageExtensibleData ANt(JSONObject jSONObject) throws JSONException {
        ImmutableList immutableListA02;
        switch (this.f2302$t) {
            case 0:
                try {
                    String string = jSONObject.getString("id");
                    String string2 = jSONObject.getString("content");
                    return GroupPaymentInfoProperties.A02((MJ7) EnumHelper.A00(jSONObject.getString("request_status"), MJ7.UNSET_OR_UNRECOGNIZED_ENUM_VALUE), GroupPaymentInfoProperties.A00(jSONObject.getJSONObject("requester")), GroupPaymentInfoProperties.A01(jSONObject.getJSONObject("amount")), GroupPaymentInfoProperties.A03(jSONObject.getJSONArray("individual_requests")), string, string2, jSONObject.getString("memo_text"), jSONObject.has("theme_id") ? jSONObject.getString("theme_id") : null, jSONObject.has("theme_name") ? jSONObject.getString("theme_name") : null, jSONObject.has("gift_type") ? jSONObject.getString("gift_type") : null, jSONObject.getBoolean("is_last_action"));
                } catch (JSONException e) {
                    AbstractC19000nL.A04("GroupPaymentInfoProperties", "Failed to deserialize GroupPaymentInfoProperties from JSON", e);
                    return null;
                }
            case 1:
                try {
                    String string3 = jSONObject.getString("game_id");
                    String string4 = jSONObject.getString("update_type");
                    String strOptString = jSONObject.optString("game_name");
                    String strOptString2 = jSONObject.optString("game_icon");
                    String strOptString3 = jSONObject.optString("score");
                    String strOptString4 = jSONObject.optString("leaderboard");
                    String strOptString5 = jSONObject.optString("leaderboard_json");
                    String strOptString6 = jSONObject.optString("collapsed_text");
                    String strOptString7 = jSONObject.optString("expanded_text");
                    String strOptString8 = jSONObject.optString("custom_image_url");
                    String strOptString9 = jSONObject.optString("cta_title");
                    String strOptString10 = jSONObject.optString("cta_url");
                    String strOptString11 = jSONObject.optString("leaderboard_moment");
                    String strOptString12 = jSONObject.optString("template_id");
                    ImmutableList immutableListA022 = null;
                    if (Platform.stringIsNullOrEmpty(strOptString4)) {
                        immutableListA02 = null;
                    } else {
                        try {
                            immutableListA02 = InstantGameInfoProperties.A02(new JSONArray(strOptString4));
                        } catch (JSONException unused) {
                        }
                    }
                    if (!Platform.stringIsNullOrEmpty(strOptString5)) {
                        try {
                            immutableListA022 = InstantGameInfoProperties.A02(new JSONArray(strOptString5));
                        } catch (JSONException unused2) {
                        }
                    }
                    return InstantGameInfoProperties.A00(C8ZK.A00(strOptString11), immutableListA02, immutableListA022, string3, string4, strOptString, strOptString2, strOptString3, strOptString6, strOptString7, strOptString8, strOptString9, strOptString10, strOptString12);
                } catch (JSONException unused3) {
                    return null;
                }
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) throws JSONException {
        ImmutableList immutableListA02;
        ImmutableList immutableListA03;
        switch (this.f2302$t) {
            case 0:
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                C45909LmF c45909LmF = (C45909LmF) NQ3.A01(parcel);
                MJ7 mj7 = (MJ7) C51T.A06(parcel, MJ7.class);
                String string6 = parcel.readString();
                C58462jc c58462jc = (C58462jc) NQ3.A01(parcel);
                try {
                    immutableListA03 = GroupPaymentInfoProperties.A03(new JSONArray(parcel.readString()));
                } catch (Exception e) {
                    AbstractC19000nL.A04("GroupPaymentInfoProperties", "Failed to parse individual requests string", e);
                    immutableListA03 = null;
                }
                GroupPaymentInfoProperties groupPaymentInfoPropertiesA02 = GroupPaymentInfoProperties.A02(mj7, c58462jc, c45909LmF, immutableListA03, string, string2, string6, string3, string4, string5, AbstractC93754aD.A1V(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                return groupPaymentInfoPropertiesA02;
            case 1:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                String string17 = parcel.readString();
                String string18 = parcel.readString();
                String string19 = parcel.readString();
                String string20 = parcel.readString();
                ImmutableList immutableListA022 = null;
                if (Platform.stringIsNullOrEmpty(string12)) {
                    immutableListA02 = null;
                } else {
                    try {
                        immutableListA02 = InstantGameInfoProperties.A02(new JSONArray(string12));
                    } catch (JSONException unused) {
                    }
                }
                if (!Platform.stringIsNullOrEmpty(string13)) {
                    try {
                        immutableListA022 = InstantGameInfoProperties.A02(new JSONArray(string13));
                    } catch (JSONException unused2) {
                    }
                }
                InstantGameInfoProperties instantGameInfoPropertiesA00 = InstantGameInfoProperties.A00(C8ZK.A00(string19), immutableListA02, immutableListA022, string7, string8, string9, string10, string11, string14, string15, string16, string17, string18, string20);
                synchronized (AnonymousClass085.A00) {
                }
                return instantGameInfoPropertiesA00;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f2302$t) {
            case 0:
                return new GroupPaymentInfoProperties[i];
            case 1:
                return new InstantGameInfoProperties[i];
            default:
                return C18N.A1Z();
        }
    }
}
