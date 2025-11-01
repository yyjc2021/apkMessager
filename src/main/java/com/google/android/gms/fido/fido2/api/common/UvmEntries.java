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
public final class UvmEntries extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = NRw.A01(2);
    public List A00;

    public boolean equals(Object obj) {
        if (obj instanceof UvmEntries) {
            List list = this.A00;
            List list2 = ((UvmEntries) obj).A00;
            if (list == null) {
                if (list2 == null) {
                    return true;
                }
            } else if (list2 != null && list.containsAll(list2) && list2.containsAll(list)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        List list = this.A00;
        return AbstractC44811L6q.A01(list == null ? null : C18N.A0y(list));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0C(parcel, this.A00, 1);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
