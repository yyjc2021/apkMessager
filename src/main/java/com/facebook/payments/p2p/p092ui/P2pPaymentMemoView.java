package com.facebook.payments.p2p.p092ui;

import android.content.Context;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p2p.datamodel.P2pPaymentMemoViewConfig;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.text.BetterEditTextView;
import com.facebook.widget.text.BetterTextView;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC93764aE;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C271918d;
import p000X.C42148JyT;
import p000X.ECF;
import p000X.InterfaceC44530KyC;
import p000X.JOL;
import p000X.K07;

/* loaded from: classes8.dex */
public class P2pPaymentMemoView extends CustomLinearLayout implements CallerContextable {
    public static final CallerContext A0A = CallerContext.A06(P2pPaymentMemoView.class);
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public InterfaceC44530KyC A04;
    public final ImageView A05;
    public final GlyphButton A06;
    public final GlyphButton A07;
    public final BetterEditTextView A08;
    public final BetterTextView A09;

    public P2pPaymentMemoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A01 = C271918d.A00(115214);
        this.A03 = ECF.A0U(context, 131261);
        this.A02 = AbstractC22352AkD.A0J(context, 115213);
        this.A00 = AbstractC36437HSs.A0i(context);
        A0E(C01932._name_removed__res_0x7f1e05e2);
        BetterEditTextView betterEditTextView = (BetterEditTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0dbf);
        this.A08 = betterEditTextView;
        GlyphButton glyphButton = (GlyphButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b16c1);
        this.A07 = glyphButton;
        GlyphButton glyphButton2 = (GlyphButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0d70);
        this.A06 = glyphButton2;
        this.A05 = AbstractC36436HSr.A0P(this, R.id._name_removed__res_0x7f0b16ef);
        View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1766);
        View viewA022 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b02c9);
        this.A09 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b0dc0);
        AbstractC22355AkG.A16(betterEditTextView, ECF.A0v(this.A00));
        betterEditTextView.setHintTextColor(ECF.A0v(this.A00).BCT());
        glyphButton.A02(ECF.A0v(this.A00).BIN());
        glyphButton2.A02(ECF.A0v(this.A00).BIN());
        glyphButton.A02(-7829368);
        glyphButton2.A02(-7829368);
        AbstractC165617oR.A11(viewA02, ECF.A0v(this.A00).Aw9());
        AbstractC165617oR.A11(viewA022, ECF.A0v(this.A00).Aw9());
    }

    public void A0F(P2pPaymentMemoViewConfig p2pPaymentMemoViewConfig) {
        int iA01 = p2pPaymentMemoViewConfig.A01();
        BetterEditTextView betterEditTextView = this.A08;
        betterEditTextView.setHint(iA01);
        AbstractC22355AkG.A16(betterEditTextView, ECF.A0v(this.A00));
        ((C42148JyT) this.A01.get()).A00 = p2pPaymentMemoViewConfig.A00;
        int i = p2pPaymentMemoViewConfig.A01;
        int i2 = 49217;
        if (i == 1) {
            betterEditTextView.setSingleLine(true);
        } else {
            betterEditTextView.setSingleLine(false);
            i2 = 180289;
        }
        betterEditTextView.setInputType(i2);
        betterEditTextView.setMaxLines(i);
        this.A06.setImageResource(p2pPaymentMemoViewConfig.A00());
    }

    public void A0G(String str) {
        BetterEditTextView betterEditTextView = this.A08;
        if (AbstractC29281Ij.A0B(AbstractC22356AkH.A0p(betterEditTextView), str)) {
            return;
        }
        betterEditTextView.setText(str);
        AbstractC22355AkG.A16(betterEditTextView, ECF.A0v(this.A00));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(18016678);
        super.onAttachedToWindow();
        C0M4 c0m4 = this.A01;
        ((C42148JyT) c0m4.get()).A01 = new JOL(this);
        this.A08.addTextChangedListener((TextWatcher) c0m4.get());
        K07.A01(this.A07, this, 35);
        K07.A01(this.A06, this, 36);
        C0DX.A0C(2100047561, iA06);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.A08.setEnabled(z);
        this.A06.setEnabled(false);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.A08.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.A08.setOnFocusChangeListener(onFocusChangeListener);
    }

    public P2pPaymentMemoView(Context context) {
        this(context, null);
    }

    public P2pPaymentMemoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
