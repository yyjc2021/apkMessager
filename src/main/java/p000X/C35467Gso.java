package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gso, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35467Gso implements InterfaceC36318HNt {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09 = ECG.A0L();
    public final PrivacyContext A0A;

    public C35467Gso(FbUserSession fbUserSession, Context context) {
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 65699);
        this.A08 = C273318u.A01(context, 66826);
        this.A02 = C273318u.A01(context, 82912);
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "1231747217564692");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        this.A0A = privacyContextNewPrivacyContextNative;
        this.A07 = AbstractC22354AkF.A0A();
        this.A05 = AbstractC29061Hl.A00(context, fbUserSession, 68027);
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 82990);
        this.A03 = AbstractC165607oQ.A0O();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0038  */
    @Override // p000X.InterfaceC36318HNt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ListenableFuture BSh(CallerContext callerContext, ImmutableList immutableList, Executor executor, boolean z) {
        boolean z2;
        ThreadSummary threadSummary;
        int iA04 = AbstractC93754aD.A04(immutableList, executor, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList.Builder builder2 = ImmutableList.builder();
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A09);
        FbUserSession fbUserSession = this.A01;
        boolean zA1X = C18N.A1X(C1CO.A08(), 36317556261401263L);
        if (z) {
            z2 = ((C31351Sk) c0m4A0I.get()).A08(fbUserSession);
        }
        C06A c06aA0E = ECF.A0E(0);
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            ThreadKey threadKey = (ThreadKey) c4ggA0e.next();
            if (ThreadKey.A0a(threadKey) && zA1X) {
                builder.add((Object) threadKey);
            } else {
                if (z2 && ThreadKey.A0q(threadKey)) {
                    try {
                        User user = (User) AbstractC165617oR.A0L(this.A08).A00(this.A00, fbUserSession, C18N.A0a(C18O.A0g(threadKey))).A00().get();
                        C24750yX.A0F(user);
                        SettableFuture settableFutureA0f = C18N.A0f();
                        C273418w.A0J(this.A07, new EGA(25, user, this, settableFutureA0f), ((C112705Py) C273418w.A0D(this.A06)).A00(user, false));
                        threadSummary = (ThreadSummary) settableFutureA0f.get();
                    } catch (Exception e) {
                        C18960nH.A0F("ThreadsFetcher", AnonymousClass001.A0Z(e, "fetchThreads failure: fail to fetch tlc thread summary:", AnonymousClass001.A0k()));
                        C273418w.A06(this.A03).DBI("ThreadsFetcher", AnonymousClass001.A0Z(e, "fetchThreads failure: fail to fetch tlc thread summary:", AnonymousClass001.A0k()));
                    }
                    if (threadSummary != null) {
                        c06aA0E.put(threadKey, threadSummary);
                    }
                }
                builder2.add((Object) threadKey);
            }
        }
        ImmutableList immutableListBuild = zA1X ? builder2.build() : immutableList;
        C24750yX.A0F(immutableListBuild);
        FWz fWz = (FWz) AbstractC29061Hl.A04(this.A00, fbUserSession, 99301);
        C24750yX.A0G(immutableListBuild, 0);
        C33751Fv0 c33751Fv0 = fWz.A02;
        C0M4 c0m4 = fWz.A01;
        Object objA01 = C272118f.A01(67386);
        C2BG c2bg = C2BG.A00;
        CallerContext.A0B("OpFetchThreadSummaries");
        AbstractC22360AkL.A0x(1, iA04, c33751Fv0, c0m4, objA01);
        C24750yX.A0G(c2bg, 6);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ListenableFuture listenableFutureA00 = C33751Fv0.A00(callerContext, c33751Fv0, immutableListBuild);
        if (!c2bg.equals(c2bg)) {
            listenableFutureA00 = AbstractC33076FjY.A00(c2bg, listenableFutureA00);
        }
        C48402Bh c48402BhA00 = AbstractC48372Be.A00(c0m4, listenableFutureA00, "OpFetchThreadSummaries failed", "OpFetchThreadSummaries failed", new C36188HIk(objA01, 2));
        ImmutableList immutableListBuild2 = zA1X ? builder.build() : null;
        if (!z2) {
            c06aA0E = null;
        }
        return C2AA.A02(new H7B(2, immutableListBuild2, immutableList, this, c06aA0E), c48402BhA00, executor);
    }
}
