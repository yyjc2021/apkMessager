package com.facebook.p116ui.legacynavbar;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC40249J6m;
import p000X.AbstractC41631rz;
import p000X.AbstractC49542Gf;
import p000X.AbstractC53412Zr;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.C02M;
import p000X.C0AH;
import p000X.C0DE;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C41601rw;
import p000X.C42157Jyc;
import p000X.C42385K5n;
import p000X.C43411vV;
import p000X.C53532a3;
import p000X.ECF;
import p000X.ECG;
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC41571rt;
import p000X.InterfaceC50571OZg;
import p000X.JFT;
import p000X.JXM;
import p000X.KTA;
import p000X.KTB;
import p000X.OV0;
import p000X.ViewOnTouchListenerC42252K0j;

@Deprecated(message = "No longer supported. Use [com.facebook.ui.navbar.hasnavbar.HasNavBar] instead")
/* loaded from: classes8.dex */
public class LegacyNavigationBar extends CustomLinearLayout implements InterfaceC50571OZg, CallerContextable {
    public static final CallerContext A0N = CallerContext.A06(LegacyNavigationBar.class);
    public int A00;
    public View A01;
    public GlyphView A02;
    public JXM A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public int A07;
    public View A08;
    public FrameLayout A09;
    public JXM A0A;
    public JXM A0B;
    public Runnable A0C;
    public final View.OnTouchListener A0D;
    public final LinearLayout A0E;
    public final LinearLayout A0F;
    public final TextView A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C42157Jyc A0L;
    public final ViewGroup A0M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyNavigationBar(Context context, AttributeSet attributeSet, int i) {
        View decorView;
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0J = C273518x.A00(65555);
        this.A0H = C273518x.A00(67673);
        this.A0K = C273518x.A00(98714);
        this.A0I = C273518x.A00(67699);
        this.A0D = ViewOnTouchListenerC42252K0j.A00;
        Context context2 = getContext();
        this.A0L = new C42157Jyc(context2.getResources());
        C273418w.A0G(this.A0H);
        setTag(R.id._name_removed__res_0x7f0b0104, CallerContext.A0A(getClass(), "titlebar", "titlebar"));
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e07b8, this);
        this.A03 = new JXM(fbUserSessionA08, this, C01932._name_removed__res_0x7f1e07b9, C01932._name_removed__res_0x7f1e07bb, C01932._name_removed__res_0x7f1e07bc);
        this.A0B = new JXM(fbUserSessionA08, this, C01932._name_removed__res_0x7f1e07be, C01932._name_removed__res_0x7f1e07bf, 0);
        this.A0A = new JXM(fbUserSessionA08, this, C01932._name_removed__res_0x7f1e07b9, C01932._name_removed__res_0x7f1e07bb, C01932._name_removed__res_0x7f1e07ba);
        ViewGroup viewGroupA0O = AbstractC36436HSr.A0O(this, R.id._name_removed__res_0x7f0b0629);
        this.A0M = viewGroupA0O;
        viewGroupA0O.setMinimumHeight(JFT.A00(context));
        this.A0E = (LinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b005d);
        this.A0F = (LinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0c72);
        TextView textViewA08 = ECG.A08(this, R.id._name_removed__res_0x7f0b1707);
        this.A0G = textViewA08;
        this.A02 = (GlyphView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0f45);
        this.A09 = (FrameLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0a6e);
        C0AH.A0I(textViewA08, true);
        C0AH.A0J(textViewA08, true);
        GlyphView glyphView = this.A02;
        if (glyphView != null) {
            AbstractC49542Gf.A04(glyphView, 2);
        }
        GlyphView glyphView2 = this.A02;
        if (glyphView2 != null) {
            glyphView2.setVisibility(0);
            if (glyphView2.getForeground() != null) {
                Drawable foreground = glyphView2.getForeground();
                if (foreground != null) {
                    foreground.setAlpha(0);
                }
                glyphView2.setOnTouchListener(this.A0D);
            }
            glyphView2.setImageResource(0);
            glyphView2.setMinimumWidth(AbstractC36435HSq.A0J(getResources(), C01882._name_removed__res_0x7f19000e));
        }
        A00(0);
        if (A0J()) {
            AbstractC41631rz.A01(this, new KTA(this));
            this.A0G.setTextColor(A0J() ? C41601rw.A02.A02(context) : C0DE.A01(context, R.attr._name_removed__res_0x7f040da6, 0));
            C02M.A05("LegacyNavigationBar.inflateDivider", 1466661110);
            try {
                ViewStub viewStub = (ViewStub) findViewById(R.id._name_removed__res_0x7f0b06e7);
                if (viewStub != null) {
                    this.A01 = viewStub.inflate();
                }
                C02M.A00(1422786548);
            } catch (Throwable th) {
                C02M.A00(-1426145945);
                throw th;
            }
        }
        setBackgroundColor(A0J() ? AbstractC22353AkE.A03(context2, EnumC41571rt.A0x) : context2.getColor(C0DE.A03(context2, R.attr._name_removed__res_0x7f040da4, C01872._name_removed__res_0x7f1801ae)));
        if (!(context instanceof Activity) || C43411vV.A05()) {
            this.A00 = C43411vV.A00(AbstractC165607oQ.A08(this));
            this.A04 = true;
        } else {
            Window window = ((Activity) context).getWindow();
            if (window != null && (decorView = window.getDecorView()) != null) {
                AbstractC41631rz.A00(decorView, new C42385K5n(this, 2));
            }
        }
        this.A0C = new KTB(this);
    }

    private void A00(int i) {
        if (this.A07 != i) {
            ViewGroup viewGroup = this.A0M;
            viewGroup.setVisibility(8);
            TextView textView = this.A0G;
            textView.setVisibility(8);
            if (i != 0) {
                viewGroup.setVisibility(0);
            } else {
                textView.setVisibility(0);
            }
            this.A07 = i;
        }
    }

    private final void A01(View.OnClickListener onClickListener) {
        GlyphView glyphView = this.A02;
        if (glyphView != null) {
            glyphView.setMinimumWidth(AbstractC36435HSq.A0J(getResources(), C01882._name_removed__res_0x7f190039));
            AbstractC49542Gf.A04(glyphView, 1);
            glyphView.setOnClickListener(onClickListener);
            if (glyphView.getForeground() != null) {
                glyphView.setOnTouchListener(this.A0D);
                glyphView.getForeground().setAlpha(0);
            } else {
                glyphView.setBackgroundResource(C01903.titlebar_pressable_button_bg_selector);
            }
            glyphView.setVisibility(0);
        }
        if (A0J()) {
            Context contextA0B = AbstractC93734aB.A0B(this);
            int iA02 = A0J() ? C41601rw.A02.A02(contextA0B) : C0DE.A01(contextA0B, R.attr._name_removed__res_0x7f040da6, 0);
            if (glyphView != null) {
                glyphView.A00(iA02);
            }
        }
    }

    public void A0F() {
        View viewA0C = ECF.A0C(ECH.A06(this), this.A0M, C01932._name_removed__res_0x7f1e0293);
        A0I(viewA0C);
        C24750yX.A0F(viewA0C);
    }

    public final void A0G() {
        ViewGroup.LayoutParams layoutParams = this.A0G.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
    }

    public final void A0H() {
        GlyphView glyphView = this.A02;
        if (glyphView != null) {
            glyphView.setImageDrawable(((C53532a3) C273418w.A0D(this.A0J)).A00(C01892.fb_ic_arrow_left_filled_24));
        }
    }

    public void A0I(View view) {
        this.A08 = view;
        ViewGroup viewGroup = this.A0M;
        viewGroup.removeAllViews();
        if (view == null) {
            A00(0);
        } else {
            A00(2);
            viewGroup.addView(view);
        }
    }

    public final boolean A0J() {
        if (this.A06) {
            return false;
        }
        C273418w.A0G(this.A0K);
        return true;
    }

    @Override // p000X.InterfaceC50571OZg
    public void CwY(View.OnClickListener onClickListener) {
        GlyphView glyphView = this.A02;
        if (glyphView != null) {
            A01(onClickListener);
            Context context = getContext();
            boolean zA01 = ((C53532a3) C273418w.A0D(this.A0J)).A01();
            int i = C01892.fb_ic_chevron_left_outline_24;
            if (zA01) {
                i = C01892.fb_ic_chevron_right_outline_24;
            }
            AbstractC36436HSr.A0y(context, glyphView, i);
            glyphView.setMinimumWidth(AbstractC36435HSq.A0J(getResources(), C01882._name_removed__res_0x7f190002));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x004e  */
    @Override // p000X.InterfaceC50571OZg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cwm(List list) {
        TitleBarButtonSpec titleBarButtonSpec;
        TitleBarButtonSpec titleBarButtonSpec2;
        TitleBarButtonSpec titleBarButtonSpec3 = null;
        if (list == null) {
            titleBarButtonSpec = null;
            titleBarButtonSpec2 = null;
        } else if (list.size() > 1) {
            titleBarButtonSpec3 = (TitleBarButtonSpec) list.get(0);
            titleBarButtonSpec2 = (TitleBarButtonSpec) list.get(1);
            titleBarButtonSpec = (TitleBarButtonSpec) AbstractC53412Zr.A08(list, 2);
        } else if (AbstractC165607oQ.A1b(list)) {
            titleBarButtonSpec2 = null;
            titleBarButtonSpec3 = (TitleBarButtonSpec) list.get(0);
            titleBarButtonSpec = null;
        }
        JXM jxm = this.A03;
        if (jxm != null) {
            jxm.A00(titleBarButtonSpec3, false);
        }
        JXM jxm2 = this.A0B;
        if (jxm2 != null) {
            jxm2.A00(titleBarButtonSpec2, false);
        }
        JXM jxm3 = this.A0A;
        if (jxm3 != null) {
            jxm3.A00(titleBarButtonSpec, true);
        }
        this.A0E.requestLayout();
        this.A0F.requestLayout();
    }

    @Override // p000X.InterfaceC50571OZg
    public void Czd(boolean z) {
    }

    @Override // p000X.InterfaceC50571OZg
    public void D1u(OV0 ov0) {
    }

    @Override // p000X.InterfaceC50571OZg
    public void D2D(AbstractC40249J6m abstractC40249J6m) {
        JXM jxm = this.A03;
        if (jxm != null) {
            jxm.A04 = abstractC40249J6m;
        }
        JXM jxm2 = this.A0B;
        if (jxm2 != null) {
            jxm2.A04 = abstractC40249J6m;
        }
    }

    @Override // p000X.InterfaceC50571OZg
    public void D5Y(int i) {
        D5Z(getResources().getString(i));
    }

    @Override // p000X.InterfaceC50571OZg
    public void D5Z(CharSequence charSequence) {
        this.A0G.setText(charSequence);
        A00(0);
    }

    @Override // p000X.InterfaceC50571OZg
    public void D5d(View.OnClickListener onClickListener) {
        GlyphView glyphView = this.A02;
        if (glyphView != null) {
            A01(onClickListener);
            AbstractC36436HSr.A13(getResources(), glyphView, 2132034622);
            glyphView.setImageDrawable(((C53532a3) C273418w.A0D(this.A0J)).A00(C01892.fb_ic_cross_outline_24));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-790447936);
        super.onDetachedFromWindow();
        Runnable runnable = this.A0C;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        C0DX.A0C(-342582505, iA06);
    }

    @Override // com.facebook.widget.CustomLinearLayout, android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, AbstractC22355AkG.A00((A0J() ? JFT.A00(AbstractC93734aB.A0B(this)) : getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f1900da)) + getPaddingTop() + getPaddingBottom()));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LegacyNavigationBar(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ LegacyNavigationBar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LegacyNavigationBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
