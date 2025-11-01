package android.content.p001pm;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p000X.AbstractC44811L6q;
import p000X.C0DX;
import p000X.C0RU;

/* loaded from: classes10.dex */
public interface IPackageInstallObserver extends IInterface {
    public static final String DESCRIPTOR = "android.content.pm.IPackageInstallObserver";

    public class Default implements IPackageInstallObserver {
        public Default() {
            C0DX.A09(1846929836, C0DX.A03(-1052370264));
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            C0DX.A09(15400188, C0DX.A03(2055961596));
            return null;
        }

        @Override // android.content.p001pm.IPackageInstallObserver
        public void packageInstalled(String str, int i) {
            C0DX.A09(952351721, C0DX.A03(393750196));
        }
    }

    public abstract class Stub extends Binder implements IPackageInstallObserver {
        public static final int TRANSACTION_packageInstalled = 1;

        public final class Proxy implements IPackageInstallObserver {
            public IBinder A00;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                int iA03 = C0DX.A03(-1559776657);
                IBinder iBinder = this.A00;
                C0DX.A09(1064988443, iA03);
                return iBinder;
            }

            @Override // android.content.p001pm.IPackageInstallObserver
            public void packageInstalled(String str, int i) {
                int iA03 = C0DX.A03(43610846);
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPackageInstallObserver.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    AbstractC44811L6q.A0v(this.A00, parcelObtain);
                    parcelObtain.recycle();
                    C0DX.A09(1660444843, iA03);
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    C0DX.A09(1861678781, iA03);
                    throw th;
                }
            }
        }

        public Stub() {
            throw C0RU.createAndThrow();
        }

        public static IPackageInstallObserver asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IPackageInstallObserver.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IPackageInstallObserver)) {
                return (IPackageInstallObserver) iInterfaceQueryLocalInterface;
            }
            Proxy proxy = new Proxy();
            int iA03 = C0DX.A03(1937332923);
            proxy.A00 = iBinder;
            C0DX.A09(-573793419, iA03);
            return proxy;
        }

        @Override // android.os.IInterface
        public abstract IBinder asBinder();

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            throw C0RU.createAndThrow();
        }
    }

    void packageInstalled(String str, int i);
}
