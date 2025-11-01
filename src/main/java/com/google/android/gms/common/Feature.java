package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.C61602qp;
import p000X.C7TJ;

/* loaded from: classes2.dex */
public final class Feature extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = new C61602qp(2);

    @Deprecated
    public final int A00;
    public final long A01;
    public final String A02;

    public Feature(String str, long j) {
        this.A02 = str;
        this.A01 = j;
        this.A00 = -1;
    }

    public long A00() {
        long j = this.A01;
        return j == -1 ? this.A00 : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            String str = this.A02;
            String str2 = feature.A02;
            if (str == null ? str2 == null : str.equals(str2)) {
                if (A00() == feature.A00()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, Long.valueOf(A00())});
    }

    public final String toString() {
        C7TJ c7tjA00 = AbstractC94814cG.A00(this);
        c7tjA00.A00(this.A02, "name");
        c7tjA00.A00(Long.valueOf(A00()), DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY);
        return c7tjA00.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA01 = AbstractC48712Cu.A01(parcel, 20293);
        AbstractC48712Cu.A0A(parcel, this.A02, 1);
        AbstractC48712Cu.A06(parcel, 2, this.A00);
        AbstractC48712Cu.A07(parcel, 3, A00());
        AbstractC48712Cu.A05(parcel, iA01);
    }

    public Feature(String str, int i, long j) {
        this.A02 = str;
        this.A00 = i;
        this.A01 = j;
    }
}
