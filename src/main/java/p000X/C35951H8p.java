package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import java.util.HashMap;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.H8p, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35951H8p implements C4LW {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FOT A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ InterfaceC36423HSd A03;
    public final /* synthetic */ C34069G3e A04;
    public final /* synthetic */ ImmutableList A05;
    public final /* synthetic */ ImmutableMap A06;
    public final /* synthetic */ ImmutableMap A07;
    public final /* synthetic */ SettableFuture A08;
    public final /* synthetic */ String A09;

    public C35951H8p(Context context, FOT fot, FbUserSession fbUserSession, InterfaceC36423HSd interfaceC36423HSd, C34069G3e c34069G3e, ImmutableList immutableList, ImmutableMap immutableMap, ImmutableMap immutableMap2, SettableFuture settableFuture, String str) {
        this.A04 = c34069G3e;
        this.A09 = str;
        this.A01 = fot;
        this.A03 = interfaceC36423HSd;
        this.A06 = immutableMap;
        this.A07 = immutableMap2;
        this.A05 = immutableList;
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A08 = settableFuture;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        this.A08.setException(th);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ImmutableCollection immutableCollection = (ImmutableCollection) obj;
        HashMap mapA0w = AnonymousClass001.A0w();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        if (immutableCollection != null) {
            C4GG c4ggA0e = C18N.A0e(immutableCollection);
            while (c4ggA0e.hasNext()) {
                ThreadSummary threadSummaryA0M = C18N.A0M(c4ggA0e);
                ThreadKey threadKey = threadSummaryA0M.A0i;
                mapA0w.put(threadKey, ((C32971FgN) C273418w.A0D(this.A04.A01)).A00(this.A01, threadSummaryA0M, this.A03, this.A06, this.A07, this.A09, "null_state_redesign_suggested"));
                hashSetA0x.add(threadKey);
            }
        }
        C4GG c4ggA0e2 = C18N.A0e(this.A05);
        while (c4ggA0e2.hasNext()) {
            ThreadKey threadKeyA0m = ECF.A0m(c4ggA0e2);
            if (!hashSetA0x.contains(threadKeyA0m) && ThreadKey.A0q(threadKeyA0m)) {
                try {
                    User user = (User) AbstractC165617oR.A0L(this.A04.A03).A00(this.A00, this.A02, C18N.A0a(AbstractC93734aB.A15(threadKeyA0m))).A00().get();
                    FOT fot = this.A01;
                    String str = this.A09;
                    ImmutableMap immutableMap = this.A06;
                    String strA0g = C18O.A0g(threadKeyA0m);
                    C4LD c4ld = (C4LD) immutableMap.get(strA0g);
                    Float fValueOf = c4ld != null ? Float.valueOf(c4ld.A00) : null;
                    InterfaceC36423HSd interfaceC36423HSd = this.A03;
                    C51b c51b = (C51b) this.A07.get(strA0g);
                    if (c51b == null) {
                        c51b = C51b.A0T;
                    }
                    GsP gsP = new GsP();
                    gsP.A06 = user;
                    gsP.A02 = threadKeyA0m;
                    gsP.A01 = fot;
                    gsP.A07 = str;
                    gsP.A08 = null;
                    gsP.A09 = "null_state_redesign_suggested";
                    gsP.A00 = fValueOf == null ? 0.0f : fValueOf.floatValue();
                    gsP.A05 = interfaceC36423HSd;
                    gsP.A04 = c51b;
                    gsP.A03 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    mapA0w.put(threadKeyA0m, gsP);
                } catch (Exception e) {
                    C18960nH.A0H("RealTimeRankingResultsFetcher", "Failed to fetch BroadcastFlowUserModel", e);
                }
            }
        }
        this.A08.set(mapA0w);
    }
}
