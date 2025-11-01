package com.facebook.messaging.rtc.incall.shared.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.TextView;
import com.facebook.widget.text.BetterTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.C175898Ix;
import p000X.C190528y9;
import p000X.C24750yX;
import p000X.InterfaceC22111Aft;

/* loaded from: classes5.dex */
public final class OutlinedBetterTextView extends BetterTextView implements InterfaceC22111Aft {
    public final C175898Ix A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OutlinedBetterTextView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    @Override // p000X.InterfaceC22111Aft
    public void D2M(int i) {
        this.A00.A01(i);
    }

    @Override // p000X.InterfaceC22111Aft
    public void D2N(float f) {
        C175898Ix c175898Ix = this.A00;
        c175898Ix.A00 = f;
        TextView textView = c175898Ix.A02;
        textView.invalidate();
        textView.requestLayout();
    }

    @Override // com.facebook.widget.text.BetterTextView, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        this.A00.A02(canvas, new C190528y9(this, 19));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutlinedBetterTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A00 = new C175898Ix(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OutlinedBetterTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ OutlinedBetterTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
