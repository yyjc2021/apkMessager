package p000X;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: X.Qbq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53815Qbq {
    public static final ThreadLocal A00 = new ThreadLocal();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0109  */
    /* JADX WARN: Type inference failed for: r1v31, types: [java.lang.Object, java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList A00(Resources.Theme theme, Resources resources, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        int depth;
        int color;
        String name = xmlPullParser.getName();
        if (!name.equals("selector")) {
            throw new XmlPullParserException(AbstractC10760Rg.A0k(xmlPullParser.getPositionDescription(), ": invalid color state list tag ", name));
        }
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr = new int[20][];
        int[] iArr2 = new int[20];
        int i = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                int[] iArr3 = AbstractC11110Sx.A00;
                TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr3) : theme.obtainStyledAttributes(attributeSet, iArr3, 0, 0);
                int resourceId = typedArrayObtainAttributes.getResourceId(0, -1);
                if (resourceId != -1) {
                    ThreadLocal threadLocal = A00;
                    TypedValue typedValue = (TypedValue) threadLocal.get();
                    if (typedValue == null) {
                        typedValue = new TypedValue();
                        threadLocal.set(typedValue);
                    }
                    resources.getValue(resourceId, typedValue, true);
                    int i2 = typedValue.type;
                    if (i2 >= 28 && i2 <= 31) {
                        color = typedArrayObtainAttributes.getColor(0, -65281);
                    } else {
                        try {
                            color = A01(theme, resources, resources.getXml(resourceId)).getDefaultColor();
                        } catch (Exception unused) {
                            color = typedArrayObtainAttributes.getColor(0, -65281);
                        }
                    }
                    float f = 1.0f;
                    if (typedArrayObtainAttributes.hasValue(1)) {
                        f = typedArrayObtainAttributes.getFloat(1, 1.0f);
                    } else if (typedArrayObtainAttributes.hasValue(3)) {
                        f = typedArrayObtainAttributes.getFloat(3, 1.0f);
                    }
                    float f2 = (Build.VERSION.SDK_INT < 31 || !typedArrayObtainAttributes.hasValue(2)) ? typedArrayObtainAttributes.getFloat(4, -1.0f) : typedArrayObtainAttributes.getFloat(2, -1.0f);
                    typedArrayObtainAttributes.recycle();
                    int attributeCount = attributeSet.getAttributeCount();
                    int[] iArr4 = new int[attributeCount];
                    int i3 = 0;
                    for (int i4 = 0; i4 < attributeCount; i4++) {
                        int attributeNameResource = attributeSet.getAttributeNameResource(i4);
                        if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr._name_removed__res_0x7f040070 && attributeNameResource != R.attr._name_removed__res_0x7f04084b) {
                            int i5 = i3 + 1;
                            if (!attributeSet.getAttributeBooleanValue(i4, false)) {
                                attributeNameResource = -attributeNameResource;
                            }
                            iArr4[i3] = attributeNameResource;
                            i3 = i5;
                        }
                    }
                    int[] iArrTrimStateSet = StateSet.trimStateSet(iArr4, i3);
                    if (f2 >= 0.0f) {
                        boolean z = f2 <= 100.0f;
                        if (f != 1.0f || z) {
                            int iAlpha = (int) ((Color.alpha(color) * f) + 0.5f);
                            if (iAlpha < 0) {
                                iAlpha = 0;
                            } else if (iAlpha > 255) {
                                iAlpha = 255;
                            }
                            if (z) {
                                C53867Qhe c53867QheA02 = C53867Qhe.A02(color);
                                float f3 = c53867QheA02.A03;
                                float f4 = c53867QheA02.A02;
                                C53505QKq c53505QKq = C53505QKq.A0A;
                                if (f4 >= 1.0d) {
                                    double dRound = Math.round(f2);
                                    if (dRound > 0.0d && dRound < 100.0d) {
                                        float fMin = f3 < 0.0f ? 0.0f : Math.min(360.0f, f3);
                                        float f5 = f4;
                                        C53867Qhe c53867Qhe = null;
                                        float f6 = 0.0f;
                                        boolean z2 = true;
                                        while (true) {
                                            if (AbstractC165607oQ.A01(f6, f4) >= 0.4f) {
                                                float f7 = 100.0f;
                                                float f8 = 1000.0f;
                                                C53867Qhe c53867Qhe2 = null;
                                                float f9 = 1000.0f;
                                                float f10 = 0.0f;
                                                while (AbstractC165607oQ.A01(f10, f7) > 0.01f) {
                                                    float f11 = ((f7 - f10) / 2.0f) + f10;
                                                    int iA00 = C53867Qhe.A00(C53867Qhe.A01(f11, f5, fMin), c53505QKq);
                                                    float fA00 = QVN.A00(Color.red(iA00));
                                                    float fA002 = QVN.A00(Color.green(iA00));
                                                    float fA003 = QVN.A00(Color.blue(iA00));
                                                    float[] fArr = QVN.A02[1];
                                                    float f12 = (((fA00 * fArr[0]) + (fA002 * fArr[1])) + (fA003 * fArr[2])) / 100.0f;
                                                    float fCbrt = f12 <= 0.008856452f ? f12 * 903.2963f : (((float) Math.cbrt(f12)) * 116.0f) - 16.0f;
                                                    float fA01 = AbstractC165607oQ.A01(f2, fCbrt);
                                                    if (fA01 < 0.2f) {
                                                        C53867Qhe c53867QheA022 = C53867Qhe.A02(iA00);
                                                        C53867Qhe c53867QheA01 = C53867Qhe.A01(c53867QheA022.A04, c53867QheA022.A02, fMin);
                                                        float f13 = c53867QheA022.A05 - c53867QheA01.A05;
                                                        float f14 = c53867QheA022.A00 - c53867QheA01.A00;
                                                        float f15 = c53867QheA022.A01 - c53867QheA01.A01;
                                                        float fPow = (float) (Math.pow(Math.sqrt((f13 * f13) + (f14 * f14) + (f15 * f15)), 0.63d) * 1.41d);
                                                        if (fPow <= 1.0f) {
                                                            c53867Qhe2 = c53867QheA022;
                                                            f8 = fA01;
                                                            f9 = fPow;
                                                        }
                                                    }
                                                    if (f8 == 0.0f && f9 == 0.0f) {
                                                        break;
                                                    }
                                                    if (fCbrt < f2) {
                                                        f10 = f11;
                                                    } else {
                                                        f7 = f11;
                                                    }
                                                }
                                                if (!z2) {
                                                    if (c53867Qhe2 == null) {
                                                        f4 = f5;
                                                    } else {
                                                        f6 = f5;
                                                        c53867Qhe = c53867Qhe2;
                                                    }
                                                    f5 = ((f4 - f6) / 2.0f) + f6;
                                                } else {
                                                    if (c53867Qhe2 != null) {
                                                        color = C53867Qhe.A00(c53867Qhe2, c53505QKq);
                                                        break;
                                                    }
                                                    f5 = ((f4 - f6) / 2.0f) + f6;
                                                    z2 = false;
                                                }
                                            } else if (c53867Qhe != null) {
                                                color = C53867Qhe.A00(c53867Qhe, c53505QKq);
                                            }
                                        }
                                    } else if (f2 < 1.0f) {
                                        color = -16777216;
                                    } else if (f2 > 99.0f) {
                                        color = -1;
                                    } else {
                                        float f16 = (f2 + 16.0f) / 116.0f;
                                        float f17 = f2 > 8.0f ? f16 * f16 * f16 : f2 / 903.2963f;
                                        float f18 = f16 * f16 * f16;
                                        if (f18 <= 0.008856452f) {
                                            f18 = ((f16 * 116.0f) - 16.0f) / 903.2963f;
                                        }
                                        float[] fArr2 = QVN.A00;
                                        color = AbstractC43351vP.A02(fArr2[0] * f18, f17 * fArr2[1], f18 * fArr2[2]);
                                    }
                                }
                            }
                            color = (color & 16777215) | (iAlpha << 24);
                        }
                        if (i + 1 > iArr2.length) {
                            int i6 = i * 2;
                            if (i <= 4) {
                                i6 = 8;
                            }
                            int[] iArr5 = new int[i6];
                            System.arraycopy(iArr2, 0, iArr5, 0, i);
                            iArr2 = iArr5;
                        }
                        iArr2[i] = color;
                        if (i + 1 > iArr.length) {
                            Class<?> componentType = iArr.getClass().getComponentType();
                            int i7 = i * 2;
                            if (i <= 4) {
                                i7 = 8;
                            }
                            ?? r1 = (Object[]) Array.newInstance(componentType, i7);
                            System.arraycopy(iArr, 0, r1, 0, i);
                            iArr = r1;
                        }
                        iArr[i] = iArrTrimStateSet;
                        i++;
                    }
                }
            }
        }
        int[] iArr6 = new int[i];
        int[][] iArr7 = new int[i][];
        System.arraycopy(iArr2, 0, iArr6, 0, i);
        System.arraycopy(iArr, 0, iArr7, 0, i);
        return new ColorStateList(iArr7, iArr6);
    }

    @NeverInline
    public static ColorStateList A01(Resources.Theme theme, Resources resources, XmlPullParser xmlPullParser) {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                return A00(theme, resources, attributeSetAsAttributeSet, xmlPullParser);
            }
        } while (next != 1);
        throw new XmlPullParserException(AnonymousClass000.A00(52));
    }
}
