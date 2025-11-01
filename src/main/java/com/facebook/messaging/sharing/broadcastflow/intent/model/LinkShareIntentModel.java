package com.facebook.messaging.sharing.broadcastflow.intent.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Patterns;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.EnumC32463FLf;
import p000X.GUZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class LinkShareIntentModel implements BroadcastFlowIntentModel {
    public static final Parcelable.Creator CREATOR = GUZ.A01(52);
    public NavigationTrigger A00;
    public EnumC32463FLf A01;
    public String A02;
    public String A03;
    public String A04;

    public LinkShareIntentModel(NavigationTrigger navigationTrigger, EnumC32463FLf enumC32463FLf, String str) {
        C24750yX.A0J(navigationTrigger, enumC32463FLf);
        this.A04 = str;
        this.A02 = null;
        this.A00 = navigationTrigger;
        this.A01 = enumC32463FLf;
        this.A03 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel
    public String AYy() {
        return "LINK_SHARE";
    }

    @Override // com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel
    public NavigationTrigger B1c() {
        return this.A00;
    }

    @Override // com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel
    public EnumC32463FLf BDW() {
        return this.A01;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel
    public boolean isValid() {
        return C18O.A1V(this.A04, Patterns.WEB_URL);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A04);
        parcel.writeString(this.A02);
        parcel.writeParcelable(this.A00, i);
        C18N.A1D(parcel, this.A01);
        parcel.writeString(this.A03);
    }
}
