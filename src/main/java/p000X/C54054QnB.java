package p000X;

import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.greenrobot.eventbus.android.AndroidComponentsImpl;
import redex.C$StoreFenceHelper;

/* renamed from: X.QnB, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54054QnB {
    public static volatile C54054QnB A0H;
    public final ThreadLocal A00;
    public final Map A01;
    public final Map A02;
    public final Map A03;
    public final ExecutorService A04;
    public final RWY A05;
    public final RWZ A06;
    public final InterfaceC55846Rqt A07;
    public final Rl5 A08;
    public final InterfaceC55779RpF A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public static final QWK A0G = new QWK();
    public static final Map A0F = AnonymousClass001.A0w();

    public C54054QnB() {
        HandlerC51364Ork handlerC51364Ork;
        QWK qwk = A0G;
        this.A00 = new C55205RcT(this);
        AndroidComponentsImpl androidComponentsImpl = AndroidComponentsImpl.A02;
        this.A07 = androidComponentsImpl != null ? androidComponentsImpl.A00 : new C55136Rar();
        this.A02 = AnonymousClass001.A0w();
        this.A03 = AnonymousClass001.A0w();
        this.A01 = AbstractC50863Ofy.A15();
        Rl5 rl5 = androidComponentsImpl != null ? androidComponentsImpl.A01 : null;
        this.A08 = rl5;
        if (rl5 != null) {
            handlerC51364Ork = new HandlerC51364Ork(Looper.getMainLooper());
            handlerC51364Ork.A01 = this;
            handlerC51364Ork.A00 = 10;
            handlerC51364Ork.A02 = new QPP();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            handlerC51364Ork = null;
        }
        this.A09 = handlerC51364Ork;
        RWZ rwz = new RWZ();
        rwz.A00 = this;
        rwz.A01 = new QPP();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A06 = rwz;
        RWY rwy = new RWY();
        rwy.A00 = this;
        rwy.A01 = new QPP();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = rwy;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0C = true;
        this.A0B = true;
        this.A0E = true;
        this.A0D = true;
        this.A0A = true;
        this.A04 = qwk.A00;
    }

    public static C54054QnB A00() {
        C54054QnB c54054QnB;
        C54054QnB c54054QnB2 = A0H;
        if (c54054QnB2 != null) {
            return c54054QnB2;
        }
        synchronized (C54054QnB.class) {
            c54054QnB = A0H;
            if (c54054QnB == null) {
                c54054QnB = new C54054QnB();
                A0H = c54054QnB;
            }
        }
        return c54054QnB;
    }

    private void A01(Object obj, C52823Pu2 c52823Pu2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            c52823Pu2.A01.A03.invoke(c52823Pu2.A00, obj);
        } catch (IllegalAccessException e) {
            throw AbstractC50863Ofy.A0h(C18M.A00(871), e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            boolean z = obj instanceof C52628PqZ;
            boolean z2 = this.A0C;
            if (z) {
                if (z2) {
                    InterfaceC55846Rqt interfaceC55846Rqt = this.A07;
                    Level level = Level.SEVERE;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("SubscriberExceptionEvent subscriber ");
                    sbA0k.append(c52823Pu2.A00.getClass());
                    interfaceC55846Rqt.Bew(level, AnonymousClass001.A0e(" threw an exception", sbA0k), cause);
                    C52628PqZ c52628PqZ = (C52628PqZ) obj;
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("Initial event ");
                    sbA0k2.append(c52628PqZ.A00);
                    sbA0k2.append(" caused exception in ");
                    interfaceC55846Rqt.Bew(level, AnonymousClass001.A0b(c52628PqZ.A01, sbA0k2), c52628PqZ.A02);
                    return;
                }
                return;
            }
            if (z2) {
                InterfaceC55846Rqt interfaceC55846Rqt2 = this.A07;
                Level level2 = Level.SEVERE;
                StringBuilder sbA0k3 = AnonymousClass001.A0k();
                AnonymousClass001.A1D(obj, "Could not dispatch event: ", sbA0k3);
                sbA0k3.append(" to subscribing class ");
                interfaceC55846Rqt2.Bew(level2, AnonymousClass001.A0b(c52823Pu2.A00.getClass(), sbA0k3), cause);
            }
            if (this.A0E) {
                Object obj2 = c52823Pu2.A00;
                C52628PqZ c52628PqZ2 = new C52628PqZ();
                c52628PqZ2.A03 = this;
                c52628PqZ2.A02 = cause;
                c52628PqZ2.A00 = obj;
                c52628PqZ2.A01 = obj2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A05(c52628PqZ2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0037, code lost:
    
        if (r0 != null) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A02(Object obj, C52823Pu2 c52823Pu2, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        InterfaceC55779RpF interfaceC55779RpF;
        ThreadMode threadMode = c52823Pu2.A01.A04;
        int iOrdinal = threadMode.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    interfaceC55779RpF = this.A09;
                } else if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        throw C18P.A0d(threadMode, "Unknown thread mode: ", AnonymousClass001.A0k());
                    }
                    this.A05.ARe(obj, c52823Pu2);
                    return;
                } else if (z) {
                    this.A06.ARe(obj, c52823Pu2);
                    return;
                }
            } else if (!z) {
                interfaceC55779RpF = this.A09;
                interfaceC55779RpF.ARe(obj, c52823Pu2);
                return;
            }
        }
        A01(obj, c52823Pu2);
    }

    public static void A03(List list, Class[] clsArr) {
        for (Class cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                A03(list, cls.getInterfaces());
            }
        }
    }

    private boolean A04(Class cls, Object obj, QK4 qk4) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = (CopyOnWriteArrayList) this.A02.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C52823Pu2 c52823Pu2 = (C52823Pu2) it.next();
            qk4.A00 = obj;
            qk4.A01 = c52823Pu2;
            try {
                A02(obj, c52823Pu2, qk4.A02);
            } finally {
                qk4.A00 = null;
                qk4.A01 = null;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(Object obj) {
        boolean z;
        boolean zA04;
        List list;
        QK4 qk4 = (QK4) this.A00.get();
        List list2 = qk4.A04;
        list2.add(obj);
        if (qk4.A03) {
            return;
        }
        if (this.A08 != null) {
            z = Looper.getMainLooper() == Looper.myLooper();
        }
        qk4.A02 = z;
        qk4.A03 = true;
        while (true) {
            try {
                if (list2.isEmpty()) {
                    return;
                }
                Object objRemove = list2.remove(0);
                Class cls = objRemove.getClass();
                if (this.A0A) {
                    Map map = A0F;
                    synchronized (map) {
                        List listA0y = AbstractC44810L6p.A0y(cls, map);
                        list = listA0y;
                        if (listA0y == null) {
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            for (Class superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                                arrayListA0t.add(superclass);
                                A03(arrayListA0t, superclass.getInterfaces());
                            }
                            map.put(cls, arrayListA0t);
                            list = arrayListA0t;
                        }
                    }
                    int size = list.size();
                    zA04 = false;
                    for (int i = 0; i < size; i++) {
                        zA04 |= A04((Class) list.get(i), objRemove, qk4);
                    }
                } else {
                    zA04 = A04(cls, objRemove, qk4);
                }
                if (!zA04) {
                    if (this.A0B) {
                        this.A07.Bev(Level.FINE, AnonymousClass001.A0Z(cls, "No subscribers registered for event ", AnonymousClass001.A0k()));
                    }
                    if (this.A0D && cls != C52510Poc.class && cls != C52628PqZ.class) {
                        C52510Poc c52510Poc = new C52510Poc();
                        c52510Poc.A01 = this;
                        c52510Poc.A00 = objRemove;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        A05(c52510Poc);
                    }
                }
            } finally {
                qk4.A03 = false;
                qk4.A02 = false;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A06(Object obj) {
        Object value;
        QX6 qx6;
        Method[] methods;
        Subscribe subscribe;
        try {
            if (Class.forName("android.os.Looper").getDeclaredMethod("getMainLooper", null).invoke(null, null) != null) {
                try {
                    Class.forName("org.greenrobot.eventbus.android.AndroidComponentsImpl");
                } catch (ClassNotFoundException unused) {
                    throw AnonymousClass001.A0T("It looks like you are using EventBus on Android, make sure to add the \"eventbus\" Android library to your dependencies.");
                }
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
        }
        Class<?> cls = obj.getClass();
        Map map = QD4.A00;
        List listA0y = AbstractC44810L6p.A0y(cls, map);
        List<QQ0> list = listA0y;
        if (listA0y == null) {
            QX6[] qx6Arr = QD4.A01;
            synchronized (qx6Arr) {
                int i = 0;
                while (true) {
                    qx6 = qx6Arr[i];
                    if (qx6 != null) {
                        qx6Arr[i] = null;
                        break;
                    }
                    i++;
                    if (i >= 4) {
                        qx6 = new QX6();
                        break;
                    }
                }
            }
            qx6.A00 = cls;
            Class<?> superclass = cls;
            qx6.A01 = false;
            while (superclass != null) {
                try {
                    try {
                        methods = superclass.getDeclaredMethods();
                    } catch (LinkageError e) {
                        throw new C55172Rbl(AbstractC10760Rg.A0Z(AbstractC50864Ofz.A14(qx6.A00, "Could not inspect methods of "), ". Please make this class visible to EventBus annotation processor to avoid reflection."), e);
                    }
                } catch (Throwable unused3) {
                    methods = qx6.A00.getMethods();
                    qx6.A01 = true;
                }
                for (Method method : methods) {
                    int modifiers = method.getModifiers();
                    if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                        Class<?>[] parameterTypes = method.getParameterTypes();
                        if (parameterTypes.length == 1 && (subscribe = (Subscribe) method.getAnnotation(Subscribe.class)) != null) {
                            Class<?> cls2 = parameterTypes[0];
                            Map map2 = qx6.A04;
                            Object objPut = map2.put(cls2, method);
                            if (objPut == null) {
                                ThreadMode threadMode = subscribe.threadMode();
                                List list2 = qx6.A03;
                                int iPriority = subscribe.priority();
                                boolean zSticky = subscribe.sticky();
                                QQ0 qq0 = new QQ0();
                                qq0.A03 = method;
                                qq0.A04 = threadMode;
                                qq0.A01 = cls2;
                                qq0.A00 = iPriority;
                                qq0.A05 = zSticky;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                list2.add(qq0);
                            } else {
                                if (objPut instanceof Method) {
                                    if (!QX6.A00(cls2, (Method) objPut, qx6)) {
                                        throw AbstractC50863Ofy.A0g();
                                    }
                                    map2.put(cls2, qx6);
                                }
                                if (QX6.A00(cls2, method, qx6)) {
                                }
                            }
                        }
                    }
                }
                if (!qx6.A01) {
                    superclass = qx6.A00.getSuperclass();
                    qx6.A00 = superclass;
                    String name = superclass.getName();
                    if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.") || name.startsWith("androidx.")) {
                    }
                }
                qx6.A00 = null;
                break;
            }
            List list3 = qx6.A03;
            ArrayList arrayListA0v = AnonymousClass001.A0v(list3);
            list3.clear();
            qx6.A04.clear();
            qx6.A05.clear();
            qx6.A02.setLength(0);
            qx6.A00 = null;
            qx6.A01 = false;
            synchronized (qx6Arr) {
                int i2 = 0;
                while (true) {
                    if (qx6Arr[i2] == null) {
                        qx6Arr[i2] = qx6;
                        break;
                    } else {
                        i2++;
                        if (i2 >= 4) {
                            break;
                        }
                    }
                }
            }
            if (arrayListA0v.isEmpty()) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Subscriber ");
                sbA0k.append(cls);
                throw new C55172Rbl(AnonymousClass001.A0e(" and its super classes have no public methods with the @Subscribe annotation", sbA0k));
            }
            map.put(cls, arrayListA0v);
            list = arrayListA0v;
        }
        synchronized (this) {
            for (QQ0 qq02 : list) {
                Class cls3 = qq02.A01;
                C52823Pu2 c52823Pu2 = new C52823Pu2();
                c52823Pu2.A00 = obj;
                c52823Pu2.A01 = qq02;
                boolean z = true;
                c52823Pu2.A02 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Map map3 = this.A02;
                CopyOnWriteArrayList copyOnWriteArrayListA16 = (CopyOnWriteArrayList) map3.get(cls3);
                if (copyOnWriteArrayListA16 == null) {
                    copyOnWriteArrayListA16 = AbstractC50863Ofy.A16();
                    map3.put(cls3, copyOnWriteArrayListA16);
                } else if (copyOnWriteArrayListA16.contains(c52823Pu2)) {
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("Subscriber ");
                    sbA0k2.append(cls);
                    throw new C55172Rbl(AnonymousClass001.A0Z(cls3, " already registered to event ", sbA0k2));
                }
                int size = copyOnWriteArrayListA16.size();
                for (int i3 = 0; i3 <= size; i3++) {
                    if (i3 == size || qq02.A00 > ((C52823Pu2) copyOnWriteArrayListA16.get(i3)).A01.A00) {
                        copyOnWriteArrayListA16.add(i3, c52823Pu2);
                        break;
                    }
                }
                Map map4 = this.A03;
                List listA0y2 = AbstractC44810L6p.A0y(obj, map4);
                if (listA0y2 == null) {
                    listA0y2 = AnonymousClass001.A0t();
                    map4.put(obj, listA0y2);
                }
                listA0y2.add(cls3);
                if (qq02.A05) {
                    boolean z2 = this.A0A;
                    Map map5 = this.A01;
                    if (z2) {
                        Iterator itA12 = AnonymousClass001.A12(map5);
                        while (itA12.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                            if (cls3.isAssignableFrom((Class) entryA13.getKey()) && (value = entryA13.getValue()) != null) {
                                if (this.A08 != null) {
                                    boolean z3 = Looper.getMainLooper() == Looper.myLooper();
                                    A02(value, c52823Pu2, z3);
                                }
                            }
                        }
                    } else {
                        Object obj2 = map5.get(cls3);
                        if (obj2 != null) {
                            if (this.A08 != null && Looper.getMainLooper() != Looper.myLooper()) {
                                z = false;
                            }
                            A02(obj2, c52823Pu2, z);
                        }
                    }
                }
            }
        }
    }

    public synchronized void A07(Object obj) {
        Map map = this.A03;
        List listA0y = AbstractC44810L6p.A0y(obj, map);
        if (listA0y != null) {
            Iterator it = listA0y.iterator();
            while (it.hasNext()) {
                List listA0y2 = AbstractC44810L6p.A0y((Class) it.next(), this.A02);
                if (listA0y2 != null) {
                    int size = listA0y2.size();
                    int i = 0;
                    while (i < size) {
                        C52823Pu2 c52823Pu2 = (C52823Pu2) listA0y2.get(i);
                        if (c52823Pu2.A00 == obj) {
                            c52823Pu2.A02 = false;
                            listA0y2.remove(i);
                            i--;
                            size--;
                        }
                        i++;
                    }
                }
            }
            map.remove(obj);
        } else {
            InterfaceC55846Rqt interfaceC55846Rqt = this.A07;
            Level level = Level.WARNING;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AnonymousClass001.A1D(obj, "Subscriber to unregister was not registered before: ", sbA0k);
            interfaceC55846Rqt.Bev(level, sbA0k.toString());
        }
    }

    public void A08(C53682QWp c53682QWp) {
        Object obj = c53682QWp.A00;
        C52823Pu2 c52823Pu2 = c53682QWp.A02;
        c53682QWp.A00 = null;
        c53682QWp.A02 = null;
        c53682QWp.A01 = null;
        List list = C53682QWp.A03;
        synchronized (list) {
            if (list.size() < 10000) {
                list.add(c53682QWp);
            }
        }
        if (c52823Pu2.A02) {
            A01(obj, c52823Pu2);
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EventBus[indexCount=");
        sbA0k.append(0);
        sbA0k.append(", eventInheritance=");
        sbA0k.append(this.A0A);
        return AnonymousClass001.A0e("]", sbA0k);
    }
}
