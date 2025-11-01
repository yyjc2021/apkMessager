package com.facebook.messaging.rtc.incall.impl.incoming;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.resources.p103ui.FbTextView;
import p000X.AbstractC175878It;
import p000X.AbstractC29061Hl;
import p000X.AbstractC36436HSr;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C1928197v;
import p000X.C24750yX;
import p000X.C40531pn;
import p000X.C45761zk;
import p000X.C49W;
import p000X.EnumC34131dQ;
import p000X.InterfaceC22168Agw;
import p000X.K09;

/* loaded from: classes8.dex */
public final class IncomingCallButtonsElongatedView extends LinearLayout implements InterfaceC22168Agw {
    public C1928197v A00;
    public boolean A01;
    public boolean A02;
    public FbFrameLayout A03;
    public FbFrameLayout A04;
    public FbTextView A05;
    public FbTextView A06;
    public final FbUserSession A07;
    public final C45761zk A08;
    public final MigColorScheme A09;
    public final C49W A0A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncomingCallButtonsElongatedView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(this, "IncomingCallButtonsElongatedView");
        this.A07 = fbUserSessionA01;
        this.A0A = (C49W) AbstractC29061Hl.A06(fbUserSessionA01, 65713);
        this.A09 = AbstractC93754aD.A0Z(getContext(), 66204);
        this.A08 = AbstractC93754aD.A0O();
        A01(context);
    }

    private final void A00() {
        int i;
        if (((C40531pn) this.A0A).A0Q) {
            i = C01903.m4_incoming_call_control_button_white_12;
        } else {
            boolean z = this.A01;
            i = C01903.m4_incoming_call_control_button_red_elongated;
            if (z) {
                i = C01903.m4_incoming_call_control_button_black_transparent_elongated;
            }
        }
        EnumC34131dQ enumC34131dQ = this.A02 ? EnumC34131dQ.A1U : EnumC34131dQ.A5X;
        C45761zk c45761zk = this.A08;
        int iA04 = c45761zk.A04(enumC34131dQ);
        int iA00 = c45761zk.A00();
        Context context = getContext();
        Drawable drawable = context.getDrawable(iA04);
        if (drawable != null) {
            drawable.setTint(this.A09.BOd());
        }
        int iApplyDimension = (int) TypedValue.applyDimension(1, 24.0f, C18O.A08(context));
        Drawable drawable2 = context.getDrawable(iA00);
        if (drawable2 != null) {
            drawable2.setTint(this.A09.BOd());
            drawable2.setBounds(0, 0, iApplyDimension, iApplyDimension);
        }
        if (drawable != null) {
            drawable.setBounds(0, 0, iApplyDimension, iApplyDimension);
        }
        if (this.A01) {
            FbTextView fbTextView = this.A05;
            if (fbTextView == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            AbstractC36436HSr.A0z(context, fbTextView, 2132030635);
            FbTextView fbTextView2 = this.A06;
            if (fbTextView2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            AbstractC36436HSr.A0z(context, fbTextView2, 2132030636);
        }
        FbTextView fbTextView3 = this.A05;
        if (fbTextView3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        fbTextView3.setCompoundDrawables(drawable, null, null, null);
        FbTextView fbTextView4 = this.A06;
        if (fbTextView4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        fbTextView4.setCompoundDrawables(drawable2, null, null, null);
        FbFrameLayout fbFrameLayout = this.A04;
        if (fbFrameLayout == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        fbFrameLayout.setBackgroundResource(i);
        FbFrameLayout fbFrameLayout2 = this.A03;
        if (fbFrameLayout2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        fbFrameLayout2.setBackgroundResource(C01903.m4_incoming_call_control_button_green_elongated);
    }

    private final void A01(Context context) {
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e02b5, this);
        this.A03 = (FbFrameLayout) requireViewById(R.id._name_removed__res_0x7f0b0120);
        this.A04 = (FbFrameLayout) requireViewById(R.id._name_removed__res_0x7f0b0675);
        this.A05 = (FbTextView) requireViewById(R.id._name_removed__res_0x7f0b0123);
        this.A06 = (FbTextView) requireViewById(R.id._name_removed__res_0x7f0b0678);
        FbTextView fbTextView = this.A05;
        if (fbTextView != null) {
            fbTextView.setTextColor(this.A09.BOd());
        }
        FbTextView fbTextView2 = this.A06;
        if (fbTextView2 != null) {
            fbTextView2.setTextColor(this.A09.BOd());
        }
        String string = ((C40531pn) this.A0A).A0Q ? context.getString(2132023829) : null;
        if (string != null) {
            FbTextView fbTextView3 = this.A05;
            if (fbTextView3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            fbTextView3.setText(string);
        }
        A00();
        FbFrameLayout fbFrameLayout = this.A03;
        if (fbFrameLayout == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        K09.A01(fbFrameLayout, this, 118);
        FbFrameLayout fbFrameLayout2 = this.A04;
        if (fbFrameLayout2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        K09.A01(fbFrameLayout2, this, 119);
    }

    @Override // p000X.InterfaceC22168Agw
    public void D0m(C1928197v c1928197v) {
        this.A00 = c1928197v;
    }

    @Override // p000X.InterfaceC22168Agw
    public void D3F(boolean z) {
        if (this.A01 != z) {
            this.A01 = z;
            A00();
        }
    }

    @Override // p000X.InterfaceC22168Agw
    public void D6A(boolean z) {
        if (this.A02 != z) {
            this.A02 = z;
            A00();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncomingCallButtonsElongatedView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(this, "IncomingCallButtonsElongatedView");
        this.A07 = fbUserSessionA01;
        this.A0A = (C49W) AbstractC29061Hl.A06(fbUserSessionA01, 65713);
        this.A09 = AbstractC93754aD.A0Z(getContext(), 66204);
        this.A08 = AbstractC93754aD.A0O();
        A01(context);
    }
}
