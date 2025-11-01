package com.facebook.messaging.sharing.broadcastflow.intent.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.broadcastflow.model.ContactShareModel;
import p000X.C24750yX;
import p000X.EnumC32463FLf;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class ContactShareIntentModel implements BroadcastFlowIntentModel {
    public static final Parcelable.Creator CREATOR = GUZ.A01(46);
    public NavigationTrigger A00;
    public ContactShareModel A01;
    public String A02;

    @Override // com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel
    public String AYy() {
        return "CONTACT_SHARE";
    }

    @Override // com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel
    public NavigationTrigger B1c() {
        return this.A00;
    }

    @Override // com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel
    public EnumC32463FLf BDW() {
        return EnumC32463FLf.A0A;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel
    public boolean isValid() {
        String str;
        ContactShareModel contactShareModel = this.A01;
        String str2 = contactShareModel.A01;
        return (str2 == null || str2.length() == 0 || (str = contactShareModel.A02) == null || str.length() == 0) ? false : true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A02);
    }
}
