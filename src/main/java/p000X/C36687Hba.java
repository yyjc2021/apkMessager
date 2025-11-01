package p000X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC12100Xa;
import p000X.C24750yX;
import p000X.C36687Hba;
import p000X.InterfaceC44569Kyp;
import p000X.K3N;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hba */
/* loaded from: classes8.dex */
public final class C36687Hba {
    public static J8M A00;
    public static InterfaceC44569Kyp A01;
    public static Boolean A02;
    public static final C36687Hba A03 = new C36687Hba();
    public static final ArrayList A04 = AnonymousClass001.A0t();

    @NeverInline
    public static final void A00() {
        J8M j8m = A00;
        if (j8m == null || j8m.A00 != C0RG.A0C) {
            return;
        }
        j8m.A00();
        A00 = null;
    }

    public static final void A01() {
        J8M j8m = A00;
        if (j8m != null) {
            j8m.A00();
        }
    }

    public static final void A02(C118825ig c118825ig) {
        if (A00 == null) {
            C43802Kla c43802Kla = C43802Kla.A00;
            C24750yX.A0G(c43802Kla, 1);
            J8M j8m = new J8M();
            j8m.A02 = c43802Kla;
            j8m.A01 = new C06E();
            j8m.A00 = C0RG.A00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A00 = j8m;
            C42737KJk c42737KJk = new C42737KJk(c118825ig);
            HYP hypA04 = HYL.A04(c118825ig);
            if (hypA04.A0O) {
                return;
            }
            List list = hypA04.A0H;
            synchronized (list) {
                list.add(c42737KJk);
            }
        }
    }

    public final void A03(Context context) {
        Object next;
        C24750yX.A0G(context, 0);
        ArrayList arrayList = A04;
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (C24750yX.areEqual(((InterfaceC44569Kyp) it.next()).AZ5(), context)) {
                    return;
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            InterfaceC44569Kyp interfaceC44569Kyp = (InterfaceC44569Kyp) next;
            if (interfaceC44569Kyp.Abs() == null && C24750yX.areEqual(interfaceC44569Kyp.AZ5(), context)) {
                break;
            }
        }
        InterfaceC44569Kyp interfaceC44569Kyp2 = (InterfaceC44569Kyp) next;
        InterfaceC44569Kyp interfaceC44569Kyp3 = interfaceC44569Kyp2;
        if (interfaceC44569Kyp2 == null) {
            final K3N k3n = new K3N(context);
            arrayList.add(k3n);
            final Activity activityA00 = LBN.A00(context);
            interfaceC44569Kyp3 = k3n;
            if (activityA00 != null) {
                Application application = activityA00.getApplication();
                interfaceC44569Kyp3 = k3n;
                if (application != null) {
                    application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.bloks.foa.screen.registry.BloksNavigationRegistry$findOrRegisterNativeScreen$1
                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityCreated(Activity activity, Bundle bundle) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityDestroyed(Activity activity) {
                            C24750yX.A0G(activity, 0);
                            if (activity.equals(activityA00)) {
                                activity.getApplication().unregisterActivityLifecycleCallbacks(this);
                                ArrayList arrayList2 = C36687Hba.A04;
                                K3N k3n2 = k3n;
                                arrayList2.remove(k3n2);
                                if (C24750yX.areEqual(C36687Hba.A01, k3n2)) {
                                    C36687Hba.A01 = (InterfaceC44569Kyp) AbstractC12100Xa.A0X(arrayList2);
                                }
                            }
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityPaused(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityResumed(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityStarted(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityStopped(Activity activity) {
                        }
                    });
                    interfaceC44569Kyp3 = k3n;
                }
            }
        }
        A01 = interfaceC44569Kyp3;
    }

    public final void A04(Context context, C41737Jmi c41737Jmi, InterfaceC44628Kzm interfaceC44628Kzm, C118825ig c118825ig) {
        A05(context, c41737Jmi, interfaceC44628Kzm, c118825ig, null);
    }

    public final void A05(Context context, C41737Jmi c41737Jmi, InterfaceC44628Kzm interfaceC44628Kzm, C118825ig c118825ig, Integer num) {
        A03(context);
        if (c41737Jmi.A01) {
            A00();
        }
        if (c118825ig != null) {
            Boolean boolValueOf = A02;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(c118825ig.A02.Abr().Abt().DK1());
                A02 = boolValueOf;
            }
            if (boolValueOf == null) {
                throw AnonymousClass001.A0O();
            }
            if (boolValueOf.booleanValue()) {
                A02(c118825ig);
            }
        }
        J8M j8m = A00;
        if (j8m == null || j8m.A00 != C0RG.A00) {
            interfaceC44628Kzm.ASV(context, c118825ig, num);
        } else {
            AbstractC22356AkH.A1V(interfaceC44628Kzm, c41737Jmi, j8m.A01);
        }
    }

    public final void A06(InterfaceC44569Kyp interfaceC44569Kyp) {
        InterfaceC44569Kyp interfaceC44569Kyp2;
        ArrayList arrayList = A04;
        boolean zContains = arrayList.contains(interfaceC44569Kyp);
        if (!zContains) {
            interfaceC44569Kyp.A7V(C36803HdX.A00);
            arrayList.add(interfaceC44569Kyp);
        }
        InterfaceC44569Kyp interfaceC44569Kyp3 = A01;
        A01 = interfaceC44569Kyp;
        if (C24750yX.areEqual(interfaceC44569Kyp3, interfaceC44569Kyp) || !zContains) {
            J8M j8m = A00;
            if (j8m != null) {
                j8m.A01();
                return;
            }
            return;
        }
        int iIndexOf = arrayList.indexOf(interfaceC44569Kyp) + 1;
        if (iIndexOf >= arrayList.size() || (interfaceC44569Kyp2 = (InterfaceC44569Kyp) arrayList.get(iIndexOf)) == null) {
            return;
        }
        interfaceC44569Kyp2.A7V(new K3M(interfaceC44569Kyp));
    }
}
