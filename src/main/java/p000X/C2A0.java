package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.loader.event.OnInboxDataChanged;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mci.Localization;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2A0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2A0 implements InterfaceC30531Og {
    public Map A01;
    public final Context A02;
    public final FbUserSession A03;
    public final C273418w A05;
    public final C273418w A06;
    public final Integer A07;
    public final List A08;
    public final C0K4 A0A;
    public final C0K4 A0B;
    public final C0K4 A0C;
    public final C0K4 A0D;
    public final Function1 A0E;
    public final C273418w A04 = C273518x.A00(131160);
    public final C273418w A0F = C273518x.A00(67810);
    public final AtomicBoolean A09 = new AtomicBoolean();
    public long A00 = Long.MIN_VALUE;

    public C2A0(FbUserSession fbUserSession, Context context) {
        this.A02 = context;
        this.A03 = fbUserSession;
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 68064);
        Integer num = C0RG.A01;
        this.A0A = AnonymousClass016.A00(num, new C61812rB(this, 19));
        this.A0C = AnonymousClass016.A00(num, new C61812rB(this, 21));
        this.A0B = AnonymousClass016.A00(num, new C61812rB(this, 20));
        this.A06 = C273518x.A00(16758);
        this.A07 = C0RG.A0u;
        this.A0D = AnonymousClass016.A00(num, new C61812rB(this, 22));
        this.A0E = new C61792r9(this, 35);
        this.A08 = AbstractC16250gj.A1H(String.valueOf(Localization.getLocalizedStringV2(3960370133L, new String[]{""})), String.valueOf(Localization.getLocalizedStringV2(3621454483L, new String[]{""})), String.valueOf(Localization.getLocalizedStringV2(2934729541L, new String[]{""})), String.valueOf(Localization.getLocalizedStringV2(3601791933L, new String[]{""})));
    }

    private final C2A4 A00() {
        return (C2A4) this.A0F.A00.get();
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0115, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02db  */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.AbstractMap, java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v3, types: [X.0Fu] */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C2A4 c2a4A00;
        String str2;
        ?? map;
        String str3;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.messaging.inbox.loader.event.OnInboxDataChanged")) {
            throw C18P.A0c(str);
        }
        OnInboxDataChanged onInboxDataChanged = (OnInboxDataChanged) interfaceC872644c;
        C24750yX.A0G(onInboxDataChanged, 0);
        int iHashCode = onInboxDataChanged.hashCode();
        C0M4 c0m4 = this.A04.A00;
        long jNow = ((InterfaceC17960lN) c0m4.get()).now();
        C2A4 c2a4A002 = A00();
        FbUserSession fbUserSession = this.A03;
        C0M4 c0m42 = c2a4A002.A00.A00;
        if (!((QuickPerformanceLogger) c0m42.get()).isMarkerOn(454044920, iHashCode)) {
            ((LightweightQuickPerformanceLogger) c0m42.get()).markerStartWithCancelPolicy(454044920, true, iHashCode);
        }
        Integer numValueOf = Integer.valueOf(iHashCode);
        c2a4A002.A0d(numValueOf, numValueOf, "instance_id");
        C35581gE c35581gE = onInboxDataChanged.A00;
        c2a4A002.A0d(numValueOf, Integer.valueOf(c35581gE.A01.size()), "inbox_items_size");
        c2a4A002.A0d(numValueOf, Integer.valueOf(c35581gE.A00().size()), "thread_summaries_size");
        boolean z = ((C2A6) this.A06.A00.get()).A03(C0RG.A00);
        A00().A0d(numValueOf, Boolean.valueOf(z), "is_semi_free");
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 68065);
        C2A4 c2a4A003 = A00();
        C0K4 c0k4 = this.A0D;
        c2a4A003.A0d(numValueOf, c0k4.getValue(), "early_prefetch_policy_check");
        C2A4 c2a4A004 = A00();
        C0K4 c0k42 = this.A0B;
        c2a4A004.A0d(numValueOf, c0k42.getValue(), "enable_prefetch_on_unread_thread_change");
        C17700kr c17700kr = C17700kr.A00;
        if (((Boolean) c0k42.getValue()).booleanValue()) {
            A00().A0e(numValueOf, "unread_thread_change_check_start");
            ImmutableList immutableListA00 = c35581gE.A00();
            if (immutableListA00 == null) {
                map = C05A.A0E();
            } else {
                map = new HashMap();
                Iterator it = immutableListA00.iterator();
                while (it.hasNext()) {
                    ThreadSummary threadSummary = (ThreadSummary) it.next();
                    if (threadSummary.A0O > 0) {
                        map.put(threadSummary.A0i, threadSummary);
                    }
                }
            }
            A00().A0d(numValueOf, Integer.valueOf(map.keySet().size()), "unread_thread_count");
            Map map2 = this.A01;
            List list = this.A08;
            C24750yX.A0G(list, 2);
            ?? arrayList = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                ThreadSummary threadSummary2 = (ThreadSummary) entry.getValue();
                if (threadSummary2.A0O != 0 && ((str3 = threadSummary2.A21) == null || str3.length() != 0)) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            String str4 = (String) it2.next();
                            if (str3 != null && AbstractC18130li.A0V(str3, str4, false)) {
                                if (map2 != null && map2.containsKey(key)) {
                                    long j = threadSummary2.A0N;
                                    Object obj = map2.get(key);
                                    if (obj == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    if (j > ((ThreadSummary) obj).A0N) {
                                    }
                                }
                                arrayList.add(threadSummary2);
                            }
                        }
                    }
                }
            }
            A00().A0d(numValueOf, Integer.valueOf(arrayList.size()), "unread_media_thread_change_count");
            this.A01 = map;
            A00().A0e(numValueOf, "unread_thread_change_check_end");
            c17700kr = arrayList;
        }
        if (z && ((Boolean) this.A0C.getValue()).booleanValue()) {
            c2a4A00 = A00();
            str2 = "early_cancel_for_semi_free";
        } else {
            C2AD c2ad = (C2AD) c273418wA02.A00.get();
            if (c2ad != null) {
                Integer num = this.A07;
                C24750yX.A0G(num, 0);
                if (!C2AD.A00(c2ad, C0RG.A0N, num) && C18P.A1Z(c0k4)) {
                    c2a4A00 = A00();
                    str2 = "early_cancel_for_prefetch_policy";
                } else if (!c35581gE.A00().isEmpty()) {
                    C0K4 c0k43 = this.A0A;
                    if (((Number) c0k43.getValue()).intValue() > 0) {
                        long jA0F = C18P.A0F(c0m4);
                        long j2 = this.A00;
                        if (j2 == Long.MIN_VALUE || jA0F - j2 >= C18P.A0A(c0k43)) {
                            this.A00 = jA0F;
                        }
                        if (((C51642Ql) this.A05.A00.get()).A02(this.A02, c35581gE.A00(), this.A0E, iHashCode, jNow).isEmpty()) {
                            this.A09.set(true);
                            return;
                        }
                        return;
                    }
                    AtomicBoolean atomicBoolean = this.A09;
                    if (atomicBoolean.get()) {
                        if (((Boolean) c0k42.getValue()).booleanValue() && !c17700kr.isEmpty()) {
                            A00().A0d(numValueOf, Integer.valueOf(c17700kr.size()), "prefetch_via_threadSummaryListChange");
                            ((C51642Ql) C273418w.A0D(this.A05)).A02(this.A02, c17700kr, this.A0E, iHashCode, jNow);
                            return;
                        } else {
                            A00().A0d(numValueOf, Boolean.valueOf(atomicBoolean.get()), "has_prefetch_after_cold_start");
                            A00().A0d(numValueOf, Long.valueOf(this.A00), "last_prefetch_ts_ms");
                            A00().A0d(numValueOf, Integer.valueOf(((Number) c0k43.getValue()).intValue()), "cool_down_interval_ms");
                            c2a4A00 = A00();
                            str2 = ((Number) c0k43.getValue()).intValue() > 0 ? "no_fetch_when_cool_down" : "fetch_only_once_and_already_done";
                        }
                    }
                    if (((C51642Ql) this.A05.A00.get()).A02(this.A02, c35581gE.A00(), this.A0E, iHashCode, jNow).isEmpty()) {
                    }
                } else {
                    c2a4A00 = A00();
                    str2 = "no_fetch_zero_thread";
                }
            }
        }
        C2A4.A00(c2a4A00, numValueOf, str2, (short) 4);
    }
}
