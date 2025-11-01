package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Comparator;
import java.util.List;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.C48761NRv;
import p000X.C50192OGa;

/* loaded from: classes9.dex */
public final class ApiFeatureRequest extends AbstractSafeParcelable {
    public String A00;
    public String A01;
    public List A02;
    public boolean A03;
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(74);
    public static final Comparator A04 = C50192OGa.A00;

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ApiFeatureRequest)) {
            return false;
        }
        ApiFeatureRequest apiFeatureRequest = (ApiFeatureRequest) obj;
        return this.A03 == apiFeatureRequest.A03 && AbstractC94814cG.A01(this.A02, apiFeatureRequest.A02) && AbstractC94814cG.A01(this.A00, apiFeatureRequest.A00) && AbstractC94814cG.A01(this.A01, apiFeatureRequest.A01);
    }

    public final int hashCode() {
        return AbstractC44814L6t.A03(Boolean.valueOf(this.A03), this.A02, this.A00, this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A0C(parcel, this.A02, 1);
        AbstractC48712Cu.A08(parcel, 2, this.A03);
        AbstractC48712Cu.A0A(parcel, this.A00, 3);
        AbstractC48712Cu.A0A(parcel, this.A01, 4);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
