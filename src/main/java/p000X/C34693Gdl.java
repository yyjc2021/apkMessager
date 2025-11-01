package p000X;

import com.facebook.messaging.analytics.search.perf.events.common.SearchResultClick;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.Gdl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34693Gdl implements C4G2 {
    public final /* synthetic */ ThreadSummary A00;
    public final /* synthetic */ FZs A01;
    public final /* synthetic */ Integer A02;
    public final /* synthetic */ String A03;

    public C34693Gdl(ThreadSummary threadSummary, FZs fZs, Integer num, String str) {
        this.A01 = fZs;
        this.A00 = threadSummary;
        this.A02 = num;
        this.A03 = str;
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CD3(ListenableFuture listenableFuture, Object obj) {
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
        GLF glf;
        MessageSearchMessageModel messageSearchMessageModel;
        C32711FZq c32711FZq = (C32711FZq) obj2;
        if (c32711FZq != null) {
            FZs fZs = this.A01;
            ThreadSummary threadSummary = this.A00;
            Integer num = this.A02;
            String str = this.A03;
            ImmutableList immutableList = c32711FZq.A01;
            if (immutableList.size() != 1 || (glf = fZs.A03) == null || (messageSearchMessageModel = (MessageSearchMessageModel) AbstractC12100Xa.A0a(immutableList, 0)) == null) {
                return;
            }
            C272118f.A01(67808);
            ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
            Integer num2 = C0RG.A0C;
            String str2 = messageSearchMessageModel.A09;
            C144996pk.A00(new SearchResultClick(threadKeyA0b, true, Boolean.valueOf(threadSummary.A2L), num2, num, str2, ((C126125wc) C273418w.A0D(fZs.A01)).A00.A0R()));
            glf.A01(threadSummary, messageSearchMessageModel.A03, messageSearchMessageModel.A05, str, str2, true);
        }
    }
}
