package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* renamed from: X.Hlf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C37245Hlf extends ViewGroup.MarginLayoutParams {
    public int A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37245Hlf(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A00 = -1;
        TypedArray typedArrayA0H = AbstractC36436HSr.A0H(context, attributeSet, AbstractC43441vY.A1Z);
        this.A03 = typedArrayA0H.getBoolean(3, false);
        this.A02 = typedArrayA0H.getBoolean(2, false);
        this.A01 = typedArrayA0H.getBoolean(1, false);
        this.A00 = typedArrayA0H.getInt(0, -1);
        typedArrayA0H.recycle();
    }
}
