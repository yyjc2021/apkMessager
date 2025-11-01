package p000X;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.layout.adapter.extensions.MulticastConsumer;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Proxy;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.A8l, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21104A8l implements C8IZ {
    public final C8IU A00;
    public final WindowLayoutComponent A01;
    public final ReentrantLock A05 = new ReentrantLock();
    public final Map A03 = C18N.A10();
    public final Map A04 = C18N.A10();
    public final Map A02 = C18N.A10();

    @NeverInline
    public C21104A8l(C8IU c8iu, WindowLayoutComponent windowLayoutComponent) {
        this.A01 = windowLayoutComponent;
        this.A00 = c8iu;
    }

    @Override // p000X.C8IZ
    public void CmN(Context context, C0U1 c0u1, Executor executor) {
        C24750yX.A0G(context, 0);
        ReentrantLock reentrantLock = this.A05;
        reentrantLock.lock();
        try {
            Map map = this.A03;
            MulticastConsumer multicastConsumer = (MulticastConsumer) map.get(context);
            if (multicastConsumer != null) {
                multicastConsumer.A00(c0u1);
                this.A04.put(c0u1, context);
            } else {
                MulticastConsumer multicastConsumer2 = new MulticastConsumer();
                multicastConsumer2.A00 = context;
                multicastConsumer2.A02 = new ReentrantLock();
                multicastConsumer2.A01 = AbstractC165607oQ.A1B();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                map.put(context, multicastConsumer2);
                this.A04.put(c0u1, context);
                multicastConsumer2.A00(c0u1);
                if (context instanceof Activity) {
                    C8IU c8iu = this.A00;
                    WindowLayoutComponent windowLayoutComponent = this.A01;
                    C08O c08o = new C08O(WindowLayoutInfo.class);
                    Activity activity = (Activity) context;
                    AWv aWv = new AWv(multicastConsumer2);
                    C24750yX.A0G(activity, 4);
                    C21668AVo c21668AVo = new C21668AVo();
                    c21668AVo.A01 = c08o;
                    c21668AVo.A00 = aWv;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ClassLoader classLoader = c8iu.A00;
                    Class<?> clsLoadClass = classLoader.loadClass("java.util.function.Consumer");
                    C24750yX.A0C(clsLoadClass);
                    Object objNewProxyInstance = Proxy.newProxyInstance(classLoader, new Class[]{clsLoadClass}, c21668AVo);
                    C24750yX.A0C(objNewProxyInstance);
                    Class<?> cls = windowLayoutComponent.getClass();
                    Class<?> clsLoadClass2 = classLoader.loadClass("java.util.function.Consumer");
                    C24750yX.A0C(clsLoadClass2);
                    cls.getMethod("addWindowLayoutInfoListener", Activity.class, clsLoadClass2).invoke(windowLayoutComponent, activity, objNewProxyInstance);
                    Class<?> clsLoadClass3 = classLoader.loadClass("java.util.function.Consumer");
                    C24750yX.A0C(clsLoadClass3);
                    this.A02.put(multicastConsumer2, new C21099A8g(windowLayoutComponent, objNewProxyInstance, cls.getMethod("removeWindowLayoutInfoListener", clsLoadClass3)));
                } else {
                    multicastConsumer2.accept(new WindowLayoutInfo(C17700kr.A00));
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p000X.C8IZ
    public void DGw(C0U1 c0u1) {
        C24750yX.A0G(c0u1, 0);
        ReentrantLock reentrantLock = this.A05;
        reentrantLock.lock();
        try {
            Map map = this.A04;
            Context context = (Context) map.get(c0u1);
            if (context != null) {
                Map map2 = this.A03;
                MulticastConsumer multicastConsumer = (MulticastConsumer) map2.get(context);
                if (multicastConsumer != null) {
                    ReentrantLock reentrantLock2 = multicastConsumer.A02;
                    reentrantLock2.lock();
                    try {
                        multicastConsumer.A01.remove(c0u1);
                        reentrantLock2.unlock();
                        map.remove(c0u1);
                        if (multicastConsumer.A01.isEmpty()) {
                            map2.remove(context);
                            InterfaceC21868Abn interfaceC21868Abn = (InterfaceC21868Abn) this.A02.remove(multicastConsumer);
                            if (interfaceC21868Abn != null) {
                                C21099A8g c21099A8g = (C21099A8g) interfaceC21868Abn;
                                c21099A8g.A02.invoke(c21099A8g.A01, c21099A8g.A00);
                            }
                        }
                    } catch (Throwable th) {
                        reentrantLock2.unlock();
                        throw th;
                    }
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
