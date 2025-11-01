package com.facebook.exoplayer.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Deprecated;
import p000X.AbstractC44810L6p;
import p000X.C24750yX;
import p000X.EnumC52203Pfl;

@Deprecated(message = "Use [com.facebook.video.heroplayer.ipc.ServiceEvent] instead.")
/* loaded from: classes10.dex */
public abstract class VideoPlayerServiceEvent implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(75);

    @Override // android.os.Parcelable
    public int describeContents() {
        return (this instanceof VpsVideoCacheDatabaseFullEvent ? EnumC52203Pfl.A04 : this instanceof VpsPrefetchStartEvent ? EnumC52203Pfl.A08 : this instanceof VpsPrefetchCacheEvictEvent ? EnumC52203Pfl.A07 : this instanceof VpsManifestParseErrorEvent ? EnumC52203Pfl.A06 : EnumC52203Pfl.A03).value;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(describeContents());
    }
}
