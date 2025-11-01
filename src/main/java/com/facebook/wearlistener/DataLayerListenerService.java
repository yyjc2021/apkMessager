package com.facebook.wearlistener;

import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Binder;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.wearable.Channel;
import com.google.android.gms.wearable.zzag;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import p000X.AbstractC058102y;
import p000X.AbstractC07770Ce;
import p000X.AbstractC11190Tg;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C1E6;
import p000X.C4VD;
import p000X.C4X9;
import p000X.ECE;
import p000X.LIC;
import p000X.OYI;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public class DataLayerListenerService extends Service implements OYI {
    public ComponentName A00;
    public Intent A01;
    public Looper A02;
    public LIC A03;
    public Set A04;
    public Set A05;
    public Set A06;
    public boolean A07;
    public IBinder A08;
    public final C4X9 A09;
    public final Object A0A;

    public DataLayerListenerService(int i) {
        this.A0A = new Object();
        C4VD c4vd = new C4VD(this);
        C4X9 c4x9 = new C4X9();
        c4x9.A00 = c4vd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A09 = c4x9;
    }

    public static void A00(Iterable iterable) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            try {
                C1E6.A01(iterable).get();
            } catch (InterruptedException e) {
                C18960nH.A08(DataLayerListenerService.class, "Operation interrupted", e, new Object[0]);
            } catch (ExecutionException e2) {
                C18960nH.A08(DataLayerListenerService.class, ECE.A00(122), e2, new Object[0]);
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // p000X.OYI
    public void Bu5(Channel channel) {
    }

    @Override // p000X.OYI
    public void Bu7(Channel channel) {
    }

    @Override // p000X.OYI
    public void C9Z(Channel channel) {
    }

    @Override // p000X.OYI
    public void CIs(Channel channel) {
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final IBinder onBind(Intent intent) {
        String action;
        String str;
        if (intent != null && (action = intent.getAction()) != null) {
            switch (action.hashCode()) {
                case -1487371046:
                    str = "com.google.android.gms.wearable.CAPABILITY_CHANGED";
                    break;
                case -1140095138:
                    str = "com.google.android.gms.wearable.REQUEST_RECEIVED";
                    break;
                case -786751258:
                    str = "com.google.android.gms.wearable.MESSAGE_RECEIVED";
                    break;
                case 705066793:
                    str = "com.google.android.gms.wearable.NODE_MIGRATED";
                    break;
                case 915816236:
                    str = "com.google.android.gms.wearable.DATA_CHANGED";
                    break;
                case 1003809169:
                    str = "com.google.android.gms.wearable.CHANNEL_EVENT";
                    break;
                case 1460975593:
                    str = "com.google.android.gms.wearable.BIND_LISTENER";
                    break;
                default:
                    if (Log.isLoggable("WearableLS", 3)) {
                        intent.toString();
                        break;
                    }
                    break;
            }
            if (action.equals(str)) {
                return this.A08;
            }
            if (Log.isLoggable("WearableLS", 3)) {
            }
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, 1963209525);
        int iA04 = C0DX.A04(1946592112);
        super.onCreate();
        ComponentName componentName = new ComponentName(this, AnonymousClass001.A0Y(this));
        this.A00 = componentName;
        if (Log.isLoggable("WearableLS", 3)) {
            String.valueOf(String.valueOf(componentName));
        }
        Looper looper = this.A02;
        if (looper == null) {
            HandlerThread handlerThread = new HandlerThread("WearableListenerService");
            AbstractC11190Tg.A00(handlerThread);
            handlerThread.start();
            looper = handlerThread.getLooper();
            this.A02 = looper;
        }
        this.A03 = new LIC(looper, this);
        Intent intent = new Intent("com.google.android.gms.wearable.BIND_LISTENER");
        this.A01 = intent;
        intent.setComponent(this.A00);
        this.A08 = new zzag(this);
        C0DX.A0A(597937547, iA04);
        AbstractC07770Ce.A02(-1915984480, iA00);
    }

    @Override // android.app.Service
    public void onDestroy() {
        int iA04 = C0DX.A04(989356841);
        if (Log.isLoggable("WearableLS", 3)) {
            String.valueOf(String.valueOf(this.A00));
        }
        synchronized (this.A0A) {
            try {
                this.A07 = true;
                LIC lic = this.A03;
                if (lic == null) {
                    IllegalStateException illegalStateExceptionA0W = C18O.A0W("onDestroy: mServiceHandler not set, did you override onCreate() but forget to call super.onCreate()? component=", String.valueOf(this.A00));
                    C0DX.A0A(970833916, iA04);
                    AbstractC058102y.A00(this);
                    throw illegalStateExceptionA0W;
                }
                lic.getLooper().quit();
                LIC.A00(lic);
            } catch (Throwable th) {
                C0DX.A0A(-1024766215, iA04);
                AbstractC058102y.A00(this);
                throw th;
            }
        }
        super.onDestroy();
        C0DX.A0A(1832989202, iA04);
        AbstractC058102y.A00(this);
    }

    public DataLayerListenerService() {
        this(0);
    }
}
