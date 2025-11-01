package com.facebook.primitive.textinput;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.EditText;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes6.dex */
public final class TextInputViewForMeasure extends EditText {
    public TextInputViewForMeasure(Context context) {
        super(context, null);
    }

    @Override // android.view.View
    public void invalidate() {
    }

    @Override // android.view.View
    public void requestLayout() {
    }

    public TextInputViewForMeasure(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public /* synthetic */ TextInputViewForMeasure(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        super(context, null);
    }
}
