package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C48760NRu;
import p000X.LMN;
import p000X.ORA;

/* loaded from: classes9.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(28);
    public ORA A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) throws Throwable {
        new LMN(parcel).A08(this.A00);
    }
}
