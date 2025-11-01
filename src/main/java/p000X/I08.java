package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* loaded from: classes8.dex */
public final class I08 extends C37245Hlf {
    public Integer A00;

    public I08(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A00 = C0RG.A0N;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0N);
        this.A00 = C0RG.A00(4)[typedArrayObtainStyledAttributes.getInt(0, 3)];
        typedArrayObtainStyledAttributes.recycle();
    }
}
