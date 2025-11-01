package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.snippet.model.MessageRequestsSnippet;
import com.google.common.base.Function;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.concurrent.ExecutorService;

/* renamed from: X.5sr */
/* loaded from: classes4.dex */
public final class C124105sr implements C4H3 {
    public Context A00;
    public FbUserSession A01;
    public C4EB A02;
    public C475727j A03;
    public C0M4 A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C1ZI A0A;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.5sr) */
    public static final synchronized ListenableFuture A00(C124105sr c124105sr) {
        ListenableFuture listenableFutureA07;
        synchronized (c124105sr) {
            if (((AnonymousClass497) C273418w.A0D(c124105sr.A07)).Aa9() != C0RG.A00) {
                listenableFutureA07 = C1E6.A06();
            } else {
                C475727j c475727j = c124105sr.A03;
                ListenableFuture listenableFuture = c475727j != null ? c475727j.A01 : null;
                if (listenableFuture != null) {
                    listenableFutureA07 = C1E6.A07(listenableFuture);
                } else {
                    Context contextA00 = FbInjector.A00();
                    ListenableFuture listenableFutureSubmit = MoreExecutors.listeningDecorator((ExecutorService) C273418w.A0D(c124105sr.A05)).submit(new CallableC187768sW(c124105sr, 5));
                    C187888sk c187888sk = new C187888sk(new ED7(45, contextA00, c124105sr), 2);
                    C1E5 c1e5 = C1E5.A01;
                    C2AC c2acA00 = C2AA.A00(c187888sk, listenableFutureSubmit, c1e5);
                    C188778v3 c188778v3 = new C188778v3(c124105sr, 4);
                    c124105sr.A03 = new C475727j(c188778v3, c2acA00);
                    c124105sr.A0A.Bes("Badging - MessageRequestsSnippetFetcher - updatingMRSnippetFromServer");
                    C1E6.A0E(c188778v3, c2acA00, c1e5);
                    listenableFutureA07 = C1E6.A07(c2acA00);
                }
            }
        }
        return listenableFutureA07;
    }

    public synchronized C2AH A01() {
        ListenableFuture listenableFutureA00;
        C2AH c2ahA02;
        C159907eZ c159907eZ = new Function() { // from class: X.7eZ
            @Override // com.google.common.base.Function
            public /* bridge */ /* synthetic */ Object apply(Object obj) {
                MessageRequestsSnippet messageRequestsSnippet = (MessageRequestsSnippet) obj;
                if (messageRequestsSnippet != null) {
                    return Integer.valueOf(messageRequestsSnippet.A03);
                }
                return null;
            }
        };
        C475727j c475727j = this.A03;
        if (c475727j == null || (listenableFutureA00 = c475727j.A01) == null) {
            listenableFutureA00 = A00(this);
        }
        c2ahA02 = C2AA.A02(c159907eZ, listenableFutureA00, (ExecutorService) C273418w.A0D(this.A05));
        C24750yX.A0F(c2ahA02);
        return c2ahA02;
    }

    public synchronized void A02() {
        C475727j c475727j = this.A03;
        if (c475727j != null) {
            c475727j.A00(false);
        }
        this.A03 = null;
    }

    @Override // p000X.C4H3
    public void AG0() {
        this.A02.DGl();
    }
}
