package com.facebook.messaging.rtc.incall.impl.widgets;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.impl.widgets.EndedCallButtonsView;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbButton;
import p000X.AbstractC165607oQ;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass473;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C187138rF;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C8N9;
import p000X.C98Y;
import p000X.InterfaceC21946Ad5;

/* loaded from: classes5.dex */
public final class EndedCallButtonsView extends LinearLayout {
    public C98Y A00;
    public FbButton A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C0K4 A05;
    public final InterfaceC21946Ad5 A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EndedCallButtonsView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A02 = C273318u.A00(67833);
        this.A05 = C187138rF.A00(C0RG.A0C, this, 46);
        this.A03 = AbstractC165607oQ.A0M();
        this.A04 = C273318u.A01(AbstractC93734aB.A0B(this), 69059);
        this.A06 = new InterfaceC21946Ad5() { // from class: X.98X
            @Override // p000X.InterfaceC21946Ad5
            public void CUF(boolean z) {
                EndedCallButtonsView endedCallButtonsView = this.A00;
                FbButton fbButton = (FbButton) endedCallButtonsView.findViewById(R.id._name_removed__res_0x7f0b00d3);
                endedCallButtonsView.A01 = fbButton;
                if (fbButton != null) {
                    if (z) {
                        C273418w.A0G(endedCallButtonsView.A02);
                        C1BN.A0A();
                        if (C18N.A1X(C1CO.A08(), 36313570531810664L)) {
                            fbButton.setVisibility(0);
                            fbButton.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, AbstractC36561HYo.A00(AbstractC165607oQ.A08(endedCallButtonsView), C01903.after_hour_close_button_background, AbstractC165617oR.A0D(endedCallButtonsView.A03).A04(EnumC34131dQ.A2L)), (Drawable) null, (Drawable) null);
                            A8B.A01(fbButton, endedCallButtonsView, 52);
                            return;
                        }
                    }
                    fbButton.setVisibility(8);
                }
            }
        };
        A00(AbstractC165607oQ.A0C(this.A05), context);
    }

    private final void A00(FbUserSession fbUserSession, Context context) {
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e01d4, this);
        C8N9 c8n9 = (C8N9) AbstractC29061Hl.A06(fbUserSession, 66039);
        InterfaceC21946Ad5 interfaceC21946Ad5 = this.A06;
        C24750yX.A0G(interfaceC21946Ad5, 0);
        c8n9.A02.add(interfaceC21946Ad5);
        FbButton fbButton = (FbButton) findViewById(R.id._name_removed__res_0x7f0b00d3);
        this.A01 = fbButton;
        if (fbButton != null) {
            fbButton.setVisibility(8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(524799632);
        C8N9 c8n9 = (C8N9) AbstractC29061Hl.A06((AnonymousClass473) this.A05.getValue(), 66039);
        InterfaceC21946Ad5 interfaceC21946Ad5 = this.A06;
        C24750yX.A0G(interfaceC21946Ad5, 0);
        c8n9.A02.remove(interfaceC21946Ad5);
        super.onDetachedFromWindow();
        C0DX.A0C(-827010374, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EndedCallButtonsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A02 = C273318u.A00(67833);
        this.A05 = C187138rF.A00(C0RG.A0C, this, 46);
        this.A03 = AbstractC165607oQ.A0M();
        this.A04 = C273318u.A01(AbstractC93734aB.A0B(this), 69059);
        this.A06 = new InterfaceC21946Ad5() { // from class: X.98X
            @Override // p000X.InterfaceC21946Ad5
            public void CUF(boolean z) {
                EndedCallButtonsView endedCallButtonsView = this.A00;
                FbButton fbButton = (FbButton) endedCallButtonsView.findViewById(R.id._name_removed__res_0x7f0b00d3);
                endedCallButtonsView.A01 = fbButton;
                if (fbButton != null) {
                    if (z) {
                        C273418w.A0G(endedCallButtonsView.A02);
                        C1BN.A0A();
                        if (C18N.A1X(C1CO.A08(), 36313570531810664L)) {
                            fbButton.setVisibility(0);
                            fbButton.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, AbstractC36561HYo.A00(AbstractC165607oQ.A08(endedCallButtonsView), C01903.after_hour_close_button_background, AbstractC165617oR.A0D(endedCallButtonsView.A03).A04(EnumC34131dQ.A2L)), (Drawable) null, (Drawable) null);
                            A8B.A01(fbButton, endedCallButtonsView, 52);
                            return;
                        }
                    }
                    fbButton.setVisibility(8);
                }
            }
        };
        A00(AbstractC165607oQ.A0C(this.A05), context);
    }
}
