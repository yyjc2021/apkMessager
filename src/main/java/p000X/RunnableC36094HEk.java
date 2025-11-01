package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.LinkedHashSet;

/* renamed from: X.HEk */
/* loaded from: classes7.dex */
public final class RunnableC36094HEk implements Runnable {
    public static final String __redex_internal_original_name = "HoistedThreadsLoader$loadGroups$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C34661GdF A02;
    public final /* synthetic */ ListenableFuture A03;

    public RunnableC36094HEk(Context context, FbUserSession fbUserSession, C34661GdF c34661GdF, ListenableFuture listenableFuture) {
        this.A00 = context;
        this.A02 = c34661GdF;
        this.A03 = listenableFuture;
        this.A01 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC36318HNt c35467Gso;
        try {
            LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
            Context context = this.A00;
            C32971FgN c32971FgN = (C32971FgN) C273318u.A05(context, 99303);
            C34661GdF c34661GdF = this.A02;
            CallerContext callerContext = C34661GdF.A04;
            ECF.A1Q(c34661GdF.A00, 99320);
            ListenableFuture listenableFuture = this.A03;
            C4GG c4ggA0e = C18N.A0e((ImmutableList) listenableFuture.get());
            while (c4ggA0e.hasNext()) {
                ThreadKey threadKeyA0m = ECF.A0m(c4ggA0e);
                if (threadKeyA0m.A1L()) {
                    linkedHashSetA1B.add(AbstractC22353AkE.A0x(threadKeyA0m));
                } else {
                    linkedHashSetA1B.add(AbstractC93734aB.A15(threadKeyA0m));
                }
            }
            FbUserSession fbUserSession = this.A01;
            C271918d c271918dA0J = AbstractC22352AkD.A0J(context, 99322);
            C271918d c271918dA0J2 = AbstractC22352AkD.A0J(context, 99321);
            C272118f.A01(68201);
            if (C18N.A1X(C1CO.A08(), 36319944262500192L)) {
                c271918dA0J2.get();
                c35467Gso = new C35466Gsn(fbUserSession, context);
            } else {
                c271918dA0J.get();
                c35467Gso = new C35467Gso(fbUserSession, context);
            }
            C1E6.A0E(ED8.A00(c34661GdF, c32971FgN, 59), c35467Gso.BSh(C34661GdF.A04, (ImmutableList) ECF.A1D(listenableFuture), ECH.A0p(c34661GdF.A01), false), ECH.A0p(c34661GdF.A01));
        } catch (Exception e) {
            C34661GdF c34661GdF2 = this.A02;
            CallerContext callerContext2 = C34661GdF.A04;
            SettableFuture settableFuture = c34661GdF2.A03;
            if (settableFuture == null) {
                C24750yX.A0O("resultFuture");
                throw C0RU.createAndThrow();
            }
            settableFuture.setException(e);
        }
    }
}
