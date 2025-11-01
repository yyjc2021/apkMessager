package p000X;

import android.app.ActivityThread;
import android.os.Build;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import redex.C$StoreFenceHelper;

/* renamed from: X.0fn */
/* loaded from: classes.dex */
public final class C15720fn {
    public static C15720fn A0C;
    public static final C09990Nr A0D = C09990Nr.A00("ClientTranLifecycleHelper");
    public static final Object A0E = AnonymousClass001.A0S();
    public static volatile boolean A0F;
    public ActivityThread A00;
    public Parcelable.Creator A01;
    public C15620fd A02;
    public C15790fu A03;
    public C17140ji A04;
    public Class A05;
    public Class A06;
    public Object A07;
    public Method A08;
    public Method A09;
    public Method A0A;
    public Method A0B;

    public Parcelable A01(Parcel parcel) throws ClassNotFoundException {
        Parcelable parcelable;
        if (parcel == null) {
            return null;
        }
        parcel.enforceInterface("android.app.IApplicationThread");
        try {
            Parcelable.Creator creator = this.A01;
            if (creator == null) {
                A0D.A07("Cannot get the ClientTransaction obj since we are missing the CREATOR inst", new Object[0]);
                parcelable = null;
            } else {
                parcelable = (Parcelable) parcel.readTypedObject(creator);
            }
        } catch (ClassCastException e) {
            C09990Nr.A01(6, A0D.A01, "Trouble reading a client transaction object from the given parcel.", e, 0);
            parcelable = null;
        }
        if (parcelable != null) {
            return parcelable;
        }
        A0D.A08("Can't create a client transaction obj from the given data since we don't know how to parse it", new Object[0]);
        return null;
    }

    public static C15720fn A00(C17140ji c17140ji) {
        C15720fn c15720fn;
        AnonymousClass066.A00(c17140ji);
        if (A0F) {
            return A0C;
        }
        synchronized (A0E) {
            if (A0F) {
                c15720fn = A0C;
            } else {
                C15620fd c15620fdA00 = C15620fd.A00(c17140ji);
                if (c15620fdA00 != null) {
                    C15720fn c15720fn2 = new C15720fn();
                    c15720fn2.A00 = null;
                    c15720fn2.A06 = null;
                    c15720fn2.A0A = null;
                    c15720fn2.A09 = null;
                    c15720fn2.A01 = null;
                    c15720fn2.A05 = null;
                    c15720fn2.A08 = null;
                    c15720fn2.A04 = c17140ji;
                    c15720fn2.A02 = c15620fdA00;
                    C15790fu c15790fu = new C15790fu();
                    c15790fu.A01 = c17140ji;
                    c15790fu.A00 = c15620fdA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c15720fn2.A03 = c15790fu;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (AbstractC15630fe.A00) {
                        ActivityThread activityThreadA00 = AbstractC17070ja.A00();
                        c15720fn2.A00 = activityThreadA00;
                        if (activityThreadA00 == null) {
                            C09990Nr.A02(A0D, "Could not find ActivityThread");
                        } else {
                            try {
                                EnumC17120jf enumC17120jf = EnumC17120jf.A00;
                                Class clsA0J = c17140ji.A0J(enumC17120jf, "android.app.servertransaction.ActivityLifecycleItem");
                                c15720fn2.A05 = clsA0J;
                                Method methodA09 = C17140ji.A09(enumC17120jf, clsA0J, Integer.TYPE, "getTargetState", new Class[0]);
                                if (methodA09 != null) {
                                    methodA09.setAccessible(true);
                                }
                                c15720fn2.A08 = methodA09;
                                Class clsA0J2 = c17140ji.A0J(enumC17120jf, "android.app.servertransaction.ClientTransaction");
                                c15720fn2.A06 = clsA0J2;
                                Method methodA092 = C17140ji.A09(enumC17120jf, clsA0J2, c15720fn2.A05, "getLifecycleStateRequest", new Class[0]);
                                if (methodA092 != null) {
                                    methodA092.setAccessible(true);
                                }
                                c15720fn2.A0A = methodA092;
                                Method methodA093 = C17140ji.A09(enumC17120jf, c15720fn2.A06, IBinder.class, "getActivityToken", new Class[0]);
                                if (methodA093 != null) {
                                    methodA093.setAccessible(true);
                                }
                                c15720fn2.A09 = methodA093;
                                Parcelable.Creator creator = (Parcelable.Creator) AnonymousClass002.A0C(enumC17120jf, c15720fn2.A06, null, "CREATOR").get(null);
                                c15720fn2.A01 = creator;
                                if (creator == null) {
                                    A0D.A08("Failed getting servertransaction links because Parcelable CREATOR field for %s was null.", c15720fn2.A06.getName());
                                } else {
                                    Class cls = c15720fn2.A06;
                                    AnonymousClass066.A00(cls);
                                    try {
                                        Method methodA094 = C17140ji.A09(enumC17120jf, cls, null, "getCallbacks", new Class[0]);
                                        if (methodA094 != null) {
                                            methodA094.setAccessible(true);
                                        }
                                        c15720fn2.A0B = methodA094;
                                        c17140ji.A0J(enumC17120jf, "android.app.servertransaction.TransactionExecutorHelper");
                                        Class clsA0J3 = c17140ji.A0J(enumC17120jf, "android.app.servertransaction.TransactionExecutor");
                                        Field fieldA0C = AnonymousClass002.A0C(enumC17120jf, clsA0J3, null, "mHelper");
                                        Method methodA095 = C17140ji.A09(enumC17120jf, activityThreadA00.getClass(), clsA0J3, "getTransactionExecutor", new Class[0]);
                                        if (methodA095 != null) {
                                            methodA095.setAccessible(true);
                                        }
                                        Object objInvoke = methodA095.invoke(activityThreadA00, null);
                                        if (objInvoke == null) {
                                            C09990Nr.A02(A0D, "Got a null TransactionExecutor via ActivityThread.getTransactionExecutor()");
                                        } else {
                                            Object obj = fieldA0C.get(objInvoke);
                                            c15720fn2.A07 = obj;
                                            if (obj == null) {
                                                C09990Nr.A02(A0D, "Got a null TransactionExecutorHelper via TransactionExecutor.mHelper");
                                            }
                                        }
                                    } catch (Exception e) {
                                        A0D.A0C(e, "Could not get additional servertransaction lifecycle links", new Object[0]);
                                    }
                                    A0C = c15720fn2;
                                }
                            } catch (Exception e2) {
                                A0D.A0C(e2, "Could not get critical servertransaction links", new Object[0]);
                            }
                            c15720fn = A0C;
                        }
                    } else {
                        A0D.A08("Android %d is not currently supported", Integer.valueOf(Build.VERSION.SDK_INT));
                    }
                }
                A0F = true;
                c15720fn = A0C;
            }
        }
        return c15720fn;
    }
}
