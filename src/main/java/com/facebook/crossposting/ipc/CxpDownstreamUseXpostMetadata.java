package com.facebook.crossposting.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import p000X.AbstractC44810L6p;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.EnumC46634MIq;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
@AutoGenJsonSerializer
/* loaded from: classes9.dex */
public final class CxpDownstreamUseXpostMetadata extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(67);

    @JsonProperty("denyReason")
    public EnumC46634MIq denyReason;

    @JsonProperty("xpostingFlow")
    public int xpostingFlow;

    public CxpDownstreamUseXpostMetadata() {
        EnumC46634MIq enumC46634MIq = EnumC46634MIq.NONE;
        this.xpostingFlow = -1;
        this.denyReason = enumC46634MIq;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.xpostingFlow);
        C18N.A1D(parcel, this.denyReason);
    }
}
