package com.facebook.messaging.model.messages;

import android.os.Parcel;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.google.common.base.Objects;
import p000X.AbstractC34427GQy;
import p000X.AbstractC93744aC;
import p000X.C18960nH;
import p000X.C34471GUa;
import p000X.ECH;
import p000X.InterfaceC36415HRq;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MessengerCallToActionProperties extends GenericAdminMessageExtensibleData {
    public static final InterfaceC36415HRq CREATOR = new C34471GUa(6);
    public CallToAction A00;
    public String A01;

    public static MessengerCallToActionProperties A00(String str, String str2) {
        CallToAction callToActionA00;
        try {
            callToActionA00 = AbstractC34427GQy.A00(ECH.A0m(str2));
        } catch (Exception e) {
            C18960nH.A0J("MessengerCallToActionProperties", "Could not parse ctaString", e);
            callToActionA00 = null;
        }
        MessengerCallToActionProperties messengerCallToActionProperties = new MessengerCallToActionProperties();
        messengerCallToActionProperties.A01 = str;
        messengerCallToActionProperties.A00 = callToActionA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return messengerCallToActionProperties;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof MessengerCallToActionProperties)) {
            return false;
        }
        MessengerCallToActionProperties messengerCallToActionProperties = (MessengerCallToActionProperties) obj;
        return Objects.equal(this.A01, messengerCallToActionProperties.A01) && Objects.equal(this.A00, messengerCallToActionProperties.A00);
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A01, AbstractC34427GQy.A01(this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeParcelable(this.A00, i);
    }
}
