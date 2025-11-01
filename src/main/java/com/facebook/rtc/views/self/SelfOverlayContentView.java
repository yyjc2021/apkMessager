package com.facebook.rtc.views.self;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC175878It;
import p000X.AbstractC190198xY;
import p000X.AbstractC191298zS;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0CS;
import p000X.C0DX;
import p000X.C190518y8;
import p000X.C1917191o;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C30389EKx;
import p000X.C40531pn;
import p000X.C40601pw;
import p000X.C43961wV;
import p000X.C49W;
import p000X.C4JB;
import p000X.C8HQ;
import p000X.C91Z;
import p000X.C9RL;
import p000X.EnumC34131dQ;
import p000X.EnumC45771zl;
import p000X.InterfaceC22164Ags;
import p000X.InterfaceC22287Aj7;
import p000X.PfZ;
import p000X.RunnableC42961KSn;

/* loaded from: classes5.dex */
public final class SelfOverlayContentView extends FrameLayout implements InterfaceC22164Ags {
    public int A00;
    public View A01;
    public boolean A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final LithoView A05;
    public final FbFrameLayout A06;
    public final C43961wV A07;
    public final C43961wV A08;
    public final C43961wV A09;
    public final C43961wV A0A;
    public final int A0B;
    public final AbstractC190198xY A0C;
    public final C4JB A0D;
    public final AbstractC191298zS A0E;
    public final Runnable A0F;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelfOverlayContentView(Context context) {
        this(context, null);
        C24750yX.A0G(context, 1);
    }

    private final float A00(float f) {
        FbUserSession fbUserSession = this.A03;
        return ((InterfaceC22287Aj7) AbstractC29061Hl.A06(fbUserSession, 66477)).Bb7() ? f / ((C8HQ) ((InterfaceC22287Aj7) AbstractC29061Hl.A06(fbUserSession, 66477))).A00 : f;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(SelfOverlayContentView selfOverlayContentView) {
        View viewA01;
        int i;
        if (selfOverlayContentView.A00 != 0) {
            FbUserSession fbUserSession = selfOverlayContentView.A03;
            if (!((C40531pn) ((C49W) AbstractC29061Hl.A06(fbUserSession, 65713))).A0R || ((((C40601pw) AbstractC29061Hl.A06(fbUserSession, 68132)).A05() && ((C8HQ) ((InterfaceC22287Aj7) AbstractC29061Hl.A06(fbUserSession, 66477))).A02 == 0) || selfOverlayContentView.A01 == null)) {
                C43961wV c43961wV = selfOverlayContentView.A09;
                if (!c43961wV.A05()) {
                    return;
                }
                viewA01 = c43961wV.A01();
                i = 8;
            } else {
                C43961wV c43961wV2 = selfOverlayContentView.A09;
                if (!c43961wV2.A05()) {
                    c43961wV2.A01();
                    View viewA012 = c43961wV2.A01();
                    C24750yX.A0K(viewA012, "null cannot be cast to non-null type com.facebook.widget.FbImageView");
                    ((ImageView) viewA012).setImageDrawable(C30389EKx.A00((C30389EKx) C273418w.A0D(selfOverlayContentView.A04)).A0B(EnumC34131dQ.A57, EnumC45771zl.SIZE_28, AbstractC165607oQ.A08(selfOverlayContentView).getColor(C01872._name_removed__res_0x7f180003, null)));
                }
                viewA01 = c43961wV2.A01();
                i = 0;
            }
        }
        viewA01.setVisibility(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(SelfOverlayContentView selfOverlayContentView, int i, int i2) {
        int i3;
        int color = selfOverlayContentView.getContext().getColor(C01872._name_removed__res_0x7f180055);
        Resources resources = selfOverlayContentView.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190029);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190071);
        if (i <= dimensionPixelSize || i2 <= dimensionPixelSize2) {
            FbUserSession fbUserSession = selfOverlayContentView.A03;
            if (((C8HQ) ((InterfaceC22287Aj7) AbstractC29061Hl.A06(fbUserSession, 66477))).A02 != 1 || ((InterfaceC22287Aj7) AbstractC29061Hl.A06(fbUserSession, 66477)).Bb7()) {
                boolean zA05 = selfOverlayContentView.A05();
                i3 = C01882._name_removed__res_0x7f1900b9;
                if (zA05) {
                    i3 = C01882._name_removed__res_0x7f1900c6;
                }
            }
        }
        View view = selfOverlayContentView.A01;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = selfOverlayContentView.A08.A01().getLayoutParams();
            if (layoutParams == null) {
                throw AnonymousClass001.A0O();
            }
            layoutParams.width = view.getMeasuredWidth();
        }
        int iA06 = C0CS.A06(resources, i3);
        View viewA01 = selfOverlayContentView.A08.A01();
        C24750yX.A0K(viewA01, "null cannot be cast to non-null type com.facebook.resources.ui.FbTextView");
        TextView textView = (TextView) viewA01;
        textView.setTextSize(selfOverlayContentView.A00(iA06));
        textView.setTypeface(Typeface.create("roboto-medium", 0));
        textView.setShadowLayer(8.0f, 0.0f, 1.0f, color);
    }

    public static final void A03(SelfOverlayContentView selfOverlayContentView, int i, int i2) {
        C43961wV c43961wV = selfOverlayContentView.A09;
        if (c43961wV.A05()) {
            FrameLayout.LayoutParams layoutParamsA0J = AbstractC165627oS.A0J(c43961wV.A01());
            if (layoutParamsA0J.gravity != 17) {
                int dimensionPixelSize = selfOverlayContentView.getResources().getDimensionPixelSize(2132344832);
                int iA00 = (int) selfOverlayContentView.A00(selfOverlayContentView.A05() ? r1.getDimensionPixelSize(C01882._name_removed__res_0x7f190009) : (int) Math.min((int) (((int) Math.min(i, i2)) * 0.33d), selfOverlayContentView.A0B));
                int iA002 = (int) selfOverlayContentView.A00(dimensionPixelSize);
                ((ViewGroup.LayoutParams) layoutParamsA0J).width = iA00;
                ((ViewGroup.LayoutParams) layoutParamsA0J).height = iA00;
                ((ViewGroup.MarginLayoutParams) layoutParamsA0J).topMargin = iA002;
                ((ViewGroup.MarginLayoutParams) layoutParamsA0J).rightMargin = iA002;
                ((ViewGroup.MarginLayoutParams) layoutParamsA0J).leftMargin = iA002;
                ((ViewGroup.MarginLayoutParams) layoutParamsA0J).bottomMargin = iA002;
                c43961wV.A01().requestLayout();
            }
        }
    }

    private final void A04(String str, float f) {
        Runnable runnable = this.A0F;
        removeCallbacks(runnable);
        C43961wV c43961wV = this.A08;
        if (!c43961wV.A05()) {
            c43961wV.A01();
            A02(this, getWidth(), getHeight());
        }
        this.A02 = true;
        View viewA01 = c43961wV.A01();
        C24750yX.A0K(viewA01, "null cannot be cast to non-null type com.facebook.resources.ui.FbTextView");
        TextView textView = (TextView) viewA01;
        textView.setVisibility(0);
        textView.setText(str);
        textView.animate().alpha(1.0f);
        if (f > 0.0f) {
            postDelayed(runnable, (long) (f * 1000.0f));
        }
    }

    private final boolean A05() {
        FbUserSession fbUserSession = this.A03;
        if (((InterfaceC22287Aj7) AbstractC29061Hl.A06(fbUserSession, 66477)).Bb7()) {
            int i = ((C8HQ) ((InterfaceC22287Aj7) AbstractC29061Hl.A06(fbUserSession, 66477))).A02;
            float f = ((C8HQ) ((InterfaceC22287Aj7) AbstractC29061Hl.A06(fbUserSession, 66477))).A00;
            if (i != 0 ? !(i != 1 || f <= 1.75f) : f > 1.0f) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC22164Ags
    public void BSS() {
        this.A02 = false;
        C43961wV c43961wV = this.A08;
        if (c43961wV.A05()) {
            View viewA01 = c43961wV.A01();
            C24750yX.A0K(viewA01, "null cannot be cast to non-null type com.facebook.resources.ui.FbTextView");
            TextView textView = (TextView) viewA01;
            textView.clearAnimation();
            textView.setVisibility(8);
            textView.setText("");
        }
    }

    @Override // p000X.InterfaceC22164Ags
    public void D6i(PfZ pfZ, String str) {
        if (pfZ != PfZ.None || str == null) {
            return;
        }
        A04(str, 3.0f);
    }

    @Override // p000X.InterfaceC22164Ags
    public void DAE(String str, boolean z) {
        if (z) {
            return;
        }
        A04(str, 0.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1394043767);
        super.onAttachedToWindow();
        FbUserSession fbUserSession = this.A03;
        ((C91Z) AbstractC29061Hl.A06(fbUserSession, 66501)).A02(this);
        AbstractC165627oS.A0w(fbUserSession).A7U(this.A0E);
        ((InterfaceC22287Aj7) AbstractC29061Hl.A06(fbUserSession, 66477)).A6N(this.A0C);
        ((C40601pw) AbstractC29061Hl.A06(fbUserSession, 68132)).A02(this.A0D);
        A01(this);
        C0DX.A0C(555426787, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(23779174);
        BSS();
        removeCallbacks(this.A0F);
        FbUserSession fbUserSession = this.A03;
        ((InterfaceC22287Aj7) AbstractC29061Hl.A06(fbUserSession, 66477)).Cow(this.A0C);
        ((C91Z) AbstractC29061Hl.A06(fbUserSession, 66501)).A03(this);
        AbstractC165627oS.A0w(fbUserSession).CpX(this.A0E);
        ((C40601pw) AbstractC29061Hl.A06(fbUserSession, 68132)).A03(this.A0D);
        super.onDetachedFromWindow();
        C0DX.A0C(1938560667, iA06);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-1030476035);
        super.onSizeChanged(i, i2, i3, i4);
        A03(this, i, i2);
        if (this.A08.A05()) {
            BSS();
            A02(this, i, i2);
        }
        C0DX.A0C(-1774868804, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfOverlayContentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A03 = AbstractC175878It.A01(this, "SelfOverlayContentView");
        this.A04 = C273318u.A01(context, 82152);
        this.A0E = new C1917191o(this, 10);
        this.A0C = new C9RL(this, 5);
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e07f7, this);
        View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b142c);
        C24750yX.A0K(viewA02, "null cannot be cast to non-null type android.view.ViewStub");
        this.A09 = C43961wV.A00((ViewStub) viewA02);
        this.A06 = (FbFrameLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b142e);
        View viewA022 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b184a);
        C24750yX.A0K(viewA022, "null cannot be cast to non-null type android.view.ViewStub");
        this.A0A = C43961wV.A00((ViewStub) viewA022);
        this.A07 = AbstractC93754aD.A0e(this, R.id._name_removed__res_0x7f0b0671);
        View viewA023 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0bd1);
        C24750yX.A0K(viewA023, "null cannot be cast to non-null type android.view.ViewStub");
        this.A08 = C43961wV.A00((ViewStub) viewA023);
        this.A05 = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0774);
        this.A0B = (int) getResources().getDimension(C01882._name_removed__res_0x7f19000a);
        this.A0D = new C190518y8(this, 8);
        this.A0F = new RunnableC42961KSn(this);
    }

    public /* synthetic */ SelfOverlayContentView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i));
    }
}
