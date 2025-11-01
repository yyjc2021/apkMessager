package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.loader.event.OnInboxDataChanged;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* renamed from: X.DaU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28435DaU implements InterfaceC30531Og {
    public Runnable A00;
    public boolean A01;
    public final Context A02;
    public final C273418w A04;
    public final FbUserSession A06;
    public volatile boolean A07;
    public final Handler A03 = AnonymousClass001.A09();
    public final C273418w A05 = C273518x.A00(65995);

    @NeverInline
    public C28435DaU(FbUserSession fbUserSession, Context context) {
        this.A06 = fbUserSession;
        this.A02 = context;
        this.A04 = C273318u.A01(context, 16689);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        switch (str.hashCode()) {
            case -812952152:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible")) {
                    this.A07 = false;
                    Runnable runnable = this.A00;
                    if (runnable != null) {
                        this.A03.removeCallbacks(runnable);
                    }
                    this.A00 = null;
                    return;
                }
                break;
            case -87584635:
                if (str.equals("com.facebook.messaging.inbox.loader.event.OnInboxDataChanged")) {
                    OnInboxDataChanged onInboxDataChanged = (OnInboxDataChanged) interfaceC872644c;
                    C24750yX.A0G(onInboxDataChanged, 0);
                    ImmutableList immutableListA00 = onInboxDataChanged.A00.A00();
                    boolean z = false;
                    if (!(immutableListA00 instanceof Collection) || !immutableListA00.isEmpty()) {
                        Iterator<E> it = immutableListA00.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ThreadSummary threadSummary = (ThreadSummary) it.next();
                                C24750yX.A0F(threadSummary);
                                if (C2P5.A0H(threadSummary)) {
                                    ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
                                    if (threadKeyA0b.A15() || threadKeyA0b.A1R()) {
                                        if (((C40321pS) C273418w.A0D(this.A04)).A0E(threadSummary)) {
                                            z = true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    this.A01 = z;
                    return;
                }
                break;
            case 744943903:
                if (str.equals("com.facebook.xapp.messaging.threadlist.events.OnThreadListRendered")) {
                    if (!AbstractC31971Xk.A00(this.A02) && this.A01 && this.A00 == null) {
                        RunnableC28632DeH runnableC28632DeH = new RunnableC28632DeH(this);
                        this.A00 = runnableC28632DeH;
                        this.A03.postDelayed(runnableC28632DeH, TimeUnit.SECONDS.toMillis((long) ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37168153058411252L)));
                        return;
                    }
                    return;
                }
                break;
            case 1942735149:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
                    this.A07 = zA0Q;
                    return;
                }
                break;
        }
        throw C18P.A0c(str);
    }
}
