package p000X;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: X.Mbo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47070Mbo {
    public static void A00(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }
}
