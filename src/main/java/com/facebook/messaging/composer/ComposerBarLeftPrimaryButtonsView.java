package com.facebook.messaging.composer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C2KC;
import p000X.C45761zk;
import p000X.EnumC34131dQ;
import p000X.EnumC45771zl;

/* loaded from: classes3.dex */
public class ComposerBarLeftPrimaryButtonsView extends CustomFrameLayout {
    public ComposerActionButton A00;
    public ComposerActionButton A01;
    public ComposerActionButton A02;
    public ComposerActionButton A03;
    public Integer A04;

    public ComposerBarLeftPrimaryButtonsView(Context context) {
        super(context);
        A00(context);
    }

    private void A00(Context context) {
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0132, (ViewGroup) this, true);
        this.A03 = (ComposerActionButton) requireViewById(R.id._name_removed__res_0x7f0b0545);
        this.A00 = (ComposerActionButton) requireViewById(R.id._name_removed__res_0x7f0b053a);
        this.A02 = (ComposerActionButton) requireViewById(R.id._name_removed__res_0x7f0b053e);
        C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
        ComposerActionButton composerActionButton = this.A00;
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A2J;
        EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
        composerActionButton.setImageResource(c45761zk.A05(enumC34131dQ, enumC45771zl));
        this.A03.setImageResource(c45761zk.A05(EnumC34131dQ.A2K, enumC45771zl));
        this.A03.setRotation(45.0f);
        this.A02.setImageResource(c45761zk.A05(EnumC34131dQ.A7h, enumC45771zl));
        this.A01 = (ComposerActionButton) requireViewById(R.id._name_removed__res_0x7f0b053b);
        ComposerActionButton composerActionButton2 = this.A03;
        Integer num = C0RG.A01;
        C2KC.A01(composerActionButton2, num);
        C2KC.A01(this.A01, num);
        C2KC.A01(this.A00, num);
        C2KC.A01(this.A02, num);
    }

    @Override // android.view.View
    public void clearAnimation() {
        super.clearAnimation();
        this.A03.clearAnimation();
        this.A00.clearAnimation();
        this.A01.clearAnimation();
        ComposerActionButton composerActionButton = this.A02;
        C24750yX.A0G(composerActionButton, 0);
        composerActionButton.clearAnimation();
        composerActionButton.setRotation(0.0f);
        composerActionButton.setScaleX(1.0f);
        composerActionButton.setScaleY(1.0f);
        composerActionButton.setTranslationY(0.0f);
    }

    public ComposerBarLeftPrimaryButtonsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00(context);
    }

    public ComposerBarLeftPrimaryButtonsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00(context);
    }
}
