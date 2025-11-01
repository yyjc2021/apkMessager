package p000X;

import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GmC implements InterfaceC36295HMw {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ C273418w A03;
    public final /* synthetic */ Gr7 A04;
    public final /* synthetic */ FN5 A05;
    public final /* synthetic */ InterfaceC36423HSd A06;
    public final /* synthetic */ C30246EEu A07;
    public final /* synthetic */ EFB A08;
    public final /* synthetic */ ImmutableList A09;
    public final /* synthetic */ String A0A;

    public GmC(C273418w c273418w, Gr7 gr7, FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, EFB efb, ImmutableList immutableList, String str, int i, int i2, int i3) {
        this.A04 = gr7;
        this.A0A = str;
        this.A07 = c30246EEu;
        this.A01 = i;
        this.A06 = interfaceC36423HSd;
        this.A00 = i2;
        this.A02 = i3;
        this.A05 = fn5;
        this.A09 = immutableList;
        this.A08 = efb;
        this.A03 = c273418w;
    }

    @Override // p000X.InterfaceC36295HMw
    public void CZh(ThreadKey threadKey) {
        Gr7 gr7 = this.A04;
        C5TV c5tv = gr7.A06;
        String str = this.A0A;
        C30246EEu c30246EEu = this.A07;
        ThreadSummary threadSummary = (ThreadSummary) c30246EEu.A08(C30248EEx.A00);
        C51b c51b = c30246EEu.A08;
        int i = this.A01;
        DataSourceIdentifier dataSourceIdentifier = c30246EEu.A07;
        InterfaceC36423HSd interfaceC36423HSd = this.A06;
        int i2 = this.A00;
        int i3 = this.A02;
        String str2 = gr7.A0C;
        FN5 fn5 = this.A05;
        EEe.A00(fn5);
        RankingLoggingItem rankingLoggingItem = c30246EEu.A03;
        AbstractC272018e.A05(66955);
        if (C18N.A1X(C1CO.A0A(gr7.A02), 36313403027102869L)) {
            c30246EEu.A08((EFH) AbstractC272018e.A05(98555));
        }
        c5tv.A0B(rankingLoggingItem, threadKey, threadSummary, dataSourceIdentifier, c51b, null, interfaceC36423HSd, AbstractC33294FnA.A00(fn5), null, this.A09, (Boolean) c30246EEu.A08(this.A08), null, null, str, str2, null, null, null, null, i, i2, i3, 0, false, AnonymousClass001.A1S(c30246EEu.A08((EFC) C273418w.A0D(this.A03))));
    }
}
