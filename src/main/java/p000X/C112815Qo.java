package p000X;

import android.os.Binder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import com.facebook.common.hiddenapis2.ApiExemption;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Qo */
/* loaded from: classes4.dex */
public final class C112815Qo {
    public static boolean A08;
    public static C112815Qo A09;
    public long A00;
    public HandlerThread A01;
    public C0NX A02;
    public Thread A03;
    public C112835Qq A04;
    public final Object A05 = new Object();
    public final List A06;
    public final List A07;

    public C112815Qo() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.A06 = arrayListA0t;
        this.A07 = AnonymousClass001.A0t();
        this.A00 = 60000L;
        ApiExemption.removeRestriction_DO_NOT_USE();
        HandlerThread handlerThreadA08 = AbstractC93744aC.A08("watchdog.monitor", 0);
        handlerThreadA08.start();
        this.A01 = handlerThreadA08;
        String str = RunnableC112825Qp.__redex_internal_original_name;
        C112835Qq c112835Qq = new C112835Qq(new Handler(handlerThreadA08.getLooper()));
        c112835Qq.A01 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c112835Qq;
        arrayListA0t.add(c112835Qq);
        A01(Looper.getMainLooper(), this);
        A02(new C5Qs());
        A02(new InterfaceC164107lb() { // from class: X.5Qt
            public Method A00;
            public boolean A01 = false;

            @Override // p000X.InterfaceC164107lb
            public Map AGn() {
                Thread[] threadArr;
                try {
                    ThreadGroup threadGroup = Looper.getMainLooper().getThread().getThreadGroup();
                    while (threadGroup.getParent() != null) {
                        threadGroup = threadGroup.getParent();
                    }
                    int iActiveCount = threadGroup.activeCount();
                    threadArr = new Thread[iActiveCount + (iActiveCount / 2)];
                    threadGroup.enumerate(threadArr);
                } catch (Throwable unused) {
                    threadArr = null;
                }
                if (threadArr != null) {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    for (Thread thread : threadArr) {
                        if (thread != null && thread.isAlive() && thread.getName().toLowerCase(Locale.ENGLISH).startsWith("binder:")) {
                            mapA0w.put(thread, thread.getStackTrace());
                        }
                    }
                    if (!mapA0w.isEmpty()) {
                        return mapA0w;
                    }
                }
                return null;
            }

            @Override // p000X.InterfaceC164107lb
            public void BkW() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
                if (this.A00 == null && !this.A01) {
                    this.A01 = true;
                    try {
                        Method method = Binder.class.getMethod("blockUntilThreadAvailable", null);
                        this.A00 = method;
                        method.setAccessible(true);
                    } catch (NoSuchMethodException unused) {
                    }
                }
                Method method2 = this.A00;
                if (method2 == null) {
                    return;
                }
                try {
                    method2.invoke(null, null);
                } catch (Exception unused2) {
                }
            }

            @Override // p000X.InterfaceC164107lb
            public String getName() {
                return "BinderWatchdog";
            }
        });
        A02(new C112845Qu());
    }

    public static C112815Qo A00() {
        C112815Qo c112815Qo = A09;
        if (c112815Qo != null) {
            return c112815Qo;
        }
        C112815Qo c112815Qo2 = new C112815Qo();
        A09 = c112815Qo2;
        return c112815Qo2;
    }

    public static void A01(Looper looper, C112815Qo c112815Qo) {
        synchronized (c112815Qo.A05) {
            if (!RunnableC112825Qp.A09.contains(looper)) {
                c112815Qo.A06.add(new RunnableC112825Qp(new Handler(looper)));
            }
        }
    }

    private void A02(InterfaceC164107lb interfaceC164107lb) {
        synchronized (this.A05) {
            this.A04.A01.add(interfaceC164107lb);
        }
    }

    public void A03(Handler handler) {
        synchronized (this.A05) {
            if (!RunnableC112825Qp.A09.contains(handler.getLooper())) {
                this.A06.add(new RunnableC112825Qp(handler));
            }
        }
    }

    public void A04(C155197Mr c155197Mr, String str) {
        JSONObject jSONObjectA00;
        C0NX c0nx = this.A02;
        if (c0nx == null) {
            return;
        }
        InterfaceC09250Jq interfaceC09250JqACm = c0nx.ACm(AnonymousClass001.A0K(), str, 157812016);
        interfaceC09250JqACm.CxF(c155197Mr);
        interfaceC09250JqACm.A8d("asl_app_in_foreground_v2", C19510oB.A09());
        interfaceC09250JqACm.A8b("time_since_app_start", SystemClock.uptimeMillis() - C19510oB.A00());
        interfaceC09250JqACm.A8c("asl_session_id", C19510oB.A02());
        String str2 = c155197Mr.mNativeStackTrace;
        if (str2 != null) {
            interfaceC09250JqACm.A8c("native_stack_trace", str2);
        }
        JSONObject jSONObjectA002 = c155197Mr.A00();
        if (jSONObjectA002 != null) {
            try {
                interfaceC09250JqACm.A8c("thread_pool", jSONObjectA002.toString());
            } catch (Exception unused) {
            }
        }
        Throwable cause = c155197Mr.getCause();
        if ((cause instanceof C155197Mr) && (jSONObjectA00 = ((C155197Mr) cause).A00()) != null) {
            try {
                interfaceC09250JqACm.A8c("thread_pool_cause", jSONObjectA00.toString());
            } catch (Exception unused2) {
            }
        }
        interfaceC09250JqACm.report();
    }

    public void A05(Object obj, String str) throws SecurityException {
        ThreadPoolExecutor threadPoolExecutor;
        Object obj2 = obj;
        if (!(obj instanceof ThreadPoolExecutor)) {
            for (Field field : obj.getClass().getDeclaredFields()) {
                if (ThreadPoolExecutor.class.isAssignableFrom(field.getType())) {
                    field.setAccessible(true);
                    try {
                        threadPoolExecutor = (ThreadPoolExecutor) field.get(obj);
                    } catch (Throwable unused) {
                    }
                }
                if (Executor.class.isAssignableFrom(field.getType())) {
                    field.setAccessible(true);
                    try {
                        obj2 = field.get(obj);
                        if (obj2 != null && (obj2 instanceof ThreadPoolExecutor)) {
                            threadPoolExecutor = (ThreadPoolExecutor) obj2;
                        }
                    } catch (Throwable unused2) {
                        continue;
                    }
                }
            }
            return;
        }
        threadPoolExecutor = (ThreadPoolExecutor) obj2;
        if (threadPoolExecutor != null) {
            synchronized (this.A05) {
                ExecutorService executorService = obj instanceof ExecutorService ? (ExecutorService) obj : threadPoolExecutor;
                List list = this.A06;
                OGN ogn = new OGN();
                ogn.A08 = new AtomicBoolean(true);
                ogn.A09 = AbstractC93744aC.A10();
                ogn.A00 = -1;
                O73 o73 = new O73(ogn);
                ogn.A02 = o73;
                ogn.A06 = executorService;
                ogn.A07 = threadPoolExecutor;
                ogn.A03 = str;
                executorService.execute(o73);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                list.add(ogn);
            }
        }
    }
}
