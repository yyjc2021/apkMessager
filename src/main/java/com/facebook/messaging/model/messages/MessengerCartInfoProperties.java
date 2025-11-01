package com.facebook.messaging.model.messages;

import android.os.Parcel;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.google.common.base.Objects;
import p000X.AbstractC19000nL;
import p000X.AbstractC34427GQy;
import p000X.AbstractC93744aC;
import p000X.C34471GUa;
import p000X.ECH;
import p000X.InterfaceC36415HRq;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MessengerCartInfoProperties extends GenericAdminMessageExtensibleData {
    public static final InterfaceC36415HRq CREATOR = new C34471GUa(7);
    public int A00;
    public CallToAction A01;

    public static MessengerCartInfoProperties A00(String str, String str2) throws NumberFormatException {
        CallToAction callToActionA00;
        if (str2 != null) {
            try {
                callToActionA00 = AbstractC34427GQy.A00(ECH.A0m(str2));
            } catch (Exception e) {
                AbstractC19000nL.A04("MessengerCartInfoProperties", "Failed to convert JSON to CallToAction", e);
            }
        } else {
            callToActionA00 = null;
        }
        int i = Integer.parseInt(str);
        MessengerCartInfoProperties messengerCartInfoProperties = new MessengerCartInfoProperties();
        messengerCartInfoProperties.A00 = i;
        messengerCartInfoProperties.A01 = callToActionA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return messengerCartInfoProperties;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof MessengerCartInfoProperties)) {
            return false;
        }
        MessengerCartInfoProperties messengerCartInfoProperties = (MessengerCartInfoProperties) obj;
        return Objects.equal(Integer.valueOf(this.A00), Integer.valueOf(messengerCartInfoProperties.A00)) && Objects.equal(this.A01, messengerCartInfoProperties.A01);
    }

    public int hashCode() {
        CallToAction callToAction = this.A01;
        return AbstractC93744aC.A03(Integer.valueOf(this.A00), callToAction == null ? null : AbstractC34427GQy.A01(callToAction));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeParcelable(this.A01, i);
    }
}
