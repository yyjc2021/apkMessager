package p000X;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: X.NMt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48716NMt {
    public static final ClassLoader A00 = C48716NMt.class.getClassLoader();

    public static Parcelable A00(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    public static void A01(Parcel parcel) {
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw AbstractC44812L6r.A0E(iDataAvail);
        }
    }
}
