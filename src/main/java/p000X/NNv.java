package p000X;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes9.dex */
public final class NNv {
    public static final ClassLoader A00 = NNv.class.getClassLoader();

    public static Parcelable A00(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    public static void A01(Parcel parcel) {
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail <= 0) {
            return;
        }
        StringBuilder sbA0l = AnonymousClass001.A0l(String.valueOf(iDataAvail).length() + 45);
        sbA0l.append("Parcel data not fully consumed, unread size: ");
        throw new BadParcelableException(AbstractC93734aB.A1A(sbA0l, iDataAvail));
    }

    public static void A02(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }
}
