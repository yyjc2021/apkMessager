package com.facebook.location.platform.api;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.Log;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import org.microg.safeparcel.AutoSafeParcelable;
import org.microg.safeparcel.SafeParcelable;
import p000X.AbstractC10760Rg;
import p000X.AbstractC46699MMe;
import p000X.AbstractC46700MMf;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.LB8;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class Location extends AutoSafeParcelable {
    public static final String ACCURACY = "accuracy";
    public static final String ALTITUDE = "altitude";
    public static final String ALTITUDE_ACCURACY = "altitudeAccuracy";
    public static final String BEARING = "bearing";
    public static final String BEARING_ACCURACY = "bearingAccuracy";
    public static final Parcelable.Creator CREATOR;
    public static final String EXTRAS = "extras";
    public static final Set EXTRAS_SERIALIZATION_KEYS;
    public static final String IS_MOCK_LOCATION = "isMockLocation";
    public static final String LATITUDE = "latitude";
    public static final String LOCATION_ELAPSEDTIME = "locationElapsedTime";
    public static final String LOCATION_TIMESTAMP = "locationTimestamp";
    public static final String LONGITUDE = "longtiude";
    public static final String PROVIDER = "provider";
    public static final String SPEED = "speed";
    public static final String SPEED_ACCURACY = "speedAccuracy";
    public static final String TAG = "Location";
    public static final Map sProviderMap;

    @SafeParcelable.Field(7)
    public Float mAccuracy;

    @SafeParcelable.Field(4)
    public Double mAltitude;

    @SafeParcelable.Field(8)
    public Float mAltitudeAccuracy;

    @SafeParcelable.Field(9)
    public Float mBearing;

    @SafeParcelable.Field(10)
    public Float mBearingAccuracy;

    @SafeParcelable.Field(6)
    public Long mElapsedRealtimeNanos;

    @SafeParcelable.Field(13)
    public Bundle mExtras;

    @SafeParcelable.Field(14)
    public boolean mIsMockLocation;

    @SafeParcelable.Field(2)
    public double mLatitude;

    @SafeParcelable.Field(3)
    public double mLongitude;

    @SafeParcelable.Field(1)
    public String mProvider;

    @SafeParcelable.Field(11)
    public Float mSpeed;

    @SafeParcelable.Field(12)
    public Float mSpeedAccuracy;

    @SafeParcelable.Field(5)
    public Long mTimestamp;

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        sProviderMap = mapA0w;
        EXTRAS_SERIALIZATION_KEYS = AnonymousClass001.A0y(new String[]{"UNDERLYING_PROVIDER", "EXTRA_SUBSCRIPTION_UUID", "LOCATION_UUID", "IS_CACHED"});
        mapA0w.put("stub", "network");
        mapA0w.put("wps", "network");
        mapA0w.put("wps_zero_power", "network");
        CREATOR = new LB8(Location.class);
    }

    public Location(AbstractC46700MMf abstractC46700MMf) {
        throw AnonymousClass001.A0R("mProvider");
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00c3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Location fromJSON(JSONObject jSONObject) {
        String str;
        String str2;
        String str3;
        Bundle bundleA0G = null;
        double dOptDouble = jSONObject.optDouble(LATITUDE);
        double dOptDouble2 = jSONObject.optDouble(LONGITUDE);
        boolean zOptBoolean = jSONObject.optBoolean(IS_MOCK_LOCATION);
        String strOptString = !jSONObject.isNull("provider") ? jSONObject.optString("provider") : null;
        Double dValueOf = !jSONObject.isNull(ALTITUDE) ? Double.valueOf(jSONObject.optDouble(ALTITUDE)) : null;
        Float fA0U = !jSONObject.isNull(ACCURACY) ? AbstractC93744aC.A0U(ACCURACY, jSONObject) : null;
        Float fA0U2 = !jSONObject.isNull(ALTITUDE_ACCURACY) ? AbstractC93744aC.A0U(ALTITUDE_ACCURACY, jSONObject) : null;
        Float fA0U3 = !jSONObject.isNull(BEARING) ? AbstractC93744aC.A0U(BEARING, jSONObject) : null;
        Float fA0U4 = !jSONObject.isNull(BEARING_ACCURACY) ? AbstractC93744aC.A0U(BEARING_ACCURACY, jSONObject) : null;
        Float fA0U5 = !jSONObject.isNull(SPEED) ? AbstractC93744aC.A0U(SPEED, jSONObject) : null;
        Float fA0U6 = !jSONObject.isNull(SPEED_ACCURACY) ? AbstractC93744aC.A0U(SPEED_ACCURACY, jSONObject) : null;
        Long lValueOf = !jSONObject.isNull(LOCATION_TIMESTAMP) ? Long.valueOf(jSONObject.optLong(LOCATION_TIMESTAMP)) : null;
        Long lValueOf2 = jSONObject.isNull(LOCATION_ELAPSEDTIME) ? null : Long.valueOf(jSONObject.optLong(LOCATION_ELAPSEDTIME));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(EXTRAS);
        if (jSONObjectOptJSONObject != null) {
            Bundle bundleA0G2 = C18N.A0G();
            Iterator it = EXTRAS_SERIALIZATION_KEYS.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                if (jSONObjectOptJSONObject.has(strA0h)) {
                    switch (strA0h.hashCode()) {
                        case 5109518:
                            str3 = "EXTRA_SUBSCRIPTION_UUID";
                            if (!strA0h.equals(str3)) {
                                C18960nH.A0O(TAG, "Encountered unrecognized key in Location extras bundle when deserializing: %s", strA0h);
                                break;
                            } else {
                                bundleA0G2.putString(strA0h, jSONObjectOptJSONObject.optString(strA0h));
                                break;
                            }
                        case 217933271:
                            if (!strA0h.equals("IS_CACHED")) {
                                C18960nH.A0O(TAG, "Encountered unrecognized key in Location extras bundle when deserializing: %s", strA0h);
                                break;
                            } else {
                                bundleA0G2.putBoolean(strA0h, jSONObjectOptJSONObject.optBoolean(strA0h));
                                break;
                            }
                        case 1349230085:
                            str3 = "LOCATION_UUID";
                            if (!strA0h.equals(str3)) {
                            }
                            break;
                        case 1913023635:
                            str3 = "UNDERLYING_PROVIDER";
                            if (!strA0h.equals(str3)) {
                            }
                            break;
                        default:
                            C18960nH.A0O(TAG, "Encountered unrecognized key in Location extras bundle when deserializing: %s", strA0h);
                            break;
                    }
                }
            }
            if (!bundleA0G2.isEmpty()) {
                bundleA0G = bundleA0G2;
            }
        }
        double d = 90.0d;
        if (dOptDouble <= 90.0d) {
            d = -90.0d;
            if (dOptDouble < -90.0d) {
                str = "Builder";
                str2 = "Latitude set to lower than -90";
            }
            if (dOptDouble2 <= 180.0d || dOptDouble2 < -180.0d) {
                dOptDouble2 %= 360.0d;
                if (dOptDouble2 <= 180.0d) {
                    dOptDouble2 -= 360.0d;
                } else if (dOptDouble2 < -180.0d) {
                    dOptDouble2 += 360.0d;
                }
            }
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(SystemClock.elapsedRealtimeNanos());
            }
            if (strOptString != null && !strOptString.equals("fused")) {
                if (bundleA0G == null) {
                    bundleA0G = C18N.A0G();
                }
                bundleA0G.putString("UNDERLYING_PROVIDER", strOptString);
                strOptString = "fused";
            }
            Location location = new Location();
            location.mProvider = strOptString;
            location.mLatitude = dOptDouble;
            location.mLongitude = dOptDouble2;
            location.mAltitude = dValueOf;
            location.mTimestamp = lValueOf;
            location.mElapsedRealtimeNanos = lValueOf2;
            location.mAccuracy = fA0U;
            location.mAltitudeAccuracy = fA0U2;
            location.mBearing = fA0U3;
            location.mBearingAccuracy = fA0U4;
            location.mSpeed = fA0U5;
            location.mSpeedAccuracy = fA0U6;
            location.mExtras = bundleA0G;
            location.mIsMockLocation = zOptBoolean;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return location;
        }
        str = "Builder";
        str2 = "Latitude set to higher than 90";
        Log.w(str, str2);
        dOptDouble = d;
        if (dOptDouble2 <= 180.0d) {
            dOptDouble2 %= 360.0d;
            if (dOptDouble2 <= 180.0d) {
            }
        }
        if (lValueOf2 == null) {
        }
        if (strOptString != null) {
            if (bundleA0G == null) {
            }
            bundleA0G.putString("UNDERLYING_PROVIDER", strOptString);
            strOptString = "fused";
        }
        Location location2 = new Location();
        location2.mProvider = strOptString;
        location2.mLatitude = dOptDouble;
        location2.mLongitude = dOptDouble2;
        location2.mAltitude = dValueOf;
        location2.mTimestamp = lValueOf;
        location2.mElapsedRealtimeNanos = lValueOf2;
        location2.mAccuracy = fA0U;
        location2.mAltitudeAccuracy = fA0U2;
        location2.mBearing = fA0U3;
        location2.mBearingAccuracy = fA0U4;
        location2.mSpeed = fA0U5;
        location2.mSpeedAccuracy = fA0U6;
        location2.mExtras = bundleA0G;
        location2.mIsMockLocation = zOptBoolean;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return location2;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Location fromLocation(Context context, android.location.Location location, String str) {
        String str2;
        String str3;
        Bundle bundleA0G = location.getExtras() == null ? C18N.A0G() : new Bundle(location.getExtras());
        if (bundleA0G.getInt("satellites", -1) == 0) {
            bundleA0G.remove("satellites");
            bundleA0G.remove("meanCn0");
            bundleA0G.remove("maxCn0");
        }
        if (!str.equals("fused")) {
            bundleA0G.putString("UNDERLYING_PROVIDER", str);
            bundleA0G.putString("LOCATION_UUID", C18O.A0e());
        }
        double latitude = location.getLatitude();
        double longitude = location.getLongitude();
        Double dValueOf = location.hasAltitude() ? Double.valueOf(location.getAltitude()) : null;
        Float fValueOf = location.hasAccuracy() ? Float.valueOf(location.getAccuracy()) : null;
        Float fValueOf2 = location.hasBearing() ? Float.valueOf(location.getBearing()) : null;
        Float fValueOf3 = location.hasSpeed() ? Float.valueOf(location.getSpeed()) : null;
        Long lValueOf = Long.valueOf(location.getTime());
        Long lValueOf2 = Long.valueOf(location.getElapsedRealtimeNanos());
        boolean zIsFromMockProvider = location.isFromMockProvider();
        Float fValueOf4 = location.hasVerticalAccuracy() ? Float.valueOf(location.getVerticalAccuracyMeters()) : null;
        Float fValueOf5 = location.hasBearingAccuracy() ? Float.valueOf(location.getBearingAccuracyDegrees()) : null;
        Float fValueOf6 = location.hasSpeedAccuracy() ? Float.valueOf(location.getSpeedAccuracyMetersPerSecond()) : null;
        double d = 90.0d;
        if (latitude <= 90.0d) {
            d = -90.0d;
            if (latitude < -90.0d) {
                str2 = "Builder";
                str3 = "Latitude set to lower than -90";
            }
            if (longitude <= 180.0d || longitude < -180.0d) {
                longitude %= 360.0d;
                if (longitude <= 180.0d) {
                    longitude -= 360.0d;
                } else if (longitude < -180.0d) {
                    longitude += 360.0d;
                }
            }
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(SystemClock.elapsedRealtimeNanos());
            }
            Location location2 = new Location();
            location2.mProvider = "fused";
            location2.mLatitude = latitude;
            location2.mLongitude = longitude;
            location2.mAltitude = dValueOf;
            location2.mTimestamp = lValueOf;
            location2.mElapsedRealtimeNanos = lValueOf2;
            location2.mAccuracy = fValueOf;
            location2.mAltitudeAccuracy = fValueOf4;
            location2.mBearing = fValueOf2;
            location2.mBearingAccuracy = fValueOf5;
            location2.mSpeed = fValueOf3;
            location2.mSpeedAccuracy = fValueOf6;
            location2.mExtras = bundleA0G;
            location2.mIsMockLocation = zIsFromMockProvider;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return location2;
        }
        str2 = "Builder";
        str3 = "Latitude set to higher than 90";
        Log.w(str2, str3);
        latitude = d;
        if (longitude <= 180.0d) {
            longitude %= 360.0d;
            if (longitude <= 180.0d) {
            }
        }
        if (lValueOf2 == null) {
        }
        Location location22 = new Location();
        location22.mProvider = "fused";
        location22.mLatitude = latitude;
        location22.mLongitude = longitude;
        location22.mAltitude = dValueOf;
        location22.mTimestamp = lValueOf;
        location22.mElapsedRealtimeNanos = lValueOf2;
        location22.mAccuracy = fValueOf;
        location22.mAltitudeAccuracy = fValueOf4;
        location22.mBearing = fValueOf2;
        location22.mBearingAccuracy = fValueOf5;
        location22.mSpeed = fValueOf3;
        location22.mSpeedAccuracy = fValueOf6;
        location22.mExtras = bundleA0G;
        location22.mIsMockLocation = zIsFromMockProvider;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return location22;
    }

    private boolean hasAccuracy() {
        return this.mAccuracy != null;
    }

    private String makeString(String str, Number number) {
        return number == null ? "" : AbstractC10760Rg.A0x(", ", str, InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, number.toString());
    }

    public Float getAccuracy() {
        return this.mAccuracy;
    }

    public Double getAltitude() {
        return this.mAltitude;
    }

    public Float getAltitudeAccuracy() {
        return this.mAltitudeAccuracy;
    }

    public Float getBearing() {
        return this.mBearing;
    }

    public Float getBearingAccuracy() {
        return this.mBearingAccuracy;
    }

    public float getDistanceMeters(Location location) {
        float[] fArr = new float[1];
        android.location.Location.distanceBetween(this.mLatitude, this.mLongitude, location.mLatitude, location.mLongitude, fArr);
        return fArr[0];
    }

    public Long getElapsedRealtimeNanos() {
        return this.mElapsedRealtimeNanos;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public double getLatitude() {
        return this.mLatitude;
    }

    public double getLongitude() {
        return this.mLongitude;
    }

    public String getProvider() {
        return this.mProvider;
    }

    public Float getSpeed() {
        return this.mSpeed;
    }

    public Float getSpeedAccuracy() {
        return this.mSpeedAccuracy;
    }

    public Long getTimestamp() {
        return this.mTimestamp;
    }

    public String getUnderlyingProvider() {
        String string;
        Bundle bundle = this.mExtras;
        return (bundle == null || (string = bundle.getString("UNDERLYING_PROVIDER")) == null) ? this.mProvider : string;
    }

    public boolean isComplete() {
        Long l;
        Long l2;
        return (this.mProvider == null || !hasAccuracy() || (l = this.mTimestamp) == null || l.longValue() == 0 || (l2 = this.mElapsedRealtimeNanos) == null || l2.longValue() == 0) ? false : true;
    }

    public boolean isMockLocation() {
        return this.mIsMockLocation;
    }

    public Float optAccuracy(float f) {
        Float f2 = this.mAccuracy;
        if (f2 != null) {
            f = f2.floatValue();
        }
        return Float.valueOf(f);
    }

    public Double optAltitude(double d) {
        Double d2 = this.mAltitude;
        if (d2 != null) {
            d = d2.doubleValue();
        }
        return Double.valueOf(d);
    }

    public Float optAltitudeAccuracy(float f) {
        Float f2 = this.mAltitudeAccuracy;
        if (f2 != null) {
            f = f2.floatValue();
        }
        return Float.valueOf(f);
    }

    public Float optBearing(float f) {
        Float f2 = this.mBearing;
        if (f2 != null) {
            f = f2.floatValue();
        }
        return Float.valueOf(f);
    }

    public Float optBearingAccuracy(float f) {
        Float f2 = this.mBearingAccuracy;
        if (f2 != null) {
            f = f2.floatValue();
        }
        return Float.valueOf(f);
    }

    public Long optElapsedRealtimeNano(long j) {
        Long l = this.mElapsedRealtimeNanos;
        if (l != null) {
            j = l.longValue();
        }
        return Long.valueOf(j);
    }

    public Bundle optExtras() {
        Bundle bundle = this.mExtras;
        return bundle == null ? C18N.A0G() : bundle;
    }

    public Float optSpeed(float f) {
        Float f2 = this.mSpeed;
        if (f2 != null) {
            f = f2.floatValue();
        }
        return Float.valueOf(f);
    }

    public Float optSpeedAccuracy(float f) {
        Float f2 = this.mSpeedAccuracy;
        if (f2 != null) {
            f = f2.floatValue();
        }
        return Float.valueOf(f);
    }

    public Long optTimestamp(long j) {
        Long l = this.mTimestamp;
        if (l != null) {
            j = l.longValue();
        }
        return Long.valueOf(j);
    }

    public android.location.Location toAndroidLocation(String str) {
        android.location.Location location = new android.location.Location(str);
        location.setLatitude(this.mLatitude);
        location.setLongitude(this.mLongitude);
        Double d = this.mAltitude;
        if (d != null) {
            location.setAltitude(d.doubleValue());
        }
        Long l = this.mTimestamp;
        location.setTime(l == null ? 0L : l.longValue());
        Float f = this.mAccuracy;
        if (f != null) {
            location.setAccuracy(f.floatValue());
        }
        Float f2 = this.mBearing;
        if (f2 != null) {
            location.setBearing(f2.floatValue());
        }
        Float f3 = this.mSpeed;
        if (f3 != null) {
            location.setSpeed(f3.floatValue());
        }
        Long l2 = this.mElapsedRealtimeNanos;
        location.setElapsedRealtimeNanos(l2 != null ? l2.longValue() : 0L);
        Float f4 = this.mSpeedAccuracy;
        if (f4 != null) {
            location.setSpeedAccuracyMetersPerSecond(f4.floatValue());
        }
        Float f5 = this.mBearingAccuracy;
        if (f5 != null) {
            location.setBearingAccuracyDegrees(f5.floatValue());
        }
        Float f6 = this.mAltitudeAccuracy;
        if (f6 != null) {
            location.setVerticalAccuracyMeters(f6.floatValue());
        }
        Bundle bundle = this.mExtras;
        if (bundle != null) {
            location.setExtras(bundle);
        }
        return location;
    }

    public JSONObject toJSON() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("provider", this.mProvider);
        double d = this.mLatitude;
        if (Double.isNaN(d)) {
            d = 0.0d;
        }
        jSONObjectA15.put(LATITUDE, d);
        double d2 = this.mLongitude;
        jSONObjectA15.put(LONGITUDE, Double.isNaN(d2) ? 0.0d : d2);
        Double d3 = this.mAltitude;
        if (d3 != null && !d3.isNaN()) {
            jSONObjectA15.put(ALTITUDE, this.mAltitude);
        }
        Float f = this.mAccuracy;
        if (f != null && !f.isNaN()) {
            jSONObjectA15.put(ACCURACY, this.mAccuracy);
        }
        Float f2 = this.mAltitudeAccuracy;
        if (f2 != null && !f2.isNaN()) {
            jSONObjectA15.put(ALTITUDE_ACCURACY, this.mAltitudeAccuracy);
        }
        Float f3 = this.mBearing;
        if (f3 != null && !f3.isNaN()) {
            jSONObjectA15.put(BEARING, this.mBearing);
        }
        Float f4 = this.mBearingAccuracy;
        if (f4 != null && !f4.isNaN()) {
            jSONObjectA15.put(BEARING_ACCURACY, this.mBearingAccuracy);
        }
        Float f5 = this.mSpeed;
        if (f5 != null && !f5.isNaN()) {
            jSONObjectA15.put(SPEED, this.mSpeed);
        }
        Float f6 = this.mSpeedAccuracy;
        if (f6 != null && !f6.isNaN()) {
            jSONObjectA15.put(SPEED_ACCURACY, this.mSpeedAccuracy);
        }
        jSONObjectA15.put(LOCATION_TIMESTAMP, this.mTimestamp);
        jSONObjectA15.put(LOCATION_ELAPSEDTIME, this.mElapsedRealtimeNanos);
        jSONObjectA15.put(IS_MOCK_LOCATION, this.mIsMockLocation);
        Bundle bundle = this.mExtras;
        if (bundle != null) {
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            Iterator it = EXTRAS_SERIALIZATION_KEYS.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                if (bundle.containsKey(strA0h)) {
                    jSONObjectA152.put(strA0h, bundle.get(strA0h));
                }
            }
            jSONObjectA15.put(EXTRAS, jSONObjectA152);
        }
        return jSONObjectA15;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Location{mProvider=");
        sbA0k.append(this.mProvider);
        sbA0k.append(", mTimestamp=");
        sbA0k.append(this.mTimestamp);
        sbA0k.append(", mElapsedRealtimeNanos=");
        sbA0k.append(this.mElapsedRealtimeNanos);
        sbA0k.append(", mAccuracy=");
        sbA0k.append(this.mAccuracy);
        sbA0k.append(makeString("mAltitudeAccuracy", this.mAltitudeAccuracy));
        sbA0k.append(makeString("mBearing", this.mBearing));
        sbA0k.append(makeString("mBearingAccuracy", this.mBearingAccuracy));
        sbA0k.append(makeString("mSpeed", this.mSpeed));
        sbA0k.append(makeString("mSpeedAccuracy", this.mSpeedAccuracy));
        sbA0k.append(", mExtras=");
        sbA0k.append(this.mExtras);
        sbA0k.append(", mIsMockLocation=");
        sbA0k.append(this.mIsMockLocation);
        sbA0k.append(", underlyingProvider=");
        sbA0k.append(getUnderlyingProvider());
        return AnonymousClass001.A0f(sbA0k);
    }

    public /* synthetic */ Location(AbstractC46700MMf abstractC46700MMf, AbstractC46699MMe abstractC46699MMe) {
        this(abstractC46700MMf);
        throw C0RU.createAndThrow();
    }

    public static Location fromJSON(String str) {
        try {
            return fromJSON(C18N.A18(str));
        } catch (JSONException unused) {
            return null;
        }
    }

    public Float optAccuracy() {
        return optAccuracy(0.0f);
    }

    public Double optAltitude() {
        return optAltitude(0.0d);
    }

    public Float optAltitudeAccuracy() {
        return optAltitudeAccuracy(0.0f);
    }

    public Float optBearing() {
        return optBearing(0.0f);
    }

    public Float optBearingAccuracy() {
        return optBearingAccuracy(0.0f);
    }

    public Long optElapsedRealtimeNano() {
        return optElapsedRealtimeNano(0L);
    }

    public Float optSpeed() {
        return optSpeed(0.0f);
    }

    public Float optSpeedAccuracy() {
        return optSpeedAccuracy(0.0f);
    }

    public Long optTimestamp() {
        return optTimestamp(0L);
    }

    public android.location.Location toAndroidLocation() {
        String strA0c;
        Map map = sProviderMap;
        if (map.get(getUnderlyingProvider()) == null) {
            strA0c = getUnderlyingProvider();
        } else {
            strA0c = AnonymousClass001.A0c(getUnderlyingProvider(), map);
        }
        if (strA0c == null) {
            strA0c = "fused";
        }
        return toAndroidLocation(strA0c);
    }

    public Location() {
        this.mProvider = null;
        this.mLatitude = 0.0d;
        this.mLongitude = 0.0d;
        this.mAltitude = null;
        this.mTimestamp = null;
        this.mElapsedRealtimeNanos = null;
        this.mAccuracy = null;
        this.mAltitudeAccuracy = null;
        this.mBearing = null;
        this.mBearingAccuracy = null;
        this.mSpeed = null;
        this.mSpeedAccuracy = null;
        this.mExtras = null;
        this.mIsMockLocation = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
