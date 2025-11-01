package com.google.android.gms.auth.blockstore;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.AnonymousClass001;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public final class RetrieveBytesResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(64);

    @Deprecated
    public Bundle A00;
    public List A01;
    public Map A02;

    public final class BlockstoreData extends AbstractSafeParcelable {
        public static final Parcelable.Creator CREATOR = C48761NRv.A01(62);
        public String A00;
        public byte[] A01;

        public byte[] A00() {
            return this.A01;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof BlockstoreData)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            return Arrays.equals(this.A01, ((BlockstoreData) obj).A01);
        }

        public int hashCode() {
            return Arrays.hashCode(AnonymousClass001.A1Z(Arrays.hashCode(this.A01)));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int iA00 = AbstractC44811L6q.A00(parcel);
            AbstractC48712Cu.A0D(parcel, this.A01, 1);
            AbstractC48712Cu.A0A(parcel, this.A00, 2);
            AbstractC48712Cu.A05(parcel, iA00);
        }
    }

    public Map A00() {
        return Collections.unmodifiableMap(this.A02);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = this.A00;
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A02(bundle, parcel, 1);
        AbstractC48712Cu.A0C(parcel, this.A01, 2);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
