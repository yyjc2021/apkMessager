package androidx.work.multiprocess.parcelable;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC101874pL;
import p000X.C101854pJ;
import p000X.C24750yX;
import p000X.C48760NRu;

/* loaded from: classes9.dex */
public final class ParcelableData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(30);
    public final C101854pJ A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public ParcelableData(Parcel parcel) {
        byte[] bArrCreateByteArray = parcel.createByteArray();
        this(bArrCreateByteArray != null ? AbstractC101874pL.A00(bArrCreateByteArray) : C101854pJ.A01);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeByteArray(AbstractC101874pL.A01(this.A00));
    }

    public ParcelableData(C101854pJ c101854pJ) {
        C24750yX.A0G(c101854pJ, 1);
        this.A00 = c101854pJ;
    }
}
