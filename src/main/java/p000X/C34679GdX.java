package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.GdX, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34679GdX implements CallerContextable {
    public static final CallerContext A09 = CallerContext.A0A(C34679GdX.class, XplatRemoteAsset.UNKNOWN, "new_broadcast_flow");
    public static final String __redex_internal_original_name = "RecentThreadsLoader";
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final GKP A08;

    public C34679GdX(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A06 = ECG.A0L();
        this.A04 = C273518x.A00(67424);
        this.A07 = C273318u.A01(context, 16932);
        C273318u.A01(context, 99303);
        C273318u.A01(context, 99320);
        this.A03 = C273318u.A00(99837);
        this.A05 = AbstractC29061Hl.A00(context, fbUserSession, 16575);
        this.A02 = ECF.A0Z();
        C273318u.A05(context, 99304);
        this.A08 = new GKP(fbUserSession, context);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C34679GdX c34679GdX, ImmutableList immutableList, SettableFuture settableFuture, String str, int i, boolean z, boolean z2) {
        GKP gkp = c34679GdX.A08;
        ImmutableList.Builder builderA0j = ECG.A0j(immutableList, 0);
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            ThreadSummary threadSummaryA0M = C18N.A0M(c4ggA0e);
            if (gkp.A01(threadSummaryA0M)) {
                builderA0j.add((Object) threadSummaryA0M);
            }
        }
        ImmutableList immutableListA01 = C1C4.A01(builderA0j);
        if (z2) {
            immutableListA01 = EEX.A00(immutableListA01, new C29975E3q(gkp, 30), 29);
            C24750yX.A0C(immutableListA01);
        }
        if (z) {
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG c4ggA0e2 = C18N.A0e(immutableListA01);
            while (c4ggA0e2.hasNext()) {
                ThreadSummary threadSummaryA0M2 = C18N.A0M(c4ggA0e2);
                if (!ThreadKey.A0Y(threadSummaryA0M2.A0i)) {
                    builder.add((Object) threadSummaryA0M2);
                }
            }
            immutableListA01 = C1C4.A01(builder);
        }
        if (((C34331dm) C273418w.A0D(((C33925FyE) C273418w.A0D(c34679GdX.A03)).A00)).A03(c34679GdX.A01, 39)) {
            if (immutableListA01.isEmpty()) {
                immutableListA01 = ImmutableList.m410of();
            } else if (immutableListA01.size() > i && i != -1) {
                immutableListA01 = immutableListA01.subList(0, i);
            }
            C24750yX.A0C(immutableListA01);
        } else {
            if (!immutableListA01.isEmpty()) {
                ImmutableList.Builder builder2 = ImmutableList.builder();
                C4GG c4ggA0e3 = C18N.A0e(immutableListA01);
                while (c4ggA0e3.hasNext()) {
                    ThreadSummary threadSummaryA0M3 = C18N.A0M(c4ggA0e3);
                    if (i == 0) {
                        break;
                    }
                    ThreadKey threadKey = threadSummaryA0M3.A0i;
                    if (threadKey != null && threadKey.A1L()) {
                        builder2.add((Object) threadSummaryA0M3);
                        i--;
                    }
                }
                immutableListA01 = builder2.build();
            }
            C24750yX.A0C(immutableListA01);
        }
        ImmutableList.Builder builder3 = ImmutableList.builder();
        C4GG c4ggA0e4 = C18N.A0e(immutableListA01);
        while (c4ggA0e4.hasNext()) {
            builder3.add((Object) new GsO(FOT.A0A, C18N.A0M(c4ggA0e4), str));
        }
        settableFuture.set(builder3.build());
    }
}
