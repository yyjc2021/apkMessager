package p000X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.facebook.wearable.applinks.AppLinkRegisterRequest;
import com.facebook.wearable.applinks.IAppLinkServiceV2$Stub$Proxy;
import com.fbpay.w3c.FBPaymentService;
import com.fbpay.w3c.FBPaymentService$Stub$Proxy;
import com.fbpay.w3c.FBPaymentServiceAddressCallback;
import com.fbpay.w3c.FBPaymentServiceCardDetailsCallback;
import com.fbpay.w3c.FBPaymentServiceContactCallback;
import com.meta.wearable.acdc.common.binderclient.BinderClient;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class NRA implements ServiceConnection {

    /* renamed from: $t */
    public final int f2808$t;
    public final Object A00;
    public final Object A01;

    public NRA(Object obj, Object obj2, int i) {
        this.f2808$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    public static FBPaymentService A00(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.fbpay.w3c.FBPaymentService");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof FBPaymentService)) {
            return (FBPaymentService) iInterfaceQueryLocalInterface;
        }
        FBPaymentService$Stub$Proxy fBPaymentService$Stub$Proxy = new FBPaymentService$Stub$Proxy();
        int iA03 = C0DX.A03(1394179736);
        fBPaymentService$Stub$Proxy.A00 = iBinder;
        C0DX.A09(1561766818, iA03);
        return fBPaymentService$Stub$Proxy;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) throws Throwable {
        int i;
        FBPaymentServiceContactCallback fBPaymentServiceContactCallback;
        FBPaymentService$Stub$Proxy fBPaymentService$Stub$Proxy;
        Parcel parcelObtain;
        IAppLinkServiceV2$Stub$Proxy iAppLinkServiceV2$Stub$Proxy;
        switch (this.f2808$t) {
            case 0:
                C24750yX.A0G(iBinder, 1);
                try {
                    NE0 ne0 = (NE0) this.A01;
                    synchronized (ne0) {
                        try {
                            ne0.A01 = iBinder;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    ((C0U1) this.A00).accept(iBinder);
                    FBPaymentService fBPaymentServiceA00 = A00(iBinder);
                    FBPaymentServiceCardDetailsCallback fBPaymentServiceCardDetailsCallback = ne0.A08;
                    FBPaymentService$Stub$Proxy fBPaymentService$Stub$Proxy2 = (FBPaymentService$Stub$Proxy) fBPaymentServiceA00;
                    int iA03 = C0DX.A03(-59338796);
                    Parcel parcelObtain2 = Parcel.obtain();
                    try {
                        parcelObtain2.writeInterfaceToken("com.fbpay.w3c.FBPaymentService");
                        parcelObtain2.writeStrongInterface(fBPaymentServiceCardDetailsCallback);
                        fBPaymentService$Stub$Proxy2.A00.transact(3, parcelObtain2, null, 1);
                        parcelObtain2.recycle();
                        C0DX.A09(442166915, iA03);
                        FBPaymentService fBPaymentServiceA002 = A00(iBinder);
                        FBPaymentServiceAddressCallback fBPaymentServiceAddressCallback = ne0.A07;
                        FBPaymentService$Stub$Proxy fBPaymentService$Stub$Proxy3 = (FBPaymentService$Stub$Proxy) fBPaymentServiceA002;
                        iA03 = C0DX.A03(-955696107);
                        Parcel parcelObtain3 = Parcel.obtain();
                        try {
                            parcelObtain3.writeInterfaceToken("com.fbpay.w3c.FBPaymentService");
                            parcelObtain3.writeStrongInterface(fBPaymentServiceAddressCallback);
                            fBPaymentService$Stub$Proxy3.A00.transact(5, parcelObtain3, null, 1);
                            parcelObtain3.recycle();
                            C0DX.A09(2120545172, iA03);
                            FBPaymentService fBPaymentServiceA003 = A00(iBinder);
                            fBPaymentServiceContactCallback = ne0.A09;
                            fBPaymentService$Stub$Proxy = (FBPaymentService$Stub$Proxy) fBPaymentServiceA003;
                            iA03 = C0DX.A03(562771180);
                            parcelObtain = Parcel.obtain();
                        } catch (Throwable th2) {
                            th = th2;
                            parcelObtain3.recycle();
                            i = -1973957525;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        parcelObtain2.recycle();
                        i = -385348589;
                    }
                    try {
                        parcelObtain.writeInterfaceToken("com.fbpay.w3c.FBPaymentService");
                        parcelObtain.writeStrongInterface(fBPaymentServiceContactCallback);
                        fBPaymentService$Stub$Proxy.A00.transact(4, parcelObtain, null, 1);
                        parcelObtain.recycle();
                        C0DX.A09(-724606634, iA03);
                        return;
                    } catch (Throwable th4) {
                        th = th4;
                        parcelObtain.recycle();
                        i = -1841593028;
                        C0DX.A09(i, iA03);
                        throw th;
                    }
                } catch (RemoteException unused) {
                    return;
                }
            case 1:
                C24750yX.A0G(componentName, 0);
                BinderClient binderClient = (BinderClient) this.A01;
                componentName.getClassName();
                IInterface iInterface = (IInterface) binderClient.A03.invoke(iBinder);
                binderClient.A00 = iInterface;
                try {
                    ((InterfaceC09350Kg) this.A00).resumeWith(AbstractC42006Jte.A02(iInterface));
                    return;
                } catch (IllegalStateException e) {
                    C18960nH.A0R(binderClient.A02, e, "onServiceConnected: Already resumed, ignoring resume");
                    return;
                }
            default:
                C24750yX.A0G(iBinder, 1);
                AbstractC51209Omj.A00(AbstractC50862Ofx.A00(8), "onServiceConnected: IPC server IAppLinkServiceV2 is connected");
                C51251OoY c51251OoY = (C51251OoY) this.A01;
                if (c51251OoY.A0M) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(AbstractC50862Ofx.A00(76));
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IAppLinkServiceV2$Stub$Proxy)) {
                        iAppLinkServiceV2$Stub$Proxy = new IAppLinkServiceV2$Stub$Proxy();
                        int iA032 = C0DX.A03(1644906679);
                        iAppLinkServiceV2$Stub$Proxy.A00 = iBinder;
                        C0DX.A09(1003704868, iA032);
                    } else {
                        iAppLinkServiceV2$Stub$Proxy = (IAppLinkServiceV2$Stub$Proxy) iInterfaceQueryLocalInterface;
                    }
                    c51251OoY.A03 = iAppLinkServiceV2$Stub$Proxy;
                }
                C51251OoY.A01((AppLinkRegisterRequest) this.A00, c51251OoY);
                return;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        switch (this.f2808$t) {
            case 0:
                NE0 ne0 = (NE0) this.A01;
                synchronized (ne0) {
                    ne0.A00 = null;
                    ne0.A01 = null;
                }
                return;
            case 1:
                C24750yX.A0G(componentName, 0);
                BinderClient binderClient = (BinderClient) this.A01;
                String str = binderClient.A02;
                C18960nH.A0E(str, AbstractC10760Rg.A0a("onServiceDisconnected: Disconnected from ", componentName.getClassName(), '.'));
                try {
                    if (binderClient.A00 != null) {
                        binderClient.A01.unbindService(this);
                    }
                } catch (IllegalStateException e) {
                    C18960nH.A0H(str, "Failed to unbind service upon onServiceDisconnected", e);
                }
                binderClient.A00 = null;
                return;
            default:
                C18960nH.A0H(AbstractC50862Ofx.A00(8), "onServiceDisconnected IPC server IAppLinkServiceV2 has disconnected", null);
                C51251OoY c51251OoY = (C51251OoY) this.A01;
                Function1 function1 = c51251OoY.A0F;
                if (function1 != null) {
                    function1.invoke(Pg1.A06);
                }
                C51251OoY.A03(c51251OoY);
                return;
        }
    }
}
