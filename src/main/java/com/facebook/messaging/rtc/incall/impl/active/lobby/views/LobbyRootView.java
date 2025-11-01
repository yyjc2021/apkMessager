package com.facebook.messaging.rtc.incall.impl.active.lobby.views;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.A4V;
import p000X.AbstractC08530Ft;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165647oU;
import p000X.AbstractC175878It;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC474926y;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass039;
import p000X.C0A7;
import p000X.C0A8;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C18N;
import p000X.C1q9;
import p000X.C209349xP;
import p000X.C21064A0u;
import p000X.C22819AsD;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C26114CSl;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C29707Dx0;
import p000X.C2AA;
import p000X.C2AC;
import p000X.C32784Fbi;
import p000X.C34029G0w;
import p000X.C34553GbQ;
import p000X.C35276GpJ;
import p000X.C40601pw;
import p000X.C41681s6;
import p000X.C4JB;
import p000X.C8I7;
import p000X.C8JM;
import p000X.C9RB;
import p000X.ECF;
import p000X.ECG;
import p000X.ECK;
import p000X.EL1;
import p000X.F35;
import p000X.F3A;
import p000X.FXr;
import p000X.Gw4;
import p000X.HR4;
import p000X.HTL;
import p000X.M0o;
import p000X.RunnableC35990HAk;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class LobbyRootView extends FbFrameLayout implements LifecycleOwner, LifecycleEventObserver {
    public LithoView A00;
    public F3A A01;
    public boolean A02;
    public final Context A03;
    public final Lifecycle A04;
    public final LifecycleRegistry A05;
    public final FbUserSession A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final C273418w A0P;
    public final C273418w A0Q;
    public final C273418w A0R;
    public final C273418w A0S;
    public final C273418w A0T;
    public final C26114CSl A0U;
    public final C273418w A0V;
    public final C4JB A0W;
    public final C34553GbQ A0X;
    public final Runnable A0Y;
    public final List A0Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LobbyRootView(Context context, AttributeSet attributeSet, int i) {
        Lifecycle lifecycle;
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.A05 = lifecycleRegistry;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) AnonymousClass039.A00(getContext(), LifecycleOwner.class);
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        this.A04 = lifecycleRegistry;
        this.A03 = context;
        this.A0Z = AnonymousClass001.A0t();
        this.A0Q = C273318u.A01(context, 68628);
        this.A0T = C273318u.A00(115075);
        this.A0P = AbstractC165607oQ.A0K();
        C27791Ba.A00(context, 65901);
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(this, "LobbyRootView");
        this.A06 = fbUserSessionA01;
        this.A0K = C273318u.A01(context, 98815);
        this.A0V = AbstractC29061Hl.A02(fbUserSessionA01, 68187);
        this.A0G = C273318u.A00(147983);
        this.A0M = C273318u.A01(context, 100583);
        this.A07 = AbstractC29061Hl.A02(fbUserSessionA01, 68165);
        this.A0N = AbstractC29061Hl.A02(fbUserSessionA01, 67152);
        this.A09 = AbstractC29061Hl.A02(fbUserSessionA01, 66475);
        this.A08 = C273318u.A01(context, 66769);
        this.A0B = C273318u.A01(context, 66204);
        this.A0L = AbstractC29061Hl.A02(fbUserSessionA01, 68132);
        this.A0E = C273318u.A00(66848);
        this.A0F = AbstractC29061Hl.A02(fbUserSessionA01, 81992);
        this.A0R = AbstractC29061Hl.A02(fbUserSessionA01, 66479);
        this.A0A = AbstractC29061Hl.A02(fbUserSessionA01, 68174);
        this.A0S = C273518x.A00(163856);
        this.A0J = C273518x.A00(163857);
        this.A0I = C273518x.A00(163855);
        this.A0C = C273518x.A00(82051);
        this.A0D = C273518x.A00(82057);
        this.A0O = C273518x.A00(82055);
        this.A0H = C273318u.A00(147548);
        C26114CSl c26114CSl = new C26114CSl();
        c26114CSl.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0U = c26114CSl;
        this.A0Y = new RunnableC35990HAk(this);
        this.A0W = new C35276GpJ(this, 3);
        AbstractC272018e.A05(100581);
        C24750yX.A0G(fbUserSessionA01, 3);
        F3A f3a = new F3A();
        f3a.A01 = this;
        f3a.A04 = fbUserSessionA01;
        f3a.A00 = context;
        f3a.A07 = C273318u.A01(context, 100579);
        f3a.A09 = AbstractC29061Hl.A00(context, fbUserSessionA01, 66479);
        f3a.A08 = AbstractC29061Hl.A00(context, fbUserSessionA01, 68132);
        f3a.A05 = AbstractC29061Hl.A00(context, fbUserSessionA01, 68165);
        f3a.A06 = AbstractC29061Hl.A00(context, fbUserSessionA01, 66478);
        f3a.A03 = AbstractC22352AkD.A0A();
        f3a.A02 = new MutableLiveData(Boolean.valueOf(F3A.A02(f3a)));
        f3a.A0D = new C1q9(fbUserSessionA01);
        f3a.A0B = new F35(f3a, 5);
        f3a.A0A = new C9RB(f3a, 4);
        f3a.A0C = new C35276GpJ(f3a, 2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = f3a;
        AbstractC272018e.A05(147917);
        C34553GbQ c34553GbQ = new C34553GbQ();
        c34553GbQ.A00 = context;
        c34553GbQ.A01 = fbUserSessionA01;
        c34553GbQ.A02 = "join_meetup_interstitial";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0X = c34553GbQ;
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        this.A00 = LithoView.A03(AbstractC474926y.A00(c41681s6A0L).A00, c41681s6A0L);
        Lifecycle lifecycle2 = getLifecycle();
        F3A f3a2 = this.A01;
        if (f3a2 != null) {
            lifecycle2.addObserver(f3a2);
            F3A f3a3 = this.A01;
            if (f3a3 != null) {
                ECG.A1C(this, f3a3.A03, new C22819AsD(this, 23), 23);
                F3A f3a4 = this.A01;
                if (f3a4 != null) {
                    ECG.A1C(this, f3a4.A02, new C22819AsD(this, 24), 23);
                    lifecycle2.addObserver(c34553GbQ);
                    addView(this.A00);
                    return;
                }
            }
        }
        C24750yX.A0O("rootViewModel");
        throw C0RU.createAndThrow();
    }

    public static final Gw4 A00(LobbyRootView lobbyRootView, String str, String str2) {
        C32784Fbi c32784Fbi = (C32784Fbi) C273418w.A0D(lobbyRootView.A0M);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C273418w.A0G(c32784Fbi.A05);
        AnonymousClass001.A1J(arrayListA0t, 0);
        if (!arrayListA0t.isEmpty()) {
            return new Gw4(lobbyRootView, str, str2);
        }
        return null;
    }

    @NeverInline
    public static final C8JM A01(LobbyRootView lobbyRootView) {
        return (C8JM) C273418w.A0D(lobbyRootView.A0V);
    }

    public static final C2AC A02(HR4 hr4, LobbyRootView lobbyRootView, boolean z) throws Resources.NotFoundException {
        boolean zValueOf;
        FXr fXr = (FXr) C273418w.A0D(lobbyRootView.A0K);
        FbUserSession fbUserSession = lobbyRootView.A06;
        Context context = lobbyRootView.A03;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, context);
        SettableFuture settableFutureA0f = C18N.A0f();
        String[] strArr = z ? A4V.A06 : A4V.A05;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                zValueOf = Boolean.valueOf(zA0Q);
                break;
            }
            if (AbstractC08530Ft.A00(context, strArr[i]) == 0) {
                i++;
            } else if (context instanceof Activity) {
                M0o m0o = new M0o(settableFutureA0f, fbUserSession, zA0Q ? 1 : 0);
                Activity activity = (Activity) context;
                A4V a4vA1J = ((HTL) C273418w.A0D(fXr.A01)).A1J(activity);
                C24750yX.A0G(activity, 0);
                Context context2 = a4vA1J.A00;
                String strA11 = AbstractC22359AkK.A11(context2.getResources(), a4vA1J.A04.getValue(), z ? 2132032255 : 2132032251);
                String strA112 = AbstractC22359AkK.A11(context2.getResources(), a4vA1J.A04.getValue(), z ? 2132032048 : 2132032252);
                AbstractC93754aD.A13(activity);
                A4V.A00(activity, a4vA1J, m0o, strA11, strA112, z ? A4V.A06 : A4V.A05, false, false);
                C8JM.A06((C8JM) C273418w.A0D(AbstractC29061Hl.A00(context, fbUserSession, 68187)), "link_call_media_permission_impression");
            } else {
                C209349xP c209349xP = (C209349xP) C273418w.A0D(fXr.A02);
                String strA1B = ECK.A1B(context);
                C24750yX.A0C(strA1B);
                String strA0k = AbstractC93744aC.A0k(context.getResources(), 2132025475);
                String strA113 = AbstractC22359AkK.A11(context.getResources(), strA1B, 2132025474);
                ECF.A1Q(c209349xP.A00, 68401);
                C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(context, c209349xP.A01);
                c23061AwOA0U.A0P(strA0k);
                c23061AwOA0U.A0J(strA113);
                c23061AwOA0U.A09(null);
                C209349xP.A00(c23061AwOA0U.A0L());
                zValueOf = false;
            }
        }
        settableFutureA0f.set(zValueOf);
        return C2AA.A00(new EL1(new C29707Dx0(46, hr4, lobbyRootView), 9), settableFutureA0f, C273418w.A0E(lobbyRootView.A0P));
    }

    public static final void A03(HR4 hr4, LobbyRootView lobbyRootView) {
        List<C34029G0w> list = lobbyRootView.A0Z;
        for (C34029G0w c34029G0w : list) {
            c34029G0w.A00.A01(c34029G0w.A01);
        }
        list.add(hr4.B7w().A00(lobbyRootView, new C22819AsD(lobbyRootView, 25)));
        list.add(hr4.B7v().A00(lobbyRootView, new C29707Dx0(48, hr4, lobbyRootView)));
    }

    public static final void A04(LobbyRootView lobbyRootView) {
        if (lobbyRootView.A02) {
            return;
        }
        boolean z = ((C8I7) C273418w.A0D(lobbyRootView.A09)).A06().A00;
        C21064A0u c21064A0u = (C21064A0u) C273418w.A0D(lobbyRootView.A08);
        FbUserSession fbUserSession = lobbyRootView.A06;
        C24750yX.A0G(fbUserSession, 0);
        C21064A0u.A00(fbUserSession, c21064A0u, z ? "avatar_show_avatar_button" : "avatar_hide_avatar_button", "rooms_lobby");
        lobbyRootView.A02 = true;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.A04;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1771186662);
        C273418w.A0G(this.A0C);
        int iA062 = C0DX.A06(-809690501);
        super.onAttachedToWindow();
        this.A05.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        C0DX.A0C(231708386, iA062);
        getHandler().postDelayed(this.A0Y, 3000L);
        C40601pw c40601pwA0P = AbstractC165617oR.A0P(this.A0L);
        C4JB c4jb = this.A0W;
        c40601pwA0P.A02(c4jb);
        c4jb.CK3();
        C0DX.A0C(1669197135, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-2027183951);
        int iA062 = C0DX.A06(1341273538);
        LifecycleRegistry lifecycleRegistry = this.A05;
        if (lifecycleRegistry.state != Lifecycle.State.DESTROYED) {
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        }
        super.onDetachedFromWindow();
        C0DX.A0C(979319873, iA062);
        getHandler().removeCallbacks(this.A0Y);
        C273418w.A0G(this.A0G);
        Context context = this.A03;
        C24750yX.A0G(context, 0);
        if (context instanceof FragmentActivity) {
            C0X0 c0x0BH4 = ((FragmentActivity) context).BH4();
            C24750yX.A0C(c0x0BH4);
            if (C0A8.A01(c0x0BH4)) {
                Fragment fragmentA0a = c0x0BH4.A0a("privacy_fragment");
                if (fragmentA0a != null) {
                    C0A7 c0a7A0F = ECF.A0F(c0x0BH4);
                    c0a7A0F.A0L(fragmentA0a);
                    c0a7A0F.A07();
                }
                Fragment fragmentA0a2 = c0x0BH4.A0a("link_upgrade_version");
                if (fragmentA0a2 != null) {
                    C0A7 c0a7A0F2 = ECF.A0F(c0x0BH4);
                    c0a7A0F2.A0L(fragmentA0a2);
                    c0a7A0F2.A07();
                }
            }
        }
        AbstractC165617oR.A0P(this.A0L).A03(this.A0W);
        C0DX.A0C(781819999, iA06);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C24750yX.A0G(event, 1);
        this.A05.handleLifecycleEvent(event);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LobbyRootView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ LobbyRootView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LobbyRootView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }
}
