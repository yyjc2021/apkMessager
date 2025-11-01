package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.core.view.inputmethod.EditorInfoCompat;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class HVC {
    public Typeface A02;
    public boolean A03;
    public C157177Yq A04;
    public C157177Yq A05;
    public C157177Yq A06;
    public C157177Yq A07;
    public C157177Yq A08;
    public C157177Yq A09;
    public final TextView A0A;
    public final C41632Jkn A0B;
    public int A01 = 0;
    public int A00 = -1;

    public HVC(TextView textView) {
        this.A0A = textView;
        C41632Jkn c41632Jkn = new C41632Jkn();
        c41632Jkn.A03 = 0;
        c41632Jkn.A02 = -1.0f;
        c41632Jkn.A01 = -1.0f;
        c41632Jkn.A00 = -1.0f;
        c41632Jkn.A07 = new int[0];
        c41632Jkn.A06 = false;
        c41632Jkn.A05 = textView;
        c41632Jkn.A04 = textView.getContext();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = c41632Jkn;
    }

    public static Drawable A00(Context context, TypedArray typedArray, AnonymousClass525 anonymousClass525, int i) {
        Drawable drawableA05;
        int resourceId = typedArray.getResourceId(i, -1);
        if (resourceId == -1) {
            return null;
        }
        synchronized (anonymousClass525) {
            drawableA05 = anonymousClass525.A00.A05(context, resourceId);
        }
        return drawableA05;
    }

    public static C157177Yq A01(Context context, AnonymousClass525 anonymousClass525, int i) {
        ColorStateList colorStateListA03 = anonymousClass525.A03(context, i);
        if (colorStateListA03 == null) {
            return null;
        }
        C157177Yq c157177Yq = new C157177Yq();
        c157177Yq.A02 = true;
        c157177Yq.A00 = colorStateListA03;
        return c157177Yq;
    }

    private void A02(Context context, C1072451y c1072451y) throws Resources.NotFoundException {
        String string;
        Typeface typefaceCreate;
        int i = this.A01;
        TypedArray typedArray = c1072451y.A02;
        this.A01 = typedArray.getInt(2, i);
        int i2 = typedArray.getInt(11, -1);
        this.A00 = i2;
        if (i2 != -1) {
            this.A01 &= 2;
        }
        if (typedArray.hasValue(10) || typedArray.hasValue(12)) {
            this.A02 = null;
            int i3 = typedArray.hasValue(12) ? 12 : 10;
            int i4 = this.A00;
            int i5 = this.A01;
            if (!context.isRestricted()) {
                C37398Hpq c37398Hpq = new C37398Hpq(this, AbstractC93734aB.A1C(this.A0A), i4, i5);
                try {
                    int i6 = this.A01;
                    int resourceId = typedArray.getResourceId(i3, 0);
                    if (resourceId != 0) {
                        TypedValue typedValueA0g = c1072451y.A00;
                        if (typedValueA0g == null) {
                            typedValueA0g = AbstractC36435HSq.A0g();
                            c1072451y.A00 = typedValueA0g;
                        }
                        Context context2 = c1072451y.A01;
                        if (!context2.isRestricted()) {
                            Resources resources = context2.getResources();
                            resources.getValue(resourceId, typedValueA0g, true);
                            Typeface typefaceA02 = C0NA.A02(context2, resources, typedValueA0g, c37398Hpq, resourceId, i6, true, false);
                            if (typefaceA02 != null) {
                                if (this.A00 != -1) {
                                    typefaceA02 = Typeface.create(Typeface.create(typefaceA02, 0), this.A00, AnonymousClass001.A1N(this.A01 & 2));
                                }
                                this.A02 = typefaceA02;
                            }
                        }
                    }
                    this.A03 = AnonymousClass001.A1T(this.A02);
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.A02 != null || (string = typedArray.getString(i3)) == null) {
                return;
            }
            if (this.A00 != -1) {
                typefaceCreate = Typeface.create(Typeface.create(string, 0), this.A00, (this.A01 & 2) != 0);
            } else {
                typefaceCreate = Typeface.create(string, this.A01);
            }
        } else {
            if (!typedArray.hasValue(1)) {
                return;
            }
            this.A03 = false;
            int i7 = typedArray.getInt(1, 1);
            if (i7 == 1) {
                typefaceCreate = Typeface.SANS_SERIF;
            } else if (i7 == 2) {
                typefaceCreate = Typeface.SERIF;
            } else if (i7 != 3) {
                return;
            } else {
                typefaceCreate = Typeface.MONOSPACE;
            }
        }
        this.A02 = typefaceCreate;
    }

    private void A03(Drawable drawable, C157177Yq c157177Yq) {
        if (drawable == null || c157177Yq == null) {
            return;
        }
        C1072551z.A03(drawable, c157177Yq, this.A0A.getDrawableState());
    }

    public static void A04(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        EditorInfoCompat.setInitialSurroundingText(editorInfo, textView.getText());
    }

    public void A05() {
        if (this.A06 != null || this.A09 != null || this.A07 != null || this.A04 != null) {
            Drawable[] compoundDrawables = this.A0A.getCompoundDrawables();
            A03(compoundDrawables[0], this.A06);
            A03(compoundDrawables[1], this.A09);
            A03(compoundDrawables[2], this.A07);
            A03(compoundDrawables[3], this.A04);
        }
        if (this.A08 == null && this.A05 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.A0A.getCompoundDrawablesRelative();
        A03(compoundDrawablesRelative[0], this.A08);
        A03(compoundDrawablesRelative[2], this.A05);
    }

    public void A06(Context context, int i) throws Resources.NotFoundException {
        String string;
        C1072451y c1072451y = new C1072451y(context, context.obtainStyledAttributes(i, AbstractC1072351x.A0N));
        TypedArray typedArray = c1072451y.A02;
        if (typedArray.hasValue(14)) {
            this.A0A.setAllCaps(typedArray.getBoolean(14, false));
        }
        if (typedArray.hasValue(0) && typedArray.getDimensionPixelSize(0, -1) == 0) {
            this.A0A.setTextSize(0, 0.0f);
        }
        A02(context, c1072451y);
        if (typedArray.hasValue(13) && (string = typedArray.getString(13)) != null) {
            this.A0A.setFontVariationSettings(string);
        }
        typedArray.recycle();
        Typeface typeface = this.A02;
        if (typeface != null) {
            this.A0A.setTypeface(typeface, this.A01);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:354:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0442 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A07(AttributeSet attributeSet, int i) {
        String string;
        boolean z;
        String string2;
        Drawable drawableA05;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        float dimensionPixelSize3;
        int i2;
        int resourceId;
        TextView textView = this.A0A;
        Context context = textView.getContext();
        AnonymousClass525 anonymousClass525A01 = AnonymousClass525.A01();
        int[] iArr = AbstractC1072351x.A07;
        TypedArray typedArray = AbstractC36437HSs.A0b(context, attributeSet, iArr, i, 0).A02;
        boolean z2 = false;
        C0AH.A07(context, typedArray, attributeSet, textView, iArr, i, 0);
        int resourceId2 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.A06 = A01(context, anonymousClass525A01, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.A09 = A01(context, anonymousClass525A01, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.A07 = A01(context, anonymousClass525A01, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.A04 = A01(context, anonymousClass525A01, typedArray.getResourceId(2, 0));
        }
        if (typedArray.hasValue(5)) {
            this.A08 = A01(context, anonymousClass525A01, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.A05 = A01(context, anonymousClass525A01, typedArray.getResourceId(6, 0));
        }
        typedArray.recycle();
        boolean z3 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (resourceId2 != -1) {
            C1072451y c1072451y = new C1072451y(context, context.obtainStyledAttributes(resourceId2, AbstractC1072351x.A0N));
            if (!z3) {
                TypedArray typedArray2 = c1072451y.A02;
                if (typedArray2.hasValue(14)) {
                    z = typedArray2.getBoolean(14, false);
                    z2 = true;
                } else {
                    z = false;
                }
                A02(context, c1072451y);
                TypedArray typedArray3 = c1072451y.A02;
                string2 = typedArray3.hasValue(15) ? typedArray3.getString(15) : null;
                string = typedArray3.hasValue(13) ? typedArray3.getString(13) : null;
                typedArray3.recycle();
            }
        } else {
            string = null;
            z = false;
            string2 = null;
        }
        C1072451y c1072451yA0b = AbstractC36437HSs.A0b(context, attributeSet, AbstractC1072351x.A0N, i, 0);
        if (!z3) {
            TypedArray typedArray4 = c1072451yA0b.A02;
            if (typedArray4.hasValue(14)) {
                z = typedArray4.getBoolean(14, false);
                z2 = true;
            }
        }
        TypedArray typedArray5 = c1072451yA0b.A02;
        if (typedArray5.hasValue(15)) {
            string2 = typedArray5.getString(15);
        }
        if (typedArray5.hasValue(13)) {
            string = typedArray5.getString(13);
        }
        if (typedArray5.hasValue(0) && typedArray5.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        A02(context, c1072451yA0b);
        typedArray5.recycle();
        if (!z3 && z2) {
            textView.setAllCaps(z);
        }
        Typeface typeface = this.A02;
        if (typeface != null) {
            if (this.A00 == -1) {
                textView.setTypeface(typeface, this.A01);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (string != null) {
            textView.setFontVariationSettings(string);
        }
        if (string2 != null) {
            textView.setTextLocales(LocaleList.forLanguageTags(string2));
        }
        C41632Jkn c41632Jkn = this.A0B;
        Context context2 = c41632Jkn.A04;
        int[] iArr2 = AbstractC1072351x.A08;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        TextView textView2 = c41632Jkn.A05;
        C0AH.A07(textView2.getContext(), typedArrayObtainStyledAttributes, attributeSet, textView2, iArr2, i, 0);
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            c41632Jkn.A03 = typedArrayObtainStyledAttributes.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(4) ? typedArrayObtainStyledAttributes.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(2) ? typedArrayObtainStyledAttributes.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(1) ? typedArrayObtainStyledAttributes.getDimension(1, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(3) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr3 = new int[length];
            if (length > 0) {
                int i3 = 0;
                do {
                    iArr3[i3] = typedArrayObtainTypedArray.getDimensionPixelSize(i3, -1);
                    i3++;
                } while (i3 < length);
                int[] iArrA00 = C41632Jkn.A00(iArr3);
                c41632Jkn.A07 = iArrA00;
                boolean zA1T = C18O.A1T(iArrA00.length);
                c41632Jkn.A06 = zA1T;
                if (zA1T) {
                    c41632Jkn.A03 = 1;
                    c41632Jkn.A01 = iArrA00[0];
                    c41632Jkn.A00 = iArrA00[r14 - 1];
                    c41632Jkn.A02 = -1.0f;
                }
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!(c41632Jkn.A05 instanceof C37292Hme)) {
            int i4 = c41632Jkn.A03;
            if (i4 == 1) {
                boolean z4 = c41632Jkn.A06;
                if (!z4) {
                    DisplayMetrics displayMetricsA08 = C18O.A08(context2);
                    if (dimension2 == -1.0f) {
                        dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetricsA08);
                    }
                    if (dimension3 == -1.0f) {
                        dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetricsA08);
                    }
                    if (dimension == -1.0f) {
                        dimension = 1.0f;
                    }
                    if (dimension2 <= 0.0f) {
                        StringBuilder sbA0n = AnonymousClass001.A0n("Minimum auto-size text size (");
                        sbA0n.append(dimension2);
                        throw AnonymousClass001.A0L(AnonymousClass001.A0e("px) is less or equal to (0px)", sbA0n));
                    }
                    if (dimension3 <= dimension2) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Maximum auto-size text size (");
                        sbA0k.append(dimension3);
                        sbA0k.append("px) is less or equal to minimum auto-size text size (");
                        sbA0k.append(dimension2);
                        throw AnonymousClass001.A0M("px)", sbA0k);
                    }
                    if (dimension <= 0.0f) {
                        StringBuilder sbA0n2 = AnonymousClass001.A0n("The auto-size step granularity (");
                        sbA0n2.append(dimension);
                        throw AnonymousClass001.A0L(AnonymousClass001.A0e("px) is less or equal to (0px)", sbA0n2));
                    }
                    c41632Jkn.A03 = 1;
                    i4 = 1;
                    c41632Jkn.A01 = dimension2;
                    c41632Jkn.A00 = dimension3;
                    c41632Jkn.A02 = dimension;
                    c41632Jkn.A06 = false;
                    z4 = false;
                }
                if ((!(c41632Jkn.A05 instanceof C37292Hme)) && i4 == 1 && (!z4 || c41632Jkn.A07.length == 0)) {
                    float f = c41632Jkn.A00;
                    float f2 = c41632Jkn.A01;
                    float f3 = c41632Jkn.A02;
                    int iFloor = ((int) Math.floor((f - f2) / f3)) + 1;
                    int[] iArr4 = new int[iFloor];
                    for (int i5 = 0; i5 < iFloor; i5++) {
                        iArr4[i5] = Math.round((i5 * f3) + f2);
                    }
                    c41632Jkn.A07 = C41632Jkn.A00(iArr4);
                }
            }
        } else {
            c41632Jkn.A03 = 0;
        }
        if (c41632Jkn.A03 != 0) {
            int[] iArr5 = c41632Jkn.A07;
            if (iArr5.length > 0) {
                if (textView.getAutoSizeStepGranularity() != -1.0f) {
                    textView.setAutoSizeTextTypeUniformWithConfiguration(Math.round(c41632Jkn.A01), Math.round(c41632Jkn.A00), Math.round(c41632Jkn.A02), 0);
                } else {
                    textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr5, 0);
                }
            }
        }
        C1072451y c1072451y2 = new C1072451y(context, context.obtainStyledAttributes(attributeSet, iArr2));
        TypedArray typedArray6 = c1072451y2.A02;
        int resourceId3 = typedArray6.getResourceId(8, -1);
        if (resourceId3 != -1) {
            synchronized (anonymousClass525A01) {
                drawableA05 = anonymousClass525A01.A00.A05(context, resourceId3);
            }
        } else {
            drawableA05 = null;
        }
        Drawable drawableA00 = A00(context, typedArray6, anonymousClass525A01, 13);
        Drawable drawableA002 = A00(context, typedArray6, anonymousClass525A01, 9);
        Drawable drawableA003 = A00(context, typedArray6, anonymousClass525A01, 6);
        Drawable drawableA004 = A00(context, typedArray6, anonymousClass525A01, 10);
        Drawable drawableA005 = A00(context, typedArray6, anonymousClass525A01, 7);
        if (drawableA004 == null && drawableA005 == null) {
            if (drawableA05 != null || drawableA00 != null || drawableA002 != null || drawableA003 != null) {
                Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
                drawableA004 = compoundDrawablesRelative[0];
                if (drawableA004 == null && compoundDrawablesRelative[2] == null) {
                    Drawable[] compoundDrawables = textView.getCompoundDrawables();
                    if (drawableA05 == null) {
                        drawableA05 = compoundDrawables[0];
                    }
                    if (drawableA00 == null) {
                        drawableA00 = compoundDrawables[1];
                    }
                    if (drawableA002 == null) {
                        drawableA002 = compoundDrawables[2];
                    }
                    if (drawableA003 == null) {
                        drawableA003 = compoundDrawables[3];
                    }
                    textView.setCompoundDrawablesWithIntrinsicBounds(drawableA05, drawableA00, drawableA002, drawableA003);
                } else {
                    if (drawableA00 == null) {
                        drawableA00 = compoundDrawablesRelative[1];
                    }
                    if (drawableA003 == null) {
                        drawableA003 = compoundDrawablesRelative[3];
                    }
                    drawableA005 = compoundDrawablesRelative[2];
                }
            }
            if (typedArray6.hasValue(11)) {
                textView.setCompoundDrawableTintList(c1072451y2.A00(11));
            }
            if (typedArray6.hasValue(12)) {
                textView.setCompoundDrawableTintMode(AnonymousClass521.A00(null, typedArray6.getInt(12, -1)));
            }
            dimensionPixelSize = typedArray6.getDimensionPixelSize(15, -1);
            dimensionPixelSize2 = typedArray6.getDimensionPixelSize(18, -1);
            if (typedArray6.hasValue(19)) {
                dimensionPixelSize3 = -1.0f;
            } else {
                TypedValue typedValuePeekValue = typedArray6.peekValue(19);
                if (typedValuePeekValue != null && typedValuePeekValue.type == 5) {
                    int i6 = typedValuePeekValue.data;
                    i2 = (i6 >> 0) & 15;
                    dimensionPixelSize3 = TypedValue.complexToFloat(i6);
                    typedArray6.recycle();
                    if (dimensionPixelSize != -1) {
                        C06D.A00(dimensionPixelSize);
                        textView.setFirstBaselineToTopHeight(dimensionPixelSize);
                    }
                    if (dimensionPixelSize2 != -1) {
                        C06D.A00(dimensionPixelSize2);
                        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
                        int i7 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
                        if (dimensionPixelSize2 > Math.abs(i7)) {
                            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), dimensionPixelSize2 - i7);
                        }
                    }
                    if (dimensionPixelSize3 != -1.0f) {
                        if (i2 == -1) {
                            AbstractC41003Jaa.A01(textView, (int) dimensionPixelSize3);
                            return;
                        } else {
                            AbstractC41003Jaa.A00(textView, dimensionPixelSize3, i2);
                            return;
                        }
                    }
                    return;
                }
                dimensionPixelSize3 = typedArray6.getDimensionPixelSize(19, -1);
            }
            i2 = -1;
            typedArray6.recycle();
            if (dimensionPixelSize != -1) {
            }
            if (dimensionPixelSize2 != -1) {
            }
            if (dimensionPixelSize3 != -1.0f) {
            }
        } else {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            if (drawableA004 == null) {
                drawableA004 = compoundDrawablesRelative2[0];
            }
            if (drawableA00 == null) {
                drawableA00 = compoundDrawablesRelative2[1];
            }
            if (drawableA005 == null) {
                drawableA005 = compoundDrawablesRelative2[2];
            }
            if (drawableA003 == null) {
                drawableA003 = compoundDrawablesRelative2[3];
            }
        }
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableA004, drawableA00, drawableA005, drawableA003);
        if (typedArray6.hasValue(11)) {
        }
        if (typedArray6.hasValue(12)) {
        }
        dimensionPixelSize = typedArray6.getDimensionPixelSize(15, -1);
        dimensionPixelSize2 = typedArray6.getDimensionPixelSize(18, -1);
        if (typedArray6.hasValue(19)) {
        }
        i2 = -1;
        typedArray6.recycle();
        if (dimensionPixelSize != -1) {
        }
        if (dimensionPixelSize2 != -1) {
        }
        if (dimensionPixelSize3 != -1.0f) {
        }
    }
}
