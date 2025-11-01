package p000X;

import android.app.Activity;
import android.app.Application;
import android.app.Service;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.rendercore.MountContentPools$PoolsActivityCallback;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X.2Jy */
/* loaded from: classes2.dex */
public abstract class C2Jy {
    public static MountContentPools$PoolsActivityCallback A00;
    public static final Object A01 = new Object();
    public static final Map A02 = new HashMap(4);
    public static final WeakHashMap A05 = new WeakHashMap();
    public static final WeakHashMap A03 = new WeakHashMap();
    public static final ThreadLocal A04 = new ThreadLocal();

    public static final C2K3 A00(Context context, C4E5 c4e5, InterfaceC874245b interfaceC874245b, int i) {
        Map map;
        if (i <= 0) {
            return null;
        }
        synchronized (A01) {
            Map map2 = A02;
            C50422Jz c50422Jz = (C50422Jz) map2.get(context);
            if (c50422Jz == null) {
                Context baseContext = context;
                while ((baseContext instanceof ContextWrapper) && !(baseContext instanceof Activity) && !(baseContext instanceof Application) && !(baseContext instanceof Service)) {
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                }
                if (A05.containsKey(baseContext)) {
                    return null;
                }
                if (baseContext instanceof LifecycleOwner) {
                    WeakHashMap weakHashMap = A03;
                    if (!weakHashMap.containsKey(baseContext)) {
                        weakHashMap.put(baseContext, true);
                        C2IO.A01(new Runnable() { // from class: X.2K0
                            public static final String __redex_internal_original_name = "MountContentPools$ensureLifecycleCallbacks$1$1";
                            public final /* synthetic */ Context A00;

                            public C2K0(Context baseContext2) {
                                context = baseContext2;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
                                lifecycleOwner.getLifecycle().addObserver(new DefaultLifecycleObserver(lifecycleOwner.getLifecycle().getCurrentState()) { // from class: X.2K1
                                    public final Lifecycle.State A00;

                                    public C2K1(Lifecycle.State state) {
                                        C24750yX.A0G(state, 1);
                                        this.A00 = state;
                                    }

                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // androidx.lifecycle.DefaultLifecycleObserver
                                    public void onCreate(LifecycleOwner lifecycleOwner2) {
                                        C24750yX.A0G(lifecycleOwner2, 0);
                                        if (this.A00.isAtLeast(Lifecycle.State.CREATED)) {
                                            return;
                                        }
                                        C2Jy.A01((Context) lifecycleOwner2);
                                    }

                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // androidx.lifecycle.DefaultLifecycleObserver
                                    public void onDestroy(LifecycleOwner lifecycleOwner2) {
                                        C24750yX.A0G(lifecycleOwner2, 0);
                                        Context context2 = (Context) lifecycleOwner2;
                                        C2Jy.A02(context2);
                                        lifecycleOwner2.getLifecycle().removeObserver(this);
                                        synchronized (C2Jy.A01) {
                                            C2Jy.A03.remove(context2);
                                        }
                                    }

                                    @Override // androidx.lifecycle.DefaultLifecycleObserver
                                    public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner2) {
                                    }

                                    @Override // androidx.lifecycle.DefaultLifecycleObserver
                                    public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner2) {
                                    }

                                    @Override // androidx.lifecycle.DefaultLifecycleObserver
                                    public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner2) {
                                    }

                                    @Override // androidx.lifecycle.DefaultLifecycleObserver
                                    public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner2) {
                                    }
                                });
                            }
                        });
                    }
                } else if (A00 == null) {
                    A00 = new MountContentPools$PoolsActivityCallback();
                    Context applicationContext = baseContext2.getApplicationContext();
                    C24750yX.A0K(applicationContext, AnonymousClass000.A00(2));
                    ((Application) applicationContext).registerActivityLifecycleCallbacks(A00);
                }
                c50422Jz = new C50422Jz();
                map2.put(context, c50422Jz);
            }
            if (interfaceC874245b.equals(C44131wn.A00)) {
                map = c50422Jz.A01;
            } else {
                Map map3 = c50422Jz.A00;
                Object objA0w = map3.get(interfaceC874245b);
                if (objA0w == null) {
                    objA0w = AnonymousClass001.A0w();
                    map3.put(interfaceC874245b, objA0w);
                }
                map = (Map) objA0w;
            }
            Object objB6a = c4e5.B6a();
            C2K3 c2k3Byd = (C2K3) map.get(objB6a);
            if (c2k3Byd == null && (c2k3Byd = c4e5.Byd(i)) == null) {
                c2k3Byd = new C2K5(objB6a, i);
            }
            map.put(objB6a, c2k3Byd);
            return c2k3Byd;
        }
    }

    @NeverInline
    public static final void A01(Context context) {
        C24750yX.A0G(context, 0);
        synchronized (A01) {
            if (A02.containsKey(context)) {
                throw AnonymousClass001.A0P("The MountContentPools has a reference to an activity that has just been created");
            }
        }
    }

    public static final void A02(Context context) {
        C24750yX.A0G(context, 0);
        synchronized (A01) {
            Map map = A02;
            C50422Jz c50422Jz = (C50422Jz) map.remove(context);
            if (c50422Jz != null) {
                c50422Jz.A00();
            }
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Context baseContext = (Context) entry.getKey();
                C50422Jz c50422Jz2 = (C50422Jz) entry.getValue();
                Context baseContext2 = context;
                while (baseContext2 instanceof ContextWrapper) {
                    baseContext2 = ((ContextWrapper) baseContext2).getBaseContext();
                }
                while (baseContext instanceof ContextWrapper) {
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                }
                if (baseContext == baseContext2) {
                    it.remove();
                    c50422Jz2.A00();
                }
            }
            WeakHashMap weakHashMap = A05;
            while ((context instanceof ContextWrapper) && !(context instanceof Activity) && !(context instanceof Application) && !(context instanceof Service)) {
                context = ((ContextWrapper) context).getBaseContext();
            }
            weakHashMap.put(context, true);
        }
    }
}
