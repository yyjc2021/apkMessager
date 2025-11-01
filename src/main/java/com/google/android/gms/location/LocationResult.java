package com.google.android.gms.location;

import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC22357AkI;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC47611MlG;
import p000X.AbstractC48606NBy;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.AnonymousClass001;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class LocationResult extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final List A01 = Collections.emptyList();
    public static final Parcelable.Creator CREATOR = NRw.A01(41);
    public List A00;

    public boolean equals(Object obj) {
        if (obj instanceof LocationResult) {
            LocationResult locationResult = (LocationResult) obj;
            int i = Build.VERSION.SDK_INT;
            List<Location> list = this.A00;
            if (i >= 31) {
                return list.equals(locationResult.A00);
            }
            int size = list.size();
            List list2 = locationResult.A00;
            if (size == list2.size()) {
                Iterator it = list2.iterator();
                for (Location location : list) {
                    Location location2 = (Location) it.next();
                    if (Double.compare(location.getLatitude(), location2.getLatitude()) != 0 || Double.compare(location.getLongitude(), location2.getLongitude()) != 0 || location.getTime() != location2.getTime() || location.getElapsedRealtimeNanos() != location2.getElapsedRealtimeNanos() || !AbstractC94814cG.A01(location.getProvider(), location2.getProvider())) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC44811L6q.A01(this.A00);
    }

    public String toString() {
        String string;
        String string2;
        StringBuilder sbA0o = AnonymousClass001.A0o("LocationResult");
        StringBuilder sb = AbstractC47611MlG.A02;
        List<Location> list = this.A00;
        sbA0o.ensureCapacity(list.size() * 100);
        sbA0o.append("[");
        boolean z = false;
        for (Location location : list) {
            sbA0o.ensureCapacity(100);
            if (location == null) {
                sbA0o.append((String) null);
            } else {
                sbA0o.append("{");
                sbA0o.append(location.getProvider());
                AnonymousClass001.A1G(sbA0o);
                if (location.isFromMockProvider()) {
                    sbA0o.append("mock, ");
                }
                DecimalFormat decimalFormat = AbstractC47611MlG.A00;
                AbstractC44814L6t.A1S(sbA0o, decimalFormat, location.getLatitude());
                sbA0o.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                AbstractC44814L6t.A1S(sbA0o, decimalFormat, location.getLongitude());
                if (location.hasAccuracy()) {
                    sbA0o.append("\u00b1");
                    AbstractC44814L6t.A1S(sbA0o, AbstractC47611MlG.A01, location.getAccuracy());
                    sbA0o.append("m");
                }
                if (location.hasAltitude()) {
                    sbA0o.append(", alt=");
                    DecimalFormat decimalFormat2 = AbstractC47611MlG.A01;
                    AbstractC44814L6t.A1S(sbA0o, decimalFormat2, location.getAltitude());
                    if (location.hasVerticalAccuracy()) {
                        sbA0o.append("\u00b1");
                        AbstractC44814L6t.A1S(sbA0o, decimalFormat2, location.getVerticalAccuracyMeters());
                    }
                    sbA0o.append("m");
                }
                if (location.hasSpeed()) {
                    sbA0o.append(", spd=");
                    DecimalFormat decimalFormat3 = AbstractC47611MlG.A01;
                    AbstractC44814L6t.A1S(sbA0o, decimalFormat3, location.getSpeed());
                    if (location.hasSpeedAccuracy()) {
                        sbA0o.append("\u00b1");
                        AbstractC44814L6t.A1S(sbA0o, decimalFormat3, location.getSpeedAccuracyMetersPerSecond());
                    }
                    sbA0o.append("m/s");
                }
                if (location.hasBearing()) {
                    sbA0o.append(", brg=");
                    DecimalFormat decimalFormat4 = AbstractC47611MlG.A01;
                    AbstractC44814L6t.A1S(sbA0o, decimalFormat4, location.getBearing());
                    if (location.hasBearingAccuracy()) {
                        sbA0o.append("\u00b1");
                        AbstractC44814L6t.A1S(sbA0o, decimalFormat4, location.getBearingAccuracyDegrees());
                    }
                    sbA0o.append("\u00b0");
                }
                Bundle extras = location.getExtras();
                if (extras != null && (string2 = extras.getString("floorLabel")) != null) {
                    sbA0o.append(", fl=");
                    sbA0o.append(string2);
                }
                Bundle extras2 = location.getExtras();
                if (extras2 != null && (string = extras2.getString("levelId")) != null) {
                    sbA0o.append(", lv=");
                    sbA0o.append(string);
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
                sbA0o.append(", ert=");
                long millis = TimeUnit.NANOSECONDS.toMillis(location.getElapsedRealtimeNanos()) + jCurrentTimeMillis;
                sbA0o.append(millis >= 0 ? AbstractC22357AkI.A12(AbstractC48606NBy.A01, millis) : Long.toString(millis));
                sbA0o.append('}');
            }
            AnonymousClass001.A1G(sbA0o);
            z = true;
        }
        if (z) {
            sbA0o.setLength(sbA0o.length() - 2);
        }
        return AnonymousClass001.A0e("]", sbA0o);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0C(parcel, this.A00, 1);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
