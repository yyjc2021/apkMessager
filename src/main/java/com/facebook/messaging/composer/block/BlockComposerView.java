package com.facebook.messaging.composer.block;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import p000X.AbstractC165607oQ;
import p000X.AbstractC272018e;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C157247Zb;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C34356GJr;
import p000X.C4MP;
import p000X.ECG;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class BlockComposerView extends CustomFrameLayout {
    public TextView A00;
    public C0M4 A01;
    public C157247Zb A02;
    public C0M4 A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlockComposerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C18P.A1I(context, attributeSet);
        A00();
    }

    private final void A00() {
        this.A03 = C273318u.A00(65544);
        this.A01 = AbstractC165607oQ.A0Q();
        A0T(C01932._name_removed__res_0x7f1e0554);
        this.A00 = ECG.A08(this, R.id._name_removed__res_0x7f0b0262);
    }

    public static final void A01(BlockComposerView blockComposerView) {
        if (blockComposerView.A02 == null) {
            C0M4 c0m4 = blockComposerView.A03;
            if (c0m4 == null) {
                C24750yX.A0O("blockComposerViewParamsFactoryProvider");
                throw C0RU.createAndThrow();
            }
            C4MP c4mp = (C4MP) c0m4.get();
            Context context = blockComposerView.getContext();
            AbstractC272018e.A0F(c4mp);
            try {
                C24750yX.A0G(context, 1);
                C271918d c271918dA00 = C271918d.A00(100598);
                AbstractC272018e.A0D();
                String strA0t = C18N.A0t(context, 2132029660);
                C34356GJr c34356GJr = (C34356GJr) c271918dA00.get();
                C273418w.A0G(c34356GJr.A00);
                Uri uriA00 = C34356GJr.A00(c34356GJr, "/help/messenger-app/1723537124537415");
                C157247Zb c157247Zb = new C157247Zb();
                c157247Zb.A04 = strA0t;
                c157247Zb.A01 = C01872._name_removed__res_0x7f180003;
                c157247Zb.A00 = C01872._name_removed__res_0x7f1802a5;
                c157247Zb.A02 = 2132029661;
                c157247Zb.A03 = uriA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                blockComposerView.A02 = c157247Zb;
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlockComposerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C18P.A1I(context, attributeSet);
        A00();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlockComposerView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        A00();
    }
}
