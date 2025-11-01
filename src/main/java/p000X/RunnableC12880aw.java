package p000X;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.os.SystemClock;
import com.facebook.backtrace.NativeBacktrace;
import com.facebook.common.hiddenapis2.ApiExemption;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.0aw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC12880aw implements Runnable {
    public static boolean A01 = false;
    public static final String __redex_internal_original_name = "MessageQueueDoctorConfigurator";
    public C0LM A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v104, types: [X.0bL] */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.0c8] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0ax] */
    /* JADX WARN: Type inference failed for: r1v38, types: [X.0cM, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.0bJ, X.0bh, X.0bk, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [X.0bh, X.0bl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v11, types: [X.0c8] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        Looper mainLooper;
        boolean z;
        C21070r1 c21070r1A07;
        Class<?> cls;
        C13420bo c13420bo;
        Class<?> cls2;
        C12900ay c12900ay;
        Map map;
        C12900ay c12900ay2;
        int iA00;
        if (A01) {
            return;
        }
        A01 = true;
        C0LM c0lm = this.A00;
        AbstractC12780am abstractC12780amA02 = c0lm.A02();
        final AbstractC12800ao abstractC12800aoA06 = c0lm.A06();
        C13130bL.A02 = new C13130bL() { // from class: X.0bU
            {
                this.A01.set(C19510oB.A09());
                C19510oB.A04(new InterfaceC13200bS() { // from class: X.0bT
                    @Override // p000X.InterfaceC13200bS
                    public void BpL() {
                        C13220bU c13220bU = this.A00;
                        if (c13220bU.A01.getAndSet(true)) {
                            return;
                        }
                        List list = c13220bU.A00;
                        synchronized (list) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC13110bJ) it.next()).ARy(true);
                            }
                        }
                    }

                    @Override // p000X.InterfaceC13200bS
                    public void BpQ() {
                        C13220bU c13220bU = this.A00;
                        if (c13220bU.A01.getAndSet(false)) {
                            List list = c13220bU.A00;
                            synchronized (list) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    ((InterfaceC13110bJ) it.next()).ARy(false);
                                }
                            }
                        }
                    }
                }, true);
            }
        };
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (!abstractC12780amA02.A02() || (iA00 = abstractC12780amA02.A00()) < 0 || iA00 > 2) {
            if (abstractC12780amA02.A03()) {
                C13760cN c13760cN = new C13760cN();
                c13760cN.A01 = abstractC12780amA02;
                c13760cN.A00 = -14;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(c13760cN);
            }
            if (abstractC12780amA02.A05()) {
                arrayListA0t.add(C13770cO.A00);
            }
            c0lm.A0A(arrayListA0t);
            Looper mainLooper2 = Looper.getMainLooper();
            Map map2 = C13300bc.A08;
            if (!map2.containsKey(mainLooper2)) {
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                C0LM c0lm2 = this.A00;
                AbstractC12780am abstractC12780amA022 = c0lm2.A02();
                if (abstractC12780amA022.A04()) {
                    AbstractC12840as abstractC12840asA04 = c0lm2.A04();
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    List listA03 = abstractC12840asA04.A03();
                    if (abstractC12840asA04.A0P()) {
                        if (abstractC12840asA04.A08()) {
                            boolean zA0D = abstractC12840asA04.A0D();
                            C13540c0 c13540c0 = new C13540c0(zA0D);
                            arrayListA0t3.add(c13540c0);
                            if (zA0D) {
                                listA03.add(c13540c0);
                            }
                            arrayListA0t3.add(new C13550c1());
                        }
                        if (abstractC12840asA04.A0J()) {
                            arrayListA0t3.add(new C13720cJ());
                        }
                        if (abstractC12840asA04.A0G()) {
                            arrayListA0t3.add(new InterfaceC13520by() { // from class: X.0c6
                                public final MessageQueue A00 = Looper.getMainLooper().getQueue();
                                public final C13190bR A01 = C13190bR.A04;

                                @Override // p000X.InterfaceC13520by
                                public void AEK(AbstractC13570c4 abstractC13570c4, StackTraceElement[] stackTraceElementArr) {
                                    Message message;
                                    int i;
                                    C13190bR c13190bR = this.A01;
                                    if (c13190bR != null) {
                                        MessageQueue messageQueue = this.A00;
                                        synchronized (messageQueue) {
                                            try {
                                                message = (Message) c13190bR.A00.get(messageQueue);
                                            } catch (Throwable unused) {
                                                message = null;
                                            }
                                            i = 0;
                                            while (message != null) {
                                                try {
                                                    message = (Message) c13190bR.A01.get(message);
                                                } catch (Throwable unused2) {
                                                    message = null;
                                                }
                                                i++;
                                            }
                                        }
                                        abstractC13570c4.A00 = i;
                                    }
                                }

                                @Override // p000X.InterfaceC13520by
                                public void DHL() {
                                }

                                @Override // p000X.InterfaceC13520by
                                public String getName() {
                                    return "queue_size";
                                }
                            });
                        }
                        if (abstractC12840asA04.A06()) {
                            C13580c5 c13580c5 = C13580c5.A03;
                            if (c13580c5 == null) {
                                c13580c5 = new C13580c5();
                                C13580c5.A03 = c13580c5;
                            }
                            arrayListA0t3.add(c13580c5);
                        }
                        arrayListA0t3.add(new C13680cF());
                        if (abstractC12840asA04.A09()) {
                            arrayListA0t3.add(new C13640cB());
                        }
                        if (abstractC12840asA04.A0C()) {
                            arrayListA0t3.add(new C13670cE());
                        }
                        if (abstractC12840asA04.A0H()) {
                            arrayListA0t3.add(new C13700cH());
                        }
                        if (abstractC12840asA04.A0I()) {
                            arrayListA0t3.add(new InterfaceC13520by() { // from class: X.0cI
                                public int A00 = -1;

                                @Override // p000X.InterfaceC13520by
                                public void AEK(AbstractC13570c4 abstractC13570c4, StackTraceElement[] stackTraceElementArr) {
                                    if (!(abstractC13570c4 instanceof C13620c9) || this.A00 == -1 || stackTraceElementArr == null || stackTraceElementArr.length == 0) {
                                        return;
                                    }
                                    C13620c9 c13620c9 = (C13620c9) abstractC13570c4;
                                    StackTraceElement stackTraceElement = stackTraceElementArr[0];
                                    if (stackTraceElement.isNativeMethod() && "nSyncAndDrawFrame".equals(stackTraceElement.getMethodName())) {
                                        c13620c9.A0A = NativeBacktrace.getBacktraceNative(this.A00, 32, true, false);
                                    }
                                }

                                @Override // p000X.InterfaceC13520by
                                public void DHL() {
                                    int iA002;
                                    if (this.A00 != -1 || (iA002 = AbstractC103494sh.A00()) < 0) {
                                        return;
                                    }
                                    this.A00 = iA002;
                                }

                                @Override // p000X.InterfaceC13520by
                                public String getName() {
                                    return "render_thread_stack";
                                }
                            });
                        }
                        if (abstractC12840asA04.A0Q() && c0lm2.A08() != null) {
                            InterfaceC24090wu interfaceC24090wuA08 = c0lm2.A08();
                            C13660cD c13660cD = new C13660cD();
                            c13660cD.A00 = interfaceC24090wuA08;
                            interfaceC24090wuA08.A6J(c13660cD);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0t3.add(c13660cD);
                        }
                        if (abstractC12840asA04.A0L()) {
                            arrayListA0t3.add(new InterfaceC13520by() { // from class: X.0c7
                                public final C13100bI A00 = new C13100bI();

                                @Override // p000X.InterfaceC13520by
                                public void AEK(AbstractC13570c4 abstractC13570c4, StackTraceElement[] stackTraceElementArr) {
                                    C13100bI c13100bI = this.A00;
                                    ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                                    C13100bI.A02(c13100bI);
                                    ListIterator listIterator = c13100bI.A00.listIterator();
                                    while (listIterator.hasNext()) {
                                        C13060bE c13060bE = (C13060bE) listIterator.next();
                                        if (c13060bE != null) {
                                            if (c13060bE.A0F.exists()) {
                                                String strA03 = c13060bE.A03();
                                                if (strA03 != null) {
                                                    arrayListA0t4.add(strA03);
                                                }
                                            } else {
                                                c13100bI.A01.remove(Integer.valueOf(c13060bE.A0E));
                                                listIterator.remove();
                                            }
                                        }
                                    }
                                    abstractC13570c4.A0E = arrayListA0t4;
                                }

                                @Override // p000X.InterfaceC13520by
                                public void DHL() {
                                    C13100bI c13100bI = this.A00;
                                    C13100bI.A02(c13100bI);
                                    ListIterator listIterator = c13100bI.A00.listIterator();
                                    while (listIterator.hasNext()) {
                                        C13060bE c13060bE = (C13060bE) listIterator.next();
                                        if (c13060bE != null) {
                                            if (c13060bE.A0F.exists()) {
                                                c13060bE.A04();
                                            } else {
                                                c13100bI.A01.remove(Integer.valueOf(c13060bE.A0E));
                                                listIterator.remove();
                                            }
                                        }
                                    }
                                }

                                @Override // p000X.InterfaceC13520by
                                public String getName() {
                                    return "wholestat";
                                }
                            });
                        }
                        if (abstractC12840asA04.A0B()) {
                            C13650cC c13650cC = new C13650cC();
                            if (c13650cC.A00) {
                                arrayListA0t3.add(c13650cC);
                            }
                        }
                        if (abstractC12840asA04.A0A()) {
                            arrayListA0t3.add(new C0c2());
                        }
                        if (abstractC12840asA04.A0K()) {
                            arrayListA0t3.add(new InterfaceC13520by() { // from class: X.0cK
                                @Override // p000X.InterfaceC13520by
                                public void DHL() {
                                }

                                @Override // p000X.InterfaceC13520by
                                public String getName() {
                                    return "touch";
                                }

                                {
                                    C17210jv c17210jv = C17210jv.A03;
                                    if (c17210jv.A02) {
                                        c17210jv.A00 = this;
                                    }
                                }

                                @Override // p000X.InterfaceC13520by
                                public void AEK(AbstractC13570c4 abstractC13570c4, StackTraceElement[] stackTraceElementArr) {
                                }
                            });
                        }
                        if (abstractC12840asA04.A0E()) {
                            C13630cA c13630cA = new C13630cA();
                            arrayListA0t3.add(c13630cA);
                            listA03.add(c13630cA);
                        }
                        if (abstractC12840asA04.A0F()) {
                            arrayListA0t3.add(new InterfaceC13520by() { // from class: X.0cG
                                public final C3MR A00 = C3MR.A00;

                                @Override // p000X.InterfaceC13520by
                                public void AEK(AbstractC13570c4 abstractC13570c4, StackTraceElement[] stackTraceElementArr) {
                                    if (abstractC13570c4 instanceof C13620c9) {
                                        ((C13620c9) abstractC13570c4).A0D = C3MR.A00();
                                    }
                                }

                                @Override // p000X.InterfaceC13520by
                                public void DHL() {
                                }

                                @Override // p000X.InterfaceC13520by
                                public String getName() {
                                    return "QPLMonitor";
                                }

                                {
                                    C3MR.A01();
                                }
                            });
                        }
                        if (abstractC12840asA04.A05()) {
                            arrayListA0t3.add(new C13530bz());
                        }
                    }
                    AbstractC060404k.A01 = SystemClock.uptimeMillis();
                    ?? r6 = new Object() { // from class: X.0c8
                    };
                    C13290bb c13290bb = new C13290bb();
                    c13290bb.A06 = new LinkedList();
                    c13290bb.A02 = -1L;
                    c13290bb.A05 = "anr_looper_history";
                    c13290bb.A00 = abstractC12840asA04.A01();
                    c13290bb.A03 = abstractC12840asA04.A02();
                    boolean zA0P = abstractC12840asA04.A0P();
                    c13290bb.A08 = zA0P;
                    c13290bb.A01 = abstractC12840asA04.A00();
                    List listA032 = abstractC12840asA04.A03();
                    c13290bb.A07 = listA032;
                    C13150bN c13150bN = C13150bN.A03;
                    Class<?> cls3 = c13150bN.A00;
                    if (cls3 == null) {
                        try {
                            cls2 = Class.forName("android.app.ActivityThread$H");
                            cls3 = cls2;
                        } catch (Throwable unused) {
                            cls2 = null;
                            cls3 = null;
                        }
                        c13150bN.A00 = cls2;
                    }
                    c13290bb.A0A = new Class[]{cls3};
                    c13290bb.A09 = c13150bN.A00();
                    c13290bb.A04 = zA0P ? new RunnableC13340bg(c13290bb, abstractC12840asA04, r6, arrayListA0t3) : null;
                    listA032.add(new C13240bW());
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t2.add(c13290bb);
                    z = true;
                } else {
                    z = false;
                }
                if ((C0LM.A00 || !z) && abstractC12780amA022.A06() && (c21070r1A07 = c0lm2.A07()) != null) {
                    File fileA02 = c21070r1A07.A05().A02();
                    InterfaceC12750aj c17t = c21070r1A07.A0T;
                    if (c17t == null) {
                        c17t = new C17T(c21070r1A07, 12);
                        c21070r1A07.A0T = c17t;
                    }
                    InterfaceC20660qI interfaceC20660qI = (InterfaceC20660qI) c17t.get();
                    AbstractC12840as abstractC12840asA05 = c0lm2.A05();
                    ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                    if (abstractC12840asA05.A0P()) {
                        if (abstractC12840asA05.A0H()) {
                            arrayListA0t4.add(new C13700cH());
                        }
                        if (abstractC12840asA05.A0I()) {
                            arrayListA0t4.add(new InterfaceC13520by() { // from class: X.0cI
                                public int A00 = -1;

                                @Override // p000X.InterfaceC13520by
                                public void AEK(AbstractC13570c4 abstractC13570c4, StackTraceElement[] stackTraceElementArr) {
                                    if (!(abstractC13570c4 instanceof C13620c9) || this.A00 == -1 || stackTraceElementArr == null || stackTraceElementArr.length == 0) {
                                        return;
                                    }
                                    C13620c9 c13620c9 = (C13620c9) abstractC13570c4;
                                    StackTraceElement stackTraceElement = stackTraceElementArr[0];
                                    if (stackTraceElement.isNativeMethod() && "nSyncAndDrawFrame".equals(stackTraceElement.getMethodName())) {
                                        c13620c9.A0A = NativeBacktrace.getBacktraceNative(this.A00, 32, true, false);
                                    }
                                }

                                @Override // p000X.InterfaceC13520by
                                public void DHL() {
                                    int iA002;
                                    if (this.A00 != -1 || (iA002 = AbstractC103494sh.A00()) < 0) {
                                        return;
                                    }
                                    this.A00 = iA002;
                                }

                                @Override // p000X.InterfaceC13520by
                                public String getName() {
                                    return "render_thread_stack";
                                }
                            });
                        }
                        if (c0lm2.A08() != null && abstractC12840asA05.A0Q()) {
                            InterfaceC24090wu interfaceC24090wuA082 = c0lm2.A08();
                            C13660cD c13660cD2 = new C13660cD();
                            c13660cD2.A00 = interfaceC24090wuA082;
                            interfaceC24090wuA082.A6J(c13660cD2);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0t4.add(c13660cD2);
                        }
                        if (abstractC12840asA05.A0J()) {
                            arrayListA0t4.add(new C13720cJ());
                        }
                    }
                    ?? r11 = new Object() { // from class: X.0c8
                    };
                    final C13800cR c13800cR = new C13800cR();
                    c13800cR.A0G = false;
                    c13800cR.A0F = new Random();
                    int iA002 = 0;
                    for (Integer num : C0RG.A00(8)) {
                        if (iA002 < A00(num)) {
                            iA002 = A00(num);
                        }
                    }
                    c13800cR.A0J = new byte[iA002 - 1];
                    c13800cR.A0B = new InterfaceC13780cP() { // from class: X.0cQ
                        @Override // p000X.InterfaceC13780cP
                        public byte Acx(int i) {
                            if (i == 4) {
                                return c13800cR.A00;
                            }
                            if (i == 6) {
                                return (byte) 0;
                            }
                            throw AbstractC10760Rg.A03("Not a byte field:", i);
                        }

                        @Override // p000X.InterfaceC13780cP
                        public long AxO(int i) {
                            if (i == 3) {
                                return c13800cR.A06;
                            }
                            if (i == 5) {
                                return -1L;
                            }
                            throw AbstractC10760Rg.A03("Not a long field: ", i);
                        }

                        @Override // p000X.InterfaceC13780cP
                        public int Ats(int i) {
                            if (i == 0) {
                                return c13800cR.A02;
                            }
                            if (i == 1) {
                                return c13800cR.A04;
                            }
                            if (i == 2) {
                                return c13800cR.A03;
                            }
                            throw AbstractC10760Rg.A03("Not an int field: ", i);
                        }

                        @Override // p000X.InterfaceC13780cP
                        public int B2k() {
                            return 7;
                        }

                        @Override // p000X.InterfaceC13780cP
                        public short BDc(int i) {
                            throw AnonymousClass001.A0L("No short field");
                        }

                        @Override // p000X.InterfaceC13780cP
                        public int BEK(int i) {
                            switch (i) {
                                case 0:
                                case 1:
                                case 2:
                                    return 4;
                                case 3:
                                case 5:
                                    return 8;
                                case 4:
                                case 6:
                                    return 1;
                                default:
                                    throw AbstractC10760Rg.A03("Invalid field id ", i);
                            }
                        }
                    };
                    c13800cR.A0E = "ufad_looper_history";
                    if (abstractC12840asA05.A0M()) {
                        File fileA0F = AnonymousClass001.A0F(fileA02, "looper.bin");
                        if (fileA0F.exists()) {
                            throw AnonymousClass001.A0P(AbstractC10760Rg.A0Z("File exists: ", fileA0F.getName()));
                        }
                        c13800cR.A0A = interfaceC20660qI.AIv(fileA0F, (int) abstractC12840asA05.A01());
                    } else {
                        c13800cR.A0A = null;
                    }
                    c13800cR.A02 = (int) abstractC12840asA05.A01();
                    c13800cR.A04 = (int) abstractC12840asA05.A02();
                    c13800cR.A03 = abstractC12840asA05.A0P() ? (int) abstractC12840asA05.A00() : 0;
                    c13800cR.A0I = abstractC12840asA05.A0O();
                    c13800cR.A0H = abstractC12840asA05.A0N();
                    c13800cR.A08 = abstractC12840asA05.A0P() ? new RunnableC13340bg(c13800cR, abstractC12840asA05, r11, arrayListA0t4) : null;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    c13800cR.A06 = jCurrentTimeMillis;
                    byte b = C13130bL.A02.A01.get() ? (byte) 1 : (byte) 2;
                    c13800cR.A00 = b;
                    c13800cR.A01 = b;
                    c13800cR.A07 = jCurrentTimeMillis;
                    C20830qb c20830qb = new C20830qb();
                    c20830qb.A02 = new Properties();
                    c20830qb.A03 = (short) 0;
                    c20830qb.A01 = fileA02;
                    HandlerThread handlerThread = new HandlerThread("StringEncoder");
                    AbstractC11190Tg.A00(handlerThread);
                    c20830qb.A00 = AnonymousClass001.A0A(handlerThread);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c13800cR.A0D = c20830qb;
                    c13800cR.A09 = new C13810cS();
                    C13150bN c13150bN2 = C13150bN.A03;
                    Class<?> cls4 = c13150bN2.A00;
                    if (cls4 == null) {
                        try {
                            cls = Class.forName("android.app.ActivityThread$H");
                            cls4 = cls;
                        } catch (Throwable unused2) {
                            cls = null;
                            cls4 = null;
                        }
                        c13150bN2.A00 = cls;
                    }
                    c13800cR.A0L = new Class[]{cls4};
                    c13800cR.A0K = c13150bN2.A00();
                    if (c13800cR.A0A != null) {
                        Integer[] numArrA00 = C0RG.A00(8);
                        int length = numArrA00.length;
                        int[] iArr = new int[length - 1];
                        for (int i = 1; i < length; i++) {
                            iArr[i - 1] = A00(numArrA00[i]);
                        }
                        C20700qN c20700qN = new C20700qN(c13800cR.A0B, c13800cR.A0A.A00, iArr, (byte) 11, (int) abstractC12840asA05.A01(), abstractC12840asA05.A04());
                        c13800cR.A0C = c20700qN;
                        c13800cR.A05 = c20700qN.A0A();
                        C13130bL.A02.A00(c13800cR);
                    } else {
                        c13800cR.A0C = null;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t2.add(c13800cR);
                }
                c0lm2.A09(arrayListA0t2);
                if (!arrayListA0t2.isEmpty()) {
                    InterfaceC13250bX[] interfaceC13250bXArr = new InterfaceC13250bX[arrayListA0t2.size()];
                    arrayListA0t2.toArray(interfaceC13250bXArr);
                    AbstractC060404k.A03 = SystemClock.uptimeMillis();
                    Looper mainLooper3 = Looper.getMainLooper();
                    AbstractC12820aq abstractC12820aqA03 = c0lm2.A03();
                    Object obj = map2.get(mainLooper3);
                    Object obj2 = obj;
                    if (obj == null) {
                        C13300bc c13300bc = new C13300bc();
                        c13300bc.A00 = 0L;
                        c13300bc.A02 = new C13330bf();
                        c13300bc.A04 = mainLooper3 == Looper.getMainLooper();
                        c13300bc.A05 = interfaceC13250bXArr;
                        if (abstractC12820aqA03.A02()) {
                            ?? runnableC13390bl = new RunnableC13390bl();
                            runnableC13390bl.A00 = interfaceC13250bXArr;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            runnableC13390bl.A02 = new LinkedBlockingQueue();
                            HandlerThread handlerThread2 = new HandlerThread("MQD-BlockProcessor", 10);
                            AbstractC11190Tg.A00(handlerThread2);
                            runnableC13390bl.A01 = handlerThread2;
                            handlerThread2.start();
                            runnableC13390bl.A00 = new Handler(runnableC13390bl.A01.getLooper());
                            c13420bo = runnableC13390bl;
                        } else if (abstractC12820aqA03.A04()) {
                            long jA01 = abstractC12820aqA03.A01();
                            final ?? c13380bk = new C13380bk();
                            c13380bk.A00 = interfaceC13250bXArr;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c13380bk.A05 = new ConcurrentLinkedQueue();
                            c13380bk.A06 = new AtomicBoolean(false);
                            c13380bk.A03 = new Runnable() { // from class: X.0bi
                                public static final String __redex_internal_original_name = "BatchProcessor$1";

                                @Override // java.lang.Runnable
                                public void run() {
                                    C13380bk c13380bk2 = c13380bk;
                                    ConcurrentLinkedQueue concurrentLinkedQueue = c13380bk2.A05;
                                    int size = concurrentLinkedQueue.size();
                                    if (size != 0) {
                                        while (true) {
                                            int i2 = size - 1;
                                            if (size <= 0) {
                                                break;
                                            }
                                            C13320be c13320be = (C13320be) concurrentLinkedQueue.poll();
                                            if (c13320be != null) {
                                                c13380bk2.A00(c13320be);
                                            }
                                            size = i2;
                                        }
                                    }
                                    c13380bk2.A02.postDelayed(c13380bk2.A03, c13380bk2.A00);
                                }
                            };
                            c13380bk.A04 = new Runnable() { // from class: X.0bj
                                public static final String __redex_internal_original_name = "BatchProcessor$2";

                                @Override // java.lang.Runnable
                                public void run() {
                                    C13380bk c13380bk2 = c13380bk;
                                    ConcurrentLinkedQueue concurrentLinkedQueue = c13380bk2.A05;
                                    int size = concurrentLinkedQueue.size();
                                    if (size != 0) {
                                        while (true) {
                                            int i2 = size - 1;
                                            if (size <= 0) {
                                                break;
                                            }
                                            C13320be c13320be = (C13320be) concurrentLinkedQueue.poll();
                                            if (c13320be != null) {
                                                c13380bk2.A00(c13320be);
                                            }
                                            size = i2;
                                        }
                                    }
                                    c13380bk2.A06.set(false);
                                }
                            };
                            c13380bk.A01 = jA01;
                            C0PW c0pw = C0PW.A02;
                            if (c0pw == null) {
                                c0pw = new C0PW();
                                C0PW.A02 = c0pw;
                            }
                            c13380bk.A02 = new Handler(c0pw.A01.getLooper());
                            if (!C13130bL.A02.A01.get()) {
                                jA01 = 60000;
                            }
                            c13380bk.A00 = jA01;
                            C13130bL.A02.A00(c13380bk);
                            c13420bo = c13380bk;
                        } else {
                            final C13420bo c13420bo2 = new C13420bo();
                            ((AbstractC13350bh) c13420bo2).A00 = interfaceC13250bXArr;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C0PW c0pw2 = C0PW.A02;
                            if (c0pw2 == null) {
                                c0pw2 = new C0PW();
                                C0PW.A02 = c0pw2;
                            }
                            final Looper looper = c0pw2.A01.getLooper();
                            c13420bo2.A00 = new Handler(looper) { // from class: X.0bn
                                @Override // android.os.Handler
                                public void handleMessage(Message message) {
                                    Object obj3 = message.obj;
                                    if (obj3 != null) {
                                        c13420bo2.A00((C13320be) obj3);
                                    }
                                }
                            };
                            c13420bo = c13420bo2;
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c13300bc.A01 = c13420bo;
                        c13300bc.A03 = abstractC12820aqA03.A03();
                        int iA003 = abstractC12820aqA03.A00();
                        if (iA003 > 0) {
                            C13330bf.A03 = iA003;
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        map2.put(mainLooper3, c13300bc);
                        obj2 = c13300bc;
                    }
                    arrayListA0t.add(obj2);
                }
            }
            AbstractC060404k.A00 = arrayListA0t.size();
            if (arrayListA0t.isEmpty()) {
                return;
            }
            if (arrayListA0t.size() == 1) {
                mainLooper = Looper.getMainLooper();
                c12900ay = (InterfaceC12890ax) arrayListA0t.get(0);
                map = C13450br.A02;
                if (map.containsKey(mainLooper)) {
                    final C13450br c13450br = new C13450br();
                    c13450br.A00 = mainLooper;
                    c13450br.A01 = c12900ay;
                    C0PW c0pw3 = C0PW.A02;
                    if (c0pw3 == null) {
                        c0pw3 = new C0PW();
                        C0PW.A02 = c0pw3;
                    }
                    c0pw3.A00.post(new Runnable() { // from class: X.0bq
                        public static final String __redex_internal_original_name = "MessageQueueInterceptor$$ExternalSyntheticLambda0";

                        /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
                        /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
                        /* JADX WARN: Removed duplicated region for block: B:81:0x0155  */
                        /* JADX WARN: Removed duplicated region for block: B:84:0x0172 A[PHI: r1 r5
                          0x0172: PHI (r1v8 X.0ax) = (r1v7 X.0ax), (r1v13 X.0ax) binds: [B:82:0x0159, B:46:0x00a0] A[DONT_GENERATE, DONT_INLINE]
                          0x0172: PHI (r5v2 android.os.Looper) = (r5v1 android.os.Looper), (r5v4 android.os.Looper) binds: [B:82:0x0159, B:46:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            boolean z2;
                            boolean z3;
                            Looper looper2;
                            InterfaceC12890ax interfaceC12890ax;
                            AbstractHandlerC13430bp handlerC13460bs;
                            Field declaredField;
                            Method declaredMethod;
                            Method declaredMethod2;
                            C13450br c13450br2 = c13450br;
                            AbstractC12800ao abstractC12800ao = abstractC12800aoA06;
                            C13190bR c13190bR = C13190bR.A04;
                            if (c13190bR != null) {
                                String lowerCase = Build.BRAND.toLowerCase(Locale.US);
                                boolean zContains = Arrays.asList(C13450br.A07).contains(lowerCase);
                                boolean zContains2 = Arrays.asList(C13450br.A08).contains(lowerCase);
                                boolean z4 = (C13450br.A03 && Arrays.asList(C13450br.A06).contains(lowerCase)) || (C13450br.A05 && (zContains || zContains2));
                                if (C13450br.A04 && zContains) {
                                    z2 = true;
                                    if (!abstractC12800ao.A03()) {
                                    }
                                } else {
                                    z2 = false;
                                }
                                if (C13450br.A05 && zContains2) {
                                    z3 = true;
                                    if (!abstractC12800ao.A02()) {
                                    }
                                } else {
                                    z3 = false;
                                }
                                boolean z5 = !z4 && abstractC12800ao.A01();
                                if (abstractC12800ao.A00()) {
                                    ApiExemption.removeRestriction_DO_NOT_USE();
                                }
                                if (z2) {
                                    looper2 = c13450br2.A00;
                                    C13510bx c13510bx = new C13510bx();
                                    c13510bx.A04 = false;
                                    Method declaredMethod3 = null;
                                    try {
                                        declaredMethod3 = Looper.class.getDeclaredMethod("getMessageMonitor", null);
                                        declaredMethod3.setAccessible(true);
                                    } catch (Throwable unused3) {
                                        if (declaredMethod3 != null) {
                                        }
                                    }
                                    try {
                                        Object objInvoke = declaredMethod3.invoke(looper2, null);
                                        c13510bx.A00 = objInvoke;
                                        if (objInvoke != null) {
                                            try {
                                                declaredField = Message.class.getDeclaredField("monitorInfo");
                                                try {
                                                    declaredField.setAccessible(true);
                                                } catch (Throwable unused4) {
                                                }
                                            } catch (Throwable unused5) {
                                                declaredField = null;
                                            }
                                            c13510bx.A01 = declaredField;
                                            if (declaredField != null) {
                                                Class<?> cls5 = c13510bx.A00.getClass();
                                                try {
                                                    declaredMethod = cls5.getDeclaredMethod("markDispatch", Message.class, declaredField.getType());
                                                    try {
                                                        declaredMethod.setAccessible(true);
                                                    } catch (Throwable unused6) {
                                                    }
                                                } catch (Throwable unused7) {
                                                    declaredMethod = null;
                                                }
                                                c13510bx.A02 = declaredMethod;
                                                try {
                                                    declaredMethod2 = cls5.getDeclaredMethod("markFinish", Message.class, c13510bx.A01.getType());
                                                    try {
                                                        declaredMethod2.setAccessible(true);
                                                    } catch (Throwable unused8) {
                                                    }
                                                } catch (Throwable unused9) {
                                                    declaredMethod2 = null;
                                                }
                                                c13510bx.A03 = declaredMethod2;
                                                Method declaredMethod4 = null;
                                                try {
                                                    declaredMethod4 = cls5.getDeclaredMethod("isMonitorLooper", null);
                                                    declaredMethod4.setAccessible(true);
                                                } catch (Throwable unused10) {
                                                    if (declaredMethod4 != null) {
                                                    }
                                                }
                                                Boolean bool = (Boolean) declaredMethod4.invoke(c13510bx.A00, null);
                                                if (bool != null) {
                                                    c13510bx.A04 = bool.booleanValue();
                                                }
                                                Field declaredField2 = cls5.getDeclaredField("mEnableMonitorMessage");
                                                try {
                                                    declaredField2.setAccessible(true);
                                                } catch (Throwable unused11) {
                                                    if (declaredField2 != null) {
                                                    }
                                                }
                                                Boolean bool2 = (Boolean) declaredField2.get(c13510bx.A00);
                                                if (bool2 != null) {
                                                    c13510bx.A04 = bool2.booleanValue() | c13510bx.A04;
                                                }
                                            }
                                        }
                                    } catch (Throwable unused12) {
                                    }
                                    if (c13510bx.A00 == null || c13510bx.A01 == null || c13510bx.A03 == null || c13510bx.A02 == null) {
                                        looper2 = c13450br2.A00;
                                        interfaceC12890ax = c13450br2.A01;
                                        if (z5) {
                                            handlerC13460bs = new HandlerC13460bs(looper2, interfaceC12890ax, c13190bR);
                                        } else {
                                            HandlerC13490bv handlerC13490bv = new HandlerC13490bv(looper2, interfaceC12890ax, c13190bR);
                                            handlerC13490bv.A01 = AnonymousClass001.A0w();
                                            handlerC13490bv.A00 = AnonymousClass001.A0w();
                                            handlerC13490bv.A02 = false;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            handlerC13460bs = handlerC13490bv;
                                        }
                                    } else {
                                        boolean z6 = c13510bx.A04;
                                        interfaceC12890ax = c13450br2.A01;
                                        if (z6) {
                                            HandlerC13480bu handlerC13480bu = new HandlerC13480bu(looper2, interfaceC12890ax, c13190bR);
                                            handlerC13480bu.A00 = c13510bx;
                                            handlerC13460bs = handlerC13480bu;
                                        }
                                    }
                                } else if (z3) {
                                    looper2 = c13450br2.A00;
                                    C13500bw c13500bw = new C13500bw();
                                    boolean z7 = false;
                                    c13500bw.A03 = false;
                                    try {
                                        Field declaredField3 = Looper.class.getDeclaredField("mLooperExt");
                                        try {
                                            declaredField3.setAccessible(true);
                                        } catch (Throwable unused13) {
                                            if (declaredField3 != null) {
                                            }
                                        }
                                        c13500bw.A01 = declaredField3;
                                        try {
                                            Object obj3 = declaredField3.get(looper2);
                                            c13500bw.A00 = obj3;
                                            if (obj3 != null) {
                                                Method declaredMethod5 = obj3.getClass().getDeclaredMethod("stopLooperMessageMonitor", Message.class, Integer.TYPE, Boolean.TYPE);
                                                c13500bw.A02 = declaredMethod5;
                                                declaredMethod5.setAccessible(true);
                                            }
                                        } catch (Throwable unused14) {
                                        }
                                        if (c13500bw.A00 != null && c13500bw.A02 != null) {
                                            z7 = true;
                                        }
                                        c13500bw.A03 = z7;
                                    } catch (Throwable unused15) {
                                    }
                                    if (c13500bw.A03) {
                                        interfaceC12890ax = c13450br2.A01;
                                        HandlerC13470bt handlerC13470bt = new HandlerC13470bt(looper2, interfaceC12890ax, c13190bR);
                                        handlerC13470bt.A00 = c13500bw;
                                        handlerC13460bs = handlerC13470bt;
                                    }
                                }
                                interfaceC12890ax.DCH(looper2, handlerC13460bs.A03());
                                AbstractC060404k.A06 = SystemClock.uptimeMillis();
                                if (!handlerC13460bs.A02) {
                                    handlerC13460bs.A02 = true;
                                    Message messageObtain = Message.obtain();
                                    handlerC13460bs.A01 = messageObtain;
                                    messageObtain.setTarget(handlerC13460bs);
                                    handlerC13460bs.A03.DC2(handlerC13460bs.A01);
                                    Message messageObtain2 = Message.obtain(handlerC13460bs, handlerC13460bs);
                                    handlerC13460bs.A00 = messageObtain2;
                                    handlerC13460bs.sendMessageAtFrontOfQueue(messageObtain2);
                                }
                                if (looper2 == Looper.getMainLooper()) {
                                    AbstractC060404k.A05 = SystemClock.uptimeMillis();
                                }
                            }
                        }
                    });
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    map.put(mainLooper, c13450br);
                    return;
                }
                return;
            }
            InterfaceC12890ax[] interfaceC12890axArr = new InterfaceC12890ax[arrayListA0t.size()];
            arrayListA0t.toArray(interfaceC12890axArr);
            mainLooper = Looper.getMainLooper();
            C12900ay c12900ay3 = new C12900ay();
            c12900ay3.A00 = interfaceC12890axArr;
            c12900ay2 = c12900ay3;
        } else {
            mainLooper = Looper.getMainLooper();
            int iA004 = abstractC12780amA02.A00();
            ?? c13750cM = new C13750cM();
            c13750cM.A00 = iA004;
            c13750cM.A01 = new C13160bO();
            c12900ay2 = c13750cM;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c12900ay = c12900ay2;
        map = C13450br.A02;
        if (map.containsKey(mainLooper)) {
        }
    }

    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return 35;
            case 2:
                return 26;
            case 3:
            case 7:
                return 10;
            case 4:
            case 6:
                return 677;
            case 5:
                return 702;
            default:
                return 0;
        }
    }
}
