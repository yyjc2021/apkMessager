package com.facebook.abtest.p003qe.protocol.sync.user;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.C48760NRu;

/* loaded from: classes9.dex */
public final class SyncMultiQuickExperimentUserInfoResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(49);
    public ArrayList A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((SyncQuickExperimentUserInfoResult) it.next()).writeToParcel(parcel, i);
        }
    }
}
