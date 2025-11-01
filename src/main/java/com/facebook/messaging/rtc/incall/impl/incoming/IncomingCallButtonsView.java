package com.facebook.messaging.rtc.incall.impl.incoming;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.shared.widgets.OutlinedFbButton;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbButton;
import p000X.A8B;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC175878It;
import p000X.AbstractC189448wA;
import p000X.AbstractC29061Hl;
import p000X.AbstractC36561HYo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C187038r2;
import p000X.C18N;
import p000X.C1928197v;
import p000X.C197679Ty;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C40531pn;
import p000X.C45761zk;
import p000X.C49W;
import p000X.C8J0;
import p000X.C8J1;
import p000X.EnumC34131dQ;
import p000X.InterfaceC22168Agw;

/* loaded from: classes5.dex */
public final class IncomingCallButtonsView extends LinearLayout implements InterfaceC22168Agw {
    public C1928197v A00;
    public boolean A01;
    public ViewStub A02;
    public ViewStub A03;
    public ViewStub A04;
    public FbButton A05;
    public FbButton A06;
    public FbButton A07;
    public boolean A08;
    public final C273418w A09;
    public final FbUserSession A0A;
    public final C49W A0B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncomingCallButtonsView(Context context) throws Resources.NotFoundException {
        super(context);
        C24750yX.A0G(context, 1);
        this.A09 = AbstractC29061Hl.A02(AbstractC175878It.A01(this, "IncomingCallButtonsView"), 66850);
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(this, "IncomingCallButtonsView");
        this.A0A = fbUserSessionA01;
        this.A0B = AbstractC165627oS.A0w(fbUserSessionA01);
        A01(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00() throws Resources.NotFoundException {
        boolean z;
        String strA00 = C8J1.A00(this);
        int i = 0;
        if (strA00 != null) {
            z = AbstractC189448wA.A00(AbstractC165627oS.A0r(strA00)) instanceof C197679Ty;
        }
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        if (z) {
            i = C01903.m4_incoming_call_control_button_black_60;
        } else if (((C40531pn) this.A0B).A0Q) {
            i = C01903.m4_incoming_call_control_button_white_12;
        }
        if (z) {
            FbButton fbButton = this.A05;
            if (fbButton == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Context context = getContext();
            fbButton.setText(context.getString(2132030635));
            FbButton fbButton2 = this.A06;
            if (fbButton2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            fbButton2.setText(context.getString(2132030636));
        }
        if (i == 0) {
            i = C01903.m4_incoming_call_control_button_red;
        }
        EnumC34131dQ enumC34131dQ = this.A01 ? EnumC34131dQ.A1U : EnumC34131dQ.A5X;
        Resources resources = getResources();
        C24750yX.A0C(resources);
        Drawable drawableA00 = AbstractC36561HYo.A00(resources, C01903.m4_incoming_call_control_button_green, c45761zkA0O.A04(enumC34131dQ));
        Drawable drawableA002 = AbstractC36561HYo.A00(resources, i, c45761zkA0O.A00());
        FbButton fbButton3 = this.A05;
        if (fbButton3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        fbButton3.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawableA00, (Drawable) null, (Drawable) null);
        FbButton fbButton4 = this.A06;
        if (fbButton4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        fbButton4.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawableA002, (Drawable) null, (Drawable) null);
        if (C18N.A1X(C187038r2.A00(), 36326610051292332L)) {
            Drawable drawableA003 = AbstractC36561HYo.A00(resources, C01903.m4_incoming_call_control_button_black_60, c45761zkA0O.A04(EnumC34131dQ.A50));
            FbButton fbButton5 = this.A07;
            if (fbButton5 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            fbButton5.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawableA003, (Drawable) null, (Drawable) null);
        }
    }

    private final void A01(Context context) throws Resources.NotFoundException {
        String string;
        boolean zA1X = C18N.A1X(C187038r2.A00(), 36326610051292332L);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (zA1X) {
            layoutInflaterFrom.inflate(C01932._name_removed__res_0x7f1e02b3, this);
            this.A04 = (ViewStub) requireViewById(R.id._name_removed__res_0x7f0b143f);
        } else {
            layoutInflaterFrom.inflate(C01932._name_removed__res_0x7f1e02b4, this);
        }
        this.A02 = (ViewStub) requireViewById(R.id._name_removed__res_0x7f0b0121);
        this.A03 = (ViewStub) requireViewById(R.id._name_removed__res_0x7f0b0676);
        boolean zA05 = ((C8J0) C273418w.A0D(this.A09)).A05();
        ViewStub viewStub = this.A02;
        if (zA05) {
            if (viewStub == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            viewStub.setLayoutResource(C01932._name_removed__res_0x7f1e0069);
            ViewStub viewStub2 = this.A03;
            if (viewStub2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            viewStub2.setLayoutResource(C01932._name_removed__res_0x7f1e0186);
            ViewStub viewStub3 = this.A02;
            if (viewStub3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            View viewInflate = viewStub3.inflate();
            C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.messaging.rtc.incall.shared.widgets.OutlinedFbButton");
            this.A05 = (FbButton) viewInflate;
            ViewStub viewStub4 = this.A03;
            if (viewStub4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            View viewInflate2 = viewStub4.inflate();
            C24750yX.A0K(viewInflate2, "null cannot be cast to non-null type com.facebook.messaging.rtc.incall.shared.widgets.OutlinedFbButton");
            this.A06 = (FbButton) viewInflate2;
            FbButton fbButton = this.A05;
            if (fbButton == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            A02((OutlinedFbButton) fbButton);
            FbButton fbButton2 = this.A06;
            if (fbButton2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            A02((OutlinedFbButton) fbButton2);
            if (zA1X) {
                ViewStub viewStub5 = this.A04;
                if (viewStub5 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                viewStub5.setLayoutResource(C01932._name_removed__res_0x7f1e0714);
                ViewStub viewStub6 = this.A04;
                if (viewStub6 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                View viewInflate3 = viewStub6.inflate();
                C24750yX.A0K(viewInflate3, "null cannot be cast to non-null type com.facebook.messaging.rtc.incall.shared.widgets.OutlinedFbButton");
                OutlinedFbButton outlinedFbButton = (OutlinedFbButton) viewInflate3;
                this.A07 = outlinedFbButton;
                if (outlinedFbButton == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                A02(outlinedFbButton);
            }
        } else {
            if (viewStub == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            viewStub.setLayoutResource(C01932._name_removed__res_0x7f1e0068);
            ViewStub viewStub7 = this.A03;
            if (viewStub7 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            viewStub7.setLayoutResource(C01932._name_removed__res_0x7f1e0185);
            ViewStub viewStub8 = this.A02;
            if (viewStub8 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            View viewInflate4 = viewStub8.inflate();
            C24750yX.A0K(viewInflate4, "null cannot be cast to non-null type com.facebook.resources.ui.FbButton");
            this.A05 = (FbButton) viewInflate4;
            ViewStub viewStub9 = this.A03;
            if (viewStub9 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            View viewInflate5 = viewStub9.inflate();
            C24750yX.A0K(viewInflate5, "null cannot be cast to non-null type com.facebook.resources.ui.FbButton");
            this.A06 = (FbButton) viewInflate5;
            if (zA1X) {
                ViewStub viewStub10 = this.A04;
                if (viewStub10 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                viewStub10.setLayoutResource(C01932._name_removed__res_0x7f1e0713);
                ViewStub viewStub11 = this.A04;
                if (viewStub11 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                View viewInflate6 = viewStub11.inflate();
                C24750yX.A0K(viewInflate6, "null cannot be cast to non-null type com.facebook.resources.ui.FbButton");
                this.A07 = (FbButton) viewInflate6;
            }
        }
        if (((C40531pn) this.A0B).A0Q && (string = context.getString(2132023829)) != null) {
            FbButton fbButton3 = this.A05;
            if (fbButton3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            fbButton3.setText(string);
        }
        A00();
        FbButton fbButton4 = this.A05;
        if (fbButton4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        A8B.A01(fbButton4, this, 49);
        FbButton fbButton5 = this.A06;
        if (fbButton5 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        A8B.A01(fbButton5, this, 50);
        if (zA1X) {
            FbButton fbButton6 = this.A07;
            if (fbButton6 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            A8B.A01(fbButton6, this, 51);
        }
    }

    private final void A02(OutlinedFbButton outlinedFbButton) {
        C0M4 c0m4 = this.A09.A00;
        float fA02 = ((C8J0) c0m4.get()).A02();
        int iA04 = ((C8J0) c0m4.get()).A04();
        float fA01 = ((C8J0) c0m4.get()).A01();
        int iA01 = AbstractC165617oR.A01(((C8J0) c0m4.get()).A03());
        outlinedFbButton.D2N(fA02);
        outlinedFbButton.D2M(iA04);
        AbstractC165627oS.A1C(outlinedFbButton, fA01, iA01);
    }

    @Override // p000X.InterfaceC22168Agw
    public void D0m(C1928197v c1928197v) {
        this.A00 = c1928197v;
    }

    @Override // p000X.InterfaceC22168Agw
    public void D3F(boolean z) throws Resources.NotFoundException {
        if (this.A08 != z) {
            this.A08 = z;
            A00();
        }
    }

    @Override // p000X.InterfaceC22168Agw
    public void D6A(boolean z) throws Resources.NotFoundException {
        if (this.A01 != z) {
            this.A01 = z;
            A00();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncomingCallButtonsView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A09 = AbstractC29061Hl.A02(AbstractC175878It.A01(this, "IncomingCallButtonsView"), 66850);
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(this, "IncomingCallButtonsView");
        this.A0A = fbUserSessionA01;
        this.A0B = AbstractC165627oS.A0w(fbUserSessionA01);
        A01(context);
    }
}
