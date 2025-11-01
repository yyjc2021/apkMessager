package androidx.work.multiprocess.parcelable;

import android.net.Network;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C48760NRu;
import p000X.C5KP;
import p000X.ECI;

/* loaded from: classes9.dex */
public final class ParcelableRuntimeExtras implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(35);
    public C5KP A00;

    public ParcelableRuntimeExtras(Parcel parcel) {
        ArrayList arrayListA0u;
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        Network network = ECI.A1X(parcel) ? (Network) parcel.readParcelable(classLoaderA0Q) : null;
        if (parcel.readInt() == 1) {
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoaderA0Q);
            arrayListA0u = AnonymousClass001.A0u(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                arrayListA0u.add(parcelable);
            }
        } else {
            arrayListA0u = null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.readInt() == 1 ? parcel.createStringArrayList() : null;
        C5KP c5kp = new C5KP();
        this.A00 = c5kp;
        c5kp.A00 = network;
        if (arrayListA0u != null) {
            c5kp.A02 = arrayListA0u;
        }
        if (arrayListCreateStringArrayList != null) {
            c5kp.A01 = arrayListCreateStringArrayList;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    @Override // android.os.Parcelable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writeToParcel(Parcel parcel, int i) {
        int i2;
        C5KP c5kp = this.A00;
        Network network = c5kp.A00;
        boolean zA1S = AnonymousClass001.A1S(network);
        parcel.writeInt(zA1S ? 1 : 0);
        if (zA1S) {
            parcel.writeParcelable(network, i);
        }
        List list = c5kp.A02;
        List<String> list2 = c5kp.A01;
        if (list != null) {
            i2 = list.isEmpty() ? 0 : 1;
        }
        parcel.writeInt(i2);
        if (i2 != 0) {
            int size = list.size();
            Uri[] uriArr = new Uri[size];
            for (int i3 = 0; i3 < size; i3++) {
                uriArr[i3] = list.get(i3);
            }
            parcel.writeParcelableArray(uriArr, i);
        }
        int i4 = (list2 == null || list2.isEmpty()) ? 0 : 1;
        parcel.writeInt(i4);
        if (i4 != 0) {
            parcel.writeStringList(list2);
        }
    }
}
