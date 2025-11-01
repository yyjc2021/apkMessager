package com.facebook.messaging.sharing.broadcastflow.intent.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import p000X.C0JW;
import p000X.C0RG;
import p000X.C18M;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C52N;
import p000X.EnumC32463FLf;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class ForwardIntentModel extends C0JW implements BroadcastFlowIntentModel {
    public static final Parcelable.Creator CREATOR = GUZ.A01(49);
    public Message A00;
    public NavigationTrigger A01;
    public String A02;

    @Override // com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel
    public String AYy() {
        return C18M.A00(725);
    }

    @Override // com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel
    public NavigationTrigger B1c() {
        return this.A01;
    }

    @Override // com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel
    public EnumC32463FLf BDW() {
        return C24750yX.areEqual(this.A01.A05, C52N.A00(C0RG.A0e)) ? EnumC32463FLf.A0B : EnumC32463FLf.A0A;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ForwardIntentModel) {
                ForwardIntentModel forwardIntentModel = (ForwardIntentModel) obj;
                if (!C24750yX.areEqual(this.A00, forwardIntentModel.A00) || !C24750yX.areEqual(this.A01, forwardIntentModel.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    @Override // com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel
    public boolean isValid() {
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A01, i);
    }
}
