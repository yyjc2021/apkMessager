package com.facebook.messaging.montage.widget.tile;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.FbImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165647oU;
import p000X.AbstractC22355AkG;
import p000X.AbstractC36436HSr;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.C0DX;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C53F;
import p000X.C5LL;
import p000X.C64S;
import p000X.C64V;
import p000X.ECK;
import p000X.HTL;
import p000X.InterfaceC162407ig;
import p000X.K10;
import p000X.KDM;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class MontageTileView extends CustomFrameLayout implements InterfaceC162407ig {
    public final C64S A00;
    public final FbImageView A01;
    public final FbDraweeView A02;
    public final HTL A03;
    public final C64V A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageTileView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        HTL htlA0H = AbstractC22355AkG.A0H(437);
        this.A03 = htlA0H;
        C1CO.A08();
        A0T(C01932._name_removed__res_0x7f1e04be);
        FbDraweeView fbDraweeViewA0S = AbstractC36436HSr.A0S(this, R.id._name_removed__res_0x7f0b071a);
        this.A02 = fbDraweeViewA0S;
        this.A01 = (FbImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0a10);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        C24750yX.A0G(fbDraweeViewA0S, 1);
        KDM kdm = new KDM();
        kdm.A01 = fbDraweeViewA0S;
        kdm.A02 = C53F.A0P;
        kdm.A03 = C5LL.A02;
        kdm.A00 = CallerContext.A0B("FbDraweeViewMontageTileControllerDrawee");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C64S c64sA0o = htlA0H.A0o(fbUserSessionA08, kdm);
        this.A00 = c64sA0o;
        c64sA0o.A0H = this;
        this.A04 = new C64V(context);
    }

    public final void A0U(FbUserSession fbUserSession, MontageCard montageCard, boolean z, boolean z2) {
        C24750yX.A0I(fbUserSession, montageCard);
        if (getWidth() != 0 && getHeight() != 0) {
            this.A00.A0D(fbUserSession, montageCard, z, z2);
            return;
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        K10 k10 = new K10();
        k10.A02 = AbstractC93734aB.A1C(this);
        k10.A03 = z;
        k10.A04 = z2;
        k10.A01 = montageCard;
        k10.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        viewTreeObserver.addOnPreDrawListener(k10);
    }

    @Override // p000X.InterfaceC162407ig
    public void CUD() {
        invalidate();
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.dispatchDraw(canvas);
        this.A04.A00(canvas, this.A00.A0L);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(726161115);
        super.onAttachedToWindow();
        C0DX.A0C(-1656119132, iA06);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1658434573);
        super.onDetachedFromWindow();
        C0DX.A0C(-910854435, iA06);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-1843208775);
        super.onSizeChanged(i, i2, i3, i4);
        C64S c64s = this.A00;
        c64s.A03 = i;
        c64s.A02 = i2;
        C0DX.A0C(-418132997, iA06);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageTileView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ MontageTileView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageTileView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
