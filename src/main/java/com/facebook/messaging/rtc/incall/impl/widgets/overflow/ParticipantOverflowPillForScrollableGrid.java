package com.facebook.messaging.rtc.incall.impl.widgets.overflow;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.Arrays;
import java.util.Locale;
import p000X.A8B;
import p000X.ADS;
import p000X.AbstractC165607oQ;
import p000X.AbstractC175878It;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C197279Ra;
import p000X.C24750yX;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC21975AdY;

/* loaded from: classes5.dex */
public final class ParticipantOverflowPillForScrollableGrid extends LinearLayout implements InterfaceC21975AdY {
    public View A00;
    public ImageView A01;
    public TextView A02;
    public C197279Ra A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParticipantOverflowPillForScrollableGrid(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        A00();
    }

    private final void A00() {
        AbstractC272018e.A05(147946);
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(this, "ParticipantOverflowPillForScrollableGrid");
        Context context = getContext();
        this.A03 = new C197279Ra(fbUserSessionA01, context);
        View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e05ef, this);
        this.A00 = viewInflate;
        if (viewInflate != null) {
            A8B.A01(viewInflate, this, 54);
            View view = this.A00;
            if (view != null) {
                this.A02 = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b109b);
                View view2 = this.A00;
                if (view2 != null) {
                    this.A01 = (ImageView) view2.requireViewById(R.id._name_removed__res_0x7f0b109c);
                    return;
                }
            }
        }
        C24750yX.A0O("rootView");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        String str;
        ADS ads = (ADS) interfaceC21880Abz;
        C24750yX.A0G(ads, 0);
        View view = this.A00;
        if (view == null) {
            str = "rootView";
        } else {
            Context context = getContext();
            Integer numValueOf = Integer.valueOf(ads.A00);
            view.setContentDescription(C18O.A0f(context, numValueOf, 2132030077));
            TextView textView = this.A02;
            if (textView == null) {
                str = "participantCount";
            } else {
                textView.setText(C18N.A0x(Locale.getDefault(), "%d", Arrays.copyOf(new Object[]{numValueOf}, 1)));
                ImageView imageView = this.A01;
                if (imageView != null) {
                    imageView.setImageResource(ads.A01);
                    return;
                }
                str = "participantIcon";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(-180750730);
        super.onAttachedToWindow();
        C197279Ra c197279Ra = this.A03;
        if (c197279Ra != null) {
            c197279Ra.A0Z(this);
            C0DX.A0C(96978623, iA06);
        } else {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A0C(676983330, iA06);
            throw illegalStateExceptionA0O;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1524739163);
        C197279Ra c197279Ra = this.A03;
        if (c197279Ra == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A0C(192019626, iA06);
            throw illegalStateExceptionA0O;
        }
        c197279Ra.A0X();
        super.onDetachedFromWindow();
        C0DX.A0C(127049955, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParticipantOverflowPillForScrollableGrid(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A00();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParticipantOverflowPillForScrollableGrid(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        A00();
    }
}
