package androidx.work.multiprocess.parcelable;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AnonymousClass001;
import p000X.C111405Ki;
import p000X.C18P;
import p000X.C45050LMd;
import p000X.C45051LMe;
import p000X.C48760NRu;
import p000X.MWH;

/* loaded from: classes9.dex */
public final class ParcelableResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(34);
    public MWH A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2;
        MWH mwh = this.A00;
        if (mwh instanceof C45050LMd) {
            i2 = 1;
        } else if (mwh instanceof C111405Ki) {
            i2 = 2;
        } else {
            if (!(mwh instanceof C45051LMe)) {
                throw C18P.A0d(mwh, "Unknown Result ", AnonymousClass001.A0k());
            }
            i2 = 3;
        }
        parcel.writeInt(i2);
        new ParcelableData(mwh.A00()).writeToParcel(parcel, i);
    }
}
