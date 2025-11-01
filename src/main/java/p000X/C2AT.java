package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.followup.plugins.metadataloader.followup.InboxFollowupsMetadataLoader;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.2AT */
/* loaded from: classes2.dex */
public final class C2AT {
    public C3GQ A00;
    public C69623Gq A01;
    public String A02;
    public String A03;
    public List A04;
    public Map A05;
    public final Context A06;
    public final FbUserSession A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C2AU A0H;
    public final Map A0I;
    public final Map A0J;
    public final Map A0K;
    public final Map A0L;
    public final Map A0M;
    public final ConcurrentMap A0N;
    public final C0K4 A0O;
    public final C273418w A0P;
    public final C273418w A0Q;
    public final C273418w A0R;
    public final C2AX A0S;

    public C2AT(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A07 = fbUserSession;
        this.A06 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A0B = C273518x.A00(65663);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        C273318u.A01(contextA00, 66203);
        this.A09 = C273518x.A00(131160);
        this.A0G = C273518x.A00(32777);
        this.A08 = C273518x.A00(16422);
        this.A0D = AbstractC29061Hl.A02(fbUserSession, 16585);
        this.A0O = AnonymousClass016.A00(C0RG.A0C, new C61812rB(this, 31));
        this.A0F = AbstractC29061Hl.A02(fbUserSession, 68254);
        this.A0R = C273518x.A00(16494);
        this.A0A = C273318u.A00(67904);
        this.A0C = C273318u.A00(98344);
        this.A0Q = C273518x.A00(68545);
        this.A0H = (C2AU) C1C7.A01(null, null, fbUserSession, 68535);
        this.A0P = AbstractC29061Hl.A02(fbUserSession, 67941);
        this.A0E = AbstractC29061Hl.A02(fbUserSession, 16665);
        this.A0J = new LinkedHashMap();
        this.A0N = new ConcurrentHashMap();
        this.A0L = new LinkedHashMap();
        this.A0K = new LinkedHashMap();
        this.A04 = C17700kr.A00;
        C2AV c2av = C2AV.A03;
        C03R c03r = new C03R(c2av, new LinkedHashMap());
        C2AV c2av2 = C2AV.A02;
        this.A0I = C05A.A07(c03r, new C03R(c2av2, new LinkedHashMap()));
        this.A05 = C05A.A07(new C03R(c2av, new LinkedHashMap()), new C03R(c2av2, new LinkedHashMap()));
        this.A0S = (C2AX) AbstractC272018e.A05(83151);
        this.A0M = new LinkedHashMap();
    }

    public static final long A00(ThreadKey threadKey) {
        return threadKey.A1T() ? threadKey.A1F() ? threadKey.A02 : threadKey.A04 : threadKey.A01;
    }

    public static final C51372Pc A01(C2AT c2at) {
        return (C51372Pc) c2at.A0P.A00.get();
    }

    private final QuickPerformanceLogger A02() {
        return (QuickPerformanceLogger) this.A0R.A00.get();
    }

    public static final C1Tk A03(C2AT c2at) {
        return (C1Tk) c2at.A0Q.A00.get();
    }

    public static final void A04(C2AT c2at, List list, int i, boolean z) {
        ArrayList arrayListA0t;
        QuickPerformanceLogger quickPerformanceLoggerA02;
        short s;
        ThreadSummary threadSummary;
        Collection collectionValues;
        boolean zA12;
        Set setKeySet;
        Set setKeySet2;
        int iHashCode = list.hashCode();
        c2at.A02().markerStart(708055225, iHashCode, false);
        C2AV c2av = z ? C2AV.A03 : C2AV.A02;
        Map map = c2at.A05;
        Map mapA12 = C18N.A12(c2av, map);
        if (mapA12 == null || (setKeySet2 = mapA12.keySet()) == null) {
            arrayListA0t = null;
        } else {
            arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : setKeySet2) {
                String str = (String) obj;
                C51372Pc c51372PcA01 = A01(c2at);
                C24750yX.A0G(str, 0);
                C03R c03rA01 = C51372Pc.A01(c51372PcA01, str, z);
                if (c03rA01 != null && AnonymousClass001.A01(c03rA01.second) > 0) {
                    arrayListA0t.add(obj);
                }
            }
        }
        Map mapA122 = C18N.A12(c2av, map);
        if ((mapA122 == null || (setKeySet = mapA122.keySet()) == null || !setKeySet.isEmpty()) && (arrayListA0t == null || !(!arrayListA0t.isEmpty()))) {
            quickPerformanceLoggerA02 = c2at.A02();
            s = 467;
        } else {
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            for (Object obj2 : list) {
                ThreadSummary threadSummary2 = (ThreadSummary) obj2;
                if (C273418w.A0K(c2at.A0C) && c2at.A06()) {
                    zA12 = threadSummary2.A0i.A1J();
                } else {
                    ThreadKey threadKey = threadSummary2.A0i;
                    if (ThreadKey.A0q(threadKey)) {
                        arrayListA0t2.add(obj2);
                    } else {
                        zA12 = threadKey.A12();
                    }
                }
                if (zA12) {
                    arrayListA0t2.add(obj2);
                }
            }
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            for (Object obj3 : list) {
                if (!arrayListA0t2.contains(obj3)) {
                    arrayListA0t3.add(obj3);
                }
            }
            ArrayList arrayListA0e = AbstractC12100Xa.A0e(arrayListA0t3, arrayListA0t2);
            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
            Iterator it = arrayListA0e.iterator();
            while (it.hasNext()) {
                ThreadSummary threadSummaryA0M = C18N.A0M(it);
                if (arrayListA0t4.size() == i) {
                    break;
                } else if (c2at.A0A(threadSummaryA0M, z)) {
                    arrayListA0t4.add(threadSummaryA0M);
                }
            }
            Map map2 = c2at.A0I;
            Map mapA123 = C18N.A12(c2av, map2);
            List listA0m = (mapA123 == null || (collectionValues = mapA123.values()) == null) ? C17700kr.A00 : AbstractC12100Xa.A0m(collectionValues);
            if (!arrayListA0t4.isEmpty()) {
                c2at.A02().markerPoint(708055225, iHashCode, "update_eligible_thread");
                Map mapA124 = C18N.A12(c2av, map2);
                if (mapA124 != null) {
                    mapA124.clear();
                }
                Iterator it2 = arrayListA0t4.iterator();
                while (it2.hasNext()) {
                    ThreadSummary threadSummaryA0M2 = C18N.A0M(it2);
                    Map mapA125 = C18N.A12(c2av, map2);
                    if (mapA125 != null) {
                        String strA0z = threadSummaryA0M2.A0i.A0z();
                        C24750yX.A0C(strA0z);
                        mapA125.put(strA0z, threadSummaryA0M2);
                    }
                }
                if (arrayListA0t != null) {
                    Iterator it3 = arrayListA0t.iterator();
                    while (it3.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it3);
                        if (!(arrayListA0t4 instanceof Collection) || !arrayListA0t4.isEmpty()) {
                            Iterator it4 = arrayListA0t4.iterator();
                            while (it4.hasNext()) {
                                if (C24750yX.areEqual(C18N.A0M(it4).A0i.A0z(), strA0h)) {
                                    break;
                                }
                            }
                        }
                        Map mapA126 = C18N.A12(c2av, map);
                        if (mapA126 != null) {
                            mapA126.remove(strA0h);
                        }
                        A01(c2at).A04(strA0h, z);
                        Map mapA127 = C18N.A12(c2av, map);
                        if (mapA127 != null && (threadSummary = (ThreadSummary) mapA127.get(strA0h)) != null) {
                            C54022as.A00(z ? EnumC54032at.FOLLOW_UP : EnumC54032at.FOLLOW_UP_RECEIVER, threadSummary, (C54022as) C273418w.A0D(c2at.A0F), 6);
                        }
                    }
                }
            } else if (!listA0m.isEmpty()) {
                c2at.A02().markerPoint(708055225, iHashCode, "validate_current_thread");
                Iterator it5 = listA0m.iterator();
                while (it5.hasNext()) {
                    A09(C18N.A0M(it5), c2at, z);
                }
            }
            c2at.A02().markerAnnotate(708055225, iHashCode, "tag_type", z ? "sender_tag" : "receiver_tag");
            QuickPerformanceLogger quickPerformanceLoggerA022 = c2at.A02();
            Map mapA128 = C18N.A12(c2av, map2);
            quickPerformanceLoggerA022.markerAnnotate(708055225, iHashCode, "num_tagged_threads", mapA128 != null ? mapA128.size() : -1);
            quickPerformanceLoggerA02 = c2at.A02();
            s = 2;
        }
        quickPerformanceLoggerA02.markerEnd(708055225, iHashCode, s);
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0133 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A05(C2AT c2at, List list, boolean z) {
        ThreadSummary threadSummary;
        ThreadKey threadKey;
        Iterator it;
        Object next;
        ThreadSummary threadSummary2;
        Collection collectionValues;
        Object next2;
        Collection collectionValues2;
        C2AV c2av = z ? C2AV.A03 : C2AV.A02;
        Map map = c2at.A05;
        Map map2 = (Map) map.get(c2av);
        if (map2 != null && (collectionValues2 = map2.values()) != null) {
            threadSummary = (ThreadSummary) AbstractC12100Xa.A0O(collectionValues2);
            if (threadSummary != null) {
                threadKey = threadSummary.A0i;
                if (threadKey != null) {
                    C51372Pc c51372PcA01 = A01(c2at);
                    String strA0z = threadKey.A0z();
                    C24750yX.A0C(strA0z);
                    C03R c03rA01 = C51372Pc.A01(c51372PcA01, strA0z, z);
                    if (c03rA01 == null || AnonymousClass001.A01(c03rA01.second) <= 0) {
                        return;
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                ThreadSummary threadSummary3 = (ThreadSummary) obj;
                if (!((Boolean) c2at.A0C.A00.get()).booleanValue() || !c2at.A06()) {
                    ThreadKey threadKey2 = threadSummary3.A0i;
                    if (ThreadKey.A0q(threadKey2) || threadKey2.A12()) {
                        arrayList.add(obj);
                    }
                } else if (threadSummary3.A0i.A1J()) {
                    arrayList.add(obj);
                }
            }
            it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = it.next();
                    if (c2at.A0A((ThreadSummary) next, z)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            threadSummary2 = (ThreadSummary) next;
            if (threadSummary2 == null) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (c2at.A0A((ThreadSummary) next2, z)) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                threadSummary2 = (ThreadSummary) next2;
            }
            Map map3 = c2at.A0I;
            Map map4 = (Map) map3.get(c2av);
            ThreadSummary threadSummary4 = (map4 != null || (collectionValues = map4.values()) == null) ? null : (ThreadSummary) AbstractC12100Xa.A0O(collectionValues);
            if (threadSummary2 != null) {
                if (threadSummary4 != null) {
                    A09(threadSummary4, c2at, z);
                    return;
                }
                return;
            }
            String strA0z2 = threadKey != null ? threadKey.A0z() : null;
            ThreadKey threadKey3 = threadSummary2.A0i;
            if (C24750yX.areEqual(strA0z2, threadKey3.A0z())) {
                return;
            }
            map3.put(c2av, C05A.A07(new C03R(threadKey3.A0z(), threadSummary2)));
            if (threadKey != null) {
                Map mapA12 = C18N.A12(c2av, map);
                if (mapA12 != null) {
                    mapA12.remove(threadKey.A0z());
                }
                C51372Pc c51372PcA012 = A01(c2at);
                String strA0z3 = threadKey.A0z();
                C24750yX.A0C(strA0z3);
                c51372PcA012.A04(strA0z3, z);
                C54022as c54022as = (C54022as) C273418w.A0D(c2at.A0F);
                C24750yX.A0G(threadSummary, 0);
                C54022as.A00(z ? EnumC54032at.FOLLOW_UP : EnumC54032at.FOLLOW_UP_RECEIVER, threadSummary, c54022as, 6);
                return;
            }
            return;
        }
        threadSummary = null;
        threadKey = null;
        ArrayList arrayList2 = new ArrayList();
        while (r8.hasNext()) {
        }
        it = arrayList2.iterator();
        while (true) {
            if (!it.hasNext()) {
            }
        }
        threadSummary2 = (ThreadSummary) next;
        if (threadSummary2 == null) {
        }
        Map map32 = c2at.A0I;
        Map map42 = (Map) map32.get(c2av);
        if (map42 != null) {
        }
        if (threadSummary2 != null) {
        }
    }

    private final boolean A06() {
        C1Tk c1TkA03 = A03(this);
        boolean zBooleanValue = ((Boolean) this.A0C.A00.get()).booleanValue();
        return ((MobileConfigUnsafeContext) C1Tk.A00(c1TkA03)).Ac4(zBooleanValue ? 36321962898704853L : 36321962898770390L);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x002a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A07(FbUserSession fbUserSession, C2PV c2pv, ThreadSummary threadSummary, boolean z, boolean z2) {
        C24750yX.A0G(threadSummary, 1);
        C24750yX.A0G(c2pv, 2);
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey.A12() || ThreadKey.A0q(threadKey)) {
            C272118f.A01(68133);
            if (!C51682Qq.A00(String.valueOf(threadKey.A0w())) && threadSummary.A0c == EnumC28011By.A0M && !C2P5.A0G(threadSummary) && threadSummary.A29 && (!C2P5.A0H(threadSummary)) && !c2pv.A01(fbUserSession, threadSummary, false)) {
                return true;
            }
        } else if (threadKey.A1L()) {
            if (z) {
            }
        } else if (threadKey.A1J()) {
            z = z2;
            if (z) {
            }
        }
        return false;
    }

    private final boolean A08(ThreadSummary threadSummary) {
        Capabilities capabilities;
        if (threadSummary.A0i.A1J() && (((Boolean) this.A0C.A00.get()).booleanValue() || (capabilities = threadSummary.A13) == null || !capabilities.A00(223))) {
            return A06();
        }
        return false;
    }

    public static final boolean A09(ThreadSummary threadSummary, C2AT c2at, boolean z) {
        int i;
        Map mapA12;
        int iIntValue;
        Map map;
        Map map2 = c2at.A05;
        C2AV c2av = C2AV.A03;
        Map map3 = (Map) map2.get(c2av);
        if ((map3 != null ? map3.get(threadSummary.A0i.A0z()) : null) != null || ((map = (Map) map2.get(C2AV.A02)) != null && map.get(threadSummary.A0i.A0z()) != null)) {
            if (!z) {
                c2av = C2AV.A02;
            }
            C51372Pc c51372PcA01 = A01(c2at);
            C24750yX.A0G(threadSummary, 0);
            ThreadKey threadKey = threadSummary.A0i;
            String strA0z = threadKey.A0z();
            C24750yX.A0C(strA0z);
            C03R c03rA01 = C51372Pc.A01(c51372PcA01, strA0z, z);
            if (c03rA01 == null || (iIntValue = ((Number) c03rA01.second).intValue()) < 0) {
                i = 2;
            } else if (iIntValue >= 100) {
                i = 4;
            } else if (iIntValue > A03(c2at).A02() && iIntValue < 10) {
                i = 3;
            } else if (!A07(c2at.A07, (C2PV) c2at.A0A.A00.get(), threadSummary, true, true)) {
                i = C2P5.A0H(threadSummary) ? 0 : 2;
                C51372Pc c51372PcA012 = A01(c2at);
                String strA0z2 = threadKey.A0z();
                C24750yX.A0C(strA0z2);
                c51372PcA012.A04(strA0z2, z);
            } else {
                if (c2at.A0A(threadSummary, z)) {
                    return true;
                }
                C51372Pc c51372PcA013 = A01(c2at);
                String strA0z3 = threadKey.A0z();
                C24750yX.A0C(strA0z3);
                c51372PcA013.A04(strA0z3, z);
                i = 5;
            }
            Map mapA122 = C18N.A12(c2av, map2);
            if (mapA122 != null) {
                mapA122.remove(threadKey.A0z());
            }
            C54022as.A00(z ? EnumC54032at.FOLLOW_UP : EnumC54032at.FOLLOW_UP_RECEIVER, threadSummary, (C54022as) C273418w.A0D(c2at.A0F), i);
            Map map4 = c2at.A0I;
            Map mapA123 = C18N.A12(c2av, map4);
            if (mapA123 != null && mapA123.get(threadKey.A0z()) != null && (mapA12 = C18N.A12(c2av, map4)) != null) {
                mapA12.remove(threadKey.A0z());
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:256:0x02cb, code lost:
    
        if ((r0 != null ? r0.floatValue() : 0.0f) >= r7) goto L222;
     */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0350 A[PHI: r19
      0x0350: PHI (r19v2 boolean) = (r19v0 boolean), (r19v3 boolean) binds: [B:179:0x00d0, B:177:0x00cc] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A0A(ThreadSummary threadSummary, boolean z) {
        UserKey userKey;
        String str;
        ParticipantInfo participantInfo;
        long jNow;
        int iAxI;
        InterfaceC90164Io interfaceC90164IoA00;
        long j;
        boolean z2;
        C03R c03rA01;
        Object objValueOf;
        Number number;
        String str2;
        ParticipantInfo participantInfo2;
        String str3;
        C672132o c672132o;
        C672132o c672132o2;
        String str4;
        A02().markerStart(708055827, threadSummary.hashCode(), false);
        A02().markerAnnotate(708055827, threadSummary.hashCode(), "tag_type", z ? "sender_tag" : "receiver_tag");
        QuickPerformanceLogger quickPerformanceLoggerA02 = A02();
        int iHashCode = threadSummary.hashCode();
        ThreadKey threadKey = threadSummary.A0i;
        boolean zA15 = threadKey.A15();
        quickPerformanceLoggerA02.markerAnnotate(708055827, iHashCode, "is_e2ee", String.valueOf(zA15));
        QuickPerformanceLogger quickPerformanceLoggerA022 = A02();
        int iHashCode2 = threadSummary.hashCode();
        ImmutableList immutableList = threadSummary.A1B;
        quickPerformanceLoggerA022.markerAnnotate(708055827, iHashCode2, "group_size", immutableList.size());
        A02().markerPoint(708055827, threadSummary.hashCode(), "check_tag_type");
        ParticipantInfo participantInfo3 = threadSummary.A0e;
        if (z) {
            if (C24750yX.areEqual(participantInfo3 != null ? participantInfo3.A0G.f3830id : null, threadSummary.A1r)) {
                A02().markerPoint(708055827, threadSummary.hashCode(), "check_last_message_timestamp");
                if (z) {
                    boolean z3 = true;
                    if (!A08(threadSummary)) {
                        z3 = false;
                        if (z) {
                            jNow = ((InterfaceC17960lN) this.A09.A00.get()).now() - threadSummary.A0N;
                            InterfaceC90164Io interfaceC90164IoA002 = C1Tk.A00(A03(this));
                            if (z3) {
                                iAxI = (int) ((MobileConfigUnsafeContext) interfaceC90164IoA002).AxI(36603437875272511L);
                                interfaceC90164IoA00 = C1Tk.A00(A03(this));
                                j = 36603437875338048L;
                            } else {
                                iAxI = (int) ((MobileConfigUnsafeContext) interfaceC90164IoA002).AxI(36603437873830714L);
                                interfaceC90164IoA00 = C1Tk.A00(A03(this));
                                j = 36603437873896251L;
                            }
                        } else {
                            jNow = ((InterfaceC17960lN) this.A09.A00.get()).now() - threadSummary.A0C;
                            iAxI = (int) ((MobileConfigUnsafeContext) C1Tk.A00(A03(this))).AxI(36603437873568568L);
                            interfaceC90164IoA00 = C1Tk.A00(A03(this));
                            j = 36603437873634105L;
                        }
                        int iAxI2 = (int) ((MobileConfigUnsafeContext) interfaceC90164IoA00).AxI(j);
                        if (jNow >= iAxI * 3600000 && jNow < iAxI2 * 3600000) {
                            if (z || !threadKey.A1L() || (c672132o2 = (C672132o) this.A0K.get(Long.valueOf(threadKey.A0w()))) == null || (str4 = c672132o2.A00) == null) {
                                z2 = false;
                                A02().markerPoint(708055827, threadSummary.hashCode(), "check_tag_added_before");
                                C51372Pc c51372PcA01 = A01(this);
                                String strA0z = threadKey.A0z();
                                C24750yX.A0C(strA0z);
                                c03rA01 = C51372Pc.A01(c51372PcA01, strA0z, z);
                                if (c03rA01 != null || !C24750yX.areEqual(c03rA01.first, String.valueOf(threadSummary.A0C)) || ((Number) c03rA01.second).intValue() <= A03(this).A02()) {
                                    A02().markerPoint(708055827, threadSummary.hashCode(), "check_last_message_is_text");
                                    if (zA15) {
                                        C672132o c672132o3 = (C672132o) this.A0K.get(Long.valueOf(threadKey.A0w()));
                                        objValueOf = c672132o3 != null ? Boolean.valueOf(c672132o3.A01) : null;
                                    } else {
                                        objValueOf = this.A0L.get(Long.valueOf(threadKey.A01));
                                    }
                                    if (C24750yX.areEqual(objValueOf, true)) {
                                        if ((ThreadKey.A0q(threadKey) && (c672132o = (C672132o) this.A0K.get(Long.valueOf(threadKey.A0w()))) != null && c672132o.A02) || z3) {
                                            A02().markerPoint(708055827, threadSummary.hashCode(), "can_skip_new_conversation_check");
                                        } else {
                                            QuickPerformanceLogger quickPerformanceLoggerA023 = A02();
                                            int iHashCode3 = threadSummary.hashCode();
                                            if (z2) {
                                                quickPerformanceLoggerA023.markerAnnotate(708055827, iHashCode3, "group_mention_message_num", 1);
                                            } else {
                                                quickPerformanceLoggerA023.markerPoint(708055827, iHashCode3, "check_last_two_message_timestamps_delta");
                                                C03R c03r = (C03R) this.A0N.get(Long.valueOf(zA15 ? threadKey.A01 : threadKey.A0w()));
                                                A03(this);
                                                int iAxI3 = (int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72624147469174344L);
                                                if (c03r != null && (number = (Number) c03r.first) != null) {
                                                    long jLongValue = number.longValue();
                                                    Number number2 = (Number) c03r.second;
                                                    if (number2 == null || jLongValue - number2.longValue() > iAxI3 * 3600000) {
                                                    }
                                                }
                                            }
                                        }
                                        A02().markerPoint(708055827, threadSummary.hashCode(), "check_closeness_score");
                                        Map map = this.A0J;
                                        if (map.isEmpty() || z3 || (threadKey.A1L() && ((MobileConfigUnsafeContext) C1Tk.A00(A03(this))).Ac4(36321962898115027L) && z)) {
                                            A02().markerPoint(708055827, threadSummary.hashCode(), "closeness_score_empty");
                                        } else if (!z2) {
                                            A03(this);
                                            float fAkJ = (float) ((MobileConfigUnsafeContext) C1CO.A03()).AkJ(73187097422463277L);
                                            ThreadParticipant threadParticipantA02 = C2P5.A02(threadSummary);
                                            if (threadParticipantA02 != null && (participantInfo2 = threadParticipantA02.A05) != null && (str3 = participantInfo2.A0G.f3830id) != null) {
                                                Number number3 = (Number) map.get(str3);
                                                if ((number3 != null ? number3.floatValue() : 0.0f) < fAkJ) {
                                                }
                                            }
                                            A03(this);
                                            float fAkJ2 = (float) ((MobileConfigUnsafeContext) C1CO.A03()).AkJ(73187097422463277L);
                                            int iAxU = (int) ((MobileConfigUnsafeContext) C1Tk.A00(A03(this))).AxU(C1DO.A0A, 36603437874944830L);
                                            if (!C24750yX.areEqual(participantInfo3 != null ? participantInfo3.A0G.f3830id : null, threadSummary.A1r) && immutableList.size() <= iAxU && participantInfo3 != null && (str2 = participantInfo3.A0G.f3830id) != null) {
                                                Number number4 = (Number) map.get(str2);
                                            }
                                            A02().markerPoint(708055827, threadSummary.hashCode(), "closeness_score_below_threshold");
                                        }
                                        C54022as.A01(z ? EnumC54032at.FOLLOW_UP : EnumC54032at.FOLLOW_UP_RECEIVER, threadSummary, (C54022as) this.A0F.A00.get(), 2, Integer.MIN_VALUE);
                                        A02().markerPoint(708055827, threadSummary.hashCode(), "tag_eligible");
                                        A02().markerEnd(708055827, threadSummary.hashCode(), (short) 2);
                                        return true;
                                    }
                                }
                            } else {
                                String str5 = threadSummary.A1r;
                                C24750yX.A0C(str5);
                                z2 = true;
                                if (!AbstractC18130li.A0V(str4, str5, false)) {
                                }
                                A02().markerPoint(708055827, threadSummary.hashCode(), "check_tag_added_before");
                                C51372Pc c51372PcA012 = A01(this);
                                String strA0z2 = threadKey.A0z();
                                C24750yX.A0C(strA0z2);
                                c03rA01 = C51372Pc.A01(c51372PcA012, strA0z2, z);
                                if (c03rA01 != null) {
                                    A02().markerPoint(708055827, threadSummary.hashCode(), "check_last_message_is_text");
                                    if (zA15) {
                                    }
                                    if (C24750yX.areEqual(objValueOf, true)) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else if (participantInfo3 != null && (str = (userKey = participantInfo3.A0G).f3830id) != null) {
            ThreadParticipant threadParticipantA022 = C2P5.A02(threadSummary);
            if (str.equals((threadParticipantA022 == null || (participantInfo = threadParticipantA022.A05) == null) ? null : participantInfo.A0G.f3830id) || (threadKey.A1L() && !C24750yX.areEqual(userKey.f3830id, threadSummary.A1r) && C2P5.A05(null, threadSummary).contains(str))) {
            }
        }
        A02().markerEnd(708055827, threadSummary.hashCode(), (short) 467);
        return false;
    }

    public final IQE A0B(C41681s6 c41681s6, ThreadSummary threadSummary, MigColorScheme migColorScheme) {
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey == null || !this.A04.contains(threadKey)) {
            return null;
        }
        boolean z = AbstractC12100Xa.A0V(this.A04) != null ? !r0.equals(threadKey) : true;
        FbUserSession fbUserSession = this.A07;
        C2AX c2ax = this.A0S;
        C1Tk c1TkA03 = A03(this);
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A0B);
        C28061Ce c28061Ce = C3FC.A00;
        C18P.A1K(c2ax, c1TkA03);
        C24750yX.A0G(fbSharedPreferencesA0B, 6);
        if (C18N.A1X(C1CO.A03(), 72339764803013461L)) {
            return null;
        }
        Context contextA00 = C41681s6.A00(c41681s6);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(C61692qy.A01(C61692qy.A01(C61692qy.A01(C61682qx.A00(C61682qx.A00(null, C0RG.A06, 0, AbstractC480029j.A03(new C479229a(c41681s6))), C0RG.A07, 0, AbstractC480029j.A02(new C479229a(c41681s6))), C0RG.A01, "android.widget.Button", 0), C0RG.A0N, false, 2), C0RG.A00, new C480229l(migColorScheme.BCJ()), 2), C0RG.A0C, 0.0f, 1), C0RG.A1G, new C29979E3u(28, contextA00, fbUserSession, threadSummary, c2ax), 2);
        int iAtr = fbSharedPreferencesA0B.Atr(C3FC.A00, 0);
        int iA08 = C18N.A08(C1CO.A03(), 72621239779066335L);
        boolean zA1X = C18N.A1X(C1CO.A03(), 72339764802751314L);
        C140706i8.A00(new C140706i8(threadKey.A04, 10L, C140686i6.A00.A02(threadKey), threadKey.A19(), false), C18O.A0Z(), null, 10L);
        long j = IQE.A08;
        long jA0B = C18N.A0B(C1CO.A03(), 72621239779787232L);
        IQE iqe = new IQE();
        iqe.A05 = migColorScheme;
        iqe.A04 = c29xA01;
        iqe.A01 = iAtr;
        iqe.A00 = iA08;
        iqe.A07 = z;
        iqe.A06 = zA1X;
        iqe.A03 = jA0B;
        iqe.A02 = 3000L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iqe;
    }

    /* JADX WARN: Removed duplicated region for block: B:193:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0C(Context context, ImmutableList immutableList) {
        boolean z;
        C24750yX.A0G(context, 0);
        C24750yX.A0G(immutableList, 1);
        boolean zAc4 = ((MobileConfigUnsafeContext) C1Tk.A00(A03(this))).Ac4(36321962898115027L);
        boolean zA06 = A06();
        List listA0p = AbstractC12100Xa.A0p(immutableList, (int) ((MobileConfigUnsafeContext) C1Tk.A00(A03(this))).AxI(36603437874158396L));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA0p) {
            ThreadSummary threadSummary = (ThreadSummary) obj;
            FbUserSession fbUserSession = this.A07;
            C24750yX.A0F(threadSummary);
            C2PV c2pv = (C2PV) this.A0A.A00.get();
            if (zA06) {
                z = A08(threadSummary);
            }
            if (A07(fbUserSession, c2pv, threadSummary, zAc4, z)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        AbstractC272018e.A05(68259);
        FbUserSession fbUserSession2 = this.A07;
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340331735421700L)) {
            List listA0p2 = AbstractC12100Xa.A0p(immutableList, (int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72621806712259419L));
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listA0p2) {
                if (C2P5.A0H((ThreadSummary) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList(AnonymousClass177.A1Q(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((ThreadSummary) it.next()).A0i);
            }
            this.A0M.clear();
            C5Q4 c5q4 = (C5Q4) AbstractC29061Hl.A04(context, fbUserSession2, 68027);
            ArrayList<ThreadKey> arrayList4 = new ArrayList();
            for (Object obj3 : arrayList3) {
                if (((ThreadKey) obj3).A1T()) {
                    arrayList4.add(obj3);
                }
            }
            ArrayList arrayList5 = new ArrayList(AnonymousClass177.A1Q(arrayList4, 10));
            for (ThreadKey threadKey : arrayList4) {
                C24750yX.A0F(threadKey);
                arrayList5.add(Long.valueOf(A00(threadKey)));
            }
            ArrayList<ThreadKey> arrayList6 = new ArrayList();
            for (Object obj4 : arrayList3) {
                if (!((ThreadKey) obj4).A1T()) {
                    arrayList6.add(obj4);
                }
            }
            ArrayList arrayList7 = new ArrayList(AnonymousClass177.A1Q(arrayList6, 10));
            for (ThreadKey threadKey2 : arrayList6) {
                C24750yX.A0F(threadKey2);
                arrayList7.add(Long.valueOf(A00(threadKey2)));
            }
            int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72621806712193882L);
            SettableFuture settableFuture = new SettableFuture();
            MailboxFeature mailboxFeature = (MailboxFeature) c5q4.A04.A00.get();
            C62232rt c62232rt = new C62232rt(settableFuture, 7);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
            mailboxFutureImpl.D4A(c62232rt);
            if (!interfaceExecutorC879147rARm.CtE(new C56322S0q(iAxI, 0, mailboxFeature, mailboxFutureImpl, arrayList5, arrayList7))) {
                mailboxFutureImpl.cancel(false);
            }
            C1E6.A0E(new C62932t1(arrayList3, this, 3), settableFuture, (Executor) this.A08.A00.get());
        }
        if (!AbstractC40721qH.A00(context) && !AbstractC31971Xk.A00(context)) {
            C03b c03bA01 = AnonymousClass016.A01(new C61812rB(this, 30));
            List listA0p3 = AbstractC12100Xa.A0p(immutableList, (int) ((MobileConfigUnsafeContext) C1Tk.A00(A03(this))).AxI(36603437874158396L));
            ArrayList arrayList8 = new ArrayList();
            for (Object obj5 : listA0p3) {
                ThreadSummary threadSummary2 = (ThreadSummary) obj5;
                C2AU c2au = this.A0H;
                ThreadKey threadKey3 = threadSummary2.A0i;
                C24750yX.A0C(threadKey3);
                Capabilities capabilities = threadSummary2.A13;
                boolean zAreEqual = C24750yX.areEqual(threadSummary2.A1L, true);
                long j = threadSummary2.A0C;
                boolean zA15 = threadKey3.A15();
                if (c2au.A03(threadKey3, capabilities, j, zAreEqual, zA15) && threadSummary2.A0O >= ((Number) c03bA01.getValue()).intValue() && !this.A0M.containsKey(Long.valueOf(A00(threadKey3)))) {
                    A03(this);
                    if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(zA15 ? 72339764802620241L : 72339764802423631L)) {
                        arrayList8.add(obj5);
                    }
                }
            }
            A03(this);
            List listA0p4 = AbstractC12100Xa.A0p(arrayList8, (int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72621239778279901L));
            ArrayList arrayList9 = new ArrayList(AnonymousClass177.A1Q(listA0p4, 10));
            Iterator it2 = listA0p4.iterator();
            while (it2.hasNext()) {
                arrayList9.add(C18N.A0M(it2).A0i);
            }
            boolean zContainsAll = this.A04.containsAll(arrayList9);
            this.A04 = arrayList9;
            if (!zContainsAll) {
                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A0B);
                C1Tk c1TkA03 = A03(this);
                C28061Ce c28061Ce = C3FC.A00;
                C24750yX.A0H(fbSharedPreferencesA0B, 0, c1TkA03);
                if (C18N.A08(C1CO.A03(), 72621239779066335L) != -1) {
                    C28061Ce c28061Ce2 = C3FC.A00;
                    int iAtr = fbSharedPreferencesA0B.Atr(c28061Ce2, 0) + 1;
                    C48c c48cEdit = fbSharedPreferencesA0B.edit();
                    c48cEdit.Ck8(c28061Ce2, iAtr);
                    c48cEdit.commit();
                }
            }
        }
        ArrayList arrayList10 = new ArrayList();
        if (((MobileConfigUnsafeContext) C1Tk.A00(A03(this))).Ac4(2342164972111350223L) && this.A0J.isEmpty()) {
            ((InterfaceC17960lN) this.A09.A00.get()).now();
            SettableFuture settableFuture2 = new SettableFuture();
            arrayList10.add(settableFuture2);
            C1E6.A0E(new C62932t1(settableFuture2, this, 4), ((C36001gz) this.A0E.A00.get()).A04(EnumC36231hP.A07, ((MobileConfigUnsafeContext) C1Tk.A00(A03(this))).Ac4(36321962897590734L)), (Executor) this.A08.A00.get());
        }
        C0M4 c0m4 = this.A09.A00;
        ((InterfaceC17960lN) c0m4.get()).now();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ThreadKey threadKey4 = ((ThreadSummary) it3.next()).A0i;
            boolean zA152 = threadKey4.A15();
            long jA0w = zA152 ? threadKey4.A01 : threadKey4.A0w();
            C2R2 c2r2 = (C2R2) this.A0O.getValue();
            InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c2r2.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(interfaceExecutorC879147rARm2);
            if (!interfaceExecutorC879147rARm2.CtE(new C2R3(mailboxFutureImpl2, c2r2, jA0w, zA152))) {
                mailboxFutureImpl2.cancel(false);
            }
            SettableFuture settableFuture3 = new SettableFuture();
            arrayList10.add(settableFuture3);
            mailboxFutureImpl2.addResultCallback((Executor) this.A08.A00.get(), new C62912sz(this, settableFuture3, 9));
        }
        ((InterfaceC17960lN) c0m4.get()).now();
        ArrayList arrayList11 = new ArrayList();
        for (Object obj6 : arrayList) {
            if (((ThreadSummary) obj6).A0i.A12()) {
                arrayList11.add(obj6);
            }
        }
        ArrayList arrayList12 = new ArrayList(AnonymousClass177.A1Q(arrayList11, 10));
        Iterator it4 = arrayList11.iterator();
        while (it4.hasNext()) {
            arrayList12.add(Long.valueOf(((ThreadSummary) it4.next()).A0i.A01));
        }
        C0K4 c0k4 = this.A0O;
        MailboxFeature mailboxFeature2 = (MailboxFeature) c0k4.getValue();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm3 = mailboxFeature2.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl3 = new MailboxFutureImpl(interfaceExecutorC879147rARm3);
        if (!interfaceExecutorC879147rARm3.CtE(new C56235Ryj(9, mailboxFeature2, mailboxFutureImpl3, arrayList12))) {
            mailboxFutureImpl3.cancel(false);
        }
        SettableFuture settableFuture4 = new SettableFuture();
        arrayList10.add(settableFuture4);
        C0M4 c0m42 = this.A08.A00;
        mailboxFutureImpl3.addResultCallback((Executor) c0m42.get(), new C62912sz(this, settableFuture4, 10));
        ((InterfaceC17960lN) c0m4.get()).now();
        ArrayList arrayList13 = new ArrayList();
        for (Object obj7 : arrayList) {
            ThreadSummary threadSummary3 = (ThreadSummary) obj7;
            C24750yX.A0F(threadSummary3);
            ThreadKey threadKey5 = threadSummary3.A0i;
            if (ThreadKey.A0q(threadKey5) || ((threadKey5.A1L() && ((MobileConfigUnsafeContext) C1Tk.A00(A03(this))).Ac4(36321962898115027L)) || A08(threadSummary3))) {
                arrayList13.add(obj7);
            }
        }
        ArrayList arrayList14 = new ArrayList(AnonymousClass177.A1Q(arrayList13, 10));
        Iterator it5 = arrayList13.iterator();
        while (it5.hasNext()) {
            arrayList14.add(Long.valueOf(((ThreadSummary) it5.next()).A0i.A0w()));
        }
        MailboxFeature mailboxFeature3 = (MailboxFeature) c0k4.getValue();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm4 = mailboxFeature3.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl4 = new MailboxFutureImpl(interfaceExecutorC879147rARm4);
        if (!interfaceExecutorC879147rARm4.CtE(new C56235Ryj(8, mailboxFeature3, mailboxFutureImpl4, arrayList14))) {
            mailboxFutureImpl4.cancel(false);
        }
        SettableFuture settableFuture5 = new SettableFuture();
        arrayList10.add(settableFuture5);
        mailboxFutureImpl4.addResultCallback((Executor) c0m42.get(), new C62912sz(this, settableFuture5, 11));
        A03(this);
        C1E6.A04(arrayList10).A00(new Runnable(this) { // from class: X.2R5
            public static final String __redex_internal_original_name = "InboxThreadlistMessagesParser$onThreadListLoaded$5";
            public final /* synthetic */ int A00;
            public final /* synthetic */ C2AT A01;
            public final /* synthetic */ List A02;

            public C2R5(C2AT this, List arrayList15, int i) {
                i = i;
                this.A01 = this;
                list = arrayList15;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                int i2 = i;
                C2AT c2at = this.A01;
                List list = list;
                if (i2 == 1) {
                    C2AT.A05(c2at, list, true);
                    i = 0;
                    C2AT.A05(c2at, list, false);
                } else {
                    C2AT.A04(c2at, list, i2, true);
                    i = 0;
                    C2AT.A04(c2at, list, i2, false);
                }
                C3GQ c3gq = c2at.A00;
                if (c3gq != null) {
                    Map map = c2at.A0I;
                    C24750yX.A0G(map, i);
                    InboxFollowupsMetadataLoader inboxFollowupsMetadataLoader = c3gq.A00;
                    AnonymousClass289 anonymousClass289 = InboxFollowupsMetadataLoader.A07;
                    Map map2 = inboxFollowupsMetadataLoader.A06;
                    if (C24750yX.areEqual(map2, map)) {
                        return;
                    }
                    map2.clear();
                    map2.putAll(map);
                    InterfaceC89254Ef interfaceC89254Ef = inboxFollowupsMetadataLoader.A05;
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                    Iterator it6 = list.iterator();
                    while (it6.hasNext()) {
                        ThreadKey threadKey6 = C18N.A0M(it6).A0i;
                        C24750yX.A0C(threadKey6);
                        arrayListA1R.add(threadKey6);
                    }
                    interfaceC89254Ef.CFT("InboxFollowupsMetadataLoader", arrayListA1R);
                }
            }
        }, (Executor) c0m42.get());
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x001e A[PHI: r4
      0x001e: PHI (r4v2 X.2AV) = (r4v1 X.2AV), (r4v0 X.2AV) binds: [B:65:0x00f4, B:41:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0D(ThreadSummary threadSummary) {
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey != null) {
            Map map = this.A0I;
            C2AV c2av = C2AV.A03;
            C2AV c2av2 = c2av;
            Map map2 = (Map) map.get(c2av);
            if (map2 == null || map2.get(threadKey.A0z()) == null) {
                c2av2 = C2AV.A02;
                Map map3 = (Map) map.get(c2av2);
                if (map3 != null && map3.get(threadKey.A0z()) != null) {
                    if (A03(this).A03(threadKey, true)) {
                        Map map4 = this.A05;
                        Map map5 = (Map) map4.get(c2av2);
                        if (map5 == null || map5.get(threadKey.A0z()) == null) {
                            Map map6 = (Map) map4.get(c2av2);
                            if (map6 != null) {
                                String strA0z = threadKey.A0z();
                                C24750yX.A0C(strA0z);
                                map6.put(strA0z, threadSummary);
                            }
                            C51372Pc c51372PcA01 = A01(this);
                            boolean z = c2av2 == c2av;
                            C48c c48cEdit = ((FbSharedPreferences) c51372PcA01.A03.A00.get()).edit();
                            String strA0z2 = threadKey.A0z();
                            C24750yX.A0C(strA0z2);
                            C28051Cd c28051CdA00 = C51372Pc.A00(c51372PcA01, strA0z2, z);
                            String strValueOf = String.valueOf(threadSummary.A0C);
                            c48cEdit.CkF(c28051CdA00, AbstractC10760Rg.A0Z(strValueOf, "_0"));
                            c48cEdit.commit();
                            C0M4 c0m4 = c51372PcA01.A04.A00;
                            c0m4.get();
                            if (C1Tk.A01(c51372PcA01.A00)) {
                                long jA0w = threadKey.A15() ? threadKey.A01 : threadKey.A0w();
                                C273418w.A0H(c51372PcA01.A02);
                                MailboxFeature mailboxFeature = (MailboxFeature) c51372PcA01.A07.getValue();
                                int iA08 = C18N.A08(C1CO.A04(c0m4), 72624147469436490L);
                                int iA02 = ((C1Tk) c0m4.get()).A02();
                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C35652Gxb(mailboxFeature, mailboxFutureImplA04, strValueOf, iA08, iA02, 0, jA0w, z), false);
                                mailboxFutureImplA04.addResultCallback(C273418w.A0E(c51372PcA01.A01), new C62232rt(c51372PcA01, 4));
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
