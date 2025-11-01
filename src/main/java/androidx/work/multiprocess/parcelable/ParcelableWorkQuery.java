package androidx.work.multiprocess.parcelable;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC103324sN;
import p000X.C48079MtG;
import p000X.C48760NRu;
import p000X.EnumC101844pI;

/* loaded from: classes9.dex */
public final class ParcelableWorkQuery implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(40);
    public C48079MtG A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C48079MtG c48079MtG = this.A00;
        List list = c48079MtG.A00;
        parcel.writeInt(list.size());
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                parcel.writeString(it.next().toString());
            }
        }
        parcel.writeStringList(c48079MtG.A03);
        parcel.writeStringList(c48079MtG.A02);
        List list2 = c48079MtG.A01;
        parcel.writeInt(list2.size());
        if (list2.isEmpty()) {
            return;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            parcel.writeInt(AbstractC103324sN.A00((EnumC101844pI) it2.next()));
        }
    }
}
