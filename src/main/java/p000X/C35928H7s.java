package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.secure.secrettypes.SecretString;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.H7s, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35928H7s implements InterfaceC878647k {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C123615rp A02;
    public final /* synthetic */ Message A03;
    public final /* synthetic */ ThreadSummary A04;

    public C35928H7s(Context context, FbUserSession fbUserSession, C123615rp c123615rp, Message message, ThreadSummary threadSummary) {
        this.A03 = message;
        this.A02 = c123615rp;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A04 = threadSummary;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
        SecretString secretString;
        String str;
        C35056Gjn c35056Gjn;
        Number number = (Number) obj;
        ParticipantInfo participantInfo = this.A03.A0L;
        if (participantInfo == null || (secretString = participantInfo.A0A) == null || (str = secretString.A00) == null) {
            C24750yX.A0K(null, "null cannot be cast to non-null type com.facebook.messaging.contextbanner.model.ContextItems");
            throw C0RU.createAndThrow();
        }
        GCo gCo = (GCo) C273418w.A0D(this.A02.A03);
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        ThreadSummary threadSummary = this.A04;
        int iIntValue = number != null ? number.intValue() : 0;
        G0C g0c = (G0C) gCo.A00.get();
        if (threadSummary.Aqk().A01()) {
            C35054Gjl c35054Gjl = new C35054Gjl();
            c35054Gjl.A00 = context;
            c35054Gjl.A01 = threadSummary;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c35056Gjn = c35054Gjl;
        } else {
            ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
            if (C5T5.A03(threadSummary)) {
                C34651Gd3 c34651Gd3 = (C34651Gd3) C273418w.A0D(g0c.A00);
                String strA0g = C18O.A0g(threadKeyA0b);
                ImmutableList immutableListA0c = C18N.A0c();
                C1I7 c1i7A0M = C18P.A0M();
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06("thread_id", strA0g);
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C30896Edl.class, null, "GroupContextQuery", null, "fbandroid", null, -1232541424, 0, 1159223622L, 1159223622L, false, true));
                SettableFuture settableFutureA0f = C18N.A0f();
                c1i7A0M.A01 = new HFT(fbUserSession, c84793wtA0F, c34651Gd3, threadSummary, immutableListA0c, settableFutureA0f, str, iIntValue);
                c1i7A0M.A03("GroupContextQuery");
                c1i7A0M.A03 = "GraphQL";
                ((C1IT) C273418w.A0D(c34651Gd3.A01)).A03(c1i7A0M.A01(), "None");
                return settableFutureA0f;
            }
            C273418w.A0G(g0c.A01);
            C35056Gjn c35056GjnA00 = C34238GEg.A00(threadSummary, ImmutableList.m410of(), ImmutableList.m410of(), str, iIntValue);
            C24750yX.A0K(c35056GjnA00, "null cannot be cast to non-null type com.facebook.messaging.contextbanner.model.ContextItems");
            c35056Gjn = c35056GjnA00;
        }
        return C1E6.A09(c35056Gjn);
    }
}
