package com.fbpay.w3c.client;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.fbpay.w3c.FBPaymentServiceCardDetailsCallback;
import java.util.ArrayList;
import p000X.AbstractC44815L6u;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.NE0;

/* loaded from: classes9.dex */
public final class W3CClient$fbPaymentServiceCardDetailsCallback$1 extends Binder implements FBPaymentServiceCardDetailsCallback {
    public final /* synthetic */ NE0 A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public W3CClient$fbPaymentServiceCardDetailsCallback$1(NE0 ne0) {
        this();
        this.A00 = ne0;
        C0DX.A09(-501834097, C0DX.A03(-1431082756));
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(1730063349, C0DX.A03(1804295469));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        int iA03 = C0DX.A03(-2085153601);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface("com.fbpay.w3c.FBPaymentServiceCardDetailsCallback");
                if (i == 1) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    int iA032 = C0DX.A03(1009832864);
                    this.A00.A05.postValue(arrayListA0t);
                    C0DX.A09(-765680577, iA032);
                    parcel2.writeNoException();
                    int size = arrayListA0t.size();
                    parcel2.writeInt(size);
                    for (int i4 = 0; i4 < size; i4++) {
                        AbstractC44815L6u.A11(parcel2, arrayListA0t, i4);
                    }
                    i3 = 1746836669;
                    C0DX.A09(i3, iA03);
                    return true;
                }
            } else if (i == 1598968902) {
                parcel2.writeString("com.fbpay.w3c.FBPaymentServiceCardDetailsCallback");
                i3 = 350388303;
                C0DX.A09(i3, iA03);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(1423870877, iA03);
        return zOnTransact;
    }

    public W3CClient$fbPaymentServiceCardDetailsCallback$1() {
        int iA03 = C0DX.A03(629012965);
        attachInterface(this, "com.fbpay.w3c.FBPaymentServiceCardDetailsCallback");
        C0DX.A09(-1131318937, iA03);
    }
}
