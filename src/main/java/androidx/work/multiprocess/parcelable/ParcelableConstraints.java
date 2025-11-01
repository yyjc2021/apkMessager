package androidx.work.multiprocess.parcelable;

import android.net.NetworkRequest;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Set;
import p000X.AbstractC103324sN;
import p000X.AbstractC48680NHf;
import p000X.AnonymousClass001;
import p000X.C101884pM;
import p000X.C48760NRu;

/* loaded from: classes9.dex */
public final class ParcelableConstraints implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(29);
    public C101884pM A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C101884pM c101884pM = this.A00;
        parcel.writeInt(AbstractC103324sN.A01(c101884pM.A03));
        parcel.writeInt(c101884pM.A05 ? 1 : 0);
        parcel.writeInt(c101884pM.A06 ? 1 : 0);
        parcel.writeInt(c101884pM.A08 ? 1 : 0);
        parcel.writeInt(c101884pM.A07 ? 1 : 0);
        Set set = c101884pM.A04;
        boolean zA1O = AnonymousClass001.A1O(set.isEmpty() ? 1 : 0);
        parcel.writeInt(zA1O ? 1 : 0);
        if (zA1O) {
            parcel.writeByteArray(AbstractC103324sN.A09(set));
        }
        parcel.writeLong(c101884pM.A00);
        parcel.writeLong(c101884pM.A01);
        NetworkRequest networkRequest = (NetworkRequest) c101884pM.A02.A00;
        boolean zA1S = AnonymousClass001.A1S(networkRequest);
        parcel.writeInt(zA1S ? 1 : 0);
        if (zA1S) {
            parcel.writeIntArray(AbstractC48680NHf.A00(networkRequest));
            parcel.writeIntArray(AbstractC48680NHf.A01(networkRequest));
        }
    }
}
