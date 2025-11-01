package p000X;

import android.util.LruCache;
import com.facebook.auth.usersession.FbUserSession;
import java.util.function.Consumer;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RVO implements Runnable {
    public static final String __redex_internal_original_name = "VideoPrefetchGraphQLRetry$performPrefetchRecovery$retryJob$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C139376fn A01;
    public final /* synthetic */ R9Q A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ Consumer A04;

    public RVO(FbUserSession fbUserSession, C139376fn c139376fn, R9Q r9q, String str, Consumer consumer) {
        this.A02 = r9q;
        this.A03 = str;
        this.A00 = fbUserSession;
        this.A01 = c139376fn;
        this.A04 = consumer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        R9Q r9q = this.A02;
        LruCache lruCache = r9q.A00;
        String str = this.A03;
        if (lruCache.get(str) == null || ((C52385PmR) lruCache.get(str)).A00.isDone()) {
            FbUserSession fbUserSession = this.A00;
            C188968vN c188968vN = (C188968vN) C273418w.A0D(r9q.A01);
            C85303yD c85303yDA01 = c188968vN.A01(fbUserSession, C188968vN.A00(str), new AOI(str, new REF(AbstractC93754aD.A04(fbUserSession, c188968vN, 1), this.A01, r9q, this.A04), 4), false);
            C52385PmR c52385PmR = new C52385PmR();
            c52385PmR.A00 = c85303yDA01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lruCache.put(str, c52385PmR);
        }
    }
}
