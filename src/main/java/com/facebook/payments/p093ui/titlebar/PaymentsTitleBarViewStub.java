package com.facebook.payments.p093ui.titlebar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarStyle;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarTitleStyle;
import p000X.AbstractC272018e;
import p000X.AbstractC43441vY;
import p000X.AbstractC44810L6p;
import p000X.AbstractC79713n7;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0M4;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C28231Dh;
import p000X.C42691KHj;
import p000X.C47825Mos;
import p000X.C4MP;
import p000X.InterfaceC50571OZg;
import p000X.J2U;
import p000X.MG6;
import p000X.MY3;
import p000X.OV0;
import p000X.ViewOnClickListenerC48815NbS;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class PaymentsTitleBarViewStub extends View {
    public SearchView A00;
    public Toolbar A01;
    public C0M4 A02;
    public MY3 A03;
    public J2U A04;
    public OV0 A05;
    public InterfaceC50571OZg A06;

    public PaymentsTitleBarViewStub(Context context) {
        super(context);
        A00();
    }

    /* JADX WARN: Finally extract failed */
    private void A00() {
        this.A02 = C271918d.A00(115481);
        Context context = getContext();
        this.A04 = (J2U) C28231Dh.A01(context, 115386);
        C4MP c4mp = (C4MP) AbstractC272018e.A05(637);
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        AbstractC272018e.A0F(c4mp);
        try {
            MY3 my3 = new MY3();
            my3.A02 = fbUserSessionA0N;
            my3.A03 = C271918d.A00(115481);
            my3.A00 = context;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A03 = my3;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(ViewGroup viewGroup, MG6 mg6, PaymentsTitleBarStyle paymentsTitleBarStyle, OV0 ov0) {
        boolean z;
        Toolbar toolbar;
        int i;
        Drawable drawable;
        View view;
        this.A05 = ov0;
        this.A03.A04 = new C47825Mos(this);
        Context context = getContext();
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(context, 66203);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        PaymentsTitleBarStyle paymentsTitleBarStyle2 = PaymentsTitleBarStyle.A05;
        if (paymentsTitleBarStyle == paymentsTitleBarStyle2 || paymentsTitleBarStyle == PaymentsTitleBarStyle.A04) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.height = getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190002);
            setLayoutParams(layoutParams);
            z = false;
            if (paymentsTitleBarStyle == paymentsTitleBarStyle2) {
                i = C01932._name_removed__res_0x7f1e062a;
            } else if (paymentsTitleBarStyle == PaymentsTitleBarStyle.A04) {
                i = C01932._name_removed__res_0x7f1e062b;
            } else {
                toolbar = null;
                if (paymentsTitleBarStyle != paymentsTitleBarStyle2) {
                    drawable = new ColorDrawable(AbstractC44810L6p.A0H(this.A02).A1C(context).A0A());
                } else {
                    if (paymentsTitleBarStyle == PaymentsTitleBarStyle.A04) {
                        drawable = context.getDrawable(C01903.payments_toolbar_fb_blue_background_no_bottom_border);
                    }
                    this.A01 = toolbar;
                    this.A03.A01 = toolbar;
                    toolbar.A0K(2132019038);
                    C42691KHj c42691KHj = new C42691KHj(this.A01);
                    this.A06 = c42691KHj;
                    this.A03.A05 = c42691KHj;
                    SearchView searchView = (SearchView) this.A01.findViewById(R.id._name_removed__res_0x7f0b1739);
                    this.A00 = searchView;
                    View viewFindViewById = searchView.findViewById(R.id._name_removed__res_0x7f0b13dc);
                    if (paymentsTitleBarStyle == paymentsTitleBarStyle2) {
                        viewFindViewById.setLayoutParams(new LinearLayout.LayoutParams(0, 0));
                    }
                    view = this.A01;
                }
                toolbar.setBackground(drawable);
                this.A01 = toolbar;
                this.A03.A01 = toolbar;
                toolbar.A0K(2132019038);
                C42691KHj c42691KHj2 = new C42691KHj(this.A01);
                this.A06 = c42691KHj2;
                this.A03.A05 = c42691KHj2;
                SearchView searchView2 = (SearchView) this.A01.findViewById(R.id._name_removed__res_0x7f0b1739);
                this.A00 = searchView2;
                View viewFindViewById2 = searchView2.findViewById(R.id._name_removed__res_0x7f0b13dc);
                if (paymentsTitleBarStyle == paymentsTitleBarStyle2) {
                }
                view = this.A01;
            }
            toolbar = (Toolbar) layoutInflaterFrom.inflate(i, viewGroup, false);
            if (paymentsTitleBarStyle != paymentsTitleBarStyle2) {
            }
            toolbar.setBackground(drawable);
            this.A01 = toolbar;
            this.A03.A01 = toolbar;
            toolbar.A0K(2132019038);
            C42691KHj c42691KHj22 = new C42691KHj(this.A01);
            this.A06 = c42691KHj22;
            this.A03.A05 = c42691KHj22;
            SearchView searchView22 = (SearchView) this.A01.findViewById(R.id._name_removed__res_0x7f0b1739);
            this.A00 = searchView22;
            View viewFindViewById22 = searchView22.findViewById(R.id._name_removed__res_0x7f0b13dc);
            if (paymentsTitleBarStyle == paymentsTitleBarStyle2) {
            }
            view = this.A01;
        } else {
            TypedArray typedArrayObtainStyledAttributes = this.A04.A00.getTheme().obtainStyledAttributes(AbstractC43441vY.A2W);
            C24750yX.A0C(typedArrayObtainStyledAttributes);
            z = false;
            boolean z2 = typedArrayObtainStyledAttributes.getBoolean(4, false);
            typedArrayObtainStyledAttributes.recycle();
            if (z2) {
                Toolbar toolbar2 = (Toolbar) layoutInflaterFrom.inflate(C01932._name_removed__res_0x7f1e0039, viewGroup, false);
                C42691KHj c42691KHj3 = new C42691KHj(toolbar2);
                this.A06 = c42691KHj3;
                this.A03.A05 = c42691KHj3;
                if (migColorScheme.BHB() == -16777216) {
                    C18P.A11(toolbar2, migColorScheme);
                }
                view = toolbar2;
                if (mg6.ordinal() == 0) {
                    toolbar2.A0K(2132029009);
                    view = toolbar2;
                }
            } else {
                View viewInflate = layoutInflaterFrom.inflate(C01932._name_removed__res_0x7f1e07c0, viewGroup, false);
                C24750yX.A0G(viewInflate, 0);
                View viewFindViewById3 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b171f);
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setVisibility(0);
                }
                InterfaceC50571OZg interfaceC50571OZg = (InterfaceC50571OZg) viewInflate.findViewById(R.id._name_removed__res_0x7f0b171c);
                this.A06 = interfaceC50571OZg;
                this.A03.A05 = interfaceC50571OZg;
                view = viewInflate;
            }
        }
        view.setLayoutParams(getLayoutParams());
        AbstractC79713n7.A00(this, view);
        int iOrdinal = mg6.ordinal();
        if (iOrdinal == 1) {
            this.A06.D5d(ViewOnClickListenerC48815NbS.A00(this, 45));
            return;
        }
        if (iOrdinal != z) {
            if (iOrdinal == 2) {
                this.A06.Czd(z);
            }
        } else {
            InterfaceC50571OZg interfaceC50571OZg2 = this.A06;
            if (!(interfaceC50571OZg2 instanceof C42691KHj)) {
                interfaceC50571OZg2.CwY(ViewOnClickListenerC48815NbS.A00(this, 46));
            } else {
                interfaceC50571OZg2.Czd(true);
                this.A06.D1u(this.A05);
            }
        }
    }

    @Deprecated
    public void A02(PaymentsTitleBarStyle paymentsTitleBarStyle, String str) {
        PaymentsTitleBarTitleStyle paymentsTitleBarTitleStyle;
        MY3 my3 = this.A03;
        int iOrdinal = paymentsTitleBarStyle.ordinal();
        if (iOrdinal == 0) {
            paymentsTitleBarTitleStyle = PaymentsTitleBarTitleStyle.A04;
        } else {
            if (iOrdinal != 1) {
                throw AnonymousClass002.A05(paymentsTitleBarStyle, "Invalid titleBarStyle provided: ", AnonymousClass001.A0k());
            }
            paymentsTitleBarTitleStyle = PaymentsTitleBarTitleStyle.A03;
        }
        my3.A00(paymentsTitleBarTitleStyle, str, 0);
    }

    public PaymentsTitleBarViewStub(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    public PaymentsTitleBarViewStub(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }

    public PaymentsTitleBarViewStub(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        A00();
    }
}
