package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;

/* renamed from: X.527, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass527 {
    public int A00 = 0;
    public final ImageView A01;

    public AnonymousClass527(ImageView imageView) {
        this.A01 = imageView;
    }

    public void A00() {
        Drawable drawable = this.A01.getDrawable();
        if (drawable != null) {
            AnonymousClass521.A02(drawable);
        }
    }

    public void A01(int i) {
        Drawable drawableA05;
        ImageView imageView = this.A01;
        if (i != 0) {
            drawableA05 = C1072551z.A01().A05(imageView.getContext(), i);
            if (drawableA05 != null) {
                AnonymousClass521.A02(drawableA05);
            }
        } else {
            drawableA05 = null;
        }
        imageView.setImageDrawable(drawableA05);
        A00();
    }

    public void A02(AttributeSet attributeSet, int i) {
        ImageView imageView = this.A01;
        Context context = imageView.getContext();
        int[] iArr = AbstractC1072351x.A05;
        C1072451y c1072451y = new C1072451y(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
        TypedArray typedArray = c1072451y.A02;
        C0AH.A07(context, typedArray, attributeSet, imageView, iArr, i, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable != null) {
                AnonymousClass521.A02(drawable);
            } else {
                int resourceId = typedArray.getResourceId(1, -1);
                if (resourceId != -1 && (drawable = C1072551z.A01().A05(context, resourceId)) != null) {
                    imageView.setImageDrawable(drawable);
                    AnonymousClass521.A02(drawable);
                }
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(c1072451y.A00(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(AnonymousClass521.A00(null, typedArray.getInt(3, -1)));
            }
        } finally {
            typedArray.recycle();
        }
    }
}
