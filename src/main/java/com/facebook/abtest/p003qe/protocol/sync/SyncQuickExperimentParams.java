package com.facebook.abtest.p003qe.protocol.sync;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import p000X.AbstractC93744aC;

/* loaded from: classes9.dex */
public final class SyncQuickExperimentParams implements Parcelable {
    public String A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SyncQuickExperimentParams)) {
            return false;
        }
        SyncQuickExperimentParams syncQuickExperimentParams = (SyncQuickExperimentParams) obj;
        return Objects.equal(this.A00, syncQuickExperimentParams.A00) && Objects.equal(this.A01, syncQuickExperimentParams.A01);
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A00, this.A01);
    }

    public String toString() {
        return this.A00;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
