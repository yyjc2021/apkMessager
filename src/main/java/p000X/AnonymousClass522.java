package p000X;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.core.view.inputmethod.EditorInfoCompat;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import redex.C$StoreFenceHelper;

/* renamed from: X.522 */
/* loaded from: classes4.dex */
public final class AnonymousClass522 extends AbstractC37094HiR {
    public static final PorterDuff.Mode A08 = PorterDuff.Mode.SRC_IN;
    public C37056Hhp A00;
    public ColorFilter A01;
    public PorterDuffColorFilter A02;
    public boolean A03;
    public boolean A04;
    public final Matrix A05;
    public final Rect A06;
    public final float[] A07;

    public AnonymousClass522(C37056Hhp c37056Hhp) {
        this.A03 = true;
        this.A07 = new float[9];
        this.A05 = new Matrix();
        this.A06 = new Rect();
        this.A00 = c37056Hhp;
        this.A02 = A01(c37056Hhp.A03, c37056Hhp.A07);
    }

    public static float A00(TypedArray typedArray, String str, XmlPullParser xmlPullParser, float f, int i) {
        return !A03(str, xmlPullParser) ? f : typedArray.getFloat(i, f);
    }

    private PorterDuffColorFilter A01(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* JADX WARN: Code restructure failed: missing block: B:321:?, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(p000X.AbstractC10760Rg.A0Z(r7.getPositionDescription(), ": <item> tag requires a 'color' attribute and a 'offset' attribute!"));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C40184J3y A02(Resources.Theme theme, TypedArray typedArray, String str, XmlPullParser xmlPullParser, int i) throws XmlPullParserException, Resources.NotFoundException, IOException {
        C40184J3y c40184J3y;
        int next;
        int defaultColor;
        C7Pf c7Pf;
        float[] fArr;
        Shader radialGradient;
        ColorStateList colorStateListA00;
        int depth;
        if (A03(str, xmlPullParser)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i2 = typedValue.type;
            if (i2 < 28 || i2 > 31) {
                Resources resources = typedArray.getResources();
                try {
                    XmlResourceParser xml = resources.getXml(typedArray.getResourceId(i, 0));
                    AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                    do {
                        next = xml.next();
                        if (next == 2) {
                            String name = xml.getName();
                            if (name.equals("gradient")) {
                                String name2 = xml.getName();
                                if (!name2.equals("gradient")) {
                                    throw new XmlPullParserException(AbstractC10760Rg.A0k(xml.getPositionDescription(), ": invalid gradient color tag ", name2));
                                }
                                int[] iArr = AbstractC11110Sx.A03;
                                TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr, 0, 0);
                                float f = !A03("startX", xml) ? 0.0f : typedArrayObtainAttributes.getFloat(8, 0.0f);
                                float f2 = !A03("startY", xml) ? 0.0f : typedArrayObtainAttributes.getFloat(9, 0.0f);
                                float f3 = !A03("endX", xml) ? 0.0f : typedArrayObtainAttributes.getFloat(10, 0.0f);
                                float f4 = !A03("endY", xml) ? 0.0f : typedArrayObtainAttributes.getFloat(11, 0.0f);
                                float f5 = !A03("centerX", xml) ? 0.0f : typedArrayObtainAttributes.getFloat(3, 0.0f);
                                float f6 = !A03("centerY", xml) ? 0.0f : typedArrayObtainAttributes.getFloat(4, 0.0f);
                                defaultColor = 0;
                                int i3 = !A03("type", xml) ? 0 : typedArrayObtainAttributes.getInt(2, 0);
                                int color = !A03("startColor", xml) ? 0 : typedArrayObtainAttributes.getColor(0, 0);
                                boolean zA03 = A03("centerColor", xml);
                                int color2 = !A03("centerColor", xml) ? 0 : typedArrayObtainAttributes.getColor(7, 0);
                                int color3 = !A03("endColor", xml) ? 0 : typedArrayObtainAttributes.getColor(1, 0);
                                int i4 = !A03("tileMode", xml) ? 0 : typedArrayObtainAttributes.getInt(6, 0);
                                float f7 = !A03("gradientRadius", xml) ? 0.0f : typedArrayObtainAttributes.getFloat(5, 0.0f);
                                typedArrayObtainAttributes.recycle();
                                int depth2 = xml.getDepth() + 1;
                                ArrayList arrayListA0u = AnonymousClass001.A0u(20);
                                ArrayList arrayListA0u2 = AnonymousClass001.A0u(20);
                                while (true) {
                                    int next2 = xml.next();
                                    if (next2 == 1 || ((depth = xml.getDepth()) < depth2 && next2 == 3)) {
                                        break;
                                    }
                                    if (next2 == 2 && depth <= depth2 && xml.getName().equals("item")) {
                                        int[] iArr2 = AbstractC11110Sx.A04;
                                        TypedArray typedArrayObtainAttributes2 = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr2) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr2, 0, 0);
                                        boolean zHasValue = typedArrayObtainAttributes2.hasValue(0);
                                        boolean zHasValue2 = typedArrayObtainAttributes2.hasValue(1);
                                        if (!zHasValue || !zHasValue2) {
                                            break;
                                        }
                                        int color4 = typedArrayObtainAttributes2.getColor(0, 0);
                                        float f8 = typedArrayObtainAttributes2.getFloat(1, 0.0f);
                                        typedArrayObtainAttributes2.recycle();
                                        AnonymousClass001.A1J(arrayListA0u2, color4);
                                        arrayListA0u.add(Float.valueOf(f8));
                                    }
                                }
                                if (arrayListA0u2.size() > 0) {
                                    c7Pf = new C7Pf();
                                    int size = arrayListA0u2.size();
                                    c7Pf.A01 = new int[size];
                                    c7Pf.A00 = new float[size];
                                    for (int i5 = 0; i5 < size; i5++) {
                                        c7Pf.A01[i5] = ((Integer) arrayListA0u2.get(i5)).intValue();
                                        c7Pf.A00[i5] = ((Float) arrayListA0u.get(i5)).floatValue();
                                    }
                                } else {
                                    if (zA03) {
                                        c7Pf = new C7Pf();
                                        c7Pf.A01 = new int[]{color, color2, color3};
                                        fArr = new float[]{0.0f, 0.5f, 1.0f};
                                    } else {
                                        c7Pf = new C7Pf();
                                        c7Pf.A01 = new int[]{color, color3};
                                        fArr = new float[]{0.0f, 1.0f};
                                    }
                                    c7Pf.A00 = fArr;
                                }
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (i3 != 1) {
                                    radialGradient = i3 != 2 ? new LinearGradient(f, f2, f3, f4, c7Pf.A01, c7Pf.A00, i4 != 1 ? i4 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT) : new SweepGradient(f5, f6, c7Pf.A01, c7Pf.A00);
                                } else {
                                    if (f7 <= 0.0f) {
                                        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
                                    }
                                    radialGradient = new RadialGradient(f5, f6, f7, c7Pf.A01, c7Pf.A00, i4 != 1 ? i4 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT);
                                }
                                colorStateListA00 = null;
                            } else {
                                if (!name.equals("selector")) {
                                    throw new XmlPullParserException(AbstractC10760Rg.A0k(xml.getPositionDescription(), ": unsupported complex color tag ", name));
                                }
                                colorStateListA00 = AbstractC53815Qbq.A00(theme, resources, attributeSetAsAttributeSet, xml);
                                radialGradient = null;
                                defaultColor = colorStateListA00.getDefaultColor();
                            }
                            C40184J3y c40184J3y2 = new C40184J3y();
                            c40184J3y2.A02 = radialGradient;
                            c40184J3y2.A01 = colorStateListA00;
                            c40184J3y2.A00 = defaultColor;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c40184J3y2;
                        }
                    } while (next != 1);
                    throw new XmlPullParserException(AnonymousClass000.A00(52));
                } catch (Exception e) {
                    Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
                }
            } else {
                int i6 = typedValue.data;
                c40184J3y = new C40184J3y();
                c40184J3y.A02 = null;
                c40184J3y.A01 = null;
                c40184J3y.A00 = i6;
            }
        } else {
            c40184J3y = new C40184J3y();
            c40184J3y.A02 = null;
            c40184J3y.A01 = null;
            c40184J3y.A00 = 0;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40184J3y;
    }

    public static boolean A03(String str, XmlPullParser xmlPullParser) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:110:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0076 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JPO[] A04(String str) {
        String strTrim;
        float[] fArr;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i = 1;
        int i2 = 0;
        while (true) {
            int length = str.length();
            if (i >= length) {
                if (i - i2 == 1 && i2 < length) {
                    char cCharAt = str.charAt(i2);
                    JPO jpo = new JPO();
                    jpo.A00 = cCharAt;
                    jpo.A01 = new float[0];
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t.add(jpo);
                }
                return (JPO[]) arrayListA0t.toArray(new JPO[0]);
            }
            while (i < length) {
                char cCharAt2 = str.charAt(i);
                if (((cCharAt2 - 'A') * (cCharAt2 - 'Z') > 0 && (cCharAt2 - 'a') * (cCharAt2 - 'z') > 0) || cCharAt2 == 'e' || cCharAt2 == 'E') {
                    i++;
                } else {
                    strTrim = str.substring(i2, i).trim();
                    if (!strTrim.isEmpty()) {
                        if (strTrim.charAt(0) == 'z' || strTrim.charAt(0) == 'Z') {
                            fArr = new float[0];
                        } else {
                            try {
                                int length2 = strTrim.length();
                                float[] fArr2 = new float[length2];
                                int i3 = 1;
                                int i4 = 0;
                                while (i3 < length2) {
                                    boolean z = false;
                                    boolean z2 = false;
                                    boolean z3 = false;
                                    for (int i5 = i3; i5 < length2; i5++) {
                                        char cCharAt3 = strTrim.charAt(i5);
                                        if (cCharAt3 != ' ') {
                                            if (cCharAt3 != 'E' && cCharAt3 != 'e') {
                                                switch (cCharAt3) {
                                                    case ',':
                                                        break;
                                                    case '-':
                                                        if (i5 != i3 && !z2) {
                                                            z = true;
                                                            break;
                                                        }
                                                        z2 = false;
                                                        break;
                                                    case '.':
                                                        if (z3) {
                                                            z = true;
                                                            break;
                                                        } else {
                                                            z2 = false;
                                                            z3 = true;
                                                            break;
                                                        }
                                                    default:
                                                        z2 = false;
                                                        break;
                                                }
                                            } else {
                                                z2 = true;
                                            }
                                        }
                                        if (i3 < i5) {
                                            fArr2[i4] = Float.parseFloat(strTrim.substring(i3, i5));
                                            i4++;
                                        }
                                        i3 = i5 + 1;
                                        if (!z) {
                                            i3 = i5;
                                        }
                                    }
                                    if (i3 < i5) {
                                    }
                                    i3 = i5 + 1;
                                    if (!z) {
                                    }
                                }
                                if (0 > i4) {
                                    throw new IllegalArgumentException();
                                }
                                fArr = new float[i4];
                                System.arraycopy(fArr2, 0, fArr, 0, Math.min(i4, length2));
                            } catch (NumberFormatException e) {
                                throw C18N.A0r(AbstractC10760Rg.A0k("error in parsing \"", strTrim, "\""), e);
                            }
                        }
                        char cCharAt4 = strTrim.charAt(0);
                        JPO jpo2 = new JPO();
                        jpo2.A00 = cCharAt4;
                        jpo2.A01 = fArr;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t.add(jpo2);
                    }
                    i2 = i;
                    i++;
                }
            }
            strTrim = str.substring(i2, i).trim();
            if (!strTrim.isEmpty()) {
            }
            i2 = i;
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = super.A00;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = super.A00;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.A06;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.A01;
        if (colorFilter == null) {
            colorFilter = this.A02;
        }
        Matrix matrix = this.A05;
        canvas.getMatrix(matrix);
        float[] fArr = this.A07;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iMin = Math.min(EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH, (int) (rect.width() * fAbs));
        int iMin2 = Math.min(EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH, (int) (rect.height() * fAbs2));
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        C37056Hhp c37056Hhp = this.A00;
        Bitmap bitmap = c37056Hhp.A04;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != c37056Hhp.A04.getHeight()) {
            c37056Hhp.A04 = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            c37056Hhp.A0A = true;
        }
        boolean z = this.A03;
        C37056Hhp c37056Hhp2 = this.A00;
        if (!z) {
            c37056Hhp2.A00(iMin, iMin2);
        } else if (c37056Hhp2.A0A || c37056Hhp2.A02 != c37056Hhp2.A03 || c37056Hhp2.A06 != c37056Hhp2.A07 || c37056Hhp2.A0B != c37056Hhp2.A09 || c37056Hhp2.A00 != c37056Hhp2.A08.A05) {
            c37056Hhp2.A00(iMin, iMin2);
            C37056Hhp c37056Hhp3 = this.A00;
            c37056Hhp3.A02 = c37056Hhp3.A03;
            c37056Hhp3.A06 = c37056Hhp3.A07;
            c37056Hhp3.A00 = c37056Hhp3.A08.A05;
            c37056Hhp3.A0B = c37056Hhp3.A09;
            c37056Hhp3.A0A = false;
        }
        C37056Hhp c37056Hhp4 = this.A00;
        if (c37056Hhp4.A08.A05 < 255 || colorFilter != null) {
            if (c37056Hhp4.A05 == null) {
                Paint paint2 = new Paint();
                c37056Hhp4.A05 = paint2;
                paint2.setFilterBitmap(true);
            }
            c37056Hhp4.A05.setAlpha(c37056Hhp4.A08.A05);
            c37056Hhp4.A05.setColorFilter(colorFilter);
            paint = c37056Hhp4.A05;
        } else {
            paint = null;
        }
        canvas.drawBitmap(c37056Hhp4.A04, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = super.A00;
        return drawable != null ? drawable.getAlpha() : this.A00.A08.A05;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = super.A00;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.A00.A01;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = super.A00;
        return drawable != null ? drawable.getColorFilter() : this.A01;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        Drawable drawable = super.A00;
        if (drawable == null) {
            this.A00.A01 = getChangingConfigurations();
            return this.A00;
        }
        Drawable.ConstantState constantState = drawable.getConstantState();
        C152637Bz c152637Bz = new C152637Bz();
        c152637Bz.A00 = constantState;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c152637Bz;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = super.A00;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.A00.A08.A00;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = super.A00;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.A00.A08.A01;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = super.A00;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int i;
        int i2;
        ColorStateList colorStateListA01;
        Drawable drawable = super.A00;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C37056Hhp c37056Hhp = this.A00;
        c37056Hhp.A08 = new C41914Jrd();
        int[] iArr = C7XC.A03;
        TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        C37056Hhp c37056Hhp2 = this.A00;
        C41914Jrd c41914Jrd = c37056Hhp2.A08;
        int i3 = !A03("tintMode", xmlPullParser) ? -1 : typedArrayObtainAttributes.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i3 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i3 != 5) {
            if (i3 != 9) {
                switch (i3) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        c37056Hhp2.A07 = mode;
        if (A03("tint", xmlPullParser)) {
            TypedValue typedValue = new TypedValue();
            typedArrayObtainAttributes.getValue(1, typedValue);
            int i4 = typedValue.type;
            if (i4 == 2) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Failed to resolve attribute at index ");
                sbA0k.append(1);
                throw AnonymousClass001.A0q(AnonymousClass001.A0Z(typedValue, ": ", sbA0k));
            }
            if (i4 < 28 || i4 > 31) {
                Resources resources2 = typedArrayObtainAttributes.getResources();
                try {
                    colorStateListA01 = AbstractC53815Qbq.A01(theme, resources2, resources2.getXml(typedArrayObtainAttributes.getResourceId(1, 0)));
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateListA01 = ColorStateList.valueOf(typedValue.data);
            }
            if (colorStateListA01 != null) {
                c37056Hhp2.A03 = colorStateListA01;
            }
        }
        boolean z = c37056Hhp2.A09;
        if (A03("autoMirrored", xmlPullParser)) {
            z = typedArrayObtainAttributes.getBoolean(5, z);
        }
        c37056Hhp2.A09 = z;
        c41914Jrd.A03 = A00(typedArrayObtainAttributes, "viewportWidth", xmlPullParser, c41914Jrd.A03, 7);
        float fA00 = A00(typedArrayObtainAttributes, "viewportHeight", xmlPullParser, c41914Jrd.A02, 8);
        c41914Jrd.A02 = fA00;
        if (c41914Jrd.A03 <= 0.0f) {
            throw new XmlPullParserException(AbstractC10760Rg.A0Z(typedArrayObtainAttributes.getPositionDescription(), "<vector> tag requires viewportWidth > 0"));
        }
        if (fA00 <= 0.0f) {
            throw new XmlPullParserException(AbstractC10760Rg.A0Z(typedArrayObtainAttributes.getPositionDescription(), "<vector> tag requires viewportHeight > 0"));
        }
        c41914Jrd.A01 = typedArrayObtainAttributes.getDimension(3, c41914Jrd.A01);
        float dimension = typedArrayObtainAttributes.getDimension(2, c41914Jrd.A00);
        c41914Jrd.A00 = dimension;
        if (c41914Jrd.A01 <= 0.0f) {
            throw new XmlPullParserException(AbstractC10760Rg.A0Z(typedArrayObtainAttributes.getPositionDescription(), "<vector> tag requires width > 0"));
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(AbstractC10760Rg.A0Z(typedArrayObtainAttributes.getPositionDescription(), "<vector> tag requires height > 0"));
        }
        c41914Jrd.setAlpha(A00(typedArrayObtainAttributes, "alpha", xmlPullParser, c41914Jrd.getAlpha(), 4));
        String string = typedArrayObtainAttributes.getString(0);
        if (string != null) {
            c41914Jrd.A0F = string;
            c41914Jrd.A0C.put(string, c41914Jrd);
        }
        typedArrayObtainAttributes.recycle();
        c37056Hhp.A01 = getChangingConfigurations();
        c37056Hhp.A0A = true;
        C37056Hhp c37056Hhp3 = this.A00;
        C41914Jrd c41914Jrd2 = c37056Hhp3.A08;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c41914Jrd2.A0D);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                C37615Hto c37615Hto = (C37615Hto) arrayDeque.peek();
                if (c37615Hto != null) {
                    if ("path".equals(name)) {
                        C37617Htq c37617Htq = new C37617Htq();
                        int[] iArr2 = C7XC.A02;
                        TypedArray typedArrayObtainAttributes2 = theme == null ? resources.obtainAttributes(attributeSet, iArr2) : theme.obtainStyledAttributes(attributeSet, iArr2, 0, 0);
                        c37617Htq.A0B = null;
                        if (A03("pathData", xmlPullParser)) {
                            String string2 = typedArrayObtainAttributes2.getString(0);
                            if (string2 != null) {
                                ((AbstractC37618Htr) c37617Htq).A02 = string2;
                            }
                            String string3 = typedArrayObtainAttributes2.getString(2);
                            if (string3 != null) {
                                ((AbstractC37618Htr) c37617Htq).A03 = A04(string3);
                            }
                            c37617Htq.A09 = A02(theme, typedArrayObtainAttributes2, "fillColor", xmlPullParser, 1);
                            c37617Htq.A00 = A00(typedArrayObtainAttributes2, "fillAlpha", xmlPullParser, c37617Htq.A00, 12);
                            int i5 = !A03("strokeLineCap", xmlPullParser) ? -1 : typedArrayObtainAttributes2.getInt(8, -1);
                            Paint.Cap cap = c37617Htq.A07;
                            if (i5 == 0) {
                                cap = Paint.Cap.BUTT;
                            } else if (i5 == 1) {
                                cap = Paint.Cap.ROUND;
                            } else if (i5 == 2) {
                                cap = Paint.Cap.SQUARE;
                            }
                            c37617Htq.A07 = cap;
                            int i6 = !A03("strokeLineJoin", xmlPullParser) ? -1 : typedArrayObtainAttributes2.getInt(9, -1);
                            Paint.Join join = c37617Htq.A08;
                            if (i6 == 0) {
                                join = Paint.Join.MITER;
                            } else if (i6 == 1) {
                                join = Paint.Join.ROUND;
                            } else if (i6 == 2) {
                                join = Paint.Join.BEVEL;
                            }
                            c37617Htq.A08 = join;
                            c37617Htq.A02 = A00(typedArrayObtainAttributes2, "strokeMiterLimit", xmlPullParser, c37617Htq.A02, 10);
                            c37617Htq.A0A = A02(theme, typedArrayObtainAttributes2, "strokeColor", xmlPullParser, 3);
                            c37617Htq.A01 = A00(typedArrayObtainAttributes2, "strokeAlpha", xmlPullParser, c37617Htq.A01, 11);
                            c37617Htq.A03 = A00(typedArrayObtainAttributes2, "strokeWidth", xmlPullParser, c37617Htq.A03, 4);
                            c37617Htq.A04 = A00(typedArrayObtainAttributes2, "trimPathEnd", xmlPullParser, c37617Htq.A04, 6);
                            c37617Htq.A05 = A00(typedArrayObtainAttributes2, "trimPathOffset", xmlPullParser, c37617Htq.A05, 7);
                            c37617Htq.A06 = A00(typedArrayObtainAttributes2, "trimPathStart", xmlPullParser, c37617Htq.A06, 5);
                            int i7 = ((AbstractC37618Htr) c37617Htq).A01;
                            if (A03("fillType", xmlPullParser)) {
                                i7 = typedArrayObtainAttributes2.getInt(13, i7);
                            }
                            ((AbstractC37618Htr) c37617Htq).A01 = i7;
                        }
                        typedArrayObtainAttributes2.recycle();
                        c37615Hto.A0C.add(c37617Htq);
                        String str = ((AbstractC37618Htr) c37617Htq).A02;
                        if (str != null) {
                            c41914Jrd2.A0C.put(str, c37617Htq);
                        }
                        c37056Hhp3.A01 = ((AbstractC37618Htr) c37617Htq).A00 | c37056Hhp3.A01;
                        z2 = false;
                    } else {
                        if ("clip-path".equals(name)) {
                            C37616Htp c37616Htp = new C37616Htp();
                            if (A03("pathData", xmlPullParser)) {
                                int[] iArr3 = C7XC.A00;
                                TypedArray typedArrayObtainAttributes3 = theme == null ? resources.obtainAttributes(attributeSet, iArr3) : theme.obtainStyledAttributes(attributeSet, iArr3, 0, 0);
                                String string4 = typedArrayObtainAttributes3.getString(0);
                                if (string4 != null) {
                                    c37616Htp.A02 = string4;
                                }
                                String string5 = typedArrayObtainAttributes3.getString(1);
                                if (string5 != null) {
                                    c37616Htp.A03 = A04(string5);
                                }
                                c37616Htp.A01 = !A03("fillType", xmlPullParser) ? 0 : typedArrayObtainAttributes3.getInt(2, 0);
                                typedArrayObtainAttributes3.recycle();
                            }
                            c37615Hto.A0C.add(c37616Htp);
                            String str2 = c37616Htp.A02;
                            if (str2 != null) {
                                c41914Jrd2.A0C.put(str2, c37616Htp);
                            }
                            i = c37056Hhp3.A01;
                            i2 = c37616Htp.A00;
                        } else if ("group".equals(name)) {
                            C37615Hto c37615Hto2 = new C37615Hto();
                            int[] iArr4 = C7XC.A01;
                            TypedArray typedArrayObtainAttributes4 = theme == null ? resources.obtainAttributes(attributeSet, iArr4) : theme.obtainStyledAttributes(attributeSet, iArr4, 0, 0);
                            c37615Hto2.A09 = null;
                            c37615Hto2.A02 = A00(typedArrayObtainAttributes4, "rotation", xmlPullParser, c37615Hto2.A02, 5);
                            c37615Hto2.A00 = typedArrayObtainAttributes4.getFloat(1, c37615Hto2.A00);
                            c37615Hto2.A01 = typedArrayObtainAttributes4.getFloat(2, c37615Hto2.A01);
                            c37615Hto2.A03 = A00(typedArrayObtainAttributes4, "scaleX", xmlPullParser, c37615Hto2.A03, 3);
                            c37615Hto2.A04 = A00(typedArrayObtainAttributes4, "scaleY", xmlPullParser, c37615Hto2.A04, 4);
                            c37615Hto2.A05 = A00(typedArrayObtainAttributes4, "translateX", xmlPullParser, c37615Hto2.A05, 6);
                            c37615Hto2.A06 = A00(typedArrayObtainAttributes4, "translateY", xmlPullParser, c37615Hto2.A06, 7);
                            String string6 = typedArrayObtainAttributes4.getString(0);
                            if (string6 != null) {
                                c37615Hto2.A08 = string6;
                            }
                            C37615Hto.A00(c37615Hto2);
                            typedArrayObtainAttributes4.recycle();
                            c37615Hto.A0C.add(c37615Hto2);
                            arrayDeque.push(c37615Hto2);
                            String str3 = c37615Hto2.A08;
                            if (str3 != null) {
                                c41914Jrd2.A0C.put(str3, c37615Hto2);
                            }
                            i = c37056Hhp3.A01;
                            i2 = c37615Hto2.A07;
                        }
                        c37056Hhp3.A01 = i2 | i;
                    }
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z2) {
            throw new XmlPullParserException("no path defined");
        }
        this.A02 = A01(c37056Hhp.A03, c37056Hhp.A07);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = super.A00;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = super.A00;
        return drawable != null ? drawable.isAutoMirrored() : this.A00.A09;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = super.A00;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        C37056Hhp c37056Hhp = this.A00;
        if (c37056Hhp == null) {
            return false;
        }
        C41914Jrd c41914Jrd = c37056Hhp.A08;
        Boolean boolValueOf = c41914Jrd.A0E;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(c41914Jrd.A0D.A01());
            c41914Jrd.A0E = boolValueOf;
        }
        if (boolValueOf.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.A00.A03;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = super.A00;
        if (drawable != null) {
            drawable.mutate();
        } else if (!this.A04 && super.mutate() == this) {
            C37056Hhp c37056Hhp = this.A00;
            C37056Hhp c37056Hhp2 = new C37056Hhp();
            c37056Hhp2.A03 = null;
            c37056Hhp2.A07 = A08;
            if (c37056Hhp != null) {
                c37056Hhp2.A01 = c37056Hhp.A01;
                C41914Jrd c41914Jrd = c37056Hhp.A08;
                C41914Jrd c41914Jrd2 = new C41914Jrd();
                c41914Jrd2.A06 = new Matrix();
                c41914Jrd2.A01 = 0.0f;
                c41914Jrd2.A00 = 0.0f;
                c41914Jrd2.A03 = 0.0f;
                c41914Jrd2.A02 = 0.0f;
                c41914Jrd2.A05 = 255;
                c41914Jrd2.A0F = null;
                c41914Jrd2.A0E = null;
                C06A c06a = new C06A(0);
                c41914Jrd2.A0C = c06a;
                c41914Jrd2.A0D = new C37615Hto(c06a, c41914Jrd.A0D);
                c41914Jrd2.A09 = new Path(c41914Jrd.A09);
                c41914Jrd2.A0A = new Path(c41914Jrd.A0A);
                c41914Jrd2.A01 = c41914Jrd.A01;
                c41914Jrd2.A00 = c41914Jrd.A00;
                c41914Jrd2.A03 = c41914Jrd.A03;
                c41914Jrd2.A02 = c41914Jrd.A02;
                c41914Jrd2.A04 = c41914Jrd.A04;
                c41914Jrd2.A05 = c41914Jrd.A05;
                c41914Jrd2.A0F = c41914Jrd.A0F;
                String str = c41914Jrd.A0F;
                if (str != null) {
                    c06a.put(str, c41914Jrd2);
                }
                c41914Jrd2.A0E = c41914Jrd.A0E;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c37056Hhp2.A08 = c41914Jrd2;
                Paint paint = c37056Hhp.A08.A07;
                if (paint != null) {
                    c41914Jrd2.A07 = new Paint(paint);
                }
                Paint paint2 = c37056Hhp.A08.A08;
                if (paint2 != null) {
                    c37056Hhp2.A08.A08 = new Paint(paint2);
                }
                c37056Hhp2.A03 = c37056Hhp.A03;
                c37056Hhp2.A07 = c37056Hhp.A07;
                c37056Hhp2.A09 = c37056Hhp.A09;
            }
            this.A00 = c37056Hhp2;
            this.A04 = true;
            return this;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = super.A00;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = super.A00;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        C37056Hhp c37056Hhp = this.A00;
        ColorStateList colorStateList = c37056Hhp.A03;
        if (colorStateList == null || (mode = c37056Hhp.A07) == null) {
            z = false;
        } else {
            this.A02 = A01(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        C41914Jrd c41914Jrd = c37056Hhp.A08;
        Boolean boolValueOf = c41914Jrd.A0E;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(c41914Jrd.A0D.A01());
            c41914Jrd.A0E = boolValueOf;
        }
        if (!boolValueOf.booleanValue()) {
            return z;
        }
        boolean zA02 = c37056Hhp.A08.A0D.A02(iArr);
        c37056Hhp.A0A |= zA02;
        if (!zA02) {
            return z;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = super.A00;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = super.A00;
        if (drawable != null) {
            drawable.setAlpha(i);
            return;
        }
        C41914Jrd c41914Jrd = this.A00.A08;
        if (c41914Jrd.A05 != i) {
            c41914Jrd.A05 = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = super.A00;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.A00.A09 = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = super.A00;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.A01 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        Drawable drawable = super.A00;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = super.A00;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        C37056Hhp c37056Hhp = this.A00;
        if (c37056Hhp.A03 != colorStateList) {
            c37056Hhp.A03 = colorStateList;
            this.A02 = A01(colorStateList, c37056Hhp.A07);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = super.A00;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        C37056Hhp c37056Hhp = this.A00;
        if (c37056Hhp.A07 != mode) {
            c37056Hhp.A07 = mode;
            this.A02 = A01(c37056Hhp.A03, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = super.A00;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = super.A00;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public AnonymousClass522() {
        this.A03 = true;
        this.A07 = new float[9];
        this.A05 = new Matrix();
        this.A06 = new Rect();
        this.A00 = new C37056Hhp();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = super.A00;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
