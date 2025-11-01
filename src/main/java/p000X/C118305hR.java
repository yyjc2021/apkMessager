package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5hR */
/* loaded from: classes4.dex */
public final class C118305hR {
    public final C273418w A00 = C273518x.A00(16397);
    public final C473726k A01 = (C473726k) C272118f.A01(16744);

    public final ImmutableList A00(FbUserSession fbUserSession, C473126d c473126d) {
        C24750yX.A0G(fbUserSession, 0);
        C473726k c473726k = this.A01;
        C24750yX.A0K(c473126d, "null cannot be cast to non-null type com.facebook.contacts.iterator.ContactCursorsQuery");
        C56432fa c56432faA02 = c473726k.A02(fbUserSession, c473126d);
        C02M.A05("ContactsFetch", -1360557509);
        try {
            ImmutableList.Builder builder = ImmutableList.builder();
            builder.addAll(c56432faA02);
            ImmutableList immutableListBuild = builder.build();
            C24750yX.A0F(immutableListBuild);
            C02M.A00(1063547811);
            return immutableListBuild;
        } catch (Throwable th) {
            C02M.A00(-2115247133);
            throw th;
        }
    }

    public final C2AH A01(FbUserSession fbUserSession, C473126d c473126d) {
        C2AH c2ahA03 = this.A01.A03(fbUserSession, c473126d);
        C02M.A05("ContactsFetch", 763200842);
        C2AH c2ahA02 = C2AA.A02(new C187318rZ((Function1) C120295li.A00, 7), c2ahA03, (Executor) this.A00.A00.get());
        C24750yX.A0C(c2ahA02);
        return c2ahA02;
    }

    @NeverInline
    public final ListenableFuture A02(FbUserSession fbUserSession, C473126d c473126d) {
        C24750yX.A0G(fbUserSession, 0);
        ListenableFuture listenableFutureSubmit = ((AnonymousClass469) C273418w.A0D(this.A00)).submit(new HGH(1, fbUserSession, c473126d, this));
        C24750yX.A0C(listenableFutureSubmit);
        return listenableFutureSubmit;
    }
}
