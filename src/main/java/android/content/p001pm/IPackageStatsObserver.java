package android.content.p001pm;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.C0DX;
import p000X.C0RU;

/* loaded from: classes10.dex */
public interface IPackageStatsObserver extends IInterface {

    public class Default implements IPackageStatsObserver {
        public Default() {
            C0DX.A09(-607460197, C0DX.A03(-441966429));
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            C0DX.A09(-862667109, C0DX.A03(-1299164003));
            return null;
        }

        @Override // android.content.p001pm.IPackageStatsObserver
        public void onGetStatsCompleted(PackageStats packageStats, boolean z) {
            C0DX.A09(1564813931, C0DX.A03(-330792166));
        }
    }

    public abstract class Stub extends Binder implements IPackageStatsObserver {
        public static final String DESCRIPTOR = "android.content.pm.IPackageStatsObserver";
        public static final int TRANSACTION_onGetStatsCompleted = 1;

        public final class Proxy implements IPackageStatsObserver {
            public IBinder A00;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                int iA03 = C0DX.A03(-1052249575);
                IBinder iBinder = this.A00;
                C0DX.A09(-1423125063, iA03);
                return iBinder;
            }

            @Override // android.content.p001pm.IPackageStatsObserver
            public void onGetStatsCompleted(PackageStats packageStats, boolean z) {
                int iA03 = C0DX.A03(-1295317425);
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, packageStats, 0);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.A00.transact(1, parcelObtain, null, 1);
                    parcelObtain.recycle();
                    C0DX.A09(1321584338, iA03);
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    C0DX.A09(1371349172, iA03);
                    throw th;
                }
            }
        }

        public Stub() {
            throw C0RU.createAndThrow();
        }

        public static IPackageStatsObserver asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IPackageStatsObserver)) {
                return (IPackageStatsObserver) iInterfaceQueryLocalInterface;
            }
            Proxy proxy = new Proxy();
            int iA03 = C0DX.A03(-1814232755);
            proxy.A00 = iBinder;
            C0DX.A09(2064564925, iA03);
            return proxy;
        }

        @Override // android.os.IInterface
        public abstract IBinder asBinder();

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            throw C0RU.createAndThrow();
        }
    }

    public class _Parcel {
        public static Object readTypedObject(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        public static void writeTypedObject(Parcel parcel, Parcelable parcelable, int i) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i);
            }
        }
    }

    void onGetStatsCompleted(PackageStats packageStats, boolean z);
}
