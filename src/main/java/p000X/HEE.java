package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.LinkedHashSet;
import java.util.concurrent.ExecutionException;

/* loaded from: classes7.dex */
public final class HEE implements Runnable {
    public static final String __redex_internal_original_name = "HoistedThreadsLoader$load$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C34661GdF A01;
    public final /* synthetic */ ListenableFuture A02;

    public HEE(FbUserSession fbUserSession, C34661GdF c34661GdF, ListenableFuture listenableFuture) {
        this.A02 = listenableFuture;
        this.A01 = c34661GdF;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImmutableList immutableListM410of;
        try {
            LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
            C4GG c4ggA0e = C18N.A0e((ImmutableList) this.A02.get());
            while (c4ggA0e.hasNext()) {
                linkedHashSetA1B.add(AbstractC93734aB.A15(ECF.A0m(c4ggA0e)));
            }
            ImmutableList.Builder builder = ImmutableList.builder();
            C34661GdF c34661GdF = this.A01;
            CallerContext callerContext = C34661GdF.A04;
            C34632Gci c34632Gci = (C34632Gci) C273418w.A0D(c34661GdF.A02);
            FbUserSession fbUserSession = this.A00;
            ImmutableList immutableListA0d = C18N.A0d(linkedHashSetA1B);
            FOT fot = FOT.A01;
            if (immutableListA0d.isEmpty()) {
                immutableListM410of = C18N.A0c();
            } else {
                C118305hR c118305hR = (C118305hR) C273418w.A0D(c34632Gci.A06);
                C473126d c473126dA00 = ((C472926b) C273418w.A0D(c34632Gci.A05)).A00("broadcast_flow_users_fetcher");
                c473126dA00.A06 = UserKey.A03(immutableListA0d);
                ImmutableList immutableListA00 = c118305hR.A00(fbUserSession, c473126dA00);
                if (immutableListA00 == null || immutableListA00.isEmpty()) {
                    immutableListM410of = ImmutableList.m410of();
                } else {
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    C4GG c4ggA0e2 = C18N.A0e(immutableListA00);
                    while (c4ggA0e2.hasNext()) {
                        User userA0Z = C18N.A0Z(c4ggA0e2);
                        C24750yX.A0F(userA0Z);
                        ThreadKey threadKeyA02 = c34632Gci.A07.A02(AbstractC22358AkJ.A0B(userA0Z));
                        if (threadKeyA02 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        builder2.add((Object) new GsP(fot, threadKeyA02, userA0Z, "hoisted_threads"));
                    }
                    immutableListM410of = builder2.build();
                }
                C24750yX.A0C(immutableListM410of);
                if (immutableListM410of.isEmpty()) {
                    C1F6 c1f6A17 = ECF.A17();
                    C4GG c4ggA0e3 = C18N.A0e(immutableListA0d);
                    while (c4ggA0e3.hasNext()) {
                        c1f6A17.A08(C18N.A0a(AnonymousClass001.A0h(c4ggA0e3)));
                    }
                    ImmutableSet immutableSetBuild = c1f6A17.build();
                    C24750yX.A0C(immutableSetBuild);
                    C8LX c8lx = c34632Gci.A02;
                    EnumC28211Dd enumC28211Dd = EnumC28211Dd.A04;
                    CallerContext callerContext2 = c34632Gci.A01;
                    C24750yX.A0G(callerContext2, 2);
                    C2AH c2ahA02 = C2AA.A02(new EKH(2, fot, c34632Gci, fbUserSession), C8LX.A00(callerContext2, c8lx, enumC28211Dd, immutableSetBuild, false), ECH.A0p(c34632Gci.A04));
                    immutableListM410of = C18N.A0c();
                    try {
                        immutableListM410of = (ImmutableList) c2ahA02.get();
                    } catch (InterruptedException | ExecutionException e) {
                        C18960nH.A0H("BroadcastFlow_UsersFetcher", "Failed to acquire fetchUsersFromDbOrServer future", e);
                    }
                }
            }
            builder.addAll(immutableListM410of);
            SettableFuture settableFuture = c34661GdF.A03;
            if (settableFuture == null) {
                C24750yX.A0O("resultFuture");
                throw C0RU.createAndThrow();
            }
            settableFuture.set(builder.build());
        } catch (Exception e2) {
            C34661GdF c34661GdF2 = this.A01;
            CallerContext callerContext3 = C34661GdF.A04;
            SettableFuture settableFuture2 = c34661GdF2.A03;
            if (settableFuture2 == null) {
                C24750yX.A0O("resultFuture");
                throw C0RU.createAndThrow();
            }
            settableFuture2.setException(e2);
        }
    }
}
