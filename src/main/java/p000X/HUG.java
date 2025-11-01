package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes8.dex */
public final class HUG implements Runnable {
    public static final String __redex_internal_original_name = "ViewpointScanner$1";
    public final /* synthetic */ HUU A00;
    public final /* synthetic */ Exception A01;

    public HUG(HUU huu, Exception exc) {
        this.A00 = huu;
        this.A01 = exc;
    }

    @Override // java.lang.Runnable
    public void run() throws Exception {
        Map map;
        Collection collectionValues;
        C36509HWk c36509HWk;
        Context context;
        try {
            HUU huu = this.A00;
            if (huu.A01) {
                if (C1071251k.stopWhenActivityDestroyed) {
                    View viewA0h = AbstractC36435HSq.A0h(huu.A07.A03);
                    if (viewA0h != null && (context = viewA0h.getContext()) != null) {
                        while (true) {
                            if (!(context instanceof ContextWrapper)) {
                                break;
                            }
                            if (context instanceof Activity) {
                                Activity activity = (Activity) context;
                                if (activity != null && activity.isDestroyed()) {
                                }
                            } else {
                                context = AbstractC36435HSq.A0R(context);
                            }
                        }
                    }
                    huu.A01();
                    return;
                }
                long jNow = huu.A05.now();
                HUF huf = huu.A07;
                List list = huu.A0B;
                huf.A00(list);
                HUH huh = huu.A09;
                huh.A04(jNow, list);
                List<InterfaceC44384Kvn> list2 = huu.A0C;
                if (!list2.isEmpty()) {
                    throw new IllegalStateException();
                }
                List list3 = huu.A0D;
                if (!list3.isEmpty()) {
                    throw new IllegalStateException();
                }
                HX9 hx9 = huu.A08;
                synchronized (hx9) {
                    try {
                        map = hx9.A02;
                        list2.addAll(map.keySet());
                        if (hx9.A00.A00) {
                            Set setKeySet = hx9.A01.keySet();
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            for (Object obj : setKeySet) {
                                if (!map.containsKey((InterfaceC44384Kvn) obj)) {
                                    arrayListA0t.add(obj);
                                }
                            }
                            Iterator it = arrayListA0t.iterator();
                            while (it.hasNext()) {
                                list2.add((InterfaceC44384Kvn) it.next());
                            }
                        }
                        Set set = hx9.A03;
                        if (!set.isEmpty()) {
                            list3.addAll(set);
                            set.clear();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                for (InterfaceC44384Kvn interfaceC44384Kvn : list2) {
                    if (huu.A06.A00) {
                        synchronized (hx9) {
                            try {
                                C24750yX.A0G(interfaceC44384Kvn, 0);
                                C36509HWk c36509HWk2 = (C36509HWk) map.get(interfaceC44384Kvn);
                                if (c36509HWk2 != null) {
                                    HUU.A00(c36509HWk2, huu, interfaceC44384Kvn);
                                }
                                Map mapA12 = C18N.A12(interfaceC44384Kvn, hx9.A01);
                                if (mapA12 != null && (collectionValues = mapA12.values()) != null) {
                                    Iterator it2 = collectionValues.iterator();
                                    while (it2.hasNext()) {
                                        HUU.A00((C36509HWk) it2.next(), huu, interfaceC44384Kvn);
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } else {
                        synchronized (hx9) {
                            try {
                                C24750yX.A0G(interfaceC44384Kvn, 0);
                                c36509HWk = (C36509HWk) map.get(interfaceC44384Kvn);
                                if (c36509HWk == null) {
                                    c36509HWk = C36509HWk.A07;
                                    C24750yX.A0D(c36509HWk);
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                        HUU.A00(c36509HWk, huu, interfaceC44384Kvn);
                    }
                }
                if (!list3.isEmpty()) {
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        huh.A03.get(((C36509HWk) it3.next()).A00);
                    }
                }
                HUI hui = huh.A02;
                HUH.A01(hui, huh);
                HUH.A00(hui, huh);
                HUI hui2 = huh.A01;
                HUH.A01(hui2, huh);
                HUH.A00(hui2, huh);
                C1071451m c1071451m = huu.A00;
                if (c1071451m != null) {
                    c1071451m.A00();
                }
                list2.clear();
                list3.clear();
                huu.A04.postDelayed(huu.A0A, 100L);
            }
        } catch (Exception e) {
            e.initCause(this.A01);
            throw e;
        }
    }
}
