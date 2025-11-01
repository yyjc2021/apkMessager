package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.C18N;
import p000X.NRw;

/* loaded from: classes9.dex */
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(15);
    public List A00;

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzs)) {
            return false;
        }
        List list = this.A00;
        List list2 = ((zzs) obj).A00;
        return list.containsAll(list2) && list2.containsAll(list);
    }

    public final int hashCode() {
        return AbstractC44811L6q.A01(C18N.A0y(this.A00));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        List list = this.A00;
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0C(parcel, list, 1);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
