package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.systrace.Systrace;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: X.1Iv */
/* loaded from: classes2.dex */
public final class C29321Iv {
    public final Handler A01;
    public final C273418w A06 = C273518x.A00(65750);
    public final C273418w A07 = C273518x.A00(16494);
    public final C273418w A04 = C273518x.A00(65871);
    public final C273418w A03 = C273518x.A00(16661);
    public final C273418w A05 = C273518x.A00(131091);
    public final C273418w A08 = C273518x.A00(131090);
    public final SparseArray A02 = new SparseArray();
    public final WeakHashMap A0B = new WeakHashMap();
    public SparseBooleanArray A00 = new SparseBooleanArray();
    public final Object A09 = new Object();
    public final Object A0A = new Object();
    public final C0K4 A0C = AnonymousClass016.A00(C0RG.A01, new C61772r7(this, 2));

    /* JADX WARN: Removed duplicated region for block: B:61:0x00f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C29321Iv() {
        Looper mainLooper;
        EnumC275419y enumC275419y;
        long jAxI = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A05.A00.get())).AxI(36592099160490483L);
        if (jAxI == 3) {
            enumC275419y = EnumC275419y.A06;
        } else if (jAxI == 2) {
            enumC275419y = EnumC275419y.A02;
        } else {
            if (jAxI == 1) {
                mainLooper = (Looper) AbstractC272018e.A05(16401);
                this.A01 = new Handler(mainLooper, new C63102tK(this, 0));
                Set set = ((C29331Iw) ((C1IA) this.A04.A00.get()).A01.A00.get()).A00;
                synchronized (this.A0A) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        this.A0B.put((AnonymousClass491) it.next(), true);
                    }
                }
                return;
            }
            mainLooper = Looper.getMainLooper();
            C24750yX.A0C(mainLooper);
            this.A01 = new Handler(mainLooper, new C63102tK(this, 0));
            Set set2 = ((C29331Iw) ((C1IA) this.A04.A00.get()).A01.A00.get()).A00;
            synchronized (this.A0A) {
            }
        }
        HandlerThread handlerThreadA02 = ((C1BC) C272118f.A01(16458)).A02(AbstractC10760Rg.A0Z("critical_path_custom_handler_", enumC275419y.name()), enumC275419y.androidThreadPriority);
        C24750yX.A0C(handlerThreadA02);
        if (!handlerThreadA02.isAlive()) {
            handlerThreadA02.start();
        }
        mainLooper = handlerThreadA02.getLooper();
        C24750yX.A0C(mainLooper);
        this.A01 = new Handler(mainLooper, new C63102tK(this, 0));
        Set set22 = ((C29331Iw) ((C1IA) this.A04.A00.get()).A01.A00.get()).A00;
        synchronized (this.A0A) {
        }
    }

    public static final long A00(C29321Iv c29321Iv, int i) {
        C1IB c1ib = (C1IB) ((C1IA) c29321Iv.A04.A00.get()).A00.A00.get();
        Map map = c1ib.A04;
        Integer numValueOf = Integer.valueOf(i);
        Number number = (Number) map.get(numValueOf);
        if (number != null) {
            return number.longValue();
        }
        C4EG c4eg = (C4EG) c1ib.A03.get(numValueOf);
        long jA07 = C065606s.A07(C06q.A05, c4eg != null ? ((C065606s) ((C1IE) c4eg).A03.invoke()).A00 : C3O9.A00);
        map.put(numValueOf, Long.valueOf(jA07));
        return jA07;
    }

    public static final void A01(C29321Iv c29321Iv, boolean z) {
        SparseBooleanArray sparseBooleanArray;
        Integer num;
        ArrayList arrayList;
        Object obj = c29321Iv.A09;
        synchronized (obj) {
            synchronized (obj) {
                sparseBooleanArray = new SparseBooleanArray();
                SparseArray sparseArray = c29321Iv.A02;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    int iKeyAt = sparseArray.keyAt(i);
                    sparseArray.valueAt(i);
                    sparseBooleanArray.append(iKeyAt, true);
                }
            }
        }
        if (!sparseBooleanArray.equals(c29321Iv.A00)) {
            if (sparseBooleanArray.size() < c29321Iv.A00.size()) {
                num = C0RG.A01;
                break;
            }
            SparseBooleanArray sparseBooleanArray2 = c29321Iv.A00;
            int size2 = sparseBooleanArray2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int iKeyAt2 = sparseBooleanArray2.keyAt(i2);
                sparseBooleanArray2.valueAt(i2);
                if (sparseBooleanArray.indexOfKey(iKeyAt2) < 0) {
                    num = C0RG.A01;
                    break;
                }
            }
            num = C0RG.A00;
        } else {
            num = C0RG.A0C;
        }
        Integer num2 = C0RG.A0C;
        if (num == num2) {
            return;
        }
        c29321Iv.A00 = sparseBooleanArray;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            num2 = C0RG.A01;
        } else {
            if (iIntValue != 1) {
                return;
            }
            if (z) {
                num2 = C0RG.A0N;
            }
        }
        synchronized (c29321Iv.A0A) {
            arrayList = new ArrayList(c29321Iv.A0B.keySet());
        }
        Iterator it = arrayList.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            ((AnonymousClass491) it.next()).Byy(sparseBooleanArray, num2);
        }
    }

    private final boolean A02(int i) {
        C4EG c4eg = (C4EG) ((C1IB) ((C1IA) this.A04.A00.get()).A00.A00.get()).A03.get(Integer.valueOf(i));
        return c4eg != null && ((Boolean) ((C1IE) c4eg).A02.invoke()).booleanValue();
    }

    public String A03() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        synchronized (this.A09) {
            SparseArray sparseArray = this.A02;
            int size = sparseArray.size();
            boolean z = true;
            int i = 0;
            while (i < size) {
                int iKeyAt = sparseArray.keyAt(i);
                sparseArray.valueAt(i);
                if (!z) {
                    sb.append(", ");
                }
                sb.append(iKeyAt);
                i++;
                z = false;
            }
        }
        sb.append("]");
        String string = sb.toString();
        C24750yX.A0C(string);
        return string;
    }

    public void A04(int i) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (A02(i)) {
            synchronized (this.A09) {
                SparseArray sparseArray = this.A02;
                C1UB c1ub = (C1UB) sparseArray.get(i);
                if (c1ub != null) {
                    c1ub.A00 = C273418w.A01(this.A06);
                    Handler handler = this.A01;
                    handler.sendMessageDelayed(Message.obtain(handler, 1, Integer.valueOf(i)), A00(this, i));
                } else {
                    C1UB c1ub2 = new C1UB(((C0Js) this.A06.A00.get()).now());
                    Systrace.A03(8L, "Critical Path Entered", c1ub2.A01);
                    if (sparseArray.size() == 0) {
                        ((QuickPerformanceLogger) this.A07.A00.get()).markerStart(5505191);
                    }
                    sparseArray.put(i, c1ub2);
                    Handler handler2 = this.A01;
                    handler2.sendMessageDelayed(Message.obtain(handler2, 1, Integer.valueOf(i)), A00(this, i));
                    sparseArray.size();
                }
                ((QuickPerformanceLogger) this.A07.A00.get()).markerPoint(5505191, C1UC.A00("enter", i), (String) null);
            }
            A01(this, false);
        }
    }

    public void A05(int i, short s) {
        int i2;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (A02(i)) {
            synchronized (this.A09) {
                SparseArray sparseArray = this.A02;
                C1UB c1ub = (C1UB) sparseArray.get(i);
                if (c1ub != null) {
                    i2 = c1ub.A01;
                    sparseArray.remove(i);
                    sparseArray.size();
                    QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) this.A07.A00.get();
                    String strA00 = C1UC.A00("exit", i);
                    String strA0k = AbstractC10760Rg.A0k(null, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, AbstractC10760Rg.A0V("action_id:", s));
                    C24750yX.A0C(strA0k);
                    quickPerformanceLogger.markerPoint(5505191, strA00, strA0k);
                } else {
                    i2 = -1;
                }
                if (s == 216) {
                    C273418w.A0C(this.A07).markerDrop(5505191);
                    if (sparseArray.size() != 0) {
                        ((C35261ff) C273418w.A0D(this.A03)).A01("android.messenger.perf.critical_path.multiple_paths_dropped");
                    }
                } else if (sparseArray.size() == 0) {
                    ((QuickPerformanceLogger) this.A07.A00.get()).markerEnd(5505191, s);
                }
            }
            if (i2 > 0) {
                Systrace.A05(8L, "Critical Path Entered", i2);
            }
            A01(this, false);
        }
    }

    public boolean A06() {
        boolean z;
        synchronized (this.A09) {
            z = this.A02.size() != 0;
        }
        return z;
    }

    public boolean A07(C4J5 c4j5) {
        synchronized (this.A09) {
            SparseArray sparseArray = this.A02;
            if (sparseArray.size() == 0) {
                return true;
            }
            return ((InterfaceC88584Aw) this.A0C.getValue()).BVC(sparseArray, c4j5);
        }
    }
}
