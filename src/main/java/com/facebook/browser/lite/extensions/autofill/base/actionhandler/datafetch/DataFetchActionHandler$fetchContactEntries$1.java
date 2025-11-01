package com.facebook.browser.lite.extensions.autofill.base.actionhandler.datafetch;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.facebook.browser.lite.ipc.AutofillContactDataCallback;
import java.util.ArrayList;
import java.util.List;
import p000X.BTK;
import p000X.C0DX;
import p000X.C100314mH;
import p000X.C24750yX;
import p000X.NG9;

/* loaded from: classes9.dex */
public final class DataFetchActionHandler$fetchContactEntries$1 extends Binder implements AutofillContactDataCallback {
    public final /* synthetic */ NG9 A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DataFetchActionHandler$fetchContactEntries$1(NG9 ng9) {
        this();
        this.A00 = ng9;
        C0DX.A09(543317731, C0DX.A03(-1671817906));
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(595727461, C0DX.A03(340444089));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        int iA03 = C0DX.A03(1068407367);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface("com.facebook.browser.lite.ipc.AutofillContactDataCallback");
                if (i == 1) {
                    ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                    int iA032 = C0DX.A03(-2101264641);
                    C24750yX.A0G(arrayListCreateStringArrayList, 0);
                    NG9 ng9 = this.A00;
                    BTK btk = ng9.A07.A0K;
                    List listA05 = C100314mH.A05(ng9, arrayListCreateStringArrayList);
                    C24750yX.A0G(listA05, 0);
                    btk.A01 = listA05;
                    C0DX.A09(876066721, iA032);
                    i3 = 1681541556;
                    C0DX.A09(i3, iA03);
                    return true;
                }
            } else if (i == 1598968902) {
                parcel2.writeString("com.facebook.browser.lite.ipc.AutofillContactDataCallback");
                i3 = -1746015955;
                C0DX.A09(i3, iA03);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(-812655039, iA03);
        return zOnTransact;
    }

    public DataFetchActionHandler$fetchContactEntries$1() {
        int iA03 = C0DX.A03(277936071);
        attachInterface(this, "com.facebook.browser.lite.ipc.AutofillContactDataCallback");
        C0DX.A09(1177855588, iA03);
    }
}
