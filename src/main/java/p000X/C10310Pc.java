package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.util.ExifOrientation;

/* renamed from: X.0Pc */
/* loaded from: classes.dex */
public final class C10310Pc implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        ExifOrientation exifOrientationValueOf = ExifOrientation.valueOf(parcel.readString());
        synchronized (AnonymousClass085.A00) {
        }
        return exifOrientationValueOf;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        return new ExifOrientation[i];
    }
}
