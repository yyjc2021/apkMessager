package com.facebook.messaging.rtc.incall.impl.widgets.overflow;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import p000X.A8B;
import p000X.ADS;
import p000X.AbstractC165637oT;
import p000X.AbstractC175878It;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18P;
import p000X.C190528y9;
import p000X.C197279Ra;
import p000X.C24750yX;
import p000X.C24795BlY;
import p000X.C29X;
import p000X.C29Y;
import p000X.C41681s6;
import p000X.C45761zk;
import p000X.EnumC34141dR;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC21972AdV;
import p000X.InterfaceC21975AdY;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class ParticipantOverflowPill extends FrameLayout implements InterfaceC21975AdY {
    public C41681s6 A00;
    public LithoView A01;
    public InterfaceC21972AdV A02;
    public C197279Ra A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParticipantOverflowPill(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        A00(context);
    }

    private final void A00(Context context) {
        AbstractC272018e.A05(147946);
        this.A03 = new C197279Ra(AbstractC175878It.A01(this, "ParticipantOverflowPill"), context);
        this.A00 = AbstractC22352AkD.A0L(context);
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        ADS ads = (ADS) interfaceC21880Abz;
        C24750yX.A0G(ads, 0);
        C41681s6 c41681s6 = this.A00;
        if (c41681s6 != null) {
            FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
            C41681s6 c41681s62 = this.A00;
            if (c41681s62 != null) {
                int i = ads.A00;
                C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                String strValueOf = String.valueOf(i);
                Drawable drawableA0A = c41681s62.A0E.A0A(c45761zkA0O.A02(EnumC34141dR.A1a));
                A8B a8b = new A8B(this, 53);
                C29Y c29y = C29X.A02;
                C29X c29xA0P = AbstractC22361AkM.A0P(AbstractC165637oT.A0U(null, c41681s62.A0Q(2132030077, AnonymousClass001.A1Z(i)), 0), new C190528y9(this, 10));
                LightColorScheme lightColorSchemeA00 = LightColorScheme.A00();
                C24750yX.A0G(fbUserSessionA0G, 1);
                C24795BlY c24795BlY = new C24795BlY();
                c24795BlY.A03 = fbUserSessionA0G;
                c24795BlY.A07 = strValueOf;
                c24795BlY.A01 = drawableA0A;
                c24795BlY.A09 = true;
                c24795BlY.A08 = false;
                c24795BlY.A05 = lightColorSchemeA00;
                c24795BlY.A00 = Integer.MIN_VALUE;
                c24795BlY.A06 = null;
                c24795BlY.A02 = a8b;
                c24795BlY.A04 = c29xA0P;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                LithoView lithoView = this.A01;
                if (lithoView != null) {
                    lithoView.A11(c24795BlY);
                    return;
                }
                C41681s6 c41681s63 = this.A00;
                if (c41681s63 != null) {
                    LithoView lithoViewA03 = LithoView.A03(c24795BlY, c41681s63);
                    this.A01 = lithoViewA03;
                    addView(lithoViewA03);
                    return;
                }
            }
        }
        C24750yX.A0O("componentContext");
        throw C0RU.createAndThrow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(767580264);
        super.onAttachedToWindow();
        C197279Ra c197279Ra = this.A03;
        if (c197279Ra != null) {
            c197279Ra.A0Z(this);
            C0DX.A0C(-1706151, iA06);
        } else {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A0C(-730133649, iA06);
            throw illegalStateExceptionA0O;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(2123684253);
        C197279Ra c197279Ra = this.A03;
        if (c197279Ra == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A0C(-1732580444, iA06);
            throw illegalStateExceptionA0O;
        }
        c197279Ra.A0X();
        super.onDetachedFromWindow();
        C0DX.A0C(-1860930275, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParticipantOverflowPill(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C18P.A1I(context, attributeSet);
        A00(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParticipantOverflowPill(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C18P.A1I(context, attributeSet);
        A00(context);
    }
}
