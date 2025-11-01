package com.facebook.messaging.common.p034ui.widgets.text;

import android.content.Context;
import android.util.AttributeSet;
import p000X.AbstractC36437HSs;
import p000X.C42689KHh;
import p000X.HVJ;
import p000X.J53;

/* loaded from: classes8.dex */
public class RowReceiptTextView extends HVJ {
    public C42689KHh A00;

    public RowReceiptTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A00 = (C42689KHh) AbstractC36437HSs.A0z(this, 114854);
    }

    @Override // p000X.HVJ
    public /* bridge */ /* synthetic */ CharSequence A06(Object obj) {
        String str = ((J53) obj).A01;
        return str == null ? super.getContentDescription() : str;
    }

    public RowReceiptTextView(Context context) {
        super(context, null, 0);
        this.A00 = (C42689KHh) AbstractC36437HSs.A0z(this, 114854);
    }

    public RowReceiptTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.A00 = (C42689KHh) AbstractC36437HSs.A0z(this, 114854);
    }
}
