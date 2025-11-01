package p000X;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.GetServiceRequest;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.IGmsServiceBroker;
import com.google.android.gms.common.internal.zzad;
import com.google.android.gms.common.internal.zzd;
import com.google.android.gms.common.internal.zzk;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.4LL */
/* loaded from: classes3.dex */
public abstract class C4LL {
    public static final Feature[] A0T = new Feature[0];
    public int A00;
    public int A01;
    public long A03;
    public long A04;
    public long A05;
    public IInterface A06;
    public C4ES A08;
    public IGmsServiceBroker A09;
    public C35111fL A0A;
    public ServiceConnectionC35091fJ A0D;
    public final int A0E;
    public final Context A0F;
    public final Handler A0G;
    public final InterfaceC875445p A0H;
    public final AnonymousClass487 A0I;
    public final String A0L;
    public final Looper A0N;
    public final L7F A0O;
    public final C33661cQ A0P;
    public volatile String A0R;
    public volatile String A0S = null;
    public final Object A0J = new Object();
    public final Object A0K = new Object();
    public final ArrayList A0M = new ArrayList();
    public int A02 = 1;
    public ConnectionResult A07 = null;
    public boolean A0C = false;
    public volatile zzk A0Q = null;
    public AtomicInteger A0B = new AtomicInteger(0);

    public C4LL(Context context, Looper looper, L7F l7f, InterfaceC875445p interfaceC875445p, AnonymousClass487 anonymousClass487, C33661cQ c33661cQ, String str, int i) {
        if (context != null) {
            this.A0F = context;
            if (looper != null) {
                this.A0N = looper;
                if (c33661cQ != null) {
                    this.A0P = c33661cQ;
                    this.A0O = l7f;
                    this.A0G = new HandlerC35011fB(looper) { // from class: X.1fF
                        public final /* synthetic */ C4LL A00;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public HandlerC35051fF(Looper looper2, C4LL this) {
                            super(looper2);
                            c4ll = this;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:132:0x001c  */
                        @Override // android.os.Handler
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void handleMessage(Message message) throws ClassNotFoundException {
                            AbstractC63592uK abstractC63592uK;
                            Object obj;
                            ConnectionResult connectionResult;
                            C4LL c4ll;
                            ConnectionResult connectionResult2;
                            C4LL c4ll2 = c4ll;
                            if (c4ll2.A0B.get() == message.arg1) {
                                int i2 = message.what;
                                if ((i2 != 1 && i2 != 7 && i2 != 4 && i2 != 5) || c4ll2.BW3()) {
                                    int i3 = message.what;
                                    if (i3 != 4) {
                                        if (i3 != 5) {
                                            if (i3 == 3) {
                                                Object obj2 = message.obj;
                                                connectionResult2 = new ConnectionResult(message.arg2, obj2 instanceof PendingIntent ? (PendingIntent) obj2 : null);
                                            } else {
                                                if (i3 == 6) {
                                                    C4LL.A00(null, c4ll2, 5);
                                                    InterfaceC875445p interfaceC875445p2 = c4ll2.A0H;
                                                    if (interfaceC875445p2 != null) {
                                                        ((C35031fD) interfaceC875445p2).A00.Bxf(message.arg2);
                                                    }
                                                    c4ll2.A09(message.arg2);
                                                    C4LL.A01(null, c4ll2, 5, 1);
                                                    return;
                                                }
                                                if (i3 != 2 || c4ll2.isConnected()) {
                                                    int i4 = message.what;
                                                    if (i4 != 2 && i4 != 1 && i4 != 7) {
                                                        Log.wtf("GmsClient", AbstractC10760Rg.A0V(AbstractC44809L6o.A00(220), i4), new Exception());
                                                        return;
                                                    }
                                                    abstractC63592uK = (AbstractC63592uK) message.obj;
                                                    synchronized (abstractC63592uK) {
                                                        obj = abstractC63592uK.A00;
                                                        if (abstractC63592uK.A01) {
                                                            Log.w("GmsClient", AbstractC10760Rg.A0k("Callback proxy ", abstractC63592uK.toString(), " being reused. This is not safe."));
                                                        }
                                                    }
                                                    if (obj != null) {
                                                        AbstractC63582uJ abstractC63582uJ = (AbstractC63582uJ) abstractC63592uK;
                                                        int i5 = abstractC63582uJ.A00;
                                                        if (i5 != 0) {
                                                            C4LL.A00(null, abstractC63582uJ.A02, 1);
                                                            Bundle bundle = abstractC63582uJ.A01;
                                                            connectionResult = new ConnectionResult(i5, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null);
                                                        } else if (!abstractC63582uJ.A00()) {
                                                            C4LL.A00(null, abstractC63582uJ.A02, 1);
                                                            connectionResult = new ConnectionResult(8, null);
                                                        }
                                                        if (abstractC63582uJ instanceof C2HZ) {
                                                            c4ll = ((C2HZ) abstractC63582uJ).A01;
                                                            AnonymousClass487 anonymousClass4872 = c4ll.A0I;
                                                            if (anonymousClass4872 != null) {
                                                                ((C35041fE) anonymousClass4872).A00.Bxa(connectionResult);
                                                            }
                                                        } else {
                                                            c4ll = ((C48652Ci) abstractC63582uJ).A00;
                                                            c4ll.A08.CPU(connectionResult);
                                                        }
                                                        c4ll.A01 = connectionResult.A01;
                                                        c4ll.A05 = System.currentTimeMillis();
                                                    }
                                                    synchronized (abstractC63592uK) {
                                                        abstractC63592uK.A01 = true;
                                                    }
                                                }
                                            }
                                        }
                                        c4ll2.A08.CPU(connectionResult2);
                                        c4ll2.A01 = connectionResult2.A01;
                                        c4ll2.A05 = System.currentTimeMillis();
                                        return;
                                    }
                                    c4ll2.A07 = new ConnectionResult(message.arg2);
                                    if (!c4ll2.A0C) {
                                        String strA07 = c4ll2.A07();
                                        if (!TextUtils.isEmpty(strA07) && !TextUtils.isEmpty(null)) {
                                            try {
                                                Class.forName(strA07);
                                                if (!c4ll2.A0C) {
                                                    C4LL.A00(null, c4ll2, 3);
                                                    return;
                                                }
                                            } catch (ClassNotFoundException unused) {
                                            }
                                        }
                                    }
                                    connectionResult2 = c4ll2.A07;
                                    if (connectionResult2 == null) {
                                        connectionResult2 = new ConnectionResult(8);
                                    }
                                    c4ll2.A08.CPU(connectionResult2);
                                    c4ll2.A01 = connectionResult2.A01;
                                    c4ll2.A05 = System.currentTimeMillis();
                                    return;
                                }
                                synchronized (abstractC63592uK) {
                                    abstractC63592uK.A00 = null;
                                }
                                ArrayList arrayList = abstractC63592uK.A02.A0M;
                                synchronized (arrayList) {
                                    arrayList.remove(abstractC63592uK);
                                }
                                return;
                            }
                            int i6 = message.what;
                            if (i6 != 2 && i6 != 1 && i6 != 7) {
                                return;
                            }
                            abstractC63592uK = (AbstractC63592uK) message.obj;
                            synchronized (abstractC63592uK) {
                            }
                        }
                    };
                    this.A0E = i;
                    this.A0H = interfaceC875445p;
                    this.A0I = anonymousClass487;
                    this.A0L = str;
                    return;
                }
                C1ZW.A03(c33661cQ, "Supervisor must not be null");
            } else {
                C1ZW.A03(looper2, "Looper must not be null");
            }
        } else {
            C1ZW.A03(context, "Context must not be null");
        }
        throw C0RU.createAndThrow();
    }

    public static final void A00(IInterface iInterface, C4LL c4ll, int i) {
        C35111fL c35111fL;
        C1ZW.A07((i == 4) == (iInterface != null));
        synchronized (c4ll.A0J) {
            c4ll.A02 = i;
            c4ll.A06 = iInterface;
            Bundle bundleA0G = null;
            if (i == 1) {
                ServiceConnectionC35091fJ serviceConnectionC35091fJ = c4ll.A0D;
                if (serviceConnectionC35091fJ != null) {
                    C33661cQ c33661cQ = c4ll.A0P;
                    C35111fL c35111fL2 = c4ll.A0A;
                    String str = c35111fL2.A00;
                    C1ZW.A02(str);
                    c33661cQ.A03(serviceConnectionC35091fJ, new C35131fN(str, c35111fL2.A01));
                    c4ll.A0D = null;
                }
            } else if (i == 2 || i == 3) {
                ServiceConnectionC35091fJ serviceConnectionC35091fJ2 = c4ll.A0D;
                if (serviceConnectionC35091fJ2 != null && (c35111fL = c4ll.A0A) != null) {
                    Log.e("GmsClient", AbstractC10760Rg.A0x("Calling connect() while still connected, missing disconnect() for ", c35111fL.A00, " on ", SignInWithGoogleFetchHelper.PROVIDER_PACKAGE));
                    C33661cQ c33661cQ2 = c4ll.A0P;
                    C35111fL c35111fL3 = c4ll.A0A;
                    String str2 = c35111fL3.A00;
                    C1ZW.A02(str2);
                    c33661cQ2.A03(serviceConnectionC35091fJ2, new C35131fN(str2, c35111fL3.A01));
                    c4ll.A0B.incrementAndGet();
                }
                AtomicInteger atomicInteger = c4ll.A0B;
                ServiceConnectionC35091fJ serviceConnectionC35091fJ3 = new ServiceConnection(atomicInteger.get()) { // from class: X.1fJ
                    public final int A00;

                    public ServiceConnectionC35091fJ(int i2) {
                        this.A00 = i2;
                    }

                    @Override // android.content.ServiceConnection
                    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                        Handler handler;
                        Message messageObtainMessage;
                        int i2;
                        int i3;
                        C4LL c4ll2 = this.A01;
                        if (iBinder == null) {
                            synchronized (c4ll2.A0J) {
                                i2 = c4ll2.A02;
                            }
                            if (i2 == 3) {
                                c4ll2.A0C = true;
                                i3 = 5;
                            } else {
                                i3 = 4;
                            }
                            handler = c4ll2.A0G;
                            messageObtainMessage = handler.obtainMessage(i3, c4ll2.A0B.get(), 16);
                        } else {
                            synchronized (c4ll2.A0K) {
                                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                                c4ll2.A09 = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGmsServiceBroker)) ? new zzad(iBinder) : (IGmsServiceBroker) iInterfaceQueryLocalInterface;
                            }
                            int i4 = this.A00;
                            C48652Ci c48652Ci = new C48652Ci(null, c4ll2, 0);
                            handler = c4ll2.A0G;
                            messageObtainMessage = handler.obtainMessage(7, i4, -1, c48652Ci);
                        }
                        handler.sendMessage(messageObtainMessage);
                    }

                    @Override // android.content.ServiceConnection
                    public final void onServiceDisconnected(ComponentName componentName) {
                        C4LL c4ll2 = this.A01;
                        synchronized (c4ll2.A0K) {
                            c4ll2.A09 = null;
                        }
                        int i2 = this.A00;
                        Handler handler = c4ll2.A0G;
                        handler.sendMessage(handler.obtainMessage(6, i2, 1));
                    }
                };
                c4ll.A0D = serviceConnectionC35091fJ3;
                C35111fL c35111fL4 = new C35111fL(c4ll.A08(), c4ll.A05());
                c4ll.A0A = c35111fL4;
                boolean z = c35111fL4.A01;
                if (z && c4ll.B0S() < 17895000) {
                    throw AnonymousClass001.A0P("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(c35111fL4.A00)));
                }
                C33661cQ c33661cQ3 = c4ll.A0P;
                String str3 = c35111fL4.A00;
                C1ZW.A02(str3);
                String strA0Y = c4ll.A0L;
                if (strA0Y == null) {
                    strA0Y = AnonymousClass001.A0Y(c4ll.A0F);
                }
                ConnectionResult connectionResultA01 = c33661cQ3.A01(serviceConnectionC35091fJ3, new C35131fN(str3, z), strA0Y);
                int i2 = connectionResultA01.A01;
                if (i2 != 0) {
                    Log.w("GmsClient", AbstractC10760Rg.A0x("unable to connect to service: ", c4ll.A0A.A00, " on ", SignInWithGoogleFetchHelper.PROVIDER_PACKAGE));
                    if (i2 == -1) {
                        i2 = 16;
                    }
                    PendingIntent pendingIntent = connectionResultA01.A02;
                    if (pendingIntent != null) {
                        bundleA0G = C18N.A0G();
                        bundleA0G.putParcelable(C18M.A00(1988), pendingIntent);
                    }
                    int i3 = atomicInteger.get();
                    C48652Ci c48652Ci = new C48652Ci(bundleA0G, c4ll, i2);
                    Handler handler = c4ll.A0G;
                    handler.sendMessage(handler.obtainMessage(7, i3, -1, c48652Ci));
                }
            } else if (i == 4) {
                C1ZW.A02(iInterface);
                c4ll.A04 = System.currentTimeMillis();
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean A01(IInterface iInterface, C4LL c4ll, int i, int i2) {
        synchronized (c4ll.A0J) {
            if (c4ll.A02 != i) {
                return false;
            }
            A00(iInterface, c4ll, i2);
            return true;
        }
    }

    public Bundle A03() {
        return new Bundle();
    }

    public final IInterface A04() throws DeadObjectException {
        IInterface iInterface;
        synchronized (this.A0J) {
            if (this.A02 == 5) {
                throw new DeadObjectException();
            }
            if (!isConnected()) {
                throw AnonymousClass001.A0P("Not connected. Call connect() and wait for onConnected() to be called.");
            }
            iInterface = this.A06;
            C1ZW.A03(iInterface, "Client is connected but service is null");
        }
        return iInterface;
    }

    public boolean A05() {
        return B0S() >= 211700000;
    }

    public abstract IInterface A06(IBinder iBinder);

    public abstract String A07();

    public abstract String A08();

    public void A09(int i) {
        this.A00 = i;
        this.A03 = System.currentTimeMillis();
    }

    public boolean A0A() {
        return false;
    }

    public Feature[] A0B() {
        return A0T;
    }

    public void AOc(String str) {
        this.A0S = str;
        disconnect();
    }

    public int B0S() {
        return 12451000;
    }

    public void B9V(IAccountAccessor iAccountAccessor, Set set) {
        Bundle bundleA03 = A03();
        String str = this.A0R;
        int i = this.A0E;
        Scope[] scopeArr = GetServiceRequest.A0F;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.A0E;
        GetServiceRequest getServiceRequest = new GetServiceRequest(null, bundle, null, null, str, featureArr, featureArr, scopeArr, 6, i, 12451000, 0, true, false);
        getServiceRequest.A03 = this.A0F.getPackageName();
        getServiceRequest.A01 = bundleA03;
        if (set != null) {
            getServiceRequest.A07 = (Scope[]) set.toArray(new Scope[0]);
        }
        if (Crm()) {
            getServiceRequest.A00 = new Account("<<default account>>", AbstractC44809L6o.A00(19));
            if (iAccountAccessor != null) {
                getServiceRequest.A02 = iAccountAccessor.asBinder();
            }
        }
        getServiceRequest.A05 = A0T;
        getServiceRequest.A06 = A0B();
        if (A0A()) {
            getServiceRequest.A04 = true;
        }
        try {
            synchronized (this.A0K) {
                IGmsServiceBroker iGmsServiceBroker = this.A09;
                if (iGmsServiceBroker != null) {
                    zzd zzdVar = new zzd(this, this.A0B.get());
                    zzad zzadVar = (zzad) iGmsServiceBroker;
                    int iA03 = C0DX.A03(1496275803);
                    Parcel parcelObtain = Parcel.obtain();
                    Parcel parcelObtain2 = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
                        parcelObtain.writeStrongBinder(zzdVar.asBinder());
                        parcelObtain.writeInt(1);
                        C61602qp.A00(parcelObtain, getServiceRequest, 0);
                        zzadVar.A00.transact(46, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        C0DX.A09(681444654, iA03);
                    } catch (Throwable th) {
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        C0DX.A09(-1560154449, iA03);
                        throw th;
                    }
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i2 = this.A0B.get();
            Handler handler = this.A0G;
            handler.sendMessage(handler.obtainMessage(6, i2, 3));
        } catch (RemoteException e2) {
            e = e2;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i3 = this.A0B.get();
            C2HZ c2hz = new C2HZ(null, null, this, 8);
            Handler handler2 = this.A0G;
            handler2.sendMessage(handler2.obtainMessage(1, i3, -1, c2hz));
        } catch (SecurityException e3) {
            throw e3;
        } catch (RuntimeException e4) {
            e = e4;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i32 = this.A0B.get();
            C2HZ c2hz2 = new C2HZ(null, null, this, 8);
            Handler handler22 = this.A0G;
            handler22.sendMessage(handler22.obtainMessage(1, i32, -1, c2hz2));
        }
    }

    public Intent BEB() {
        throw AnonymousClass001.A0q("Not a sign in API");
    }

    public boolean BW3() {
        boolean z;
        synchronized (this.A0J) {
            int i = this.A02;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    public boolean Cjk() {
        return false;
    }

    public boolean Crm() {
        return false;
    }

    public void disconnect() {
        this.A0B.incrementAndGet();
        ArrayList arrayList = this.A0M;
        synchronized (arrayList) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                AbstractC63592uK abstractC63592uK = (AbstractC63592uK) arrayList.get(i);
                synchronized (abstractC63592uK) {
                    abstractC63592uK.A00 = null;
                }
            }
            arrayList.clear();
        }
        synchronized (this.A0K) {
            this.A09 = null;
        }
        A00(null, this, 1);
    }

    public boolean isConnected() {
        boolean z;
        synchronized (this.A0J) {
            z = this.A02 == 4;
        }
        return z;
    }
}
