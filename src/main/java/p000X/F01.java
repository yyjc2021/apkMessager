package p000X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.events.events.ChatHeadThreadViewFragmentBubbleContentViewOnBeforeContentShown;
import com.facebook.messaging.analytics.perf.events.events.ChatHeadThreadViewFragmentBubbleContentViewOnContentShown;
import com.facebook.messaging.analytics.perf.events.events.ThreadViewParallelFetchStart;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.chatheads.events.OnChatHeadContentHiddenEvent;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadViewMessagesInitParams;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.composer.chatheads.event.ChatHeadContentHiddenEvent;
import com.facebook.xapp.messaging.composer.chatheads.event.ChatHeadOnContentOpenedEvent;
import com.facebook.xapp.messaging.composer.thread.event.OnThreadReopenedEvent;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadReopened;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

/* loaded from: classes7.dex */
public final class F01 extends F06 implements C44B, InterfaceC60181UCl {
    public FbUserSession A00;
    public C41161r5 A01;
    public InterfaceC877446q A02;
    public C273418w A03;
    public C33721FuV A04;
    public InterfaceC76203ef A05;
    public HNH A06;
    public HM4 A07;
    public ThreadViewParams A08;
    public boolean A09;

    public static ThreadKey A00(F01 f01) {
        ThreadKey threadKey;
        ThreadViewParams threadViewParams = f01.A08;
        if (threadViewParams != null && (threadKey = threadViewParams.A08) != null) {
            return threadKey;
        }
        Fragment fragmentA0D = ECI.A0D(f01);
        if (fragmentA0D instanceof C34251de) {
            return ((C34251de) fragmentA0D).threadKey;
        }
        if (fragmentA0D instanceof C23341B4m) {
            return ((C23341B4m) fragmentA0D).A0E;
        }
        return null;
    }

    private final void A01() {
        if (A0V().A0T() > 0) {
            if (A0V().A1S()) {
                this.A09 = true;
            } else {
                A0V().A0w(((C0A7) A0V().A0d(0)).A07, false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(F01 f01) {
        Fragment fragmentA00;
        ThreadViewParams threadViewParams = f01.A08;
        if (threadViewParams == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKey threadKey = threadViewParams.A08;
        FbUserSession fbUserSession = f01.A00;
        HeterogeneousMap heterogeneousMapA00 = AbstractC1733587l.A00(fbUserSession, threadViewParams);
        Fragment fragmentA0a = f01.A0V().A0a("msys_thread_fragment");
        if (fragmentA0a instanceof C34251de) {
            C34251de c34251de = (C34251de) fragmentA0a;
            if (C24750yX.areEqual(c34251de.threadKey, threadKey)) {
                c34251de.A1Y(new OnThreadReopened(heterogeneousMapA00));
                c34251de.ARf(new OnThreadReopenedEvent(heterogeneousMapA00));
                if (!threadKey.A16()) {
                    C0A7 c0a7A07 = ECH.A07(f01);
                    c0a7A07.A0N(fragmentA0a);
                    c0a7A07.A07();
                    f01.A01();
                }
                f01.A08 = null;
                return;
            }
        }
        C34781ei c34781eiA0P = AbstractC22357AkI.A0P(f01.A03);
        long j = threadViewParams.A03;
        if (c34781eiA0P.A1M(fbUserSession, threadKey, C18O.A1T((j > 0L ? 1 : (j == 0L ? 0 : -1))))) {
            C273418w.A0G(f01.A03);
            if (C34781ei.A0Y(fbUserSession)) {
                fragmentA00 = AbstractC26253CaO.A00(C2ON.A0v, threadKey, EnumC28021Bz.A0Y, Long.valueOf(j), false);
            } else {
                fragmentA00 = AbstractC22357AkI.A0P(f01.A03).A1M(fbUserSession, threadKey, j > 0) ? AbstractC26252CaN.A00(C2ON.A0v, threadKey, EnumC28021Bz.A0Y, Long.valueOf(j), false) : C143516nI.A00(null, threadKey, EnumC28021Bz.A0Y, heterogeneousMapA00, null, null, null, R.id._name_removed__res_0x7f0b058d, false);
            }
        }
        AbstractC1072652a.A01(f01);
        C0A7 c0a7A072 = ECH.A07(f01);
        c0a7A072.A0T(fragmentA00, "msys_thread_fragment", f01.A02.AVz().getId());
        c0a7A072.A07();
        f01.A01();
        f01.A08 = null;
    }

    @Override // p000X.LWD
    public void A0W() {
        C41161r5 c41161r5 = this.A01;
        if (c41161r5 != null) {
            c41161r5.A06();
            this.A01 = null;
        }
    }

    @Override // p000X.LWD
    public void A0X() {
        View viewAVz = this.A02.AVz();
        C24750yX.A0K(viewAVz, "null cannot be cast to non-null type android.view.ViewGroup");
        this.A01 = C41161r5.A03((ViewGroup) viewAVz, A0V(), null, false);
        A0V().A1J(new C34546GbJ(this, 3));
    }

    @Override // p000X.LWD
    public void A0Y(Fragment fragment) {
        AbstractC34501e4.A00(fragment, this.A02);
        if (fragment instanceof C34251de) {
            C34251de c34251de = (C34251de) fragment;
            c34251de.dismissibleFragmentDelegate = this.A05;
            c34251de.screenshotDetectionListener = this.A07;
            c34251de.threadViewFragmentListener = new GnL(this, 1);
            c34251de.optimisticSyncResponder = this.A06;
        }
    }

    @Override // p000X.InterfaceC60181UCl
    public void AVP(Intent intent) {
    }

    @Override // p000X.C44B
    public Map Ail() {
        Fragment fragmentA0D = ECI.A0D(this);
        return fragmentA0D instanceof C34251de ? ((C34251de) fragmentA0D).Ail() : AnonymousClass001.A0w();
    }

    @Override // p000X.LWD, p000X.UB0
    public boolean Bqr() {
        C4AH c4ah;
        C41161r5 c41161r5 = this.A01;
        if (c41161r5 != null && c41161r5.Baj() && c41161r5.A07()) {
            return true;
        }
        LifecycleOwner lifecycleOwnerA0D = ECI.A0D(this);
        return (lifecycleOwnerA0D instanceof C4AH) && (c4ah = (C4AH) lifecycleOwnerA0D) != null && c4ah.Bqr();
    }

    @Override // p000X.LWD, p000X.AbstractC56630SMn, p000X.UB0
    public void BrQ() throws IOException {
        super.BrQ();
        ThreadKey threadKeyA00 = A00(this);
        if (threadKeyA00 != null) {
            C25W.A00(this.A00, AbstractC93734aB.A0B(this));
            F06.A06(threadKeyA00, new ChatHeadThreadViewFragmentBubbleContentViewOnBeforeContentShown(C18O.A03(threadKeyA00)));
        }
    }

    @Override // p000X.LWD, p000X.AbstractC56630SMn, p000X.UB0
    public void Bxw() {
        super.Bxw();
        Fragment fragmentA0D = ECI.A0D(this);
        if (fragmentA0D instanceof C34251de) {
            C34251de c34251de = (C34251de) fragmentA0D;
            c34251de.A1Y(OnChatHeadContentHiddenEvent.A00);
            c34251de.ARf(ChatHeadContentHiddenEvent.A03);
            c34251de.isThreadOpen = false;
        }
        AbstractC1072652a.A01(this);
    }

    @Override // p000X.AbstractC56630SMn, p000X.UB0
    public void Bxz() {
        if (this.A08 != null) {
            A03(this);
        }
        if (this.A09) {
            this.A09 = false;
            A01();
        }
        Fragment fragmentA0D = ECI.A0D(this);
        if (fragmentA0D instanceof C34251de) {
            ((C34251de) fragmentA0D).ARf(ChatHeadOnContentOpenedEvent.A03);
        }
    }

    @Override // p000X.AbstractC56630SMn, p000X.UB0
    public void By4() {
        ThreadKey threadKeyA00 = A00(this);
        if (threadKeyA00 != null) {
            C25W.A00(this.A00, AbstractC93734aB.A0B(this));
            F06.A06(threadKeyA00, new ChatHeadThreadViewFragmentBubbleContentViewOnContentShown(C18O.A03(threadKeyA00)));
        }
    }

    @Override // p000X.InterfaceC60181UCl
    public void CZZ() {
        Fragment fragmentA0D = ECI.A0D(this);
        if (fragmentA0D != null) {
            C0A7 c0a7A07 = ECH.A07(this);
            c0a7A07.A0L(fragmentA0D);
            c0a7A07.A07();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @Override // p000X.InterfaceC60181UCl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void D5S(ThreadKey threadKey, NavigationTrigger navigationTrigger, MessageDeepLinkInfo messageDeepLinkInfo, ThreadViewMessagesInitParams threadViewMessagesInitParams, EnumC28021Bz enumC28021Bz, Long l) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C24750yX.A0G(enumC28021Bz, 1);
        if (this.A01 != null) {
            Fragment fragmentA0D = ECI.A0D(this);
            if (!(fragmentA0D instanceof C34251de) || !C24750yX.areEqual(((C34251de) fragmentA0D).threadKey, threadKey)) {
                int iA03 = C18O.A03(threadKey);
                C25W.A01(null, new ThreadViewParallelFetchStart(iA03));
                C143516nI c143516nI = C34251de.A03;
                Context contextA0B = AbstractC93734aB.A0B(this);
                FbUserSession fbUserSession = this.A00;
                c143516nI.A04(contextA0B, fbUserSession, threadKey, new GnM(iA03));
                C272118f.A01(68118);
                C4H1 c4h1 = (C4H1) C272118f.A01(32951);
                c143516nI.A05(contextA0B, fbUserSession, threadKey, new GnN(c4h1, threadKey, 0));
                if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72342062607311028L)) {
                    c143516nI.A03(contextA0B, fbUserSession, threadKey, new GnN(c4h1, threadKey, 1));
                }
            }
        }
        C141006ie c141006ieA0c = ECG.A0c(threadKey);
        c141006ieA0c.A0E = enumC28021Bz;
        c141006ieA0c.A0C = threadViewMessagesInitParams;
        c141006ieA0c.A09 = navigationTrigger;
        c141006ieA0c.A0A = messageDeepLinkInfo;
        c141006ieA0c.A03 = AbstractC93754aD.A0A(l);
        this.A08 = new ThreadViewParams(c141006ieA0c);
        A03(this);
    }

    @Override // p000X.InterfaceC60181UCl
    public boolean D8Q() {
        return false;
    }
}
