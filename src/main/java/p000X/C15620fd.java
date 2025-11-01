package p000X;

import android.app.Activity;
import android.app.ActivityThread;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.util.ArrayMap;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.0fd */
/* loaded from: classes.dex */
public final class C15620fd {
    public static C15620fd A0F;
    public static final C09990Nr A0G = C09990Nr.A00("ActivityThreadHelper");
    public static final Object A0H = AnonymousClass001.A0S();
    public static volatile boolean A0I;
    public ActivityThread A00;
    public Handler A01;
    public C15610fc A02;
    public C17140ji A03;
    public Class A04;
    public Class A05;
    public Field A06;
    public Field A07;
    public Field A08;
    public Field A09;
    public Field A0A;
    public Method A0B;
    public Method A0C;
    public Method A0D;
    public boolean A0E;

    public Object A01(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        try {
            ActivityThread activityThread = this.A00;
            Method method = this.A0D;
            if (method != null && activityThread != null) {
                return method.invoke(activityThread, iBinder);
            }
            C15610fc c15610fc = this.A02;
            if (c15610fc != null) {
                return c15610fc.A00.get(iBinder);
            }
            throw AnonymousClass001.A0P("Don't know how to get ActivityClientRecord from token");
        } catch (Exception e) {
            A0G.A0C(e, "Could not get ActivityClientRecord info for token %s", iBinder);
            return null;
        }
    }

    public boolean A02(IBinder iBinder, AbstractC15740fp abstractC15740fp, Object obj) throws IllegalAccessException, IllegalArgumentException {
        Object obj2;
        if (obj != null) {
            Field field = this.A07;
            Field field2 = this.A06;
            Field field3 = this.A08;
            if (field != null || field2 != null || field3 != null) {
                if (field != null) {
                    try {
                        obj2 = field.get(obj);
                    } catch (ClassCastException | IllegalAccessException e) {
                        A0G.A0C(e, "Couldn't get ActivityInfo for %s", abstractC15740fp);
                        return false;
                    }
                } else {
                    obj2 = null;
                }
                ActivityInfo activityInfo = (ActivityInfo) obj2;
                Activity activity = (Activity) (field2 != null ? field2.get(obj) : null);
                Object obj3 = field3 != null ? field3.get(obj) : null;
                abstractC15740fp.A06 = obj;
                abstractC15740fp.A03 = iBinder;
                abstractC15740fp.A02 = activityInfo;
                abstractC15740fp.A00 = activity;
                abstractC15740fp.A01 = (Intent) obj3;
                return true;
            }
            C09990Nr.A02(A0G, "Couldn't get activity info from client record since we were missing some fields");
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x0111 A[Catch: NoSuchMethodException -> 0x0115, all -> 0x01a4, TRY_LEAVE, TryCatch #9 {NoSuchMethodException -> 0x0115, blocks: (B:147:0x010b, B:149:0x0111), top: B:191:0x010b, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x011d A[Catch: all -> 0x01a4, PHI: r0
      0x011d: PHI (r0v24 java.lang.reflect.Method) = (r0v23 java.lang.reflect.Method), (r0v40 java.lang.reflect.Method), (r0v40 java.lang.reflect.Method) binds: [B:151:0x0116, B:148:0x010f, B:149:0x0111] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {, blocks: (B:105:0x000a, B:107:0x000e, B:109:0x0036, B:111:0x003a, B:112:0x004b, B:116:0x0052, B:118:0x0058, B:119:0x0060, B:120:0x0067, B:122:0x0079, B:123:0x007c, B:126:0x0089, B:128:0x0097, B:139:0x00c5, B:140:0x00e1, B:141:0x00f1, B:143:0x00f7, B:146:0x0103, B:147:0x010b, B:149:0x0111, B:152:0x011d, B:153:0x0133, B:155:0x013b, B:156:0x013e, B:158:0x0146, B:175:0x0193, B:159:0x014f, B:162:0x0160, B:164:0x016a, B:165:0x016d, B:167:0x0175, B:169:0x017f, B:174:0x018e, B:171:0x0186, B:161:0x0159, B:151:0x0116, B:145:0x00fc, B:177:0x019a, B:129:0x00a5, B:130:0x00ac, B:136:0x00b2, B:138:0x00bf, B:125:0x0080, B:113:0x004d, B:114:0x004f), top: B:184:0x000a, inners: #0, #3, #4, #5, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x013b A[Catch: Exception -> 0x0158, all -> 0x01a4, TryCatch #5 {Exception -> 0x0158, blocks: (B:153:0x0133, B:155:0x013b, B:156:0x013e, B:158:0x0146, B:159:0x014f), top: B:189:0x0133, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0146 A[Catch: Exception -> 0x0158, all -> 0x01a4, TryCatch #5 {Exception -> 0x0158, blocks: (B:153:0x0133, B:155:0x013b, B:156:0x013e, B:158:0x0146, B:159:0x014f), top: B:189:0x0133, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x014f A[Catch: Exception -> 0x0158, all -> 0x01a4, TRY_LEAVE, TryCatch #5 {Exception -> 0x0158, blocks: (B:153:0x0133, B:155:0x013b, B:156:0x013e, B:158:0x0146, B:159:0x014f), top: B:189:0x0133, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C15620fd A00(C17140ji c17140ji) {
        C15620fd c15620fd;
        Method methodA09;
        Class[] clsArr;
        Method methodA092;
        C09990Nr c09990Nr;
        Handler handler;
        Field fieldA07;
        Handler handler2;
        Object obj;
        if (A0I) {
            return A0F;
        }
        synchronized (A0H) {
            if (!A0I) {
                C15620fd c15620fd2 = new C15620fd();
                c15620fd2.A00 = null;
                c15620fd2.A02 = null;
                c15620fd2.A0D = null;
                c15620fd2.A04 = null;
                c15620fd2.A06 = null;
                c15620fd2.A07 = null;
                c15620fd2.A08 = null;
                c15620fd2.A0C = null;
                c15620fd2.A0B = null;
                c15620fd2.A09 = null;
                c15620fd2.A0A = null;
                c15620fd2.A01 = null;
                c15620fd2.A05 = null;
                c15620fd2.A0E = false;
                c15620fd2.A03 = c17140ji;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (AbstractC15630fe.A00) {
                    ActivityThread activityThreadA00 = AbstractC17070ja.A00();
                    if (activityThreadA00 == null) {
                        C09990Nr.A02(A0G, "Could not find ActivityThread");
                    } else {
                        Class<?> cls = activityThreadA00.getClass();
                        c15620fd2.A00 = activityThreadA00;
                        boolean z = false;
                        try {
                            Method methodA093 = C17140ji.A09(EnumC17120jf.A02, cls, null, "getActivityClient", IBinder.class);
                            if (methodA093 != null) {
                                methodA093.setAccessible(true);
                            }
                            c15620fd2.A0D = methodA093;
                        } catch (NoSuchMethodException e) {
                            A0G.A04("Could not get getActivityClient method.", e);
                            c15620fd2.A0D = null;
                        }
                        try {
                            obj = AnonymousClass002.A0C(EnumC17120jf.A02, cls, null, "mActivities").get(activityThreadA00);
                        } catch (ClassCastException | IllegalAccessException | NoSuchFieldException e2) {
                            C09990Nr c09990Nr2 = A0G;
                            c09990Nr2.A04("Could not get mActivities field. Not fatal.", e2);
                            c15620fd2.A02 = null;
                            if (c15620fd2.A0D == null) {
                                C09990Nr.A02(c09990Nr2, "Could not get activities (IBinder token to activity info) field.");
                            }
                        }
                        if (obj == null) {
                            throw new ClassCastException("A null obj cannot be a map");
                        }
                        C15610fc c15610fc = new C15610fc();
                        c15610fc.A00 = (ArrayMap) obj;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c15620fd2.A02 = c15610fc;
                        try {
                            EnumC17120jf enumC17120jf = EnumC17120jf.A02;
                            Class clsA0J = c17140ji.A0J(enumC17120jf, "android.app.ActivityThread$ActivityClientRecord");
                            c15620fd2.A04 = clsA0J;
                            c15620fd2.A06 = AnonymousClass002.A0C(enumC17120jf, clsA0J, null, "activity");
                            c15620fd2.A07 = AnonymousClass002.A0C(enumC17120jf, c15620fd2.A04, null, "activityInfo");
                            c15620fd2.A08 = c17140ji.A0O(enumC17120jf, c15620fd2.A04, "intent");
                            Class[] clsArr2 = new Class[0];
                            try {
                                methodA09 = C17140ji.A09(enumC17120jf, c15620fd2.A04, null, "getStateString", clsArr2);
                            } catch (NoSuchMethodException e3) {
                                Arrays.toString(clsArr2);
                                e3.getMessage();
                                methodA09 = null;
                            }
                            if (methodA09 != null) {
                                methodA09.setAccessible(true);
                                c15620fd2.A0C = methodA09;
                                clsArr = new Class[0];
                                try {
                                    methodA092 = C17140ji.A09(enumC17120jf, c15620fd2.A04, null, "getLifecycleState", clsArr);
                                } catch (NoSuchMethodException e4) {
                                    Arrays.toString(clsArr);
                                    e4.getMessage();
                                    methodA092 = null;
                                }
                                if (methodA092 == null) {
                                    methodA092.setAccessible(true);
                                    c15620fd2.A0B = methodA092;
                                    c15620fd2.A09 = c17140ji.A0O(enumC17120jf, c15620fd2.A04, "paused");
                                    c15620fd2.A0A = c17140ji.A0O(enumC17120jf, c15620fd2.A04, "stopped");
                                    try {
                                        fieldA07 = C17140ji.A07(null, cls, null, "mH");
                                        if (fieldA07 != null) {
                                            fieldA07.setAccessible(true);
                                        }
                                        handler2 = (Handler) fieldA07.get(activityThreadA00);
                                    } catch (Exception e5) {
                                        e = e5;
                                        c09990Nr = A0G;
                                        c09990Nr.A04("Could not get ActivityThread Handler from field mH.", e);
                                    }
                                    if (handler2 == null) {
                                        Class<?> cls2 = handler2.getClass();
                                        c15620fd2.A01 = handler2;
                                        c15620fd2.A05 = cls2;
                                        z = true;
                                        c15620fd2.A0E = z;
                                        A0F = c15620fd2;
                                    } else {
                                        c09990Nr = A0G;
                                        C09990Nr.A02(c09990Nr, "Got a null ActivityThread Handler mH. Trying next way.");
                                        e = null;
                                        try {
                                            Method methodA094 = C17140ji.A09(null, cls, null, "getHandler", new Class[0]);
                                            if (methodA094 != null) {
                                                methodA094.setAccessible(true);
                                            }
                                            handler = (Handler) methodA094.invoke(activityThreadA00, null);
                                        } catch (Exception e6) {
                                            c09990Nr.A04("Could not get ActivityThread Handler from method getHandler.", e6);
                                            if (e == null) {
                                                e = e6;
                                            }
                                        }
                                        if (handler != null) {
                                            Class<?> cls3 = handler.getClass();
                                            c15620fd2.A01 = handler;
                                            c15620fd2.A05 = cls3;
                                            z = true;
                                            c15620fd2.A0E = z;
                                            A0F = c15620fd2;
                                        } else {
                                            C09990Nr.A02(c09990Nr, "Got a null ActivityThread Handler from ActivityThread.getHandler.");
                                            c09990Nr.A05("Could not init ActivityThread Handler links via any method", e);
                                            c15620fd2.A0E = z;
                                            A0F = c15620fd2;
                                        }
                                    }
                                } else {
                                    c15620fd2.A0B = methodA092;
                                    c15620fd2.A09 = c17140ji.A0O(enumC17120jf, c15620fd2.A04, "paused");
                                    c15620fd2.A0A = c17140ji.A0O(enumC17120jf, c15620fd2.A04, "stopped");
                                    fieldA07 = C17140ji.A07(null, cls, null, "mH");
                                    if (fieldA07 != null) {
                                    }
                                    handler2 = (Handler) fieldA07.get(activityThreadA00);
                                    if (handler2 == null) {
                                    }
                                }
                            } else {
                                c15620fd2.A0C = methodA09;
                                clsArr = new Class[0];
                                methodA092 = C17140ji.A09(enumC17120jf, c15620fd2.A04, null, "getLifecycleState", clsArr);
                                if (methodA092 == null) {
                                }
                            }
                        } catch (Exception e7) {
                            A0G.A06("Could not get critical ActivityClientRecord links ", e7);
                        }
                    }
                } else {
                    A0G.A08("Android %d is not currently supported", Integer.valueOf(Build.VERSION.SDK_INT));
                }
                A0I = true;
            }
            c15620fd = A0F;
        }
        return c15620fd;
    }
}
