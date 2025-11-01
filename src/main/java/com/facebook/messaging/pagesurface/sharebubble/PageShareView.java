package com.facebook.messaging.pagesurface.sharebubble;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewStub;
import com.facebook.android.maps.StaticMapView$StaticMapOptions;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.common.calltoaction.CallToActionContainerView;
import com.facebook.messaging.xma.p073ui.XMALinearLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165647oU;
import p000X.AbstractC93764aE;
import p000X.C118265hN;
import p000X.C18M;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C35618Gvt;
import p000X.C43961wV;
import p000X.ECK;
import p000X.InterfaceC187018r0;

/* loaded from: classes7.dex */
public final class PageShareView extends XMALinearLayout implements CallerContextable {
    public C118265hN A00;
    public final StaticMapView$StaticMapOptions A01;
    public final FbDraweeView A02;
    public final FbDraweeView A03;
    public final GlyphView A04;
    public final GlyphView A05;
    public final C273418w A06;
    public final C273418w A07;
    public final LithoView A08;
    public final CallToActionContainerView A09;
    public final C43961wV A0A;
    public final BetterTextView A0B;
    public final BetterTextView A0C;
    public final BetterTextView A0D;
    public final BetterTextView A0E;
    public final BetterTextView A0F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageShareView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A06 = C273518x.A00(16469);
        this.A07 = C273318u.A00(100704);
        this.A01 = new StaticMapView$StaticMapOptions("msgr_preview_fb_page_location");
        A0E(C01932._name_removed__res_0x7f1e05e7);
        setOrientation(1);
        this.A02 = (FbDraweeView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b106a);
        this.A03 = (FbDraweeView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1084);
        this.A08 = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1088);
        this.A0D = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b1080);
        this.A05 = (GlyphView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b181f);
        this.A0F = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b1087);
        this.A04 = (GlyphView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1086);
        this.A0E = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b1085);
        this.A0B = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b1069);
        this.A0C = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b107f);
        this.A09 = (CallToActionContainerView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1089);
        View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b108b);
        C24750yX.A0K(viewA02, C18M.A00(4));
        this.A0A = C43961wV.A00((ViewStub) viewA02);
    }

    @Override // com.facebook.messaging.xma.p073ui.XMALinearLayout
    public void A0F(FbUserSession fbUserSession, InterfaceC187018r0 interfaceC187018r0) {
        this.A09.D6v(fbUserSession, interfaceC187018r0 != null ? new C35618Gvt(fbUserSession, this, interfaceC187018r0) : null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PageShareView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ PageShareView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PageShareView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }
}
