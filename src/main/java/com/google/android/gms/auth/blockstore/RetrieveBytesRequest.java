package com.google.android.gms.auth.blockstore;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.AnonymousClass001;
import p000X.C1ZW;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class RetrieveBytesRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(63);
    public final List A00;
    public final boolean A01;

    public RetrieveBytesRequest(List list, boolean z) {
        if (z) {
            boolean z2 = true;
            if (list != null && !list.isEmpty()) {
                z2 = false;
            }
            C1ZW.A09(z2, "retrieveAll was set to true but other constraint(s) was also provided: keys");
        }
        this.A01 = z;
        this.A00 = AnonymousClass001.A0t();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                C1ZW.A06(strA0h, "Element in keys cannot be null or empty");
                this.A00.add(strA0h);
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0B(parcel, Collections.unmodifiableList(this.A00), 1);
        AbstractC48712Cu.A08(parcel, 2, this.A01);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
