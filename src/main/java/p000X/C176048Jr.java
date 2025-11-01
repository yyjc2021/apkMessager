package p000X;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentCreateEnd;
import com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentCreateStart;
import com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentCreateViewEnd;
import com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentCreateViewStart;
import com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentRenderEnd;
import com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentRenderStart;
import com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentViewCreatedEnd;
import com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.ActiveCallFragmentViewCreatedStart;
import com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.RTCCallStartUpComplete;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.8Jr */
/* loaded from: classes5.dex */
public final class C176048Jr extends C62082rd implements InterfaceC21975AdY {
    public static final String __redex_internal_original_name = "ActiveCallFragment";
    public View A00;
    public ViewStub A01;
    public ViewStub A02;
    public ViewStub A03;
    public LinearLayout A04;
    public C0M4 A05;
    public C186958qt A06;
    public boolean A07;
    public boolean A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C8J7 A0B;
    public C8K4 A0C;
    public C8GE A0D;
    public final C0K4 A0I = AnonymousClass016.A00(C0RG.A0C, new C186548qD(this, 4));
    public final C0K4 A0J = AnonymousClass016.A01(new C186548qD(this, 5));
    public final C273418w A0H = C273518x.A00(131091);
    public final C273418w A0G = C273518x.A00(82051);
    public final InterfaceC22214Ahr A0K = new C1916791i(this, 1);
    public final Animator.AnimatorListener A0E = new C36499HVs(this, 3);
    public final Animator.AnimatorListener A0F = new C36499HVs(this, 4);

    private final C8GE A01() {
        C8GE c8ge = this.A0D;
        if (c8ge == null) {
            Context context = super.getContext();
            if (context != null) {
                String string = requireArguments().getString("local_call_id");
                if (string == null) {
                    throw AnonymousClass001.A0O();
                }
                c8ge = new C8GE(context, string, ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0H.A00.get())).Ac4(36323887043531599L));
            } else {
                c8ge = null;
            }
            this.A0D = c8ge;
        }
        return c8ge;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(C176048Jr c176048Jr) {
        ViewStub viewStub;
        int i;
        String str;
        if (c176048Jr.A02 != null) {
            C0M4 c0m4 = c176048Jr.A09;
            if (c0m4 != null) {
                if (((InterfaceC22289Aj9) c0m4.get()).A9Q()) {
                    viewStub = c176048Jr.A02;
                    if (viewStub == null) {
                        return;
                    } else {
                        i = 8;
                    }
                } else {
                    C0M4 c0m42 = c176048Jr.A0A;
                    if (c0m42 == null) {
                        str = "lobbySharedState";
                    } else if (!((AbstractC191428zf) c0m42.get()).A00) {
                        viewStub = c176048Jr.A02;
                        if (viewStub == null) {
                            return;
                        } else {
                            i = 0;
                        }
                    }
                }
                viewStub.setVisibility(i);
                return;
            }
            str = "activeDrawerSharedState";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.AbstractC883449r
    public LayoutInflater A15() {
        boolean zAc4 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0H.A00.get())).Ac4(36323895632286550L);
        Context contextRequireContext = requireContext();
        if (!zAc4) {
            return LayoutInflater.from(contextRequireContext);
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(contextRequireContext);
        C24750yX.A0C(layoutInflaterFrom);
        return new C37220Hkc(requireContext(), layoutInflaterFrom);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A17() {
        super.A17();
        C8K4 c8k4 = this.A0C;
        if (c8k4 == null) {
            throw AnonymousClass001.A0O();
        }
        A1U(c8k4);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        FbUserSession fbUserSessionA05 = ((C19p) C272118f.A01(66011)).A05(this);
        this.A0A = AbstractC29061Hl.A02(fbUserSessionA05, 66478);
        AbstractC272018e.A05(67459);
        this.A0C = new C8K4(fbUserSessionA05, requireContext());
        this.A0B = (C8J7) AbstractC29061Hl.A06(fbUserSessionA05, 66071);
        this.A06 = (C186958qt) AbstractC29061Hl.A06(fbUserSessionA05, 66841);
        this.A09 = AbstractC29061Hl.A02(fbUserSessionA05, 68165);
        this.A05 = AbstractC29061Hl.A02(fbUserSessionA05, 66477);
        C186958qt c186958qt = this.A06;
        if (c186958qt == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C8oM.A01(C186958qt.A01(c186958qt)).BKZ(((C40531pn) ((C49W) c186958qt.A03.get())).A0A).Bir("ActiveCallFragment_create");
        C1ON.A00().Cjl(new ActiveCallFragmentCreateStart());
        C186958qt c186958qt2 = this.A06;
        if (c186958qt2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C273418w.A0C(c186958qt2.A07).markerPoint(16252929, "FRAGMENT_CREATED");
        C8K4 c8k4 = this.A0C;
        if (c8k4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        A1T(c8k4);
        C186958qt c186958qt3 = this.A06;
        if (c186958qt3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C8oM.A01(C186958qt.A01(c186958qt3)).BKZ(((C40531pn) ((C49W) c186958qt3.A03.get())).A0A).Bip("ActiveCallFragment_create", null);
        C1ON.A00().Cjl(new ActiveCallFragmentCreateEnd());
        if (!((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0H.A00.get())).Ac4(36323895632286550L) || A01() == null || A01() == null) {
            return;
        }
        AbstractC29061Hl.A06(fbUserSessionA05, 164043);
        C78343kV.A03.A05("RtcPreInflateHelper", "onIncomingCallFragmentShown", C18N.A1Z());
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        ViewStub viewStub;
        ViewStub viewStub2;
        View viewInflate;
        TextView textViewA0B;
        ViewPropertyAnimator interpolator;
        Animator.AnimatorListener animatorListener;
        ViewStub viewStub3;
        C8KH c8kh = (C8KH) interfaceC21880Abz;
        C24750yX.A0G(c8kh, 0);
        C186958qt c186958qt = this.A06;
        if (c186958qt == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C8oM.A02(c186958qt).Bir("ActiveCallFragment_render");
        C1ON.A00().Cjl(new ActiveCallFragmentRenderStart());
        if (c8kh.A05) {
            C273418w.A0G(this.A0G);
            AbstractC93754aD.A17(this.A02);
            ViewStub viewStub4 = this.A03;
            if (viewStub4 != null) {
                viewStub4.setLayoutResource(C01932._name_removed__res_0x7f1e039e);
            }
            ViewStub viewStub5 = this.A03;
            if (viewStub5 != null && viewStub5.getParent() != null && (viewStub3 = this.A03) != null) {
                viewStub3.inflate();
            }
        } else {
            AbstractC93754aD.A17(this.A03);
            C0M4 c0m4 = this.A05;
            if (c0m4 == null) {
                C24750yX.A0O("multiParticipantSharedState");
                throw C0RU.createAndThrow();
            }
            if (((C8HQ) ((InterfaceC22287Aj7) c0m4.get())).A02 != 3 && (viewStub = this.A02) != null) {
                viewStub.setVisibility(0);
            }
        }
        LinearLayout linearLayout = this.A04;
        if (linearLayout != null && c8kh.A02) {
            AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A0I.getValue();
            boolean z = c8kh.A01;
            int i = c8kh.A00;
            C18O.A1K(linearLayout, 0, anonymousClass473);
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams == null) {
                C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            } else {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                int iA06 = i + (z ? 0 : ((C8J7) AbstractC93734aB.A0L(anonymousClass473, 66071).get()).A06());
                linearLayout.setTranslationX(z ? (-linearLayout.getPaddingLeft()) * 0.5f : 0.0f);
                if (layoutParams2.gravity != 81 || ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin != iA06) {
                    layoutParams2.gravity = 81;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = iA06;
                }
                View view = this.A00;
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                    if (layoutParams3 == null) {
                        C24750yX.A0K(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                        Resources resources = view.getContext().getResources();
                        int paddingLeft = z ? resources.getDisplayMetrics().heightPixels + view.getPaddingLeft() : -1;
                        if (((ViewGroup.LayoutParams) marginLayoutParams).width != paddingLeft) {
                            ((ViewGroup.LayoutParams) marginLayoutParams).width = paddingLeft;
                            marginLayoutParams.leftMargin = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
                            marginLayoutParams.rightMargin = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
                        }
                    }
                }
                LinearLayout linearLayout2 = this.A04;
                if (linearLayout2 != null) {
                    if (c8kh.A03) {
                        if (!this.A07) {
                            interpolator = linearLayout2.animate().translationY(((C8J7) AbstractC29061Hl.A06((AnonymousClass473) r5.getValue(), 66071)).A06()).setInterpolator(new DecelerateInterpolator());
                            animatorListener = this.A0E;
                            interpolator.setListener(animatorListener);
                        }
                    } else if (!this.A08) {
                        interpolator = linearLayout2.animate().translationY(0.0f).setInterpolator(new DecelerateInterpolator());
                        animatorListener = this.A0F;
                        interpolator.setListener(animatorListener);
                    }
                }
            }
            throw C0RU.createAndThrow();
        }
        ViewStub viewStub6 = this.A01;
        boolean zA1T = AnonymousClass001.A1T(viewStub6 != null ? viewStub6.getParent() : null);
        boolean z2 = c8kh.A04;
        if (z2 && !zA1T && (viewStub2 = this.A01) != null && (viewInflate = viewStub2.inflate()) != null && (textViewA0B = AbstractC165607oQ.A0B(viewInflate, R.id._name_removed__res_0x7f0b0670)) != null) {
            ((InterfaceC22260Aig) C273418w.A0D(((C8HP) this.A0J.getValue()).A06)).Cvt(textViewA0B);
        }
        ViewStub viewStub7 = this.A01;
        if (viewStub7 != null) {
            viewStub7.setVisibility(z2 ? 0 : 8);
        }
        C186958qt c186958qt2 = this.A06;
        if (c186958qt2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C8oM.A02(c186958qt2).Bip("ActiveCallFragment_render", null);
        C1ON.A00().Cjl(new ActiveCallFragmentRenderEnd());
        C1ON.A00().Cjl(new RTCCallStartUpComplete("active_call_rendered"));
    }

    @Override // androidx.fragment.app.Fragment, p000X.C0LR
    public Context getContext() {
        return A01();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(2003618696);
        C24750yX.A0G(layoutInflater, 0);
        C186958qt c186958qt = this.A06;
        if (c186958qt != null) {
            C8oM.A01(C186958qt.A01(c186958qt)).BKZ(((C40531pn) ((C49W) c186958qt.A03.get())).A0A).Bir("ActiveCallFragment_onCreateView");
            C1ON.A00().Cjl(new ActiveCallFragmentCreateViewStart());
            View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0041, viewGroup, false);
            if (viewInflate == null) {
                C24750yX.A0K(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                throw C0RU.createAndThrow();
            }
            this.A02 = (ViewStub) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b007a);
            this.A03 = (ViewStub) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b0cdf);
            this.A04 = (LinearLayout) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b0f89);
            this.A00 = AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b0f94);
            this.A01 = (ViewStub) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b03b7);
            viewInflate.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC190928yp(viewInflate, this, 2));
            C186958qt c186958qt2 = this.A06;
            if (c186958qt2 != null) {
                C8oM.A01(C186958qt.A01(c186958qt2)).BKZ(((C40531pn) ((C49W) c186958qt2.A03.get())).A0A).Bip("ActiveCallFragment_onCreateView", null);
                C1ON.A00().Cjl(new ActiveCallFragmentCreateViewEnd());
                C0DX.A08(1050729579, iA02);
                return viewInflate;
            }
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 1708061452;
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -1385141740;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1552619990);
        C0M4 c0m4 = this.A09;
        if (c0m4 == null) {
            C24750yX.A0O("activeDrawerSharedState");
            throw C0RU.createAndThrow();
        }
        ((InterfaceC22289Aj9) c0m4.get()).Cov(this.A0K);
        this.A02 = null;
        this.A03 = null;
        this.A00 = null;
        this.A04 = null;
        this.A01 = null;
        C8r3.A0R(this.A0J);
        super.onDestroyView();
        C0DX.A08(462758063, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(1140366400);
        super.onDetach();
        this.A0D = null;
        C0DX.A08(2015703889, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(719965724);
        super.onResume();
        C0DX.A08(323771257, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(1221411455);
        super.onStart();
        C8J7 c8j7 = this.A0B;
        if (c8j7 == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-221021736, iA02);
            throw illegalStateExceptionA0O;
        }
        int i = c8j7.A01 + 1;
        c8j7.A01 = i;
        if (i == 1) {
            C8J7.A04(c8j7, true);
        }
        C8J3 c8j3 = (C8J3) ((C8HP) this.A0J.getValue()).A0F.get();
        c8j3.A00 = ((C0Js) c8j3.A01.A00.get()).now() + 700;
        C0DX.A08(953850532, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(-1953646726);
        super.onStop();
        C8J7 c8j7 = this.A0B;
        if (c8j7 == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(1851093770, iA02);
            throw illegalStateExceptionA0O;
        }
        int i = c8j7.A01 - 1;
        c8j7.A01 = i;
        if (i == 0) {
            C8J7.A04(c8j7, false);
        }
        C0DX.A08(-184947604, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException, NumberFormatException {
        C24750yX.A0G(view, 0);
        C186958qt c186958qt = this.A06;
        if (c186958qt == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C8oM.A01(C186958qt.A01(c186958qt)).BKZ(((C40531pn) ((C49W) c186958qt.A03.get())).A0A).Bir("ActiveCallFragment_onViewCreated");
        C1ON.A00().Cjl(new ActiveCallFragmentViewCreatedStart());
        super.onViewCreated(view, bundle);
        ((C8r3) this.A0J.getValue()).A0Z(this);
        C0M4 c0m4 = this.A09;
        if (c0m4 == null) {
            C24750yX.A0O("activeDrawerSharedState");
            throw C0RU.createAndThrow();
        }
        ((InterfaceC22289Aj9) c0m4.get()).A6M(this.A0K);
        C186958qt c186958qt2 = this.A06;
        if (c186958qt2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C8oM.A01(C186958qt.A01(c186958qt2)).BKZ(((C40531pn) ((C49W) c186958qt2.A03.get())).A0A).Bip("ActiveCallFragment_onViewCreated", null);
        C1ON.A00().Cjl(new ActiveCallFragmentViewCreatedEnd());
    }
}
