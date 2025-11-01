package p000X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import android.util.Log;
import androidx.window.layout.adapter.sidecar.DistinctElementSidecarCallback;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarProvider;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import p000X.AbstractC1929298i;
import p000X.C175738Ic;
import p000X.C175748Id;
import p000X.C175778Ig;
import p000X.C18O;
import p000X.C1920993o;
import p000X.C24750yX;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Ic */
/* loaded from: classes5.dex */
public final class C175738Ic implements InterfaceC22156Agk {
    public C175778Ig A00;
    public final C175748Id A01;
    public final SidecarInterface A02;
    public final Map A03;
    public final Map A04;

    @NeverInline
    public C175738Ic(Context context) {
        SidecarInterface sidecarImpl = SidecarProvider.getSidecarImpl(context.getApplicationContext());
        C175748Id c175748Id = new C175748Id(C0RG.A0C);
        this.A02 = sidecarImpl;
        this.A01 = c175748Id;
        this.A04 = new LinkedHashMap();
        this.A03 = new LinkedHashMap();
    }

    public static final C1920993o A00(Activity activity, C175738Ic c175738Ic) {
        SidecarDeviceState sidecarDeviceState;
        IBinder iBinderA00 = AbstractC1929298i.A00(activity);
        if (iBinderA00 == null) {
            return new C1920993o(C17700kr.A00);
        }
        SidecarInterface sidecarInterface = c175738Ic.A02;
        SidecarWindowLayoutInfo windowLayoutInfo = sidecarInterface != null ? sidecarInterface.getWindowLayoutInfo(iBinderA00) : null;
        C175748Id c175748Id = c175738Ic.A01;
        if (sidecarInterface == null || (sidecarDeviceState = sidecarInterface.getDeviceState()) == null) {
            sidecarDeviceState = new SidecarDeviceState();
        }
        return c175748Id.A01(sidecarDeviceState, windowLayoutInfo);
    }

    public final SidecarInterface A01() {
        return this.A02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A02(final Activity activity, IBinder iBinder) {
        Map map = this.A04;
        map.put(iBinder, activity);
        SidecarInterface sidecarInterface = this.A02;
        if (sidecarInterface != null) {
            sidecarInterface.onWindowLayoutChangeListenerAdded(iBinder);
        }
        if (map.size() == 1 && sidecarInterface != null) {
            sidecarInterface.onDeviceStateListenersChanged(false);
        }
        C175778Ig c175778Ig = this.A00;
        if (c175778Ig != null) {
            c175778Ig.Cex(activity, A00(activity, this));
        }
        Map map2 = this.A03;
        if (map2.get(activity) == null && (activity instanceof AnonymousClass479)) {
            C0U1 c0u1 = new C0U1() { // from class: X.A8Z
                @Override // p000X.C0U1
                public final void accept(Object obj) {
                    C175738Ic c175738Ic = this;
                    Activity activity2 = activity;
                    C175778Ig c175778Ig2 = c175738Ic.A00;
                    if (c175778Ig2 != null) {
                        c175778Ig2.Cex(activity2, C175738Ic.A00(activity2, c175738Ic));
                    }
                }
            };
            map2.put(activity, c0u1);
            ((AnonymousClass479) activity).A6t(c0u1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A03() throws Exception {
        Class<?> returnType;
        Class<?> cls;
        Method method;
        Class<?> cls2;
        Method method2;
        Method method3;
        Class<?> cls3;
        Method method4;
        try {
            SidecarInterface sidecarInterface = this.A02;
            Class<?> returnType2 = (sidecarInterface == null || (cls3 = sidecarInterface.getClass()) == null || (method4 = cls3.getMethod("setSidecarCallback", SidecarInterface.SidecarCallback.class)) == null) ? null : method4.getReturnType();
            if (!C24750yX.areEqual(returnType2, Void.TYPE)) {
                throw new NoSuchMethodException(AnonymousClass001.A0Z(returnType2, "Illegal return type for 'setSidecarCallback': ", AnonymousClass001.A0k()));
            }
            if (sidecarInterface != null) {
                sidecarInterface.getDeviceState();
                sidecarInterface.onDeviceStateListenersChanged(true);
                Class<?> cls4 = sidecarInterface.getClass();
                returnType = (cls4 == null || (method3 = cls4.getMethod("getWindowLayoutInfo", IBinder.class)) == null) ? null : method3.getReturnType();
            }
            if (!C24750yX.areEqual(returnType, SidecarWindowLayoutInfo.class)) {
                throw new NoSuchMethodException(AnonymousClass001.A0Z(returnType, "Illegal return type for 'getWindowLayoutInfo': ", AnonymousClass001.A0k()));
            }
            Class<?> returnType3 = (sidecarInterface == null || (cls2 = sidecarInterface.getClass()) == null || (method2 = cls2.getMethod("onWindowLayoutChangeListenerAdded", IBinder.class)) == null) ? null : method2.getReturnType();
            Class cls5 = Void.TYPE;
            if (!C24750yX.areEqual(returnType3, cls5)) {
                throw new NoSuchMethodException(AnonymousClass001.A0Z(returnType3, "Illegal return type for 'onWindowLayoutChangeListenerAdded': ", AnonymousClass001.A0k()));
            }
            Class<?> returnType4 = (sidecarInterface == null || (cls = sidecarInterface.getClass()) == null || (method = cls.getMethod("onWindowLayoutChangeListenerRemoved", IBinder.class)) == null) ? null : method.getReturnType();
            if (!C24750yX.areEqual(returnType4, cls5)) {
                throw new NoSuchMethodException(AnonymousClass001.A0Z(returnType4, "Illegal return type for 'onWindowLayoutChangeListenerRemoved': ", AnonymousClass001.A0k()));
            }
            SidecarDeviceState sidecarDeviceState = new SidecarDeviceState();
            try {
                sidecarDeviceState.posture = 3;
            } catch (NoSuchFieldError unused) {
                SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, 3);
                Object objInvoke = SidecarDeviceState.class.getMethod("getPosture", null).invoke(sidecarDeviceState, null);
                C24750yX.A0K(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                if (((Integer) objInvoke).intValue() != 3) {
                    throw new Exception("Invalid device posture getter/setter");
                }
            }
            SidecarDisplayFeature sidecarDisplayFeature = new SidecarDisplayFeature();
            Rect rect = sidecarDisplayFeature.getRect();
            C24750yX.A0C(rect);
            sidecarDisplayFeature.setRect(rect);
            sidecarDisplayFeature.getType();
            sidecarDisplayFeature.setType(1);
            new SidecarWindowLayoutInfo();
            return true;
        } catch (Throwable unused2) {
            return false;
        }
    }

    @Override // p000X.InterfaceC22156Agk
    public void Cev(Activity activity) {
        IBinder iBinderA00 = AbstractC1929298i.A00(activity);
        if (iBinderA00 != null) {
            A02(activity, iBinderA00);
            return;
        }
        A7b a7b = new A7b();
        a7b.A00 = this;
        a7b.A01 = AbstractC93734aB.A1C(activity);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        activity.getWindow().getDecorView().addOnAttachStateChangeListener(a7b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC22156Agk
    public void Cew(Activity activity) {
        IBinder iBinderA00 = AbstractC1929298i.A00(activity);
        if (iBinderA00 != null) {
            SidecarInterface sidecarInterface = this.A02;
            if (sidecarInterface != null) {
                sidecarInterface.onWindowLayoutChangeListenerRemoved(iBinderA00);
            }
            Map map = this.A03;
            C0U1 c0u1 = (C0U1) map.get(activity);
            if (c0u1 != null) {
                if (activity instanceof AnonymousClass479) {
                    ((AnonymousClass479) activity).Cp9(c0u1);
                }
                map.remove(activity);
            }
            C175778Ig c175778Ig = this.A00;
            if (c175778Ig != null) {
                ReentrantLock reentrantLock = c175778Ig.A01;
                reentrantLock.lock();
                try {
                    c175778Ig.A00.put(activity, null);
                } finally {
                    reentrantLock.unlock();
                }
            }
            Map map2 = this.A04;
            boolean z = map2.size() == 1;
            map2.remove(iBinderA00);
            if (!z || sidecarInterface == null) {
                return;
            }
            sidecarInterface.onDeviceStateListenersChanged(true);
        }
    }

    @Override // p000X.InterfaceC22156Agk
    public void Cyt(InterfaceC21924Aci interfaceC21924Aci) {
        this.A00 = new C175778Ig(interfaceC21924Aci);
        SidecarInterface sidecarInterface = this.A02;
        if (sidecarInterface != null) {
            sidecarInterface.setSidecarCallback(new DistinctElementSidecarCallback(this.A01, new SidecarInterface.SidecarCallback() { // from class: androidx.window.layout.adapter.sidecar.SidecarCompat$TranslatingCallback
                public void onDeviceStateChanged(SidecarDeviceState sidecarDeviceState) {
                    SidecarInterface sidecarInterfaceA01;
                    C24750yX.A0G(sidecarDeviceState, 0);
                    C175738Ic c175738Ic = this.A00;
                    Iterator itA0u = C18O.A0u(c175738Ic.A04);
                    while (itA0u.hasNext()) {
                        Activity activity = (Activity) itA0u.next();
                        IBinder iBinderA00 = AbstractC1929298i.A00(activity);
                        SidecarWindowLayoutInfo windowLayoutInfo = null;
                        if (iBinderA00 != null && (sidecarInterfaceA01 = c175738Ic.A01()) != null) {
                            windowLayoutInfo = sidecarInterfaceA01.getWindowLayoutInfo(iBinderA00);
                        }
                        C175778Ig c175778Ig = c175738Ic.A00;
                        if (c175778Ig != null) {
                            c175778Ig.Cex(activity, c175738Ic.A01.A01(sidecarDeviceState, windowLayoutInfo));
                        }
                    }
                }

                public void onWindowLayoutChanged(IBinder iBinder, SidecarWindowLayoutInfo sidecarWindowLayoutInfo) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                    SidecarDeviceState sidecarDeviceState;
                    C24750yX.A0I(iBinder, sidecarWindowLayoutInfo);
                    C175738Ic c175738Ic = this.A00;
                    Activity activity = (Activity) c175738Ic.A04.get(iBinder);
                    if (activity == null) {
                        Log.w("SidecarCompat", "Unable to resolve activity from window token. Missing a call to #onWindowLayoutChangeListenerAdded()?");
                        return;
                    }
                    C175748Id c175748Id = c175738Ic.A01;
                    SidecarInterface sidecarInterfaceA01 = c175738Ic.A01();
                    if (sidecarInterfaceA01 == null || (sidecarDeviceState = sidecarInterfaceA01.getDeviceState()) == null) {
                        sidecarDeviceState = new SidecarDeviceState();
                    }
                    C1920993o c1920993oA01 = c175748Id.A01(sidecarDeviceState, sidecarWindowLayoutInfo);
                    C175778Ig c175778Ig = c175738Ic.A00;
                    if (c175778Ig != null) {
                        c175778Ig.Cex(activity, c1920993oA01);
                    }
                }
            }));
        }
    }
}
