package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsService;
import android.support.customtabs.ICustomTabsService$Stub$Proxy;
import androidx.browser.customtabs.CustomTabsClient$2;
import com.spotify.sdk.android.auth.AuthorizationRequest;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NRB implements ServiceConnection {
    public Context A00;
    public final /* synthetic */ AuthorizationRequest A01;
    public final /* synthetic */ C49961O5y A02;

    public NRB(AuthorizationRequest authorizationRequest, C49961O5y c49961O5y) {
        this.A02 = c49961O5y;
        this.A01 = authorizationRequest;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.support.customtabs.ICustomTabsService] */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ICustomTabsService$Stub$Proxy iCustomTabsService$Stub$Proxy;
        ICustomTabsService$Stub$Proxy iCustomTabsService$Stub$Proxy2;
        int iA03;
        Parcel parcelObtain;
        Parcel parcelObtain2;
        if (this.A00 == null) {
            throw AnonymousClass001.A0P("Custom Tabs Service connected before an applicationcontext has been provided.");
        }
        if (iBinder == null) {
            iCustomTabsService$Stub$Proxy = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ICustomTabsService.A00);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ICustomTabsService)) {
                ICustomTabsService$Stub$Proxy iCustomTabsService$Stub$Proxy3 = new ICustomTabsService$Stub$Proxy();
                int iA032 = C0DX.A03(1358281000);
                iCustomTabsService$Stub$Proxy3.A00 = iBinder;
                C0DX.A09(1189365140, iA032);
                iCustomTabsService$Stub$Proxy = iCustomTabsService$Stub$Proxy3;
            } else {
                iCustomTabsService$Stub$Proxy = (ICustomTabsService) iInterfaceQueryLocalInterface;
            }
        }
        C48078MtF c48078MtF = new C48078MtF(componentName, this.A00, iCustomTabsService$Stub$Proxy, this);
        try {
            iCustomTabsService$Stub$Proxy2 = (ICustomTabsService$Stub$Proxy) c48078MtF.A02;
            iA03 = C0DX.A03(-88062666);
            parcelObtain = Parcel.obtain();
            parcelObtain2 = Parcel.obtain();
        } catch (RemoteException unused) {
        }
        try {
            parcelObtain.writeInterfaceToken(ICustomTabsService.A00);
            parcelObtain.writeLong(0L);
            AbstractC44812L6r.A1J(iCustomTabsService$Stub$Proxy2.A00, parcelObtain, parcelObtain2, 2);
            parcelObtain2.readInt();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-1467466138, iA03);
            C49961O5y c49961O5y = this.A02;
            CustomTabsClient$2 customTabsClient$2 = new CustomTabsClient$2(new C46995MZr(), c48078MtF);
            C46821MRl c46821MRl = null;
            try {
                ICustomTabsService iCustomTabsService = c48078MtF.A02;
                ICustomTabsService$Stub$Proxy iCustomTabsService$Stub$Proxy4 = (ICustomTabsService$Stub$Proxy) iCustomTabsService;
                int iA033 = C0DX.A03(113561412);
                Parcel parcelObtain3 = Parcel.obtain();
                Parcel parcelObtain4 = Parcel.obtain();
                try {
                    parcelObtain3.writeInterfaceToken(ICustomTabsService.A00);
                    parcelObtain3.writeStrongInterface(customTabsClient$2);
                    iCustomTabsService$Stub$Proxy4.A00.transact(3, parcelObtain3, parcelObtain4, 0);
                    parcelObtain4.readException();
                    boolean z = parcelObtain4.readInt() != 0;
                    parcelObtain4.recycle();
                    parcelObtain3.recycle();
                    C0DX.A09(-134261549, iA033);
                    if (z) {
                        ComponentName componentName2 = c48078MtF.A00;
                        c46821MRl = new C46821MRl();
                        c46821MRl.A02 = iCustomTabsService;
                        c46821MRl.A01 = customTabsClient$2;
                        c46821MRl.A00 = componentName2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                } catch (Throwable th) {
                    parcelObtain4.recycle();
                    parcelObtain3.recycle();
                    C0DX.A09(1965144289, iA033);
                    throw th;
                }
            } catch (RemoteException unused2) {
            }
            c49961O5y.A01 = c46821MRl;
            if (c46821MRl == null) {
                NRB nrb = c49961O5y.A02;
                if (nrb != null) {
                    c49961O5y.A00.unbindService(nrb);
                    c49961O5y.A01 = null;
                    c49961O5y.A02 = null;
                }
                C49961O5y.A00(c49961O5y);
                return;
            }
            NEi nEi = new NEi();
            C46821MRl c46821MRl2 = c49961O5y.A01;
            Intent intent = nEi.A01;
            intent.setPackage(c46821MRl2.A00.getPackageName());
            IBinder iBinderAsBinder = c46821MRl2.A01.asBinder();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBinder("android.support.customtabs.extra.SESSION", iBinderAsBinder);
            intent.putExtras(bundleA0G);
            nEi.A01().A00(c49961O5y.A00, this.A01.A00());
            c49961O5y.A03 = true;
        } catch (Throwable th2) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C0DX.A09(-1092528197, iA03);
            throw th2;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        C49961O5y c49961O5y = this.A02;
        c49961O5y.A01 = null;
        c49961O5y.A02 = null;
    }

    public NRB() {
    }
}
