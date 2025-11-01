package androidx.browser.customtabs;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C46995MZr;
import p000X.C48078MtF;
import p000X.RunnableC59625TuF;
import p000X.RunnableC59626TuH;
import p000X.RunnableC59627TuI;
import p000X.RunnableC59628TuJ;
import p000X.RunnableC59629TuK;
import p000X.RunnableC59630TuL;
import p000X.RunnableC59631TuM;
import p000X.RunnableC59632TuN;
import p000X.TuG;
import p000X.TvR;

/* loaded from: classes11.dex */
public final class CustomTabsClient$2 extends Binder implements ICustomTabsCallback {
    public Handler A00;
    public final /* synthetic */ C46995MZr A01;
    public final /* synthetic */ C48078MtF A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomTabsClient$2(C46995MZr c46995MZr, C48078MtF c48078MtF) {
        this();
        this.A02 = c48078MtF;
        this.A01 = c46995MZr;
        int iA03 = C0DX.A03(384519775);
        this.A00 = AnonymousClass001.A09();
        C0DX.A09(1799872716, iA03);
    }

    public static Bundle A00(Parcel parcel) {
        return (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(1811810145, C0DX.A03(1292419511));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        int iA03;
        int i4;
        int iA032;
        int i5;
        int iA033 = C0DX.A03(1998126708);
        String str = ICustomTabsCallback.A00;
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface(str);
                switch (i) {
                    case 2:
                        parcel.readInt();
                        Bundle bundleA00 = A00(parcel);
                        iA03 = C0DX.A03(1410601498);
                        if (this.A01 == null) {
                            i4 = 342474511;
                        } else {
                            this.A00.post(new TuG(bundleA00, this));
                            i4 = -345134098;
                        }
                        C0DX.A09(i4, iA03);
                        i3 = -1519841439;
                        C0DX.A09(i3, iA033);
                        return true;
                    case 3:
                        parcel.readString();
                        Bundle bundleA002 = A00(parcel);
                        iA03 = C0DX.A03(280857892);
                        if (this.A01 == null) {
                            i4 = -1466254445;
                        } else {
                            this.A00.post(new RunnableC59626TuH(bundleA002, this));
                            i4 = -874376074;
                        }
                        C0DX.A09(i4, iA03);
                        i3 = -1519841439;
                        C0DX.A09(i3, iA033);
                        return true;
                    case 4:
                        Bundle bundleA003 = A00(parcel);
                        iA032 = C0DX.A03(-254870466);
                        if (this.A01 == null) {
                            i5 = -1393329243;
                        } else {
                            this.A00.post(new RunnableC59627TuI(bundleA003, this));
                            i5 = 1624761050;
                        }
                        C0DX.A09(i5, iA032);
                        parcel2.writeNoException();
                        i3 = -1519841439;
                        C0DX.A09(i3, iA033);
                        return true;
                    case 5:
                        parcel.readString();
                        Bundle bundleA004 = A00(parcel);
                        iA032 = C0DX.A03(-1411054007);
                        if (this.A01 == null) {
                            i5 = -571922823;
                        } else {
                            this.A00.post(new RunnableC59628TuJ(bundleA004, this));
                            i5 = 1714819642;
                        }
                        C0DX.A09(i5, iA032);
                        parcel2.writeNoException();
                        i3 = -1519841439;
                        C0DX.A09(i3, iA033);
                        return true;
                    case 6:
                        parcel.readInt();
                        Uri uri = (Uri) (parcel.readInt() != 0 ? Uri.CREATOR.createFromParcel(parcel) : null);
                        parcel.readInt();
                        Bundle bundleA005 = A00(parcel);
                        iA03 = C0DX.A03(-929785878);
                        if (this.A01 == null) {
                            i4 = 1174877577;
                        } else {
                            this.A00.post(new TvR(uri, bundleA005, this));
                            i4 = -800058247;
                        }
                        C0DX.A09(i4, iA03);
                        i3 = -1519841439;
                        C0DX.A09(i3, iA033);
                        return true;
                    case 7:
                        parcel.readString();
                        Parcelable.Creator creator = Bundle.CREATOR;
                        if (parcel.readInt() != 0) {
                            creator.createFromParcel(parcel);
                        }
                        C0DX.A09(this.A01 == null ? -1577857650 : 196303901, C0DX.A03(130179932));
                        parcel2.writeNoException();
                        parcel2.writeInt(0);
                        i3 = -1519841439;
                        C0DX.A09(i3, iA033);
                        return true;
                    case 8:
                        parcel.readInt();
                        parcel.readInt();
                        Bundle bundleA006 = A00(parcel);
                        iA03 = C0DX.A03(-969784953);
                        if (this.A01 == null) {
                            i4 = 776988062;
                        } else {
                            this.A00.post(new RunnableC59629TuK(bundleA006, this));
                            i4 = -2125804126;
                        }
                        C0DX.A09(i4, iA03);
                        i3 = -1519841439;
                        C0DX.A09(i3, iA033);
                        return true;
                    case 9:
                        Bundle bundleA007 = A00(parcel);
                        iA03 = C0DX.A03(-1955902456);
                        if (this.A01 == null) {
                            i4 = 376858216;
                        } else {
                            this.A00.post(new RunnableC59630TuL(bundleA007, this));
                            i4 = -1292394067;
                        }
                        C0DX.A09(i4, iA03);
                        i3 = -1519841439;
                        C0DX.A09(i3, iA033);
                        return true;
                    case 10:
                        parcel.readInt();
                        parcel.readInt();
                        parcel.readInt();
                        parcel.readInt();
                        parcel.readInt();
                        Bundle bundleA008 = A00(parcel);
                        iA03 = C0DX.A03(-722379985);
                        if (this.A01 == null) {
                            i4 = -1584273715;
                        } else {
                            this.A00.post(new RunnableC59631TuM(bundleA008, this));
                            i4 = -578802765;
                        }
                        C0DX.A09(i4, iA03);
                        i3 = -1519841439;
                        C0DX.A09(i3, iA033);
                        return true;
                    case 11:
                        Bundle bundleA009 = A00(parcel);
                        iA03 = C0DX.A03(556096963);
                        if (this.A01 == null) {
                            i4 = 1183621324;
                        } else {
                            this.A00.post(new RunnableC59632TuN(bundleA009, this));
                            i4 = 1380064537;
                        }
                        C0DX.A09(i4, iA03);
                        i3 = -1519841439;
                        C0DX.A09(i3, iA033);
                        return true;
                    case 12:
                        Bundle bundleA0010 = A00(parcel);
                        iA03 = C0DX.A03(-823600047);
                        if (this.A01 == null) {
                            i4 = -456507229;
                        } else {
                            this.A00.post(new RunnableC59625TuF(bundleA0010, this));
                            i4 = 1232129958;
                        }
                        C0DX.A09(i4, iA03);
                        i3 = -1519841439;
                        C0DX.A09(i3, iA033);
                        return true;
                }
            }
            if (i == 1598968902) {
                parcel2.writeString(str);
                i3 = -119753359;
                C0DX.A09(i3, iA033);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(845529007, iA033);
        return zOnTransact;
    }

    public CustomTabsClient$2() {
        int iA03 = C0DX.A03(88679620);
        attachInterface(this, ICustomTabsCallback.A00);
        C0DX.A09(-1375888170, iA03);
    }
}
