package androidx.work.multiprocess.parcelable;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p000X.C48760NRu;
import p000X.C79V;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class ParcelableWorkRequests implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(42);
    public List A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        List list = this.A00;
        ParcelableWorkRequest[] parcelableWorkRequestArr = new ParcelableWorkRequest[list.size()];
        for (int i2 = 0; i2 < list.size(); i2++) {
            C79V c79v = (C79V) list.get(i2);
            ParcelableWorkRequest parcelableWorkRequest = new ParcelableWorkRequest();
            parcelableWorkRequest.A00 = c79v;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            parcelableWorkRequestArr[i2] = parcelableWorkRequest;
        }
        parcel.writeParcelableArray(parcelableWorkRequestArr, i);
    }
}
