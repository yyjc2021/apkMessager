package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.resources.p103ui.FbLinearLayout;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CER extends FbFrameLayout implements LifecycleObserver {
    public LifecycleOwner A00;
    public Observer A01;
    public FbUserSession A02;
    public C273418w A03;
    public LithoView A04;
    public LithoView A05;
    public LithoView A06;
    public MigColorScheme A07;
    public FbLinearLayout A08;
    public String A09;

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        CVP cvp = (CVP) C273418w.A0D(this.A03);
        ((CTv) C273418w.A0D(cvp.A05)).A02 = cvp.A06;
        ((CVP) C273418w.A0D(this.A03)).A01.observeForever(this.A01);
        DST dst = new DST(this, 5);
        MigColorScheme migColorScheme = this.A07;
        boolean zA1X = C18N.A1X(C1CO.A03(), 72341723305877049L);
        C24750yX.A0G(migColorScheme, 2);
        C24234BcV c24234BcV = new C24234BcV();
        c24234BcV.A01 = dst;
        c24234BcV.A00 = migColorScheme;
        c24234BcV.A02 = zA1X;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (C18N.A1X(C1CO.A03(), 72341723305877049L)) {
            this.A04.setVisibility(8);
            LithoView lithoView = this.A05;
            if (lithoView != null) {
                lithoView.setVisibility(0);
            }
        }
        LithoView lithoView2 = this.A06;
        if (lithoView2 != null) {
            lithoView2.A10(c24234BcV);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = this.A00;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        ((CVP) C273418w.A0D(this.A03)).A01.removeObserver(this.A01);
        ((CTv) C273418w.A0D(((CVP) C273418w.A0D(this.A03)).A05)).A02 = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        CTv cTv = (CTv) C273418w.A0D(((CVP) C273418w.A0D(this.A03)).A05);
        C273418w.A0G(cTv.A01);
        FbUserSession fbUserSession = cTv.A00;
        C26900ClP c26900ClP = new C26900ClP(cTv);
        C24750yX.A0G(fbUserSession, 0);
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(BCT.class, null, "GamesDiscoveryDrawerHorizonWorldsQuery", null, "fbandroid", null, -529878584, 0, 1237079019L, 1237079019L, false, true));
        ((AbstractC91064Mx) c84793wtA0F).A03 = 0L;
        c84793wtA0F.A04 = 0L;
        Executor executorA10 = AbstractC22358AkJ.A10();
        C1E6.A0E(C28534DcO.A00(c26900ClP, 38), AbstractC93744aC.A0T(fbUserSession, c84793wtA0F), executorA10);
    }
}
