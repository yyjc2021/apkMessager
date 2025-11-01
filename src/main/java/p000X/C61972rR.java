package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Absent;
import com.google.common.base.Present;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2rR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61972rR extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f129$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61972rR(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        super(1);
        this.f129$t = i;
        this.A00 = obj;
        this.A03 = obj2;
        this.A02 = obj3;
        this.A01 = obj4;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NumberFormatException {
        switch (this.f129$t) {
            case 0:
                ImmutableCollection immutableCollection = (ImmutableCollection) obj;
                C24750yX.A0G(immutableCollection, 0);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                ImmutableCollection immutableCollection2 = (ImmutableCollection) this.A02;
                C24750yX.A0F(immutableCollection2);
                linkedHashSet.addAll(immutableCollection2);
                C4GG it = immutableCollection.iterator();
                C24750yX.A0C(it);
                while (it.hasNext()) {
                    MontageCard montageCard = (MontageCard) it.next();
                    String str = montageCard.A0G;
                    C24750yX.A0C(str);
                    long j = Long.parseLong(str);
                    ConcurrentMap concurrentMap = ((C51442Pk) this.A03).A07;
                    C24750yX.A0C(concurrentMap);
                    Long lValueOf = Long.valueOf(j);
                    concurrentMap.put(lValueOf, new Present(montageCard));
                    linkedHashSet.remove(lValueOf);
                    ((ImmutableList.Builder) this.A00).add((Object) montageCard);
                }
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    long jA07 = AnonymousClass001.A07(it2.next());
                    ConcurrentMap concurrentMap2 = ((C51442Pk) this.A03).A07;
                    C24750yX.A0C(concurrentMap2);
                    concurrentMap2.put(Long.valueOf(jA07), Absent.INSTANCE);
                }
                Function1 function1 = (Function1) this.A01;
                ImmutableList immutableListBuild = ((ImmutableList.Builder) this.A00).build();
                C24750yX.A0C(immutableListBuild);
                function1.invoke(immutableListBuild);
                break;
            case 1:
                final C273418w c273418w = (C273418w) this.A02;
                C0M4 c0m4 = c273418w.A00;
                Long lA01 = ((C2KY) c0m4.get()).A01();
                final C480529p c480529p = (C480529p) this.A03;
                if (lA01 != null) {
                    C480529p.A05(c480529p, lA01.longValue());
                } else {
                    final ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16431);
                    scheduledExecutorService.execute(new Runnable() { // from class: X.3ZA
                        public static final String __redex_internal_original_name = "SearchBarMetaAiButton$render$1$2$1";

                        @Override // java.lang.Runnable
                        public final void run() throws ExecutionException, InterruptedException {
                            try {
                                C480529p c480529p2 = c480529p;
                                Object obj2 = ((C2KY) C273418w.A0D(c273418w)).A00(scheduledExecutorService).get();
                                C24750yX.A0C(obj2);
                                C480529p.A05(c480529p2, AnonymousClass001.A07(obj2));
                            } catch (InterruptedException | ExecutionException | TimeoutException e) {
                                C18960nH.A0H("SearchBarMetaAiButton", "Failed to fetch Meta AI FBID", e);
                            }
                        }
                    });
                }
                if (C18N.A1X(C1CO.A0B(c480529p.A00, 0), 36321052367406169L)) {
                    C2J8 c2j8 = (C2J8) C273418w.A0D((C273418w) this.A01);
                    Long lA012 = ((C2KY) c0m4.get()).A01();
                    C2J8.A06(null, null, null, c2j8, "meta_ai", lA012 != null ? lA012.toString() : null, null, null, 0, 14);
                    break;
                }
                break;
            default:
                final C480529p c480529p2 = (C480529p) this.A03;
                FbUserSession fbUserSession = c480529p2.A00;
                C24750yX.A0G(fbUserSession, 0);
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052367406169L)) {
                    final C273418w c273418w2 = (C273418w) this.A02;
                    Long lA013 = ((C2KY) c273418w2.A00.get()).A01();
                    final C273418w c273418w3 = (C273418w) this.A01;
                    if (lA013 == null) {
                        final ScheduledExecutorService scheduledExecutorService2 = (ScheduledExecutorService) C272118f.A01(16431);
                        scheduledExecutorService2.execute(new Runnable() { // from class: X.3Zf
                            public static final String __redex_internal_original_name = "SearchBarMetaAiButton$render$2$2$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                C2J8 c2j82;
                                FbUserSession fbUserSession2;
                                String string = null;
                                try {
                                    try {
                                        Long l = (Long) ((C2KY) C273418w.A0D(c273418w2)).A00(scheduledExecutorService2).get();
                                        c2j82 = (C2J8) C273418w.A0D(c273418w3);
                                        fbUserSession2 = c480529p2.A00;
                                        if (l != null) {
                                            string = l.toString();
                                        }
                                    } catch (InterruptedException | ExecutionException | TimeoutException e) {
                                        C18960nH.A0H("SearchBarMetaAiButton", "Failed to fetch Meta AI FBID", e);
                                        c2j82 = (C2J8) C273418w.A0D(c273418w3);
                                        fbUserSession2 = c480529p2.A00;
                                    }
                                    c2j82.A0j(fbUserSession2, string);
                                } catch (Throwable th) {
                                    ((C2J8) C273418w.A0D(c273418w3)).A0j(c480529p2.A00, string);
                                    throw th;
                                }
                            }
                        });
                        break;
                    } else {
                        ((C2J8) c273418w3.A00.get()).A0j(fbUserSession, String.valueOf(lA013.longValue()));
                        break;
                    }
                }
                break;
        }
        return C0Es.A00;
    }
}
