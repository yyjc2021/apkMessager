package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.xapp.messaging.aibot.threadview.events.OnBotMessageFinishedStreaming;
import com.facebook.xapp.messaging.aibot.threadview.events.OnBotMessageStartedStreaming;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;

/* renamed from: X.6ju */
/* loaded from: classes4.dex */
public final class C141616ju {
    public ThreadKey A00;
    public final CopyOnWriteArraySet A0C = new CopyOnWriteArraySet();
    public final ConcurrentHashMap A0B = new ConcurrentHashMap();
    public final ConcurrentHashMap A0A = new ConcurrentHashMap();
    public final ConcurrentHashMap A09 = new ConcurrentHashMap();
    public final HashSet A02 = new HashSet();
    public final ConcurrentHashMap A07 = new ConcurrentHashMap();
    public final ConcurrentHashMap A03 = new ConcurrentHashMap();
    public final ConcurrentHashMap A06 = new ConcurrentHashMap();
    public final ConcurrentHashMap A08 = new ConcurrentHashMap();
    public final ConcurrentHashMap A05 = new ConcurrentHashMap();
    public final ConcurrentHashMap A04 = new ConcurrentHashMap();
    public final C273418w A0D = C273518x.A00(69236);
    public final C273418w A01 = C273518x.A00(98443);

    /* JADX WARN: Removed duplicated region for block: B:20:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0020 A[PHI: r0 r1
      0x0020: PHI (r0v2 java.util.concurrent.ConcurrentHashMap) = 
      (r0v0 java.util.concurrent.ConcurrentHashMap)
      (r0v0 java.util.concurrent.ConcurrentHashMap)
      (r0v7 java.util.concurrent.ConcurrentHashMap)
     binds: [B:21:0x0014, B:23:0x0018, B:19:0x000a] A[DONT_GENERATE, DONT_INLINE]
      0x0020: PHI (r1v3 X.BTP) = (r1v1 X.BTP), (r1v2 X.BTP), (r1v5 X.BTP) binds: [B:21:0x0014, B:23:0x0018, B:19:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int A00(C141616ju c141616ju, String str, String str2, String str3) {
        if (str2 != null) {
            ConcurrentHashMap concurrentHashMap = c141616ju.A07;
            BTP btp = (BTP) concurrentHashMap.get(str2);
            if (btp == null) {
                concurrentHashMap = c141616ju.A07;
                btp = (BTP) concurrentHashMap.get(str);
                if (btp != null) {
                    concurrentHashMap.put(str, btp);
                    ((Set) btp.A00).add(str);
                    if (str3 != null) {
                        ((Set) btp.A01).add(str3);
                    }
                    str = btp.A02;
                } else if (str2 != null) {
                    btp = new BTP(str2);
                    concurrentHashMap.put(str2, btp);
                    concurrentHashMap.put(str, btp);
                    ((Set) btp.A00).add(str);
                    if (str3 != null) {
                    }
                    str = btp.A02;
                }
            }
        }
        return str.hashCode();
    }

    @NeverInline
    public static final C9Xo A01(C141616ju c141616ju) {
        return (C9Xo) C273418w.A0D(c141616ju.A0D);
    }

    private final void A02(int i) {
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = this.A0A;
        Integer numValueOf = Integer.valueOf(i);
        Object objA10 = concurrentHashMap.get(numValueOf);
        if (objA10 == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(numValueOf, (objA10 = AbstractC93734aB.A10()))) != null) {
            objA10 = objPutIfAbsent;
        }
        AnonymousClass001.A1E(numValueOf, concurrentHashMap, AnonymousClass001.A01(objA10) + 1);
    }

    public static void A03(C9Xo c9Xo, String str, String str2, int i) {
        C9Xo.A00(c9Xo).markerAnnotate(814299525, i, str, str2);
    }

    private final void A04(String str) {
        ConcurrentHashMap concurrentHashMap = this.A07;
        BTP btp = (BTP) concurrentHashMap.remove(str);
        if (btp != null) {
            Iterator it = ((Set) btp.A00).iterator();
            while (it.hasNext()) {
                concurrentHashMap.remove(it.next());
            }
            concurrentHashMap.remove(btp.A02);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:217:0x0252, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:281:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A05(FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC875945w interfaceC875945w, ImmutableList immutableList, Integer num, String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2) {
        InterfaceC872644c onBotMessageFinishedStreaming;
        EnumC40066Izg enumC40066Izg;
        AbstractCollection abstractCollection;
        Object objPutIfAbsent;
        String strA0e;
        int iIntValue;
        EnumC40066Izg enumC40066Izg2;
        C24750yX.A0G(str4, 5);
        C24750yX.A0G(str6, 13);
        int iA00 = A00(this, str, null, null);
        CopyOnWriteArraySet copyOnWriteArraySet = this.A0C;
        Integer numValueOf = Integer.valueOf(iA00);
        if (copyOnWriteArraySet.contains(numValueOf)) {
            if (z2) {
                C9Xo c9XoA01 = A01(this);
                C1BN.A0A();
                C9Xo.A01(c9XoA01, iA00, 0);
                A03(c9XoA01, "bot_response_id", str2, iA00);
                A03(c9XoA01, "message_type", str5, iA00);
                C9Xo.A00(c9XoA01).markerEnd(814299525, iA00, (short) 3);
                c9XoA01.A01 = null;
                c9XoA01.A06.remove(numValueOf);
                A04(str);
                copyOnWriteArraySet.remove(numValueOf);
                return;
            }
            if (z) {
                int iA002 = A00(this, str, null, null);
                ConcurrentHashMap concurrentHashMap = this.A0B;
                Integer numValueOf2 = Integer.valueOf(iA002);
                String strA17 = AbstractC93734aB.A17(numValueOf2, concurrentHashMap);
                if (!str4.equals(strA17)) {
                    if (str4.length() > (strA17 != null ? strA17.length() : 0)) {
                        A02(iA002);
                        Number number = (Number) this.A0A.get(numValueOf2);
                        if (number != null && (iIntValue = number.intValue()) < 11) {
                            C9Xo c9XoA012 = A01(this);
                            FbUserSession fbUserSessionA02 = C1BN.A02();
                            C9Xo.A00(c9XoA012).markerPoint(814299525, iA002, AbstractC10760Rg.A0i("chunk_", "_rendered", iIntValue), (String) null);
                            AbstractC93734aB.A1T(numValueOf2, c9XoA012.A06, c9XoA012.A02.now());
                            if (iIntValue == 1 && C18N.A1X(C1CO.A08(), 36321052384838858L)) {
                                boolean zAreEqual = C24750yX.areEqual(threadKey != null ? C18O.A0g(threadKey) : null, ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36884002317927923L));
                                String strA03 = C24750yX.A03(((C2JA) C273418w.A0D(c9XoA012.A03)).A01);
                                EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey);
                                if (threadKey == null) {
                                    enumC40066Izg2 = EnumC40066Izg.MISC;
                                    MetaAILoggingParams metaAILoggingParams = new MetaAILoggingParams(enumC40066Izg2, enumC77263iLA00, strA03, null, null, null, null, null, null, null, null);
                                    C24750yX.A0G(fbUserSessionA02, 0);
                                    JHM.A00(fbUserSessionA02, metaAILoggingParams).A01(str2);
                                } else {
                                    if (!threadKey.A13()) {
                                        enumC40066Izg2 = EnumC40066Izg.FF_THREAD_VIEW;
                                    } else if (zAreEqual) {
                                        enumC40066Izg2 = EnumC40066Izg.META_AI_THREAD_VIEW;
                                    }
                                    MetaAILoggingParams metaAILoggingParams2 = new MetaAILoggingParams(enumC40066Izg2, enumC77263iLA00, strA03, null, null, null, null, null, null, null, null);
                                    C24750yX.A0G(fbUserSessionA02, 0);
                                    JHM.A00(fbUserSessionA02, metaAILoggingParams2).A01(str2);
                                }
                            }
                            C9Xo.A01(c9XoA012, iA002, iIntValue);
                            A03(c9XoA012, "bot_response_id", str2, iA002);
                        }
                    }
                }
                if (str2 != null) {
                    int iA003 = A00(this, str2, null, null);
                    if (this.A02.contains(Integer.valueOf(iA003))) {
                        ConcurrentHashMap concurrentHashMap2 = this.A09;
                        if (!concurrentHashMap2.contains(str)) {
                            C9Xo.A00(A01(this)).markerPoint(544418043, iA003, "first_chunk_received");
                            concurrentHashMap2.put(str, str2);
                        }
                    }
                }
                concurrentHashMap.put(numValueOf2, str4);
                Number number2 = (Number) this.A0A.get(numValueOf);
                if (number2 == null || number2.intValue() != 1 || interfaceC875945w == null) {
                    return;
                } else {
                    onBotMessageFinishedStreaming = new OnBotMessageStartedStreaming();
                }
            } else {
                int iA004 = A00(this, str, null, null);
                if (str5.equals(C81U.A00(C0RG.A0Y))) {
                    ConcurrentHashMap concurrentHashMap3 = this.A06;
                    Integer numValueOf3 = Integer.valueOf(iA004);
                    AnonymousClass001.A1E(numValueOf3, concurrentHashMap3, C18P.A03((Number) concurrentHashMap3.get(numValueOf3)) + 1);
                    A01(this).A0A(num, (Integer) concurrentHashMap3.get(numValueOf3), str2, iA004);
                }
                if (str5.equals(C81U.A00(C0RG.A01))) {
                    ConcurrentHashMap concurrentHashMap4 = this.A04;
                    Integer numValueOf4 = Integer.valueOf(iA004);
                    AnonymousClass001.A1E(numValueOf4, concurrentHashMap4, C18P.A03((Number) concurrentHashMap4.get(numValueOf4)) + 1);
                    C9Xo c9XoA013 = A01(this);
                    Object obj = concurrentHashMap4.get(numValueOf4);
                    if (str2 == null) {
                        strA0e = "authoritative_image_rendered";
                    } else {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("response_image_");
                        sbA0k.append(obj);
                        strA0e = AnonymousClass001.A0e("_rendered", sbA0k);
                    }
                    C9Xo.A00(c9XoA013).markerPoint(814299525, iA004, strA0e, (String) null);
                }
                if (immutableList != null && !immutableList.isEmpty()) {
                    C9Xo c9XoA014 = A01(this);
                    C1BN.A0A();
                    if (str2 != null) {
                        C9Xo.A00(c9XoA014).markerPoint(814299525, iA004, "main_response_rendered", (String) null);
                        C9Xo.A00(c9XoA014).markerAnnotate(814299525, iA004, "main_response_rendered", true);
                    }
                }
                ConcurrentHashMap concurrentHashMap5 = this.A0B;
                Integer numValueOf5 = Integer.valueOf(iA004);
                String strA172 = AbstractC93734aB.A17(numValueOf5, concurrentHashMap5);
                if (!str4.equals(strA172)) {
                    if (str4.length() > (strA172 != null ? strA172.length() : 0)) {
                        A02(iA004);
                    }
                }
                ConcurrentHashMap concurrentHashMap6 = this.A0A;
                Object obj2 = concurrentHashMap6.get(numValueOf5);
                if (obj2 == null && (objPutIfAbsent = concurrentHashMap6.putIfAbsent(numValueOf5, obj2)) != null) {
                    obj2 = objPutIfAbsent;
                }
                Number number3 = (Number) obj2;
                if (str2 != null) {
                    ConcurrentHashMap concurrentHashMap7 = this.A03;
                    AbstractCollection abstractCollection2 = (AbstractCollection) concurrentHashMap7.get(str2);
                    if (immutableList == null || immutableList.isEmpty()) {
                        if (abstractCollection2 != null && !abstractCollection2.isEmpty()) {
                            if (immutableList != null) {
                                if (!concurrentHashMap7.containsKey(str2)) {
                                    concurrentHashMap7.put(str2, AbstractC12100Xa.A0h(immutableList));
                                    return;
                                }
                            }
                            if (!concurrentHashMap7.containsKey(str2) || (abstractCollection = (AbstractCollection) concurrentHashMap7.get(str2)) == null) {
                                return;
                            }
                            C07260Aa.A00(abstractCollection).remove(str3);
                            if (!abstractCollection.isEmpty()) {
                                return;
                            } else {
                                concurrentHashMap7.remove(str2);
                            }
                        }
                    }
                }
                C9Xo c9XoA015 = A01(this);
                C24750yX.A0F(number3);
                int iIntValue2 = number3.intValue();
                ConcurrentHashMap concurrentHashMap8 = this.A06;
                int iA03 = C18P.A03((Number) concurrentHashMap8.get(numValueOf5));
                ConcurrentHashMap concurrentHashMap9 = this.A04;
                int iA032 = C18P.A03((Number) concurrentHashMap9.get(numValueOf5));
                C9Xo.A00(c9XoA015).markerAnnotate(814299525, iA004, "response_xma_count", iA03);
                C9Xo.A00(c9XoA015).markerAnnotate(814299525, iA004, "response_image_count", iA032);
                C9Xo.A01(c9XoA015, iA004, iIntValue2);
                ConcurrentHashMap concurrentHashMap10 = c9XoA015.A06;
                Number number4 = (Number) concurrentHashMap10.get(numValueOf5);
                if (number4 != null) {
                    C9Xo.A00(c9XoA015).markerPoint(814299525, iA004, "last_chunk_rendered", C9Xo.A00(c9XoA015).currentMonotonicTimestamp() - (c9XoA015.A02.now() - number4.longValue()), TimeUnit.MILLISECONDS);
                    concurrentHashMap10.remove(numValueOf5);
                }
                if (C18N.A1X(C1CO.A08(), 36321052384838858L)) {
                    boolean zAreEqual2 = C24750yX.areEqual(threadKey != null ? C18O.A0g(threadKey) : null, ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36884002317927923L));
                    String strA032 = C24750yX.A03(((C2JA) C273418w.A0D(c9XoA015.A03)).A01);
                    EnumC77263iL enumC77263iLA002 = AbstractC77253iK.A00(threadKey);
                    if (threadKey == null) {
                        enumC40066Izg = EnumC40066Izg.MISC;
                        C40933JYn.A00(EnumC40064Ize.LAST_RESPONSE_TOKEN_RECEIVED, JHM.A00(fbUserSession, new MetaAILoggingParams(enumC40066Izg, enumC77263iLA002, strA032, null, null, null, null, null, null, null, null)), str2, C05A.A0E());
                    } else {
                        if (!threadKey.A13()) {
                            enumC40066Izg = EnumC40066Izg.FF_THREAD_VIEW;
                        } else if (zAreEqual2) {
                            enumC40066Izg = EnumC40066Izg.META_AI_THREAD_VIEW;
                        }
                        C40933JYn.A00(EnumC40064Ize.LAST_RESPONSE_TOKEN_RECEIVED, JHM.A00(fbUserSession, new MetaAILoggingParams(enumC40066Izg, enumC77263iLA002, strA032, null, null, null, null, null, null, null, null)), str2, C05A.A0E());
                    }
                }
                A03(c9XoA015, "bot_response_id", str2, iA004);
                A03(c9XoA015, "message_type", str5, iA004);
                C9Xo.A00(c9XoA015).markerEnd(814299525, iA004, (short) 2);
                c9XoA015.A01 = null;
                concurrentHashMap10.remove(numValueOf5);
                ConcurrentHashMap concurrentHashMap11 = this.A09;
                if (concurrentHashMap11.containsKey(str)) {
                    C9Xo c9XoA016 = A01(this);
                    Object obj3 = concurrentHashMap11.get(str);
                    if (obj3 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C9Xo.A00(c9XoA016).markerEnd(544418043, A00(this, (String) obj3, null, null), (short) 2);
                } else {
                    if (!this.A02.contains(numValueOf5)) {
                    }
                    A04(str);
                    copyOnWriteArraySet.remove(numValueOf5);
                    concurrentHashMap5.remove(numValueOf5);
                    concurrentHashMap6.remove(numValueOf5);
                    concurrentHashMap8.remove(numValueOf5);
                    this.A05.remove(numValueOf5);
                    concurrentHashMap9.remove(numValueOf5);
                    this.A08.remove(numValueOf5);
                    concurrentHashMap11.remove(str);
                    if (interfaceC875945w != null) {
                        return;
                    } else {
                        onBotMessageFinishedStreaming = new OnBotMessageFinishedStreaming();
                    }
                }
                C9Xo.A00(A01(this)).markerDrop(544418043, iA004);
                A04(str);
                copyOnWriteArraySet.remove(numValueOf5);
                concurrentHashMap5.remove(numValueOf5);
                concurrentHashMap6.remove(numValueOf5);
                concurrentHashMap8.remove(numValueOf5);
                this.A05.remove(numValueOf5);
                concurrentHashMap9.remove(numValueOf5);
                this.A08.remove(numValueOf5);
                concurrentHashMap11.remove(str);
                if (interfaceC875945w != null) {
                }
            }
            interfaceC875945w.Cjl(onBotMessageFinishedStreaming);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0205  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A06(ThreadKey threadKey, Boolean bool, Boolean bool2, Boolean bool3, Long l, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        boolean zContains;
        List listA0w;
        Set set;
        Set set2;
        int iA00 = A00(this, str, str2, str3);
        CopyOnWriteArraySet copyOnWriteArraySet = this.A0C;
        Integer numValueOf = Integer.valueOf(iA00);
        if (copyOnWriteArraySet.contains(numValueOf)) {
            FbUserSession fbUserSessionA03 = C1BN.A03();
            ConcurrentHashMap concurrentHashMap = this.A07;
            BTP btp = (BTP) concurrentHashMap.get(str);
            if (btp != null && (set2 = (Set) btp.A01) != null && set2.contains(C81U.A00(C0RG.A00))) {
                C9Xo c9XoA01 = A01(this);
                C24750yX.A0G(fbUserSessionA03, 0);
                C9Xo.A00(c9XoA01).markerAnnotate(814299525, iA00, "includes_text", true);
            }
            BTP btp2 = (BTP) concurrentHashMap.get(str);
            if (btp2 == null || (set = (Set) btp2.A01) == null || !set.contains(C81U.A00(C0RG.A01))) {
                return;
            }
            C9Xo c9XoA012 = A01(this);
            C24750yX.A0G(fbUserSessionA03, 0);
            C9Xo.A00(c9XoA012).markerAnnotate(814299525, iA00, "includes_image", true);
            return;
        }
        this.A00 = threadKey;
        copyOnWriteArraySet.add(numValueOf);
        C9Xo c9XoA013 = A01(this);
        if (str5 != null) {
            c9XoA013.A01 = str5;
        }
        C1BN.A0A();
        if (!C9Xo.A00(c9XoA013).isMarkerOn(814299525, iA00)) {
            if (bool.equals(false)) {
                zContains = C24750yX.areEqual((str4 == null || (listA0w = C18O.A0w(str4, ":", 0)) == null) ? null : listA0w.get(0), "fb_search");
                if (str4 != null) {
                    if (zContains || C18O.A1Y(bool2, true) || (l = c9XoA013.A00) == null) {
                        Long l2 = l;
                    } else {
                        c9XoA013.A00 = null;
                    }
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    long jA09 = AbstractC93754aD.A09(l2);
                    QuickPerformanceLogger quickPerformanceLoggerA00 = C9Xo.A00(c9XoA013);
                    if (str5 == null) {
                        AbstractC85643yp.A00(quickPerformanceLoggerA00, new C85633yo(str5, true), timeUnit, 814299525, iA00, jA09, true);
                        c9XoA013.A01 = str5;
                    } else {
                        quickPerformanceLoggerA00.markerStartWithCancelPolicy(814299525, true, iA00, jA09, timeUnit);
                    }
                    C9Xo.A00(c9XoA013).markerPoint(814299525, iA00, "trace_start");
                    C9Xo.A00(c9XoA013).markerStart(544418043, iA00);
                    C9Xo.A00(c9XoA013).markerAnnotate(544418043, "psi_flow_type", "text");
                    if (bool2 != null) {
                        C9Xo.A00(c9XoA013).markerAnnotate(814299525, iA00, "is_subsequent_send", bool2.booleanValue());
                    }
                }
            } else {
                if (str4 != null) {
                    zContains = AbstractC061004r.A0G(new String[]{"MESSENGER_UNIVERSAL_SEARCH", "MESSENGER_UNIVERSAL_SEARCH_AI_PROMPT", "MESSENGER_UNIVERSAL_SEARCH_AI_TYPEAHEAD", "MESSENGER_UNIVERSAL_SEARCH_AI_TYPEAHEAD_AIRPLANE_SEND", "MESSENGER_UNIVERSAL_SEARCH_AI_TYPEAHEAD_KEYBOARD_SEND", "MESSENGER_UNIVERSAL_SEARCH_SERP_SNIPPET", "MESSENGER_UNIVERSAL_SEARCH_SERP_SNIPPET_PILL"}).contains(str4);
                    if (zContains) {
                    }
                }
                Long l22 = l;
                TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                long jA092 = AbstractC93754aD.A09(l22);
                QuickPerformanceLogger quickPerformanceLoggerA002 = C9Xo.A00(c9XoA013);
                if (str5 == null) {
                }
                C9Xo.A00(c9XoA013).markerPoint(814299525, iA00, "trace_start");
                C9Xo.A00(c9XoA013).markerStart(544418043, iA00);
                C9Xo.A00(c9XoA013).markerAnnotate(544418043, "psi_flow_type", "text");
                if (bool2 != null) {
                }
            }
        }
        C9Xo.A00(c9XoA013).markerPoint(814299525, iA00, "local_send_optimistic_message_created", (String) null);
        A03(c9XoA013, "offline_threading_id", str, iA00);
        C9Xo.A00(c9XoA013).markerAnnotate(814299525, iA00, "thread_key", threadKey.A1L() ? threadKey.A04 : threadKey.A02);
        A03(c9XoA013, AbstractC50862Ofx.A00(9), str6, iA00);
        A03(c9XoA013, "thread_type", threadKey.A06.toString(), iA00);
        A03(c9XoA013, "agent_type", !threadKey.A13() ? null : z ? "user_generated_consumer_agent" : C24750yX.areEqual(C18O.A0g(threadKey), ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36884002317927923L)) ? "ai_assistant" : "meta_generated_consumer_agent", iA00);
        C9Xo.A01(c9XoA013, iA00, 0);
        if (str4 != null) {
            A03(c9XoA013, "entry_point", str4, iA00);
        }
        A03(c9XoA013, "input_message_type", str3, iA00);
        if (bool3 != null) {
            C9Xo.A00(c9XoA013).markerAnnotate(814299525, iA00, "enable_parallel_fetch_on_bottom_sheet", bool3.booleanValue());
        }
        if (str5 != null) {
            C9Xo.A00(c9XoA013).markerPoint(814299525, iA00, "add_alignment_point_of_request_sent", (String) null);
            AbstractC85643yp.A01(C9Xo.A00(c9XoA013), C0RG.A00, AbstractC165597oP.A00(52), TimeUnit.NANOSECONDS, 814299525, iA00);
            c9XoA013.A01 = str5;
        }
    }

    public void A07(ThreadKey threadKey, String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(str, 1);
        if (threadKey.A16() || z) {
            A01(this);
            long jNow = AwakeTimeSinceBootClock.INSTANCE.now();
            C0M4 c0m4 = this.A01.A00;
            long jA00 = AbstractC155977Tj.A00(jNow, ((C81033pY) c0m4.get()).A05, ((C81033pY) c0m4.get()).A04);
            A06(threadKey, true, Boolean.valueOf(z2), false, jA00 == -1 ? null : Long.valueOf(jA00), str, str2, str3, str4, str5, str6, z3);
        }
    }
}
