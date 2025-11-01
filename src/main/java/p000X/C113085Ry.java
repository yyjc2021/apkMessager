package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCriteria;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.FetchThreadParams;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5Ry */
/* loaded from: classes4.dex */
public final class C113085Ry {
    public Lifecycle A00;
    public CallerContext A01;
    public boolean A02;
    public boolean A03;
    public final Context A04;
    public final FbUserSession A05;
    public final C0M4 A06;
    public final C2BU A07;
    public final C113075Rx A08;
    public final ThreadKey A09;

    public /* synthetic */ C113085Ry(Context context, Lifecycle lifecycle, FbUserSession fbUserSession, CallerContext callerContext, C0M4 c0m4, C113075Rx c113075Rx, ThreadKey threadKey, int i, boolean z, boolean z2) {
        C2BU c2bu = (C2BU) C272118f.A01(67386);
        z = (i & 16) != 0 ? false : z;
        z2 = (i & 64) != 0 ? false : z2;
        lifecycle = (i & 128) != 0 ? C2BG.A00 : lifecycle;
        callerContext = (i & 256) != 0 ? CallerContext.A0B("OpFetchThreadSummary") : callerContext;
        C24750yX.A0G(c113075Rx, 1);
        C24750yX.A0G(c0m4, 2);
        C24750yX.A0G(c2bu, 3);
        C24750yX.A0G(lifecycle, 8);
        C24750yX.A0G(callerContext, 9);
        this.A08 = c113075Rx;
        this.A06 = c0m4;
        this.A07 = c2bu;
        this.A09 = threadKey;
        this.A02 = z;
        this.A03 = z2;
        this.A00 = lifecycle;
        this.A01 = callerContext;
        this.A05 = fbUserSession;
        this.A04 = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00ec A[PHI: r7
      0x00ec: PHI (r7v3 com.google.common.util.concurrent.ListenableFuture) = (r7v2 com.google.common.util.concurrent.ListenableFuture), (r7v4 com.google.common.util.concurrent.ListenableFuture) binds: [B:74:0x00d2, B:61:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C48402Bh A00() {
        ListenableFuture listenableFutureA0f;
        ListenableFuture listenableFutureA02;
        ThreadSummary threadSummaryA05;
        ThreadKey threadKey = this.A09;
        boolean z = this.A02;
        boolean z2 = this.A03;
        Lifecycle lifecycle = this.A00;
        CallerContext callerContext = this.A01;
        FbUserSession fbUserSession = this.A05;
        InterfaceC76673fl interfaceC76673fl = this.A08.A00.A00.A00;
        C36611i3 c36611i3 = (C36611i3) C1C7.A03(interfaceC76673fl, fbUserSession, 16671);
        if (!C36611i3.A00(c36611i3, threadKey).Bbv(threadKey, 0) || (threadSummaryA05 = c36611i3.A05(threadKey)) == null) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("fetchThreadParams", new FetchThreadParams(z ? EnumC28211Dd.A04 : EnumC28211Dd.A03, null, ThreadCriteria.A02.A00(threadKey), null, 0, 0L, false, false, false, false, true));
            try {
                C1EZ c1ezA00 = C1ER.A00(C1EO.A01(bundle, fbUserSession, callerContext, (BlueServiceOperationFactory) AbstractC272018e.A09(interfaceC76673fl, 65947), "fetch_thread", 1, 237657723), true);
                C187318rZ c187318rZ = new C187318rZ((Function1) C5S2.A00, 8);
                C26G c26g = C26G.A01;
                listenableFutureA02 = C2AA.A02(c187318rZ, c1ezA00, c26g);
                C29931Lm c29931Lm = new C29931Lm(interfaceC76673fl, fbUserSession, 69179);
                if (z2) {
                    C199449bc c199449bc = (C199449bc) c29931Lm.get();
                    C24750yX.A0G(listenableFutureA02, 0);
                    listenableFutureA0f = C18N.A0f();
                    C1E6.A0E(new AnonymousClass949(listenableFutureA0f, c199449bc, 2), listenableFutureA02, c26g);
                } else {
                    listenableFutureA0f = listenableFutureA02;
                }
            } catch (Throwable th) {
                FJ2 fj2 = new FJ2();
                fj2.setException(th);
                listenableFutureA0f = fj2;
            }
        } else {
            listenableFutureA02 = new C1FJ(threadSummaryA05);
            C29931Lm c29931Lm2 = new C29931Lm(interfaceC76673fl, fbUserSession, 69179);
            if (z2) {
                Object obj = c29931Lm2.get();
                listenableFutureA0f = C18N.A0f();
                C1E6.A0E(new AnonymousClass949(listenableFutureA0f, obj, 2), listenableFutureA02, C26G.A01);
            }
        }
        if (!lifecycle.equals(C2BG.A00)) {
            listenableFutureA0f = AbstractC33076FjY.A00(lifecycle, listenableFutureA0f);
        }
        return AbstractC48372Be.A00(this.A06, listenableFutureA0f, "OpFetchThreadSummary failed", "OpFetchThreadSummary failed", new C50876OgD(this.A07, 0));
    }

    @NeverInline
    public final Object A01(InterfaceC09350Kg interfaceC09350Kg) {
        return C5L7.A00(A00(), interfaceC09350Kg);
    }

    public final void A02(U9V u9v) {
        C8s2 c8s2 = new C8s2(this, 2);
        C4E6 c4e6A03 = C4E6.A03(A00());
        C24750yX.A0C(c4e6A03);
        C1E6.A0E(new C56271RzN(u9v, 1), c4e6A03, c8s2);
    }

    public final void A03(InterfaceC36287HMn interfaceC36287HMn) {
        C4E6 c4e6A03 = C4E6.A03(A00());
        C24750yX.A0C(c4e6A03);
        C1E6.A0E(new C30202ECv(this, interfaceC36287HMn, 1), c4e6A03, C26G.A01);
    }
}
