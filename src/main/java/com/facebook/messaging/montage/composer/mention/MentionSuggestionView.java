package com.facebook.messaging.montage.composer.mention;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbSwitch;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC07540Bh;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36436HSr;
import p000X.C0M4;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C2SV;
import p000X.C2SW;
import p000X.C2Sd;
import p000X.C30415EMd;
import p000X.C40618JLm;
import p000X.C41681s6;
import p000X.HU6;
import p000X.IXR;
import p000X.InterfaceC44603KzN;
import p000X.KH5;

/* loaded from: classes8.dex */
public final class MentionSuggestionView extends CustomLinearLayout {
    public static final InterfaceC44603KzN A0B;
    public int A00;
    public View A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C40618JLm A05;
    public C30415EMd A06;
    public FbSwitch A07;
    public HU6 A08;
    public LithoView A09;
    public final C273418w A0A;

    static {
        C2SW c2sw = new C2SW();
        c2sw.A01 = 0;
        A0B = c2sw.ACS();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MentionSuggestionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0A = AbstractC36436HSr.A0e();
        A00();
    }

    private final void A00() {
        this.A02 = C273318u.A00(148007);
        this.A03 = C273318u.A00(99526);
        this.A04 = C273318u.A00(100812);
        A0E(C01932._name_removed__res_0x7f1e0485);
        this.A09 = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0dd7);
        this.A01 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0dd4);
        this.A07 = (FbSwitch) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0dd1);
        HU6 hu6 = new HU6(this, false);
        this.A08 = hu6;
        hu6.A04(new KH5(this));
    }

    public static final void A01(FbUserSession fbUserSession, MentionSuggestionView mentionSuggestionView, ImmutableList immutableList) {
        LithoView lithoView = mentionSuggestionView.A09;
        if (lithoView != null) {
            C41681s6 c41681s6 = lithoView.A0A;
            C2Sd c2SdA05 = C2SV.A05(c41681s6);
            c2SdA05.A2Y(A0B);
            C24750yX.A0F(c41681s6);
            AbstractC22352AkD.A1I(c41681s6);
            IXR ixr = new IXR();
            ixr.A00 = fbUserSession;
            ixr.A02 = immutableList;
            ixr.A01 = mentionSuggestionView.A05;
            c2SdA05.A2W(ixr);
            c2SdA05.A0T();
            c2SdA05.A0a(96.0f);
            lithoView.A11(c2SdA05.A2N());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MentionSuggestionView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A0A = AbstractC36436HSr.A0e();
        A00();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MentionSuggestionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A0A = AbstractC36436HSr.A0e();
        A00();
    }
}
