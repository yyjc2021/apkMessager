package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.snapshots.SnapshotStateList;

/* renamed from: X.TWf */
/* loaded from: classes11.dex */
public final class C58575TWf implements Parcelable.ClassLoaderCreator {
    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        SnapshotStateList snapshotStateListA01 = TUw.A01(new C59830TyM(parcel, classLoaderA0Q, 21), parcel.readInt());
        synchronized (AnonymousClass085.A00) {
        }
        return snapshotStateListA01;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        return new SnapshotStateList[i];
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = C18O.A0Q(this);
        }
        return TUw.A01(new C59830TyM(parcel, classLoader, 21), parcel.readInt());
    }
}
