package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.location.LocationRequest;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC44811L6q;
import p000X.AbstractC47434Mi4;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C1ZW;
import p000X.NKX;
import p000X.NRw;

@Deprecated
/* loaded from: classes9.dex */
public final class zzeg extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(22);
    public LocationRequest A00;

    public zzeg(LocationRequest locationRequest, List list, long j, boolean z, boolean z2, boolean z3, boolean z4) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z5;
        boolean z6;
        int i = locationRequest.A01;
        long j2 = locationRequest.A03;
        C1ZW.A08(C18O.A1S((j2 > 0L ? 1 : (j2 == 0L ? 0 : -1))), "intervalMillis must be greater than or equal to 0");
        AbstractC47434Mi4.A00(i);
        long jMin = locationRequest.A04;
        boolean z7 = true;
        if (jMin != -1 && jMin < 0) {
            z7 = false;
        }
        C1ZW.A08(z7, "minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL");
        long j3 = locationRequest.A05;
        C1ZW.A08(C18O.A1S((j3 > 0L ? 1 : (j3 == 0L ? 0 : -1))), "maxUpdateDelayMillis must be greater than or equal to 0");
        long j4 = locationRequest.A06;
        C1ZW.A08(C18O.A1T((j4 > 0L ? 1 : (j4 == 0L ? 0 : -1))), "durationMillis must be greater than 0");
        int i2 = locationRequest.A02;
        C1ZW.A08(C18O.A1T(i2), "maxUpdates must be greater than 0");
        float f = locationRequest.A00;
        C1ZW.A08(C18O.A1S((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1))), "minUpdateDistanceMeters must be greater than or equal to 0");
        boolean z8 = locationRequest.A08;
        long j5 = locationRequest.A07;
        boolean z9 = true;
        if (j5 != -1 && j5 < 0) {
            z9 = false;
        }
        C1ZW.A08(z9, "maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE");
        int i3 = locationRequest.A09;
        int i4 = i3;
        if (i3 == 0 || i3 == 1) {
            z5 = true;
        } else if (i3 == 2) {
            i4 = 2;
            z5 = true;
        } else {
            z5 = false;
        }
        Object[] objArrA1Z = AnonymousClass001.A1Z(i4);
        if (!z5) {
            throw C18O.A0T("granularity %d must be a Granularity.GRANULARITY_* constant", objArrA1Z);
        }
        int i5 = locationRequest.A0A;
        int i6 = i5;
        if (i5 == 0 || i5 == 1) {
            z6 = true;
        } else if (i5 == 2) {
            i6 = 2;
            z6 = true;
        } else {
            z6 = false;
        }
        Object[] objArrA1Z2 = AnonymousClass001.A1Z(i6);
        if (!z6) {
            throw C18O.A0T("throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", objArrA1Z2);
        }
        boolean z10 = locationRequest.A0D;
        WorkSource workSource = locationRequest.A0B;
        zze zzeVar = locationRequest.A0C;
        boolean z11 = true;
        if (zzeVar != null && zzeVar.A01 != null) {
            z11 = false;
        }
        C1ZW.A07(z11);
        if (list != null) {
            if (list.isEmpty()) {
                workSource = null;
            } else {
                workSource = new WorkSource();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ClientIdentity clientIdentity = (ClientIdentity) it.next();
                    NKX.A00(workSource, clientIdentity.A01, clientIdentity.A00);
                }
            }
        }
        if (z) {
            new Object[1][0] = 1;
            i3 = 1;
        }
        if (z2) {
            i5 = 2;
            new Object[1][0] = 2;
        }
        z10 = z3 ? true : z10;
        z8 = z4 ? true : z8;
        if (j != Long.MAX_VALUE) {
            boolean z12 = true;
            if (j != -1 && j < 0) {
                z12 = false;
            }
            C1ZW.A08(z12, "maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE");
            j5 = j;
        }
        if (jMin == -1) {
            jMin = j2;
        } else if (i != 105) {
            jMin = Math.min(jMin, j2);
        }
        this.A00 = new LocationRequest(new WorkSource(workSource), zzeVar, f, i, i2, i3, i5, j2, jMin, Math.max(j3, j2), Long.MAX_VALUE, j4, j5 == -1 ? j2 : j5, z8, z10);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzeg) {
            return AbstractC94814cG.A01(this.A00, ((zzeg) obj).A00);
        }
        return false;
    }

    public final int hashCode() {
        return this.A00.hashCode();
    }

    public final String toString() {
        return this.A00.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A09(parcel, this.A00, 1, i);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
