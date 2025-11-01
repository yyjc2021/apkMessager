package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.contacts.ranking.logging.ScoreLoggingItem;
import com.facebook.messenger.plugins.entityenrichmentplugin.EntityEnrichmentPluginPostmailbox;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.649 */
/* loaded from: classes4.dex */
public final class AnonymousClass649 {
    public static final C36601i2 A05 = new C36601i2(EnumC36231hP.A0S, ImmutableList.m410of(), null);
    public C31768EsK A00;
    public final C0M4 A01 = new C271818c(16424);
    public final C0M4 A03 = new C271918d(66044);
    public final C0M4 A04 = new C271918d(99197);
    public final C0M4 A02 = new C271918d(99345);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x01bb: INVOKE (r5 I:X.649), (r4 I:java.lang.String) STATIC call: X.649.A02(X.649, java.lang.String):void A[MD:(X.649, java.lang.String):void (m)], block:B:140:0x01bb */
    public static C36171hI A00(FbUserSession fbUserSession, AbstractC877746t abstractC877746t, AnonymousClass649 anonymousClass649, EnumC36231hP enumC36231hP, Comparator comparator, List list) {
        AnonymousClass649 anonymousClass649A02;
        C36171hI c36171hI;
        ImmutableList immutableListM411of;
        try {
            A02(anonymousClass649, "ranking started");
            ((C1CI) anonymousClass649.A01.get()).A09("MessagingItemRanker must not be called on the UI thread");
            if (list == null || list.isEmpty()) {
                c36171hI = C36171hI.A03;
            } else {
                LinkedHashMap linkedHashMapA01 = AbstractC82203rg.A01(abstractC877746t, list);
                A01(anonymousClass649, enumC36231hP, "ranking score fetch started", null);
                ConcurrentHashMap concurrentHashMap = ((C36241hQ) C1C7.A04(fbUserSession, 67889)).A01;
                C36601i2 c36601i2 = (C36601i2) concurrentHashMap.get(enumC36231hP);
                if (c36601i2 == null || c36601i2.A01.isEmpty()) {
                    if (enumC36231hP == EnumC36231hP.A0S) {
                        c36601i2 = A05;
                    } else {
                        C61652qu c61652quA00 = ((C36621i4) anonymousClass649.A03.get()).A00(enumC36231hP);
                        c36601i2 = new C36601i2(enumC36231hP, (ImmutableList) c61652quA00.A00, c61652quA00.A01);
                    }
                    concurrentHashMap.put(c36601i2.A00, c36601i2);
                    A01(anonymousClass649, enumC36231hP, "ranking score fetch ended", EntityEnrichmentPluginPostmailbox.DB_FILE_EXTENSION);
                } else {
                    A01(anonymousClass649, enumC36231hP, "ranking score fetch ended", "cache");
                }
                ImmutableMap immutableMapA00 = AbstractC82203rg.A00(c36601i2);
                A02(anonymousClass649, "ranking scorer started");
                ImmutableList.Builder builder = ImmutableList.builder();
                ImmutableList.Builder builder2 = ImmutableList.builder();
                ImmutableList.Builder builder3 = ImmutableList.builder();
                ImmutableList.Builder builder4 = ImmutableList.builder();
                ImmutableList immutableList = c36601i2.A01;
                int size = immutableList.size();
                for (int i = 0; i < size; i++) {
                    C38261l9 c38261l9 = (C38261l9) immutableList.get(i);
                    if (linkedHashMapA01.containsKey(c38261l9.A04)) {
                        String str = c38261l9.A04;
                        Object objRemove = linkedHashMapA01.remove(str);
                        ImmutableList.m410of();
                        String str2 = c38261l9.A00;
                        float f = ((C4LD) c38261l9).A00;
                        C38261l9 c38261l92 = (C38261l9) immutableMapA00.get(str);
                        if (c38261l92 == null) {
                            immutableListM411of = ImmutableList.m410of();
                        } else {
                            String lowerCase = c38261l92.A03.loggingName.toLowerCase(Locale.US);
                            if (lowerCase == null) {
                                C2N6.A07(lowerCase, "scoreTypeName");
                                throw C0RU.createAndThrow();
                            }
                            immutableListM411of = ImmutableList.m411of((Object) new ScoreLoggingItem(lowerCase, ((C4LD) c38261l92).A01, ((C4LD) c38261l92).A00));
                        }
                        if (immutableListM411of == null) {
                            C2N6.A07(immutableListM411of, "rawScoreItems");
                            throw C0RU.createAndThrow();
                        }
                        RankingLoggingItem rankingLoggingItem = new RankingLoggingItem(immutableListM411of, str2, f);
                        Object objA00 = abstractC877746t.A00(rankingLoggingItem, objRemove);
                        anonymousClass649.A02.get();
                        if (C30367EJz.A00(fbUserSession) && ((C4LD) c38261l9).A00 == 0.0f) {
                            if (objA00 != null) {
                                objRemove = objA00;
                            }
                            builder3.add(objRemove);
                            builder4.add((Object) rankingLoggingItem);
                        } else {
                            if (objA00 != null) {
                                objRemove = objA00;
                            }
                            builder.add(objRemove);
                            builder2.add((Object) rankingLoggingItem);
                        }
                    }
                }
                if (!linkedHashMapA01.isEmpty()) {
                    RankingLoggingItem rankingLoggingItem2 = new RankingLoggingItem(ImmutableList.m410of(), c36601i2.A02, 0.0f);
                    builder2.addAll(Collections.nCopies(linkedHashMapA01.values().size(), rankingLoggingItem2));
                    Collection collectionValues = linkedHashMapA01.values();
                    Collection collection = collectionValues;
                    if (comparator != null) {
                        ArrayList arrayListA0v = AnonymousClass001.A0v(collectionValues);
                        Collections.sort(arrayListA0v, comparator);
                        collection = arrayListA0v;
                    }
                    for (Object obj : collection) {
                        Object objA002 = abstractC877746t.A00(rankingLoggingItem2, obj);
                        if (objA002 != null) {
                            obj = objA002;
                        }
                        builder.add(obj);
                    }
                }
                builder2.addAll(builder4.build());
                builder.addAll(builder3.build());
                C36171hI c36171hI2 = C36171hI.A03;
                c36171hI = new C36171hI(builder.build(), builder2.build(), c36601i2.A02);
                A02(anonymousClass649, "ranking scorer ended");
            }
            A02(anonymousClass649, "ranking ended");
            anonymousClass649.A00 = null;
            return c36171hI;
        } catch (Throwable th) {
            A02(anonymousClass649A02, "ranking ended");
            anonymousClass649A02.A00 = null;
            throw th;
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.649) */
    public static synchronized void A01(AnonymousClass649 anonymousClass649, EnumC36231hP enumC36231hP, String str, String str2) {
        synchronized (anonymousClass649) {
            if (anonymousClass649.A00 != null) {
                ((C48212Al) anonymousClass649.A04.get()).A00(anonymousClass649.A00, enumC36231hP, str, str2);
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.649) */
    public static synchronized void A02(AnonymousClass649 anonymousClass649, String str) {
        synchronized (anonymousClass649) {
            A01(anonymousClass649, null, str, null);
        }
    }
}
