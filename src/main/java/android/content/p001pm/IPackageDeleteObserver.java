package android.content.p001pm;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p000X.AbstractC44811L6q;
import p000X.C0DX;
import p000X.C0RU;

/* loaded from: classes10.dex */
public interface IPackageDeleteObserver extends IInterface {

    public class Default implements IPackageDeleteObserver {
        public Default() {
            C0DX.A09(1912131154, C0DX.A03(-214735932));
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            C0DX.A09(1731737303, C0DX.A03(-933344687));
            return null;
        }

        @Override // android.content.p001pm.IPackageDeleteObserver
        public void packageDeleted(String str, int i) {
            C0DX.A09(-1239064402, C0DX.A03(930603236));
        }
    }

    public abstract class Stub extends Binder implements IPackageDeleteObserver {
        public static final String DESCRIPTOR = "android.content.pm.IPackageDeleteObserver";
        public static final int TRANSACTION_packageDeleted = 1;

        public final class Proxy implements IPackageDeleteObserver {
            public IBinder A00;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                int iA03 = C0DX.A03(1498936852);
                IBinder iBinder = this.A00;
                C0DX.A09(-833390286, iA03);
                return iBinder;
            }

            @Override // android.content.p001pm.IPackageDeleteObserver
            public void packageDeleted(String str, int i) {
                int iA03 = C0DX.A03(-632869755);
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    AbstractC44811L6q.A0v(this.A00, parcelObtain);
                    parcelObtain.recycle();
                    C0DX.A09(-609766516, iA03);
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    C0DX.A09(-1161966762, iA03);
                    throw th;
                }
            }
        }

        public Stub() {
            throw C0RU.createAndThrow();
        }

        public static IPackageDeleteObserver asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IPackageDeleteObserver)) {
                return (IPackageDeleteObserver) iInterfaceQueryLocalInterface;
            }
            Proxy proxy = new Proxy();
            int iA03 = C0DX.A03(2125331818);
            proxy.A00 = iBinder;
            C0DX.A09(-269927505, iA03);
            return proxy;
        }

        @Override // android.os.IInterface
        public abstract IBinder asBinder();

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            throw C0RU.createAndThrow();
        }
    }

    void packageDeleted(String str, int i);
}
