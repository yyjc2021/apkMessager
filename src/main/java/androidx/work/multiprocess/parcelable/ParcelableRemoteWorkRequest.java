package androidx.work.multiprocess.parcelable;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C48760NRu;

/* loaded from: classes9.dex */
public final class ParcelableRemoteWorkRequest implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(33);
    public ParcelableWorkerParameters A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        this.A00.writeToParcel(parcel, i);
    }
}
