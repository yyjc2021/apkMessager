package com.facebook.messaging.composer.edittext;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.facebook.widget.text.BetterEditTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C84713wk;

/* loaded from: classes3.dex */
public final class ComposerEditText extends BetterEditTextView {
    public boolean A00;
    public final C0M4 A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerEditText(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        C273418w c273418wA00 = C273518x.A00(65727);
        this.A01 = c273418wA00;
        setEditableFactory(new C84713wk(c273418wA00));
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        try {
            super.onDraw(canvas);
        } catch (NullPointerException e) {
            C18N.A0I(this.A01).softReport("T17243948:composeredittext_ondraw_npe", e);
            invalidate();
        }
    }

    @Override // com.facebook.widget.text.BetterEditTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(1965507514);
        C24750yX.A0G(motionEvent, 0);
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.A00 = true;
        } else if (action == 1 || action == 3) {
            this.A00 = false;
        }
        C0DX.A0B(-45260073, iA05);
        return zOnTouchEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        C24750yX.A0G(attributeSet, 2);
        C273418w c273418wA00 = C273518x.A00(65727);
        this.A01 = c273418wA00;
        setEditableFactory(new C84713wk(c273418wA00));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ComposerEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.editTextStyle);
        C24750yX.A0G(context, 1);
        C24750yX.A0G(attributeSet, 2);
    }

    public /* synthetic */ ComposerEditText(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i2 & 4) != 0 ? R.attr.editTextStyle : i);
    }
}
