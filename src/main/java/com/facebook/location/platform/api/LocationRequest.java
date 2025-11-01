package com.facebook.location.platform.api;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import org.microg.safeparcel.AutoSafeParcelable;
import org.microg.safeparcel.SafeParcelable;
import p000X.AbstractC22364AkP;
import p000X.AbstractC46702MMh;
import p000X.AbstractC46703MMi;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18P;
import p000X.LB8;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class LocationRequest extends AutoSafeParcelable {
    public static final String BATCH_DURATION_SECONDS = "batchDurationSeconds";
    public static final Parcelable.Creator CREATOR = new LB8(LocationRequest.class);
    public static final String DESIRED_ACCURACY = "desiredAccuracy";
    public static final String DESIRED_INTERVAL = "desiredInterval";
    public static final String EXTRA_PARAMS = "extraParams";
    public static final String IS_OPPORTUNISTIC = "isOpportunistic";
    public static final String MAX_DURATION = "maximumDuration";
    public static final String MAX_INTERVAL = "maxInterval";
    public static final String MAX_POWER_USE = "maxPowerUse";
    public static final String MIN_DISPLACEMENT = "desiredSmallestDistance";
    public static final String NUM_LOCATIONS = "numberOfLocations";
    public static final int NUM_LOCATIONS_UNLIMITED = Integer.MAX_VALUE;
    public static final String PROVIDER = "provider";

    @SafeParcelable.Field(9)
    public int mBatchDurationSec;

    @SafeParcelable.Field(1)
    public int mDesiredAccuracy;

    @SafeParcelable.Field(5)
    public int mDesiredIntervalSec;

    @SafeParcelable.Field(6)
    public int mDesiredSmallestDistanceMeters;

    @SafeParcelable.Field(11)
    public Bundle mExtraParams;

    @SafeParcelable.Field(4)
    public boolean mIsOpportunistic;

    @SafeParcelable.Field(7)
    public long mMaxDurationSec;

    @SafeParcelable.Field(10)
    public int mMaxIntervalSec;

    @SafeParcelable.Field(2)
    public int mMaxPowerUse;

    @SafeParcelable.Field(8)
    public int mNumLocations;

    @SafeParcelable.Field(3)
    public String mProvider;

    public LocationRequest(AbstractC46703MMi abstractC46703MMi) {
        this.mDesiredAccuracy = 1;
        this.mMaxPowerUse = 1;
        this.mProvider = "fused";
        this.mIsOpportunistic = false;
        this.mDesiredIntervalSec = 1;
        this.mDesiredSmallestDistanceMeters = 0;
        this.mMaxDurationSec = 0L;
        this.mNumLocations = 1;
        this.mBatchDurationSec = 0;
        this.mMaxIntervalSec = -1;
        this.mExtraParams = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static LocationRequest fromJSON(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt(DESIRED_ACCURACY, 2);
        int iOptInt2 = jSONObject.optInt(MAX_POWER_USE, 2);
        String strOptString = jSONObject.optString("provider", "");
        boolean zOptBoolean = jSONObject.optBoolean(IS_OPPORTUNISTIC, false);
        int iOptInt3 = jSONObject.optInt(DESIRED_INTERVAL, 0);
        int iOptInt4 = jSONObject.optInt(MIN_DISPLACEMENT, 0);
        int iOptInt5 = jSONObject.optInt(MAX_DURATION, 0);
        int iOptInt6 = jSONObject.optInt(NUM_LOCATIONS, 0);
        int iOptInt7 = jSONObject.optInt(BATCH_DURATION_SECONDS, 0);
        int iOptInt8 = jSONObject.optInt(MAX_INTERVAL, 0);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(EXTRA_PARAMS);
        Bundle bundleA0G = null;
        long j = iOptInt5;
        if (jSONObjectOptJSONObject != null) {
            bundleA0G = C18N.A0G();
            bundleA0G.putString("PROVIDER", jSONObjectOptJSONObject.optString("PROVIDER"));
        }
        if (iOptInt8 < iOptInt3 && iOptInt8 != -1) {
            Log.w("Builder", "Max Interval was set to value less than Desired Interval. Setting to default -1.");
            iOptInt8 = -1;
        }
        if (strOptString != null && !strOptString.equals("fused")) {
            if (bundleA0G == null) {
                bundleA0G = C18N.A0G();
            }
            bundleA0G.putString("PROVIDER", strOptString);
            strOptString = "fused";
        }
        if (iOptInt7 < iOptInt3) {
            iOptInt7 = iOptInt3;
        }
        LocationRequest locationRequest = new LocationRequest();
        locationRequest.mDesiredAccuracy = iOptInt;
        locationRequest.mMaxPowerUse = iOptInt2;
        locationRequest.mProvider = strOptString;
        locationRequest.mIsOpportunistic = zOptBoolean;
        locationRequest.mDesiredIntervalSec = iOptInt3;
        locationRequest.mDesiredSmallestDistanceMeters = iOptInt4;
        locationRequest.mMaxDurationSec = j;
        locationRequest.mNumLocations = iOptInt6;
        locationRequest.mBatchDurationSec = iOptInt7;
        locationRequest.mMaxIntervalSec = iOptInt8;
        locationRequest.mExtraParams = bundleA0G;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return locationRequest;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LocationRequest locationRequest = (LocationRequest) obj;
        if (this.mIsOpportunistic != locationRequest.mIsOpportunistic || this.mDesiredIntervalSec != locationRequest.mDesiredIntervalSec || this.mDesiredSmallestDistanceMeters != locationRequest.mDesiredSmallestDistanceMeters || this.mMaxDurationSec != locationRequest.mMaxDurationSec || this.mNumLocations != locationRequest.mNumLocations || this.mDesiredAccuracy != locationRequest.mDesiredAccuracy || this.mMaxPowerUse != locationRequest.mMaxPowerUse || this.mMaxIntervalSec != locationRequest.mMaxIntervalSec || this.mBatchDurationSec != locationRequest.mBatchDurationSec) {
            return false;
        }
        Bundle bundle = this.mExtraParams;
        Bundle bundle2 = locationRequest.mExtraParams;
        if (bundle == null) {
            if (bundle2 != null) {
                return false;
            }
        } else {
            if (bundle2 == null) {
                return false;
            }
            Iterator itA0z = AnonymousClass001.A0z(bundle);
            while (itA0z.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0z);
                Object obj2 = this.mExtraParams.get(strA0h);
                Bundle bundle3 = locationRequest.mExtraParams;
                Preconditions.checkNotNull(bundle3);
                Object obj3 = bundle3.get(strA0h);
                if (obj2 == null) {
                    if (obj3 != null) {
                        return false;
                    }
                } else if (!obj2.equals(obj3)) {
                    return false;
                }
            }
        }
        String str = this.mProvider;
        Preconditions.checkNotNull(str);
        return str.equals(locationRequest.mProvider);
    }

    public int getBatchDurationSec() {
        return this.mBatchDurationSec;
    }

    public int getDesiredAccuracy() {
        return this.mDesiredAccuracy;
    }

    public int getDesiredIntervalSec() {
        return this.mDesiredIntervalSec;
    }

    public int getDesiredSmallestDistanceMeters() {
        return this.mDesiredSmallestDistanceMeters;
    }

    public Bundle getExtraParams() {
        return this.mExtraParams;
    }

    public long getMaxDurationSec() {
        return this.mMaxDurationSec;
    }

    public int getMaxIntervalSec() {
        return this.mMaxIntervalSec;
    }

    public int getMaxPowerUse() {
        return this.mMaxPowerUse;
    }

    public int getNumLocations() {
        return this.mNumLocations;
    }

    public String getProvider() {
        return this.mProvider;
    }

    public int hashCode() {
        int iA00 = (((AbstractC22364AkP.A00(this.mMaxDurationSec, ((((((((((this.mDesiredAccuracy * 331) + this.mMaxPowerUse) * 31) + C18P.A06(this.mProvider)) * 31) + (this.mIsOpportunistic ? 1 : 0)) * 31) + this.mDesiredIntervalSec) * 31) + this.mDesiredSmallestDistanceMeters) * 31) + this.mNumLocations) * 31) + this.mMaxIntervalSec) * 31;
        Bundle bundle = this.mExtraParams;
        return iA00 + (bundle != null ? bundle.hashCode() : 0);
    }

    public boolean isOpportunistic() {
        return this.mIsOpportunistic;
    }

    public void setStartTime() {
    }

    public JSONObject toJSON() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put(DESIRED_ACCURACY, this.mDesiredAccuracy);
        jSONObjectA15.put(MAX_POWER_USE, this.mMaxPowerUse);
        jSONObjectA15.put("provider", this.mProvider);
        jSONObjectA15.put(IS_OPPORTUNISTIC, this.mIsOpportunistic);
        jSONObjectA15.put(DESIRED_INTERVAL, this.mDesiredIntervalSec);
        jSONObjectA15.put(MIN_DISPLACEMENT, this.mDesiredSmallestDistanceMeters);
        jSONObjectA15.put(MAX_DURATION, this.mMaxDurationSec);
        jSONObjectA15.put(NUM_LOCATIONS, this.mNumLocations);
        jSONObjectA15.put(BATCH_DURATION_SECONDS, this.mBatchDurationSec);
        jSONObjectA15.put(MAX_INTERVAL, this.mMaxIntervalSec);
        jSONObjectA15.put(EXTRA_PARAMS, this.mExtraParams);
        return jSONObjectA15;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LocationRequest{mDesiredAccuracy=");
        sbA0k.append(this.mDesiredAccuracy);
        sbA0k.append(", mMaxPowerUse=");
        sbA0k.append(this.mMaxPowerUse);
        sbA0k.append(", mProvider='");
        sbA0k.append(this.mProvider);
        sbA0k.append('\'');
        sbA0k.append(", mIsOpportunistic=");
        sbA0k.append(this.mIsOpportunistic);
        sbA0k.append(", mDesiredIntervalSec=");
        sbA0k.append(this.mDesiredIntervalSec);
        sbA0k.append(", mDesiredSmallestDistanceMeters=");
        sbA0k.append(this.mDesiredSmallestDistanceMeters);
        sbA0k.append(", mMaxDurationSec=");
        sbA0k.append(this.mMaxDurationSec);
        sbA0k.append(", mNumLocations=");
        sbA0k.append(this.mNumLocations);
        sbA0k.append(", mBatchDurationSec=");
        sbA0k.append(this.mBatchDurationSec);
        sbA0k.append(", mMaxIntervalSec=");
        sbA0k.append(this.mMaxIntervalSec);
        sbA0k.append(", mExtraParams=");
        sbA0k.append(this.mExtraParams);
        return AnonymousClass001.A0f(sbA0k);
    }

    public /* synthetic */ LocationRequest(AbstractC46703MMi abstractC46703MMi, AbstractC46702MMh abstractC46702MMh) {
        this(abstractC46703MMi);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public LocationRequest() {
        this.mDesiredAccuracy = 2;
        this.mMaxPowerUse = 1;
        this.mProvider = null;
        this.mIsOpportunistic = false;
        this.mDesiredIntervalSec = 0;
        this.mDesiredSmallestDistanceMeters = 0;
        this.mMaxDurationSec = 0L;
        this.mNumLocations = 0;
        this.mBatchDurationSec = 0;
        this.mMaxIntervalSec = -1;
        this.mExtraParams = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
