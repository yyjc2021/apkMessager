package p000X;

import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.8kK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final /* synthetic */ class C183498kK {
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ AbstractMsysMessagesCollectionTranslator A01;
    public final /* synthetic */ C45G A02;
    public final /* synthetic */ C183488kJ A03;
    public final /* synthetic */ SettableFuture A04;

    public /* synthetic */ C183498kK(ThreadKey threadKey, AbstractMsysMessagesCollectionTranslator abstractMsysMessagesCollectionTranslator, C45G c45g, C183488kJ c183488kJ, SettableFuture settableFuture) {
        this.A02 = c45g;
        this.A03 = c183488kJ;
        this.A01 = abstractMsysMessagesCollectionTranslator;
        this.A00 = threadKey;
        this.A04 = settableFuture;
    }

    public final void A00(ImmutableMap immutableMap) {
        C45G c45g = this.A02;
        C183488kJ c183488kJ = this.A03;
        AbstractMsysMessagesCollectionTranslator abstractMsysMessagesCollectionTranslator = this.A01;
        ThreadKey threadKey = this.A00;
        SettableFuture settableFuture = this.A04;
        C112335Oa c112335Oa = c183488kJ.A05;
        C112385Of c112385Of = c183488kJ.A03;
        C2N5 c2n5A08 = c45g.A08(C5SN.A00(c183488kJ.A00, null, c183488kJ.A01, c183488kJ.A02, c112385Of, c112335Oa, null, null), immutableMap);
        Number number = c183488kJ.A07;
        int iIntValue = number == null ? 0 : number.intValue();
        Number number2 = c183488kJ.A06;
        int iIntValue2 = number2 == null ? 0 : number2.intValue();
        ThreadSummary threadSummary = c2n5A08.A00;
        MessagesCollection messagesCollectionA05 = abstractMsysMessagesCollectionTranslator.A05(threadSummary.A0U, threadKey, c112385Of, null, threadSummary.A13, Boolean.valueOf(threadSummary.A2W), c2n5A08.A02, iIntValue, iIntValue2);
        FetchThreadResult fetchThreadResult = FetchThreadResult.A0C;
        C113095Sc c113095Sc = new C113095Sc();
        c113095Sc.A04 = threadSummary;
        c113095Sc.A01 = DataFetchDisposition.A0F;
        c113095Sc.A06 = c2n5A08.A01;
        if (messagesCollectionA05 != null) {
            c113095Sc.A02 = messagesCollectionA05;
        }
        settableFuture.set(c113095Sc.A00());
    }
}
