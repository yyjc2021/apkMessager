package com.facebook.messaging.rtc.plugins.threadviewbutton.calloptions.implementation;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.rtc.interfaces.CallSurfaceLoggingParams;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.A20;
import p000X.AbstractC10760Rg;
import p000X.AbstractC118605iD;
import p000X.AbstractC201819hw;
import p000X.AbstractC203149kH;
import p000X.AbstractC29061Hl;
import p000X.AbstractC31971Xk;
import p000X.AbstractC40721qH;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass463;
import p000X.C0RG;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C1Z9;
import p000X.C208489vQ;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C2N6;
import p000X.C34209GCn;
import p000X.C40371pX;
import p000X.C60U;
import p000X.C80183nt;
import p000X.C8BB;
import p000X.C9UY;

/* loaded from: classes5.dex */
public final class CallOptionsButtonImplementation {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public ThreadKey A0B;
    public NavigationTrigger A0C;
    public C60U A0D;
    public ThreadViewColorScheme A0E;
    public Capabilities A0F;
    public String A0G;

    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(boolean z) {
        boolean z2;
        boolean z3;
        ThreadKey threadKey = this.A0B;
        if (!ThreadKey.A0q(threadKey)) {
            C273418w.A0G(this.A07);
            if (!C80183nt.A00(this.A01, threadKey)) {
                if (ThreadKey.A0m(threadKey)) {
                    ((C208489vQ) C273418w.A0D(this.A04)).A00("Thread", z ? C0RG.A1G : C0RG.A15, this.A0G);
                    ThreadSummary threadSummary = this.A0D.A03;
                    if (threadSummary == null || threadSummary.A1B == null) {
                        C18960nH.A0E("CallOptionsButtonImplementation", "Incomplete thread summary information, unable to start or join multiway call");
                        return;
                    }
                    Context context = this.A00;
                    if (!AbstractC31971Xk.A00(context)) {
                        z3 = AbstractC40721qH.A00(context);
                    }
                    boolean zA01 = AbstractC118605iD.A01(threadSummary);
                    C273418w.A0G(this.A05);
                    String strA00 = AbstractC203149kH.A00(A20.A00(false, z, z3, zA01));
                    C34209GCn c34209GCn = (C34209GCn) C273418w.A0D(this.A08);
                    FbUserSession fbUserSession = this.A01;
                    ThreadKey threadKey2 = this.A0B;
                    NavigationTrigger navigationTrigger = this.A0C;
                    c34209GCn.A01(context, fbUserSession, threadKey2, threadSummary, null, strA00, AbstractC93754aD.A0s(navigationTrigger), z);
                    C273418w.A0G(this.A03);
                    C8BB.A00(fbUserSession, navigationTrigger, threadKey2.A02, true, z);
                    return;
                }
                return;
            }
        }
        String strA0k = AbstractC10760Rg.A0k("Click on ", z ? "video" : "audio", " call button");
        C40371pX c40371pX = (C40371pX) C273418w.A0D(this.A02);
        Integer num = C0RG.A15;
        c40371pX.A00(strA0k, num);
        if (z) {
            num = C0RG.A1G;
        }
        String strA002 = AbstractC201819hw.A00(num);
        C2N6.A07(strA002, "callTrigger");
        CallSurfaceLoggingParams callSurfaceLoggingParams = new CallSurfaceLoggingParams(strA002, this.A0G);
        Context context2 = this.A00;
        if (!AbstractC31971Xk.A00(context2)) {
            z2 = AbstractC40721qH.A00(context2);
        }
        A20 a20 = (A20) C273418w.A0D(this.A05);
        ThreadKey threadKey3 = this.A0B;
        FbUserSession fbUserSession2 = this.A01;
        String strA003 = AbstractC203149kH.A00(z ? a20.A02(fbUserSession2, threadKey3, z2, false) : a20.A01(fbUserSession2, threadKey3, z2, false));
        AnonymousClass463 anonymousClass463 = (AnonymousClass463) AbstractC29061Hl.A06(fbUserSession2, 66124);
        long j = threadKey3.A02;
        NavigationTrigger navigationTrigger2 = this.A0C;
        anonymousClass463.A0F(context2, fbUserSession2, new C9UY(threadKey3, callSurfaceLoggingParams, C18O.A0e(), strA003, AbstractC93754aD.A0s(navigationTrigger2), "thread_nav_bar_icon", null, j, z, true, false, false));
        ((C1Z9) C272118f.A01(16644)).A09();
        C273418w.A0G(this.A03);
        C8BB.A00(fbUserSession2, navigationTrigger2, j, false, z);
    }
}
