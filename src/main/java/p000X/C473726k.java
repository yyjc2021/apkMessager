package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.26k */
/* loaded from: classes2.dex */
public final class C473726k {
    public final C0M4 A00 = new C271918d(16740);
    public final C0M4 A01 = new C271818c(16745);

    public static C56432fa A00(FbUserSession fbUserSession, C473126d c473126d, Set set) {
        ImmutableList immutableListA00;
        C27b c27b = (C27b) C1C7.A04(fbUserSession, 98342);
        C24750yX.A0G(set, 1);
        C475327e c475327e = (C475327e) c27b.A00.A00.get();
        String str = c473126d.A03;
        if (str == null || str.length() == 0) {
            C475527g c475527g = (C475527g) c475327e.A03.A00.get();
            immutableListA00 = C475527g.A00(((C477328e) c475327e.A04.A00.get()).A00(c473126d), c475527g, (InterfaceC90764Lk) c475527g.A06.get(), null);
        } else {
            C475527g c475527g2 = (C475527g) c475327e.A03.A00.get();
            String str2 = c473126d.A03;
            if (str2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Collection collection = c473126d.A05;
            if (collection == null) {
                collection = C17700kr.A00;
            }
            try {
                immutableListA00 = (ImmutableList) c475527g2.A05(str2, c473126d.A02, collection).get();
            } catch (InterruptedException | ExecutionException e) {
                throw new RuntimeException("Error during searchAsUsers", e);
            }
        }
        C24750yX.A0C(immutableListA00);
        return new C56432fa(immutableListA00);
    }

    public C56432fa A01(FbUserSession fbUserSession, C473126d c473126d) {
        ImmutableList immutableList = C26W.A03;
        c473126d.A05 = immutableList;
        ImmutableSet immutableSet = ((C26m) this.A01.get()).A06;
        c473126d.A05 = immutableList;
        return A00(fbUserSession, c473126d, immutableSet);
    }

    public C56432fa A02(FbUserSession fbUserSession, C473126d c473126d) {
        return A00(fbUserSession, c473126d, ((C26m) this.A01.get()).A06);
    }

    public C2AH A03(FbUserSession fbUserSession, C473126d c473126d) {
        ListenableFuture listenableFutureA06;
        ImmutableSet immutableSet = ((C26m) this.A01.get()).A06;
        C27b c27b = (C27b) C1C7.A04(fbUserSession, 98342);
        C24750yX.A0G(immutableSet, 1);
        C475327e c475327e = (C475327e) c27b.A00.A00.get();
        String str = c473126d.A03;
        if (str == null || str.length() == 0) {
            listenableFutureA06 = ((C475527g) c475327e.A03.A00.get()).A06(((C477328e) c475327e.A04.A00.get()).A00(c473126d));
        } else {
            C475527g c475527g = (C475527g) c475327e.A03.A00.get();
            String str2 = c473126d.A03;
            if (str2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Collection collection = c473126d.A05;
            if (collection == null) {
                collection = C17700kr.A00;
            }
            listenableFutureA06 = c475527g.A05(str2, c473126d.A02, collection);
        }
        C24750yX.A0F(listenableFutureA06);
        return C2AA.A02(new C62552sP((Function1) C57402hh.A00, 1), listenableFutureA06, (Executor) c475327e.A01.A00.get());
    }
}
