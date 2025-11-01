package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.location.zze;
import p000X.AbstractC36437HSs;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48606NBy;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class LastLocationRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(39);
    public int A00;
    public long A01;
    public zze A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (!(obj instanceof LastLocationRequest)) {
            return false;
        }
        LastLocationRequest lastLocationRequest = (LastLocationRequest) obj;
        return this.A01 == lastLocationRequest.A01 && this.A00 == lastLocationRequest.A00 && this.A03 == lastLocationRequest.A03 && AbstractC94814cG.A01(this.A02, lastLocationRequest.A02);
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(Long.valueOf(this.A01), Integer.valueOf(this.A00), Boolean.valueOf(this.A03));
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LastLocationRequest[");
        long j = this.A01;
        if (j != Long.MAX_VALUE) {
            sbA0k.append("maxAge=");
            AbstractC48606NBy.A00(j, sbA0k);
        }
        int i = this.A00;
        if (i != 0) {
            AnonymousClass001.A1G(sbA0k);
            if (i == 1) {
                str = "GRANULARITY_COARSE";
            } else {
                if (i != 2) {
                    throw new IllegalArgumentException();
                }
                str = "GRANULARITY_FINE";
            }
            sbA0k.append(str);
        }
        if (this.A03) {
            sbA0k.append(", bypass");
        }
        zze zzeVar = this.A02;
        if (zzeVar != null) {
            sbA0k.append(", impersonation=");
            sbA0k.append(zzeVar);
        }
        return C18P.A0p(sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A07(parcel, 1, this.A01);
        AbstractC48712Cu.A06(parcel, 2, this.A00);
        AbstractC48712Cu.A08(parcel, 3, this.A03);
        AbstractC48712Cu.A09(parcel, this.A02, 5, i);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
