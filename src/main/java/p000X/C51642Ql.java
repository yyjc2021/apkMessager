package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.video.exoserviceclient.FbVpsController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2Ql */
/* loaded from: classes2.dex */
public final class C51642Ql {
    public static final List A09 = AbstractC16250gj.A1H(2, 3, 4, 7, 1, 15);
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final AtomicBoolean A04;
    public final C0K4 A05;
    public final C0K4 A06;
    public final C0K4 A07;
    public final C273418w A08;

    public C51642Ql(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A03 = C273518x.A00(67028);
        this.A08 = C273518x.A00(67810);
        this.A02 = C273518x.A00(131160);
        this.A01 = C273518x.A00(16406);
        this.A04 = new AtomicBoolean(false);
        Integer num = C0RG.A01;
        this.A06 = AnonymousClass016.A00(num, new C61812rB(this, 17));
        this.A05 = AnonymousClass016.A00(num, new C61812rB(this, 16));
        this.A07 = AnonymousClass016.A00(num, new C61812rB(this, 18));
    }

    public static final C2A4 A00(C51642Ql c51642Ql) {
        return (C2A4) c51642Ql.A08.A00.get();
    }

    public static final List A01(Context context, C51642Ql c51642Ql, Integer num, Long l, List list, boolean z) {
        int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36598885213803229L);
        A00(c51642Ql).A0e(num, "prefetch");
        A00(c51642Ql).A0d(num, Integer.valueOf(iAxI), "media_attachment_fetch_limit");
        if (list.isEmpty() || iAxI <= 0) {
            C2A4.A00(A00(c51642Ql), num, "none_positive_media_message_fetch_limit", (short) 4);
            return C17700kr.A00;
        }
        A00(c51642Ql).A0e(num, "prefetch_runnable");
        RunnableC51652Qm runnableC51652Qm = new Runnable() { // from class: X.2Qm
            public static final String __redex_internal_original_name = "MediaMessagePrefetcher$prefetch$preFetchRunnable$1";
            public final /* synthetic */ int A00;
            public final /* synthetic */ Context A01;
            public final /* synthetic */ C51642Ql A02;
            public final /* synthetic */ Integer A03;
            public final /* synthetic */ Long A04;
            public final /* synthetic */ List A05;
            public final /* synthetic */ boolean A06;

            public RunnableC51652Qm(Context context2, C51642Ql c51642Ql2, Integer num2, Long l2, List list2, int iAxI2, boolean z2) {
                c51642Ql = c51642Ql2;
                list = list2;
                i = iAxI2;
                z = z2;
                context = context2;
                num = num2;
                l = l2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                long jA0w;
                C51642Ql c51642Ql2 = c51642Ql;
                FbUserSession fbUserSession = c51642Ql2.A00;
                if (C18N.A1X(C1CO.A03(), 72341079061109227L)) {
                    C271818c c271818cA00 = C271818c.A00(49291);
                    if (!((FbVpsController) c271818cA00.get()).A0K()) {
                        ((FbVpsController) c271818cA00.get()).A0E((C50942OhO) AbstractC29061Hl.A06(fbUserSession, 147562));
                    }
                }
                List<ThreadKey> list2 = list;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (ThreadKey threadKey : list2) {
                    if (threadKey.A19()) {
                        jA0w = threadKey.A01;
                    } else if (threadKey.A1S()) {
                        jA0w = threadKey.A0w();
                    }
                    arrayListA0t.add(C18N.A17(Long.valueOf(jA0w), threadKey));
                }
                Map mapA08 = C05A.A08(arrayListA0t);
                List list3 = C51642Ql.A09;
                int i = i;
                boolean z2 = z;
                C22565Ank c22565Ank = new C22565Ank(i, 3, context, c51642Ql2, num, l);
                C37771kB c37771kB = (C37771kB) C1C7.A05(fbUserSession, 98354);
                List listA0m = AbstractC12100Xa.A0m(mapA08.keySet());
                C187178rK c187178rK = new C187178rK(0, fbUserSession, mapA08, c22565Ank);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c37771kB, 0);
                C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
                int iA00 = AbstractC62092re.A00(c187178rK, c1070751eA07, "loadOrcaThreadAttachments");
                C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new C122945qc(c1070751eA07, c37771kB, listA0m, list3, iA00, i, z2), false), iA00);
            }
        };
        C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
        C1IT c1it = (C1IT) c51642Ql2.A03.A00.get();
        c1i7.A01 = runnableC51652Qm;
        c1i7.A03("ForegroundPrefetchMediaMessages");
        c1i7.A04 = list2.toString();
        c1i7.A02("DefaultIdle");
        c1it.A03(c1i7.A01(), "KeepExisting");
        A00(c51642Ql2).A0e(num2, "added_to_critical_path");
        return list2;
    }

    public final List A02(Context context, List list, Function1 function1, int i, long j) {
        C24750yX.A0G(list, 1);
        C24750yX.A0G(function1, 4);
        ArrayList arrayList = new ArrayList();
        C2A4 c2a4A00 = A00(this);
        Integer numValueOf = Integer.valueOf(i);
        c2a4A00.A0e(numValueOf, "thread_filter_start");
        C2A4 c2a4A002 = A00(this);
        C0K4 c0k4 = this.A05;
        c2a4A002.A0d(numValueOf, c0k4.getValue(), "include_open_thread");
        Iterator it = list.iterator();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (it.hasNext()) {
            ThreadSummary threadSummary = (ThreadSummary) it.next();
            if (i2 < 10) {
                ThreadKey threadKey = threadSummary.A0i;
                if (threadKey.A15()) {
                    i2++;
                    if (threadSummary.A2X) {
                        i5++;
                    }
                    if (((Boolean) function1.invoke(threadSummary)).booleanValue()) {
                        arrayList.add(threadKey);
                        i3++;
                    }
                } else if (((Boolean) c0k4.getValue()).booleanValue() && threadKey.A1S()) {
                    i2++;
                    if (threadSummary.A2X) {
                        i5++;
                    }
                    if (AnonymousClass001.A1U(function1.invoke(threadSummary))) {
                        arrayList.add(threadKey);
                        i4++;
                    }
                }
            }
        }
        A00(this).A0e(numValueOf, "thread_filter_end");
        A00(this).A0d(numValueOf, 10, "threads_to_prefetch_limit");
        A00(this).A0d(numValueOf, Integer.valueOf(i2), "thread_seen_count_actual");
        int i6 = i3 + i4;
        A00(this).A0d(numValueOf, Integer.valueOf(i6), "threads_to_prefetch_actual");
        A00(this).A0d(numValueOf, Boolean.valueOf(i6 == 10), "thread_limit_reached");
        A00(this).A0d(numValueOf, Integer.valueOf(i5), "thread_pinned_actual");
        A00(this).A0d(numValueOf, Integer.valueOf(i3), "thread_e2ee_actual");
        A00(this).A0d(numValueOf, Integer.valueOf(i4), "thread_open_actual");
        if (arrayList.isEmpty()) {
            C2A4.A00(A00(this), numValueOf, "no_filtered_thread_to_fetch", (short) 4);
        }
        return A01(context, this, numValueOf, Long.valueOf(j), arrayList, true);
    }
}
