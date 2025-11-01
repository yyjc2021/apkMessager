package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;

/* renamed from: X.0Mz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC09850Mz {
    public static final Parcelable A00(Parcelable.Creator creator, String str) {
        if (str.length() == 0) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        C24750yX.A0C(parcelObtain);
        byte[] bArrDecode = Base64.decode(str, 2);
        parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
        parcelObtain.setDataPosition(0);
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return parcelable;
    }

    public static final String A01(Parcelable parcelable) {
        Parcel parcelObtain = Parcel.obtain();
        C24750yX.A0C(parcelObtain);
        parcelable.writeToParcel(parcelObtain, 0);
        String strEncodeToString = Base64.encodeToString(parcelObtain.marshall(), 2);
        parcelObtain.recycle();
        if (strEncodeToString != null) {
            return strEncodeToString;
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }
}
