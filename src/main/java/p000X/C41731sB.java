package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* renamed from: X.1sB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C41731sB {
    public final Context A00;
    public final Resources.Theme A01;
    public final Resources A02;
    public final AbstractC41691s7 A03;

    public C41731sB(Context context, AbstractC41691s7 abstractC41691s7) {
        C24750yX.A0G(abstractC41691s7, 2);
        this.A00 = context;
        this.A03 = abstractC41691s7;
        Resources resources = context.getResources();
        C24750yX.A0C(resources);
        this.A02 = resources;
        Resources.Theme theme = context.getTheme();
        C24750yX.A0C(theme);
        this.A01 = theme;
    }

    public final float A00(int i) {
        return i / this.A02.getDisplayMetrics().density;
    }

    public int A01(float f) {
        return C27L.A00(f * this.A02.getDisplayMetrics().density);
    }

    public int A02(float f) {
        return C27L.A00(f * this.A02.getDisplayMetrics().scaledDensity);
    }

    public final int A03(int i) {
        if (i == 0) {
            return 0;
        }
        AbstractC41691s7 abstractC41691s7 = this.A03;
        Number number = (Number) ((C41711s9) abstractC41691s7).A00.A03(Integer.valueOf(i));
        if (number != null) {
            return number.intValue();
        }
        int color = this.A00.getColor(i);
        abstractC41691s7.A00(i, Integer.valueOf(color));
        return color;
    }

    public final int A04(int i) {
        TypedArray typedArrayObtainStyledAttributes = this.A01.obtainStyledAttributes(new int[]{i});
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        try {
            return typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final int A05(int i) throws Resources.NotFoundException {
        if (i == 0) {
            return 0;
        }
        AbstractC41691s7 abstractC41691s7 = this.A03;
        Number number = (Number) ((C41711s9) abstractC41691s7).A00.A03(Integer.valueOf(i));
        if (number != null) {
            return number.intValue();
        }
        int dimensionPixelSize = this.A02.getDimensionPixelSize(i);
        abstractC41691s7.A00(i, Integer.valueOf(dimensionPixelSize));
        return dimensionPixelSize;
    }

    public final int A06(int i) throws Resources.NotFoundException {
        AbstractC41691s7 abstractC41691s7 = this.A03;
        Number number = (Number) ((C41711s9) abstractC41691s7).A00.A03(Integer.valueOf(i));
        if (number != null) {
            return number.intValue();
        }
        int integer = this.A02.getInteger(i);
        abstractC41691s7.A00(i, Integer.valueOf(integer));
        return integer;
    }

    public final int A07(int i) {
        TypedArray typedArrayObtainStyledAttributes = this.A01.obtainStyledAttributes(new int[]{i});
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        try {
            return typedArrayObtainStyledAttributes.getResourceId(0, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final int A08(int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = this.A01.obtainStyledAttributes(new int[]{i});
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        try {
            return typedArrayObtainStyledAttributes.getColor(0, A03(i2));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final Drawable A09(int i) {
        TypedArray typedArrayObtainStyledAttributes = this.A01.obtainStyledAttributes(new int[]{i});
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        try {
            return A0A(typedArrayObtainStyledAttributes.getResourceId(0, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final Drawable A0A(int i) {
        if (i == 0) {
            return null;
        }
        return this.A00.getDrawable(i);
    }

    public final CharSequence A0B(int i) {
        if (i == 0) {
            return null;
        }
        AbstractC41691s7 abstractC41691s7 = this.A03;
        CharSequence charSequence = (CharSequence) ((C41711s9) abstractC41691s7).A00.A03(Integer.valueOf(i));
        if (charSequence != null) {
            return charSequence;
        }
        CharSequence text = this.A02.getText(i);
        C24750yX.A0C(text);
        abstractC41691s7.A00(i, text);
        return text;
    }

    public final String A0C(int i) {
        if (i == 0) {
            return null;
        }
        AbstractC41691s7 abstractC41691s7 = this.A03;
        String str = (String) ((C41711s9) abstractC41691s7).A00.A03(Integer.valueOf(i));
        if (str != null) {
            return str;
        }
        String string = this.A02.getString(i);
        C24750yX.A0C(string);
        abstractC41691s7.A00(i, string);
        return string;
    }

    public final String A0D(int i, Object... objArr) {
        C24750yX.A0G(objArr, 1);
        if (i != 0) {
            return this.A02.getString(i, Arrays.copyOf(objArr, objArr.length));
        }
        return null;
    }
}
