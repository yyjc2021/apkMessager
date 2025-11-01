package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import com.facebook.push.fbns.ipc.FbnsAIDLRequest;
import com.facebook.push.fbns.ipc.FbnsAIDLResult;
import com.facebook.push.fbns.ipc.IFbnsAIDLService;
import com.facebook.rti.push.service.FbnsServiceDelegate;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.Callable;

/* renamed from: X.0QD */
/* loaded from: classes.dex */
public final class C0QD implements Callable {
    public final /* synthetic */ FbnsAIDLRequest A00;
    public final /* synthetic */ C0Q9 A01;

    public C0QD(FbnsAIDLRequest fbnsAIDLRequest, C0Q9 c0q9) {
        this.A01 = c0q9;
        this.A00 = fbnsAIDLRequest;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws RemoteException {
        Integer num;
        String str;
        String str2;
        IFbnsAIDLService iFbnsAIDLService;
        String packageName;
        C10C c10c;
        try {
            C0Q9 c0q9 = this.A01;
            synchronized (c0q9) {
                c0q9.A00++;
                long j = 200;
                int i = 1;
                while (true) {
                    try {
                        Integer num2 = c0q9.A02;
                        num = C0RG.A0C;
                        if (num2 == num) {
                            break;
                        }
                        if (i > 5) {
                            C18960nH.A0N("FbnsAIDLClientManager", "Max Try reached for binding to FbnsAIDLService, threadId %d", Long.valueOf(Thread.currentThread().getId()));
                            break;
                        }
                        Thread threadCurrentThread = Thread.currentThread();
                        threadCurrentThread.getId();
                        SystemClock.elapsedRealtime();
                        Integer num3 = c0q9.A02;
                        Integer num4 = C0RG.A01;
                        if (num3 != num4) {
                            if (Looper.getMainLooper().getThread() == threadCurrentThread) {
                                C18960nH.A0E("FbnsAIDLClientManager", "This operation can't be run on UI thread");
                                break;
                            }
                            threadCurrentThread.getId();
                            SystemClock.elapsedRealtime();
                            Context context = c0q9.A03;
                            C07890Cs c07890Cs = (C07890Cs) AbstractC07800Ch.A00;
                            Iterator it = Arrays.asList(c07890Cs.A06, c07890Cs.A05).iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    packageName = context.getPackageName();
                                    break;
                                }
                                packageName = AnonymousClass001.A0h(it);
                                if (AbstractC072309x.A01(context, C071709r.A02, packageName)) {
                                    break;
                                }
                            }
                            ComponentName componentName = new ComponentName(packageName, FbnsServiceDelegate.A05(packageName));
                            Intent intentA08 = AnonymousClass001.A08(IFbnsAIDLService.class.getName());
                            intentA08.setComponent(componentName);
                            C072009u c072009u = C072009u.A00;
                            if (context == null) {
                                C11M.A01(context);
                                throw C0RU.createAndThrow();
                            }
                            new C072109v(context, null, c072009u, null).A02(intentA08);
                            try {
                                C072109v c072109v = new C072109v(context, null, c072009u, null);
                                Context context2 = c072109v.A00;
                                c072109v.A02(intentA08);
                                ServiceConnection serviceConnection = c0q9.A04;
                                try {
                                    C23940wd c23940wdA03 = C23940wd.A03();
                                    C061504w c061504wA02 = AbstractC061404v.A02(c07890Cs.A08);
                                    synchronized (c23940wdA03) {
                                        c10c = new C10C(c23940wdA03.A08(c061504wA02), "fbns_aidl_auth_domain", c23940wdA03.A05, c23940wdA03.A06);
                                    }
                                } catch (SecurityException e) {
                                    C18960nH.A0Q("FbnsSecureIntentHelper", e, "Failed to bind to service");
                                    throw e;
                                } catch (RuntimeException e2) {
                                    if (!AnonymousClass001.A1X(e2)) {
                                        throw e2;
                                    }
                                }
                                if (c10c.A0C(context2, intentA08, serviceConnection, 1)) {
                                    c0q9.A02 = num4;
                                } else {
                                    C18960nH.A0E("FbnsAIDLClientManager", "open failed: bindService failure, do unbind to let service shutdown");
                                    context.unbindService(serviceConnection);
                                }
                            } catch (SecurityException e3) {
                                C18960nH.A0H("FbnsAIDLClientManager", "open failed: bindService throw SecurityException", e3);
                            }
                        }
                        c0q9.wait(j);
                        j *= 2;
                        i++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            FbnsAIDLRequest fbnsAIDLRequest = this.A00;
            Bundle bundle = Bundle.EMPTY;
            FbnsAIDLResult fbnsAIDLResult = new FbnsAIDLResult(bundle);
            try {
                synchronized (c0q9) {
                    try {
                        if (c0q9.A02 != num) {
                            throw new RemoteException("AIDLService is not bound");
                        }
                        iFbnsAIDLService = c0q9.A01;
                        if (iFbnsAIDLService == null) {
                            throw new RemoteException("AIDLService is null");
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                C0QB c0qb = (C0QB) C0QB.A00.get(Integer.valueOf(fbnsAIDLRequest.A00));
                if (c0qb == null) {
                    c0qb = C0QB.NOT_EXIST;
                }
                if (c0qb.mHasReturn) {
                    Bundle bundle2 = ((FbnsAIDLResult) fbnsAIDLRequest).A00;
                    if (bundle2 == null) {
                        bundle2 = Bundle.EMPTY;
                        C24750yX.A0D(bundle);
                    }
                    bundle2.toString();
                    fbnsAIDLResult = iFbnsAIDLService.CkL(fbnsAIDLRequest);
                } else {
                    Bundle bundle3 = ((FbnsAIDLResult) fbnsAIDLRequest).A00;
                    if (bundle3 == null) {
                        bundle3 = Bundle.EMPTY;
                        C24750yX.A0D(bundle);
                    }
                    bundle3.toString();
                    iFbnsAIDLService.DHP(fbnsAIDLRequest);
                }
            } catch (DeadObjectException e4) {
                e = e4;
                str = "FbnsAIDLClientManager";
                str2 = "Fbns AIDL request got DeadObjectException";
                C18960nH.A0H(str, str2, e);
                C0Q9.A00(c0q9);
                return fbnsAIDLResult;
            } catch (RemoteException e5) {
                e = e5;
                str = "FbnsAIDLClientManager";
                str2 = "Fbns AIDL request got RemoteException";
                C18960nH.A0H(str, str2, e);
                C0Q9.A00(c0q9);
                return fbnsAIDLResult;
            }
            C0Q9.A00(c0q9);
            return fbnsAIDLResult;
        } catch (Throwable th3) {
            C0Q9.A00(this.A01);
            throw th3;
        }
    }
}
