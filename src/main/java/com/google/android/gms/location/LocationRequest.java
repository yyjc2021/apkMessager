package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import android.util.Log;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.location.zze;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC48606NBy;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.AnonymousClass001;
import p000X.C18M;
import p000X.C18O;
import p000X.C18P;
import p000X.C1ZW;
import p000X.NKX;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class LocationRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(40);
    public float A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public boolean A08;
    public final int A09;
    public final int A0A;
    public final WorkSource A0B;
    public final zze A0C;
    public final boolean A0D;

    public LocationRequest(WorkSource workSource, zze zzeVar, float f, int i, int i2, int i3, int i4, long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2) {
        long j7 = j;
        long j8 = j5;
        this.A01 = i;
        if (i == 105) {
            this.A03 = Long.MAX_VALUE;
        } else {
            this.A03 = j7;
        }
        this.A04 = j2;
        this.A05 = j3;
        this.A06 = j4 != Long.MAX_VALUE ? Math.min(Math.max(1L, j4 - SystemClock.elapsedRealtime()), j8) : j8;
        this.A02 = i2;
        this.A00 = f;
        this.A08 = z;
        this.A07 = j6 != -1 ? j6 : j7;
        this.A09 = i3;
        this.A0A = i4;
        this.A0D = z2;
        this.A0B = workSource;
        this.A0C = zzeVar;
    }

    @Deprecated
    public static LocationRequest A00() {
        return new LocationRequest(new WorkSource(), null, 0.0f, 102, Integer.MAX_VALUE, 0, 0, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, 3600000L, true, false);
    }

    public static String A01(int i) {
        if (i == 100) {
            return "HIGH_ACCURACY";
        }
        if (i == 102) {
            return "BALANCED_POWER_ACCURACY";
        }
        if (i == 104) {
            return "LOW_POWER";
        }
        if (i == 105) {
            return "PASSIVE";
        }
        throw new IllegalArgumentException();
    }

    public static String A02(long j) {
        String string;
        if (j == Long.MAX_VALUE) {
            return "\u221e";
        }
        StringBuilder sb = AbstractC48606NBy.A00;
        synchronized (sb) {
            sb.setLength(0);
            AbstractC48606NBy.A00(j, sb);
            string = sb.toString();
        }
        return string;
    }

    @Deprecated
    public void A03(long j) {
        C1ZW.A08(C18O.A1S((j > 0L ? 1 : (j == 0L ? 0 : -1))), "intervalMillis must be greater than or equal to 0");
        long j2 = this.A04;
        long j3 = this.A03;
        if (j2 == j3 / 6) {
            this.A04 = j / 6;
        }
        if (this.A07 == j3) {
            this.A07 = j;
        }
        this.A03 = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (!(obj instanceof LocationRequest)) {
            return false;
        }
        LocationRequest locationRequest = (LocationRequest) obj;
        int i = this.A01;
        if (i != locationRequest.A01) {
            return false;
        }
        if ((i != 105 && this.A03 != locationRequest.A03) || this.A04 != locationRequest.A04) {
            return false;
        }
        long j = this.A05;
        if (j > 0) {
            z = (j >> 1) >= this.A03;
        }
        long j2 = locationRequest.A05;
        if (j2 > 0) {
            z2 = (j2 >> 1) >= locationRequest.A03;
        }
        if (z == z2) {
            return (!z || j == j2) && this.A06 == locationRequest.A06 && this.A02 == locationRequest.A02 && this.A00 == locationRequest.A00 && this.A08 == locationRequest.A08 && this.A09 == locationRequest.A09 && this.A0A == locationRequest.A0A && this.A0D == locationRequest.A0D && this.A0B.equals(locationRequest.A0B) && AbstractC94814cG.A01(this.A0C, locationRequest.A0C);
        }
        return false;
    }

    public int hashCode() {
        return AbstractC44814L6t.A03(Integer.valueOf(this.A01), Long.valueOf(this.A03), Long.valueOf(this.A04), this.A0B);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean zA1U;
        Object objInvoke;
        String str;
        String str2;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Request[");
        int i = this.A01;
        if (AnonymousClass001.A1P(i, 105)) {
            sbA0k.append(A01(i));
            long j = this.A05;
            if (j > 0) {
                sbA0k.append("/");
                AbstractC48606NBy.A00(j, sbA0k);
            }
        } else {
            sbA0k.append("@");
            long j2 = this.A05;
            if (j2 > 0) {
                boolean z = (j2 >> 1) >= this.A03;
                long j3 = this.A03;
                if (z) {
                    AbstractC48606NBy.A00(j3, sbA0k);
                    sbA0k.append("/");
                    j3 = this.A05;
                }
                AbstractC48606NBy.A00(j3, sbA0k);
                sbA0k.append(" ");
                sbA0k.append(A01(this.A01));
            }
        }
        if (AnonymousClass001.A1P(this.A01, 105) || this.A04 != this.A03) {
            sbA0k.append(", minUpdateInterval=");
            sbA0k.append(A02(this.A04));
        }
        float f = this.A00;
        if (f > 0.0d) {
            sbA0k.append(", minUpdateDistance=");
            sbA0k.append(f);
        }
        boolean zA1P = AnonymousClass001.A1P(this.A01, 105);
        long j4 = this.A07;
        if ((zA1P ? (j4 > Long.MAX_VALUE ? 1 : (j4 == Long.MAX_VALUE ? 0 : -1)) : (j4 > this.A03 ? 1 : (j4 == this.A03 ? 0 : -1))) != 0) {
            sbA0k.append(", maxUpdateAge=");
            sbA0k.append(A02(j4));
        }
        long j5 = this.A06;
        if (j5 != Long.MAX_VALUE) {
            sbA0k.append(C18M.A00(118));
            AbstractC48606NBy.A00(j5, sbA0k);
        }
        int i2 = this.A02;
        if (i2 != Integer.MAX_VALUE) {
            sbA0k.append(", maxUpdates=");
            sbA0k.append(i2);
        }
        int i3 = this.A0A;
        if (i3 != 0) {
            sbA0k.append(", ");
            if (i3 == 1) {
                str2 = "THROTTLE_ALWAYS";
            } else {
                if (i3 != 2) {
                    throw new IllegalArgumentException();
                }
                str2 = "THROTTLE_NEVER";
            }
            sbA0k.append(str2);
        }
        int i4 = this.A09;
        if (i4 != 0) {
            sbA0k.append(", ");
            if (i4 == 1) {
                str = "GRANULARITY_COARSE";
            } else {
                if (i4 != 2) {
                    throw new IllegalArgumentException();
                }
                str = "GRANULARITY_FINE";
            }
            sbA0k.append(str);
        }
        if (this.A08) {
            sbA0k.append(", waitForAccurateLocation");
        }
        if (this.A0D) {
            sbA0k.append(", bypass");
        }
        WorkSource workSource = this.A0B;
        Method method = NKX.A02;
        if (method != null) {
            try {
                Object objInvoke2 = method.invoke(workSource, null);
                C1ZW.A02(objInvoke2);
                zA1U = AnonymousClass001.A1U(objInvoke2);
            } catch (Exception e) {
                Log.e("WorkSourceUtil", "Unable to check WorkSource emptiness", e);
            }
        } else {
            Method method2 = NKX.A01;
            if (method2 != null) {
                try {
                    objInvoke = method2.invoke(workSource, null);
                    C1ZW.A02(objInvoke);
                    zA1U = false;
                } catch (Exception e2) {
                    Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e2);
                }
                if (((Integer) objInvoke).intValue() == 0) {
                    zA1U = true;
                }
            } else {
                zA1U = true;
            }
        }
        if (!zA1U) {
            sbA0k.append(", ");
            sbA0k.append(workSource);
        }
        zze zzeVar = this.A0C;
        if (zzeVar != null) {
            sbA0k.append(", impersonation=");
            sbA0k.append(zzeVar);
        }
        return C18P.A0p(sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A06(parcel, 1, this.A01);
        AbstractC48712Cu.A07(parcel, 2, this.A03);
        AbstractC48712Cu.A07(parcel, 3, this.A04);
        AbstractC48712Cu.A06(parcel, 6, this.A02);
        AbstractC48712Cu.A04(parcel, this.A00, 7);
        AbstractC48712Cu.A07(parcel, 8, this.A05);
        AbstractC48712Cu.A08(parcel, 9, this.A08);
        AbstractC48712Cu.A07(parcel, 10, this.A06);
        AbstractC48712Cu.A07(parcel, 11, this.A07);
        AbstractC48712Cu.A06(parcel, 12, this.A09);
        AbstractC48712Cu.A06(parcel, 13, this.A0A);
        AbstractC48712Cu.A08(parcel, 15, this.A0D);
        AbstractC48712Cu.A09(parcel, this.A0B, 16, i);
        AbstractC48712Cu.A09(parcel, this.A0C, 17, i);
        AbstractC48712Cu.A05(parcel, iA00);
    }

    @Deprecated
    public LocationRequest() {
        this(new WorkSource(), null, 0.0f, 102, Integer.MAX_VALUE, 0, 0, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, 3600000L, true, false);
    }
}
