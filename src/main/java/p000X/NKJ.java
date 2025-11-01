package p000X;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes9.dex */
public final class NKJ {
    public static final ClassLoader A00 = NKJ.class.getClassLoader();

    public static Parcelable A00(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }
}
