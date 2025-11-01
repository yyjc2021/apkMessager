package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.meetups.speakeasy.model.CallLinkParticipant;
import com.facebook.messaging.sharing.broadcastflow.model.BroadcastFlowRealTimeFetchParam;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.SingletonImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class HGR implements Callable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C34031G0y A02;
    public final /* synthetic */ G6C A03;
    public final /* synthetic */ C32715Fa0 A04;
    public final /* synthetic */ C34655Gd8 A05;
    public final /* synthetic */ ImmutableList A06;
    public final /* synthetic */ ImmutableList A07;

    public HGR(FbUserSession fbUserSession, C34031G0y c34031G0y, G6C g6c, C32715Fa0 c32715Fa0, C34655Gd8 c34655Gd8, ImmutableList immutableList, ImmutableList immutableList2, int i) {
        this.A00 = i;
        this.A05 = c34655Gd8;
        this.A03 = g6c;
        this.A04 = c32715Fa0;
        this.A01 = fbUserSession;
        this.A06 = immutableList;
        this.A07 = immutableList2;
        this.A02 = c34031G0y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x024d  */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v6 */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        ImmutableList immutableList;
        ImmutableList immutableList2;
        ImmutableList immutableListM410of;
        ImmutableList immutableList3;
        ImmutableList immutableListBuild;
        C4GG c4ggA0e;
        C4GG c4ggA0e2;
        EnumC32514FNq enumC32514FNq;
        EL0 el0;
        String str;
        String str2;
        final String string;
        EnumC32514FNq enumC32514FNq2;
        C61652qu c61652qu;
        String str3;
        C51b c51b;
        ListenableFuture listenableFutureA0f;
        InterfaceC36318HNt c35467Gso;
        C4LW ej7;
        String str4;
        InterfaceC36318HNt c35467Gso2;
        String str5;
        C51b c51b2;
        ImmutableList.Builder builder = ImmutableList.builder();
        int i = this.A00;
        if (i > 0) {
            final C34655Gd8 c34655Gd8 = this.A05;
            G6C g6c = this.A03;
            boolean z = g6c.A0v;
            Set setEmptySet = Collections.emptySet();
            C24750yX.A0C(setEmptySet);
            ?? r13 = c34655Gd8.A0G;
            Future futureSubmit = null;
            if (r13 != 0) {
                ECI.A0W(c34655Gd8).A04(C34655Gd8.A0J, c34655Gd8.A02);
            }
            c34655Gd8.A0F = C18N.A0f();
            BroadcastFlowRealTimeFetchParam broadcastFlowRealTimeFetchParam = g6c.A0A;
            GLI gli = (GLI) C273418w.A0D(c34655Gd8.A0A);
            FbUserSession fbUserSession = c34655Gd8.A02;
            if (gli.A02(fbUserSession)) {
                C273418w.A0C(((C33931FyK) C273418w.A0D(c34655Gd8.A04)).A00).markerPoint(276892616, "start_network_load");
                futureSubmit = ECH.A18(c34655Gd8.A03).submit(new HGJ(i, 0, broadcastFlowRealTimeFetchParam, c34655Gd8));
            }
            ImmutableMap.Builder builderA15 = ECF.A15();
            ImmutableMap.Builder builderA152 = ECF.A15();
            ImmutableList immutableListA0c = C18N.A0c();
            if (futureSubmit != null) {
                enumC32514FNq = EnumC32514FNq.FETCH_FROM_SERVER;
                el0 = EL0.A0C;
                try {
                    long j = c34655Gd8.A00;
                    C32755Faw c32755Faw = j > 0 ? (C32755Faw) futureSubmit.get(j, TimeUnit.MILLISECONDS) : (C32755Faw) futureSubmit.get();
                    if (r13 != 0) {
                        ECI.A0W(c34655Gd8).A03(C34655Gd8.A0J);
                    }
                    if (c32755Faw != null) {
                        C3IA c3ia = c32755Faw.A01;
                        str = c3ia != null ? c3ia.A03 : "";
                        try {
                            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                            C3IA c3ia2 = c32755Faw.A01;
                            if (c3ia2 != null) {
                                C4GG c4ggA0e3 = C18N.A0e(c3ia2.A02);
                                while (c4ggA0e3.hasNext()) {
                                    C4LD c4ld = (C4LD) C18N.A0o(c4ggA0e3);
                                    String str6 = c4ld.A04;
                                    long j2 = Long.parseLong(str6);
                                    if (j2 >= 0) {
                                        builderA15.put(str6, c4ld);
                                        EnumC38231l6 enumC38231l6 = c4ld.A02;
                                        if (enumC38231l6 == EnumC38231l6.A06) {
                                            builderA0x.add((Object) ECI.A0P(c34655Gd8.A02, j2));
                                            c51b2 = C51b.A07;
                                        } else if (enumC38231l6 == EnumC38231l6.A09) {
                                            builderA0x.add((Object) ECH.A0M(str6));
                                            c51b2 = C51b.A0F;
                                        } else if (z && (enumC38231l6 == EnumC38231l6.A04 || enumC38231l6 == EnumC38231l6.A0C || enumC38231l6 == EnumC38231l6.A05)) {
                                            builderA0x.add((Object) ThreadKey.A05(Long.parseLong(str6)));
                                            c51b2 = C51b.A05;
                                        }
                                        builderA152.put(str6, c51b2);
                                    }
                                }
                            }
                            ImmutableList immutableListA01 = C1C4.A01(builderA0x);
                            AbstractC165617oR.A19(c34655Gd8.A0D, fbUserSession, 0);
                            if (C18N.A1X(C1CO.A08(), 36319944262369119L)) {
                                ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                                ImmutableList.Builder builderA0x3 = AbstractC93734aB.A0x();
                                C4GG c4ggA0e4 = C18N.A0e(immutableListA01);
                                while (c4ggA0e4.hasNext()) {
                                    ThreadKey threadKey = (ThreadKey) C18N.A0o(c4ggA0e4);
                                    if (!setEmptySet.contains(ThreadKey.A0q(threadKey) ? C18O.A0g(threadKey) : threadKey.toString())) {
                                        if (ThreadKey.A0a(threadKey)) {
                                            builderA0x2.add((Object) threadKey);
                                        } else {
                                            builderA0x3.add((Object) threadKey);
                                        }
                                    }
                                }
                                ImmutableList immutableListA012 = C1C4.A01(builderA0x2);
                                ImmutableList immutableListA013 = C1C4.A01(builderA0x3);
                                int size = immutableListA012.size();
                                int size2 = immutableListA013.size();
                                ImmutableList.Builder builderA0x4 = AbstractC93734aB.A0x();
                                int iMax = (int) Math.max(size, size2);
                                for (int i2 = 0; i2 < iMax; i2++) {
                                    if (i2 < size2) {
                                        ECF.A1V(builderA0x4, immutableListA013, i2);
                                    }
                                    if (i2 < size) {
                                        ECF.A1V(builderA0x4, immutableListA012, i2);
                                    }
                                }
                                immutableListA01 = C1C4.A01(builderA0x4);
                            }
                            immutableListA0c = immutableListA01.subList(0, (int) Math.min(immutableListA01.size(), i));
                            if (c34655Gd8.A0H) {
                                ECH.A18(c34655Gd8.A03).execute(new HD4(c32755Faw, c34655Gd8));
                            }
                            C273418w.A0C(((C33931FyK) C273418w.A0D(c34655Gd8.A04)).A00).markerPoint(276892616, "loaded_from_network");
                            C273418w.A0C(((C33931FyK) C273418w.A0D(c34655Gd8.A04)).A00).markerAnnotate(276892616, "num_valid_thread_keys_returned", immutableListA01.size());
                            r13 = "";
                            str2 = r13;
                        } catch (Exception e) {
                            e = e;
                            if (e instanceof TimeoutException) {
                                if (r13 != 0) {
                                    ECI.A0W(c34655Gd8).A03(C34655Gd8.A0J);
                                }
                                ((GLI) C273418w.A0D(c34655Gd8.A0A)).A01(fbUserSession);
                                C18960nH.A0K(C34655Gd8.__redex_internal_original_name, "TopThreadsLoader fetch scores from GraphQL didn't return results in %dms", e, C18N.A1a(c34655Gd8.A00));
                                str5 = "timeout";
                            } else {
                                if (!(e instanceof ExecutionException) && !(e instanceof InterruptedException)) {
                                    throw e;
                                }
                                String message = e.getMessage();
                                C18960nH.A0M(C34655Gd8.__redex_internal_original_name, "TopThreadsLoader fetch scores from GraphQL failed with exception %s", e, e);
                                str5 = message;
                            }
                            enumC32514FNq = EnumC32514FNq.FALLBACK_TO_CACHE;
                            el0 = EL0.A0B;
                            str2 = str5;
                            if (broadcastFlowRealTimeFetchParam != null) {
                            }
                            enumC32514FNq2 = enumC32514FNq;
                            if (enumC32514FNq2 == EnumC32514FNq.FALLBACK_TO_CACHE) {
                            }
                            C32715Fa0 c32715Fa0 = this.A04;
                            C273418w.A0G(c32715Fa0.A02);
                            FbUserSession fbUserSession2 = this.A01;
                            if (C18N.A08(C1CO.A08(), 36594238053943388L) <= 0) {
                            }
                            FZz fZz = (FZz) C273418w.A0D(c32715Fa0.A03);
                            immutableList = this.A06;
                            immutableList2 = this.A07;
                            C34031G0y c34031G0y = this.A02;
                            C24750yX.A0G(c34031G0y, 4);
                            C118305hR c118305hR = (C118305hR) C273418w.A0D(fZz.A02);
                            C473126d c473126dA00 = ((C472926b) C273418w.A0D(fZz.A01)).A00(C18M.A00(2177));
                            c473126dA00.A05 = C26W.A05;
                            c473126dA00.A07 = true;
                            c473126dA00.A09 = true;
                            c473126dA00.A01 = EnumC473326g.A03;
                            c473126dA00.A0I = true;
                            c473126dA00.A00 = iA08;
                            c473126dA00.A0A = true;
                            ImmutableList immutableListA00 = c118305hR.A00(fbUserSession2, c473126dA00);
                            C24750yX.A0G(immutableListA00, 0);
                            if (!immutableListA00.isEmpty()) {
                            }
                            C24750yX.A0F(immutableListM410of);
                            C24750yX.A0G(immutableListM410of, 0);
                            if (immutableList != null) {
                                ImmutableList.Builder builder2 = ImmutableList.builder();
                                c4ggA0e2 = C18N.A0e(immutableListM410of);
                                while (c4ggA0e2.hasNext()) {
                                }
                                immutableListM410of = C1C4.A01(builder2);
                            }
                            if (C18N.A1X(ECG.A0d(66956), 36317045160161278L)) {
                            }
                            FyN fyN = (FyN) C273418w.A0D(c34031G0y.A01.A01);
                            FbUserSession fbUserSession3 = c34031G0y.A00;
                            EnumC36231hP enumC36231hP = EnumC36231hP.A0L;
                            AnonymousClass649 anonymousClass649 = (AnonymousClass649) AbstractC272018e.A05(49319);
                            C273418w.A0G(fyN.A00);
                            C36171hI c36171hIA00 = AnonymousClass649.A00(fbUserSession3, AbstractC48232An.A00, anonymousClass649, enumC36231hP, null, immutableListM410of);
                            immutableList3 = c36171hIA00.A00;
                            C24750yX.A0B(immutableList3);
                            ImmutableList immutableList4 = c36171hIA00.A01;
                            C24750yX.A0B(immutableList4);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C32971FgN c32971FgN = (C32971FgN) C273418w.A0D(fZz.A03);
                            FOT fot = FOT.A01;
                            C51b c51b3 = C51b.A07;
                            if (immutableList3.isEmpty()) {
                            }
                            C24750yX.A0C(immutableListBuild);
                            if (immutableList2 != null) {
                                ImmutableList.Builder builder3 = ImmutableList.builder();
                                ImmutableList.Builder builder4 = ImmutableList.builder();
                                c4ggA0e = C18N.A0e(immutableListBuild);
                                while (c4ggA0e.hasNext()) {
                                }
                                ImmutableList.Builder builder5 = ImmutableList.builder();
                                ECG.A1P(builder4, builder5);
                                immutableListBuild = ECI.A0k(builder5, builder3.build());
                            }
                            return C1C4.A02(builder, immutableListBuild);
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    str = "";
                }
                string = broadcastFlowRealTimeFetchParam != null ? broadcastFlowRealTimeFetchParam.A03 : EnumC32463FLf.A0A.toString();
                enumC32514FNq2 = enumC32514FNq;
                if (enumC32514FNq2 == EnumC32514FNq.FALLBACK_TO_CACHE || enumC32514FNq2 == EnumC32514FNq.READ_FROM_CACHE) {
                    Future futureSubmit2 = ECH.A18(c34655Gd8.A03).submit(new HGD(c34655Gd8, string, i));
                    C24750yX.A0C(futureSubmit2);
                    try {
                        c61652qu = (C61652qu) futureSubmit2.get();
                        if (c61652qu != null) {
                            String str7 = c61652qu.A01;
                            String str8 = str7 != null ? str7 : "";
                            ImmutableCollection immutableCollection = (ImmutableCollection) c61652qu.A00;
                            ImmutableList.Builder builderA0x5 = AbstractC93734aB.A0x();
                            C4GG c4ggA0e5 = C18N.A0e(immutableCollection);
                            while (c4ggA0e5.hasNext()) {
                                C4LD c4ld2 = (C4LD) C18N.A0o(c4ggA0e5);
                                if (string == null || !string.equals(EnumC32463FLf.A0A.toString())) {
                                    builderA15.put(c4ld2.A04, c4ld2);
                                } else {
                                    C273418w.A0G(c34655Gd8.A05);
                                    if (!C18N.A1X(C1CO.A0B(c34655Gd8.A02, 0), 36317740944077654L)) {
                                    }
                                }
                                EnumC38231l6 enumC38231l62 = c4ld2.A02;
                                if (enumC38231l62 == EnumC38231l6.A06) {
                                    str3 = c4ld2.A04;
                                    builderA0x5.add((Object) ECI.A0P(c34655Gd8.A02, Long.parseLong(str3)));
                                    c51b = C51b.A07;
                                } else if (enumC38231l62 == EnumC38231l6.A09) {
                                    str3 = c4ld2.A04;
                                    builderA0x5.add((Object) ECH.A0M(str3));
                                    c51b = C51b.A0F;
                                } else if (z && (enumC38231l62 == EnumC38231l6.A04 || enumC38231l62 == EnumC38231l6.A0C || enumC38231l62 == EnumC38231l6.A05)) {
                                    str3 = c4ld2.A04;
                                    builderA0x5.add((Object) ThreadKey.A05(Long.parseLong(str3)));
                                    c51b = C51b.A05;
                                }
                                builderA152.put(str3, c51b);
                            }
                            immutableListA0c = C1C4.A01(builderA0x5);
                            C273418w.A0C(((C33931FyK) C273418w.A0D(c34655Gd8.A04)).A00).markerAnnotate(276892616, "num_valid_thread_keys_from_cache", immutableListA0c.size());
                            str = str8;
                        }
                    } catch (Exception e3) {
                        C18960nH.A0J(C34655Gd8.__redex_internal_original_name, "TopThreadsLoader getScoreSortResult() failed", e3);
                        c34655Gd8.A0F.setException(e3);
                        if (c34655Gd8.A0G) {
                            ECI.A0W(c34655Gd8).A01(enumC32514FNq, C34655Gd8.A0J, c34655Gd8.A02, e3.getMessage(), 1, 0, ECJ.A03(c34655Gd8));
                        }
                    }
                    if (c34655Gd8.A0H) {
                        C273418w.A0E(c34655Gd8.A03).execute(new Runnable() { // from class: X.3YC
                            public static final String __redex_internal_original_name = "TopThreadsLoader$maybeFetchAndReplaceScoresInDb$1";

                            /* JADX WARN: Removed duplicated region for block: B:13:0x006e  */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void run() {
                                EnumC36231hP enumC36231hP2;
                                C3IA c3iaA01;
                                C68623Br c68623Br;
                                Exception excA01;
                                C34655Gd8 c34655Gd82 = c34655Gd8;
                                EnumC36231hP enumC36231hP3 = C34655Gd8.A0K;
                                C35981gx c35981gx = (C35981gx) C273418w.A0D(c34655Gd82.A09);
                                FbUserSession fbUserSession4 = c34655Gd82.A02;
                                String str9 = string;
                                if (str9 == null || !str9.equals(EnumC32463FLf.A06.toString())) {
                                    enumC36231hP2 = C34655Gd8.A0K;
                                } else {
                                    C273418w.A0G(c34655Gd82.A05);
                                    if (C30367EJz.A00(c34655Gd82.A02)) {
                                        enumC36231hP2 = EnumC36231hP.A06;
                                    }
                                }
                                SingletonImmutableSet singletonImmutableSet = new SingletonImmutableSet(enumC36231hP2);
                                C0M4 c0m4 = c35981gx.A02;
                                ((C3MN) c0m4.get()).A02(fbUserSession4, singletonImmutableSet);
                                C0M4 c0m42 = c35981gx.A01;
                                long jA0D = C18P.A0D(c0m42);
                                C34333GIp c34333GIp = (C34333GIp) c35981gx.A03.get();
                                SingletonImmutableSet singletonImmutableSet2 = new SingletonImmutableSet(enumC36231hP2);
                                ImmutableList.Builder builder6 = ImmutableList.builder();
                                Iterator<E> it = singletonImmutableSet2.iterator();
                                while (it.hasNext()) {
                                    builder6.add((Object) C3KB.A01((EnumC36231hP) it.next()));
                                }
                                ImmutableList immutableListBuild2 = builder6.build();
                                GraphQLResult graphQLResult = null;
                                if (C34333GIp.A01(c34333GIp)) {
                                    Exception exc = new Exception("Blocked in the background during peak");
                                    c68623Br = new C68623Br();
                                    c68623Br.A01 = enumC36231hP2;
                                    c68623Br.A03 = immutableListBuild2;
                                    c68623Br.A00 = null;
                                    c68623Br.A04 = exc;
                                    c68623Br.A02 = null;
                                    c68623Br.A05 = null;
                                } else {
                                    C3MN c3mn = c34333GIp.A04;
                                    c3mn.A03(fbUserSession4, singletonImmutableSet2);
                                    Exception exc2 = null;
                                    try {
                                        c34333GIp.A02.get();
                                        C1OB c1obA02 = C1O9.A02(fbUserSession4);
                                        C84793wt c84793wtA00 = C34333GIp.A00(immutableListBuild2);
                                        AbstractC93734aB.A1N(c84793wtA00, 802523197203077L);
                                        GraphQLResult graphQLResult2 = (GraphQLResult) c1obA02.A06(c84793wtA00).get();
                                        e = null;
                                        graphQLResult = graphQLResult2;
                                    } catch (Exception e4) {
                                        e = e4;
                                    }
                                    boolean z2 = true;
                                    boolean zA1S = AnonymousClass001.A1S(e);
                                    C24750yX.A0G(fbUserSession4, 0);
                                    C4GG c4ggA0e6 = C18N.A0e(singletonImmutableSet2);
                                    while (c4ggA0e6.hasNext()) {
                                        C3MN.A00(c3mn, (EnumC36231hP) c4ggA0e6.next(), zA1S ? "finishGraphQL_with_exception:" : "finishGraphQL:");
                                    }
                                    if (graphQLResult != null) {
                                        c3mn.A04(fbUserSession4, singletonImmutableSet2);
                                        long jA0D2 = C18P.A0D(c34333GIp.A00);
                                        try {
                                            ImmutableList immutableListA02 = GSR.A02(graphQLResult);
                                            c3iaA01 = GSR.A01(enumC36231hP2, GSR.A03(enumC36231hP2, immutableListA02), GSR.A04(enumC36231hP2, immutableListA02), jA0D2);
                                            z2 = false;
                                        } catch (Exception e5) {
                                            c3iaA01 = null;
                                            exc2 = e5;
                                        }
                                        C24750yX.A0G(fbUserSession4, 0);
                                        C4GG c4ggA0e7 = C18N.A0e(singletonImmutableSet2);
                                        while (c4ggA0e7.hasNext()) {
                                            C3MN.A00(c3mn, (EnumC36231hP) c4ggA0e7.next(), z2 ? "finishParse_with_exception:" : "finishParse:");
                                        }
                                    } else {
                                        c3iaA01 = null;
                                    }
                                    c68623Br = new C68623Br();
                                    c68623Br.A01 = enumC36231hP2;
                                    c68623Br.A03 = immutableListBuild2;
                                    c68623Br.A00 = graphQLResult;
                                    c68623Br.A04 = e;
                                    c68623Br.A02 = c3iaA01;
                                    c68623Br.A05 = exc2;
                                }
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                long jA0D3 = C18P.A0D(c0m42);
                                C69993In c69993In = (C69993In) c35981gx.A06.get();
                                C48c c48cA0A = C273418w.A0A(c69993In.A00);
                                c48cA0A.CkB(c69993In.A01, jA0D3 - jA0D);
                                c48cA0A.commit();
                                SingletonImmutableSet singletonImmutableSet3 = new SingletonImmutableSet(enumC36231hP2);
                                C3IA c3ia3 = c68623Br.A02;
                                if (c3ia3 != null) {
                                    ((C3MN) c0m4.get()).A05(fbUserSession4, singletonImmutableSet3);
                                    excA01 = ((C36621i4) c35981gx.A04.get()).A01(fbUserSession4, c3ia3);
                                    C3MN c3mn2 = (C3MN) c0m4.get();
                                    boolean zA1S2 = AnonymousClass001.A1S(excA01);
                                    C24750yX.A0G(fbUserSession4, 0);
                                    C4GG c4ggA0e8 = C18N.A0e(singletonImmutableSet3);
                                    while (c4ggA0e8.hasNext()) {
                                        C3MN.A00(c3mn2, (EnumC36231hP) c4ggA0e8.next(), zA1S2 ? "finishStore_with_exception:" : "finishStore:");
                                    }
                                } else {
                                    excA01 = null;
                                }
                                try {
                                    C35981gx.A01(c68623Br, c35981gx, excA01, false);
                                } catch (Exception e6) {
                                    C18960nH.A0J("RankingSyncHelper", "Exception logging status event", e6);
                                }
                                C3MN c3mn3 = (C3MN) c0m4.get();
                                boolean z3 = (c68623Br.A04 == null && c68623Br.A05 == null && excA01 == null) ? false : true;
                                C24750yX.A0G(fbUserSession4, 0);
                                C4GG c4ggA0e9 = C18N.A0e(singletonImmutableSet3);
                                while (c4ggA0e9.hasNext()) {
                                    C3MN.A00(c3mn3, (EnumC36231hP) c4ggA0e9.next(), z3 ? "finish_with_exception:" : "finish:");
                                }
                            }
                        });
                    }
                }
                AbstractC165617oR.A19(c34655Gd8.A0D, fbUserSession, 0);
                if (!C18N.A1X(C1CO.A08(), 36319944262106972L) || C18N.A1X(C273418w.A09(c34655Gd8.A0D), 36319944262172509L)) {
                    ImmutableMap immutableMapA0R = AbstractC93744aC.A0R(builderA15);
                    ImmutableMap immutableMapA0R2 = AbstractC93744aC.A0R(builderA152);
                    C34069G3e c34069G3e = (C34069G3e) C273418w.A0D(c34655Gd8.A0B);
                    Context context = c34655Gd8.A01;
                    FbUserSession fbUserSession4 = c34655Gd8.A02;
                    FOT fot2 = C34655Gd8.A0I;
                    C24750yX.A0G(context, 0);
                    AbstractC165637oT.A11(1, fbUserSession4, immutableListA0c, fot2);
                    listenableFutureA0f = C18N.A0f();
                    SettableFuture settableFutureA0f = C18N.A0f();
                    ECF.A1Q(c34069G3e.A00, 99320);
                    C271918d c271918dA0J = AbstractC22352AkD.A0J(context, 99322);
                    C271918d c271918dA0J2 = AbstractC22352AkD.A0J(context, 99321);
                    C272118f.A01(68201);
                    if (C18N.A1X(C1CO.A08(), 36319944262500192L)) {
                        c271918dA0J.get();
                        c35467Gso = new C35467Gso(fbUserSession4, context);
                    } else {
                        c271918dA0J2.get();
                        c35467Gso = new C35466Gsn(fbUserSession4, context);
                    }
                    C273418w.A0J(c34069G3e.A02, new C35951H8p(context, fot2, fbUserSession4, el0, c34069G3e, immutableListA0c, immutableMapA0R, immutableMapA0R2, settableFutureA0f, str), c35467Gso.BSh(C34069G3e.A04, immutableListA0c, C273418w.A0E(c34069G3e.A02), true));
                    C273418w.A0J(c34069G3e.A02, ED8.A00(immutableListA0c, listenableFutureA0f, 57), settableFutureA0f);
                    ej7 = new EJ7(enumC32514FNq, c34655Gd8, str2, 7);
                } else {
                    ImmutableMap immutableMapA0R3 = AbstractC93744aC.A0R(builderA15);
                    ImmutableMap immutableMapA0R4 = AbstractC93744aC.A0R(builderA152);
                    C34670GdO c34670GdO = (C34670GdO) C273418w.A0D(c34655Gd8.A0E);
                    Context context2 = c34655Gd8.A01;
                    FbUserSession fbUserSession5 = c34655Gd8.A02;
                    C24750yX.A0G(context2, 0);
                    C24750yX.A0H(fbUserSession5, 1, immutableListA0c);
                    AbstractC272018e.A05(99320);
                    C271918d c271918dA0J3 = AbstractC22352AkD.A0J(context2, 99322);
                    C271918d c271918dA0J4 = AbstractC22352AkD.A0J(context2, 99321);
                    C272118f.A01(68201);
                    if (C18N.A1X(C1CO.A08(), 36319944262500192L)) {
                        c271918dA0J4.get();
                        c35467Gso2 = new C35466Gsn(fbUserSession5, context2);
                    } else {
                        c271918dA0J3.get();
                        c35467Gso2 = new C35467Gso(fbUserSession5, context2);
                    }
                    listenableFutureA0f = c35467Gso2.BSh(C34670GdO.A01, immutableListA0c, C273418w.A0E(c34670GdO.A00), true);
                    ej7 = new C35938H8c(enumC32514FNq, el0, c34655Gd8, immutableMapA0R3, immutableMapA0R4, str, str2);
                }
                C273418w.A0J(c34655Gd8.A03, ej7, listenableFutureA0f);
                try {
                    builder.addAll((Iterable) c34655Gd8.A0F.get());
                } catch (InterruptedException e4) {
                    e = e4;
                    str4 = "SuggestedConnectionsSectionLoader InterruptedException";
                    C18960nH.A0J("SuggestedConnectionsSectionLoader", str4, e);
                    C32715Fa0 c32715Fa02 = this.A04;
                    C273418w.A0G(c32715Fa02.A02);
                    FbUserSession fbUserSession22 = this.A01;
                    if (C18N.A08(C1CO.A08(), 36594238053943388L) <= 0) {
                    }
                    FZz fZz2 = (FZz) C273418w.A0D(c32715Fa02.A03);
                    immutableList = this.A06;
                    immutableList2 = this.A07;
                    C34031G0y c34031G0y2 = this.A02;
                    C24750yX.A0G(c34031G0y2, 4);
                    C118305hR c118305hR2 = (C118305hR) C273418w.A0D(fZz2.A02);
                    C473126d c473126dA002 = ((C472926b) C273418w.A0D(fZz2.A01)).A00(C18M.A00(2177));
                    c473126dA002.A05 = C26W.A05;
                    c473126dA002.A07 = true;
                    c473126dA002.A09 = true;
                    c473126dA002.A01 = EnumC473326g.A03;
                    c473126dA002.A0I = true;
                    c473126dA002.A00 = iA08;
                    c473126dA002.A0A = true;
                    ImmutableList immutableListA002 = c118305hR2.A00(fbUserSession22, c473126dA002);
                    C24750yX.A0G(immutableListA002, 0);
                    if (!immutableListA002.isEmpty()) {
                    }
                    C24750yX.A0F(immutableListM410of);
                    C24750yX.A0G(immutableListM410of, 0);
                    if (immutableList != null) {
                    }
                    if (C18N.A1X(ECG.A0d(66956), 36317045160161278L)) {
                    }
                    FyN fyN2 = (FyN) C273418w.A0D(c34031G0y2.A01.A01);
                    FbUserSession fbUserSession32 = c34031G0y2.A00;
                    EnumC36231hP enumC36231hP2 = EnumC36231hP.A0L;
                    AnonymousClass649 anonymousClass6492 = (AnonymousClass649) AbstractC272018e.A05(49319);
                    C273418w.A0G(fyN2.A00);
                    C36171hI c36171hIA002 = AnonymousClass649.A00(fbUserSession32, AbstractC48232An.A00, anonymousClass6492, enumC36231hP2, null, immutableListM410of);
                    immutableList3 = c36171hIA002.A00;
                    C24750yX.A0B(immutableList3);
                    ImmutableList immutableList42 = c36171hIA002.A01;
                    C24750yX.A0B(immutableList42);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C32971FgN c32971FgN2 = (C32971FgN) C273418w.A0D(fZz2.A03);
                    FOT fot3 = FOT.A01;
                    C51b c51b32 = C51b.A07;
                    if (immutableList3.isEmpty()) {
                    }
                    C24750yX.A0C(immutableListBuild);
                    if (immutableList2 != null) {
                    }
                    return C1C4.A02(builder, immutableListBuild);
                } catch (ExecutionException e5) {
                    e = e5;
                    str4 = "SuggestedConnectionsSectionLoader ExecutionException";
                    C18960nH.A0J("SuggestedConnectionsSectionLoader", str4, e);
                    C32715Fa0 c32715Fa022 = this.A04;
                    C273418w.A0G(c32715Fa022.A02);
                    FbUserSession fbUserSession222 = this.A01;
                    if (C18N.A08(C1CO.A08(), 36594238053943388L) <= 0) {
                    }
                    FZz fZz22 = (FZz) C273418w.A0D(c32715Fa022.A03);
                    immutableList = this.A06;
                    immutableList2 = this.A07;
                    C34031G0y c34031G0y22 = this.A02;
                    C24750yX.A0G(c34031G0y22, 4);
                    C118305hR c118305hR22 = (C118305hR) C273418w.A0D(fZz22.A02);
                    C473126d c473126dA0022 = ((C472926b) C273418w.A0D(fZz22.A01)).A00(C18M.A00(2177));
                    c473126dA0022.A05 = C26W.A05;
                    c473126dA0022.A07 = true;
                    c473126dA0022.A09 = true;
                    c473126dA0022.A01 = EnumC473326g.A03;
                    c473126dA0022.A0I = true;
                    c473126dA0022.A00 = iA08;
                    c473126dA0022.A0A = true;
                    ImmutableList immutableListA0022 = c118305hR22.A00(fbUserSession222, c473126dA0022);
                    C24750yX.A0G(immutableListA0022, 0);
                    if (!immutableListA0022.isEmpty()) {
                    }
                    C24750yX.A0F(immutableListM410of);
                    C24750yX.A0G(immutableListM410of, 0);
                    if (immutableList != null) {
                    }
                    if (C18N.A1X(ECG.A0d(66956), 36317045160161278L)) {
                    }
                    FyN fyN22 = (FyN) C273418w.A0D(c34031G0y22.A01.A01);
                    FbUserSession fbUserSession322 = c34031G0y22.A00;
                    EnumC36231hP enumC36231hP22 = EnumC36231hP.A0L;
                    AnonymousClass649 anonymousClass64922 = (AnonymousClass649) AbstractC272018e.A05(49319);
                    C273418w.A0G(fyN22.A00);
                    C36171hI c36171hIA0022 = AnonymousClass649.A00(fbUserSession322, AbstractC48232An.A00, anonymousClass64922, enumC36231hP22, null, immutableListM410of);
                    immutableList3 = c36171hIA0022.A00;
                    C24750yX.A0B(immutableList3);
                    ImmutableList immutableList422 = c36171hIA0022.A01;
                    C24750yX.A0B(immutableList422);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C32971FgN c32971FgN22 = (C32971FgN) C273418w.A0D(fZz22.A03);
                    FOT fot32 = FOT.A01;
                    C51b c51b322 = C51b.A07;
                    if (immutableList3.isEmpty()) {
                    }
                    C24750yX.A0C(immutableListBuild);
                    if (immutableList2 != null) {
                    }
                    return C1C4.A02(builder, immutableListBuild);
                }
            } else {
                enumC32514FNq = EnumC32514FNq.READ_FROM_CACHE;
                el0 = EL0.A0A;
            }
            String str9 = "";
            str = str9;
            str2 = str9;
            if (broadcastFlowRealTimeFetchParam != null) {
            }
            enumC32514FNq2 = enumC32514FNq;
            if (enumC32514FNq2 == EnumC32514FNq.FALLBACK_TO_CACHE) {
                Future futureSubmit22 = ECH.A18(c34655Gd8.A03).submit(new HGD(c34655Gd8, string, i));
                C24750yX.A0C(futureSubmit22);
                c61652qu = (C61652qu) futureSubmit22.get();
                if (c61652qu != null) {
                }
                if (c34655Gd8.A0H) {
                }
                AbstractC165617oR.A19(c34655Gd8.A0D, fbUserSession, 0);
                if (C18N.A1X(C1CO.A08(), 36319944262106972L)) {
                }
                ImmutableMap immutableMapA0R5 = AbstractC93744aC.A0R(builderA15);
                ImmutableMap immutableMapA0R22 = AbstractC93744aC.A0R(builderA152);
                C34069G3e c34069G3e2 = (C34069G3e) C273418w.A0D(c34655Gd8.A0B);
                Context context3 = c34655Gd8.A01;
                FbUserSession fbUserSession42 = c34655Gd8.A02;
                FOT fot22 = C34655Gd8.A0I;
                C24750yX.A0G(context3, 0);
                AbstractC165637oT.A11(1, fbUserSession42, immutableListA0c, fot22);
                listenableFutureA0f = C18N.A0f();
                SettableFuture settableFutureA0f2 = C18N.A0f();
                ECF.A1Q(c34069G3e2.A00, 99320);
                C271918d c271918dA0J5 = AbstractC22352AkD.A0J(context3, 99322);
                C271918d c271918dA0J22 = AbstractC22352AkD.A0J(context3, 99321);
                C272118f.A01(68201);
                if (C18N.A1X(C1CO.A08(), 36319944262500192L)) {
                }
                C273418w.A0J(c34069G3e2.A02, new C35951H8p(context3, fot22, fbUserSession42, el0, c34069G3e2, immutableListA0c, immutableMapA0R5, immutableMapA0R22, settableFutureA0f2, str), c35467Gso.BSh(C34069G3e.A04, immutableListA0c, C273418w.A0E(c34069G3e2.A02), true));
                C273418w.A0J(c34069G3e2.A02, ED8.A00(immutableListA0c, listenableFutureA0f, 57), settableFutureA0f2);
                ej7 = new EJ7(enumC32514FNq, c34655Gd8, str2, 7);
                C273418w.A0J(c34655Gd8.A03, ej7, listenableFutureA0f);
                builder.addAll((Iterable) c34655Gd8.A0F.get());
            }
        }
        C32715Fa0 c32715Fa0222 = this.A04;
        C273418w.A0G(c32715Fa0222.A02);
        FbUserSession fbUserSession2222 = this.A01;
        int iA08 = C18N.A08(C1CO.A08(), 36594238053943388L) <= 0 ? C18N.A08(C273418w.A09(c32715Fa0222.A02), 36594238053943388L) : 750;
        FZz fZz222 = (FZz) C273418w.A0D(c32715Fa0222.A03);
        immutableList = this.A06;
        immutableList2 = this.A07;
        C34031G0y c34031G0y222 = this.A02;
        C24750yX.A0G(c34031G0y222, 4);
        C118305hR c118305hR222 = (C118305hR) C273418w.A0D(fZz222.A02);
        C473126d c473126dA00222 = ((C472926b) C273418w.A0D(fZz222.A01)).A00(C18M.A00(2177));
        c473126dA00222.A05 = C26W.A05;
        c473126dA00222.A07 = true;
        c473126dA00222.A09 = true;
        c473126dA00222.A01 = EnumC473326g.A03;
        c473126dA00222.A0I = true;
        c473126dA00222.A00 = iA08;
        c473126dA00222.A0A = true;
        ImmutableList immutableListA00222 = c118305hR222.A00(fbUserSession2222, c473126dA00222);
        C24750yX.A0G(immutableListA00222, 0);
        immutableListM410of = !immutableListA00222.isEmpty() ? ImmutableList.m410of() : EEX.A00(immutableListA00222, C36240HKq.A00, 17);
        C24750yX.A0F(immutableListM410of);
        C24750yX.A0G(immutableListM410of, 0);
        if (immutableList != null && !immutableList.isEmpty()) {
            ImmutableList.Builder builder22 = ImmutableList.builder();
            c4ggA0e2 = C18N.A0e(immutableListM410of);
            while (c4ggA0e2.hasNext()) {
                User user = (User) C18N.A0o(c4ggA0e2);
                C4GG c4ggA0e6 = C18N.A0e(immutableList);
                while (true) {
                    if (!c4ggA0e6.hasNext()) {
                        builder22.add((Object) user);
                        break;
                    }
                    if (C24750yX.areEqual(user.A17, ((CallLinkParticipant) C18N.A0o(c4ggA0e6)).A00)) {
                        break;
                    }
                }
            }
            immutableListM410of = C1C4.A01(builder22);
        }
        if (C18N.A1X(ECG.A0d(66956), 36317045160161278L)) {
            immutableListM410of = EEX.A00(immutableListM410of, C36245HKv.A00, 28);
            C24750yX.A0C(immutableListM410of);
        }
        FyN fyN222 = (FyN) C273418w.A0D(c34031G0y222.A01.A01);
        FbUserSession fbUserSession3222 = c34031G0y222.A00;
        EnumC36231hP enumC36231hP222 = EnumC36231hP.A0L;
        AnonymousClass649 anonymousClass649222 = (AnonymousClass649) AbstractC272018e.A05(49319);
        C273418w.A0G(fyN222.A00);
        C36171hI c36171hIA00222 = AnonymousClass649.A00(fbUserSession3222, AbstractC48232An.A00, anonymousClass649222, enumC36231hP222, null, immutableListM410of);
        immutableList3 = c36171hIA00222.A00;
        C24750yX.A0B(immutableList3);
        ImmutableList immutableList4222 = c36171hIA00222.A01;
        C24750yX.A0B(immutableList4222);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C32971FgN c32971FgN222 = (C32971FgN) C273418w.A0D(fZz222.A03);
        FOT fot322 = FOT.A01;
        C51b c51b3222 = C51b.A07;
        if (immutableList3.isEmpty()) {
            ImmutableList.Builder builder6 = ImmutableList.builder();
            int size3 = immutableList3.size();
            for (int i3 = 0; i3 < size3; i3++) {
                User user2 = (User) immutableList3.get(i3);
                C24750yX.A0F(user2);
                ThreadKey threadKeyA02 = ECH.A0N(c32971FgN222.A02).A02(AbstractC22358AkJ.A0B(user2));
                if (threadKeyA02 == null) {
                    throw AnonymousClass001.A0O();
                }
                RankingLoggingItem rankingLoggingItem = (RankingLoggingItem) immutableList4222.get(i3);
                String str10 = rankingLoggingItem != null ? rankingLoggingItem.A03 : null;
                RankingLoggingItem rankingLoggingItem2 = (RankingLoggingItem) immutableList4222.get(i3);
                Float fValueOf = rankingLoggingItem2 != null ? Float.valueOf(rankingLoggingItem2.A00) : null;
                EL0 el02 = EL0.A11;
                GsP gsP = new GsP();
                gsP.A06 = user2;
                gsP.A02 = threadKeyA02;
                gsP.A01 = fot322;
                gsP.A07 = str10;
                gsP.A08 = null;
                gsP.A09 = "null_state_redesign_suggested";
                gsP.A00 = fValueOf == null ? 0.0f : fValueOf.floatValue();
                gsP.A05 = el02;
                gsP.A04 = c51b3222;
                gsP.A03 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder6.add((Object) gsP);
            }
            immutableListBuild = builder6.build();
        } else {
            immutableListBuild = ImmutableList.m410of();
        }
        C24750yX.A0C(immutableListBuild);
        if (immutableList2 != null && !immutableList2.isEmpty()) {
            ImmutableList.Builder builder32 = ImmutableList.builder();
            ImmutableList.Builder builder42 = ImmutableList.builder();
            c4ggA0e = C18N.A0e(immutableListBuild);
            while (c4ggA0e.hasNext()) {
                HPQ hpq = (HPQ) c4ggA0e.next();
                C4GG c4ggA0e7 = C18N.A0e(immutableList2);
                boolean z2 = false;
                while (c4ggA0e7.hasNext()) {
                    if (C24750yX.areEqual(hpq.getId(), c4ggA0e7.next())) {
                        builder42.add((Object) hpq);
                        z2 = true;
                    }
                }
                if (!z2) {
                    builder32.add((Object) hpq);
                }
            }
            ImmutableList.Builder builder52 = ImmutableList.builder();
            ECG.A1P(builder42, builder52);
            immutableListBuild = ECI.A0k(builder52, builder32.build());
        }
        return C1C4.A02(builder, immutableListBuild);
    }
}
