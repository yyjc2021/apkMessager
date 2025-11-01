package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.media.attachment.Kaleidoscope;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.3vl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC84203vl {
    public static final C0SN A02 = new C0SN(0);
    public static final Object A04 = new Object();
    public static final C0SN A03 = new C0SN(0);
    public static final Object A05 = new Object();
    public static final C84213vm A00 = C84213vm.A06;
    public static volatile InterfaceC50849OfL A08 = new C84253vq();
    public static final C06A A01 = new C06A(0);
    public static final HashMap A07 = new HashMap();
    public static final Object A06 = new Object();

    public static Bundle A00(Intent intent) {
        Bundle bundle = null;
        if (intent != null) {
            try {
                Bundle bundleExtra = intent.getBundleExtra("surface_bundle");
                if (bundleExtra != null) {
                    return bundleExtra;
                }
                Bundle extras = intent.getExtras();
                if (extras != null && extras.containsKey("surface_bundle")) {
                    bundle = extras.getBundle("surface_bundle");
                    return bundle;
                }
            } catch (RuntimeException e) {
                ((C0NH) C272118f.A01(65727)).softReport("navigation", StringFormatUtil.formatStrLocaleSafe("Error parsing parcel, hitting exception %s", e.toString()), e);
                return bundle;
            }
        }
        return null;
    }

    public static O0T A01(Context context, Intent intent, Bundle bundle, AbstractC120455m1 abstractC120455m1) {
        C92174Sq c92174SqA00;
        int i;
        int i2;
        Context applicationContext = context;
        C1279160u.A00();
        try {
            AbstractC120455m1 abstractC120455m1A03 = A03(applicationContext, intent, bundle, abstractC120455m1);
            A07(abstractC120455m1A03);
            C84213vm c84213vm = A00;
            synchronized (c84213vm.A03) {
                try {
                    c92174SqA00 = C84213vm.A00(c84213vm, abstractC120455m1A03);
                    String strA0E = abstractC120455m1A03.A0E();
                    C118935ir c118935ir = C118935ir.A03;
                    synchronized (c118935ir.A02) {
                        c118935ir.A01.remove(strA0E);
                    }
                    c84213vm.A02.remove(strA0E);
                } catch (Throwable th) {
                    throw th;
                }
            }
            boolean z = c92174SqA00.A01;
            O0T o0t = c92174SqA00.A00;
            if (z) {
                if (o0t != null) {
                    if (!c92174SqA00.A02) {
                        InterfaceC164817mo interfaceC164817mo = o0t.A0S;
                        interfaceC164817mo.Cp7(o0t);
                        c84213vm.A05.C0h();
                        Context applicationContext2 = applicationContext;
                        Object objA02 = abstractC120455m1A03.A02("ignore_context_check");
                        if ((objA02 instanceof Boolean) && AnonymousClass001.A1U(objA02)) {
                            applicationContext2 = applicationContext.getApplicationContext();
                        }
                        C46135Lrp c46135Lrp = new C46135Lrp(applicationContext2);
                        c46135Lrp.A00 = 0;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        int iMakeMeasureSpec = -1;
                        int iMakeMeasureSpec2 = -1;
                        AbstractC49534NqB abstractC49534NqBA0C = abstractC120455m1A03.A0C(c46135Lrp);
                        InterfaceC50849OfL interfaceC50849OfL = c84213vm.A05;
                        Activity activityA03 = NMh.A03(applicationContext);
                        if (activityA03 != null) {
                            int iA00 = abstractC120455m1A03.A00;
                            if (iA00 == -1) {
                                iA00 = NMh.A00(activityA03);
                            }
                            int iA01 = NMh.A01(activityA03, abstractC120455m1A03);
                            int iA02 = NMh.A02(activityA03, abstractC120455m1A03, iA00);
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iA01, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iA02, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                        }
                        O0T o0t2 = new O0T(interfaceC50849OfL, abstractC49534NqBA0C, c46135Lrp, null, abstractC120455m1A03, interfaceC164817mo, iMakeMeasureSpec2, iMakeMeasureSpec);
                        o0t.A05();
                        o0t.A04();
                        o0t = o0t2;
                    }
                    if (AbstractC139986gr.A00(abstractC120455m1A03, 0L) != 0) {
                        c84213vm.A04.A06(abstractC120455m1A03);
                    } else {
                        c84213vm.A04.A07(abstractC120455m1A03);
                    }
                    Object objA022 = abstractC120455m1A03.A02("ignore_context_check");
                    if ((!(objA022 instanceof Boolean) || !AnonymousClass001.A1U(objA022)) && !o0t.A06(applicationContext)) {
                        c84213vm.A05.AQK(abstractC120455m1A03, "SurfaceManager_wrong_context");
                        c84213vm.A05.C0g();
                        C1279160u.A00();
                        int i3 = o0t.A06.A00;
                        Object objA023 = abstractC120455m1A03.A02("ignore_context_check");
                        if ((objA023 instanceof Boolean) && AnonymousClass001.A1U(objA023)) {
                            applicationContext = applicationContext.getApplicationContext();
                        }
                        C46135Lrp c46135Lrp2 = new C46135Lrp(applicationContext);
                        c46135Lrp2.A00 = i3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        o0t.A0S.Cp7(o0t);
                        InterfaceC164817mo interfaceC164817mo2 = o0t.A0S;
                        AbstractC49534NqB abstractC49534NqBA0C2 = abstractC120455m1A03.A0C(c46135Lrp2);
                        synchronized (o0t.A09) {
                            i = o0t.A0P;
                            i2 = o0t.A0O;
                        }
                        InterfaceC50849OfL interfaceC50849OfL2 = o0t.A04;
                        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                        o0t = new O0T(interfaceC50849OfL2, abstractC49534NqBA0C2, c46135Lrp2, o0t.A07, abstractC120455m1A03, interfaceC164817mo2, View.MeasureSpec.makeMeasureSpec(i2, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), iMakeMeasureSpec3);
                        C1279160u.A00();
                    }
                }
                return o0t;
            }
            if (o0t != null) {
                c84213vm.A01(o0t.A0R, false);
            }
            C82663sU c82663sUA03 = c84213vm.A04.A03(new C1279360w(applicationContext, abstractC120455m1A03), abstractC120455m1A03);
            Object obj = c82663sUA03.A00;
            C06D.A02(obj);
            InterfaceC164817mo interfaceC164817mo3 = (InterfaceC164817mo) obj;
            Object obj2 = c82663sUA03.A01;
            C06D.A02(obj2);
            if (AnonymousClass001.A1U(obj2)) {
                interfaceC164817mo3.ATL(0);
            }
            Context applicationContext3 = applicationContext;
            Object objA024 = abstractC120455m1A03.A02("ignore_context_check");
            if ((objA024 instanceof Boolean) && AnonymousClass001.A1U(objA024)) {
                applicationContext3 = applicationContext.getApplicationContext();
            }
            C46135Lrp c46135Lrp3 = new C46135Lrp(applicationContext3);
            c46135Lrp3.A00 = 0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            int iMakeMeasureSpec4 = -1;
            int iMakeMeasureSpec5 = -1;
            AbstractC49534NqB abstractC49534NqBA0C3 = abstractC120455m1A03.A0C(c46135Lrp3);
            InterfaceC50849OfL interfaceC50849OfL3 = c84213vm.A05;
            Activity activityA032 = NMh.A03(applicationContext);
            if (activityA032 != null) {
                int iA002 = abstractC120455m1A03.A00;
                if (iA002 == -1) {
                    iA002 = NMh.A00(activityA032);
                }
                int iA012 = NMh.A01(activityA032, abstractC120455m1A03);
                int iA022 = NMh.A02(activityA032, abstractC120455m1A03, iA002);
                iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(iA012, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                iMakeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(iA022, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
            }
            o0t = new O0T(interfaceC50849OfL3, abstractC49534NqBA0C3, c46135Lrp3, null, abstractC120455m1A03, interfaceC164817mo3, iMakeMeasureSpec5, iMakeMeasureSpec4);
            return o0t;
        } catch (Throwable th2) {
            throw th2;
        } finally {
            C1279160u.A00();
        }
    }

    public static AbstractC120455m1 A02(Context context, Intent intent) {
        AbstractC120455m1 abstractC120455m1A04;
        try {
            Bundle bundleA00 = A00(intent);
            if (bundleA00 == null || ((abstractC120455m1A04 = A04(context, bundleA00)) != null && Boolean.TRUE.equals(abstractC120455m1A04.A02("disable_props_from_intent")))) {
                return null;
            }
            return abstractC120455m1A04;
        } catch (AssertionError e) {
            ((C0NH) C272118f.A01(65727)).DBI("navigation", StringFormatUtil.formatStrLocaleSafe("Error parsing parcel, hitting exception %s", e.toString()));
            return null;
        }
    }

    public static AbstractC120455m1 A03(Context context, Intent intent, Bundle bundle, AbstractC120455m1 abstractC120455m1) {
        AbstractC120455m1 abstractC120455m1A04;
        Bundle bundleA00 = A00(intent);
        AbstractC120455m1 abstractC120455m12 = null;
        AbstractC120455m1 abstractC120455m1A042 = bundleA00 != null ? A04(context, bundleA00) : null;
        if (!abstractC120455m1.equals(abstractC120455m1A042) || abstractC120455m1A042 == null) {
            if (bundle != null && (abstractC120455m1A04 = A04(context, bundle)) != null && abstractC120455m1A04.equals(abstractC120455m1)) {
                abstractC120455m12 = abstractC120455m1A04;
            }
            abstractC120455m1A042 = abstractC120455m12;
        }
        return !abstractC120455m1.equals(abstractC120455m1A042) ? abstractC120455m1 : abstractC120455m1A042;
    }

    public static AbstractC120455m1 A04(Context context, Bundle bundle) throws SecurityException {
        Context baseContext;
        if (bundle.containsKey("surface_bundle")) {
            bundle = bundle.getBundle("surface_bundle");
        }
        Class cls = (Class) bundle.getSerializable("surface_prop_class");
        Bundle bundle2 = bundle.getBundle("surface_props_bundle");
        if (cls == null || bundle2 == null) {
            return null;
        }
        try {
            Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
            if (declaredConstructors.length == 0) {
                throw AnonymousClass001.A0P("More than one private constructors found");
            }
            Constructor<?> constructor = declaredConstructors[0];
            constructor.setAccessible(true);
            AbstractC120455m1 abstractC120455m1A0D = ((AbstractC120455m1) (constructor.getParameterTypes().length == 0 ? constructor.newInstance(null) : constructor.newInstance(context))).A0D(context, bundle2);
            Activity activityA03 = NMh.A03(context);
            int iA00 = 0;
            if (activityA03 != null && !activityA03.isFinishing() && (baseContext = activityA03.getBaseContext()) != null && baseContext.getApplicationContext() != null) {
                iA00 = NMh.A00(activityA03);
            }
            abstractC120455m1A0D.A00 = bundle.getInt("surface_height_offset", iA00);
            return abstractC120455m1A0D;
        } catch (IllegalAccessException e) {
            throw AnonymousClass001.A0P(e.getMessage());
        } catch (InstantiationException unused) {
            throw AnonymousClass001.A0P("SurfaceProps cannot be created from a private constructor with no parameter");
        } catch (InvocationTargetException e2) {
            throw new IllegalStateException(e2.getCause());
        }
    }

    public static void A05(Context context, InterfaceC162807jP interfaceC162807jP, InterfaceC164817mo interfaceC164817mo, C4N1 c4n1) {
        if (interfaceC164817mo != null) {
            C120445m0 c120445m0 = new C120445m0(new C1279360w(context, c4n1), new C1281761v(), AbstractC29461Jl.A02());
            c120445m0.A02 = new C1281761v();
            c120445m0.A01 = interfaceC164817mo;
            c120445m0.A04 = new AtomicInteger(0);
            c120445m0.A03 = new AtomicBoolean(false);
            c120445m0.A00 = interfaceC162807jP;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c120445m0.A01.D1s(c120445m0);
            synchronized (A06) {
                A01.put(c4n1, c120445m0);
            }
        }
    }

    public static void A06(Context context, InterfaceC162807jP interfaceC162807jP, C4N1 c4n1, long j) {
        InterfaceC164817mo interfaceC164817moA05;
        boolean z;
        C92174Sq c92174SqA00;
        O0T o0t;
        if (A0A(c4n1)) {
            return;
        }
        final C84213vm c84213vm = A00;
        C1279160u.A00();
        try {
            C84223vn c84223vn = c84213vm.A03;
            synchronized (c84223vn) {
                try {
                    C84233vo c84233vo = c84213vm.A04;
                    interfaceC164817moA05 = null;
                    if (c84233vo.A08(c4n1) != null) {
                        C118815if c118815ifA06 = c84233vo.A06(c4n1);
                        boolean z2 = true;
                        if (c118815ifA06 != null) {
                            interfaceC164817moA05 = c118815ifA06.A03;
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!(c4n1 instanceof AbstractC120455m1) || (o0t = (c92174SqA00 = C84213vm.A00(c84213vm, (AbstractC120455m1) c4n1)).A00) == null) {
                            z2 = false;
                        } else if (c92174SqA00.A01) {
                            interfaceC164817moA05 = o0t.A0S;
                        }
                        if (interfaceC164817moA05 != null) {
                            interfaceC164817moA05.ATL(3);
                            if (z) {
                                c84233vo.A0A(context, c4n1, j);
                            }
                            if (z2) {
                                final AbstractC120455m1 abstractC120455m1 = (AbstractC120455m1) c4n1;
                                if (j >= 0) {
                                    final String strA0E = abstractC120455m1.A0E();
                                    synchronized (c84223vn) {
                                        try {
                                            if (c84213vm.A02.containsKey(strA0E)) {
                                                C118935ir c118935ir = C118935ir.A03;
                                                synchronized (c118935ir.A02) {
                                                    C06A c06a = c118935ir.A01;
                                                    c06a.put(strA0E, Integer.valueOf(((Integer) c06a.getOrDefault(strA0E, 0)).intValue() + 1));
                                                }
                                                c84213vm.A00.postDelayed(new Runnable() { // from class: X.4Xy
                                                    public static final String __redex_internal_original_name = "SurfaceDataCache$1";

                                                    @Override // java.lang.Runnable
                                                    public void run() {
                                                        int iIntValue;
                                                        C118935ir c118935ir2 = C118935ir.A03;
                                                        String str = strA0E;
                                                        synchronized (c118935ir2.A02) {
                                                            C06A c06a2 = c118935ir2.A01;
                                                            iIntValue = ((Integer) c06a2.getOrDefault(str, 0)).intValue() - 1;
                                                            if (iIntValue == 0) {
                                                                c06a2.remove(str);
                                                            } else if (iIntValue >= 1) {
                                                                c06a2.put(str, Integer.valueOf(iIntValue));
                                                            }
                                                        }
                                                        if (iIntValue == 0) {
                                                            C84213vm c84213vm2 = c84213vm;
                                                            List list = C84213vm.A07;
                                                            c84213vm2.A05.C0f();
                                                            c84213vm2.A02(str);
                                                        }
                                                    }
                                                }, j);
                                            }
                                        } finally {
                                        }
                                    }
                                }
                            }
                        } else {
                            interfaceC164817moA05 = c84233vo.A05(context, c4n1, j);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C1279160u.A00();
            A05(context, interfaceC162807jP, interfaceC164817moA05, c4n1);
        } catch (Throwable th2) {
            C1279160u.A00();
            throw th2;
        }
    }

    public static void A07(C4N1 c4n1) {
        synchronized (A04) {
            A02.remove(c4n1);
        }
        synchronized (A05) {
            A03.remove(c4n1);
        }
    }

    public static void A08(C4N1 c4n1) {
        C120445m0 c120445m0;
        if (A0A(c4n1)) {
            return;
        }
        synchronized (A06) {
            C06A c06a = A01;
            c120445m0 = (C120445m0) c06a.get(c4n1);
            c06a.remove(c4n1);
        }
        if (c120445m0 != null) {
            c120445m0.A01.Cp7(c120445m0);
        }
        A00.A01(c4n1, true);
    }

    public static boolean A09(Context context, InterfaceC162807jP interfaceC162807jP, C4N1 c4n1, long j) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (A0A(c4n1)) {
            return false;
        }
        ReqContext reqContextA04 = C03H.A04("Navigation.prefetch", ReqContextTypeResolver.resolveName("data_fetch"));
        try {
            try {
                C82663sU c82663sUA02 = A00.A04.A02(context, c4n1, j);
                C1279160u.A00();
                A05(context, interfaceC162807jP, (InterfaceC164817mo) c82663sUA02.A00, c4n1);
                boolean zEquals = Boolean.TRUE.equals(c82663sUA02.A01);
                if (reqContextA04 == null) {
                    return zEquals;
                }
                reqContextA04.close();
                return zEquals;
            } finally {
                C1279160u.A00();
            }
        } catch (Throwable th) {
            if (reqContextA04 != null) {
                try {
                    reqContextA04.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static boolean A0A(C4N1 c4n1) {
        boolean zContains;
        synchronized (A04) {
            zContains = A02.contains(c4n1);
        }
        return zContains;
    }
}
