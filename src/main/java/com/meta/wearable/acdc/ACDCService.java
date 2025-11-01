package com.meta.wearable.acdc;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import p000X.C0DX;

/* loaded from: classes8.dex */
public interface ACDCService extends IInterface {

    public abstract class Stub extends Binder implements ACDCService {

        public final class Proxy implements ACDCService {
            public IBinder A00;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                int iA03 = C0DX.A03(-149093859);
                IBinder iBinder = this.A00;
                C0DX.A09(-1767082237, iA03);
                return iBinder;
            }
        }

        public static ACDCService A00(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.meta.wearable.acdc.ACDCService");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ACDCService)) {
                return (ACDCService) iInterfaceQueryLocalInterface;
            }
            Proxy proxy = new Proxy();
            int iA03 = C0DX.A03(-2019598438);
            proxy.A00 = iBinder;
            C0DX.A09(1074288679, iA03);
            return proxy;
        }
    }
}
