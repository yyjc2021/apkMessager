package p000X;

import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.forker.Process;
import com.facebook.litho.ComponentsSystrace;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1xR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C44481xR {
    public static volatile Looper A0O;
    public int A00;
    public C4If A01;
    public AbstractC874845h A02;
    public AbstractC874845h A03;
    public AbstractC874845h A04;
    public C44571xa A05;
    public List A06;
    public boolean A07;
    public final C44541xX A09;
    public final C44551xY A0A;
    public final InterfaceC873444p A0B;
    public final String A0C;
    public final AtomicBoolean A0D;
    public final boolean A0E;
    public final C44531xW A0G;
    public final C44101wk A0H;
    public final C44581xb A0I;
    public final C44581xb A0J;
    public final boolean A0L;
    public final boolean A0M;
    public volatile boolean A0N;
    public final Map A0K = new HashMap();
    public final C44491xS A0F = new C44491xS();
    public final C44501xT A08 = new C44501xT();

    public C44481xR(C44101wk c44101wk, C49O c49o, InterfaceC873444p interfaceC873444p, String str, boolean z, boolean z2, boolean z3) {
        Looper looper;
        Looper mainLooper = Looper.getMainLooper();
        C24750yX.A0G(mainLooper, 1);
        InterfaceC873444p interfaceC873444pA00 = AbstractC29641Kf.A00(new HandlerC44511xU(mainLooper));
        this.A0B = interfaceC873444pA00;
        C44531xW c44531xW = new C44531xW();
        c44531xW.A00 = new HashSet();
        this.A0G = c44531xW;
        this.A0N = false;
        this.A0L = z;
        this.A0M = z2;
        if (z && z2) {
            throw AnonymousClass001.A0T("Cannot force both sync and async state updates at the same time");
        }
        this.A0C = str;
        C44541xX c44541xX = new C44541xX(c44531xW, c49o);
        this.A09 = c44541xX;
        this.A0E = c44541xX.A05.DEB();
        this.A0A = new C44551xY(c44541xX);
        C24750yX.A0G(c44101wk, 0);
        C44101wk c44101wk2 = new C44101wk(c44101wk);
        c44101wk2.A02 = this;
        c44101wk2.A00 = new C89744Gn(this) { // from class: X.1xZ
            public final WeakReference A00;

            {
                super(new C1GF(null, null), C1GE.A02, null, -1);
                this.A00 = new WeakReference(this);
            }

            @Override // p000X.C89744Gn
            public /* bridge */ /* synthetic */ Object A00(Object obj) {
                String strA0x;
                String str2;
                C1289465r c1289465r = (C1289465r) obj;
                final C44481xR c44481xR = (C44481xR) this.A00.get();
                if (c44481xR != null) {
                    final Integer num = c1289465r.A00;
                    C4If c4If = c44481xR.A01;
                    if (c4If != null) {
                        boolean z4 = c1289465r.A02;
                        int iIntValue = num.intValue();
                        if (iIntValue == 3) {
                            c4If.CCO(z4);
                        } else if (iIntValue == 0) {
                            c4If.C9F();
                        } else if (iIntValue == 1) {
                            c4If.CCd(z4);
                        } else if (iIntValue == 2) {
                            c4If.CCm(z4);
                        }
                    }
                    if (!AbstractC42311tU.A01()) {
                        InterfaceC873444p interfaceC873444p2 = c44481xR.A0B;
                        if (interfaceC873444p2.Bc3()) {
                            switch (num.intValue()) {
                                case 1:
                                    str2 = "LOADING";
                                    break;
                                case 2:
                                    str2 = "SUCCEEDED";
                                    break;
                                case 3:
                                    str2 = "FAILED";
                                    break;
                                default:
                                    str2 = "INITIAL_LOAD";
                                    break;
                            }
                            strA0x = AbstractC10760Rg.A0x("SectionTree.postLoadingStateToFocusDispatch - ", str2, " - ", c44481xR.A0C);
                        } else {
                            strA0x = "";
                        }
                        interfaceC873444p2.Chm(new C46V() { // from class: X.65s
                            public static final String __redex_internal_original_name = "SectionTree$1";

                            @Override // p000X.C46V
                            public void A00() {
                                C44481xR.A0J(c44481xR, num);
                            }
                        }, strA0x);
                        return null;
                    }
                    C44481xR.A0J(c44481xR, num);
                }
                return null;
            }
        };
        this.A0H = c44101wk2;
        this.A06 = new ArrayList();
        this.A05 = new C44571xa();
        if (interfaceC873444p == null) {
            synchronized (C44481xR.class) {
                if (A0O == null) {
                    HandlerThread handlerThread = new HandlerThread("SectionChangeSetThread", 0);
                    AbstractC11190Tg.A00(handlerThread);
                    handlerThread.start();
                    A0O = handlerThread.getLooper();
                }
                looper = A0O;
            }
            C24750yX.A0G(looper, 1);
            interfaceC873444p = new HandlerC44511xU(looper);
        }
        this.A0J = new C44581xb(this, AbstractC29641Kf.A00(interfaceC873444p));
        this.A0I = new C44581xb(this, interfaceC873444pA00);
        this.A0D = new AtomicBoolean(z3);
    }

    private C5RX A00(AbstractC874845h abstractC874845h, String str, int i) {
        if (abstractC874845h == null) {
            return null;
        }
        if (str.equals(abstractC874845h.A06)) {
            return new C5RX(abstractC874845h, i);
        }
        List list = abstractC874845h.A08;
        if (list == null || list.isEmpty()) {
            return null;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC874845h abstractC874845h2 = (AbstractC874845h) list.get(i3);
            C5RX c5rxA00 = A00(abstractC874845h2, str, i + i2);
            if (c5rxA00 != null) {
                return c5rxA00;
            }
            i2 += abstractC874845h2.A00;
        }
        return null;
    }

    public static C5RX A01(C44481xR c44481xR, String str) {
        AbstractC874845h abstractC874845h = c44481xR.A02;
        if (abstractC874845h == null) {
            throw AnonymousClass001.A0P("You cannot call requestFocus methods before dataBound() is called!");
        }
        C5RX c5rxA00 = c44481xR.A00(abstractC874845h, str, 0);
        if (c5rxA00 != null) {
            return c5rxA00;
        }
        throw new C74503bG(AbstractC10760Rg.A12("Did not find section with key '", str, "'! Currently bound section's global key is '", c44481xR.A02.A06, "'"));
    }

    public static RuntimeException A02(AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2, IndexOutOfBoundsException indexOutOfBoundsException) {
        if (abstractC874845h2 != null) {
            String strA0T = abstractC874845h2.A0T(abstractC874845h2.A05);
            if (strA0T != null) {
                RuntimeException runtimeExceptionA0r = C18N.A0r(AbstractC10760Rg.A12("Index out of bounds while applying a new section. This indicates a bad diff was sent to the RecyclerBinder. See https://fblitho.com/docs/sections/best-practices/#avoiding-indexoutofboundsexception for more information. Debug info: ", strA0T, " in the [", abstractC874845h != null ? abstractC874845h.A0D : abstractC874845h2.A0D, "]."), indexOutOfBoundsException);
                runtimeExceptionA0r.setStackTrace(new StackTraceElement[0]);
                return runtimeExceptionA0r;
            }
            List list = abstractC874845h2.A08;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    RuntimeException runtimeExceptionA02 = A02(abstractC874845h2, (AbstractC874845h) it.next(), indexOutOfBoundsException);
                    if (runtimeExceptionA02 != indexOutOfBoundsException) {
                        return runtimeExceptionA02;
                    }
                }
            }
        }
        return indexOutOfBoundsException;
    }

    public static RuntimeException A03(AbstractC874845h abstractC874845h, C44481xR c44481xR, IndexOutOfBoundsException indexOutOfBoundsException) {
        String strA0e;
        RuntimeException runtimeExceptionA02 = A02(null, abstractC874845h, indexOutOfBoundsException);
        if (runtimeExceptionA02 != indexOutOfBoundsException) {
            return runtimeExceptionA02;
        }
        synchronized (c44481xR) {
            if (c44481xR.A0N) {
                strA0e = "[Released Tree]";
            } else {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("tag: ");
                sbA0k.append(c44481xR.A0C);
                sbA0k.append(", currentSection.size: ");
                AbstractC874845h abstractC874845h2 = c44481xR.A03;
                sbA0k.append(abstractC874845h2 != null ? Integer.valueOf(abstractC874845h2.A00) : null);
                sbA0k.append(", currentSection.name: ");
                AbstractC874845h abstractC874845h3 = c44481xR.A03;
                sbA0k.append(abstractC874845h3 != null ? abstractC874845h3.A0D : null);
                sbA0k.append(", nextSection.size: ");
                AbstractC874845h abstractC874845h4 = c44481xR.A04;
                sbA0k.append(abstractC874845h4 != null ? Integer.valueOf(abstractC874845h4.A00) : null);
                sbA0k.append(", nextSection.name: ");
                AbstractC874845h abstractC874845h5 = c44481xR.A04;
                sbA0k.append(abstractC874845h5 != null ? abstractC874845h5.A0D : null);
                sbA0k.append(", pendingChangeSets.size: ");
                sbA0k.append(c44481xR.A06.size());
                sbA0k.append(", pendingStateUpdates.size: ");
                C44571xa c44571xa = c44481xR.A05;
                sbA0k.append(c44571xa.A00.size());
                sbA0k.append(", pendingNonLazyStateUpdates.size: ");
                sbA0k.append(c44571xa.A01.size());
                strA0e = AnonymousClass001.A0e("\n", sbA0k);
            }
        }
        return C18N.A0r(AbstractC10760Rg.A0k("Index out of bounds while applying a new section. This indicates a bad diff was sent to the RecyclerBinder. See https://fblitho.com/docs/sections/best-practices/#avoiding-indexoutofboundsexception for more information. Debug info: ", strA0e, indexOutOfBoundsException.getMessage()), indexOutOfBoundsException);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.1xR) */
    public static synchronized String A04(C44481xR c44481xR) {
        synchronized (c44481xR) {
            AbstractC874845h abstractC874845h = c44481xR.A03;
            if (abstractC874845h == null) {
                return null;
            }
            return abstractC874845h.A06;
        }
    }

    public static void A05() {
        if (!AbstractC42311tU.A01()) {
            throw AnonymousClass001.A0T(AbstractC10760Rg.A0k("Focus request not called from Main Thread (Current Thread:", Thread.currentThread().getName(), ")"));
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.1xR) */
    public static synchronized void A06(C52122Sr c52122Sr, C44481xR c44481xR, String str, boolean z) {
        AbstractC874845h abstractC874845hA0k;
        synchronized (c44481xR) {
            if (!c44481xR.A0N) {
                if (c44481xR.A03 == null && c44481xR.A04 == null) {
                    throw AnonymousClass001.A0P("State set with no attached Section");
                }
                C44571xa c44571xa = c44481xR.A05;
                Map map = c44571xa.A00;
                List arrayList = (List) map.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(str, arrayList);
                }
                arrayList.add(c52122Sr);
                if (!z) {
                    Map map2 = c44571xa.A01;
                    List arrayList2 = (List) map2.get(str);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        map2.put(str, arrayList2);
                    }
                    arrayList2.add(c52122Sr);
                    if (c44481xR.A07) {
                        int i = c44481xR.A00 + 1;
                        c44481xR.A00 = i;
                        if (i == 50) {
                            C2Nt.A00(C0RG.A0C, "SectionTree:StateUpdatesFromInsideChangeSetCalculateExceedsThreshold", "Large number of state updates detected which indicates an infinite loop leading to unresponsive apps");
                        }
                    }
                    AbstractC874845h abstractC874845h = c44481xR.A04;
                    if (abstractC874845h == null) {
                        AbstractC874845h abstractC874845h2 = c44481xR.A03;
                        abstractC874845hA0k = abstractC874845h2 != null ? abstractC874845h2.A0k(false) : null;
                    } else {
                        abstractC874845hA0k = abstractC874845h.A0k(false);
                    }
                    c44481xR.A04 = abstractC874845hA0k;
                }
            }
        }
    }

    public static void A07(C45201yg c45201yg, AbstractC874845h abstractC874845h, C44481xR c44481xR, int i, long j, boolean z, boolean z2) {
        int i2;
        int i3;
        int i4 = i;
        if (abstractC874845h.A0g()) {
            return;
        }
        C2RM c2rm = (C2RM) c44481xR.A0K.get(abstractC874845h.A06);
        if (c2rm != null) {
            i2 = c2rm.A01;
            i3 = c2rm.A03;
        } else {
            i2 = -1;
            i3 = -1;
        }
        abstractC874845h.A0X(c45201yg, abstractC874845h.A05, i2, i3, i4, j, z, z2);
        List list = abstractC874845h.A08;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            AbstractC874845h abstractC874845h2 = (AbstractC874845h) list.get(i5);
            A07(c45201yg, abstractC874845h2, c44481xR, i4, j, z, z2);
            i4 += abstractC874845h2.A00;
        }
    }

    public static void A08(C44531xW c44531xW, AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2, C44101wk c44101wk, String str, Map map) {
        Pair pair;
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (zBc3) {
            ComponentsSystrace.A01(AbstractC10760Rg.A0Z("createChildren:", abstractC874845h2.A0D));
        }
        Integer numA01 = C1H9.A01("Section.OnCreateChildren");
        if (numA01 != null) {
            int iIntValue = numA01.intValue();
            C74283ar c74283ar = new C74283ar(c44101wk, abstractC874845h2, 2);
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            c74283ar.invoke(linkedHashMapA10);
            C1H9.A04("Section.OnCreateChildren", "-1", linkedHashMapA10, iIntValue);
        }
        try {
            C44101wk c44101wk2 = new C44101wk(c44101wk);
            c44101wk2.A02 = c44101wk.A02;
            c44101wk2.A00 = c44101wk.A00;
            c44101wk2.A01 = c44101wk.A01;
            c44101wk2.A03 = new WeakReference(abstractC874845h2);
            abstractC874845h2.A05 = c44101wk2;
            if (abstractC874845h != null) {
                abstractC874845h2.A00 = abstractC874845h.A00;
            }
            boolean zA0g = abstractC874845h2.A0g();
            if (!zA0g) {
                abstractC874845h2.A0V(c44101wk.A07);
            }
            if (abstractC874845h == null || !abstractC874845h.getClass().equals(abstractC874845h2.getClass())) {
                abstractC874845h2.A0a(abstractC874845h2.A05);
                abstractC874845h2.A0b(abstractC874845h2.A05);
            } else {
                if (abstractC874845h.A0S(abstractC874845h) == null) {
                    abstractC874845h2.A0b(abstractC874845h2.A05);
                    if (abstractC874845h2.A0S(abstractC874845h2) != null) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("We were about to transfer a null service from ");
                        sbA0k.append(abstractC874845h);
                        sbA0k.append(" to ");
                        sbA0k.append(abstractC874845h2);
                        C2Nt.A00(C0RG.A01, "SectionTree:NullToNonNullServiceTransfer", AnonymousClass001.A0e(" while the later created a non-null service", sbA0k));
                    }
                } else {
                    abstractC874845h2.A0Y(abstractC874845h, abstractC874845h2);
                }
                abstractC874845h2.A0U(abstractC874845h.A03, abstractC874845h2.A03);
            }
            List list = (List) map.get(abstractC874845h2.A06);
            if (list != null) {
                AbstractC64162vT abstractC64162vT = abstractC874845h2.A03;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    abstractC64162vT.A02((C52122Sr) list.get(i));
                }
                AbstractC45231yj.A09.addAndGet(list.size());
                if (abstractC874845h2.A0A || abstractC874845h2.A0h(abstractC874845h, abstractC874845h2)) {
                    AbstractC874845h.A04(abstractC874845h2);
                }
            }
            if (!zA0g) {
                HashMap mapA03 = (abstractC874845h == null || abstractC874845h.A0g()) ? null : AbstractC874845h.A03(abstractC874845h);
                C45111yW c45111yW = c44101wk.A07;
                c44101wk.A07 = abstractC874845h2.A0P(c45111yW);
                C45141yZ c45141yZA0i = abstractC874845h2.A0i(abstractC874845h2.A05);
                List listA0t = c45141yZA0i == null ? AnonymousClass001.A0t() : c45141yZA0i.A00;
                abstractC874845h2.A08 = listA0t;
                int size2 = listA0t.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    AbstractC874845h abstractC874845h3 = (AbstractC874845h) listA0t.get(i2);
                    abstractC874845h3.A04 = abstractC874845h2;
                    String str2 = abstractC874845h3.A07;
                    if (TextUtils.isEmpty(str2)) {
                        throw C18O.A0X("Your Section ", abstractC874845h3.A0D, " has an empty key. Please specify a key.");
                    }
                    String strA0Z = AbstractC10760Rg.A0Z(abstractC874845h2.A06, str2);
                    C44101wk c44101wk3 = abstractC874845h2.A05;
                    AbstractC874845h abstractC874845hA0V = c44101wk3.A0V();
                    if (abstractC874845hA0V != null && abstractC874845hA0V.A05.A04.A00.contains(strA0Z)) {
                        String str3 = abstractC874845h3.A0D;
                        Map map2 = abstractC874845hA0V.A09;
                        if (map2 == null) {
                            map2 = new HashMap();
                            abstractC874845hA0V.A09 = map2;
                        }
                        int iIntValue2 = map2.containsKey(str3) ? ((Integer) abstractC874845hA0V.A09.get(str3)).intValue() : 0;
                        abstractC874845hA0V.A09.put(str3, Integer.valueOf(iIntValue2 + 1));
                        strA0Z = AbstractC10760Rg.A0V(strA0Z, iIntValue2);
                    }
                    abstractC874845h3.A06 = strA0Z;
                    c44101wk3.A04.A00.add(strA0Z);
                    A08(c44531xW, (mapA03 == null || (pair = (Pair) mapA03.get(abstractC874845h3.A06)) == null) ? null : (AbstractC874845h) pair.first, abstractC874845h3, c44101wk, str, map);
                }
                if (c44101wk.A07 != c45111yW) {
                    c44101wk.A07 = c45111yW;
                }
            }
        } finally {
            if (zBc3) {
                ComponentsSystrace.A00();
            }
            if (numA01 != null) {
                C18N.A1J(numA01);
            }
        }
    }

    private void A09(AbstractC874845h abstractC874845h) {
        C45191yf c45191yf;
        abstractC874845h.A0Z(abstractC874845h.A05);
        C44491xS c44491xS = this.A0F;
        C44101wk c44101wk = abstractC874845h.A05;
        String str = abstractC874845h.A06;
        synchronized (c44491xS) {
            C24750yX.A0G(c44101wk, 0);
            if (str != null && (c45191yf = (C45191yf) c44491xS.A00.get(str)) != null) {
                c45191yf.A00 = true;
                C1GF c1gf = c45191yf.A01;
                c1gf.A01 = abstractC874845h;
                c1gf.A00 = c44101wk;
                c1gf.A02 = true;
            }
        }
        if (abstractC874845h.A0g()) {
            return;
        }
        List list = abstractC874845h.A08;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            A09((AbstractC874845h) list.get(i));
        }
    }

    private void A0A(AbstractC874845h abstractC874845h) {
        abstractC874845h.A0d(abstractC874845h.A05);
        if (abstractC874845h.A0g()) {
            return;
        }
        List list = abstractC874845h.A08;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            A0A((AbstractC874845h) list.get(i));
        }
    }

    private void A0B(AbstractC874845h abstractC874845h) {
        abstractC874845h.A0e(abstractC874845h.A05);
        if (abstractC874845h.A0g()) {
            return;
        }
        List list = abstractC874845h.A08;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            A0B((AbstractC874845h) list.get(i));
        }
    }

    private synchronized void A0C(AbstractC874845h abstractC874845h) {
        abstractC874845h.A0l(abstractC874845h.A05, this.A08);
        List list = abstractC874845h.A08;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                A0C((AbstractC874845h) list.get(i));
            }
        }
    }

    private void A0D(AbstractC874845h abstractC874845h, int i, int i2, int i3, int i4, int i5) {
        int iMax;
        int iMin;
        int iMax2;
        Map map = this.A0K;
        C2RM c2rm = (C2RM) map.get(abstractC874845h.A06);
        int i6 = abstractC874845h.A00;
        if (c2rm == null) {
            c2rm = new C2RM();
            map.put(abstractC874845h.A06, c2rm);
        } else if (c2rm.A01 == i && c2rm.A03 == i2 && c2rm.A00 == i3 && c2rm.A02 == i4 && c2rm.A04 == i6 && i5 != 1) {
            return;
        }
        c2rm.A03 = i2;
        c2rm.A01 = i;
        c2rm.A00 = i3;
        c2rm.A02 = i4;
        c2rm.A04 = i6;
        abstractC874845h.A0f(abstractC874845h.A05, i, i2, i6, i3, i4);
        if (abstractC874845h.A0g()) {
            return;
        }
        List list = abstractC874845h.A08;
        int size = list.size();
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            AbstractC874845h abstractC874845h2 = (AbstractC874845h) list.get(i8);
            int i9 = i - i7;
            int i10 = i2 - i7;
            int i11 = i3 - i7;
            int i12 = i4 - i7;
            int iMin2 = -1;
            if (i9 >= abstractC874845h2.A00 || i10 < 0) {
                iMax = -1;
                iMin = -1;
            } else {
                iMax = Math.max(i9, 0);
                iMin = Math.min(i10, abstractC874845h2.A00 - 1);
            }
            if (i11 >= abstractC874845h2.A00 || i12 < 0) {
                iMax2 = -1;
            } else {
                iMax2 = Math.max(i11, 0);
                iMin2 = Math.min(i12, abstractC874845h2.A00 - 1);
            }
            i7 += abstractC874845h2.A00;
            A0D(abstractC874845h2, iMax, iMin, iMax2, iMin2, i5);
        }
    }

    public static void A0E(AbstractC874845h abstractC874845h, C44481xR c44481xR) {
        abstractC874845h.A0c(abstractC874845h.A05);
        if (abstractC874845h.A0g()) {
            return;
        }
        List list = abstractC874845h.A08;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            A0E((AbstractC874845h) list.get(i), c44481xR);
        }
    }

    @NeverInline
    public static void A0F(AbstractC874845h abstractC874845h, StringBuilder sb) {
        sb.append(abstractC874845h.A0D);
        sb.append(" , key=");
        sb.append(abstractC874845h.A06);
        sb.append(", count=");
        sb.append(abstractC874845h.A00);
        sb.append(", childrenSize=");
        sb.append(abstractC874845h.A08.size());
    }

    private void A0G(final AbstractC874845h abstractC874845h, List list) {
        final boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (zBc3) {
            ComponentsSystrace.A01("applyChangeSetToTarget");
        }
        ArrayList arrayList = new ArrayList();
        try {
            Integer numA01 = C1H9.A01("Section.ApplyChangeSet");
            if (numA01 != null) {
                int iIntValue = numA01.intValue();
                String strValueOf = String.valueOf(-1);
                C75163ca c75163ca = C75163ca.A00;
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                c75163ca.invoke(linkedHashMapA10);
                C1H9.A04("Section.ApplyChangeSet", strValueOf, linkedHashMapA10, iIntValue);
            }
            try {
                int size = list.size();
                final boolean z = false;
                for (int i = 0; i < size; i++) {
                    C45181ye c45181ye = (C45181ye) list.get(i);
                    if (c45181ye.A03.size() > 0) {
                        int size2 = c45181ye.A03.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            C2Q9 c2q9 = (C2Q9) c45181ye.A03.get(i2);
                            switch (c2q9.A03) {
                                case Process.SD_BLACK_HOLE /* -3 */:
                                    this.A09.ANe(c2q9.A01, c2q9.A00);
                                    z = true;
                                    break;
                                case -2:
                                    this.A09.DIv(c2q9.A07, c2q9.A01, c2q9.A00);
                                    z = true;
                                    break;
                                case -1:
                                    this.A09.BUJ(c2q9.A07, c2q9.A01, c2q9.A00);
                                    z = true;
                                    break;
                                case 0:
                                    this.A09.Bkb(c2q9.A01, c2q9.A02);
                                    z = true;
                                    break;
                                case 1:
                                    this.A09.BUG(c2q9.A04, c2q9.A01);
                                    z = true;
                                    break;
                                case 2:
                                    this.A09.DHU(c2q9.A04, c2q9.A01);
                                    z = true;
                                    break;
                                case 3:
                                    this.A09.ANU(c2q9.A01);
                                    z = true;
                                    break;
                            }
                        }
                        this.A09.A01();
                    }
                    arrayList.addAll(c45181ye.A03);
                }
                final C45201yg c45201yg = new C45201yg(arrayList);
                this.A09.Blj(new InterfaceC90624Kt() { // from class: X.1yh
                    @Override // p000X.InterfaceC90624Kt
                    public void BzE() {
                        C44481xR c44481xR = this;
                        if (z) {
                            boolean z2 = zBc3;
                            if (z2) {
                                ComponentsSystrace.A01("dataBound");
                            }
                            try {
                                AbstractC874845h abstractC874845h2 = abstractC874845h;
                                AbstractC42311tU.A00();
                                if (abstractC874845h2 != null) {
                                    c44481xR.A02 = abstractC874845h2;
                                    C44481xR.A0E(abstractC874845h2, c44481xR);
                                }
                            } finally {
                                if (z2) {
                                    ComponentsSystrace.A00();
                                }
                            }
                        }
                    }

                    @Override // p000X.InterfaceC90624Kt
                    public void BzS(boolean z2, long j) {
                        C44481xR c44481xR = this;
                        AbstractC874845h abstractC874845h2 = abstractC874845h;
                        boolean z3 = z;
                        C45201yg c45201yg2 = c45201yg;
                        AbstractC42311tU.A00();
                        if (abstractC874845h2 != null) {
                            C44481xR.A07(c45201yg2, abstractC874845h2, c44481xR, 0, j, z3, z2);
                        }
                    }
                }, z);
            } finally {
                if (numA01 != null) {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("section", abstractC874845h.A0D);
                    AnonymousClass001.A1E("size", mapA0w, arrayList.size());
                    C1H9.A02(numA01.intValue(), mapA0w);
                }
            }
        } finally {
            if (zBc3) {
                ComponentsSystrace.A00();
            }
        }
    }

    public static void A0H(C44481xR c44481xR) {
        AbstractC42311tU.A00();
        if (c44481xR.A0E) {
            throw AnonymousClass001.A0P("Cannot use UIThread-only variant when background change sets are enabled.");
        }
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (zBc3) {
            ComponentsSystrace.A01("applyChangeSetsToTargetUIThreadOnly");
        }
        try {
            synchronized (c44481xR) {
                if (!c44481xR.A0N) {
                    List list = c44481xR.A06;
                    ArrayList arrayList = new ArrayList(list);
                    list.clear();
                    c44481xR.A0G(c44481xR.A03, arrayList);
                    A0I(c44481xR);
                }
            }
            if (zBc3) {
                ComponentsSystrace.A00();
            }
        } finally {
        }
    }

    public static void A0I(C44481xR c44481xR) {
        C44551xY c44551xY = c44481xR.A0A;
        Integer num = c44551xY.A01;
        if (num == null || num == C0RG.A0N || num == C0RG.A0C) {
            c44551xY.A02 = false;
            C3As c3As = c44551xY.A00;
            if (c3As == null || !C44551xY.A01(c44551xY)) {
                return;
            }
            c44551xY.A03.CrK(c3As.A00, c3As.A01);
            c44551xY.A00 = null;
        }
    }

    public static void A0J(C44481xR c44481xR, Integer num) {
        if (num == C0RG.A00 || num == C0RG.A01) {
            c44481xR.A0A.A02 = true;
        }
        if (num == C0RG.A0N) {
            c44481xR.A0A.A02 = false;
        }
        C44551xY c44551xY = c44481xR.A0A;
        c44551xY.A01 = num;
        C3As c3As = c44551xY.A00;
        if (c3As == null || !C44551xY.A01(c44551xY)) {
            return;
        }
        c44551xY.A03.CrK(c3As.A00, c3As.A01);
        c44551xY.A00 = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:208:0x0322, code lost:
    
        p000X.C24750yX.A08();
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0329, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x034d, code lost:
    
        throw p000X.AnonymousClass001.A0T("Trying to use inactive ChangeSetCalculationState!");
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0352, code lost:
    
        r5 = p000X.AnonymousClass001.A0k();
        r5.append("ChangeSet count is below 0! ");
        r5.append("Current section: ");
        r0 = "null; ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0364, code lost:
    
        if (r12 == null) goto L235;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0366, code lost:
    
        r0 = p000X.AnonymousClass001.A0k();
        A0F(r12, r0);
        r0 = p000X.AnonymousClass001.A0e("; ", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0371, code lost:
    
        r5.append(r0);
        r5.append("Next section: ");
        r0 = p000X.AnonymousClass001.A0k();
        A0F(r9, r0);
        r0.append("; ");
        p000X.AnonymousClass001.A1H(r5, r0);
        r5.append("Changes: [");
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x038e, code lost:
    
        if (r4 >= r11.A00) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x0390, code lost:
    
        r3 = (p000X.C2Q9) r11.A03.get(r4);
        r2 = p000X.AnonymousClass001.A0k();
        r2.append(r3.A03);
        r2.append(" ");
        r2.append(r3.A01);
        r2.append(" ");
        r2.append(r3.A02);
        p000X.AnonymousClass001.A1H(r5, r2);
        p000X.AnonymousClass001.A1G(r5);
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x03c2, code lost:
    
        throw p000X.AnonymousClass001.A0Q("]", r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0147, code lost:
    
        if (r12 != null) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0192 A[Catch: all -> 0x034e, TRY_ENTER, TryCatch #9 {all -> 0x034e, blocks: (B:91:0x0160, B:96:0x016a, B:101:0x0176, B:103:0x017a, B:110:0x0192, B:112:0x01a8, B:113:0x01b0, B:115:0x01b6, B:117:0x01c6, B:118:0x01d1, B:122:0x01dd, B:123:0x01e0, B:124:0x01e3, B:126:0x01e9, B:127:0x01ed, B:227:0x0347, B:228:0x034d), top: B:292:0x0160 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01e9 A[Catch: all -> 0x034e, TryCatch #9 {all -> 0x034e, blocks: (B:91:0x0160, B:96:0x016a, B:101:0x0176, B:103:0x017a, B:110:0x0192, B:112:0x01a8, B:113:0x01b0, B:115:0x01b6, B:117:0x01c6, B:118:0x01d1, B:122:0x01dd, B:123:0x01e0, B:124:0x01e3, B:126:0x01e9, B:127:0x01ed, B:227:0x0347, B:228:0x034d), top: B:292:0x0160 }] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0347 A[EDGE_INSN: B:303:0x0347->B:227:0x0347 BREAK  A[LOOP:0: B:62:0x00aa->B:205:0x031e], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0K(final C44481xR c44481xR, String str, final int i) {
        C45181ye c45181yeA00;
        boolean z;
        boolean z2;
        C45091yU c45091yU;
        ArrayList arrayList;
        Map map;
        Map map2;
        String str2;
        String str3 = str;
        if (str == null) {
            str3 = c44481xR.A0C;
        }
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (zBc3) {
            if (str3 != null) {
                ComponentsSystrace.A01(AbstractC10760Rg.A0Z("extra:", str3));
            }
            synchronized (c44481xR) {
                AbstractC874845h abstractC874845h = c44481xR.A04;
                str2 = abstractC874845h != null ? abstractC874845h.A0D : "<null>";
            }
            ComponentsSystrace.A01(AbstractC10760Rg.A0k(str2, "_applyNewChangeSet_", i != -1 ? i != 0 ? i != 1 ? i != 2 ? "updateStateAsync" : "updateState" : "setRootAsync" : "setRoot" : "none"));
        }
        Integer numA01 = C1H9.A01("Section.CalculateChangeSet");
        if (numA01 != null) {
            int iIntValue = numA01.intValue();
            Function1 function1 = new Function1() { // from class: X.3aw
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    C44481xR c44481xR2 = this.A01;
                    int i2 = i;
                    Map map3 = (Map) obj;
                    map3.put("id", C18O.A0Y(c44481xR2));
                    map3.put(Property.SYMBOL_Z_ORDER_SOURCE, i2 != -1 ? i2 != 0 ? i2 != 1 ? i2 != 2 ? "updateStateAsync" : "updateState" : "setRootAsync" : "setRoot" : "none");
                    boolean z3 = true;
                    if (i2 != 1 && i2 != 3) {
                        z3 = false;
                    }
                    map3.put("async", Boolean.valueOf(z3));
                    return C0Es.A00;
                }
            };
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            function1.invoke(linkedHashMapA10);
            C1H9.A04("Section.CalculateChangeSet", "-1", linkedHashMapA10, iIntValue);
        }
        if (AbstractC45071yS.A00) {
            synchronized (c44481xR) {
            }
            c44481xR.hashCode();
        }
        try {
            synchronized (c44481xR) {
                try {
                    if (!c44481xR.A0N) {
                        AbstractC874845h abstractC874845h2 = c44481xR.A03;
                        AbstractC874845h abstractC874845hA0k = abstractC874845h2 != null ? abstractC874845h2.A0k(true) : null;
                        AbstractC874845h abstractC874845h3 = c44481xR.A04;
                        AbstractC874845h abstractC874845hA0k2 = abstractC874845h3 != null ? abstractC874845h3.A0k(false) : null;
                        C44571xa c44571xa = c44481xR.A05;
                        C44571xa c44571xaA00 = C44571xa.A00(c44571xa);
                        c44481xR.A07 = true;
                        if (abstractC874845hA0k2 != null) {
                            c44481xR.A08.A01();
                        }
                        loop0: while (true) {
                            if (abstractC874845hA0k2 != null) {
                                if (zBc3) {
                                    ComponentsSystrace.A01("calculateNewChangeSet");
                                }
                                C44101wk c44101wk = c44481xR.A0H;
                                C24750yX.A0G(c44101wk, 0);
                                C44101wk c44101wk2 = new C44101wk(c44101wk);
                                c44101wk2.A02 = c44101wk.A02;
                                c44101wk2.A00 = c44101wk.A00;
                                c44101wk2.A01 = new C45081yT();
                                Map map3 = c44571xaA00.A00;
                                C44531xW c44531xW = c44481xR.A0G;
                                String str4 = c44481xR.A0C;
                                abstractC874845hA0k2.A06 = abstractC874845hA0k2.A07;
                                boolean zBc32 = ComponentsSystrace.A00.Bc3();
                                if (zBc32) {
                                    ComponentsSystrace.A01("createTree");
                                }
                                try {
                                    AbstractC874845h abstractC874845h4 = abstractC874845hA0k;
                                    AbstractC874845h abstractC874845h5 = abstractC874845hA0k2;
                                    A08(c44531xW, abstractC874845h4, abstractC874845h5, c44101wk2, str4, map3);
                                    if (zBc32) {
                                        ComponentsSystrace.A00();
                                        ComponentsSystrace.A01("ChangeSetState.generateChangeSet");
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    if (abstractC874845hA0k == null || abstractC874845hA0k.A0D.equals(abstractC874845hA0k2.A0D)) {
                                        c45181yeA00 = AbstractC45171yd.A00(c44531xW, abstractC874845h4, abstractC874845h5, c44101wk2, str4, "", "", Thread.currentThread().getName(), arrayList2);
                                    } else {
                                        Thread threadCurrentThread = Thread.currentThread();
                                        c45181yeA00 = C45181ye.A00(AbstractC45171yd.A00(c44531xW, abstractC874845h4, null, c44101wk2, str4, "", "", threadCurrentThread.getName(), arrayList2), AbstractC45171yd.A00(c44531xW, null, abstractC874845hA0k2, c44101wk2, str4, "", "", threadCurrentThread.getName(), arrayList2));
                                    }
                                    if (abstractC874845hA0k.A00 < 0) {
                                        break;
                                    }
                                    if (abstractC874845hA0k2.A00 < 0) {
                                        break;
                                    }
                                    if (zBc32) {
                                        ComponentsSystrace.A00();
                                    }
                                    if (zBc3) {
                                        ComponentsSystrace.A00();
                                    }
                                    synchronized (c44481xR) {
                                        boolean z3 = abstractC874845hA0k != null;
                                        try {
                                            AbstractC874845h abstractC874845h6 = c44481xR.A03;
                                            boolean z4 = abstractC874845h6 != null;
                                            boolean z5 = !z3 ? z4 : !(z4 && abstractC874845hA0k.A0C == abstractC874845h6.A0C);
                                            AbstractC874845h abstractC874845h7 = c44481xR.A04;
                                            if (abstractC874845h7 != null) {
                                                int i2 = abstractC874845hA0k2.A0C;
                                                int i3 = abstractC874845h7.A0C;
                                                z = true;
                                                if (i2 != i3) {
                                                }
                                                if (z5 && z) {
                                                    try {
                                                        map = c44571xaA00.A01;
                                                        map2 = c44571xa.A01;
                                                        if (!map.equals(map2)) {
                                                            z2 = true;
                                                            AbstractC874845h abstractC874845h8 = c44481xR.A03;
                                                            c44481xR.A03 = abstractC874845hA0k2;
                                                            c44481xR.A04 = null;
                                                            c44481xR.A07 = false;
                                                            c44481xR.A00 = 0;
                                                            Map map4 = c44571xaA00.A00;
                                                            if (!map4.isEmpty()) {
                                                                for (String str5 : map4.keySet()) {
                                                                    Map map5 = c44571xa.A00;
                                                                    if (!map5.containsKey(str5)) {
                                                                        break;
                                                                    }
                                                                    C44571xa.A01(map5, map4, str5);
                                                                    C44571xa.A01(map2, c44571xaA00.A01, str5);
                                                                }
                                                            }
                                                            c44481xR.A06.add(c45181yeA00);
                                                            if (abstractC874845h8 != null) {
                                                                c44481xR.A0B(abstractC874845h8);
                                                            }
                                                            c44481xR.A0C(abstractC874845hA0k2);
                                                        }
                                                        C45081yT c45081yT = c44101wk2.A01;
                                                        c45091yU = c45081yT.A00;
                                                        if (c45091yU != null) {
                                                            break;
                                                        }
                                                        arrayList = c45091yU.A00;
                                                        c45081yT.A00 = null;
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                }
                                                z2 = false;
                                                abstractC874845hA0k2 = null;
                                                C45081yT c45081yT2 = c44101wk2.A01;
                                                c45091yU = c45081yT2.A00;
                                                if (c45091yU != null) {
                                                }
                                            }
                                            z = false;
                                            if (z5) {
                                                map = c44571xaA00.A01;
                                                map2 = c44571xa.A01;
                                                if (!map.equals(map2)) {
                                                }
                                                C45081yT c45081yT22 = c44101wk2.A01;
                                                c45091yU = c45081yT22.A00;
                                                if (c45091yU != null) {
                                                }
                                            }
                                            z2 = false;
                                            abstractC874845hA0k2 = null;
                                            C45081yT c45081yT222 = c44101wk2.A01;
                                            c45091yU = c45081yT222.A00;
                                            if (c45091yU != null) {
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                    if (z2) {
                                        C44491xS c44491xS = c44481xR.A0F;
                                        synchronized (c44491xS) {
                                            try {
                                                C24750yX.A0G(arrayList, 0);
                                                Iterator it = arrayList.iterator();
                                                while (it.hasNext()) {
                                                    Pair pair = (Pair) it.next();
                                                    String str6 = (String) pair.first;
                                                    C89744Gn c89744Gn = (C89744Gn) pair.second;
                                                    Map map6 = c44491xS.A00;
                                                    C45191yf c45191yf = (C45191yf) map6.get(str6);
                                                    if (c45191yf == null) {
                                                        C45191yf c45191yf2 = new C45191yf(c89744Gn.A00);
                                                        if (str6 == null) {
                                                            break loop0;
                                                        } else {
                                                            map6.put(str6, c45191yf2);
                                                        }
                                                    } else {
                                                        c89744Gn.A00 = c45191yf.A01;
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                        }
                                        if (abstractC874845hA0k2 != null) {
                                            c44481xR.A09(abstractC874845hA0k2);
                                        }
                                        synchronized (c44491xS) {
                                            try {
                                                Iterator it2 = c44491xS.A00.entrySet().iterator();
                                                while (it2.hasNext()) {
                                                    C45191yf c45191yf3 = (C45191yf) ((Map.Entry) it2.next()).getValue();
                                                    if (c45191yf3.A00) {
                                                        c45191yf3.A00 = false;
                                                    } else {
                                                        it2.remove();
                                                    }
                                                }
                                            } catch (Throwable th4) {
                                                throw th4;
                                            }
                                        }
                                        int size = arrayList2.size();
                                        for (int i4 = 0; i4 < size; i4++) {
                                            c44481xR.A0K.remove(((AbstractC874845h) arrayList2.get(i4)).A06);
                                        }
                                        if (c44481xR.A0E) {
                                            boolean zBc33 = ComponentsSystrace.A00.Bc3();
                                            if (zBc33) {
                                                ComponentsSystrace.A01("applyChangeSetsToTargetBackgroundAllowed");
                                            }
                                            try {
                                                synchronized (c44481xR) {
                                                    if (!c44481xR.A0N) {
                                                        AbstractC874845h abstractC874845h9 = c44481xR.A03;
                                                        List list = c44481xR.A06;
                                                        c44481xR.A0G(abstractC874845h9, list);
                                                        list.clear();
                                                        if (AbstractC42311tU.A01()) {
                                                            A0I(c44481xR);
                                                        } else {
                                                            InterfaceC873444p interfaceC873444p = c44481xR.A0B;
                                                            interfaceC873444p.Chm(new C46V() { // from class: X.7ux
                                                                public static final String __redex_internal_original_name = "SectionTree$3";

                                                                @Override // p000X.C46V
                                                                public void A00() {
                                                                    C44481xR.A0I(this.A00);
                                                                }
                                                            }, interfaceC873444p.Bc3() ? AbstractC10760Rg.A0Z("SectionTree.applyChangeSetsToTargetBackgroundAllowed - ", str4) : "");
                                                        }
                                                    }
                                                }
                                                if (zBc33) {
                                                    ComponentsSystrace.A00();
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                if (!zBc33) {
                                                    throw th;
                                                }
                                                ComponentsSystrace.A00();
                                                throw th;
                                            }
                                        } else if (AbstractC42311tU.A01()) {
                                            try {
                                                A0H(c44481xR);
                                            } catch (IndexOutOfBoundsException e) {
                                                throw A03(c44481xR.A03, c44481xR, e);
                                            }
                                        } else {
                                            InterfaceC873444p interfaceC873444p2 = c44481xR.A0B;
                                            String strA0Z = interfaceC873444p2.Bc3() ? AbstractC10760Rg.A0Z("SectionTree.postNewChangeSets - ", str4) : "";
                                            C46V c46v = new C46V() { // from class: X.2Sw
                                                public static final String __redex_internal_original_name = "SectionTree$2";

                                                @Override // p000X.C46V
                                                public void A00() {
                                                    C44481xR c44481xR2 = this.A00;
                                                    try {
                                                        C44481xR.A0H(c44481xR2);
                                                    } catch (IndexOutOfBoundsException e2) {
                                                        throw C44481xR.A03(c44481xR2.A03, c44481xR2, e2);
                                                    }
                                                }
                                            };
                                            if (c44481xR.A0D.compareAndSet(true, false)) {
                                                interfaceC873444p2.Chq(c46v, strA0Z);
                                            } else {
                                                interfaceC873444p2.Chm(c46v, strA0Z);
                                            }
                                        }
                                    }
                                    synchronized (c44481xR) {
                                        try {
                                            c44571xaA00.A00.clear();
                                            c44571xaA00.A01.clear();
                                            if (c44481xR.A0N) {
                                                break;
                                            }
                                            AbstractC874845h abstractC874845h10 = c44481xR.A03;
                                            abstractC874845hA0k = abstractC874845h10 != null ? abstractC874845h10.A0k(true) : null;
                                            AbstractC874845h abstractC874845h11 = c44481xR.A04;
                                            if (abstractC874845h11 != null) {
                                                abstractC874845hA0k2 = abstractC874845h11.A0k(false);
                                                if (abstractC874845hA0k2 != null) {
                                                    c44571xaA00 = C44571xa.A00(c44571xa);
                                                    c44481xR.A07 = true;
                                                }
                                            } else {
                                                abstractC874845hA0k2 = null;
                                            }
                                            c44481xR.A07 = false;
                                            c44481xR.A00 = 0;
                                        } catch (Throwable th6) {
                                            throw th6;
                                        }
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    if (!zBc32) {
                                        throw th;
                                    }
                                }
                            } else {
                                C45111yW c45111yW = c44481xR.A0H.A07;
                                AbstractC52182Sx abstractC52182Sx = c45111yW != null ? (AbstractC52182Sx) c45111yW.A01(AbstractC52182Sx.class) : null;
                                if (AbstractC45221yi.A00(abstractC52182Sx)) {
                                    abstractC52182Sx.A01("_changeset", "_end", abstractC52182Sx.A00);
                                }
                            }
                        }
                    }
                } catch (Throwable th8) {
                    throw th8;
                }
            }
            if (zBc3) {
                ComponentsSystrace.A00();
                if (str3 != null) {
                    ComponentsSystrace.A00();
                }
            }
            if (numA01 != null) {
                C18N.A1J(numA01);
            }
            AbstractC45231yj.A0A.addAndGet(1L);
            if (AbstractC42311tU.A01()) {
                AbstractC45231yj.A0B.addAndGet(1L);
            }
        } catch (Throwable th9) {
            if (zBc3) {
                ComponentsSystrace.A00();
                if (str3 != null) {
                    ComponentsSystrace.A00();
                }
            }
            if (numA01 != null) {
                C18N.A1J(numA01);
            }
            AbstractC45231yj.A0A.addAndGet(1L);
            if (AbstractC42311tU.A01()) {
                AbstractC45231yj.A0B.addAndGet(1L);
            }
            throw th9;
        }
    }

    public static boolean A0L(C5RX c5rx, int i) {
        int i2 = c5rx.A01.A00;
        if (i < i2 && i >= 0) {
            return true;
        }
        C2Nt.A00(C0RG.A01, "SectionTree:OutOfBoundsRequestFocus", AbstractC10760Rg.A0C(i, i2, "You are trying to request focus with offset on an index that is out of bounds: requested ", " , total "));
        return false;
    }

    public void A0M() {
        AbstractC874845h abstractC874845h;
        synchronized (this) {
            if (this.A0N) {
                throw AnonymousClass001.A0P("Calling refresh on a released tree");
            }
            abstractC874845h = this.A03;
        }
        if (abstractC874845h != null) {
            A0A(abstractC874845h);
        }
    }

    public void A0N() {
        synchronized (this) {
            this.A0N = true;
            this.A03 = null;
            this.A04 = null;
        }
        Map map = this.A0K;
        Iterator itA0u = C18O.A0u(map);
        while (itA0u.hasNext()) {
            itA0u.next();
        }
        map.clear();
        this.A02 = null;
        this.A08.A01();
    }

    public void A0O(int i, int i2, int i3, int i4, int i5) {
        AbstractC874845h abstractC874845h;
        synchronized (this) {
            abstractC874845h = this.A03;
        }
        if (abstractC874845h != null) {
            A0D(abstractC874845h, i, i2, i3, i4, i5);
        }
    }

    public synchronized void A0P(C52122Sr c52122Sr, String str, String str2) {
        if (this.A0L) {
            A0Q(c52122Sr, str, str2);
        } else {
            C44581xb c44581xb = this.A0I;
            c44581xb.A01();
            A06(c52122Sr, this, str, false);
            c44581xb.A02(str2, 2);
            AbstractC45231yj.A0D.addAndGet(1L);
        }
    }

    @NeverInline
    public synchronized void A0Q(C52122Sr c52122Sr, String str, String str2) {
        if (this.A0M) {
            A0P(c52122Sr, str, str2);
        } else {
            C44581xb c44581xb = this.A0J;
            c44581xb.A01();
            A06(c52122Sr, this, str, false);
            c44581xb.A02(str2, 3);
            AbstractC45231yj.A0C.addAndGet(1L);
        }
    }

    public void A0R(AbstractC874845h abstractC874845h) {
        AbstractC874845h abstractC874845h2;
        synchronized (this) {
            if (this.A0N) {
                throw AnonymousClass001.A0P("Setting root on a released tree");
            }
            AbstractC874845h abstractC874845h3 = this.A03;
            if ((abstractC874845h3 == null || abstractC874845h3.A0C != abstractC874845h.A0C) && ((abstractC874845h2 = this.A04) == null || abstractC874845h2.A0C != abstractC874845h.A0C)) {
                this.A04 = abstractC874845h != null ? abstractC874845h.A0k(false) : null;
                Integer numA01 = C1H9.A01("Section.SetRoot");
                if (numA01 != null) {
                    int iIntValue = numA01.intValue();
                    C74283ar c74283ar = new C74283ar(this, abstractC874845h, 1);
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    c74283ar.invoke(linkedHashMapA10);
                    C1H9.A04("Section.SetRoot", "-1", linkedHashMapA10, iIntValue);
                }
                try {
                    A0K(this, null, 0);
                } finally {
                    if (numA01 != null) {
                        C18N.A1J(numA01);
                    }
                }
            }
        }
    }

    public void A0S(AbstractC874845h abstractC874845h) {
        AbstractC874845h abstractC874845h2;
        if (this.A0N) {
            throw AnonymousClass001.A0P("Setting root on a released tree");
        }
        synchronized (this) {
            AbstractC874845h abstractC874845h3 = this.A03;
            if ((abstractC874845h3 == null || abstractC874845h3.A0C != abstractC874845h.A0C) && ((abstractC874845h2 = this.A04) == null || abstractC874845h2.A0C != abstractC874845h.A0C)) {
                this.A04 = abstractC874845h != null ? abstractC874845h.A0k(false) : null;
                this.A0J.A02(null, 1);
            }
        }
    }

    public void A0T(Integer num, String str, int i, int i2) {
        A05();
        C5RX c5rxA01 = A01(this, str);
        if (A0L(c5rxA01, i)) {
            C44551xY c44551xY = this.A0A;
            int i3 = c5rxA01.A00 + i;
            if (C44551xY.A01(c44551xY)) {
                c44551xY.A03.Cra(num, i3, i2);
            } else {
                C44551xY.A00(c44551xY, i3, 0);
            }
        }
    }

    public void A0U(String str, int i, int i2) {
        A05();
        C5RX c5rxA01 = A01(this, str);
        if (A0L(c5rxA01, i)) {
            C44551xY c44551xY = this.A0A;
            int i3 = c5rxA01.A00 + i;
            if (C44551xY.A01(c44551xY)) {
                c44551xY.A03.CrK(i3, i2);
            } else {
                C44551xY.A00(c44551xY, i3, i2);
            }
        }
    }
}
