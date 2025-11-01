package p000X;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: X.0Tt, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Tt implements Parcelable.ClassLoaderCreator {
    public InterfaceC11320Tv A00;

    @Override // android.os.Parcelable.ClassLoaderCreator
    public Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return this.A00.AKR(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i) {
        return this.A00.newArray(i);
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        Object objAKR = this.A00.AKR(parcel);
        synchronized (AnonymousClass085.A00) {
        }
        return objAKR;
    }
}
