package com.facebook.location.platform.api;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import org.microg.safeparcel.AutoSafeParcelable;
import org.microg.safeparcel.SafeParcelable;
import p000X.AbstractC46701MMg;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.LB8;

/* loaded from: classes9.dex */
public class LocationAvailability extends AutoSafeParcelable {
    public static final Parcelable.Creator CREATOR = new LB8(LocationAvailability.class);

    @SafeParcelable.Field(1)
    public boolean mAvailable;

    @SafeParcelable.Field(3)
    public Bundle mExtras;

    @SafeParcelable.Field(2)
    public String mProvider;

    public LocationAvailability(AbstractC46701MMg abstractC46701MMg) {
        throw AnonymousClass001.A0R("isAvailable");
    }

    public static LocationAvailability create(String str, boolean z) {
        return new LocationAvailability(str, z);
    }

    public static LocationAvailability fromIntent(Intent intent) {
        return (LocationAvailability) intent.getParcelableExtra("com.facebook.locationavailability");
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public String getProvider() {
        return this.mProvider;
    }

    public boolean isAvailable() {
        return this.mAvailable;
    }

    public Bundle optExtras() {
        Bundle bundle = this.mExtras;
        return bundle == null ? C18N.A0G() : bundle;
    }

    public LocationAvailability(String str, boolean z, Bundle bundle) {
        this.mProvider = str;
        this.mAvailable = z;
        this.mExtras = bundle;
    }

    public static LocationAvailability create(String str, boolean z, Bundle bundle) {
        return new LocationAvailability(str, z, bundle);
    }

    public LocationAvailability(String str, boolean z) {
        this(str, z, C18N.A0G());
    }

    public LocationAvailability() {
    }
}
