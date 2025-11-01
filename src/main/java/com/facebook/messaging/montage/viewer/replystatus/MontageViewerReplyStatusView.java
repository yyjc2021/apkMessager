package com.facebook.messaging.montage.viewer.replystatus;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.User;
import com.facebook.user.tiles.UserTileView;
import com.facebook.widget.CustomLinearLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22362AkN;
import p000X.AbstractC272018e;
import p000X.AbstractC30289EGt;
import p000X.AbstractC93744aC;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C113465Tw;
import p000X.C113475Ty;
import p000X.C1BN;
import p000X.C24750yX;
import p000X.C30285EGp;
import p000X.C30286EGq;
import p000X.C30287EGr;
import p000X.C30288EGs;
import p000X.C53512a1;
import p000X.C865641e;
import p000X.ECG;
import p000X.ECK;
import p000X.InterfaceC36333HOi;
import p000X.InterfaceC36388HQn;
import p000X.InterfaceC90234Iy;
import p000X.RunnableC30284EGo;
import p000X.ViewOnClickListenerC34508Gag;

/* loaded from: classes7.dex */
public final class MontageViewerReplyStatusView extends CustomLinearLayout implements InterfaceC36388HQn, InterfaceC36333HOi {
    public C30288EGs A00;
    public boolean A01;
    public float A02;
    public final int A03;
    public final ProgressBar A04;
    public final TextView A05;
    public final FbUserSession A06;
    public final GlyphButton A07;
    public final C113475Ty A08;
    public final C113475Ty A09;
    public final C113475Ty A0A;
    public final UserTileView A0B;
    public final Runnable A0C;
    public final C113465Tw A0D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageViewerReplyStatusView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        C113465Tw c113465Tw = (C113465Tw) AbstractC272018e.A05(49282);
        this.A0D = c113465Tw;
        this.A06 = AbstractC22362AkN.A0B(context);
        this.A0C = new RunnableC30284EGo(this);
        A0E(C01932._name_removed__res_0x7f1e04e1);
        this.A0B = (UserTileView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1808);
        this.A05 = ECG.A08(this, R.id._name_removed__res_0x7f0b0de4);
        this.A04 = (ProgressBar) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1226);
        GlyphButton glyphButton = (GlyphButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0480);
        this.A07 = glyphButton;
        ViewOnClickListenerC34508Gag.A00(glyphButton, C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(context, 65552)), this, 38);
        C865641e c865641eA01 = C865641e.A01();
        C113475Ty c113475Ty = new C113475Ty(c113465Tw);
        c113475Ty.A09(c865641eA01);
        c113475Ty.A0A(new C30285EGp(this));
        c113475Ty.A06(0.0d);
        c113475Ty.A02();
        this.A0A = c113475Ty;
        C113475Ty c113475Ty2 = new C113475Ty(c113465Tw);
        c113475Ty2.A09(c865641eA01);
        c113475Ty2.A0A(new C30286EGq(this));
        c113475Ty2.A06(0.0d);
        c113475Ty2.A02();
        this.A08 = c113475Ty2;
        C113475Ty c113475Ty3 = new C113475Ty(c113465Tw);
        c113475Ty3.A09(c865641eA01);
        c113475Ty3.A06(0.0d);
        c113475Ty3.A05 = true;
        c113475Ty3.A02();
        c113475Ty3.A0A(new C30287EGr(this));
        this.A09 = c113475Ty3;
        this.A03 = getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19002a);
        setTranslationY(-r0);
        C30288EGs c30288EGs = new C30288EGs(context);
        this.A00 = c30288EGs;
        int i2 = 0;
        Integer[] numArr = {C0RG.A00, C0RG.A01};
        c30288EGs.A04 = 0;
        do {
            Integer num = numArr[i2];
            if (num != null) {
                c30288EGs.A04 = AbstractC30289EGt.A00(num) | c30288EGs.A04;
            }
            i2++;
        } while (i2 < 2);
        c30288EGs.A08 = this;
        c30288EGs.A07 = this;
        c30288EGs.A0F = true;
    }

    private final void A00(C53512a1 c53512a1, String str, long j) throws Resources.NotFoundException {
        if (this.A01) {
            return;
        }
        this.A08.A04();
        Resources resources = getResources();
        if (str == null) {
            String strA0k = AbstractC93744aC.A0k(resources, 2132027389);
            TextView textView = this.A05;
            textView.setText(strA0k);
            textView.setContentDescription(strA0k);
            textView.announceForAccessibility(strA0k);
            this.A0A.A07(0.0d);
        } else {
            String strA11 = AbstractC22359AkK.A11(resources, str, 2132027390);
            TextView textView2 = this.A05;
            textView2.setText(strA11);
            textView2.setContentDescription(strA11);
            textView2.announceForAccessibility(strA11);
            this.A0B.A03(c53512a1);
            this.A0A.A04();
        }
        if (this.A00.A0B != C0RG.A0C) {
            this.A09.A04();
        }
        Runnable runnable = this.A0C;
        removeCallbacks(runnable);
        postDelayed(runnable, j);
    }

    public final void A0F() {
        C30288EGs c30288EGs = this.A00;
        if (c30288EGs.A0B == C0RG.A0C) {
            c30288EGs.A03();
        }
        AbstractC165637oT.A12(getContext());
        this.A09.A07(0.0d);
    }

    public final void A0G(User user, long j) {
        if (user == null) {
            A00((C53512a1) null, (String) null, j);
        } else {
            A00(C53512a1.A01(user, null), user.A0a.A03(), j);
        }
    }

    @Override // p000X.InterfaceC36333HOi
    public boolean Bc1(float f, float f2) {
        return true;
    }

    @Override // p000X.InterfaceC36388HQn
    public void C1v() {
        this.A09.A04();
    }

    @Override // p000X.InterfaceC36388HQn
    public void C1w() {
        if (this.A02 >= (-this.A03) / 2) {
            this.A09.A04();
            return;
        }
        AbstractC165637oT.A12(getContext());
        this.A09.A07(0.0d);
        this.A01 = true;
    }

    @Override // p000X.InterfaceC36388HQn
    public void C1x(Integer num, int i) {
        C24750yX.A0G(num, 2);
        if (num == C0RG.A00) {
            AbstractC165637oT.A12(getContext());
            this.A09.A07(0.0d);
            this.A01 = true;
        } else if (num == C0RG.A01) {
            this.A09.A04();
        }
    }

    @Override // p000X.InterfaceC36388HQn
    public void C1y(Integer num, float f, float f2) {
        this.A02 = this.A02 + f2;
        double dRound = (Math.round(r0) / ((this.A03 + getPaddingTop()) + getPaddingBottom())) + 1.0d;
        C113475Ty c113475Ty = this.A09;
        if (dRound >= 1.0d) {
            dRound = 1.0d;
        }
        c113475Ty.A07(dRound);
    }

    @Override // p000X.InterfaceC36388HQn
    public boolean C1z(Integer num, float f, float f2) {
        this.A02 = 0.0f;
        return num == C0RG.A00 || num == C0RG.A01;
    }

    @Override // p000X.InterfaceC36333HOi
    public boolean D7z() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1657279599);
        removeCallbacks(this.A0C);
        super.onDetachedFromWindow();
        C0DX.A0C(1094306278, iA06);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA09 = AbstractC165627oS.A09(motionEvent, 790109016);
        boolean zA02 = C30288EGs.A02(motionEvent, this.A00);
        C0DX.A0B(2140772122, iA09);
        return zA02;
    }

    public final void setTextColor(int i) {
        this.A05.setTextColor(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerReplyStatusView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ MontageViewerReplyStatusView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerReplyStatusView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }
}
