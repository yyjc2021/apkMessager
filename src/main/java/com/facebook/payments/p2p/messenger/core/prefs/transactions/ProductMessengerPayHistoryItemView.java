package com.facebook.payments.p2p.messenger.core.prefs.transactions;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22364AkP;
import p000X.C127185yz;
import p000X.C53G;
import p000X.HWR;
import p000X.InterfaceC44119KrP;
import p000X.KFJ;
import p000X.OUH;

/* loaded from: classes8.dex */
public class ProductMessengerPayHistoryItemView extends CustomLinearLayout implements OUH, CallerContextable {
    public static final CallerContext A02 = CallerContext.A06(ProductMessengerPayHistoryItemView.class);
    public Resources A00;
    public KFJ A01;

    public ProductMessengerPayHistoryItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A00 = context.getResources();
        A0E(C01932._name_removed__res_0x7f1e0677);
    }

    @Override // p000X.OUH
    public void D1L(FbUserSession fbUserSession, InterfaceC44119KrP interfaceC44119KrP) throws Resources.NotFoundException {
        this.A01 = (KFJ) interfaceC44119KrP;
        ((SimpleMessengerPayHistoryItemView) findViewById(R.id._name_removed__res_0x7f0b14a2)).A0F(this.A01.A01);
        Resources resources = this.A00;
        HWR hwr = new HWR(resources);
        C127185yz c127185yz = new C127185yz();
        c127185yz.A05 = true;
        hwr.A0E = c127185yz;
        C53G c53gA0F = AbstractC22364AkP.A0F();
        int i = this.A01.A00;
        if (i != 0) {
            Drawable drawable = resources.getDrawable(i);
            hwr.A05 = drawable;
            c53gA0F.A07(drawable);
        }
        FbDraweeView fbDraweeView = (FbDraweeView) findViewById(R.id._name_removed__res_0x7f0b1213);
        hwr.A01();
        fbDraweeView.A0D(AbstractC22352AkD.A0G(c53gA0F));
        String str = this.A01.A02;
        if (str != null) {
            fbDraweeView.A08(Uri.parse(str), A02);
        }
    }

    public ProductMessengerPayHistoryItemView(Context context) {
        this(context, null);
    }

    public ProductMessengerPayHistoryItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
