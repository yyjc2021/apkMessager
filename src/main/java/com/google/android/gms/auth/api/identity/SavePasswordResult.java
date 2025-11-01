package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.C48761NRv;

@Deprecated
/* loaded from: classes9.dex */
public final class SavePasswordResult extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(54);
    public PendingIntent A00;

    public boolean equals(Object obj) {
        if (obj instanceof SavePasswordResult) {
            return AbstractC94814cG.A01(this.A00, ((SavePasswordResult) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return AbstractC44811L6q.A01(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A09(parcel, this.A00, 1, i);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
