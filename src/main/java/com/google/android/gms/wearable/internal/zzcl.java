package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import java.util.List;
import p000X.AbstractC165647oU;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.AnonymousClass001;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class zzcl extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(76);
    public int A00;
    public List A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof zzcl) {
                zzcl zzclVar = (zzcl) obj;
                if (this.A00 == zzclVar.A00 && this.A02 == zzclVar.A02 && this.A03 == zzclVar.A03 && this.A04 == zzclVar.A04 && this.A05 == zzclVar.A05) {
                    List list = zzclVar.A01;
                    List list2 = this.A01;
                    if (list2 == null ? list2 != list : list == null || !list2.containsAll(list) || list2.size() != list.size()) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.A00), Boolean.valueOf(this.A02), Boolean.valueOf(this.A03), Boolean.valueOf(this.A04), Boolean.valueOf(this.A05), this.A01});
    }

    public final String toString() {
        int i = this.A00;
        boolean z = this.A02;
        boolean z2 = this.A03;
        boolean z3 = this.A04;
        boolean z4 = this.A05;
        String strValueOf = String.valueOf(this.A01);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ConsentResponse {statusCode =");
        sbA0k.append(i);
        sbA0k.append(", hasTosConsent =");
        sbA0k.append(z);
        sbA0k.append(", hasLoggingConsent =");
        sbA0k.append(z2);
        sbA0k.append(", hasCloudSyncConsent =");
        sbA0k.append(z3);
        sbA0k.append(", hasLocationConsent =");
        sbA0k.append(z4);
        sbA0k.append(", accountConsentRecords =");
        return AbstractC165647oU.A0b(strValueOf, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A06(parcel, 1, this.A00);
        AbstractC48712Cu.A08(parcel, 2, this.A02);
        AbstractC48712Cu.A08(parcel, 3, this.A03);
        AbstractC48712Cu.A08(parcel, 4, this.A04);
        AbstractC48712Cu.A08(parcel, 5, this.A05);
        AbstractC48712Cu.A0C(parcel, this.A01, 6);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
