package p000X;

import android.content.Context;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GmD implements InterfaceC36295HMw {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ Context A04;
    public final /* synthetic */ C273418w A05;
    public final /* synthetic */ ThreadSummary A06;
    public final /* synthetic */ C30229EEa A07;
    public final /* synthetic */ FN5 A08;
    public final /* synthetic */ InterfaceC36423HSd A09;
    public final /* synthetic */ C30246EEu A0A;
    public final /* synthetic */ EFB A0B;
    public final /* synthetic */ C1CQ A0C;
    public final /* synthetic */ ImmutableList A0D;
    public final /* synthetic */ Long A0E;
    public final /* synthetic */ String A0F;
    public final /* synthetic */ String A0G;
    public final /* synthetic */ boolean A0H;

    public GmD(Context context, C273418w c273418w, ThreadSummary threadSummary, C30229EEa c30229EEa, FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, EFB efb, C1CQ c1cq, ImmutableList immutableList, Long l, String str, String str2, int i, int i2, int i3, int i4, boolean z) {
        this.A0A = c30246EEu;
        this.A06 = threadSummary;
        this.A07 = c30229EEa;
        this.A04 = context;
        this.A0G = str;
        this.A0E = l;
        this.A02 = i;
        this.A09 = interfaceC36423HSd;
        this.A01 = i2;
        this.A03 = i3;
        this.A08 = fn5;
        this.A0D = immutableList;
        this.A0B = efb;
        this.A0H = z;
        this.A00 = i4;
        this.A0C = c1cq;
        this.A0F = str2;
        this.A05 = c273418w;
    }

    @Override // p000X.InterfaceC36295HMw
    public void CZh(ThreadKey threadKey) {
        C51b c51b;
        C30246EEu c30246EEu = this.A0A;
        C51b c51b2 = c30246EEu.A08;
        ThreadSummary threadSummary = this.A06;
        if (threadSummary != null && c51b2 == (c51b = C51b.A0F)) {
            c51b2 = C2TH.A08(threadSummary) ? C51b.A0W : C2TH.A06(threadSummary) ? C51b.A0G : C2TH.A09(threadSummary) ? C51b.A0c : c51b;
        }
        C30229EEa c30229EEa = this.A07;
        C5TV c5tv = c30229EEa.A0A;
        if (c5tv == null) {
            throw AnonymousClass001.A0O();
        }
        String str = this.A0G;
        Long l = this.A0E;
        int i = this.A02;
        DataSourceIdentifier dataSourceIdentifier = c30246EEu.A07;
        InterfaceC36423HSd interfaceC36423HSd = this.A09;
        int i2 = this.A01;
        Integer num = c30229EEa.A0e;
        int iIntValue = num != null ? num.intValue() : this.A03;
        String str2 = c30229EEa.A0f;
        FN5 fn5 = this.A08;
        EEe.A00(fn5);
        RankingLoggingItem rankingLoggingItem = c30246EEu.A03;
        C30229EEa.A0O(c30229EEa, c30246EEu);
        c5tv.A0B(rankingLoggingItem, threadKey, threadSummary, dataSourceIdentifier, c51b2, fn5, interfaceC36423HSd, AbstractC33294FnA.A00(fn5), this.A0C, this.A0D, (Boolean) c30246EEu.A08(this.A0B), null, l, str, str2, null, this.A0F, null, c30229EEa.A1b(), i, i2, iIntValue, this.A00, this.A0H, AnonymousClass001.A1S(c30246EEu.A08((EFC) C273418w.A0D(this.A05))));
    }
}
