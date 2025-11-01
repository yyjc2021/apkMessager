package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.C18P;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class zzas extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(71);
    public String A00;
    public List A01;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                zzas zzasVar = (zzas) obj;
                String str = this.A00;
                String str2 = zzasVar.A00;
                if (str != null) {
                    if (str.equals(str2)) {
                    }
                } else if (str2 != null) {
                    return false;
                }
                List list = this.A01;
                List list2 = zzasVar.A01;
                if (list != null) {
                    if (!list.equals(list2)) {
                    }
                } else if (list2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iA06 = C18P.A06(this.A00);
        List list = this.A01;
        return ((iA06 + 31) * 31) + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return AbstractC10760Rg.A12("CapabilityInfo{", this.A00, ", ", String.valueOf(this.A01), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0A(parcel, this.A00, 2);
        AbstractC48712Cu.A0C(parcel, this.A01, 3);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
