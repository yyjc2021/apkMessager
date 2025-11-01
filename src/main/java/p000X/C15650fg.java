package p000X;

import android.app.ActivityThread;
import android.os.Handler;
import android.os.Message;
import android.util.SparseArray;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.0fg */
/* loaded from: classes.dex */
public final class C15650fg {
    public static ActivityThread A03;
    public static Handler.Callback A04;
    public static Handler A05;
    public static C15650fg A06;
    public static Field A07;
    public static volatile boolean A0B;
    public static volatile boolean A0C;
    public SparseArray A00;
    public C17140ji A01;
    public Object A02;
    public static final C09990Nr A09 = C09990Nr.A00("ActivityThreadHooker");
    public static final Handler.Callback A08 = new Handler.Callback() { // from class: X.0ff
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) throws ClassNotFoundException {
            List list;
            ArrayList arrayListA0v;
            C15650fg c15650fg = C15650fg.A06;
            if (c15650fg != null) {
                try {
                    if (message == null) {
                        C09990Nr.A02(C15650fg.A09, "Found No msg");
                        return false;
                    }
                    int i = message.what;
                    synchronized (c15650fg.A02) {
                        try {
                            list = (List) c15650fg.A00.get(i);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (list != null) {
                        synchronized (list) {
                            try {
                                arrayListA0v = AnonymousClass001.A0v(list);
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        if (arrayListA0v.size() == 0) {
                            arrayListA0v.size();
                            return false;
                        }
                        arrayListA0v.size();
                        Iterator it = arrayListA0v.iterator();
                        boolean z = true;
                        while (it.hasNext()) {
                            C15530fR c15530fR = ((C15520fQ) it.next()).A00;
                            boolean z2 = C15530fR.A08;
                            c15530fR.A05.A01(null, i, message);
                            z = false;
                        }
                        Handler.Callback callback = C15650fg.A04;
                        return (callback != null ? callback.handleMessage(message) : false) | z;
                    }
                } catch (Error | RuntimeException e) {
                    C09990Nr.A03(C15650fg.A09.A01, "Perform hook for what %d had an error.", e, AnonymousClass001.A1Z(message.what), 6, 0);
                    return false;
                }
            }
            return false;
        }
    };
    public static final Object A0A = AnonymousClass001.A0S();

    /* JADX WARN: Removed duplicated region for block: B:70:0x0028 A[Catch: all -> 0x00a2, TryCatch #3 {, blocks: (B:62:0x000b, B:64:0x000f, B:66:0x0016, B:67:0x001a, B:68:0x001d, B:70:0x0028, B:93:0x009c, B:71:0x003d, B:72:0x0043, B:74:0x004b, B:75:0x004f, B:77:0x0057, B:78:0x005c, B:79:0x005e, B:81:0x006a, B:82:0x006e, B:83:0x0074, B:84:0x0078, B:88:0x0086, B:89:0x008a, B:86:0x0080, B:91:0x008f, B:94:0x009e, B:95:0x00a0), top: B:106:0x000b, inners: #0, #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C15650fg A00(C17140ji c17140ji) {
        Handler handler;
        C09990Nr c09990Nr;
        String str;
        C09990Nr c09990Nr2;
        String str2;
        if (A0C) {
            return A06;
        }
        synchronized (A0A) {
            if (A0C) {
                C15650fg c15650fg = A06;
            } else {
                ActivityThread activityThreadA00 = AbstractC17070ja.A00();
                boolean z = false;
                if (activityThreadA00 == null) {
                    c09990Nr2 = A09;
                    str2 = "Could not find ActivityThread";
                } else {
                    A03 = activityThreadA00;
                    try {
                        Field fieldA07 = C17140ji.A07(null, activityThreadA00.getClass(), null, "mH");
                        if (fieldA07 != null) {
                            fieldA07.setAccessible(true);
                        }
                        handler = (Handler) fieldA07.get(activityThreadA00);
                    } catch (Exception e) {
                        A09.A0C(e, "Could not get ActivityThread Handler mH", new Object[0]);
                    }
                    if (handler == null) {
                        c09990Nr2 = A09;
                        str2 = "Got a null ActivityThread Handler mH";
                    } else {
                        A05 = handler;
                        try {
                            Field fieldA072 = C17140ji.A07(null, Handler.class, Handler.Callback.class, "mCallback");
                            if (fieldA072 != null) {
                                fieldA072.setAccessible(true);
                            }
                            Handler.Callback callback = (Handler.Callback) fieldA072.get(handler);
                            A07 = fieldA072;
                            A04 = callback;
                            try {
                                fieldA072.set(handler, A08);
                                z = true;
                            } catch (ClassCastException | IllegalAccessException e2) {
                                e = e2;
                                c09990Nr = A09;
                                str = "Could not get hook ActivityThread Handler callback";
                                c09990Nr.A05(str, e);
                                A0B = !z;
                                A0C = true;
                                if (!A0B) {
                                }
                                C15650fg c15650fg2 = A06;
                                return c15650fg2;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            c09990Nr = A09;
                            str = "Could not get ActivityThread Handler callback";
                        }
                        A0B = !z;
                        A0C = true;
                        if (!A0B) {
                            C15650fg c15650fg3 = new C15650fg();
                            c15650fg3.A02 = AnonymousClass001.A0S();
                            c15650fg3.A00 = new SparseArray();
                            c15650fg3.A01 = c17140ji;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            A06 = c15650fg3;
                        }
                        C15650fg c15650fg22 = A06;
                    }
                }
                C09990Nr.A02(c09990Nr2, str2);
                A0B = !z;
                A0C = true;
                if (!A0B) {
                }
                C15650fg c15650fg222 = A06;
            }
        }
        return c15650fg222;
    }
}
