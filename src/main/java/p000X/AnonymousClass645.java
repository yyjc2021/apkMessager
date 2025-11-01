package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.quicklog.MarkerEditor;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.Executor;

/* renamed from: X.645 */
/* loaded from: classes4.dex */
public final class AnonymousClass645 implements HP2 {
    public C4G2 A00;
    public AnonymousClass644 A01;
    public U9Y A02;
    public final C1Ae A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C4KW A07;

    public AnonymousClass645(C1Ae c1Ae) {
        this.A03 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A07 = (C4KW) AbstractC272018e.A09(interfaceC76673fl, 65661);
        this.A06 = C273518x.A00(16398);
        this.A01 = AnonymousClass644.A02;
        this.A04 = C273518x.A00(16424);
        this.A05 = C273318u.A03(interfaceC76673fl, 82158);
    }

    @Override // p000X.HP2
    public void BeH() {
        throw AnonymousClass001.A0q("loadMore is not supported for MsysMontageListFetcher");
    }

    @Override // p000X.HP2
    public AnonymousClass644 DC7(final FbUserSession fbUserSession, U9Y u9y, EnumC476227t enumC476227t) {
        C24750yX.A0G(enumC476227t, 0);
        C24750yX.A0G(fbUserSession, 2);
        this.A02 = u9y;
        C4G2 c4g2 = this.A00;
        if (c4g2 == null) {
            InterfaceC76673fl interfaceC76673fl = this.A03.A00.A00;
            final C273418w c273418wA01 = AbstractC29061Hl.A01(interfaceC76673fl, fbUserSession, 100810);
            final C273418w c273418wA012 = AbstractC29061Hl.A01(interfaceC76673fl, fbUserSession, 83033);
            final C273418w c273418wA013 = AbstractC29061Hl.A01(interfaceC76673fl, fbUserSession, 100809);
            c4g2 = new C36821iQ() { // from class: X.646
                @Override // p000X.C36821iQ, p000X.C4G2
                public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
                    Throwable th = (Throwable) obj2;
                    C24750yX.A0G(th, 1);
                    AnonymousClass647 anonymousClass647 = (AnonymousClass647) c273418wA01.get();
                    String message = th.getMessage();
                    if (AnonymousClass647.A00(anonymousClass647).isMarkerOn(5505216)) {
                        if (message != null) {
                            AnonymousClass647.A00(anonymousClass647).markerAnnotate(5505216, "failure_reason", message);
                        }
                        AnonymousClass647.A00(anonymousClass647).markerEnd(5505216, (short) 3);
                        anonymousClass647.A00.set(false);
                    }
                    ((AnonymousClass643) c273418wA013.get()).A06(th.getMessage());
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:25:0x0092  */
                @Override // p000X.C36821iQ, p000X.C4G2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
                    Executor executor;
                    Runnable runnable;
                    String str;
                    ImmutableList immutableListA02;
                    ImmutableList.Builder builder;
                    C36171hI c36171hI = (C36171hI) obj2;
                    C24750yX.A0G(c36171hI, 1);
                    final AnonymousClass645 anonymousClass645 = this;
                    FbUserSession fbUserSession2 = fbUserSession;
                    ImmutableList immutableListA00 = ((C64E) anonymousClass645.A05.A00.get()).A00(fbUserSession2);
                    if (immutableListA00 != null && !immutableListA00.isEmpty()) {
                        Object objA0W = AbstractC12100Xa.A0W(immutableListA00);
                        if (objA0W == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        MontageCard montageCard = (MontageCard) objA0W;
                        MontageUser montageUser = montageCard.A08;
                        if (montageUser == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        MontageBucketPreview montageBucketPreviewA00 = C55052cz.A00(montageCard, montageUser.A02, ImmutableList.m410of(), 1, 0, false, true, false);
                        ImmutableList immutableList = c36171hI.A00;
                        if (!immutableList.isEmpty()) {
                            if (((MontageBucketPreview) immutableList.get(0)).A0D) {
                                ImmutableList.Builder builder2 = ImmutableList.builder();
                                builder = ImmutableList.builder();
                                int size = immutableList.size();
                                ImmutableList immutableList2 = c36171hI.A01;
                                if (size != immutableList2.size()) {
                                    throw AbstractC93744aC.A0V();
                                }
                                int size2 = immutableList.size();
                                for (int i = 0; i < size2; i++) {
                                    if (((MontageBucketPreview) immutableList.get(i)).A0D) {
                                        builder2.add((Object) montageBucketPreviewA00);
                                    } else {
                                        builder2.add(immutableList.get(i));
                                    }
                                    builder.add(immutableList2.get(i));
                                }
                                str = c36171hI.A02;
                                immutableListA02 = builder2.build();
                            } else {
                                str = c36171hI.A02;
                                ImmutableList.Builder builder3 = ImmutableList.builder();
                                builder3.add((Object) montageBucketPreviewA00);
                                immutableListA02 = C1C4.A02(builder3, immutableList);
                                builder = ImmutableList.builder();
                                builder.add((Object) new RankingLoggingItem(new C82453s5()));
                                builder.addAll(c36171hI.A01);
                            }
                            c36171hI = new C36171hI(immutableListA02, builder.build(), str);
                        }
                    }
                    ImmutableList immutableList3 = c36171hI.A00;
                    int size3 = immutableList3 == null ? 0 : immutableList3.size();
                    int i2 = 0;
                    if (immutableList3 != null) {
                        C4GG it = immutableList3.iterator();
                        C24750yX.A0C(it);
                        while (it.hasNext()) {
                            if (((MontageBucketPreview) it.next()).A0B) {
                                i2++;
                            }
                        }
                    }
                    AnonymousClass647 anonymousClass647 = (AnonymousClass647) c273418wA01.get();
                    if (AnonymousClass647.A00(anonymousClass647).isMarkerOn(5505216)) {
                        if (size3 <= 0) {
                            anonymousClass647.A02(AbstractC165597oP.A00(209));
                        } else {
                            MarkerEditor markerEditorWithMarker = AnonymousClass647.A00(anonymousClass647).withMarker(5505216);
                            markerEditorWithMarker.point("stories_loaded");
                            markerEditorWithMarker.annotate("card_count", size3);
                            markerEditorWithMarker.markerEditingCompleted();
                            anonymousClass647.A00.set(true);
                        }
                    }
                    ((AnonymousClass643) ((C64F) AbstractC29061Hl.A05(anonymousClass645.A03.A00.A00, fbUserSession2, 98561)).A00.A00.get()).A04(size3, i2);
                    if (C24750yX.areEqual(anonymousClass645.A01, AnonymousClass644.A02) || !C24750yX.areEqual(anonymousClass645.A01.A00, c36171hI)) {
                        anonymousClass645.A01 = new AnonymousClass644(c36171hI);
                        if (((C1CI) anonymousClass645.A04.A00.get()).A0A()) {
                            if (anonymousClass645.A02 != null) {
                                ((AnonymousClass648) c273418wA012.get()).A02.clear();
                                U9Y u9y2 = anonymousClass645.A02;
                                C24750yX.A0F(u9y2);
                                u9y2.CFm(anonymousClass645.A01);
                                return;
                            }
                            return;
                        }
                        executor = (Executor) anonymousClass645.A06.A00.get();
                        final C0M4 c0m4 = c273418wA012;
                        runnable = new Runnable() { // from class: X.64G
                            public static final String __redex_internal_original_name = "MsysMontageListFetcher$setupMontageListLoader$1$onNewResult$2";

                            @Override // java.lang.Runnable
                            public final void run() {
                                AnonymousClass645 anonymousClass6452 = anonymousClass645;
                                if (anonymousClass6452.A02 != null) {
                                    ((AnonymousClass648) c0m4.get()).A02.clear();
                                    U9Y u9y3 = anonymousClass6452.A02;
                                    if (u9y3 == null) {
                                        C24750yX.A0F(u9y3);
                                    }
                                    u9y3.CFm(anonymousClass6452.A01);
                                }
                            }
                        };
                    } else {
                        executor = (Executor) anonymousClass645.A06.A00.get();
                        runnable = new Runnable() { // from class: X.64H
                            public static final String __redex_internal_original_name = "MsysMontageListFetcher$setupMontageListLoader$1$onNewResult$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                AnonymousClass645 anonymousClass6452 = anonymousClass645;
                                U9Y u9y3 = anonymousClass6452.A02;
                                if (u9y3 != null) {
                                    u9y3.CFo(anonymousClass6452.A01);
                                }
                            }
                        };
                    }
                    executor.execute(runnable);
                }
            };
            this.A00 = c4g2;
        }
        C4KW c4kw = this.A07;
        c4kw.Cwp(c4g2);
        c4kw.DCN(new C476327u(fbUserSession, enumC476227t, false, false));
        return this.A01;
    }
}
