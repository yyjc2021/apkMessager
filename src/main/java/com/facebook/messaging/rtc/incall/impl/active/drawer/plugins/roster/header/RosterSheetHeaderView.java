package com.facebook.messaging.rtc.incall.impl.active.drawer.plugins.roster.header;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import p000X.A8B;
import p000X.ADV;
import p000X.AbstractC165627oS;
import p000X.AbstractC175878It;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass209;
import p000X.BZC;
import p000X.C0DX;
import p000X.C18P;
import p000X.C197349Rh;
import p000X.C24750yX;
import p000X.C25466Bx4;
import p000X.C273318u;
import p000X.C8J1;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC22318Ajf;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class RosterSheetHeaderView extends LithoView implements InterfaceC22318Ajf {
    public C197349Rh A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RosterSheetHeaderView(Context context) {
        super(context, (AttributeSet) null);
        C24750yX.A0G(context, 1);
        AbstractC165627oS.A1J(new AnonymousClass209(((LithoView) this).A0A), this, false);
        this.A00 = A05();
    }

    private final C197349Rh A05() {
        AbstractC272018e.A05(147928);
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(this, "RosterSheetHeaderView");
        String strA01 = C8J1.A01(this);
        Context context = getContext();
        C18P.A1J(fbUserSessionA01, context);
        C197349Rh c197349Rh = new C197349Rh(strA01);
        c197349Rh.A01 = fbUserSessionA01;
        c197349Rh.A00 = context;
        c197349Rh.A03 = C273318u.A01(context, 82048);
        c197349Rh.A02 = C273318u.A01(context, 67836);
        c197349Rh.A06 = AbstractC29061Hl.A00(context, fbUserSessionA01, 65713);
        c197349Rh.A05 = C273318u.A01(context, 66848);
        c197349Rh.A04 = C273318u.A01(context, 68171);
        c197349Rh.A07 = AbstractC29061Hl.A00(context, fbUserSessionA01, 66479);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c197349Rh;
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        ADV adv = (ADV) interfaceC21880Abz;
        C24750yX.A0G(adv, 0);
        Context context = getContext();
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
        BZC bzcA05 = C25466Bx4.A05(((LithoView) this).A0A);
        bzcA05.A2P(fbUserSessionA0M);
        bzcA05.A2Q(adv.A00);
        bzcA05.A01.A08 = adv.A01;
        if (adv.A02) {
            String string = context.getString(2132032321);
            C25466Bx4 c25466Bx4 = bzcA05.A01;
            c25466Bx4.A05 = string;
            c25466Bx4.A01 = A8B.A00(this, 32);
        }
        A10(bzcA05.A2N());
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(-266064755);
        super.onAttachedToWindow();
        this.A00.A0Z(this);
        C0DX.A0C(-2055235223, iA06);
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-625810722);
        this.A00.A0X();
        super.onDetachedFromWindow();
        C0DX.A0C(-2041471307, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RosterSheetHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C18P.A1I(context, attributeSet);
        AbstractC165627oS.A1J(new AnonymousClass209(((LithoView) this).A0A), this, false);
        this.A00 = A05();
    }
}
