package p000X;

import android.app.Activity;
import android.app.Fragment;
import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Looper;
import android.view.MotionEvent;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1ZL */
/* loaded from: classes2.dex */
public final class C1ZL {
    public final C0M4 A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final AtomicInteger A05;

    public C1ZL(Context context) {
        this();
        this.A00 = new C27801Bb(context, 65679);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:598:0x0793  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x07a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int A00(C1ZL c1zl, Object obj, String str, Object[] objArr, String[] strArr, int i) throws Throwable {
        C067507v c067507v;
        Runnable runnable;
        C32I c32i;
        C067607w c067607w;
        C067607w c067607w2;
        ComponentCallbacks2 componentCallbacks2;
        int i2 = i;
        int i3 = 0;
        while (i2 < strArr.length && !C24750yX.areEqual(strArr[i2], str)) {
            AbstractC14480df.A01(AbstractC10760Rg.A0Z("StartOp:", c1zl.A05(strArr[i2])));
            String str2 = strArr[i2];
            switch (str2.hashCode()) {
                case -2055010501:
                    if (str2.equals("dispatch_on_destroy_to_listeners")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity, 0);
                        ((C07Y) fbFragmentActivity.A2h()).A0X().A0E();
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case -2013819288:
                    if (str2.equals("schedule_post_destroy_cleanup")) {
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(((C067507v) c1zl.A00.get()).A00, 65552);
                        FbUserSession fbUserSession = C19p.A07;
                        C1BN.A06(interfaceC90234Iy);
                        double dAkJ = ((MobileConfigUnsafeContext) C1CO.A03()).AkJ(73183648569294860L);
                        if (dAkJ > 0.0d) {
                            final WeakReference weakReference = new WeakReference(obj);
                            AnonymousClass001.A09().postDelayed(new Runnable() { // from class: X.0cp
                                public static final String __redex_internal_original_name = "FbFragmentActivityStartOps$schedulePostDestroyCleanup$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    FbFragmentActivity fbFragmentActivity2 = (FbFragmentActivity) weakReference.get();
                                    if (fbFragmentActivity2 != null) {
                                        fbFragmentActivity2.A2r();
                                    }
                                }
                            }, ((long) dAkJ) * 1000);
                        }
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case -1762320095:
                    if (str2.equals("maybe_suppress_activity_restoration")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity2 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity2, 0);
                        fbFragmentActivity2.A2s();
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case -1682917613:
                    if (str2.equals("litho_startup_configuration")) {
                        c1zl.A00.get();
                        ((C28581Fi) C272118f.A01(67726)).A00();
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case -1617060600:
                    if (str2.equals("dispatch_on_resume")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity3 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity3, 0);
                        ((C07Y) fbFragmentActivity3.A2h()).A0X().A0J();
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case -1465119360:
                    if (str2.equals("dispatch_on_post_create")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity4 = (FbFragmentActivity) obj;
                        Bundle bundle = (Bundle) objArr[0];
                        C24750yX.A0G(fbFragmentActivity4, 0);
                        ((C07Y) fbFragmentActivity4.A2h()).A0X().A0W(bundle);
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case -1433626741:
                    if (str2.equals("store_window_size_class")) {
                        c067507v = (C067507v) c1zl.A00.get();
                        final FbFragmentActivity fbFragmentActivity5 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity5, 0);
                        runnable = new Runnable() { // from class: X.0cu
                            public static final String __redex_internal_original_name = "FbFragmentActivityStartOps$storeWindowSizeClassOnPause$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                FbFragmentActivity fbFragmentActivity6 = fbFragmentActivity5;
                                if (fbFragmentActivity6.A3C()) {
                                    fbFragmentActivity6.A37(AbstractC40741qJ.A03(fbFragmentActivity6));
                                }
                            }
                        };
                        InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) C273318u.A05(c067507v.A00, 65552);
                        FbUserSession fbUserSession2 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy2);
                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342947373196593L)) {
                            ((Executor) AbstractC272018e.A05(16428)).execute(runnable);
                        } else {
                            runnable.run();
                        }
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case -1389258160:
                    if (str2.equals("wait_for_init")) {
                        c1zl.A00.get();
                        ((C273618z) C272118f.A01(67309)).A02();
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case -1195050279:
                    if (str2.equals("module_load")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity6 = (FbFragmentActivity) obj;
                        Bundle bundle2 = (Bundle) objArr[0];
                        C24750yX.A0G(fbFragmentActivity6, 0);
                        if (bundle2 != null) {
                            ArrayList<String> stringArrayList = bundle2.getStringArrayList("attached_fragment_names");
                            Set setA0c = ((C07Y) fbFragmentActivity6.A2h()).A0c();
                            if (stringArrayList != null) {
                                setA0c.addAll(stringArrayList);
                            }
                            if (!setA0c.isEmpty()) {
                                C33721cX c33721cX = (C33721cX) C272118f.A01(65646);
                                Iterator it = setA0c.iterator();
                                while (it.hasNext()) {
                                    c33721cX.A00((String) it.next());
                                }
                            }
                        }
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case -937962951:
                    if (str2.equals("background_startup_detector")) {
                        c1zl.A00.get();
                        Activity activity = (Activity) obj;
                        C24750yX.A0G(activity, 0);
                        BackgroundStartupDetector backgroundStartupDetector = BackgroundStartupDetector.backgroundStartupDetector;
                        if (backgroundStartupDetector != null) {
                            backgroundStartupDetector.activityLifecycleCallbacks.onActivityCreated(activity, null);
                        }
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case -854314849:
                    if (str2.equals("call_super_on_destroy")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity7 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity7, 0);
                        fbFragmentActivity7.A2t();
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case -792261050:
                    if (str2.equals("super_on_start")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity8 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity8, 0);
                        fbFragmentActivity8.A2w();
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case -780133505:
                    if (str2.equals("recreate_activity_if_dark_mode_changed")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity9 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity9, 0);
                        C32371Zp c32371ZpA0b = ((C07Y) fbFragmentActivity9.A2h()).A0b();
                        if (fbFragmentActivity9.A2j() == C0RG.A00 && c32371ZpA0b.A05() && c32371ZpA0b.A06() != fbFragmentActivity9.A3D()) {
                            fbFragmentActivity9.A38(c32371ZpA0b.A06());
                            Resources resources = fbFragmentActivity9.getResources();
                            C24750yX.A0F(resources);
                            AbstractC69373Fm.A00(resources);
                            Resources resourcesA0F = C18N.A0F(fbFragmentActivity9.getBaseContext());
                            if (resources != resourcesA0F) {
                                AbstractC69373Fm.A00(resourcesA0F);
                            }
                            Resources resourcesA0F2 = C18N.A0F(fbFragmentActivity9.getApplication());
                            if (resources != resourcesA0F2) {
                                AbstractC69373Fm.A00(resourcesA0F2);
                            }
                            fbFragmentActivity9.recreate();
                        }
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                    break;
                case -685776003:
                    if (str2.equals("recursive_class_loader_fix")) {
                        C067507v c067507v2 = (C067507v) c1zl.A00.get();
                        Bundle bundle3 = (Bundle) objArr[0];
                        if (bundle3 != null) {
                            ClassLoader classLoader = FbFragmentActivity.class.getClassLoader();
                            InterfaceC90234Iy interfaceC90234Iy3 = (InterfaceC90234Iy) C273318u.A05(c067507v2.A00, 65552);
                            FbUserSession fbUserSession3 = C19p.A07;
                            C1BN.A06(interfaceC90234Iy3);
                            if (classLoader == null || !((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339223635951937L)) {
                                bundle3.setClassLoader(classLoader);
                            } else {
                                try {
                                    C3M1.A00(bundle3, C3M1.A00, classLoader, AnonymousClass001.A0x());
                                } catch (Exception e) {
                                    C18960nH.A0Q("BundleUtil", e, "failed to overwrite classloader completely");
                                }
                            }
                        }
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                    break;
                case -384867490:
                    if (str2.equals("set_up_status_bar_overlay")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity10 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity10, 0);
                        if (!fbFragmentActivity10.A3A()) {
                            AbstractC41551rr.A03(fbFragmentActivity10, true);
                        }
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case -364461699:
                    if (str2.equals("call_super_on_stop")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity11 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity11, 0);
                        fbFragmentActivity11.A2x();
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case -339451905:
                    if (str2.equals("cache_window_dimensions")) {
                        c067507v = (C067507v) c1zl.A00.get();
                        final FbFragmentActivity fbFragmentActivity12 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity12, 0);
                        runnable = new Runnable() { // from class: X.0cn
                            public static final String __redex_internal_original_name = "FbFragmentActivityStartOps$cacheWindowDimensions$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                AbstractC40741qJ.A05(fbFragmentActivity12);
                            }
                        };
                        InterfaceC90234Iy interfaceC90234Iy22 = (InterfaceC90234Iy) C273318u.A05(c067507v.A00, 65552);
                        FbUserSession fbUserSession22 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy22);
                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342947373196593L)) {
                        }
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                    break;
                case -21995425:
                    if (str2.equals("super_on_post_create")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity13 = (FbFragmentActivity) obj;
                        Bundle bundle4 = (Bundle) objArr[0];
                        C24750yX.A0G(fbFragmentActivity13, 0);
                        fbFragmentActivity13.A36(bundle4);
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case 214163638:
                    if (str2.equals("error_reporter_setup")) {
                        Object obj2 = c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity14 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity14, 0);
                        String strA0h = AbstractC10760Rg.A0h(obj2.getClass().getSimpleName(), "_FLAG_", obj2.hashCode());
                        fbFragmentActivity14.A2h();
                        C24750yX.A0G(strA0h, 0);
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case 217312300:
                    if (str2.equals("activity_create")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity15 = (FbFragmentActivity) obj;
                        Bundle bundle5 = (Bundle) objArr[0];
                        C24750yX.A0G(fbFragmentActivity15, 0);
                        fbFragmentActivity15.A31(bundle5);
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case 217490284:
                    if (str2.equals("before_activity_create")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity16 = (FbFragmentActivity) obj;
                        Bundle bundle6 = (Bundle) objArr[0];
                        C24750yX.A0G(fbFragmentActivity16, 0);
                        fbFragmentActivity16.A32(bundle6);
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case 257008398:
                    if (str2.equals("fb_activity_listener_activity_create")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity17 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity17, 0);
                        ((C07Y) fbFragmentActivity17.A2h()).A0X().A09();
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case 425889767:
                    if (str2.equals("app_compat_delegate_start")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity18 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity18, 0);
                        AbstractC42013Jtn abstractC42013JtnA2f = fbFragmentActivity18.A2f();
                        if (abstractC42013JtnA2f != null) {
                            abstractC42013JtnA2f.A0P();
                        }
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case 495720157:
                    if (str2.equals("navigation_observer_post_create")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity19 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity19, 0);
                        for (C42341tX c42341tX : ((C07Y) fbFragmentActivity19.A2h()).A0a().A01) {
                            if (c42341tX.A01.A00.get() == C02P.A0D) {
                                C1BN.A0E(fbFragmentActivity19);
                                Object objA0D = C273418w.A0D(c42341tX.A00);
                                C1PD c1pd = (C1PD) objA0D;
                                synchronized (objA0D) {
                                    C32I c32iA00 = C1PD.A00(fbFragmentActivity19, c1pd, fbFragmentActivity19 instanceof InterfaceC83863v3 ? ((InterfaceC83863v3) fbFragmentActivity19).AYw() : null);
                                    Map map = c1pd.A0B;
                                    if (C18P.A1X(fbFragmentActivity19, map)) {
                                        C32I c32i2 = (C32I) C18P.A0f(fbFragmentActivity19, map);
                                        LinkedList linkedList = c1pd.A09;
                                        C24750yX.A0G(linkedList, 0);
                                        int iIndexOf = linkedList.indexOf(c32i2);
                                        for (int i4 = 0; i4 < iIndexOf; i4++) {
                                            Object objRemoveFirst = linkedList.removeFirst();
                                            C24750yX.A0C(objRemoveFirst);
                                            map.remove(Integer.valueOf(((C32I) objRemoveFirst).A00));
                                        }
                                    }
                                    LinkedList linkedList2 = c1pd.A09;
                                    int iIntValue = ((linkedList2.isEmpty() || (c32i = (C32I) linkedList2.peek()) == null || !C24750yX.areEqual(c32iA00.A06, c32i.A06)) ? C0RG.A00 : (c32iA00.A00 == c32i.A00 && C24750yX.areEqual(c32iA00.A0D, c32i.A0D)) ? C0RG.A0C : C0RG.A01).intValue();
                                    if (iIntValue == 0 || iIntValue == 1) {
                                        linkedList2.addFirst(c32iA00);
                                        C18N.A1M(c32iA00, map, c32iA00.A00);
                                    } else {
                                        linkedList2.peek();
                                    }
                                    C1PE c1pe = c1pd.A05;
                                    ImmutableList immutableList = C1PD.A0C;
                                    C24750yX.A0D(immutableList);
                                    if (c1pe.A07(immutableList)) {
                                        c1pe.A05(new C683739s(), immutableList, C1E5.A01);
                                    }
                                }
                            }
                        }
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        continue;
                        AbstractC14480df.A00();
                        i2++;
                    }
                    break;
                case 509715457:
                    if (str2.equals("resume_update_resources")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity20 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity20, 0);
                        ((C07Y) fbFragmentActivity20.A2h()).A0g();
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case 637564211:
                    if (str2.equals("call_delegate_on_destroy")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity21 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity21, 0);
                        AbstractC42013Jtn abstractC42013JtnA2f2 = fbFragmentActivity21.A2f();
                        if (abstractC42013JtnA2f2 != null) {
                            abstractC42013JtnA2f2.A0M();
                            fbFragmentActivity21.A2y();
                        }
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case 682550633:
                    if (str2.equals("call_delegate_on_stop")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity22 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity22, 0);
                        AbstractC42013Jtn abstractC42013JtnA2f3 = fbFragmentActivity22.A2f();
                        if (abstractC42013JtnA2f3 != null) {
                            abstractC42013JtnA2f3.A0Q();
                        }
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case 738103005:
                    if (str2.equals("dispose_disposable_context_helper")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity23 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity23, 0);
                        ((C07Y) fbFragmentActivity23.A2h()).A0d();
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case 749900696:
                    if (str2.equals("super_on_create")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity24 = (FbFragmentActivity) obj;
                        Bundle bundle7 = (Bundle) objArr[0];
                        C24750yX.A0G(fbFragmentActivity24, 0);
                        try {
                            fbFragmentActivity24.A35(bundle7);
                        } catch (Fragment.InstantiationException e2) {
                            InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl("fragment_instantiation_exception", 817904935);
                            interfaceC09250JqACl.A8c("activity_name", AnonymousClass001.A0Y(fbFragmentActivity24));
                            interfaceC09250JqACl.CxF(e2);
                            interfaceC09250JqACl.report();
                            C070909i c070909iA0M = C18O.A0M();
                            Intent intentA08 = AnonymousClass001.A08("android.intent.action.MAIN");
                            intentA08.setPackage(fbFragmentActivity24.getPackageName());
                            intentA08.setComponent(new ComponentName(fbFragmentActivity24.getPackageName(), "com.facebook.katana.LoginActivity"));
                            intentA08.setAction("android.intent.action.MAIN");
                            intentA08.addCategory("android.intent.category.LAUNCHER");
                            c070909iA0M.A0B(fbFragmentActivity24, intentA08);
                        }
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case 750078680:
                    if (str2.equals("before_super_on_create")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity25 = (FbFragmentActivity) obj;
                        Bundle bundle8 = (Bundle) objArr[0];
                        C24750yX.A0G(fbFragmentActivity25, 0);
                        fbFragmentActivity25.A34(bundle8);
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case 863983205:
                    if (str2.equals("androidx_explicit_init")) {
                        c1zl.A00.get();
                        Context context = (Context) obj;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0C(context.getApplicationContext());
                        if (!C24750yX.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                            throw C18N.A0k();
                        }
                        C24750yX.A0C(AbstractC16310gs.A02);
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        continue;
                        AbstractC14480df.A00();
                        i2++;
                    }
                case 1116768532:
                    if (str2.equals("dispatch_on_before_activity_listeners")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity26 = (FbFragmentActivity) obj;
                        Bundle bundle9 = (Bundle) objArr[0];
                        C24750yX.A0G(fbFragmentActivity26, 0);
                        fbFragmentActivity26.A33(bundle9);
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case 1120895896:
                    if (str2.equals("add_on_back_pressed_callback")) {
                        c1zl.A00.get();
                        final FbFragmentActivity fbFragmentActivity27 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity27, 0);
                        if (fbFragmentActivity27.A39()) {
                            fbFragmentActivity27.B3B().A06(new C0RY() { // from class: X.0cm
                                @Override // p000X.C0RY
                                public void A02() {
                                    A04(false);
                                    fbFragmentActivity27.onBackPressed();
                                    A04(true);
                                }

                                {
                                    super(true);
                                }
                            }, fbFragmentActivity27);
                        }
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case 1167768265:
                    if (str2.equals("super_on_resume")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity28 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity28, 0);
                        fbFragmentActivity28.A2v();
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case 1185136672:
                    if (str2.equals("call_overridden_on_activity_destroy")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity29 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity29, 0);
                        if (!((C07Y) fbFragmentActivity29.A2h()).A0m()) {
                            fbFragmentActivity29.A2n();
                        }
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case 1409258875:
                    if (str2.equals("dispatch_listeners_on_pause")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity30 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity30, 0);
                        ((C07Y) fbFragmentActivity30.A2h()).A0X().A0G();
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case 1473210407:
                    if (str2.equals("dispatch_on_start")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity31 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity31, 0);
                        ((C07Y) fbFragmentActivity31.A2h()).A0X().A0M();
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case 1503976512:
                    if (str2.equals("task_description_setup")) {
                        c067507v = (C067507v) c1zl.A00.get();
                        final FbFragmentActivity fbFragmentActivity32 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity32, 0);
                        runnable = new Runnable() { // from class: X.0ct
                            public static final String __redex_internal_original_name = "FbFragmentActivityStartOps$setupTaskDescription$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                C273318u.A04(65677);
                                C24750yX.A0G(C273518x.A01(131140), 1);
                            }
                        };
                        InterfaceC90234Iy interfaceC90234Iy222 = (InterfaceC90234Iy) C273318u.A05(c067507v.A00, 65552);
                        FbUserSession fbUserSession222 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy222);
                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342947373196593L)) {
                        }
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                    break;
                case 1527382873:
                    if (str2.equals("surface_manager_setup")) {
                        C067507v c067507v3 = (C067507v) c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity33 = (FbFragmentActivity) obj;
                        Object obj3 = objArr[0];
                        C24750yX.A0G(fbFragmentActivity33, 0);
                        if (obj3 == null || ((C07Y) fbFragmentActivity33.A2h()).A0c().isEmpty()) {
                            InterfaceC90234Iy interfaceC90234Iy4 = (InterfaceC90234Iy) C273318u.A05(c067507v3.A00, 65552);
                            FbUserSession fbUserSession4 = C19p.A07;
                            ((C07Y) fbFragmentActivity33.A2h()).A0i(C1BN.A06(interfaceC90234Iy4));
                        }
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                    break;
                case 1583258587:
                    if (str2.equals("call_super_on_pause")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity34 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity34, 0);
                        fbFragmentActivity34.A2u();
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case 1591685247:
                    if (str2.equals("fb_bloks_startup_configuration")) {
                        c067507v = (C067507v) c1zl.A00.get();
                        runnable = new Runnable() { // from class: X.0co
                            public static final String __redex_internal_original_name = "FbFragmentActivityStartOps$configureBloks$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                ((C40831qS) C273518x.A01(67658)).A00();
                            }
                        };
                        InterfaceC90234Iy interfaceC90234Iy2222 = (InterfaceC90234Iy) C273318u.A05(c067507v.A00, 65552);
                        FbUserSession fbUserSession2222 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy2222);
                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342947373196593L)) {
                        }
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                    break;
                case 1708135389:
                    if (str2.equals("dispatch_listeners_on_stop")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity35 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity35, 0);
                        ((C07Y) fbFragmentActivity35.A2h()).A0X().A0N();
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case 1861816947:
                    if (str2.equals("configure_orientation_lock")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity36 = (FbFragmentActivity) obj;
                        BaseBundle baseBundle = (BaseBundle) objArr[0];
                        C24750yX.A0G(fbFragmentActivity36, 0);
                        if (fbFragmentActivity36.A3B()) {
                            C33461c4 c33461c4A0Z = ((C07Y) fbFragmentActivity36.A2h()).A0Z();
                            C067607w c067607wA0Y = ((C07Y) fbFragmentActivity36.A2h()).A0Y();
                            Context context2 = c33461c4A0Z.A04;
                            if ((context2 instanceof Activity) && (componentCallbacks2 = (Activity) context2) != null) {
                                c33461c4A0Z.A01 = c067607wA0Y;
                                if (c067607wA0Y.A00()) {
                                    c33461c4A0Z.A03 = true;
                                    C3GJ c3gj = new C3GJ();
                                    LifecycleOwner lifecycleOwner = (LifecycleOwner) componentCallbacks2;
                                    C24750yX.A0G(lifecycleOwner, 1);
                                    c3gj.A00 = AbstractC42681u7.A02(null, AbstractC43031uk.A00(), new C22389Akp(c33461c4A0Z, lifecycleOwner, componentCallbacks2, (InterfaceC09350Kg) null, 33), LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), 2);
                                    c33461c4A0Z.A02 = c3gj;
                                } else {
                                    c33461c4A0Z.A03 = false;
                                }
                            }
                            if ((baseBundle == null || baseBundle.isEmpty()) && (c067607w = c33461c4A0Z.A01) != null) {
                                Context contextA00 = FbInjector.A00();
                                C24750yX.A0C(contextA00);
                                InterfaceC90234Iy interfaceC90234Iy5 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                                FbUserSession fbUserSession5 = C19p.A07;
                                C1BN.A06(interfaceC90234Iy5);
                                if (c067607w.A00.A0J() && (c067607w2 = c33461c4A0Z.A01) != null) {
                                    C07Y c07y = c067607w2.A00;
                                    c07y.A0U().A2q();
                                    c07y.A0h(1);
                                }
                            }
                        }
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                    break;
                case 1866639259:
                    if (str2.equals("fresco_startup_configuration")) {
                        c067507v = (C067507v) c1zl.A00.get();
                        runnable = new Runnable() { // from class: X.0cs
                            public static final String __redex_internal_original_name = "FbFragmentActivityStartOps$setupFrescoConfiguration$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                ((C1c5) C273518x.A01(66025)).A00();
                            }
                        };
                        InterfaceC90234Iy interfaceC90234Iy22222 = (InterfaceC90234Iy) C273318u.A05(c067507v.A00, 65552);
                        FbUserSession fbUserSession22222 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy22222);
                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342947373196593L)) {
                        }
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                    break;
                case 1873962304:
                    if (str2.equals("app_compat_delegate_post_create")) {
                        c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity37 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity37, 0);
                        AbstractC42013Jtn abstractC42013JtnA2f4 = fbFragmentActivity37.A2f();
                        if (abstractC42013JtnA2f4 != null) {
                            abstractC42013JtnA2f4.A0N();
                        }
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                case 1950324992:
                    if (str2.equals("override_animation_for_intent")) {
                        C067507v c067507v4 = (C067507v) c1zl.A00.get();
                        FbFragmentActivity fbFragmentActivity38 = (FbFragmentActivity) obj;
                        C24750yX.A0G(fbFragmentActivity38, 0);
                        InterfaceC90234Iy interfaceC90234Iy6 = (InterfaceC90234Iy) C273318u.A05(c067507v4.A00, 65552);
                        FbUserSession fbUserSession6 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy6);
                        AbstractC41541rq.A01(fbFragmentActivity38, fbFragmentActivity38.getIntent());
                        i3++;
                        AbstractC14480df.A00();
                        i2++;
                    } else {
                        AbstractC14480df.A00();
                        i2++;
                    }
                default:
                    AbstractC14480df.A00();
                    i2++;
            }
        }
        C1HN c1hn = (C1HN) c1zl.A02.A00.get();
        if (i3 != 0) {
            c1hn.A07.getAndAdd(i3);
        }
        return i2;
    }

    public C1ZQ A01(Activity activity, Bundle bundle, C1ZP c1zp) throws Throwable {
        return A04(c1zp, activity, new Object[]{bundle}, true);
    }

    public C1ZQ A02(Activity activity, MotionEvent motionEvent, C1ZP c1zp) throws Throwable {
        return A04(c1zp, activity, new Object[]{motionEvent}, true);
    }

    public C1ZQ A03(Activity activity, C1ZP c1zp) throws Throwable {
        return A04(c1zp, activity, new Object[0], true);
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1ZQ A04(C1ZP c1zp, final Object obj, final Object[] objArr, boolean z) throws Throwable {
        String str;
        AtomicInteger atomicInteger = this.A05;
        final String str2 = c1zp.A00;
        String[] strArr = c1zp.A03;
        ArrayList arrayList = new ArrayList();
        int length = strArr.length;
        for (String str3 : strArr) {
            switch (str3.hashCode()) {
                case -2055010501:
                    str = "dispatch_on_destroy_to_listeners";
                    break;
                case -2013819288:
                    str = "schedule_post_destroy_cleanup";
                    break;
                case -1762320095:
                    str = "maybe_suppress_activity_restoration";
                    break;
                case -1682917613:
                    str = "litho_startup_configuration";
                    break;
                case -1617060600:
                    str = "dispatch_on_resume";
                    break;
                case -1465119360:
                    str = "dispatch_on_post_create";
                    break;
                case -1433626741:
                    str = "store_window_size_class";
                    break;
                case -1389258160:
                    str = "wait_for_init";
                    break;
                case -1195050279:
                    str = "module_load";
                    break;
                case -937962951:
                    str = "background_startup_detector";
                    break;
                case -854314849:
                    str = "call_super_on_destroy";
                    break;
                case -792261050:
                    str = "super_on_start";
                    break;
                case -780133505:
                    str = "recreate_activity_if_dark_mode_changed";
                    break;
                case -685776003:
                    str = "recursive_class_loader_fix";
                    break;
                case -384867490:
                    str = "set_up_status_bar_overlay";
                    break;
                case -364461699:
                    str = "call_super_on_stop";
                    break;
                case -339451905:
                    str = "cache_window_dimensions";
                    break;
                case -21995425:
                    str = "super_on_post_create";
                    break;
                case 214163638:
                    str = "error_reporter_setup";
                    break;
                case 217312300:
                    str = "activity_create";
                    break;
                case 217490284:
                    str = "before_activity_create";
                    break;
                case 257008398:
                    str = "fb_activity_listener_activity_create";
                    break;
                case 425889767:
                    str = "app_compat_delegate_start";
                    break;
                case 495720157:
                    str = "navigation_observer_post_create";
                    break;
                case 509715457:
                    str = "resume_update_resources";
                    break;
                case 637564211:
                    str = "call_delegate_on_destroy";
                    break;
                case 682550633:
                    str = "call_delegate_on_stop";
                    break;
                case 738103005:
                    str = "dispose_disposable_context_helper";
                    break;
                case 749900696:
                    str = "super_on_create";
                    break;
                case 750078680:
                    str = "before_super_on_create";
                    break;
                case 863983205:
                    str = "androidx_explicit_init";
                    break;
                case 1116768532:
                    str = "dispatch_on_before_activity_listeners";
                    break;
                case 1120895896:
                    str = "add_on_back_pressed_callback";
                    break;
                case 1167768265:
                    str = "super_on_resume";
                    break;
                case 1185136672:
                    str = "call_overridden_on_activity_destroy";
                    break;
                case 1409258875:
                    str = "dispatch_listeners_on_pause";
                    break;
                case 1473210407:
                    str = "dispatch_on_start";
                    break;
                case 1503976512:
                    str = "task_description_setup";
                    break;
                case 1527382873:
                    str = "surface_manager_setup";
                    break;
                case 1583258587:
                    str = "call_super_on_pause";
                    break;
                case 1591685247:
                    str = "fb_bloks_startup_configuration";
                    break;
                case 1708135389:
                    str = "dispatch_listeners_on_stop";
                    break;
                case 1861816947:
                    str = "configure_orientation_lock";
                    break;
                case 1866639259:
                    str = "fresco_startup_configuration";
                    break;
                case 1873962304:
                    str = "app_compat_delegate_post_create";
                    break;
                case 1950324992:
                    str = "override_animation_for_intent";
                    break;
                default:
                    arrayList.add(str3);
                    continue;
            }
            if (!str3.equals(str) || FbFragmentActivity.class.isAssignableFrom(obj.getClass())) {
            }
        }
        String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < length; i++) {
        }
        final String[] strArr3 = (String[]) arrayList2.toArray(new String[0]);
        AbstractC14480df.A01(AbstractC10760Rg.A0Z("StartOpSequence:", str2));
        atomicInteger.incrementAndGet();
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) this.A04.A00.get());
        if (strArr3.length != 0) {
            C273418w.A0E(this.A01).execute(new Runnable() { // from class: X.3aF
                public static final String __redex_internal_original_name = "BaseStartOpDispatcherImpl$dispatch$2";

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    C1ZL.A00(this, obj, "run_all_ops", objArr, strArr3, 0);
                }
            });
        }
        if (z) {
            return new C1ZQ(fbUserSessionA06, this, obj, str2, objArr, strArr2);
        }
        A00(this, obj, "run_all_ops", objArr, strArr2, 0);
        AbstractC14480df.A00();
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0007 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A05(String str) {
        switch (str.hashCode()) {
            case -2055010501:
                return str.equals("dispatch_on_destroy_to_listeners") ? "FbFragmentActivityStartOps.dispatchListenerOnDestroy" : str;
            case -2013819288:
                if (str.equals("schedule_post_destroy_cleanup")) {
                    return "FbFragmentActivityStartOps.schedulePostDestroyCleanup";
                }
                break;
            case -1762320095:
                if (str.equals("maybe_suppress_activity_restoration")) {
                    return "FbFragmentActivityStartOps.maybeSuppressActivityRestoration";
                }
                break;
            case -1682917613:
                if (str.equals("litho_startup_configuration")) {
                    return "FbFragmentActivityStartOps.setupLithoConfiguration";
                }
                break;
            case -1617060600:
                if (str.equals("dispatch_on_resume")) {
                    return "FbFragmentActivityStartOps.dispatchOnResume";
                }
                break;
            case -1465119360:
                if (str.equals("dispatch_on_post_create")) {
                    return "FbFragmentActivityStartOps.dispatchOnPostCreateListener";
                }
                break;
            case -1433626741:
                if (str.equals("store_window_size_class")) {
                    return "FbFragmentActivityStartOps.storeWindowSizeClassOnPause";
                }
                break;
            case -1389258160:
                if (str.equals("wait_for_init")) {
                    return "FbFragmentActivityStartOps.waitForInit";
                }
                break;
            case -1195050279:
                if (str.equals("module_load")) {
                    return "FbFragmentActivityStartOps.loadVoltronModulesForFragments";
                }
                break;
            case -937962951:
                if (str.equals("background_startup_detector")) {
                    return "FbFragmentActivityStartOps.letBackgroundStartupDetectorKnowAnActivityIsBeingCreated";
                }
                break;
            case -854314849:
                if (str.equals("call_super_on_destroy")) {
                    return "FbFragmentActivityStartOps.callSuperOnDestroy";
                }
                break;
            case -792261050:
                if (str.equals("super_on_start")) {
                    return "FbFragmentActivityStartOps.callSuperOnStart";
                }
                break;
            case -780133505:
                if (str.equals("recreate_activity_if_dark_mode_changed")) {
                    return "FbFragmentActivityStartOps.recreateActivityIfDarkModeChanged";
                }
                break;
            case -685776003:
                if (str.equals("recursive_class_loader_fix")) {
                    return "FbFragmentActivityStartOps.applyClassLoaderFixToSavedInstanceState";
                }
                break;
            case -384867490:
                if (str.equals("set_up_status_bar_overlay")) {
                    return "FbFragmentActivityStartOps.setUpSystemBarOverlays";
                }
                break;
            case -364461699:
                if (str.equals("call_super_on_stop")) {
                    return "FbFragmentActivityStartOps.callSuperOnStop";
                }
                break;
            case -339451905:
                if (str.equals("cache_window_dimensions")) {
                    return "FbFragmentActivityStartOps.cacheWindowDimensions";
                }
                break;
            case -21995425:
                if (str.equals("super_on_post_create")) {
                    return "FbFragmentActivityStartOps.callSuperOnPostCreate";
                }
                break;
            case 214163638:
                if (str.equals("error_reporter_setup")) {
                    return "FbFragmentActivityStartOps.setupDumpsysErrorReporter";
                }
                break;
            case 217312300:
                if (str.equals("activity_create")) {
                    return "FbFragmentActivityStartOps.dispatchActivityCreate";
                }
                break;
            case 217490284:
                if (str.equals("before_activity_create")) {
                    return "FbFragmentActivityStartOps.dispatchBeforeActivityCreate";
                }
                break;
            case 257008398:
                if (str.equals("fb_activity_listener_activity_create")) {
                    return "FbFragmentActivityStartOps.dispatchActivityListenerOnActivityCreate";
                }
                break;
            case 425889767:
                if (str.equals("app_compat_delegate_start")) {
                    return "FbFragmentActivityStartOps.dispatchAppCompatDelegateOnStart";
                }
                break;
            case 495720157:
                if (str.equals("navigation_observer_post_create")) {
                    return "FbFragmentActivityStartOps.callPostCreateOnNavigationObserver";
                }
                break;
            case 509715457:
                if (str.equals("resume_update_resources")) {
                    return "FbFragmentActivityStartOps.updateFbResourcesOnResume";
                }
                break;
            case 637564211:
                if (str.equals("call_delegate_on_destroy")) {
                    return "FbFragmentActivityStartOps.callAppCompatDelegateOnDestroy";
                }
                break;
            case 682550633:
                if (str.equals("call_delegate_on_stop")) {
                    return "FbFragmentActivityStartOps.callDelegateOnStop";
                }
                break;
            case 738103005:
                if (str.equals("dispose_disposable_context_helper")) {
                    return "FbFragmentActivityStartOps.disposeOfDisposable";
                }
                break;
            case 749900696:
                if (str.equals("super_on_create")) {
                    return "FbFragmentActivityStartOps.callSuperOnCreate";
                }
                break;
            case 750078680:
                if (str.equals("before_super_on_create")) {
                    return "FbFragmentActivityStartOps.callOnBeforeSuperOnCreate";
                }
                break;
            case 863983205:
                if (str.equals("androidx_explicit_init")) {
                    return "FbFragmentActivityStartOps.runAndroidXExplicitInitializer";
                }
                break;
            case 1116768532:
                if (str.equals("dispatch_on_before_activity_listeners")) {
                    return "FbFragmentActivityStartOps.dispatchOnBeforeActivityListeners";
                }
                break;
            case 1120895896:
                if (str.equals("add_on_back_pressed_callback")) {
                    return "FbFragmentActivityStartOps.addOnBackPressedCallback";
                }
                break;
            case 1167768265:
                if (str.equals("super_on_resume")) {
                    return "FbFragmentActivityStartOps.callSuperOnResume";
                }
                break;
            case 1185136672:
                if (str.equals("call_overridden_on_activity_destroy")) {
                    return "FbFragmentActivityStartOps.callOverriddenOnActivityDestroy";
                }
                break;
            case 1409258875:
                if (str.equals("dispatch_listeners_on_pause")) {
                    return "FbFragmentActivityStartOps.dispatchListenerOnPause";
                }
                break;
            case 1473210407:
                if (str.equals("dispatch_on_start")) {
                    return "FbFragmentActivityStartOps.dispatchListenerOnStart";
                }
                break;
            case 1503976512:
                if (str.equals("task_description_setup")) {
                    return "FbFragmentActivityStartOps.setupTaskDescription";
                }
                break;
            case 1527382873:
                if (str.equals("surface_manager_setup")) {
                    return "FbFragmentActivityStartOps.setupSurfaceManager";
                }
                break;
            case 1583258587:
                if (str.equals("call_super_on_pause")) {
                    return "FbFragmentActivityStartOps.callSuperOnPause";
                }
                break;
            case 1591685247:
                if (str.equals("fb_bloks_startup_configuration")) {
                    return "FbFragmentActivityStartOps.configureBloks";
                }
                break;
            case 1708135389:
                if (str.equals("dispatch_listeners_on_stop")) {
                    return "FbFragmentActivityStartOps.dispatchListenerOnStop";
                }
                break;
            case 1861816947:
                if (str.equals("configure_orientation_lock")) {
                    return "FbFragmentActivityStartOps.configureOrientationLock";
                }
                break;
            case 1866639259:
                if (str.equals("fresco_startup_configuration")) {
                    return "FbFragmentActivityStartOps.setupFrescoConfiguration";
                }
                break;
            case 1873962304:
                if (str.equals("app_compat_delegate_post_create")) {
                    return "FbFragmentActivityStartOps.callPostCreateOnAppCompatDelegate";
                }
                break;
            case 1950324992:
                if (str.equals("override_animation_for_intent")) {
                    return "FbFragmentActivityStartOps.overrideAnimationForIntent";
                }
                break;
        }
    }

    public void A06(Activity activity, Bundle bundle, C1ZP c1zp) throws Throwable {
        A04(c1zp, activity, new Object[]{bundle}, false);
    }

    public void A07(Activity activity, C1ZP c1zp) throws Throwable {
        A04(c1zp, activity, new Object[0], false);
    }

    public C1ZL() {
        Context contextA00;
        if (FbInjector.A02 == null) {
            contextA00 = FbInjector.A00();
        } else {
            contextA00 = FbInjector.A02;
        }
        C24750yX.A0C(contextA00);
        this.A04 = C273318u.A01(contextA00, 65552);
        C273418w c273418wA00 = C273318u.A00(66131);
        this.A03 = c273418wA00;
        this.A01 = C273518x.A00(16423);
        this.A02 = C273518x.A00(65883);
        c273418wA00.A00.get();
        this.A03.A00.get();
        this.A05 = new AtomicInteger();
    }
}
