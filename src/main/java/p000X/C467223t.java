package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* renamed from: X.23t */
/* loaded from: classes2.dex */
public final class C467223t implements InterfaceC89564Ft {
    public boolean A00;
    public final C467423v A01;
    public final C467423v A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05 = new C271918d(16430);
    public final ConcurrentHashMap A06;
    public final C467323u A07;

    public C467223t() {
        C271918d c271918d = new C271918d(16935);
        this.A03 = new C271818c(16717);
        this.A04 = new C271818c(16726);
        this.A06 = new ConcurrentHashMap();
        C467323u c467323u = new C467323u(this);
        this.A07 = c467323u;
        AbstractC272018e.A0F((C4MP) c271918d.get());
        try {
            C467423v c467423v = new C467423v();
            AbstractC272018e.A0D();
            this.A02 = c467423v;
            AbstractC272018e.A0F((C4MP) c271918d.get());
            C467423v c467423v2 = new C467423v();
            AbstractC272018e.A0D();
            this.A01 = c467423v2;
            ((C3GG) C272118f.A01(131081)).A00 = c467323u;
            String strBGD = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876138231956184L);
            if (strBGD != null) {
                String strTrim = strBGD.trim();
                if (!TextUtils.isEmpty(strTrim)) {
                    ImmutableSet immutableSetA09 = ImmutableSet.A09(strTrim.split(AbstractC93724aA.A00(285)));
                    C467723y.A00 = immutableSetA09;
                    immutableSetA09.size();
                }
            }
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            this.A00 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339670312159713L);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C470024w A00(C467223t c467223t, C469424q c469424q, boolean z) {
        EnumSet enumSet;
        LinkedList linkedListA00;
        int i;
        C470024w c470024w = new C470024w(c469424q);
        c470024w.addListener(new L7C() { // from class: X.24z
            public static final String __redex_internal_original_name = "JobOrchestratorImpl$5";
            public final /* synthetic */ C470024w A01;
            public final /* synthetic */ C469424q A02;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C470224z(C470024w c470024w2, C469424q c469424q2) {
                super("JobOrchestrator", "JobCallbackMgmtJob");
                c470024w = c470024w2;
                c469424q = c469424q2;
            }

            @Override // java.lang.Runnable
            public void run() {
                final C467223t c467223t2;
                final C469424q c469424q2;
                try {
                    try {
                        C1E6.A0B(c470024w);
                        c467223t2 = this.A00;
                        c469424q2 = c469424q;
                        AnonymousClass253 anonymousClass253 = (AnonymousClass253) c467223t2.A04.get();
                        String str = c469424q2.A05;
                        if (str != null) {
                            if (c469424q2.A06.contains(AnonymousClass244.A0A)) {
                                AnonymousClass253.A01(anonymousClass253, c469424q2);
                            }
                            if (anonymousClass253.A00) {
                                LinkedList linkedListA002 = AnonymousClass253.A00(anonymousClass253, str);
                                if (linkedListA002 != null) {
                                    synchronized (linkedListA002) {
                                        try {
                                            linkedListA002.remove(c469424q2);
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                                Map map = anonymousClass253.A03;
                                synchronized (map) {
                                    try {
                                        LinkedList linkedList = (LinkedList) map.get(str);
                                        if (linkedList != null && linkedList.isEmpty()) {
                                            map.remove(str);
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                        }
                        ((AnonymousClass240) c467223t2.A03.get()).A00(c469424q2.A00);
                    } catch (Error | RuntimeException | ExecutionException e) {
                        c467223t2 = this.A00;
                        c469424q2 = c469424q;
                        e.getMessage();
                        AnonymousClass240 anonymousClass240 = (AnonymousClass240) c467223t2.A03.get();
                        if (c469424q2.A06.contains(AnonymousClass244.A0F)) {
                            anonymousClass240.A00(c469424q2.A00);
                        }
                    }
                } catch (CancellationException unused) {
                    c467223t2 = this.A00;
                    c469424q2 = c469424q;
                    AnonymousClass240 anonymousClass2402 = (AnonymousClass240) c467223t2.A03.get();
                    if (c469424q2.A06.contains(AnonymousClass244.A0F)) {
                        anonymousClass2402.A00(c469424q2.A00);
                    }
                    if (c469424q2.A01 != null) {
                        C468724i c468724i = new C468724i(0);
                        c468724i.A04 = StringFormatUtil.formatStrLocaleSafe(AbstractC10760Rg.A0i("Cancellation Callback for job[", "]", c469424q2.A00), new Object[0]);
                        AnonymousClass244 anonymousClass244 = AnonymousClass244.A0B;
                        EnumSet enumSetNoneOf = c468724i.A06;
                        if (enumSetNoneOf == null) {
                            enumSetNoneOf = EnumSet.noneOf(AnonymousClass244.class);
                            c468724i.A06 = enumSetNoneOf;
                        }
                        enumSetNoneOf.add(anonymousClass244);
                        c468724i.A03 = new Runnable() { // from class: X.4xR
                            public static final String __redex_internal_original_name = "JobOrchestratorImpl$2";

                            @Override // java.lang.Runnable
                            public void run() {
                                C469424q c469424q3 = c469424q2;
                                C468524g c468524g = c469424q3.A01;
                                c468524g.A01.A02(c468524g.A00.A02, c469424q3.A00);
                            }
                        };
                        C467223t.A00(c467223t2, c468724i.A00(), true);
                    }
                }
                if (c467223t2.A00) {
                    c467223t2.A06.remove(Integer.valueOf(c469424q2.A00));
                }
            }
        }, (Executor) c467223t.A05.get());
        AnonymousClass253 anonymousClass253 = (AnonymousClass253) c467223t.A04.get();
        String str = c469424q2.A05;
        if (str != null) {
            synchronized (anonymousClass253) {
                enumSet = c469424q2.A06;
                AnonymousClass244 anonymousClass244 = AnonymousClass244.A0F;
                if (enumSet.contains(anonymousClass244)) {
                    if (anonymousClass253.A00) {
                        LinkedList linkedListA002 = AnonymousClass253.A00(anonymousClass253, str);
                        if (linkedListA002 != null) {
                            synchronized (linkedListA002) {
                                try {
                                    if (!linkedListA002.isEmpty()) {
                                        ListIterator listIterator = linkedListA002.listIterator(linkedListA002.size());
                                        while (listIterator.hasPrevious()) {
                                            C469424q c469424q2 = (C469424q) listIterator.previous();
                                            if (c469424q2 != null && c469424q2.A06.contains(anonymousClass244)) {
                                                i = c469424q2.A00;
                                                if (i != -1) {
                                                }
                                            }
                                        }
                                    }
                                } finally {
                                }
                            }
                        }
                    } else {
                        ArrayList arrayList = (ArrayList) anonymousClass253.A02.get(str);
                        if (arrayList != null && !arrayList.isEmpty()) {
                            int size = arrayList.size();
                            do {
                                size--;
                                if (size < 0) {
                                    break;
                                }
                            } while (!((C469424q) arrayList.get(size)).A06.contains(anonymousClass244));
                            i = ((C469424q) arrayList.get(size)).A00;
                            if (i != -1) {
                                AnonymousClass240 anonymousClass240 = (AnonymousClass240) anonymousClass253.A01.get();
                                int i2 = c469424q2.A00;
                                ConcurrentHashMap concurrentHashMap = anonymousClass240.A01;
                                Integer numValueOf = Integer.valueOf(i2);
                                ConcurrentSkipListSet concurrentSkipListSet = (ConcurrentSkipListSet) concurrentHashMap.get(numValueOf);
                                if (concurrentSkipListSet == null) {
                                    concurrentSkipListSet = new ConcurrentSkipListSet();
                                }
                                Integer numValueOf2 = Integer.valueOf(i);
                                concurrentSkipListSet.add(numValueOf2);
                                concurrentHashMap.putIfAbsent(numValueOf, concurrentSkipListSet);
                                ConcurrentHashMap concurrentHashMap2 = anonymousClass240.A02;
                                ConcurrentSkipListSet concurrentSkipListSet2 = (ConcurrentSkipListSet) concurrentHashMap2.get(numValueOf2);
                                if (concurrentSkipListSet2 == null) {
                                    concurrentSkipListSet2 = new ConcurrentSkipListSet();
                                }
                                concurrentSkipListSet2.add(numValueOf);
                                concurrentHashMap2.putIfAbsent(numValueOf2, concurrentSkipListSet2);
                            }
                        }
                    }
                }
                if (anonymousClass253.A00) {
                    Map map = anonymousClass253.A03;
                    synchronized (map) {
                        try {
                            linkedListA00 = AnonymousClass253.A00(anonymousClass253, str);
                            if (linkedListA00 == null) {
                                linkedListA00 = new LinkedList();
                                map.put(str, linkedListA00);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    synchronized (linkedListA00) {
                        try {
                            linkedListA00.add(c469424q2);
                        } finally {
                        }
                    }
                } else {
                    Map map2 = anonymousClass253.A02;
                    ArrayList arrayList2 = (ArrayList) map2.get(str);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        map2.put(str, arrayList2);
                    }
                    arrayList2.add(c469424q2);
                }
            }
            if (enumSet.contains(AnonymousClass244.A09)) {
                AnonymousClass253.A01(anonymousClass253, c469424q2);
            }
        }
        AnonymousClass240 anonymousClass2402 = (AnonymousClass240) c467223t.A03.get();
        int i3 = c469424q2.A00;
        ConcurrentSkipListSet concurrentSkipListSet3 = anonymousClass2402.A03;
        Integer numValueOf3 = Integer.valueOf(i3);
        concurrentSkipListSet3.remove(numValueOf3);
        EnumSet enumSet2 = c469424q2.A06;
        C467423v c467423v = (enumSet2 == null || !enumSet2.contains(AnonymousClass244.A0B)) ? c467223t.A01 : c467223t.A02;
        C467523w c467523w = c467423v.A03;
        synchronized (c470024w2) {
            c470024w2.A00 = c467523w;
        }
        C0M4 c0m4 = c467423v.A06;
        Map map3 = ((AnonymousClass256) c0m4.get()).A02;
        if (map3.get(numValueOf3) == null) {
            map3.put(numValueOf3, new AnonymousClass257());
        }
        AnonymousClass256 anonymousClass256 = (AnonymousClass256) c0m4.get();
        AnonymousClass257 anonymousClass257 = (AnonymousClass257) anonymousClass256.A02.get(numValueOf3);
        if (anonymousClass257 != null) {
            anonymousClass257.A01 = ((C0Js) anonymousClass256.A00.get()).now();
        }
        c467423v.A01.addLast(new AnonymousClass258(c470024w2, c469424q2));
        if (z) {
            c467423v.A01();
        }
        c467223t.A06.put(numValueOf3, c470024w2);
        return c470024w2;
    }
}
