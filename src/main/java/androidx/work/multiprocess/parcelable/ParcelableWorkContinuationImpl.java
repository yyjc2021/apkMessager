package androidx.work.multiprocess.parcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;
import p000X.AbstractC44814L6t;
import p000X.C0RG;
import p000X.C48080MtH;
import p000X.C48760NRu;
import p000X.C79V;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class ParcelableWorkContinuationImpl implements Parcelable {
    public static final Integer[] A01 = C0RG.A00(4);
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(37);
    public C48080MtH A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    @Override // android.os.Parcelable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writeToParcel(Parcel parcel, int i) {
        int i2;
        C48080MtH c48080MtH = this.A00;
        String str = c48080MtH.A01;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        parcel.writeInt(!zIsEmpty ? 1 : 0);
        if (!zIsEmpty) {
            parcel.writeString(str);
        }
        AbstractC44814L6t.A16(parcel, c48080MtH.A00);
        List list = c48080MtH.A03;
        parcel.writeInt(list.size());
        if (!list.isEmpty()) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                C79V c79v = (C79V) list.get(i3);
                ParcelableWorkRequest parcelableWorkRequest = new ParcelableWorkRequest();
                parcelableWorkRequest.A00 = c79v;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcel.writeParcelable(parcelableWorkRequest, i);
            }
        }
        List list2 = c48080MtH.A02;
        if (list2 != null) {
            i2 = list2.isEmpty() ? 0 : 1;
        }
        parcel.writeInt(i2);
        if (i2 != 0) {
            parcel.writeInt(list2.size());
            for (int i4 = 0; i4 < list2.size(); i4++) {
                C48080MtH c48080MtH2 = (C48080MtH) list2.get(i4);
                ParcelableWorkContinuationImpl parcelableWorkContinuationImpl = new ParcelableWorkContinuationImpl();
                parcelableWorkContinuationImpl.A00 = c48080MtH2;
                parcel.writeParcelable(parcelableWorkContinuationImpl, i);
            }
        }
    }
}
