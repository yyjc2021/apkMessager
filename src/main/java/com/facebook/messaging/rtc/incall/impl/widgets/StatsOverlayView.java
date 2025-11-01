package com.facebook.messaging.rtc.incall.impl.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C187138rF;
import p000X.C197289Rb;
import p000X.C24750yX;
import p000X.C9I3;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC21975AdY;

/* loaded from: classes5.dex */
public final class StatsOverlayView extends FbFrameLayout implements InterfaceC21975AdY {
    public LinearLayout A00;
    public LinearLayout A01;
    public LinearLayout A02;
    public LinearLayout A03;
    public LinearLayout A04;
    public LinearLayout A05;
    public TextView A06;
    public TextView A07;
    public TextView A08;
    public TextView A09;
    public TextView A0A;
    public TextView A0B;
    public TextView A0C;
    public TextView A0D;
    public TextView A0E;
    public TextView A0F;
    public TextView A0G;
    public TextView A0H;
    public TextView A0I;
    public TextView A0J;
    public TextView A0K;
    public TextView A0L;
    public TextView A0M;
    public TextView A0N;
    public TextView A0O;
    public final C0K4 A0P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatsOverlayView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A0P = C187138rF.A01(this, 47);
        A00();
    }

    private final void A00() {
        View.inflate(getContext(), C01932._name_removed__res_0x7f1e0750, this);
        this.A0I = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b14d7);
        this.A02 = (LinearLayout) requireViewById(R.id._name_removed__res_0x7f0b14d6);
        this.A0C = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b14d0);
        this.A0A = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b14d2);
        this.A0B = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b14d4);
        this.A0D = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b14ce);
        this.A0E = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b14c6);
        this.A0F = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b14c8);
        this.A0G = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b14ca);
        this.A0H = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b14cc);
        this.A08 = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b14c1);
        this.A06 = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b14bc);
        this.A07 = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b14be);
        this.A00 = (LinearLayout) requireViewById(R.id._name_removed__res_0x7f0b14c0);
        this.A09 = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b14c3);
        this.A01 = (LinearLayout) requireViewById(R.id._name_removed__res_0x7f0b14c5);
        this.A04 = (LinearLayout) requireViewById(R.id._name_removed__res_0x7f0b14e4);
        this.A0M = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b14e0);
        this.A0K = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b14db);
        this.A0N = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b14e2);
        this.A0J = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b14d9);
        this.A0L = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b14dd);
        this.A03 = (LinearLayout) requireViewById(R.id._name_removed__res_0x7f0b14df);
        this.A0O = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b14e5);
        this.A05 = (LinearLayout) requireViewById(R.id._name_removed__res_0x7f0b14e7);
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        C9I3 c9i3 = (C9I3) interfaceC21880Abz;
        C24750yX.A0G(c9i3, 0);
        TextView textView = this.A0I;
        if (textView == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        textView.setText(c9i3.A0E);
        TextView textView2 = this.A0C;
        if (textView2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        textView2.setText(StringFormatUtil.formatStrLocaleSafe("start: %s, min: %s, max: %s", c9i3.A02, c9i3.A01, c9i3.A00));
        TextView textView3 = this.A0A;
        if (textView3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        textView3.setText(c9i3.A07);
        TextView textView4 = this.A0B;
        if (textView4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AbstractC165647oU.A0x(textView4, c9i3.A08, "%sms");
        TextView textView5 = this.A0D;
        if (textView5 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AbstractC165647oU.A0x(textView5, c9i3.A09, "%sms");
        TextView textView6 = this.A0E;
        if (textView6 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AbstractC165647oU.A0x(textView6, c9i3.A0A, "%s");
        TextView textView7 = this.A0F;
        if (textView7 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AbstractC165647oU.A0x(textView7, c9i3.A0B, "%s");
        TextView textView8 = this.A0G;
        if (textView8 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AbstractC165647oU.A0x(textView8, c9i3.A0C, "%s");
        TextView textView9 = this.A0H;
        if (textView9 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AbstractC165647oU.A0x(textView9, c9i3.A0D, "%s");
        TextView textView10 = this.A08;
        if (textView10 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        textView10.setText(c9i3.A05);
        TextView textView11 = this.A06;
        if (textView11 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AbstractC165647oU.A0x(textView11, c9i3.A03, "%skbps");
        TextView textView12 = this.A07;
        if (textView12 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AbstractC165647oU.A0x(textView12, c9i3.A04, "%sms");
        TextView textView13 = this.A09;
        if (textView13 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AbstractC165647oU.A0x(textView13, c9i3.A06, "%skbps");
        boolean z = c9i3.A0N;
        LinearLayout linearLayout = this.A04;
        if (z) {
            if (linearLayout == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            linearLayout.setVisibility(0);
            TextView textView14 = this.A0M;
            if (textView14 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            textView14.setText(c9i3.A0K);
            TextView textView15 = this.A0K;
            if (textView15 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            textView15.setText(c9i3.A0G);
            TextView textView16 = this.A0N;
            if (textView16 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            textView16.setText(StringFormatUtil.formatStrLocaleSafe("%sx%s", c9i3.A0J, c9i3.A0I));
            TextView textView17 = this.A0J;
            if (textView17 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            AbstractC165647oU.A0x(textView17, c9i3.A0F, "%skbps");
            TextView textView18 = this.A0L;
            if (textView18 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            AbstractC165647oU.A0x(textView18, c9i3.A0H, "%sms");
            TextView textView19 = this.A0O;
            if (textView19 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            AbstractC165647oU.A0x(textView19, c9i3.A0L, "%skbps");
        } else {
            if (linearLayout == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            linearLayout.setVisibility(8);
        }
        boolean z2 = c9i3.A0M;
        LinearLayout linearLayout2 = this.A02;
        if (z2) {
            if (linearLayout2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            linearLayout2.setVisibility(0);
            LinearLayout linearLayout3 = this.A00;
            if (linearLayout3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            linearLayout3.setVisibility(8);
            LinearLayout linearLayout4 = this.A03;
            if (linearLayout4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            linearLayout4.setVisibility(8);
            LinearLayout linearLayout5 = this.A01;
            if (linearLayout5 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            linearLayout5.setVisibility(0);
            LinearLayout linearLayout6 = this.A05;
            if (linearLayout6 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            linearLayout6.setVisibility(0);
            return;
        }
        if (linearLayout2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        linearLayout2.setVisibility(8);
        LinearLayout linearLayout7 = this.A00;
        if (linearLayout7 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        linearLayout7.setVisibility(0);
        LinearLayout linearLayout8 = this.A03;
        if (linearLayout8 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        linearLayout8.setVisibility(0);
        LinearLayout linearLayout9 = this.A01;
        if (linearLayout9 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        linearLayout9.setVisibility(8);
        LinearLayout linearLayout10 = this.A05;
        if (linearLayout10 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        linearLayout10.setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-849868978);
        C02M.A05("StatsOverlayView.onAttachedToWindow", 187916571);
        try {
            super.onAttachedToWindow();
            ((C197289Rb) this.A0P.getValue()).A0Z(this);
            C02M.A00(-1620287218);
            C0DX.A0C(1599934510, iA06);
        } catch (Throwable th) {
            C02M.A00(-912665781);
            C0DX.A0C(-1237522655, iA06);
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-915693967);
        C02M.A05("StatsOverlayView.onDetachedFromWindow", -583150022);
        try {
            ((C197289Rb) this.A0P.getValue()).A0X();
            super.onDetachedFromWindow();
            C02M.A00(1320471738);
            C0DX.A0C(1270668534, iA06);
        } catch (Throwable th) {
            C02M.A00(-1990595708);
            C0DX.A0C(1264060055, iA06);
            throw th;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatsOverlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A0P = C187138rF.A01(this, 47);
        A00();
    }
}
