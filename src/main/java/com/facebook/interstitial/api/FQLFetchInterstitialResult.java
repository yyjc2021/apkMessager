package com.facebook.interstitial.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.base.MoreObjects;
import p000X.C24750yX;
import p000X.C58577TWh;
import p000X.InterfaceC50833Of3;
import p000X.InterfaceC58382jU;
import p000X.InterfaceC76453fL;
import redex.C$StoreFenceHelper;

@AutoGenJsonSerializer
@JsonSerialize(using = FQLFetchInterstitialResultSerializer.class)
/* loaded from: classes9.dex */
public final class FQLFetchInterstitialResult implements Parcelable, InterfaceC76453fL {
    public static final Parcelable.Creator CREATOR = new C58577TWh(2);

    @JsonProperty("rank")
    public int rank = -1;

    @JsonProperty("nux_id")
    public String nuxID = "";

    @JsonProperty("nux_data")
    public Parcelable data = null;

    @JsonProperty("fetchTimeMs")
    public long fetchTimeMs = 0;

    public FQLFetchInterstitialResult() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC76453fL
    public long AG8() {
        return this.fetchTimeMs;
    }

    @Override // p000X.InterfaceC76453fL
    public int Ay6() {
        return 0;
    }

    @Override // p000X.InterfaceC76453fL
    public String B2s() {
        return this.nuxID;
    }

    @Override // p000X.InterfaceC76453fL
    public int B8S() {
        return this.rank;
    }

    @Override // p000X.InterfaceC76453fL
    public void Cie(InterfaceC58382jU interfaceC58382jU, String str) {
        Parcelable parcelable;
        if (interfaceC58382jU instanceof InterfaceC50833Of3) {
            InterfaceC50833Of3 interfaceC50833Of3 = (InterfaceC50833Of3) interfaceC58382jU;
            Class clsAnk = interfaceC50833Of3.Ank();
            if (clsAnk.isInstance(this.data)) {
                Object objCast = clsAnk.cast(this.data);
                C24750yX.A0K(objCast, "null cannot be cast to non-null type android.os.Parcelable");
                parcelable = (Parcelable) objCast;
            } else {
                parcelable = null;
            }
            interfaceC50833Of3.Cif(parcelable);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // p000X.InterfaceC76453fL
    public boolean isValid() {
        return this.nuxID.length() > 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("interstitialId", this.nuxID);
        stringHelper.add("rank", this.rank);
        stringHelper.add("data", this.data);
        stringHelper.add("fetchTimeMs", this.fetchTimeMs);
        return C24750yX.A03(stringHelper);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.rank);
        parcel.writeString(this.nuxID);
        parcel.writeParcelable(this.data, i);
        parcel.writeLong(this.fetchTimeMs);
    }
}
