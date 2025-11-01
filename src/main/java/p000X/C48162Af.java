package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.contacts.ranking.logging.ScoreLoggingItem;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.2Af */
/* loaded from: classes2.dex */
public final class C48162Af {
    public final C0M4 A02 = new C271818c(16424);
    public final C0M4 A00 = new C271918d(66044);
    public final C43941wT A04 = (C43941wT) AbstractC272018e.A05(65837);
    public final C48182Ai A01 = (C48182Ai) AbstractC272018e.A05(65838);
    public final C48212Al A03 = (C48212Al) AbstractC272018e.A05(99197);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x045a: FILLED_NEW_ARRAY (r3 I:java.lang.Object[]) = (r15 I:java.lang.Object) A[Catch: all -> 0x048e, TRY_ENTER] elemType: java.lang.Object, block:B:472:0x045a */
    /* JADX WARN: Removed duplicated region for block: B:401:0x02d7 A[Catch: all -> 0x048e, TryCatch #4 {all -> 0x048e, blocks: (B:280:0x0004, B:281:0x0005, B:282:0x0006, B:284:0x0017, B:286:0x001d, B:287:0x0037, B:289:0x0048, B:290:0x004f, B:291:0x0050, B:292:0x005f, B:293:0x0074, B:306:0x00bd, B:307:0x00be, B:309:0x00da, B:310:0x00e0, B:311:0x00e1, B:312:0x00e2, B:314:0x00f8, B:316:0x0100, B:317:0x0116, B:318:0x0119, B:319:0x011a, B:320:0x011b, B:323:0x0151, B:321:0x011f, B:322:0x014d, B:324:0x0154, B:325:0x0169, B:327:0x016f, B:329:0x0182, B:331:0x0190, B:333:0x019a, B:334:0x019e, B:335:0x01ae, B:336:0x01b1, B:379:0x0284, B:380:0x0285, B:381:0x0286, B:382:0x0287, B:384:0x0297, B:386:0x02a3, B:390:0x02b8, B:392:0x02be, B:394:0x02c2, B:396:0x02cb, B:397:0x02cd, B:399:0x02d4, B:410:0x0304, B:469:0x0457, B:470:0x0458, B:401:0x02d7, B:403:0x02ec, B:404:0x02ee, B:406:0x02f2, B:408:0x02f5, B:409:0x02f8, B:387:0x02a8, B:411:0x030a, B:413:0x0318, B:414:0x031b, B:415:0x031f, B:416:0x0320, B:417:0x0321, B:418:0x032e, B:420:0x0334, B:422:0x033e, B:424:0x0348, B:425:0x0359, B:427:0x035f, B:428:0x0368, B:430:0x037b, B:432:0x038d, B:434:0x0393, B:438:0x03a3, B:441:0x03b3, B:443:0x03ca, B:444:0x03ce, B:446:0x03d4, B:456:0x0426, B:458:0x0432, B:449:0x03e6, B:451:0x03f2, B:453:0x040d, B:459:0x0436, B:454:0x0420, B:457:0x042e, B:461:0x043e, B:472:0x045a, B:473:0x0489, B:398:0x02ce, B:405:0x02ef), top: B:488:0x0004, inners: #2, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C36171hI A00(FbUserSession fbUserSession, AbstractC877746t abstractC877746t, C48162Af c48162Af, String str, List list, String[] strArr, boolean z, boolean z2, boolean z3) {
        C36171hI c36171hI;
        Object[] objArr;
        ArrayList arrayList;
        Map map;
        ImmutableList immutableListBuild;
        C82443s4 c82443s4A00;
        Object obj;
        ArrayList arrayList2;
        try {
            synchronized (c48162Af) {
            }
            ((C1CI) c48162Af.A02.get()).A09("MessagingItemValueModelRanker must not be called on the UI thread");
            if (list == null || list.isEmpty()) {
                c36171hI = C36171hI.A03;
            } else {
                C82173rb c82173rb = (C82173rb) C1C7.A04(fbUserSession, 68267);
                Object objA04 = C1C7.A04(fbUserSession, 68268);
                C56682gM c56682gM = (C56682gM) objA04;
                C24750yX.A0G(fbUserSession, 0);
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    Object obj2 = jSONObject.get("ctr_multiply_values");
                    if (obj2 == null) {
                        C24750yX.A0K(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                        throw C0RU.createAndThrow();
                    }
                    ((JSONObject) obj2).get("base_values");
                    jSONObject.get("ctr_value_features");
                    jSONObject.toString();
                    AbstractC272018e.A05(65839);
                    C82193rd c82193rd = new C82193rd(fbUserSession, str);
                    LinkedHashMap linkedHashMapA01 = AbstractC82203rg.A01(abstractC877746t, list);
                    synchronized (objA04) {
                        try {
                            arrayList = new ArrayList();
                            map = c56682gM.A0J;
                            Collection collectionValues = map.values();
                            ArrayList<C56692gN> arrayList3 = new ArrayList();
                            for (Object obj3 : collectionValues) {
                                if (((C56692gN) obj3).A0T) {
                                    arrayList3.add(obj3);
                                }
                            }
                            for (C56692gN c56692gN : arrayList3) {
                                arrayList.addAll(c56692gN.A0O);
                                String str2 = c56692gN.A0N;
                                if (str2 != null) {
                                    arrayList.add(str2);
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    arrayList.addAll(linkedHashMapA01.keySet());
                    ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList);
                    ImmutableList immutableList = c82193rd.A02;
                    ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
                    int size = immutableList.size();
                    for (int i = 0; i < size; i++) {
                        EnumC36231hP enumC36231hP = (EnumC36231hP) immutableList.get(i);
                        synchronized (c48162Af) {
                        }
                        C36241hQ c36241hQ = (C36241hQ) C1C7.A04(fbUserSession, 67889);
                        C24750yX.A0G(enumC36231hP, 0);
                        ConcurrentHashMap concurrentHashMap = c36241hQ.A01;
                        C36601i2 c36601i2 = (C36601i2) concurrentHashMap.get(enumC36231hP);
                        if (c36601i2 == null) {
                            Object obj4 = c48162Af.A00.get();
                            if (z3) {
                                C61652qu c61652quA00 = ((C36621i4) obj4).A00(enumC36231hP);
                                c36601i2 = new C36601i2(enumC36231hP, (ImmutableList) c61652quA00.A00, c61652quA00.A01);
                                concurrentHashMap.put(c36601i2.A00, c36601i2);
                            } else {
                                C24750yX.A0G(immutableListCopyOf, 0);
                                C36641i6 c36641i6 = (C36641i6) ((C36621i4) obj4).A00.A00.get();
                                ((C1CI) c36641i6.A00.get()).A09("MessagingContactsRankingStoreHelper must not be called on the main thread");
                                C61652qu c61652quA01 = C36641i6.A01(enumC36231hP, c36641i6, immutableListCopyOf, null);
                                c36601i2 = new C36601i2(enumC36231hP, (ImmutableList) c61652quA01.A00, c61652quA01.A01);
                            }
                            c36601i2.toString();
                        } else {
                            c36601i2.toString();
                        }
                        synchronized (c48162Af) {
                        }
                        builder.put(enumC36231hP, c36601i2);
                    }
                    ImmutableMap immutableMapBuild = builder.build();
                    HashMap map2 = new HashMap(immutableListCopyOf.size());
                    C4GG it = immutableMapBuild.keySet().iterator();
                    while (it.hasNext()) {
                        ImmutableList immutableList2 = ((C36601i2) immutableMapBuild.get(it.next())).A01;
                        int size2 = immutableList2.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            C38261l9 c38261l9 = (C38261l9) immutableList2.get(i2);
                            if (immutableListCopyOf.contains(c38261l9.A04)) {
                                String str3 = c38261l9.A04;
                                ArrayList arrayList4 = (ArrayList) map2.get(str3);
                                if (arrayList4 != null) {
                                    arrayList4.add(c38261l9);
                                } else {
                                    map2.put(str3, new ArrayList(Arrays.asList(c38261l9)));
                                }
                            }
                        }
                    }
                    synchronized (objA04) {
                        try {
                            Collection collectionValues2 = map.values();
                            ArrayList<C56692gN> arrayList5 = new ArrayList();
                            for (Object obj5 : collectionValues2) {
                                if (((C56692gN) obj5).A0T) {
                                    arrayList5.add(obj5);
                                }
                            }
                            for (C56692gN c56692gN2 : arrayList5) {
                                Iterator it2 = c56692gN2.A0O.iterator();
                                double d = 0.0d;
                                while (true) {
                                    obj = null;
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    String strA0h = AnonymousClass001.A0h(it2);
                                    ArrayList arrayList6 = (ArrayList) map2.get(strA0h);
                                    if (arrayList6 != null) {
                                        Iterator it3 = arrayList6.iterator();
                                        while (true) {
                                            if (!it3.hasNext()) {
                                                break;
                                            }
                                            Object next = it3.next();
                                            if (C24750yX.areEqual(((C38261l9) next).A04, strA0h)) {
                                                obj = next;
                                                break;
                                            }
                                        }
                                        if (((C38261l9) obj) != null) {
                                            d += ((C4LD) r12).A00;
                                        }
                                    }
                                }
                                c56692gN2.A02 = c56692gN2.A0O.isEmpty() ? 0.0d : d / c56692gN2.A0O.size();
                                if (!C24750yX.areEqual(c56692gN2.A0N, ((FbUserSessionImpl) c56682gM.A0C).A00) && (arrayList2 = (ArrayList) map2.get(c56692gN2.A0N)) != null) {
                                    Iterator it4 = arrayList2.iterator();
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            break;
                                        }
                                        Object next2 = it4.next();
                                        C38261l9 c38261l92 = (C38261l9) next2;
                                        if (C24750yX.areEqual(c38261l92.A04, c56692gN2.A0N) && c38261l92.A03 == EnumC36231hP.A0B) {
                                            obj = next2;
                                            break;
                                        }
                                    }
                                    if (((C38261l9) obj) != null) {
                                        c56692gN2.A03 = ((C4LD) r12).A00;
                                    }
                                }
                                c56692gN2.A04 = c56692gN2.A02 + c56692gN2.A03;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    synchronized (c48162Af) {
                    }
                    ArrayList arrayList7 = new ArrayList(immutableListCopyOf.size());
                    int size3 = immutableListCopyOf.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        String str4 = (String) immutableListCopyOf.get(i3);
                        ImmutableList immutableListM410of = map2.get(str4) == null ? ImmutableList.m410of() : ImmutableList.copyOf((Collection) map2.get(str4));
                        if (z) {
                            C56692gN c56692gNA04 = c56682gM.A04(str4);
                            if (c56692gNA04 == null || c56692gNA04.A0X) {
                                c82443s4A00 = c48162Af.A01.A00(c82193rd, immutableListM410of, str4, strArr, z2);
                                C24750yX.A0G(str4, 0);
                                String strA00 = C82173rb.A00(c82173rb, str4, str);
                                if (strA00 != null) {
                                    C17340kF c17340kF = c82173rb.A00;
                                    synchronized (c17340kF) {
                                        c17340kF.A05(strA00, c82443s4A00);
                                    }
                                }
                                if (c56692gNA04 != null) {
                                    c56692gNA04.A0X = false;
                                }
                            } else {
                                C24750yX.A0G(str4, 0);
                                String strA002 = C82173rb.A00(c82173rb, str4, str);
                                if (strA002 != null) {
                                    C17340kF c17340kF2 = c82173rb.A00;
                                    synchronized (c17340kF2) {
                                        try {
                                            c82443s4A00 = (C82443s4) c17340kF2.A03(strA002);
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                    if (c82443s4A00 == null) {
                                    }
                                }
                            }
                        } else {
                            c82443s4A00 = c48162Af.A01.A00(c82193rd, immutableListM410of, str4, strArr, z2);
                        }
                        arrayList7.add(c82443s4A00);
                    }
                    Collections.sort(arrayList7, AbstractC82203rg.A00);
                    if (C18960nH.A01.BYv(3)) {
                        arrayList7.toString();
                    }
                    ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayList7);
                    synchronized (c48162Af) {
                    }
                    StringBuilder sb = new StringBuilder();
                    C4GG it5 = immutableMapBuild.keySet().iterator();
                    while (it5.hasNext()) {
                        Object next3 = it5.next();
                        if (immutableMapBuild.get(next3) != null && ((C36601i2) immutableMapBuild.get(next3)).A02 != null) {
                            sb.append(((C36601i2) immutableMapBuild.get(next3)).A02);
                            sb.append(";");
                        }
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    String string = sb.toString();
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    ImmutableList.Builder builder3 = ImmutableList.builder();
                    int size4 = immutableListCopyOf2.size();
                    loop12: for (int i4 = 0; i4 < size4; i4++) {
                        C82443s4 c82443s4 = (C82443s4) immutableListCopyOf2.get(i4);
                        Object objRemove = linkedHashMapA01.remove(c82443s4.A01);
                        if (objRemove != null) {
                            float f = c82443s4.A00;
                            if (!(objRemove instanceof C56462fd) || !((C56462fd) objRemove).A00.A0B() || f != 0.0f || !C18N.A1X(C1CO.A03(), 72340761231759189L)) {
                                C82453s5 c82453s5 = new C82453s5();
                                c82453s5.A03 = string;
                                c82453s5.A00 = c82443s4.A00;
                                ArrayList arrayList8 = (ArrayList) map2.get(c82443s4.A01);
                                if (arrayList8 == null) {
                                    immutableListBuild = ImmutableList.m410of();
                                } else {
                                    ImmutableList.Builder builder4 = new ImmutableList.Builder();
                                    int size5 = arrayList8.size();
                                    for (int i5 = 0; i5 < size5; i5++) {
                                        C4LD c4ld = (C4LD) arrayList8.get(i5);
                                        C82463s6 c82463s6 = new C82463s6();
                                        String lowerCase = c4ld.A03.loggingName.toLowerCase(Locale.US);
                                        c82463s6.A02 = lowerCase;
                                        if (lowerCase == null) {
                                            C2N6.A07(lowerCase, "scoreTypeName");
                                            break loop12;
                                        }
                                        c82463s6.A00 = c4ld.A00;
                                        c82463s6.A01 = c4ld.A01;
                                        builder4.add((Object) new ScoreLoggingItem(c82463s6));
                                    }
                                    immutableListBuild = builder4.build();
                                }
                                c82453s5.A01 = immutableListBuild;
                                if (immutableListBuild == null) {
                                    C2N6.A07(immutableListBuild, "rawScoreItems");
                                    throw C0RU.createAndThrow();
                                }
                                c82453s5.A02 = c82443s4.A02;
                                RankingLoggingItem rankingLoggingItem = new RankingLoggingItem(c82453s5);
                                Object objA00 = abstractC877746t.A00(rankingLoggingItem, objRemove);
                                if (objA00 != null) {
                                    objRemove = objA00;
                                }
                                builder2.add(objRemove);
                                builder3.add((Object) rankingLoggingItem);
                            }
                        }
                    }
                    C36171hI c36171hI2 = C36171hI.A03;
                    c36171hI = new C36171hI(builder2.build(), builder3.build(), null);
                } catch (JSONException e) {
                    C18960nH.A0M("MessagingContactScoreValueModelConfigProvider", "Failed converting provided config string to JSONObject: %s", e, objArr);
                    C36171hI c36171hI3 = C36171hI.A03;
                    c36171hI = new C36171hI(ImmutableList.copyOf((Collection) list), ImmutableList.copyOf((Collection) Collections.nCopies(list.size(), new RankingLoggingItem(new C82453s5()))), null);
                }
            }
            synchronized (c48162Af) {
            }
            return c36171hI;
        } catch (Throwable th4) {
            synchronized (c48162Af) {
                throw th4;
            }
        }
    }
}
