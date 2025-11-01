package com.facebook.messaging.livelocation.xma;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.xma.p073ui.XMALinearLayout;
import com.facebook.orca.R;
import com.facebook.resources.p103ui.FbTextView;
import p000X.A8B;
import p000X.AbstractC07540Bh;
import p000X.AbstractC272018e;
import p000X.C0DX;
import p000X.C205719pO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C56862gg;
import p000X.C5R1;

/* loaded from: classes5.dex */
public final class LiveLocationInactiveXMAView extends XMALinearLayout {
    public Context A00;
    public C205719pO A01;
    public FbTextView A02;
    public FbTextView A03;
    public final C56862gg A04;
    public final C5R1 A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLocationInactiveXMAView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A05 = (C5R1) C272118f.A01(66644);
        this.A04 = (C56862gg) C272118f.A01(65554);
        A00();
    }

    private final void A00() {
        this.A00 = FbInjector.A00();
        this.A01 = (C205719pO) AbstractC272018e.A05(69551);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1726819627);
        super.onAttachedToWindow();
        getLayoutParams().width = this.A05.A04();
        C0DX.A0C(1169010940, iA06);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        int iA06 = C0DX.A06(646753146);
        super.onFinishInflate();
        this.A03 = (FbTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1707);
        this.A02 = (FbTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b15d0);
        setOnClickListener(A8B.A00(this, 18));
        C0DX.A0C(-54232996, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLocationInactiveXMAView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A05 = (C5R1) C272118f.A01(66644);
        this.A04 = (C56862gg) C272118f.A01(65554);
        A00();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLocationInactiveXMAView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A05 = (C5R1) C272118f.A01(66644);
        this.A04 = (C56862gg) C272118f.A01(65554);
        A00();
    }
}
