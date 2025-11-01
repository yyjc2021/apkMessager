package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.TypedValue;

/* renamed from: X.JsZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41964JsZ {
    public float A00;
    public Typeface A01;
    public boolean A02 = false;
    public final float A03;
    public final float A04;
    public final float A05;
    public final float A06;
    public final int A07;
    public final int A08;
    public final ColorStateList A09;
    public final ColorStateList A0A;
    public final ColorStateList A0B;
    public final ColorStateList A0C;
    public final String A0D;
    public final boolean A0E;
    public final int A0F;

    public C41964JsZ(Context context, int i) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, C5Z3.A0N);
        this.A00 = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.A0A = AbstractC41822JoF.A00(context, typedArrayObtainStyledAttributes, 3);
        this.A0B = AbstractC41822JoF.A00(context, typedArrayObtainStyledAttributes, 4);
        this.A0C = AbstractC41822JoF.A00(context, typedArrayObtainStyledAttributes, 5);
        this.A07 = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.A08 = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i2 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.A0F = typedArrayObtainStyledAttributes.getResourceId(i2, 0);
        this.A0D = typedArrayObtainStyledAttributes.getString(i2);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.A09 = AbstractC41822JoF.A00(context, typedArrayObtainStyledAttributes, 6);
        this.A04 = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.A05 = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.A06 = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i, C5Z3.A0G);
        this.A0E = typedArrayObtainStyledAttributes2.hasValue(0);
        this.A03 = typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    private Typeface A00(Context context) {
        if (this.A02) {
            return this.A01;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceA01 = C0NA.A01(context, this.A0F);
                this.A01 = typefaceA01;
                if (typefaceA01 != null) {
                    this.A01 = Typeface.create(typefaceA01, this.A07);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException | Exception unused) {
            }
        }
        A01(this);
        this.A02 = true;
        return this.A01;
    }

    public static void A01(C41964JsZ c41964JsZ) {
        String str;
        Typeface typefaceCreate = c41964JsZ.A01;
        if (typefaceCreate == null && (str = c41964JsZ.A0D) != null) {
            typefaceCreate = Typeface.create(str, c41964JsZ.A07);
            c41964JsZ.A01 = typefaceCreate;
        }
        if (typefaceCreate == null) {
            int i = c41964JsZ.A08;
            Typeface typeface = i != 1 ? i != 2 ? i != 3 ? Typeface.DEFAULT : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF;
            c41964JsZ.A01 = typeface;
            c41964JsZ.A01 = Typeface.create(typeface, c41964JsZ.A07);
        }
    }

    private boolean A02(Context context) throws Resources.NotFoundException {
        int i = this.A0F;
        if (i == 0 || context.isRestricted()) {
            return false;
        }
        TypedValue typedValueA0g = AbstractC36435HSq.A0g();
        Resources resources = context.getResources();
        resources.getValue(i, typedValueA0g, true);
        return C0NA.A02(context, resources, typedValueA0g, null, i, 0, false, true) != null;
    }

    public void A03(Context context, J7y j7y) throws Resources.NotFoundException {
        if (A02(context)) {
            A00(context);
        } else {
            A01(this);
        }
        int i = this.A0F;
        if (i == 0) {
            this.A02 = true;
        }
        if (this.A02) {
            j7y.A02(this.A01, true);
            return;
        }
        try {
            C37397Hpp c37397Hpp = new C37397Hpp(this, j7y);
            if (context.isRestricted()) {
                c37397Hpp.A00(-4);
                return;
            }
            TypedValue typedValueA0g = AbstractC36435HSq.A0g();
            Resources resources = context.getResources();
            resources.getValue(i, typedValueA0g, true);
            C0NA.A02(context, resources, typedValueA0g, c37397Hpp, i, 0, false, false);
        } catch (Resources.NotFoundException unused) {
            this.A02 = true;
            j7y.A01(1);
        } catch (Exception unused2) {
            this.A02 = true;
            j7y.A01(-3);
        }
    }
}
