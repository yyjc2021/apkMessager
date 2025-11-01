package p000X;

import android.app.ActivityThread;
import android.os.Binder;
import android.os.Build;
import com.facebook.common.activitythreadhook.ActivityThreadBinderHooker$ApplicationThreadBinderHook;
import com.facebook.common.activitythreadhook.IApplicationThreadFactory;
import com.facebook.common.binderhooker.BinderHook;
import java.lang.reflect.Field;
import redex.C$StoreFenceHelper;

/* renamed from: X.0fb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15600fb {
    public static ActivityThread A0A;
    public static Binder A0B;
    public static C15600fb A0C;
    public static final C0Ns A0D;
    public static final C09990Nr A0E;
    public static final Object A0F;
    public static volatile boolean A0G;
    public static volatile boolean A0H;
    public ActivityThreadBinderHooker$ApplicationThreadBinderHook A00;
    public C15620fd A01;
    public C15700fl A02;
    public C15720fn A03;
    public C15790fu A04;
    public IApplicationThreadFactory A05;
    public BinderHook A06;
    public C17140ji A07;
    public Object A08;
    public boolean A09;

    /* JADX WARN: Removed duplicated region for block: B:35:0x0082 A[Catch: all -> 0x00e8, TRY_LEAVE, TryCatch #0 {, blocks: (B:8:0x001b, B:16:0x0028, B:18:0x002c, B:33:0x007c, B:35:0x0082, B:37:0x00a0, B:40:0x00dd, B:42:0x00e2, B:19:0x003e, B:21:0x0046, B:22:0x004e, B:23:0x0052, B:25:0x005a, B:26:0x005d, B:28:0x0065, B:29:0x006d, B:31:0x0072, B:41:0x00e0, B:43:0x00e4, B:44:0x00e6), top: B:49:0x001b, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C15600fb A00(int i, boolean z) throws ClassNotFoundException {
        C15600fb c15600fb;
        Binder binder;
        boolean z2;
        C15600fb c15600fb2;
        if (A0H) {
            return A0C;
        }
        C17140ji c17140jiA01 = C17140ji.A01(i, z);
        AnonymousClass066.A00(c17140jiA01);
        C15620fd c15620fdA00 = C15620fd.A00(c17140jiA01);
        C15720fn c15720fnA00 = C15720fn.A00(c17140jiA01);
        synchronized (A0F) {
            if (A0H) {
                c15600fb = A0C;
            } else {
                if (!(c15720fnA00 != null) || c15620fdA00 == null) {
                    A0G = true;
                } else {
                    if (AbstractC15630fe.A00) {
                        ActivityThread activityThreadA00 = AbstractC17070ja.A00();
                        A0A = activityThreadA00;
                        if (activityThreadA00 == null) {
                            C09990Nr.A02(A0E, "Could not find ActivityThread");
                        } else {
                            try {
                                Field fieldA07 = C17140ji.A07(null, activityThreadA00.getClass(), null, "mAppThread");
                                if (fieldA07 != null) {
                                    fieldA07.setAccessible(true);
                                }
                                binder = (Binder) fieldA07.get(activityThreadA00);
                            } catch (Exception e) {
                                A0E.A0C(e, "Could not get ActivityThread Binder mAppThread", new Object[0]);
                            }
                            if (binder == null) {
                                C09990Nr.A02(A0E, "Got a null ActivityThread Binder mAppThread.");
                            } else {
                                A0B = binder;
                                z2 = true;
                                A0G = !z2;
                                if (z2) {
                                    c15600fb2 = null;
                                } else {
                                    c15600fb2 = new C15600fb();
                                    c15600fb2.A08 = AnonymousClass001.A0S();
                                    c15600fb2.A09 = false;
                                    c15600fb2.A07 = c17140jiA01;
                                    c15600fb2.A01 = c15620fdA00;
                                    c15600fb2.A03 = c15720fnA00;
                                    C15790fu c15790fu = new C15790fu();
                                    c15790fu.A01 = c17140jiA01;
                                    c15790fu.A00 = c15620fdA00;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c15600fb2.A04 = c15790fu;
                                    IApplicationThreadFactory iApplicationThreadFactoryA00 = IApplicationThreadFactory.A00(c17140jiA01);
                                    AnonymousClass066.A00(iApplicationThreadFactoryA00);
                                    c15600fb2.A05 = iApplicationThreadFactoryA00;
                                    C15700fl c15700fl = new C15700fl(c15620fdA00, c15720fnA00, c15790fu, c17140jiA01, "AppThread Binder Codes");
                                    c15700fl.A00 = c15600fb2;
                                    c15700fl.A01 = c15720fnA00;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c15600fb2.A02 = c15700fl;
                                    ActivityThreadBinderHooker$ApplicationThreadBinderHook activityThreadBinderHooker$ApplicationThreadBinderHook = new ActivityThreadBinderHooker$ApplicationThreadBinderHook();
                                    int iA03 = C0DX.A03(678242368);
                                    activityThreadBinderHooker$ApplicationThreadBinderHook.A00 = new C15590fY(activityThreadBinderHooker$ApplicationThreadBinderHook);
                                    activityThreadBinderHooker$ApplicationThreadBinderHook.A01 = c15700fl;
                                    C0DX.A09(-239022467, iA03);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c15600fb2.A00 = activityThreadBinderHooker$ApplicationThreadBinderHook;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                }
                                A0C = c15600fb2;
                            }
                        }
                    } else {
                        A0E.A08("Android %d is not currently supported", Integer.valueOf(Build.VERSION.SDK_INT));
                    }
                    z2 = false;
                    A0G = !z2;
                    if (z2) {
                    }
                    A0C = c15600fb2;
                }
                A0H = true;
                c15600fb = A0C;
            }
        }
        return c15600fb;
    }

    static {
        C09990Nr c09990NrA00 = C09990Nr.A00("ActivityThreadBinderHooker");
        A0E = c09990NrA00;
        A0F = AnonymousClass001.A0S();
        C0Ns c0Ns = c09990NrA00.A00;
        if (c0Ns == null) {
            synchronized (c09990NrA00) {
                c0Ns = c09990NrA00.A00;
                if (c0Ns == null) {
                    c0Ns = new C0Ns(c09990NrA00.A01);
                    c09990NrA00.A00 = c0Ns;
                }
            }
        }
        A0D = c0Ns;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005f A[Catch: all -> 0x0089, TryCatch #0 {, blocks: (B:14:0x0015, B:16:0x0019, B:18:0x001d, B:47:0x0079, B:21:0x0026, B:23:0x002d, B:25:0x0031, B:28:0x003b, B:30:0x0043, B:31:0x0048, B:33:0x004e, B:38:0x005b, B:40:0x005f, B:44:0x0069, B:50:0x0082, B:51:0x0088, B:36:0x0055, B:49:0x007b), top: B:55:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0066  */
    /* JADX WARN: Type inference failed for: r0v16, types: [com.facebook.common.binderhooker.BinderHook] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A01() {
        boolean z;
        BinderHook binderHook;
        boolean z2;
        if (this.A09) {
            BinderHook binderHook2 = this.A06;
            return binderHook2 != null && binderHook2.isHooked();
        }
        synchronized (this.A08) {
            if (this.A09) {
                BinderHook binderHook3 = this.A06;
                if (binderHook3 != null) {
                    z2 = true;
                    if (!binderHook3.isHooked()) {
                        z2 = false;
                    }
                }
            } else {
                this.A09 = true;
                if (!A0H || A0G) {
                    throw AnonymousClass001.A0P("Must init ActivityThreadBinderHooker first");
                }
                C09990Nr c09990Nr = A0E;
                Binder binder = A0B;
                ActivityThreadBinderHooker$ApplicationThreadBinderHook activityThreadBinderHooker$ApplicationThreadBinderHook = this.A00;
                if (binder == null || activityThreadBinderHooker$ApplicationThreadBinderHook == null) {
                    C09990Nr.A02(c09990Nr, "Cannot hook activity thread binder since it doesn't have the needed binder or binder hook deps");
                } else {
                    ?? A04 = this.A05.A04(binder, activityThreadBinderHooker$ApplicationThreadBinderHook);
                    if (A04 == 0) {
                        C09990Nr.A02(c09990Nr, "Failed creating a wrapped binder hook. Defaulting to normal binder hook");
                    } else {
                        activityThreadBinderHooker$ApplicationThreadBinderHook = A04;
                    }
                    if (AbstractC16290gn.A00(binder, activityThreadBinderHooker$ApplicationThreadBinderHook) != null) {
                        this.A06 = activityThreadBinderHooker$ApplicationThreadBinderHook;
                        z = true;
                    }
                    binderHook = this.A06;
                    if (binderHook == null) {
                        z2 = binderHook.isHooked();
                        if (!z) {
                            c09990Nr.A08("Failed while hooking ActivityThread binder. Is Hook returned: %s", Boolean.toString(z2));
                        }
                        if (z2 != z) {
                            throw AnonymousClass001.A0P("In an inconsistent hook state");
                        }
                    }
                }
                z = false;
                binderHook = this.A06;
                if (binderHook == null) {
                }
            }
        }
        return z2;
    }
}
