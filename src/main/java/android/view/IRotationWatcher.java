package android.view;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p000X.C0DX;
import p000X.C0RU;

/* loaded from: classes9.dex */
public interface IRotationWatcher extends IInterface {

    public abstract class Stub extends Binder implements IRotationWatcher {

        public class Proxy implements IRotationWatcher {
            public Proxy(IBinder iBinder) {
                C0DX.A09(875279929, C0DX.A03(851862653));
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                C0DX.A09(1166090037, C0DX.A03(2136751874));
                return null;
            }

            public String getInterfaceDescriptor() {
                C0DX.A09(1597013778, C0DX.A03(540220819));
                return null;
            }

            @Override // android.view.IRotationWatcher
            public void onRotationChanged(int i) {
                C0DX.A09(-1896582477, C0DX.A03(1888122664));
            }
        }

        public Stub() {
            throw C0RU.createAndThrow();
        }

        public static IRotationWatcher asInterface(IBinder iBinder) {
            return null;
        }

        @Override // android.os.IInterface
        public abstract IBinder asBinder();

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            throw C0RU.createAndThrow();
        }
    }

    void onRotationChanged(int i);
}
