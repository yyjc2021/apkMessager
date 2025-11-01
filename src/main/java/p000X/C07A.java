package p000X;

import android.R;
import android.app.Activity;
import android.app.ActivityThread;
import android.app.Instrumentation;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.os.SystemClock;
import android.util.Log;
import com.facebook.base.app.RedirectHackActivity;
import com.facebook.base.app.SplashScreenActivity;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.07A */
/* loaded from: classes.dex */
public final class C07A {
    public static C07A A0W;
    public static boolean A0X;
    public static final C07B A0Y = new C07B();
    public static final Object A0Z = new Object();
    public static volatile boolean A0a;
    public static volatile boolean A0b;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public Handler A0G;
    public Class A0H;
    public Class A0I;
    public Field A0J;
    public Field A0K;
    public Field A0L;
    public Field A0M;
    public Method A0N;
    public Method A0O;
    public ArrayList A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public final ArrayList A0T = new ArrayList();
    public final ArrayList A0U = new ArrayList();
    public final ArrayList A0V = new ArrayList();

    /* JADX WARN: Code restructure failed: missing block: B:293:0x0112, code lost:
    
        r7 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0125, code lost:
    
        p000X.AbstractC14150d6.A04.set(r14, java.lang.Integer.valueOf(p000X.AnonymousClass001.A02(p000X.AbstractC14150d6.A04.get(r14)) & (-2)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x012e, code lost:
    
        p000X.AbstractC14150d6.A05.set(r14, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x0135, code lost:
    
        if (r13 != null) goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0137, code lost:
    
        p000X.AbstractC14150d6.A03.set(r4, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x013d, code lost:
    
        p000X.AbstractC14150d6.A05.set(r13, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x0211, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x0217, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x021d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x0223, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x0250, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x0255, code lost:
    
        throw p000X.AnonymousClass001.A0J(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:451:?, code lost:
    
        throw p000X.AnonymousClass001.A0J(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:452:?, code lost:
    
        throw p000X.AnonymousClass001.A0J(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:453:?, code lost:
    
        throw p000X.AnonymousClass001.A0J(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:454:?, code lost:
    
        throw p000X.AnonymousClass001.A0J(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0114  */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0d6, X.0d7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(final InterfaceC14130d3 interfaceC14130d3) throws Throwable {
        Activity activity;
        ArrayList arrayList;
        int size;
        ActivityThread activityThreadCurrentActivityThread;
        Instrumentation instrumentation;
        int i;
        if (A0b) {
            final ?? r4 = new AbstractC14150d6() { // from class: X.0d7
                /* JADX WARN: Code restructure failed: missing block: B:83:0x0129, code lost:
                
                    if (r1 != r2.A0B) goto L97;
                 */
                @Override // p000X.AbstractC14150d6
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void A04(Handler handler, Message message) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                    boolean zA0Q = C24750yX.A0Q(0, handler, message);
                    C07A c07a = this.A00;
                    if (!C07A.A0a) {
                        if (handler == c07a.A0G) {
                            int i2 = message.what;
                            if (i2 != 0 && (100 > i2 || i2 > 161)) {
                                String str = "samsung";
                                if (i2 != 246) {
                                    if (i2 != 302) {
                                        if (i2 != 1002) {
                                            if (i2 == 2003) {
                                            }
                                        } else if ("samsung".equalsIgnoreCase(Build.MANUFACTURER)) {
                                        }
                                        String str2 = String.format("stopping early-init message pump: unexpected message (what=%s) %s", Arrays.copyOf(new Object[]{Integer.valueOf(i2), message}, 2));
                                        C24750yX.A0C(str2);
                                        Log.w("SplashHacks", str2);
                                        C07A.A0a = zA0Q;
                                        A03();
                                    } else {
                                        str = "vivo";
                                    }
                                }
                                if (!str.equalsIgnoreCase(Build.MANUFACTURER)) {
                                    String str22 = String.format("stopping early-init message pump: unexpected message (what=%s) %s", Arrays.copyOf(new Object[]{Integer.valueOf(i2), message}, 2));
                                    C24750yX.A0C(str22);
                                    Log.w("SplashHacks", str22);
                                    C07A.A0a = zA0Q;
                                    A03();
                                }
                            }
                            if (i2 == c07a.A05) {
                                Object obj = StrictModeDI.empty;
                                try {
                                    Class cls = c07a.A0H;
                                    if (cls == null || !cls.isInstance(message.obj)) {
                                        Object obj2 = message.obj;
                                        if (obj2 != null) {
                                            obj = obj2.getClass();
                                        }
                                        String str3 = String.format("stopping early-init message pump: EXECUTE_TRANSACTION with unexpected CR %s %s", Arrays.copyOf(new Object[]{obj, obj2}, 2));
                                        C24750yX.A0C(str3);
                                        Log.w("SplashHacks", str3);
                                        c07a.A0S = false;
                                    } else {
                                        Method method = c07a.A0O;
                                        if (method != null) {
                                            Object objInvoke = method.invoke(message.obj, null);
                                            C24750yX.A0K(objInvoke, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                            List list = (List) objInvoke;
                                            if (list != null) {
                                                for (Object obj3 : list) {
                                                    Class cls2 = c07a.A0I;
                                                    if (cls2 == null || cls2.isInstance(obj3)) {
                                                        Field field = c07a.A0M;
                                                        if (field != null) {
                                                            Object obj4 = field.get(obj3);
                                                            C24750yX.A0K(obj4, "null cannot be cast to non-null type android.content.pm.ActivityInfo");
                                                            ActivityInfo activityInfo = (ActivityInfo) obj4;
                                                            if (activityInfo != null && activityInfo.launchMode == 3) {
                                                                String str4 = String.format("stopping early-init message pump: EXECUTE_TRANSACTION with LaunchActivityItem for LAUNCH_SINGLE_INSTANCE: %s", Arrays.copyOf(new Object[]{message}, zA0Q ? 1 : 0));
                                                                C24750yX.A0C(str4);
                                                                Log.w("SplashHacks", str4);
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    C07A.A0a = zA0Q;
                                    A03();
                                    break;
                                } catch (IllegalAccessException e) {
                                    throw AnonymousClass001.A0J(e);
                                } catch (InvocationTargetException e2) {
                                    throw AnonymousClass001.A0J(e2);
                                }
                            }
                            int i3 = message.what;
                            if (i3 != c07a.A00) {
                                if (i3 != c07a.A01) {
                                    if (i3 != c07a.A02) {
                                        if (i3 != c07a.A03) {
                                            if (i3 != c07a.A04) {
                                                if (i3 != c07a.A06) {
                                                    if (i3 != c07a.A08) {
                                                        if (i3 != c07a.A09) {
                                                            if (i3 != c07a.A0A) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        handler.dispatchMessage(message);
                        AbstractC14150d6.A01(message);
                        return;
                    }
                    ArrayList arrayListA0t = c07a.A0P;
                    if (arrayListA0t == null) {
                        arrayListA0t = AnonymousClass001.A0t();
                        c07a.A0P = arrayListA0t;
                    }
                    arrayListA0t.add(message);
                    synchronized (C07A.A0Z) {
                        C07A.A0X = zA0Q;
                    }
                }

                {
                    if (C07A.A0a) {
                        A03();
                    }
                }
            };
            Thread thread = new Thread() { // from class: X.0dA
                public static final String __redex_internal_original_name = "SplashHacks$callDelegateOnCreate$callOnCreateThread$1";

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("CallOnCreateImpl");
                }

                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    interfaceC14130d3.getDelegate().A00();
                    A03();
                }
            };
            thread.start();
            r4.A02();
            try {
                thread.join();
                ArrayList arrayList2 = this.A0P;
                if (arrayList2 != null) {
                    Iterator it = arrayList2.iterator();
                    C24750yX.A0C(it);
                    while (it.hasNext()) {
                        Object next = it.next();
                        C24750yX.A0C(next);
                        Message message = (Message) next;
                        if (!AbstractC14150d6.A09) {
                            throw AnonymousClass001.A0J("init not called");
                        }
                        AbstractC14150d6.A00(message).dispatchMessage(message);
                        AbstractC14150d6.A01(message);
                    }
                    this.A0P = null;
                }
                Object obj = A0Z;
                synchronized (obj) {
                    obj.notifyAll();
                    A0X = false;
                }
                this.A0S = false;
                AbstractC07660Bt.A03 = true;
                AbstractC07660Bt.A01 = Long.valueOf(SystemClock.elapsedRealtime());
                try {
                    ArrayList arrayList3 = this.A0V;
                    while (!arrayList3.isEmpty()) {
                        int i2 = 0;
                        Object obj2 = arrayList3.get(0);
                        C24750yX.A0C(obj2);
                        RedirectHackActivity redirectHackActivity = (RedirectHackActivity) obj2;
                        new AbstractC14150d6() { // from class: X.0dC
                            @Override // p000X.AbstractC14150d6
                            public boolean A05() {
                                C07A c07a = this.A00;
                                if (!c07a.A0T.isEmpty()) {
                                    return false;
                                }
                                ArrayList arrayList4 = c07a.A0U;
                                if (!(arrayList4 instanceof Collection) || !arrayList4.isEmpty()) {
                                    Iterator it2 = arrayList4.iterator();
                                    while (it2.hasNext()) {
                                        SplashScreenActivity splashScreenActivity = (SplashScreenActivity) it2.next();
                                        if (!splashScreenActivity.isFinishing() && !splashScreenActivity.A03 && !splashScreenActivity.A04) {
                                            return false;
                                        }
                                    }
                                }
                                return true;
                            }
                        }.A02();
                        if (!redirectHackActivity.isFinishing() && !redirectHackActivity.A04) {
                            boolean z = this.A0R;
                            try {
                                this.A0R = true;
                                if (this.A0E != 0) {
                                    throw AnonymousClass001.A0J("previous splash screen setup was not cleaned up");
                                }
                                Iterator it2 = this.A0U.iterator();
                                C24750yX.A0C(it2);
                                while (it2.hasNext()) {
                                    Object next2 = it2.next();
                                    C24750yX.A0C(next2);
                                    SplashScreenActivity splashScreenActivity = (SplashScreenActivity) next2;
                                    if (splashScreenActivity.A01 == redirectHackActivity.A00 && (i = splashScreenActivity.A00) > this.A0E) {
                                        this.A0E = i;
                                    }
                                }
                                boolean z2 = redirectHackActivity.A05;
                                redirectHackActivity.recreate();
                                Message message2 = null;
                                try {
                                    Field field = this.A0L;
                                    if (field != null) {
                                        Object obj3 = field.get(redirectHackActivity);
                                        C24750yX.A0K(obj3, "null cannot be cast to non-null type android.os.IBinder");
                                        IBinder iBinder = (IBinder) obj3;
                                        if (iBinder != null) {
                                            if (!AbstractC14150d6.A09) {
                                                throw AnonymousClass001.A0J("init not called");
                                            }
                                            MessageQueue messageQueueMyQueue = Looper.myQueue();
                                            synchronized (messageQueueMyQueue) {
                                                try {
                                                    try {
                                                        Message message3 = (Message) AbstractC14150d6.A03.get(messageQueueMyQueue);
                                                        if (message3 != null) {
                                                            Message message4 = null;
                                                            while (true) {
                                                                try {
                                                                    Message message5 = (Message) AbstractC14150d6.A05.get(message3);
                                                                    if (message3.what != this.A07 || AbstractC14150d6.A00(message3) != this.A0G) {
                                                                        message4 = message3;
                                                                        if (message5 == null) {
                                                                            break;
                                                                        } else {
                                                                            message3 = message5;
                                                                        }
                                                                    } else {
                                                                        Object obj4 = message3.obj;
                                                                        C24750yX.A0K(obj4, "null cannot be cast to non-null type android.os.IBinder");
                                                                        if (obj4 == iBinder) {
                                                                            break;
                                                                        }
                                                                    }
                                                                } catch (IllegalAccessException e) {
                                                                    throw AnonymousClass001.A0J(e);
                                                                }
                                                            }
                                                        }
                                                    } catch (IllegalAccessException e2) {
                                                        throw AnonymousClass001.A0J(e2);
                                                    }
                                                } catch (Throwable th) {
                                                    throw th;
                                                }
                                            }
                                            if (message2 == null) {
                                                throw AnonymousClass001.A0J("should have found RELAUNCH_ACTIVITY message after Activity.recreate()");
                                            }
                                            if (!AbstractC14150d6.A09) {
                                                throw AnonymousClass001.A0J("init not called");
                                            }
                                            AbstractC14150d6.A00(message2).dispatchMessage(message2);
                                            AbstractC14150d6.A01(message2);
                                            if (this.A0N == null) {
                                                throw AnonymousClass001.A0J("unable to get reference performStopActivity to perform recreation");
                                            }
                                            Activity activity2 = ActivityThread.currentActivityThread().getActivity(iBinder);
                                            if (z2 && activity2 != 0 && !activity2.isFinishing()) {
                                                try {
                                                    Method method = this.A0N;
                                                    C24750yX.A0F(method);
                                                    method.invoke(ActivityThread.currentActivityThread(), iBinder, false, "nonodex-recreateSafelyAndSynchronously");
                                                } catch (IllegalAccessException e3) {
                                                    throw AnonymousClass001.A0J(e3);
                                                } catch (InvocationTargetException e4) {
                                                    throw AnonymousClass001.A0J(e4);
                                                }
                                            }
                                            if (this.A0E > 0 && (activity2 instanceof C0KW) && !activity2.isFinishing()) {
                                                ((C0KW) activity2).CVS(this.A0E, this.A0C, this.A0F, this.A0D, this.A0Q);
                                            }
                                        }
                                    }
                                    throw AnonymousClass001.A0P("activity not bound");
                                } catch (IllegalAccessException e5) {
                                    throw AnonymousClass001.A0J(e5);
                                }
                            } finally {
                                this.A0E = 0;
                                this.A0R = z;
                            }
                        }
                        activity = null;
                        arrayList3.remove(redirectHackActivity);
                        if (activity != null && (arrayList = redirectHackActivity.A02) != null && (size = arrayList.size()) > 0 && (activityThreadCurrentActivityThread = ActivityThread.currentActivityThread()) != null && (instrumentation = activityThreadCurrentActivityThread.getInstrumentation()) != null) {
                            do {
                                if (!activity.isFinishing()) {
                                    instrumentation.callActivityOnNewIntent(activity, (Intent) arrayList.get(i2));
                                }
                                i2++;
                            } while (i2 < size);
                        }
                    }
                    Iterator it3 = this.A0U.iterator();
                    C24750yX.A0C(it3);
                    while (it3.hasNext()) {
                        Object next3 = it3.next();
                        C24750yX.A0C(next3);
                        SplashScreenActivity splashScreenActivity2 = (SplashScreenActivity) next3;
                        splashScreenActivity2.finish();
                        splashScreenActivity2.overridePendingTransition(0, R.anim.fade_out);
                    }
                    AbstractC07660Bt.A03 = false;
                    if (!arrayList3.isEmpty()) {
                        throw AnonymousClass001.A0J("should have recreated everything");
                    }
                } catch (Throwable th2) {
                    AbstractC07660Bt.A03 = false;
                    throw th2;
                }
            } catch (InterruptedException e6) {
                throw AnonymousClass001.A0J(e6);
            }
        } else {
            interfaceC14130d3.getDelegate().A00();
        }
        interfaceC14130d3.getDelegate();
    }

    public final void A01(final InterfaceC14130d3 interfaceC14130d3) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, ClassNotFoundException, IllegalArgumentException {
        boolean z;
        boolean z2;
        boolean z3;
        try {
            Field declaredField = Message.class.getDeclaredField("flags");
            AbstractC14150d6.A04 = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = Message.class.getDeclaredField("target");
            AbstractC14150d6.A06 = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = Message.class.getDeclaredField("next");
            AbstractC14150d6.A05 = declaredField3;
            declaredField3.setAccessible(true);
            Method declaredMethod = Message.class.getDeclaredMethod("markInUse", null);
            AbstractC14150d6.A08 = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = MessageQueue.class.getDeclaredMethod("next", null);
            AbstractC14150d6.A07 = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Field declaredField4 = MessageQueue.class.getDeclaredField("mMessages");
            AbstractC14150d6.A03 = declaredField4;
            declaredField4.setAccessible(true);
            AbstractC14150d6.A09 = true;
            this.A0G = AbstractC09960No.A00();
        } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException unused) {
        }
        if (interfaceC14130d3.AOS()) {
            z = false;
        } else {
            ActivityThread activityThreadCurrentActivityThread = ActivityThread.currentActivityThread();
            Instrumentation instrumentation = activityThreadCurrentActivityThread.getInstrumentation();
            if (instrumentation == null) {
                Log.w("SplashHacks", "not using instrumented startup: ActivityThread has no instrumentation");
            } else {
                String processName = activityThreadCurrentActivityThread.getProcessName();
                if (processName == null || AbstractC18130li.A04(processName, ':', 0) == -1) {
                    try {
                        Field declaredField5 = ActivityThread.class.getDeclaredField("mBoundApplication");
                        declaredField5.setAccessible(true);
                        Class<?> cls = instrumentation.getClass();
                        if (C24750yX.areEqual(cls, Instrumentation.class)) {
                            z3 = false;
                        } else {
                            String name = cls.getName();
                            if (C24750yX.areEqual(name, "io.selendroid.server.LightweightInstrumentation")) {
                                Object obj = declaredField5.get(activityThreadCurrentActivityThread);
                                Class<?> cls2 = Class.forName("android.app.ActivityThread$AppBindData");
                                C24750yX.A0F(cls2);
                                Object obj2 = AnonymousClass001.A0r(cls2, "instrumentationArgs").get(obj);
                                C24750yX.A0K(obj2, "null cannot be cast to non-null type android.os.Bundle");
                                if ("yes".equals(((BaseBundle) obj2).getString("want_splash"))) {
                                    z3 = true;
                                } else {
                                    Log.w("SplashHacks", "not using instrumented startup: selendroid test does not want splash screen");
                                }
                            } else {
                                AbstractC10760Rg.A1F("not using instrumented startup: custom unknown Instrumentation in place: ", name, "SplashHacks");
                            }
                        }
                        Class superclass = Instrumentation.class.getSuperclass();
                        if (C24750yX.areEqual(superclass, Object.class)) {
                            Instrumentation instrumentation2 = z3 ? instrumentation : null;
                            InstrumentationC14240dH instrumentationC14240dH = new InstrumentationC14240dH();
                            instrumentationC14240dH.A01 = interfaceC14130d3;
                            instrumentationC14240dH.A00 = instrumentation2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C09U c09uA00 = C09T.A00(Instrumentation.class.getDeclaredFields());
                            while (c09uA00.hasNext()) {
                                Field field = (Field) c09uA00.next();
                                field.setAccessible(true);
                                field.set(instrumentationC14240dH, field.get(instrumentation));
                            }
                            AnonymousClass001.A0r(ActivityThread.class, "mInstrumentation").set(activityThreadCurrentActivityThread, instrumentationC14240dH);
                            z = true;
                        } else {
                            AbstractC10760Rg.A1F("not using instrumented startup: Instrumentation has unknown superclass ", superclass == null ? StrictModeDI.empty : superclass.getName(), "SplashHacks");
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
                        Log.w("SplashHacks", "failed installing custom Instrumentation", e);
                        z = false;
                    }
                }
            }
            z = false;
        }
        if (this.A0G != null && z) {
            try {
                String processName2 = ActivityThread.currentActivityThread().getProcessName();
                if (processName2 == null || AbstractC18130li.A04(processName2, ':', 0) == -1) {
                    Class<?> cls3 = Class.forName("android.app.ActivityThread$ActivityClientRecord");
                    C24750yX.A0F(cls3);
                    Field declaredField6 = cls3.getDeclaredField("token");
                    declaredField6.setAccessible(true);
                    this.A0K = declaredField6;
                    this.A0J = AnonymousClass001.A0r(cls3, "activityInfo");
                    this.A0L = AnonymousClass001.A0r(Activity.class, "mToken");
                    Class cls4 = Boolean.TYPE;
                    C24750yX.A0F(cls4);
                    Method declaredMethod3 = ActivityThread.class.getDeclaredMethod("performStopActivity", (Class[]) Arrays.copyOf(new Class[]{IBinder.class, cls4, String.class}, 3));
                    declaredMethod3.setAccessible(true);
                    this.A0N = declaredMethod3;
                    Class<?> cls5 = Class.forName("android.app.servertransaction.LaunchActivityItem");
                    this.A0I = cls5;
                    if (cls5 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    this.A0M = AnonymousClass001.A0r(cls5, "mInfo");
                    Class<?> cls6 = Class.forName("android.app.servertransaction.ClientTransaction");
                    this.A0H = cls6;
                    if (cls6 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    Method declaredMethod4 = cls6.getDeclaredMethod("getCallbacks", (Class[]) Arrays.copyOf(new Class[0], 0));
                    declaredMethod4.setAccessible(true);
                    this.A0O = declaredMethod4;
                    Class<?> cls7 = Class.forName("android.app.ActivityThread$H");
                    C24750yX.A0F(cls7);
                    this.A00 = C07B.A00(cls7, "BIND_SERVICE");
                    this.A01 = C07B.A00(cls7, "CREATE_SERVICE");
                    int iA01 = -1;
                    try {
                        Object obj3 = AnonymousClass001.A0s(cls7, "DUMP_PROVIDER").get(null);
                        if (obj3 != null) {
                            iA01 = AnonymousClass001.A01(obj3);
                        }
                    } catch (NoSuchFieldException unused2) {
                    }
                    this.A02 = iA01;
                    this.A03 = C07B.A00(cls7, "EXIT_APPLICATION");
                    int iA012 = -1;
                    try {
                        Object obj4 = AnonymousClass001.A0s(cls7, "INSTALL_PROVIDER").get(null);
                        if (obj4 != null) {
                            iA012 = AnonymousClass001.A01(obj4);
                        }
                    } catch (NoSuchFieldException unused3) {
                    }
                    this.A04 = iA012;
                    int iA013 = 159;
                    try {
                        Object obj5 = AnonymousClass001.A0s(cls7, "EXECUTE_TRANSACTION").get(null);
                        if (obj5 != null) {
                            iA013 = AnonymousClass001.A01(obj5);
                        }
                    } catch (NoSuchFieldException unused4) {
                    }
                    this.A05 = iA013;
                    int iA014 = 160;
                    try {
                        Object obj6 = AnonymousClass001.A0s(cls7, "RELAUNCH_ACTIVITY").get(null);
                        if (obj6 != null) {
                            iA014 = AnonymousClass001.A01(obj6);
                        }
                    } catch (NoSuchFieldException unused5) {
                    }
                    this.A07 = iA014;
                    this.A06 = C07B.A00(cls7, "RECEIVER");
                    this.A08 = C07B.A00(cls7, "REMOVE_PROVIDER");
                    this.A09 = C07B.A00(cls7, "SERVICE_ARGS");
                    this.A0A = C07B.A00(cls7, "STOP_SERVICE");
                    this.A0B = C07B.A00(cls7, "UNBIND_SERVICE");
                    z2 = true;
                } else {
                    z2 = false;
                }
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | NullPointerException e2) {
                Log.w("SplashHacks", "error initializing nonodex", e2);
                z2 = false;
            }
            A0b = z2;
        }
        if (A0b) {
            this.A0S = true;
        }
        new Thread() { // from class: X.0dB
            public static final String __redex_internal_original_name = "SplashHacks$onBaseContextAttached$ensureDelegateThread$1";

            {
                super("EnsureDelegate");
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                interfaceC14130d3.ARk();
            }
        }.start();
    }
}
