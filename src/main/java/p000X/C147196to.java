package p000X;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.threadview.overlay.DisableTitleBarOverlayFragment;

/* renamed from: X.6to, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147196to {
    public LithoView A00;
    public final C273418w A01;
    public final FbUserSession A02;
    public final InterfaceC22548AnS A03;
    public final C145006pl A04;
    public final InterfaceC90084Ig A05;

    public C147196to(Context context, FbUserSession fbUserSession, InterfaceC22548AnS interfaceC22548AnS, C145006pl c145006pl, InterfaceC90084Ig interfaceC90084Ig) {
        C24750yX.A0G(c145006pl, 3);
        C24750yX.A0G(interfaceC90084Ig, 5);
        C24750yX.A0G(interfaceC22548AnS, 6);
        this.A02 = fbUserSession;
        this.A04 = c145006pl;
        this.A05 = interfaceC90084Ig;
        this.A03 = interfaceC22548AnS;
        this.A01 = C273318u.A01(context, 68511);
    }

    public final void A00() {
        C09Z c09z;
        AbstractC93754aD.A17(this.A00);
        C143536nK c143536nK = this.A04.A02;
        if (c143536nK != null) {
            c143536nK.A00(true);
        }
        C0X0 c0x0BjJ = this.A05.BjJ();
        Fragment fragmentA0a = c0x0BjJ != null ? c0x0BjJ.A0a("disable_title_bar_fragment_tag") : null;
        if (!(fragmentA0a instanceof C09Z) || (c09z = (C09Z) fragmentA0a) == null) {
            return;
        }
        c09z.A10();
    }

    public final void A01() {
        View rootView;
        View viewFindViewById;
        View viewA0k;
        C44C c44cA0n;
        C145006pl c145006pl = this.A04;
        C52082Sn c52082Sn = c145006pl.A01;
        View view = c145006pl.A00;
        C0X0 c0x0BjJ = this.A05.BjJ();
        if (c52082Sn == null || view == null || c0x0BjJ == null) {
            return;
        }
        int iA06 = AbstractC43351vP.A06(this.A03.CsH(C0RG.A0u), StringTreeSet.OFFSET_BASE_ENCODING);
        Integer numValueOf = null;
        C143536nK c143536nK = c145006pl.A02;
        if (c143536nK != null) {
            c143536nK.A00(false);
        }
        RecyclerView recyclerViewA02 = c52082Sn.A02();
        if (recyclerViewA02 != null && (viewA0k = recyclerViewA02.A0k(view)) != null && (c44cA0n = recyclerViewA02.A0n(viewA0k)) != null) {
            int i = c44cA0n.A05;
            if (i == -1) {
                i = c44cA0n.A04;
            }
            c52082Sn.A04(i, 10);
        }
        C0M4 c0m4 = this.A01.A00;
        if (C18N.A1X(C1CO.A09(c0m4), 36319493290802530L)) {
            LithoView lithoView = this.A00;
            if (lithoView == null) {
                RecyclerView recyclerViewA022 = c52082Sn.A02();
                if (recyclerViewA022 != null) {
                    View rootView2 = recyclerViewA022.getRootView();
                    ViewGroup viewGroup = rootView2 != null ? (ViewGroup) rootView2.findViewById(R.id._name_removed__res_0x7f0b0f02) : null;
                    LithoView lithoView2 = new LithoView(recyclerViewA022.getContext(), (AttributeSet) null);
                    lithoView2.setBackgroundColor(iA06);
                    lithoView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    lithoView2.setOnTouchListener(new View.OnTouchListener() { // from class: X.7bS
                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view2, MotionEvent motionEvent) {
                            return true;
                        }
                    });
                    if (viewGroup != null) {
                        viewGroup.addView(lithoView2);
                    }
                    this.A00 = lithoView2;
                }
            } else {
                lithoView.setVisibility(0);
            }
            RecyclerView recyclerViewA023 = c52082Sn.A02();
            if (recyclerViewA023 != null && (rootView = recyclerViewA023.getRootView()) != null && (viewFindViewById = rootView.findViewById(R.id._name_removed__res_0x7f0b0f05)) != null) {
                numValueOf = Integer.valueOf(viewFindViewById.getHeight());
            }
        }
        c0m4.get();
        boolean zA0C = C1CO.A0C(36319493290802530L);
        DisableTitleBarOverlayFragment disableTitleBarOverlayFragment = new DisableTitleBarOverlayFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt("tint_overlay_color", iA06);
        bundleA0G.putBoolean("is_tint_overlay_enabled", zA0C);
        if (numValueOf != null) {
            bundleA0G.putInt("title_bar_height", numValueOf.intValue());
        }
        disableTitleBarOverlayFragment.setArguments(bundleA0G);
        C0A7 c0a7 = new C0A7(c0x0BjJ);
        c0a7.A0S(disableTitleBarOverlayFragment, "disable_title_bar_fragment_tag", R.id._name_removed__res_0x7f0b0efe);
        c0a7.A06();
        C143536nK c143536nK2 = c145006pl.A02;
        if (c143536nK2 != null) {
            disableTitleBarOverlayFragment.A1K(new C5EZ(c143536nK2));
        }
        C143536nK c143536nK3 = c145006pl.A02;
        if (c143536nK3 != null) {
            c143536nK3.A02 = true;
            RecyclerView recyclerViewA024 = c143536nK3.A05.A02();
            if (recyclerViewA024 != null) {
                recyclerViewA024.suppressLayout(true);
            }
            c143536nK3.A04 = true;
        }
    }
}
