package androidx.work.multiprocess.parcelable;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p000X.C123915sQ;
import p000X.C48760NRu;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class ParcelableWorkInfos implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(39);
    public List A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        List list = this.A00;
        ParcelableWorkInfo[] parcelableWorkInfoArr = new ParcelableWorkInfo[list.size()];
        for (int i2 = 0; i2 < list.size(); i2++) {
            C123915sQ c123915sQ = (C123915sQ) list.get(i2);
            ParcelableWorkInfo parcelableWorkInfo = new ParcelableWorkInfo();
            parcelableWorkInfo.A00 = c123915sQ;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            parcelableWorkInfoArr[i2] = parcelableWorkInfo;
        }
        parcel.writeParcelableArray(parcelableWorkInfoArr, i);
    }
}
