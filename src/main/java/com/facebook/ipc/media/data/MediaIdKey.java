package com.facebook.ipc.media.data;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
import p000X.AbstractC93744aC;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C54143QqF;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class MediaIdKey implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(87);
    public long A00;
    public String A01;

    public MediaIdKey(String str, long j) {
        this.A01 = str == null ? "" : str;
        this.A00 = j <= 0 ? 0L : j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !C24750yX.A0T(this, obj)) {
            return false;
        }
        MediaIdKey mediaIdKey = (MediaIdKey) obj;
        long j = this.A00;
        if (j == 0 || j != mediaIdKey.A00) {
            return C24750yX.areEqual(this.A01, mediaIdKey.A01);
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(Long.valueOf(this.A00), this.A01);
    }

    public String toString() {
        long j = this.A00;
        return C18N.A0x(Locale.US, "%d%c%s", Arrays.copyOf(new Object[]{Long.valueOf(j), '|', this.A01}, 3));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeLong(this.A00);
    }
}
