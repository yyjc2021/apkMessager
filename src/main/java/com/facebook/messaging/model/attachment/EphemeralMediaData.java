package com.facebook.messaging.model.attachment;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import p000X.C18N;
import p000X.EDQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EphemeralMediaData implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(21);
    public long A00;
    public EphemeralMediaState A01;
    public EphemeralMediaType A02;

    public EphemeralMediaData(EphemeralMediaState ephemeralMediaState, EphemeralMediaType ephemeralMediaType, long j) {
        this.A01 = ephemeralMediaState;
        this.A02 = ephemeralMediaType;
        this.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                EphemeralMediaData ephemeralMediaData = (EphemeralMediaData) obj;
                if (!Objects.equal(this.A01, ephemeralMediaData.A01) || !Objects.equal(this.A02, ephemeralMediaData.A02) || this.A00 != ephemeralMediaData.A00) {
                }
            }
            return false;
        }
        return true;
    }

    @NeverInline
    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, this.A02, Long.valueOf(this.A00)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18N.A1D(parcel, this.A01);
        C18N.A1D(parcel, this.A02);
        parcel.writeLong(this.A00);
    }
}
