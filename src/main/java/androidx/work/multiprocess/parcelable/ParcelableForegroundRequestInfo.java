package androidx.work.multiprocess.parcelable;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C48402N2u;
import p000X.C48760NRu;

/* loaded from: classes9.dex */
public final class ParcelableForegroundRequestInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(31);
    public C48402N2u A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        C48402N2u c48402N2u = this.A00;
        parcel.writeInt(c48402N2u.A01);
        parcel.writeInt(c48402N2u.A00);
        parcel.writeParcelable(c48402N2u.A02, i);
    }
}
