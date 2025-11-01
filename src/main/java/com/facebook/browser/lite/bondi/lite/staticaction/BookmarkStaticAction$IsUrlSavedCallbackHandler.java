package com.facebook.browser.lite.bondi.lite.staticaction;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.facebook.browser.lite.ipc.IsUrlSavedCallback;
import p000X.C0DX;
import p000X.C18P;
import p000X.C49089NgL;
import p000X.N7R;
import p000X.OD8;

/* loaded from: classes9.dex */
public final class BookmarkStaticAction$IsUrlSavedCallbackHandler extends Binder implements IsUrlSavedCallback {
    public final /* synthetic */ C49089NgL A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BookmarkStaticAction$IsUrlSavedCallbackHandler(C49089NgL c49089NgL) {
        this();
        this.A00 = c49089NgL;
        C0DX.A09(-2097441169, C0DX.A03(-766825069));
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(-285222794, C0DX.A03(907699773));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        int iA03 = C0DX.A03(-917294732);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface("com.facebook.browser.lite.ipc.IsUrlSavedCallback");
                if (i == 1) {
                    String string = parcel.readString();
                    boolean zA1S = C18P.A1S(parcel);
                    int iA032 = C0DX.A03(324165786);
                    N7R.A00(new OD8(this.A00, string, zA1S));
                    C0DX.A09(-735322374, iA032);
                    i3 = -1550563252;
                    C0DX.A09(i3, iA03);
                    return true;
                }
            } else if (i == 1598968902) {
                parcel2.writeString("com.facebook.browser.lite.ipc.IsUrlSavedCallback");
                i3 = -253959950;
                C0DX.A09(i3, iA03);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(-155589598, iA03);
        return zOnTransact;
    }

    public BookmarkStaticAction$IsUrlSavedCallbackHandler() {
        int iA03 = C0DX.A03(1477883099);
        attachInterface(this, "com.facebook.browser.lite.ipc.IsUrlSavedCallback");
        C0DX.A09(-434061635, iA03);
    }
}
