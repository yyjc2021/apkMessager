package com.facebook.location.platform.api;

import android.os.Parcelable;
import java.util.List;
import org.microg.safeparcel.AutoSafeParcelable;
import org.microg.safeparcel.SafeParcelable;
import p000X.AnonymousClass001;
import p000X.LB8;

/* loaded from: classes9.dex */
public class LocationSettingsRequest extends AutoSafeParcelable {
    public static final Parcelable.Creator CREATOR = new LB8(LocationSettingsRequest.class);

    @SafeParcelable.Field(subClass = LocationRequest.class, value = 1)
    public List mLocationRequests;

    public LocationSettingsRequest(List list) {
        this.mLocationRequests = list;
    }

    public List getLocationRequests() {
        return this.mLocationRequests;
    }

    public LocationSettingsRequest() {
        this.mLocationRequests = AnonymousClass001.A0t();
    }
}
