package com.facebook.messaging.composer.quickreply;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.text.BetterTextView;
import p000X.AbstractC07540Bh;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165617oR;
import p000X.AbstractC93754aD;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C29V;
import p000X.C2H9;
import p000X.C2HE;
import p000X.C41681s6;
import p000X.U9Q;

/* loaded from: classes5.dex */
public final class QuickReplyContainerView extends CustomFrameLayout {
    public RecyclerView A00;
    public LithoView A01;
    public FbLinearLayout A02;
    public BetterTextView A03;
    public final MigColorScheme A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickReplyContainerView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A04 = AbstractC93754aD.A0Z(getContext(), 66203);
        A01();
    }

    private final C2H9 A00(U9Q u9q, MigColorScheme migColorScheme, String str) {
        C2HE c2heA05 = C2H9.A05(new C41681s6(getContext()), 0);
        c2heA05.A2q(str);
        c2heA05.A2Z();
        c2heA05.A2p(migColorScheme);
        c2heA05.A2n(u9q);
        return c2heA05.A2N();
    }

    private final void A01() {
        ViewGroup.LayoutParams layoutParams;
        A0T(C01932._name_removed__res_0x7f1e0695);
        this.A02 = (FbLinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1270);
        this.A00 = (RecyclerView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b02b5);
        this.A03 = (BetterTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b05b2);
        this.A01 = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b02b4);
        RecyclerView recyclerView = this.A00;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        RecyclerView recyclerView2 = this.A00;
        if (recyclerView2 != null && (layoutParams = recyclerView2.getLayoutParams()) != null) {
            layoutParams.height = -1;
        }
        AbstractC165617oR.A11(this, this.A04.BHB());
    }

    public final void A0U(MigColorScheme migColorScheme, boolean z) {
        int i = 0;
        if (migColorScheme == null) {
            migColorScheme = this.A04;
        }
        AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b09d5).setVisibility(0);
        LithoView lithoView = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b09d4);
        C29V c29v = C29V.A0B;
        Context context = getContext();
        String strA0t = C18N.A0t(context, 2132031285);
        boolean zA1X = C18N.A1X(C1CO.A03(), 72340237245813343L);
        LithoView lithoView2 = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b09a3);
        if (zA1X && z) {
            lithoView.A10(A00(c29v, migColorScheme, AbstractC10760Rg.A0Z(context.getString(2132031285), ". ")));
            lithoView2.A10(A00(C29V.A07, migColorScheme, C18N.A0t(context, 2132033206)));
        } else {
            lithoView.A10(A00(c29v, migColorScheme, strA0t));
            i = 8;
        }
        lithoView2.setVisibility(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickReplyContainerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A04 = AbstractC93754aD.A0Z(getContext(), 66203);
        A01();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickReplyContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A04 = AbstractC93754aD.A0Z(getContext(), 66203);
        A01();
    }
}
