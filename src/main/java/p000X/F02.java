package p000X;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.events.events.ChatHeadThreadViewFragmentBubbleContentViewOnBeforeContentShown;
import com.facebook.messaging.analytics.perf.events.events.ChatHeadThreadViewFragmentBubbleContentViewOnContentShown;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadViewMessagesInitParams;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableMap;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes7.dex */
public final class F02 extends F06 implements C44B, InterfaceC60181UCl {
    public static final ThreadViewSurfaceOptions A0G;
    public View A00;
    public C0NN A01;
    public C0NN A02;
    public FbUserSession A03;
    public C41161r5 A04;
    public InterfaceC78143k6 A05;
    public InterfaceC877446q A06;
    public C0M4 A07;
    public C0M4 A08;
    public C33721FuV A09;
    public ThreadKey A0A;
    public HPW A0B;
    public ThreadViewParams A0C;
    public C34231dc A0D;
    public String A0E;
    public EGO A0F;

    static {
        ThreadViewSurfaceOptions threadViewSurfaceOptions = AbstractC34101dM.A00;
        C2N6.A06(threadViewSurfaceOptions);
        A0G = new ThreadViewSurfaceOptions(threadViewSurfaceOptions.A00, AbstractC33538FrH.A00, AbstractC34111dN.A02);
    }

    public static void A00(F02 f02) {
        EGO ego = f02.A0F;
        if (ego != null) {
            ego.A0C.recycle();
            ego.A0D.setOnTouchListener(null);
            f02.A0F = null;
        }
    }

    public static void A01(F02 f02) {
        EGO ego = f02.A0F;
        if (ego != null) {
            ego.A0C.recycle();
            ego.A0D.setOnTouchListener(null);
            f02.A0F = null;
        }
        if (f02.A0D != null) {
            if (((C40691qE) f02.A07.get()).A06(C18M.A00(1516))) {
                int dimensionPixelSize = f02.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190044);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.setMargins(0, dimensionPixelSize, 0, 0);
                f02.A00.setLayoutParams(layoutParams);
            }
            EGO ego2 = new EGO(f02.A0D.A0d, f02.A00, C0RG.A00);
            f02.A0F = ego2;
            ego2.A05 = new FFL(f02);
            ego2.A04 = new H5Q(f02);
            ego2.A0D.setOnTouchListener(new EGN(ego2, 1));
        }
    }

    public static void A03(F02 f02) {
        C34231dc c34231dc;
        C41161r5 c41161r5 = f02.A04;
        if (c41161r5 == null || (c34231dc = f02.A0D) == null) {
            return;
        }
        c41161r5.DA5(c34231dc, "thread_view_fragment");
    }

    public static void A04(F02 f02) {
        if (!A05(f02)) {
            A00(f02);
            return;
        }
        EGO ego = f02.A0F;
        if (ego == null) {
            A01(f02);
            return;
        }
        ego.A09 = false;
        ego.A0A = true;
        C113475Ty c113475Ty = ego.A0F;
        c113475Ty.A06(0.0d);
        c113475Ty.A02();
    }

    public static boolean A05(F02 f02) throws IOException {
        C0X0 c0x0A0V = f02.A0V();
        int iA0T = c0x0A0V.A0T();
        if (iA0T == 0) {
            return false;
        }
        return "thread_view_fragment".equals(((C0A7) c0x0A0V.A0d(iA0T - 1)).A0A);
    }

    @Override // p000X.LWD
    public void A0W() {
        C41161r5 c41161r5 = this.A04;
        if (c41161r5 != null) {
            c41161r5.A06();
            this.A04 = null;
        }
        this.A0D = null;
    }

    @Override // p000X.LWD
    public void A0X() throws IOException {
        this.A04 = C41161r5.A03((ViewGroup) this.A06.AVz(), A0V(), this.A05, false);
        C0X0 c0x0A0V = A0V();
        c0x0A0V.A1J(this.A02);
        c0x0A0V.A1J(this.A01);
        Preconditions.checkNotNull(this.A04);
        if (A0V().A0a("thread_view_fragment") == null) {
            this.A04.DA5(C34231dc.A05(null, A0G), "thread_view_fragment");
        }
    }

    @Override // p000X.LWD
    public void A0Y(Fragment fragment) {
        if (fragment instanceof C34231dc) {
            C34231dc c34231dc = (C34231dc) fragment;
            if (this.A0D != c34231dc) {
                this.A0D = c34231dc;
                c34231dc.A0a = new ENB(this, 1);
                c34231dc.setUserVisibleHint(((AbstractC56630SMn) this).A02);
                ThreadViewParams threadViewParams = this.A0C;
                if (threadViewParams != null) {
                    this.A0D.A1b(threadViewParams);
                }
            }
        } else if (fragment instanceof EVN) {
            HPW hpw = this.A0B;
            C30446ENl c30446ENl = (C30446ENl) ((EVN) fragment);
            C24750yX.A0G(hpw, 0);
            c30446ENl.A03 = hpw;
            C30446ENl.A01(c30446ENl);
        }
        AbstractC34501e4.A00(fragment, this.A06);
    }

    @Override // p000X.InterfaceC60181UCl
    public void AVP(Intent intent) {
        C34231dc c34231dc = this.A0D;
        if (c34231dc != null) {
            c34231dc.A0b.onActivityResult(1003, 0, intent);
        }
    }

    @Override // p000X.LWD, p000X.UB0
    public String AYy() {
        return "thread";
    }

    @Override // p000X.C44B
    public Map Ail() {
        C34231dc c34231dc = this.A0D;
        return c34231dc != null ? c34231dc.Ail() : RegularImmutableMap.A03;
    }

    @Override // p000X.LWD, p000X.UB0
    public boolean Bqr() {
        C41161r5 c41161r5 = this.A04;
        C06D.A02(c41161r5);
        return c41161r5.A07();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC56630SMn, p000X.UB0
    public void BrP() throws NumberFormatException {
        C6SR c6sr;
        if (this.A0D == null || !A05(this) || (c6sr = this.A0D.A0b) == null) {
            return;
        }
        c6sr.A0a.A1i();
        C6T5 c6t5 = c6sr.A0r;
        String str = c6t5.A01;
        if (str != null) {
            C6T5.A03(c6t5, str);
        }
        C6XK c6xk = c6sr.A1G;
        c6xk.A00 = null;
        c6xk.A05 = null;
        C6HS c6hs = (C6HS) c6sr.A2J.get();
        c6hs.A02 = false;
        c6hs.A00 = null;
        C138246dg c138246dg = (C138246dg) c6sr.A3K.get();
        c138246dg.A01.clear();
        c138246dg.A00 = null;
        if (c6sr.A3c.isEmpty()) {
            return;
        }
        ImmutableList immutableListA0B = C6SR.A0B(c6sr);
        int size = immutableListA0B.size();
        for (int i = 0; i < size; i++) {
            C138126dU c138126dU = ((C142326lE) immutableListA0B.get(i)).A02;
            if (c138126dU != null) {
                C113475Ty c113475Ty = c138126dU.A0v;
                if (c113475Ty == null) {
                    C24750yX.A0O("fullScreenSpring");
                    throw C0RU.createAndThrow();
                }
                if (c113475Ty.A01 == 1.0d) {
                    C138126dU.A05(c138126dU);
                }
            }
        }
    }

    @Override // p000X.LWD, p000X.AbstractC56630SMn, p000X.UB0
    public void BrQ() throws IOException {
        C6SR c6sr;
        FbUserSession fbUserSession = this.A03;
        if (this.A0D != null && A05(this)) {
            C34231dc c34231dc = this.A0D;
            if (c34231dc.A0q && (c6sr = c34231dc.A0b) != null && c34231dc.A0H != null) {
                c6sr.A1g(c34231dc.A0V);
            }
            C6SR c6sr2 = this.A0D.A0b;
            if (c6sr2 != null) {
                c6sr2.A0a.A1j();
                c6sr2.A1a();
            }
            this.A0D.setUserVisibleHint(true);
        }
        super.BrQ();
        if (this.A0A != null) {
            C25W.A00(fbUserSession, getContext());
            ThreadKey threadKey = this.A0A;
            F06.A06(threadKey, new ChatHeadThreadViewFragmentBubbleContentViewOnBeforeContentShown(C18O.A03(threadKey)));
        }
        A04(this);
    }

    @Override // p000X.AbstractC56630SMn, p000X.UB0
    public void Bxv() {
        C34231dc c34231dc = this.A0D;
        if (c34231dc != null) {
            c34231dc.A1Y();
        }
        A03(this);
    }

    @Override // p000X.LWD, p000X.AbstractC56630SMn, p000X.UB0
    public void Bxw() {
        super.Bxw();
        Object systemService = getContext().getSystemService("input_method");
        Preconditions.checkNotNull(systemService);
        ((InputMethodManager) systemService).hideSoftInputFromWindow(getWindowToken(), 0);
        if (this.A0D == null || !A05(this)) {
            return;
        }
        this.A0D.setUserVisibleHint(false);
    }

    @Override // p000X.AbstractC56630SMn, p000X.UB0
    public void Bxz() {
        ThreadViewParams threadViewParams;
        ThreadViewMessagesInitParams threadViewMessagesInitParams;
        if (!A05(this) && (threadViewParams = this.A0C) != null && ((threadViewMessagesInitParams = threadViewParams.A0C) == null || threadViewMessagesInitParams.A0B == null)) {
            A03(this);
        }
        C34231dc c34231dc = this.A0D;
        if (c34231dc != null) {
            c34231dc.A1Z();
        }
    }

    @Override // p000X.AbstractC56630SMn, p000X.UB0
    public void By0() {
        A04(this);
    }

    @Override // p000X.AbstractC56630SMn, p000X.UB0
    public void By4() {
        FbUserSession fbUserSession = this.A03;
        if (this.A0A != null) {
            C25W.A00(fbUserSession, getContext());
            ThreadKey threadKey = this.A0A;
            F06.A06(threadKey, new ChatHeadThreadViewFragmentBubbleContentViewOnContentShown(C18O.A03(threadKey)));
        }
    }

    @Override // p000X.AbstractC56630SMn, p000X.UB0
    public boolean CEr() {
        C34231dc c34231dc = this.A0D;
        if (c34231dc != null) {
            return c34231dc.A1d();
        }
        return false;
    }

    @Override // p000X.InterfaceC60181UCl
    public void CZZ() {
    }

    @Override // p000X.InterfaceC60181UCl
    public void D5S(ThreadKey threadKey, NavigationTrigger navigationTrigger, MessageDeepLinkInfo messageDeepLinkInfo, ThreadViewMessagesInitParams threadViewMessagesInitParams, EnumC28021Bz enumC28021Bz, Long l) {
        this.A0A = threadKey;
        C141006ie c141006ie = new C141006ie();
        c141006ie.A00(threadKey);
        c141006ie.A02(enumC28021Bz);
        c141006ie.A0C = threadViewMessagesInitParams;
        c141006ie.A09 = navigationTrigger;
        c141006ie.A0A = messageDeepLinkInfo;
        ThreadViewParams threadViewParams = new ThreadViewParams(c141006ie);
        this.A0C = threadViewParams;
        C34231dc c34231dc = this.A0D;
        if (c34231dc != null) {
            c34231dc.A1b(threadViewParams);
        }
    }

    @Override // p000X.InterfaceC60181UCl
    public boolean D8Q() {
        return true;
    }

    @Override // p000X.LWD, com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1224101618);
        A00(this);
        super.onDetachedFromWindow();
        C0DX.A0C(-489957558, iA06);
    }
}
