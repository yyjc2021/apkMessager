package com.facebook.abtest.p003qe.protocol.sync;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93744aC;
import p000X.C48760NRu;
import p000X.C4GG;

/* loaded from: classes9.dex */
public final class SyncMultiQuickExperimentParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(48);
    public ImmutableList A00;
    public String A01;
    public boolean A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SyncMultiQuickExperimentParams)) {
            return false;
        }
        SyncMultiQuickExperimentParams syncMultiQuickExperimentParams = (SyncMultiQuickExperimentParams) obj;
        return Objects.equal(this.A01, syncMultiQuickExperimentParams.A01) && Objects.equal(this.A00, syncMultiQuickExperimentParams.A00);
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A01, this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0k(this.A00.toString(), " : ", this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeInt(this.A02 ? 1 : 0);
        C4GG it = this.A00.iterator();
        while (it.hasNext()) {
            ((SyncQuickExperimentParams) it.next()).writeToParcel(parcel, i);
        }
    }
}
