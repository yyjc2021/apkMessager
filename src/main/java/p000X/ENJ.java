package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.google.common.collect.SingletonImmutableSet;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class ENJ implements C4LW {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C112695Px A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ User A04;
    public final /* synthetic */ SettableFuture A05;

    public ENJ(FbUserSession fbUserSession, C273418w c273418w, C112695Px c112695Px, ThreadKey threadKey, User user, SettableFuture settableFuture) {
        this.A02 = c112695Px;
        this.A04 = user;
        this.A00 = fbUserSession;
        this.A05 = settableFuture;
        this.A03 = threadKey;
        this.A01 = c273418w;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        this.A05.set(this.A03);
        C18960nH.A0R("ThreadCutoverHelper", th, AnonymousClass001.A0Z(th, "Callback for MsysShimLookupService.resolveThreadType failed : ", AnonymousClass001.A0k()));
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C7JK c7jk = (C7JK) obj;
        C112695Px c112695Px = this.A02;
        if (!C112695Px.A02(c7jk)) {
            this.A05.set(this.A03);
            return;
        }
        SettableFuture settableFutureA08 = ((C5Q4) C273418w.A0D(this.A01)).A08(new SingletonImmutableSet(this.A04), null);
        SettableFuture settableFuture = this.A05;
        ThreadKey threadKey = this.A03;
        C02M.A05("ThreadCutoverHelper.getThreadKeyFromThreadSummaryCallback", -455726004);
        try {
            EGA ega = new EGA(5, c7jk, settableFuture, threadKey);
            C02M.A00(1891516075);
            C1E6.A0E(ega, settableFutureA08, C112695Px.A01(c112695Px));
        } catch (Throwable th) {
            C02M.A00(-2038444134);
            throw th;
        }
    }
}
