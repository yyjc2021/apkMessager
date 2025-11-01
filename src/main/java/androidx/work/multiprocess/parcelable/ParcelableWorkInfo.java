package androidx.work.multiprocess.parcelable;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC103324sN;
import p000X.AnonymousClass001;
import p000X.C123915sQ;
import p000X.C48760NRu;

/* loaded from: classes9.dex */
public final class ParcelableWorkInfo implements Parcelable {
    public static final String[] A01 = new String[0];
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(38);
    public C123915sQ A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C123915sQ c123915sQ = this.A00;
        parcel.writeString(c123915sQ.A0B.toString());
        parcel.writeInt(AbstractC103324sN.A00(c123915sQ.A09));
        new ParcelableData(c123915sQ.A06).writeToParcel(parcel, i);
        parcel.writeStringArray((String[]) AnonymousClass001.A0v(c123915sQ.A0A).toArray(A01));
        new ParcelableData(c123915sQ.A07).writeToParcel(parcel, i);
        parcel.writeInt(c123915sQ.A01);
        parcel.writeInt(c123915sQ.A00);
    }
}
