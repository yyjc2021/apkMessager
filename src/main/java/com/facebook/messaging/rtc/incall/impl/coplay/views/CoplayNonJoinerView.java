package com.facebook.messaging.rtc.incall.impl.coplay.views;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC1286864n;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.BOD;
import p000X.BOE;
import p000X.C0C4;
import p000X.C113595Um;
import p000X.C18N;
import p000X.C23524BBp;
import p000X.C24750yX;
import p000X.C53G;
import p000X.C8AF;
import p000X.EnumC25981CMb;
import p000X.HT4;
import p000X.HTF;

/* loaded from: classes6.dex */
public final class CoplayNonJoinerView extends RelativeLayout {
    public final LithoView A00;
    public final CallerContext A01;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoplayNonJoinerView(Context context) {
        this(context, null);
        C24750yX.A0G(context, 1);
    }

    public final void A00(C113595Um c113595Um, BOE boe) {
        BOD bodA0w;
        View viewFindViewById;
        int i;
        String strA0n;
        C24750yX.A0G(c113595Um, 1);
        if (boe == null || (bodA0w = boe.A0w()) == null || (viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b01e6)) == null) {
            return;
        }
        View viewA0G = AbstractC22353AkE.A0G(this, R.id._name_removed__res_0x7f0b0974);
        bodA0w.A0h(EnumC25981CMb.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1743567613);
        HT4 ht4A0J = C18N.A0J(bodA0w, C23524BBp.class, -291760, -1172877190);
        if (ht4A0J == null || (strA0n = ht4A0J.A0n()) == null) {
            i = 4;
        } else {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(strA0n);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            C53G c53gA0P = AbstractC165627oS.A0P();
            ((HTF) c53gA0P).A07 = C8AF.A01(c113595Um.A07(), c113595Um.A05());
            AbstractC1286864n.A01(uriA04, viewFindViewById, AbstractC22352AkD.A0G(c53gA0P), this.A01);
            i = 0;
        }
        viewFindViewById.setVisibility(i);
        viewA0G.setVisibility(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoplayNonJoinerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A01 = CallerContext.A0B("CoplayNonJoinerView");
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e015b, this);
        this.A00 = AbstractC22352AkD.A0R(this, R.id._name_removed__res_0x7f0b0f72);
        setBackground(getContext().getDrawable(C01903.coplay_gradient_background));
    }

    public /* synthetic */ CoplayNonJoinerView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i));
    }
}
