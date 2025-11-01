package com.facebook.location.platform.api;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.Collections;
import java.util.List;
import org.microg.safeparcel.AutoSafeParcelable;
import org.microg.safeparcel.SafeParcelable;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.LB8;

/* loaded from: classes9.dex */
public class LocationResult extends AutoSafeParcelable {
    public static final Parcelable.Creator CREATOR = new LB8(LocationResult.class);

    @SafeParcelable.Field(100)
    public final Bundle mExtras;

    @SafeParcelable.Field(subClass = Location.class, value = 1)
    public List mLocations;

    public LocationResult(List list) {
        this.mLocations = list;
        this.mExtras = C18N.A0G();
    }

    public static LocationResult create(Location location) {
        return new LocationResult(Collections.singletonList(location));
    }

    public static LocationResult fromIntent(Intent intent) {
        return (LocationResult) intent.getParcelableExtra("com.facebook.location");
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public List getLocations() {
        return this.mLocations;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LocationResult{mLocations=");
        sbA0k.append(this.mLocations);
        sbA0k.append(", mExtras=");
        sbA0k.append(this.mExtras);
        return AnonymousClass001.A0f(sbA0k);
    }

    public LocationResult(List list, Bundle bundle) {
        this.mLocations = list;
        this.mExtras = bundle;
    }

    public static LocationResult create(List list, Bundle bundle) {
        return new LocationResult(list, bundle);
    }

    public LocationResult() {
        this.mLocations = AnonymousClass001.A0t();
        this.mExtras = null;
    }

    public static LocationResult create(List list) {
        return new LocationResult(list);
    }
}
