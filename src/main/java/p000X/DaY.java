package p000X;

import android.content.Context;
import android.os.Handler;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnUnreadMessageDetected;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class DaY implements InterfaceC30531Og {
    public LiveData A00;
    public ThreadSummary A01;
    public EnumC28021Bz A02;
    public Runnable A03;
    public final Context A04;
    public final Handler A05;
    public final Observer A06;
    public final C273418w A07;
    public final C273418w A08;
    public final FbUserSession A09;
    public volatile boolean A0A;

    public DaY(FbUserSession fbUserSession, Context context) {
        C18P.A1I(fbUserSession, context);
        this.A09 = fbUserSession;
        this.A04 = context;
        this.A08 = C273518x.A00(65995);
        this.A07 = C273318u.A01(context, 16689);
        this.A06 = new DGJ(this, 30);
        this.A05 = AnonymousClass001.A09();
        this.A02 = EnumC28021Bz.A1r;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        switch (str.hashCode()) {
            case -1991585123:
                if (AbstractC22353AkE.A1b(str)) {
                    OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
                    C24750yX.A0G(onThreadOpened, 0);
                    EnumC28021Bz enumC28021Bz = (EnumC28021Bz) onThreadOpened.A02.A01(EnumC28021Bz.class);
                    if (enumC28021Bz == null) {
                        enumC28021Bz = EnumC28021Bz.A1r;
                    }
                    this.A02 = enumC28021Bz;
                    if (enumC28021Bz == EnumC28021Bz.A04 || enumC28021Bz == EnumC28021Bz.A2V || enumC28021Bz == EnumC28021Bz.A25 || enumC28021Bz == EnumC28021Bz.A1k) {
                        this.A0A = zA0Q;
                        if (this.A03 == null) {
                            RunnableC28633DeI runnableC28633DeI = new RunnableC28633DeI(this);
                            this.A03 = runnableC28633DeI;
                            this.A05.postDelayed(runnableC28633DeI, TimeUnit.SECONDS.toMillis((long) ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37168153058542325L)));
                            return;
                        }
                        return;
                    }
                    return;
                }
                break;
            case -177085933:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnUnreadMessageDetected")) {
                    OnUnreadMessageDetected onUnreadMessageDetected = (OnUnreadMessageDetected) interfaceC872644c;
                    C24750yX.A0G(onUnreadMessageDetected, 0);
                    ThreadKey threadKey = onUnreadMessageDetected.A00;
                    if ((threadKey.A15() || threadKey.A1R()) && ((C40321pS) C273418w.A0D(this.A07)).A0E(this.A01)) {
                        Context context = this.A04;
                        if (AbstractC31971Xk.A00(context) || this.A02 != EnumC28021Bz.A2V) {
                            return;
                        }
                        ((C21L) C273418w.A0D(this.A08)).A04(context, "452133094115684");
                        return;
                    }
                    return;
                }
                break;
            case 120335550:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible")) {
                    OnThreadVisible onThreadVisible = (OnThreadVisible) interfaceC872644c;
                    C24750yX.A0G(onThreadVisible, 0);
                    ThreadKey threadKey2 = onThreadVisible.A00;
                    if (threadKey2.A15() || threadKey2.A1R()) {
                        LiveData liveDataAU7 = AbstractC22359AkK.A0Z().AU7(threadKey2);
                        this.A00 = liveDataAU7;
                        if (liveDataAU7 != null) {
                            liveDataAU7.observeForever(this.A06);
                            return;
                        }
                        return;
                    }
                    return;
                }
                break;
            case 875530260:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible")) {
                    LiveData liveData = this.A00;
                    if (liveData != null) {
                        liveData.removeObserver(this.A06);
                    }
                    this.A00 = null;
                    this.A01 = null;
                    return;
                }
                break;
            case 1956440992:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                    this.A0A = false;
                    Runnable runnable = this.A03;
                    if (runnable != null) {
                        this.A05.removeCallbacks(runnable);
                    }
                    this.A03 = null;
                    return;
                }
                break;
        }
        throw C18P.A0c(str);
    }
}
