package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.snippet.model.MessageRequestsSnippet;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Function;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* renamed from: X.5sq */
/* loaded from: classes4.dex */
public final class C124095sq extends C4C0 {
    public FbUserSession A00;
    public C4EB A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;

    public static final void A00(FbUserSession fbUserSession, C124095sq c124095sq) {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) C28231Dh.A01(contextA00, 65619)));
        c1Dq.A05(new C30203ECw(fbUserSession, c124095sq, 8), "com.facebook.orca.ACTION_FOLDER_COUNTS_UPDATED");
        C28301Dr c28301DrA02 = c1Dq.A02();
        c124095sq.A01 = c28301DrA02;
        c28301DrA02.Cm1();
        A01(fbUserSession, c124095sq);
    }

    public static final void A01(FbUserSession fbUserSession, final C124095sq c124095sq) {
        ListenableFuture listenableFutureA00;
        ListenableFuture listenableFutureA002;
        ListenableFuture listenableFutureA003;
        final boolean zA0F = ((C30341Nf) ((C1068550a) c124095sq.A03.A00.get()).A00.A00.get()).A0F(fbUserSession);
        C124105sr c124105sr = (C124105sr) AbstractC29061Hl.A06(fbUserSession, 100380);
        c124095sq.A03.A00.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313995732525060L)) {
            listenableFutureA002 = c124105sr.A01();
        } else {
            c124095sq.A03.A00.get();
            boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322688746736935L);
            synchronized (c124105sr) {
                if (zAc4) {
                    C475727j c475727j = c124105sr.A03;
                    if (c475727j == null || (listenableFutureA00 = c475727j.A01) == null) {
                        listenableFutureA00 = C124105sr.A00(c124105sr);
                    }
                    listenableFutureA002 = C2AA.A00(new C187888sk(new C186658qP(2, c124105sr, zA0F), 2), listenableFutureA00, (ExecutorService) c124105sr.A05.A00.get());
                } else {
                    C191308zT c191308zT = new C191308zT(1, c124105sr, zA0F);
                    C475727j c475727j2 = c124105sr.A03;
                    if (c475727j2 == null || (listenableFutureA003 = c475727j2.A01) == null) {
                        listenableFutureA003 = C124105sr.A00(c124105sr);
                    }
                    listenableFutureA002 = C2AA.A02(c191308zT, listenableFutureA003, (ExecutorService) C273418w.A0D(c124105sr.A05));
                    C24750yX.A0F(listenableFutureA002);
                }
            }
        }
        C1E6.A0E(new C4LW() { // from class: X.65a
            @Override // p000X.C4LW
            public void onFailure(Throwable th) {
                this.A00.A05(new C42271tO(0, "RED_WITH_TEXT"));
            }

            @Override // p000X.C4LW
            public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                int iIntValue;
                Number number = (Number) obj;
                if (number != null) {
                    iIntValue = number.intValue();
                    C124095sq c124095sq2 = this.A00;
                    if (((C4C0) c124095sq2).A00.A00 != iIntValue && !zA0F) {
                        ((GC1) C273418w.A0D(c124095sq2.A05)).A01("pending_chats", iIntValue);
                    }
                } else {
                    iIntValue = 0;
                }
                this.A00.A05(new C42271tO(iIntValue, "RED_WITH_TEXT"));
            }
        }, listenableFutureA002, (Executor) c124095sq.A04.A00.get());
    }

    @Override // p000X.C4C0
    public void A06(final FbUserSession fbUserSession) {
        C2AH c2ahA02;
        ListenableFuture listenableFuture;
        C24750yX.A0G(fbUserSession, 0);
        if (((C34331dm) C273418w.A0D(this.A02)).A03(fbUserSession, 1)) {
            final C124105sr c124105sr = (C124105sr) C1C7.A05(fbUserSession, 100380);
            synchronized (c124105sr) {
                C124115ss c124115ss = new Function() { // from class: X.5ss
                    @Override // com.google.common.base.Function
                    public /* bridge */ /* synthetic */ Object apply(Object obj) {
                        return ((MessageRequestsSnippet) obj).A00;
                    }
                };
                C475727j c475727j = c124105sr.A03;
                if (c475727j == null || (listenableFuture = c475727j.A01) == null) {
                    c2ahA02 = C2AA.A02(c124115ss, C124105sr.A00(c124105sr), (ExecutorService) C273418w.A0D(c124105sr.A05));
                    C24750yX.A0F(c2ahA02);
                } else {
                    c2ahA02 = C2AA.A02(c124115ss, listenableFuture, (ExecutorService) C273418w.A0D(c124105sr.A05));
                }
            }
            C273418w.A0J(this.A04, new C4LW() { // from class: X.5st
                @Override // p000X.C4LW
                public void onFailure(Throwable th) {
                    C24750yX.A0G(th, 0);
                    C124095sq c124095sq = this;
                    AbstractC93754aD.A1H((C0NX) C273418w.A0D(c124095sq.A06), "message_requests_snippet_id_result", th, 817898008);
                    C124095sq.A00(fbUserSession, c124095sq);
                }

                @Override // p000X.C4LW
                public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                    FbUserSession fbUserSession2 = fbUserSession;
                    FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession2;
                    if (!fbUserSessionImpl.A04 && !C24750yX.areEqual(fbUserSessionImpl.A00, obj)) {
                        c124105sr.A02();
                    }
                    C124095sq.A00(fbUserSession2, this);
                }
            }, c2ahA02);
        }
    }

    @Override // p000X.C4C0
    public void A07(FbUserSession fbUserSession) {
        C4EB c4eb;
        C4EB c4eb2 = this.A01;
        if (c4eb2 == null || !c4eb2.BaV() || (c4eb = this.A01) == null) {
            return;
        }
        c4eb.DGl();
    }
}
