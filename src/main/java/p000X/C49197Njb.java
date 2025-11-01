package p000X;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: X.Njb */
/* loaded from: classes9.dex */
public final class C49197Njb implements InterfaceC50448OTd {
    public IBinder A00;

    @Override // p000X.InterfaceC50448OTd
    public void Bcr(int i) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.gcm.INetworkTaskCallback");
            parcelObtain.writeInt(i);
            AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 2);
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }
}
