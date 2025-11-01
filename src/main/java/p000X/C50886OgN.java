package p000X;

import android.app.ApplicationErrorReport;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.OgN */
/* loaded from: classes10.dex */
public final class C50886OgN extends C0N1 {

    /* renamed from: $t */
    public final int f3066$t;
    public final Object A00;

    public C50886OgN(Object obj, int i) {
        this.f3066$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C0N1, p000X.C0LE
    public void A3d(Message message, C09970Np c09970Np, String str) {
        switch (this.f3066$t) {
            case 0:
                if ("ActivityThread".equals(str)) {
                    C95164ct c95164ct = (C95164ct) this.A00;
                    if (c95164ct.A00 || (message.what == 137 && c95164ct.A03)) {
                        try {
                            c09970Np.A00(message);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
                break;
            case 8:
                if ("ActivityThread".equals(str)) {
                    int i = message.what;
                    if (i == 115 || i == 116 || i == 159) {
                        c09970Np.A00(message);
                        C96614fm.A00((C96614fm) this.A00);
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x006b, code lost:
    
        if (r1.endsWith("-loghandler") != false) goto L195;
     */
    /* JADX WARN: Removed duplicated region for block: B:165:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x01a4 A[PHI: r2
      0x01a4: PHI (r2v2 char) = (r2v1 char), (r2v6 char), (r2v7 char) binds: [B:221:0x0198, B:223:0x019d, B:225:0x01a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x01c8  */
    @Override // p000X.C0N1, p000X.C0LE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C03V AdB(final C03F c03f, String str, final Method method, final Object[] objArr) {
        C03V c03v;
        Handler handler;
        Runnable runnable;
        AtomicInteger atomicInteger;
        int i;
        Integer numValueOf;
        Class<?>[] parameterTypes;
        int i2;
        C03V c03v2;
        switch (this.f3066$t) {
            case 1:
                c03v = null;
                if (Process.myPid() == Process.myTid()) {
                    final C95864eI c95864eI = (C95864eI) this.A00;
                    IntentFilter intentFilter = C95864eI.A03;
                    Iterator it = c95864eI.A01.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (method.getName().equals(it.next()) && method.getReturnType().equals(Void.TYPE)) {
                                handler = c95864eI.A00;
                                runnable = new Runnable() { // from class: X.RTK
                                    public static final String __redex_internal_original_name = "AsyncActivityOperation$1$$ExternalSyntheticLambda0";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        c03f.A00(method, objArr);
                                    }
                                };
                            }
                        } else if (c95864eI.A02 && method.getName().startsWith("registerReceiver") && objArr != null) {
                            Class<?>[] parameterTypes2 = method.getParameterTypes();
                            if (parameterTypes2.length >= 6) {
                                char c = 3;
                                if (parameterTypes2[3] != IntentFilter.class) {
                                    c = 4;
                                    if (parameterTypes2[4] != IntentFilter.class) {
                                        c = 5;
                                        if (parameterTypes2[5] == IntentFilter.class) {
                                            IntentFilter intentFilter2 = (IntentFilter) objArr[c];
                                            if (intentFilter2 != null) {
                                                for (int i3 = 0; i3 < intentFilter2.countActions(); i3++) {
                                                    if (!C95864eI.A03.hasAction(intentFilter2.getAction(i3))) {
                                                    }
                                                }
                                                handler = c95864eI.A00;
                                                runnable = new Runnable() { // from class: X.RUb
                                                    public static final String __redex_internal_original_name = "AsyncActivityOperation$$ExternalSyntheticLambda0";

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        C95864eI c95864eI2 = c95864eI;
                                                        Object obj = c03f.A00(method, objArr).A00;
                                                        if (obj != null) {
                                                            c95864eI2.A07(AnonymousClass001.A0Z(obj, "registerReceiver should not be async, result=", AnonymousClass001.A0k()));
                                                        }
                                                    }
                                                };
                                            } else {
                                                c95864eI.A07(AnonymousClass001.A0Z(method, "Fail to find IntentFilter, method=", AnonymousClass001.A0k()));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    handler.post(runnable);
                    return new C03V(null);
                }
                return c03v;
            case 2:
                if (Process.myPid() != Process.myTid() || !"audio".equals(str)) {
                    return null;
                }
                String name = method.getName();
                if (name.equals("getStreamVolume")) {
                    atomicInteger = ((C95844eG) this.A00).A03;
                } else {
                    if (!name.equals("getStreamMaxVolume")) {
                        return null;
                    }
                    atomicInteger = ((C95844eG) this.A00).A02;
                }
                c03v = null;
                if (method.getParameterTypes().length == 1 && method.getParameterTypes()[0] == Integer.TYPE && objArr != null && AnonymousClass001.A01(objArr[0]) == 3 && (i = atomicInteger.get()) != -1) {
                    numValueOf = Integer.valueOf(i);
                    return new C03V(numValueOf);
                }
                return c03v;
            case 3:
            case 5:
            default:
                return null;
            case 4:
                if (!str.equals("activity")) {
                    return null;
                }
                String name2 = method.getName();
                boolean zEquals = name2.equals("getContentProvider");
                if (zEquals) {
                    i2 = C95044cd.A03 ? 3 : 4;
                    if (method.getParameterTypes().length > i2) {
                        parameterTypes = method.getParameterTypes();
                        if (parameterTypes[i2] == Boolean.TYPE) {
                            objArr[i2] = false;
                        }
                    }
                } else if (name2.equals("removeContentProvider") && method.getParameterTypes().length == 2) {
                    parameterTypes = method.getParameterTypes();
                    i2 = 1;
                    if (parameterTypes[i2] == Boolean.TYPE) {
                    }
                }
                if (zEquals || name2.equals("removeContentProvider") || name2.equals("refContentProvider")) {
                    return c03f.A00(method, objArr);
                }
                return null;
            case 6:
                c03v2 = null;
                numValueOf = null;
                c03v2 = null;
                c03v2 = null;
                c03v2 = null;
                c03v2 = null;
                c03v2 = null;
                c03v2 = null;
                if (((C95324dJ) this.A00).A00) {
                    if (method.getName().equals("handleApplicationCrash")) {
                        if (objArr.length > 2) {
                            if (objArr[0] instanceof ApplicationErrorReport.CrashInfo) {
                                ApplicationErrorReport.CrashInfo crashInfo = (ApplicationErrorReport.CrashInfo) objArr[1];
                                if (crashInfo != null) {
                                    String str2 = crashInfo.stackTrace;
                                    if (str2 != null) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                return c03v2;
            case 7:
                c03v2 = null;
                numValueOf = null;
                c03v2 = null;
                c03v2 = null;
                if (str.equals(AbstractC93724aA.A00(1316)) && method.getName().equals("dispatchVolumeKeyEvent") && Process.myPid() == Process.myTid()) {
                    ((C95604dm) this.A00).A02.post(new RunnableC54949RUc(this, c03f, method, objArr));
                    return new C03V(numValueOf);
                }
                return c03v2;
        }
    }

    @Override // p000X.C0N1, p000X.C0LE
    public void C3t(Object obj, String str, Method method, Object[] objArr) {
        AtomicInteger atomicInteger;
        switch (this.f3066$t) {
            case 2:
                if ("audio".equals(str) && obj != null) {
                    String name = method.getName();
                    if (name.equals("getStreamVolume")) {
                        atomicInteger = ((C95844eG) this.A00).A03;
                    } else if (name.equals("getStreamMaxVolume")) {
                        atomicInteger = ((C95844eG) this.A00).A02;
                    }
                    if (method.getParameterTypes().length == 1) {
                        Class<?> cls = method.getParameterTypes()[0];
                        Class<?> cls2 = Integer.TYPE;
                        if (cls == cls2 && method.getReturnType() == cls2 && objArr != null && AnonymousClass001.A01(objArr[0]) == 3) {
                            atomicInteger.set(AnonymousClass001.A01(obj));
                            break;
                        }
                    }
                }
                break;
            case 3:
                if ("notification".equals(str) && method.getName().equals("enqueueNotificationWithTag")) {
                    C95484da c95484da = (C95484da) this.A00;
                    c95484da.A01 = Thread.currentThread().getStackTrace();
                    c95484da.A00 = SystemClock.uptimeMillis();
                    break;
                }
                break;
            case 5:
                if ("activity".equals(str)) {
                    if (!method.getName().equals("startService") || objArr.length != 6 || method.getParameterTypes()[3] != Boolean.TYPE) {
                        if (method.getName().equals("setServiceForeground")) {
                            ((C95474dZ) this.A00).A02 = SystemClock.uptimeMillis();
                            break;
                        }
                    } else if (((Boolean) objArr[3]).booleanValue()) {
                        C95474dZ c95474dZ = (C95474dZ) this.A00;
                        c95474dZ.A05 = Thread.currentThread().getStackTrace();
                        c95474dZ.A03 = SystemClock.uptimeMillis();
                        c95474dZ.A04 = method.getParameterTypes()[1] == Intent.class ? (Intent) objArr[1] : null;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.C0N1, p000X.C0LE
    public boolean CEw(Message message, C09970Np c09970Np, String str) {
        switch (this.f3066$t) {
            case 0:
                if ("ActivityThread".equals(str)) {
                    C95164ct c95164ct = (C95164ct) this.A00;
                    if (c95164ct.A00) {
                        return true;
                    }
                    int i = message.what;
                    if (i == 130) {
                        C00B.A00("The systems asks the app to exit.");
                    } else {
                        if (i == 137) {
                            return c95164ct.A03;
                        }
                        if (i == 119 && c95164ct.A02) {
                            c95164ct.A01.post(new RTJ(Message.obtain(message), c09970Np, this));
                            return true;
                        }
                    }
                }
                return false;
            case 5:
                if ("ActivityThread".equals(str)) {
                    int i2 = message.what;
                    if (i2 == 114) {
                        ((C95474dZ) this.A00).A00 = SystemClock.uptimeMillis();
                    } else if (i2 == 115) {
                        ((C95474dZ) this.A00).A01 = SystemClock.uptimeMillis();
                    }
                }
                return false;
            case 8:
                if (!"ActivityThread".equals(str)) {
                    return false;
                }
                int i3 = message.what;
                if (i3 != 115 && i3 != 116 && i3 != 159) {
                    return false;
                }
                C96614fm.A00((C96614fm) this.A00);
                return true;
            default:
                return false;
        }
    }
}
