package p000X;

import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.hiddenapis2.ApiExemption;
import com.facebook.endtoend.EndToEnd;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Random;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.4dh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95554dh extends AbstractC23570vN implements InvocationHandler {
    public static Thread A03;
    public final double A00;
    public final Random A01;
    public final boolean A02;
    public static final boolean A06 = C18O.A1U(Build.VERSION.SDK_INT, 29);
    public static final AtomicInteger A05 = new AtomicInteger();
    public static final ConcurrentSkipListSet A04 = new ConcurrentSkipListSet();

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C95554dh(C0LY c0ly) {
        boolean z;
        double dA08;
        super(c0ly);
        this.A01 = new Random();
        C0LY c0lyA0T = AbstractC93734aB.A0T(this);
        if (!A06 || c0lyA0T == null) {
            z = false;
        } else {
            AbstractC93764aE.A0g();
            if (EndToEnd.A05() || C18N.A1X(C1CO.A08(), 36316787465072263L)) {
                z = true;
            }
        }
        this.A02 = z;
        if (c0lyA0T != null) {
            AbstractC93764aE.A0g();
            dA08 = C18N.A08(C1CO.A08(), 36598262442496468L);
        } else {
            dA08 = 0.0d;
        }
        this.A00 = dA08;
    }

    private QKF A00(IBinder iBinder, int i, int i2) throws RemoteException {
        if ((i2 & 1) == 1) {
            return null;
        }
        try {
            int iIncrementAndGet = A05.incrementAndGet();
            ConcurrentSkipListSet concurrentSkipListSet = A04;
            AnonymousClass001.A1J(concurrentSkipListSet, iIncrementAndGet);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            if (interfaceDescriptor == null) {
                interfaceDescriptor = StrictModeDI.empty;
            }
            int size = concurrentSkipListSet.size();
            QKF qkf = new QKF();
            qkf.A01 = iIncrementAndGet;
            qkf.A04 = interfaceDescriptor;
            qkf.A02 = i;
            qkf.A00 = size;
            qkf.A03 = System.nanoTime();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return qkf;
        } catch (Exception e) {
            A08(e);
            return null;
        }
    }

    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "MainThreadIpcMonitor";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        if (this.A02 && ApiExemption.removeRestriction_DO_NOT_USE()) {
            try {
                Class<?> cls = Class.forName("android.os.Binder$ProxyTransactListener");
                Object objNewProxyInstance = Proxy.newProxyInstance(C03F.class.getClassLoader(), new Class[]{cls}, this);
                Method declaredMethod = Binder.class.getDeclaredMethod("setProxyTransactListener", cls);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(null, objNewProxyInstance);
            } catch (Throwable th) {
                A08(th);
            }
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        String methodName;
        int length = objArr.length;
        if (length >= 2) {
            if (method.getParameterTypes()[0] == IBinder.class) {
                Class<?> cls = method.getParameterTypes()[1];
                Class<?> cls2 = Integer.TYPE;
                if (cls == cls2 && method.getName().equals("onTransactStarted")) {
                    return (length < 3 || method.getParameterTypes()[2] != cls2) ? A00((IBinder) objArr[0], AnonymousClass001.A01(objArr[1]), 0) : A00((IBinder) objArr[0], AnonymousClass001.A01(objArr[1]), AnonymousClass001.A01(objArr[2]));
                }
            }
        } else if (length < 1) {
            return null;
        }
        if (!method.getName().equals("onTransactEnded")) {
            return null;
        }
        Object obj2 = objArr[0];
        if (!(obj2 instanceof QKF)) {
            return null;
        }
        QKF qkf = (QKF) obj2;
        A04.remove(Integer.valueOf(qkf.A01));
        if (EndToEnd.A05()) {
            double d = this.A00;
            if (d == 0.0d || this.A01.nextInt() % d != 0.0d) {
                return null;
            }
        }
        C0NX c0nxA06 = A06();
        if (c0nxA06 == null) {
            return null;
        }
        Thread thread = A03;
        if (thread == null) {
            thread = Looper.getMainLooper().getThread();
            A03 = thread;
        }
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread != thread) {
            return null;
        }
        InterfaceC09250Jq interfaceC09250JqACm = c0nxA06.ACm(true, "MainThreadIpcMonitor", 69402625);
        if (!interfaceC09250JqACm.isSampled()) {
            return null;
        }
        interfaceC09250JqACm.A8b(C18M.A00(403), System.nanoTime() - qkf.A03);
        interfaceC09250JqACm.CxF(QKF.A00(qkf));
        interfaceC09250JqACm.A8c("description", qkf.A04);
        interfaceC09250JqACm.A8a("concurrent_ipcs", qkf.A00);
        StackTraceElement[] stackTrace = QKF.A00(qkf).getStackTrace();
        int i = 1;
        while (true) {
            if (i >= stackTrace.length) {
                methodName = XplatRemoteAsset.UNKNOWN;
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i];
            if (stackTraceElement.getClassName().endsWith("$Stub$Proxy")) {
                methodName = stackTraceElement.getMethodName();
                break;
            }
            i++;
        }
        interfaceC09250JqACm.A8c("method", methodName);
        interfaceC09250JqACm.A8c("thread", threadCurrentThread.getName());
        interfaceC09250JqACm.A8d("asl_app_in_foreground_v2", C19510oB.A09());
        interfaceC09250JqACm.A8c("asl_session_id", C19510oB.A02());
        interfaceC09250JqACm.report();
        return null;
    }
}
