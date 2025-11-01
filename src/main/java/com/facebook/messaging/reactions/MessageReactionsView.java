package com.facebook.messaging.reactions;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.text.ImageWithTextView;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.FbImageView;
import p000X.AbstractC07540Bh;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C126735xu;
import p000X.C184098lL;
import p000X.C186188pa;
import p000X.C271918d;
import p000X.C43226KbD;
import p000X.C6T7;
import p000X.C8Uv;
import p000X.EnumC34131dQ;
import p000X.InterfaceC12750aj;
import p000X.KBW;

/* loaded from: classes8.dex */
public class MessageReactionsView extends CustomLinearLayout {
    public ImageWithTextView A00;
    public C186188pa A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C6T7 A05;
    public C184098lL A06;
    public C8Uv A07;
    public FbImageView A08;
    public C0M4 A09;
    public InterfaceC12750aj A0A;

    public MessageReactionsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00(AbstractC93754aD.A0N(context));
    }

    private void A00(FbUserSession fbUserSession) {
        this.A01 = (C186188pa) AbstractC272018e.A05(234);
        this.A0A = new C43226KbD(this, 5);
        this.A07 = (C8Uv) AbstractC272018e.A05(66523);
        Context context = getContext();
        this.A09 = AbstractC22352AkD.A0J(context, 100106);
        this.A04 = C271918d.A00(68314);
        this.A03 = C271918d.A00(67372);
        this.A02 = AbstractC36436HSr.A0a();
        A0E(C01932._name_removed__res_0x7f1e0408);
        setOrientation(0);
        this.A05 = new C6T7(new KBW(fbUserSession, this), null);
        ((C126735xu) this.A09.get()).A01(context, fbUserSession, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1411087800);
        super.onAttachedToWindow();
        this.A05.A00();
        C0DX.A0C(-271452250, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(958965944);
        super.onDetachedFromWindow();
        this.A05.A01();
        C0DX.A0C(624679000, iA06);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        int iA06 = C0DX.A06(-1717020811);
        super.onFinishInflate();
        this.A00 = (ImageWithTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0dfc);
        C186188pa c186188pa = this.A01;
        AnonymousClass066.A00(c186188pa);
        Context context = getContext();
        AbstractC272018e.A0F(c186188pa);
        try {
            C184098lL c184098lL = new C184098lL(context);
            AbstractC272018e.A0D();
            this.A06 = c184098lL;
            AbstractC36437HSs.A1H(c184098lL, this.A00);
            this.A00.setBackgroundResource(C01903.message_reactions_reactions_view_background);
            AbstractC93744aC.A17(context);
            FbImageView fbImageView = (FbImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0df8);
            this.A08 = fbImageView;
            C0M4 c0m4 = this.A02;
            AnonymousClass066.A00(c0m4);
            AbstractC36436HSr.A1F(fbImageView, EnumC34131dQ.A07, AbstractC36435HSq.A0q(c0m4));
            C0DX.A0C(-610371459, iA06);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // com.facebook.widget.CustomLinearLayout, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return drawable == null || super.verifyDrawable(drawable);
    }

    public MessageReactionsView(Context context) {
        super(context);
        A00(AbstractC93754aD.A0N(context));
    }

    public MessageReactionsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00(AbstractC93754aD.A0N(context));
    }
}
