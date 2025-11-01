package com.facebookpay.cardptt;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.fbpay.ptt.interfaces.Sensitive;
import com.fbpay.ptt.interfaces.SerializedName;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165597oP;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22363AkO;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes9.dex */
public final class CardPttPayload {

    @SerializedName("app_id")
    public final String appId;

    @SerializedName("auth_ticket_type")
    public final String authTicketType;

    @SerializedName("caps")
    public List caps;

    @SerializedName("credit_card")
    @Sensitive
    public final String cardNumber;

    @SerializedName("credential_id")
    public final String credId;

    @SerializedName("csc")
    @Sensitive
    public final String csc;

    @SerializedName("device_id")
    public final String deviceId;

    @SerializedName("expiry_month")
    public final String expiryMonth;

    @SerializedName("expiry_year")
    public final String expiryYear;

    @SerializedName("first_name")
    public final String firstName;

    @SerializedName("last_name")
    public final String lastName;

    @SerializedName(DevicePkeKeypairStoreImplKt.PUBLIC_KEY_JSON_KEY)
    public final String publicKey;

    public /* synthetic */ CardPttPayload(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, (i & 256) != 0 ? null : str9, (i & 512) != 0 ? null : str10, (i & 1024) != 0 ? null : str11, (i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0 ? null : list);
    }

    public static /* synthetic */ CardPttPayload copy$default(CardPttPayload cardPttPayload, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cardPttPayload.deviceId;
        }
        if ((i & 2) != 0) {
            str2 = cardPttPayload.appId;
        }
        if ((i & 4) != 0) {
            str3 = cardPttPayload.firstName;
        }
        if ((i & 8) != 0) {
            str4 = cardPttPayload.lastName;
        }
        if ((i & 16) != 0) {
            str5 = cardPttPayload.cardNumber;
        }
        if ((i & 32) != 0) {
            str6 = cardPttPayload.csc;
        }
        if ((i & 64) != 0) {
            str7 = cardPttPayload.expiryMonth;
        }
        if ((i & 128) != 0) {
            str8 = cardPttPayload.expiryYear;
        }
        if ((i & 256) != 0) {
            str9 = cardPttPayload.publicKey;
        }
        if ((i & 512) != 0) {
            str10 = cardPttPayload.credId;
        }
        if ((i & 1024) != 0) {
            str11 = cardPttPayload.authTicketType;
        }
        if ((i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
            list = cardPttPayload.caps;
        }
        return cardPttPayload.copy(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, list);
    }

    public final String component1() {
        return this.deviceId;
    }

    public final String component10() {
        return this.credId;
    }

    public final String component11() {
        return this.authTicketType;
    }

    public final List component12() {
        return this.caps;
    }

    public final String component2() {
        return this.appId;
    }

    public final String component3() {
        return this.firstName;
    }

    public final String component4() {
        return this.lastName;
    }

    public final String component5() {
        return this.cardNumber;
    }

    public final String component6() {
        return this.csc;
    }

    public final String component7() {
        return this.expiryMonth;
    }

    public final String component8() {
        return this.expiryYear;
    }

    public final String component9() {
        return this.publicKey;
    }

    public final CardPttPayload copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List list) {
        C24750yX.A0G(str, 0);
        AbstractC22363AkO.A0u(1, str2, str5, str6, str7);
        C24750yX.A0G(str8, 7);
        return new CardPttPayload(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, list);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CardPttPayload) {
                CardPttPayload cardPttPayload = (CardPttPayload) obj;
                if (!C24750yX.areEqual(this.deviceId, cardPttPayload.deviceId) || !C24750yX.areEqual(this.appId, cardPttPayload.appId) || !C24750yX.areEqual(this.firstName, cardPttPayload.firstName) || !C24750yX.areEqual(this.lastName, cardPttPayload.lastName) || !C24750yX.areEqual(this.cardNumber, cardPttPayload.cardNumber) || !C24750yX.areEqual(this.csc, cardPttPayload.csc) || !C24750yX.areEqual(this.expiryMonth, cardPttPayload.expiryMonth) || !C24750yX.areEqual(this.expiryYear, cardPttPayload.expiryYear) || !C24750yX.areEqual(this.publicKey, cardPttPayload.publicKey) || !C24750yX.areEqual(this.credId, cardPttPayload.credId) || !C24750yX.areEqual(this.authTicketType, cardPttPayload.authTicketType) || !C24750yX.areEqual(this.caps, cardPttPayload.caps)) {
                }
            }
            return false;
        }
        return true;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAuthTicketType() {
        return this.authTicketType;
    }

    public final List getCaps() {
        return this.caps;
    }

    public final String getCardNumber() {
        return this.cardNumber;
    }

    public final String getCredId() {
        return this.credId;
    }

    public final String getCsc() {
        return this.csc;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getExpiryMonth() {
        return this.expiryMonth;
    }

    public final String getExpiryYear() {
        return this.expiryYear;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getPublicKey() {
        return this.publicKey;
    }

    public int hashCode() {
        return ((((((AnonymousClass001.A04(this.expiryYear, AnonymousClass001.A04(this.expiryMonth, AnonymousClass001.A04(this.csc, AnonymousClass001.A04(this.cardNumber, (((AnonymousClass001.A04(this.appId, AbstractC93734aB.A03(this.deviceId)) + C18P.A05(this.firstName)) * 31) + C18P.A05(this.lastName)) * 31)))) + C18P.A05(this.publicKey)) * 31) + C18P.A05(this.credId)) * 31) + C18P.A05(this.authTicketType)) * 31) + AbstractC93734aB.A02(this.caps);
    }

    public final void setCaps(List list) {
        this.caps = list;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CardPttPayload(deviceId=");
        sbA0k.append(this.deviceId);
        sbA0k.append(", appId=");
        sbA0k.append(this.appId);
        sbA0k.append(AbstractC165597oP.A00(59));
        sbA0k.append(this.firstName);
        sbA0k.append(", lastName=");
        sbA0k.append(this.lastName);
        sbA0k.append(", cardNumber=");
        sbA0k.append(this.cardNumber);
        sbA0k.append(", csc=");
        sbA0k.append(this.csc);
        sbA0k.append(", expiryMonth=");
        sbA0k.append(this.expiryMonth);
        sbA0k.append(", expiryYear=");
        sbA0k.append(this.expiryYear);
        sbA0k.append(", publicKey=");
        sbA0k.append(this.publicKey);
        sbA0k.append(", credId=");
        sbA0k.append(this.credId);
        sbA0k.append(", authTicketType=");
        sbA0k.append(this.authTicketType);
        sbA0k.append(", caps=");
        return AnonymousClass001.A0a(this.caps, sbA0k);
    }

    public CardPttPayload(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List list) {
        C18P.A1I(str, str2);
        C24750yX.A0G(str5, 5);
        AbstractC22361AkM.A0z(6, str6, str7, str8);
        this.deviceId = str;
        this.appId = str2;
        this.firstName = str3;
        this.lastName = str4;
        this.cardNumber = str5;
        this.csc = str6;
        this.expiryMonth = str7;
        this.expiryYear = str8;
        this.publicKey = str9;
        this.credId = str10;
        this.authTicketType = str11;
        this.caps = list;
    }
}
