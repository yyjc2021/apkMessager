package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.ttrc.surface.search.event.OnSearchItemClicked;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes7.dex */
public final class Gr7 implements HRI {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C5TV A06;
    public InterfaceC36377HQc A07;
    public Go3 A08;
    public G8T A09;
    public C33882FxX A0A;
    public C33320Fna A0B;
    public String A0C;

    private final void A00(ThreadSummary threadSummary, FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, ImmutableList immutableList, int i, int i2, int i3, int i4, int i5) {
        ImmutableList immutableListA03 = C30599EVn.A03(this.A0A.A00);
        C273418w c273418wA00 = C273318u.A00(98615);
        if (immutableListA03 != null) {
            this.A06.A0E(null, immutableListA03, null, this.A0C);
        }
        String strA06 = C30246EEu.A06(c30246EEu);
        if (strA06 != null) {
            AbstractC272018e.A05(98616);
            FbUserSession fbUserSession = this.A02;
            Context context = this.A00;
            EFB efb = new EFB(fbUserSession, context);
            ListenableFuture listenableFuture = (ListenableFuture) c30246EEu.A08(new C35409GrZ(fbUserSession, context));
            if (listenableFuture == null) {
                C18960nH.A0G("SearchListItemClickCallbacksFactory", "Unexpected threadKeyFuture is null");
            } else {
                GmC gmC = new GmC(c273418wA00, this, fn5, interfaceC36423HSd, c30246EEu, efb, immutableList, strA06, i2, i3, i4);
                listenableFuture.addListener(new RunnableC36047HCp(gmC, listenableFuture), ECI.A18());
            }
        }
        if (threadSummary != null) {
            ((C461721e) C272118f.A01(98532)).A00(threadSummary, 3);
            Context context2 = this.A00;
            FbUserSession fbUserSession2 = this.A02;
            if (AbstractC134076Rg.A00(context2, fbUserSession2, threadSummary)) {
                ((C35509GtY) AbstractC272018e.A05(98533)).A01(context2, this.A01, fbUserSession2, threadSummary, 3);
                return;
            }
            return;
        }
        ListenableFuture listenableFuture2 = (ListenableFuture) c30246EEu.A08(new C35409GrZ(this.A02, this.A00));
        if (listenableFuture2 == null) {
            C18960nH.A0G("SearchListItemClickCallbacksFactory", "Unexpected threadKeyFuture is null");
            return;
        }
        Gm8 gm8 = new Gm8(new OnSearchItemClicked(), this, c30246EEu, i, i5);
        listenableFuture2.addListener(new RunnableC36047HCp(gm8, listenableFuture2), ECI.A18());
    }

    @Override // p000X.HRI
    public void Boo(InterfaceC36423HSd interfaceC36423HSd, String str, String str2, int i, int i2, int i3, boolean z) {
    }

    @Override // p000X.HRI
    public void Boq(String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, List list2, int i, boolean z, boolean z2) {
    }

    @Override // p000X.HRI
    public void Bor(int i, int i2, String str, String str2, boolean z) {
    }

    @Override // p000X.HRI
    public void Bos(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, List list2, int i, int i2) {
    }

    @Override // p000X.HRI
    public void Bot() {
    }

    @Override // p000X.HRI
    public void C79(FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, int i, int i2, int i3) {
    }

    @Override // p000X.HRI
    public void C86() {
        InterfaceC36377HQc interfaceC36377HQc = this.A07;
        if (interfaceC36377HQc != null) {
            interfaceC36377HQc.Cfk(this.A0C);
        }
    }

    @Override // p000X.HRI
    public void CFE(FN5 fn5) {
        C24750yX.A0G(fn5, 0);
        C5TV c5tv = this.A06;
        Long l = c5tv.A0G.A02;
        ImmutableList immutableListA03 = C30599EVn.A03(this.A0A.A00);
        EEe.A00(FN5.A0e);
        if (immutableListA03 != null) {
            c5tv.A0E(null, immutableListA03, null, this.A0C);
        }
        c5tv.A08(-1);
        C273418w.A0G(this.A03);
        FbUserSession fbUserSession = this.A02;
        Context context = this.A00;
        String str = this.A0C;
        String strValueOf = String.valueOf(l);
        C18O.A1K(fbUserSession, 0, context);
        AbstractC33332Fnn.A00(context, null, null, str, "universal_search", null, strValueOf);
    }

    @Override // p000X.HRI
    public void CSB(FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, Integer num, Integer num2, String str) {
        InterfaceC36377HQc interfaceC36377HQc;
        String str2;
        FN5 fn52;
        boolean zA0V = C24750yX.A0V(num, interfaceC36423HSd);
        int iA0A = AbstractC165627oS.A0A(fn5, str, 2);
        int iIntValue = num2 != null ? num2.intValue() : -1;
        int iIntValue2 = num.intValue();
        if (iIntValue2 == 0) {
            C5TV c5tv = this.A06;
            EEe.A00(fn5);
            c5tv.A08(iIntValue);
            C273418w.A0G(this.A03);
            Context context = this.A00;
            String str3 = this.A0C;
            String strValueOf = String.valueOf(c5tv.A0G.A02);
            C24750yX.A0G(context, 0);
            AbstractC93754aD.A13(context);
            AbstractC33332Fnn.A00(context, null, null, str3, "integrated_message_search_server", "see_all", strValueOf);
            return;
        }
        if (iIntValue2 == zA0V) {
            ImmutableList immutableListA03 = C30599EVn.A03(this.A0A.A00);
            if (immutableListA03 != null) {
                this.A06.A0E(null, immutableListA03, null, this.A0C);
            }
            interfaceC36377HQc = this.A07;
            if (interfaceC36377HQc == null) {
                return;
            }
            str2 = this.A0C;
            fn52 = FN5.A0A;
        } else if (iIntValue2 == 2) {
            interfaceC36377HQc = this.A07;
            if (interfaceC36377HQc == null) {
                return;
            }
            str2 = this.A0C;
            fn52 = FN5.A06;
        } else {
            if (iIntValue2 != iA0A) {
                return;
            }
            ImmutableList immutableListA032 = C30599EVn.A03(this.A0A.A00);
            if (immutableListA032 != null) {
                this.A06.A0E(null, immutableListA032, null, this.A0C);
            }
            interfaceC36377HQc = this.A07;
            if (interfaceC36377HQc == null) {
                return;
            }
            str2 = this.A0C;
            fn52 = FN5.A0T;
        }
        interfaceC36377HQc.Cg0(fn52, Integer.valueOf(iIntValue), str2, str);
    }

    @Override // p000X.HRI
    public void CSJ(FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, int i, int i2, int i3, int i4, int i5) {
        ImmutableList immutableListM410of;
        Gr7 gr7;
        ThreadSummary threadSummary;
        boolean zA1a = AbstractC22361AkM.A1a(c30246EEu, interfaceC36423HSd, fn5);
        C34181GBe c34181GBe = (C34181GBe) c30246EEu.A08(new C35408GrY(C273318u.A00(99294), this, zA1a ? 1 : 0));
        if (c34181GBe != null) {
            C34032G0z c34032G0z = (C34032G0z) AbstractC272018e.A05(98544);
            String strAxF = interfaceC36423HSd.AxF();
            C18N.A14(c34032G0z.A00).execute(new RunnableC36091HEh(this.A02, c34032G0z, c34181GBe, strAxF));
        }
        User user = c30246EEu.A0C;
        if (user != null) {
            immutableListM410of = ImmutableList.m411of((Object) user);
        } else {
            ThreadSummary threadSummary2 = c30246EEu.A04;
            if (threadSummary2 != null) {
                immutableListM410of = C1072752b.A01((C1072752b) C273418w.A0D(this.A04), threadSummary2, zA1a);
                C24750yX.A0C(immutableListM410of);
                gr7 = this;
                threadSummary = threadSummary2;
                gr7.A00(threadSummary, fn5, interfaceC36423HSd, c30246EEu, immutableListM410of, i, i2, i3, i4, i5);
            }
            if (c30246EEu.A02 == null) {
                MessageSearchThreadModel messageSearchThreadModel = c30246EEu.A0A;
                if (messageSearchThreadModel != null) {
                    String strA06 = C30246EEu.A06(c30246EEu);
                    ThreadSummary threadSummary3 = messageSearchThreadModel.A02;
                    if (threadSummary3 != null) {
                        EEe.A00(fn5);
                        C5TV c5tv = this.A06;
                        String str = this.A0C;
                        C51b c51b = messageSearchThreadModel.A03;
                        boolean zA04 = ((C1072752b) C273418w.A0D(this.A04)).A04(threadSummary3);
                        ImmutableList immutableList = threadSummary3.A1B;
                        C24750yX.A0C(immutableList);
                        ImmutableList.Builder builder = ImmutableList.builder();
                        C4GG c4ggA0e = C18N.A0e(immutableList);
                        while (c4ggA0e.hasNext()) {
                            String strA11 = ECI.A11(c4ggA0e);
                            if (strA11 != null) {
                                builder.add((Object) strA11);
                            }
                        }
                        ImmutableList immutableListA01 = C1C4.A01(builder);
                        C113275Td c113275Td = c5tv.A0G;
                        if (c113275Td.A02 != null) {
                            c5tv.A0A(EEZ.A08, null, null, c51b, fn5, interfaceC36423HSd, immutableListA01, str, strA06, i2, -1, i4, zA04);
                        }
                        C273418w.A0G(this.A03);
                        Context context = this.A00;
                        String str2 = this.A0C;
                        String strValueOf = String.valueOf(c113275Td.A02);
                        C24750yX.A0G(context, 0);
                        AbstractC93754aD.A13(context);
                        AbstractC33330Fnl.A00(context, threadSummary3, str2, "integrated_message_search_server", "message_multiple", strValueOf);
                        return;
                    }
                    return;
                }
                MessageSearchMessageModel messageSearchMessageModel = c30246EEu.A09;
                if (messageSearchMessageModel == null) {
                    if (c30246EEu.A00 == null && c30246EEu.A0B == null && c30246EEu.A05 == null && c30246EEu.A06 == null) {
                        throw ECG.A0l();
                    }
                    return;
                }
                String strA062 = C30246EEu.A06(c30246EEu);
                ThreadSummary threadSummary4 = messageSearchMessageModel.A01;
                if (threadSummary4 != null) {
                    EEe.A00(fn5);
                    C5TV c5tv2 = this.A06;
                    DataSourceIdentifier dataSourceIdentifier = c30246EEu.A07;
                    RankingLoggingItem rankingLoggingItem = c30246EEu.A03;
                    String str3 = this.A0C;
                    C51b c51b2 = messageSearchMessageModel.A02;
                    String str4 = messageSearchMessageModel.A09;
                    boolean zA042 = ((C1072752b) C273418w.A0D(this.A04)).A04(threadSummary4);
                    ImmutableList immutableList2 = threadSummary4.A1B;
                    C24750yX.A0C(immutableList2);
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    C4GG c4ggA0e2 = C18N.A0e(immutableList2);
                    while (c4ggA0e2.hasNext()) {
                        String strA112 = ECI.A11(c4ggA0e2);
                        if (strA112 != null) {
                            builder2.add((Object) strA112);
                        }
                    }
                    ImmutableList immutableListA012 = C1C4.A01(builder2);
                    if (c5tv2.A0G.A02 != null) {
                        c5tv2.A0A(EEZ.A08, rankingLoggingItem, dataSourceIdentifier, c51b2, fn5, interfaceC36423HSd, immutableListA012, str3, strA062, i2, -1, i4, zA042);
                    }
                    G8T g8t = this.A09;
                    if (g8t == null) {
                        throw AnonymousClass001.A0O();
                    }
                    ImmutableList immutableListA0c = C18N.A0c();
                    ImmutableList immutableList3 = messageSearchMessageModel.A03;
                    if (immutableList3 != null && !immutableList3.isEmpty()) {
                        ImmutableList.Builder builder3 = ImmutableList.builder();
                        C4GG c4ggA0e3 = C18N.A0e(immutableList3);
                        while (c4ggA0e3.hasNext()) {
                            ECJ.A1C(builder3, c4ggA0e3);
                        }
                        immutableListA0c = builder3.build();
                    }
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    g8t.A00(AbstractC22352AkD.A0b(threadSummary4), threadSummary4, new MessageDeepLinkInfo(immutableListA0c, null, str4, "", ECJ.A0m(immutableListA0c, "highlightRanges", hashSetA0x, hashSetA0x), 1L, -1L, false), EnumC28021Bz.A1V);
                    return;
                }
                return;
            }
            immutableListM410of = ImmutableList.m410of();
        }
        C24750yX.A0C(immutableListM410of);
        threadSummary = null;
        gr7 = this;
        gr7.A00(threadSummary, fn5, interfaceC36423HSd, c30246EEu, immutableListM410of, i, i2, i3, i4, i5);
    }

    @Override // p000X.HRI
    public void CSK(View view, FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, int i, int i2, int i3) {
    }

    @Override // p000X.HRI
    public void CSb() {
    }

    @Override // p000X.HRI
    public void CXG(FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, int i, int i2, int i3, long j) {
    }

    @Override // p000X.HRI
    public void D3n(String str) {
        C24750yX.A0G(str, 0);
        this.A0C = str;
    }

    @Override // p000X.HRI
    public void DAd() {
    }
}
