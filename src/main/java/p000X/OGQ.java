package p000X;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import com.facebook.appperf.loopermessages.LooperMonitor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public final class OGQ implements InvocationHandler {
    public MOK A00;

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C24750yX.A0G(method, 1);
        try {
            if (C24750yX.areEqual(method.getName(), "messageDispatchStarting")) {
                if (this.A00.A00.D8z()) {
                    MTI mti = LooperMonitor.tokenPool;
                    Object objPoll = mti.A01.poll();
                    if (objPoll != null) {
                        mti.A02.decrementAndGet();
                    } else {
                        objPoll = mti.A03.invoke();
                    }
                    C12740ai c12740ai = (C12740ai) objPoll;
                    c12740ai.A04 = 0L;
                    c12740ai.A03 = 0L;
                    c12740ai.A01 = 0L;
                    c12740ai.A00 = 0L;
                    c12740ai.A02 = 0L;
                    c12740ai.A07 = null;
                    c12740ai.A04 = SystemClock.uptimeMillis();
                    c12740ai.A03 = System.nanoTime();
                    return objPoll;
                }
            } else {
                if (objArr != null && objArr.length == 2 && C24750yX.areEqual(method.getName(), "messageDispatched")) {
                    MOK mok = this.A00;
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    C24750yX.A0K(obj3, "null cannot be cast to non-null type android.os.Message");
                    Message message = (Message) obj3;
                    C24750yX.A0G(message, 1);
                    if (obj2 != null) {
                        C12740ai c12740ai2 = (C12740ai) obj2;
                        c12740ai2.A01 = SystemClock.uptimeMillis();
                        c12740ai2.A00 = System.nanoTime();
                        c12740ai2.A02 = message.getWhen();
                        c12740ai2.A07 = Integer.valueOf(message.what);
                        Handler target = message.getTarget();
                        C24750yX.A0C(target);
                        c12740ai2.A06 = target.getClass();
                        Runnable callback = message.getCallback();
                        c12740ai2.A05 = callback != null ? callback.getClass() : null;
                        mok.A00.Bk7(c12740ai2);
                        MTI mti2 = LooperMonitor.tokenPool;
                        AtomicInteger atomicInteger = mti2.A02;
                        if (atomicInteger.get() < mti2.A00) {
                            mti2.A01.add(c12740ai2);
                            atomicInteger.incrementAndGet();
                        }
                    }
                    return C0Es.A00;
                }
                if (objArr != null && objArr.length == 3 && C24750yX.areEqual(method.getName(), "dispatchingThrewException")) {
                    Object obj4 = objArr[1];
                    C24750yX.A0K(obj4, "null cannot be cast to non-null type android.os.Message");
                    Object obj5 = objArr[2];
                    C24750yX.A0K(obj5, "null cannot be cast to non-null type java.lang.Exception");
                    C24750yX.A0G((Message) obj4, 1);
                    C24750yX.A0G((Exception) obj5, 2);
                    return C0Es.A00;
                }
            }
            return null;
        } catch (Exception unused) {
            AbstractC47623MlS.A00.A00(null);
            return null;
        }
    }
}
