package com.facebook.messaging.composer.triggers.mentions;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.AutoMeasureLinearLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.recyclerview.ContentWrappingLinearLayoutManager;
import com.google.common.base.Preconditions;
import p000X.AbstractC07540Bh;
import p000X.AbstractC272018e;
import p000X.C24750yX;
import p000X.C37509Hs4;

/* loaded from: classes8.dex */
public class MentionsSearchResultsView extends CustomFrameLayout {
    public C37509Hs4 A00;
    public LinearLayoutManager A01;
    public RecyclerView A02;

    public MentionsSearchResultsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00(context);
    }

    private void A00(Context context) {
        this.A00 = (C37509Hs4) AbstractC272018e.A07(context, 115469);
        A0T(C01932._name_removed__res_0x7f1e0404);
        this.A02 = (RecyclerView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b130d);
        C24750yX.A0G(context, 1);
        ContentWrappingLinearLayoutManager contentWrappingLinearLayoutManager = new ContentWrappingLinearLayoutManager(context);
        ((AutoMeasureLinearLayoutManager) contentWrappingLinearLayoutManager).A00 = true;
        this.A01 = contentWrappingLinearLayoutManager;
        contentWrappingLinearLayoutManager.A1y(1);
        this.A02.A1G(this.A01);
        RecyclerView recyclerView = this.A02;
        C37509Hs4 c37509Hs4 = this.A00;
        Preconditions.checkNotNull(c37509Hs4);
        recyclerView.A19(c37509Hs4);
    }

    public MentionsSearchResultsView(Context context) {
        super(context);
        A00(context);
    }

    public MentionsSearchResultsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00(context);
    }
}
