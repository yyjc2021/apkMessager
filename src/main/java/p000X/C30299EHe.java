package p000X;

import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;

/* renamed from: X.EHe */
/* loaded from: classes7.dex */
public final class C30299EHe {
    public final FbUserSession A00;
    public final HQY A01;

    public C30299EHe(FbUserSession fbUserSession, HQY hqy) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = hqy;
    }

    public LiveData A00(UserKey userKey) {
        C24750yX.A0G(userKey, 0);
        return this.A01.AU9(this.A00, userKey);
    }

    public ListenableFuture A01(UserKey userKey) {
        C34337GIt c34337GIt = C34337GIt.A05;
        C24750yX.A0G(c34337GIt, 1);
        return this.A01.ATs(this.A00, c34337GIt, userKey);
    }

    public void A02(U9U u9u, ThreadSummary threadSummary) {
        C34337GIt c34337GIt = C34337GIt.A05;
        ImmutableList.Builder builderA0j = ECG.A0j(c34337GIt, 1);
        Iterator<ThreadParticipant> it = C2P5.A04(threadSummary).iterator();
        while (it.hasNext()) {
            builderA0j.add((Object) AbstractC93734aB.A0j(it).A05.A0G);
        }
        ImmutableList immutableListBuild = builderA0j.build();
        C24750yX.A0F(immutableListBuild);
        C24750yX.A0G(immutableListBuild, 0);
        ListenableFuture listenableFutureATu = this.A01.ATu(this.A00, c34337GIt, immutableListBuild);
        C24750yX.A0G(listenableFutureATu, 0);
        AbstractC33075FjX.A00(C2BG.A00, u9u, listenableFutureATu);
    }

    @NeverInline
    public void A03(U9U u9u, UserKey userKey) {
        C24750yX.A0G(userKey, 0);
        C34337GIt c34337GIt = C34337GIt.A05;
        C24750yX.A0G(c34337GIt, 1);
        ListenableFuture listenableFutureATs = this.A01.ATs(this.A00, c34337GIt, userKey);
        C24750yX.A0G(listenableFutureATs, 0);
        AbstractC33075FjX.A00(C2BG.A00, u9u, listenableFutureATs);
    }
}
