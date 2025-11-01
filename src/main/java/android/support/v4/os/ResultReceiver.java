package android.support.v4.os;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import p000X.AbstractC44810L6p;
import p000X.C0DX;
import p000X.C48760NRu;

/* loaded from: classes9.dex */
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(10);
    public IResultReceiver A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            IResultReceiver myResultReceiver = this.A00;
            if (myResultReceiver == null) {
                myResultReceiver = new MyResultReceiver();
                this.A00 = myResultReceiver;
            }
            AbstractC44810L6p.A18(myResultReceiver, parcel);
        }
    }

    public final class MyResultReceiver extends Binder implements IResultReceiver {
        public MyResultReceiver() {
            this();
            C0DX.A09(-2120535402, C0DX.A03(1724869948));
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            C0DX.A09(2117509100, C0DX.A03(897597318));
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            int i3;
            int iA03 = C0DX.A03(-250147080);
            String str = IResultReceiver.A00;
            if (i >= 1) {
                if (i <= 16777215) {
                    parcel.enforceInterface(str);
                    if (i == 1) {
                        parcel.readInt();
                        Parcelable.Creator creator = Bundle.CREATOR;
                        if (parcel.readInt() != 0) {
                            creator.createFromParcel(parcel);
                        }
                        C0DX.A09(-923662967, C0DX.A03(-2071555893));
                        i3 = 151958997;
                        C0DX.A09(i3, iA03);
                        return true;
                    }
                } else if (i == 1598968902) {
                    parcel2.writeString(str);
                    i3 = 1297152264;
                    C0DX.A09(i3, iA03);
                    return true;
                }
            }
            boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
            C0DX.A09(-798119436, iA03);
            return zOnTransact;
        }

        public MyResultReceiver() {
            int iA03 = C0DX.A03(44809228);
            attachInterface(this, IResultReceiver.A00);
            C0DX.A09(-331523751, iA03);
        }
    }
}
