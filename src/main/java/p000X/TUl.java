package p000X;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.SparseIntArray;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes11.dex */
public final class TUl {
    public float A00;
    public float A01;
    public int A02;
    public Bitmap A03;
    public Bitmap A04;
    public Rect A05;
    public Integer A06;
    public Integer A07;
    public Integer A08;
    public Set A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    public static final int A00(int i, int i2, int i3) {
        float f = i2 / 255.0f;
        float f2 = 1.0f - f;
        return Color.argb(255, Math.round((Color.red(i) * f) + (Color.red(i3) * f2)), Math.round((Color.green(i) * f) + (Color.green(i3) * f2)), Math.round((Color.blue(i) * f) + (Color.blue(i3) * f2)));
    }

    public static final int A01(int i, int i2, int i3, int i4, int i5) {
        return Color.argb(Math.round(i4 / i5), Math.round(i / i5), Math.round(i2 / i5), Math.round(i3 / i5));
    }

    private final Rect A02() {
        Rect rect = this.A05;
        int iMax = Math.max(0, rect.left);
        int i = rect.right;
        Bitmap bitmap = this.A03;
        int iMin = Math.min(i, bitmap.getWidth());
        int iMax2 = Math.max(0, rect.top);
        int iMin2 = Math.min(rect.bottom, bitmap.getHeight());
        if (iMax >= iMin || iMax2 >= iMin2) {
            return null;
        }
        return new Rect(iMax, iMax2, iMin, iMin2);
    }

    /* JADX WARN: Removed duplicated region for block: B:267:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(TUl tUl) {
        Integer numValueOf;
        int iA01;
        Bitmap bitmap;
        int iA012;
        if (tUl.A0A) {
            return;
        }
        int iBlue = 0;
        tUl.A0A = true;
        if (!tUl.A0C && (bitmap = tUl.A04) != null) {
            int iRed = 0;
            Rect rectA02 = tUl.A02();
            if (rectA02 != null) {
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int iWidth = rectA02.width();
                int iHeight = rectA02.height();
                int width = bitmap.getWidth() * bitmap.getHeight();
                int[] iArr = new int[width];
                int iGreen = 0;
                int iBlue2 = 0;
                bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, iWidth, iHeight);
                int i = 1;
                int iRed2 = 0;
                for (int i2 = 0; i2 < width; i2++) {
                    int i3 = iArr[i2];
                    int iAlpha = Color.alpha(i3);
                    if (iAlpha >= i) {
                        if (iAlpha > i) {
                            hashSetA0x.clear();
                            i = iAlpha;
                            iRed2 = 0;
                            iGreen = 0;
                            iBlue2 = 0;
                        }
                        AnonymousClass001.A1J(hashSetA0x, i2);
                        iRed2 += Color.red(i3);
                        iGreen += Color.green(i3);
                        iBlue2 += Color.blue(i3);
                    }
                }
                if (hashSetA0x.isEmpty()) {
                    iA012 = 0;
                } else {
                    int size = hashSetA0x.size();
                    if (i == 255) {
                        iA012 = A01(iRed2, iGreen, iBlue2, size * 255, size);
                    } else {
                        int[] iArr2 = new int[width];
                        tUl.A03.getPixels(iArr2, 0, iWidth, rectA02.left, rectA02.top, iWidth, iHeight);
                        Iterator it = hashSetA0x.iterator();
                        int iGreen2 = 0;
                        int iBlue3 = 0;
                        while (it.hasNext()) {
                            int i4 = iArr2[C18P.A08(it)];
                            iRed += Color.red(i4);
                            iGreen2 += Color.green(i4);
                            iBlue3 += Color.blue(i4);
                        }
                        iA012 = A01(iRed, iGreen2, iBlue3, size * 255, size);
                    }
                }
                tUl.A02 = iA012;
                if (iA012 == 0) {
                    return;
                } else {
                    tUl.A0C = true;
                }
            }
        }
        int iIntValue = ((Color.alpha(tUl.A02) == 255 && !tUl.A0B && tUl.A01 == 0.0f) ? tUl.A00 >= 2.0f ? C0RG.A00 : C0RG.A01 : C0RG.A0C).intValue();
        Rect rectA022 = tUl.A02();
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (rectA022 == null) {
                    return;
                }
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int iWidth2 = rectA022.width();
                int iHeight2 = rectA022.height();
                int i5 = iWidth2 * iHeight2;
                int[] iArr3 = new int[i5];
                Bitmap bitmap2 = tUl.A04;
                if (bitmap2 == null) {
                    return;
                }
                bitmap2.getPixels(iArr3, 0, iWidth2, 0, 0, iWidth2, iHeight2);
                for (int i6 = 0; i6 < i5; i6++) {
                    if (Color.alpha(iArr3[i6]) > Color.alpha(tUl.A02) * 0.35d) {
                        AnonymousClass001.A1J(hashSetA0x2, i6);
                    }
                }
                int[] iArr4 = new int[i5];
                tUl.A03.getPixels(iArr4, 0, iWidth2, rectA022.left, rectA022.top, iWidth2, iHeight2);
                Iterator it2 = hashSetA0x2.iterator();
                int size2 = hashSetA0x2.size();
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int iGreen3 = 0;
                int iRed3 = 0;
                while (it2.hasNext()) {
                    int iA08 = C18P.A08(it2);
                    A05(hashSetA0x3, hashSetA0x2, iA08, iWidth2, iHeight2);
                    if (Color.alpha(iArr3[iA08]) < Color.alpha(tUl.A02)) {
                        size2--;
                    } else {
                        int i7 = iArr4[iA08];
                        iRed3 += Color.red(i7);
                        iGreen3 += Color.green(i7);
                        iBlue += Color.blue(i7);
                    }
                }
                if (size2 == 0) {
                    return;
                }
                tUl.A07 = Integer.valueOf(A01(iRed3, iGreen3, iBlue, size2 * 255, size2));
                Iterator it3 = hashSetA0x3.iterator();
                int size3 = hashSetA0x3.size();
                int iRed4 = 0;
                int iGreen4 = 0;
                int iBlue4 = 0;
                while (it3.hasNext()) {
                    int i8 = iArr4[C18P.A08(it3)];
                    iRed4 += Color.red(i8);
                    iGreen4 += Color.green(i8);
                    iBlue4 += Color.blue(i8);
                }
                if (size3 == 0) {
                    return;
                }
                tUl.A06 = Integer.valueOf(A01(iRed4, iGreen4, iBlue4, size3 * 255, size3));
                numValueOf = tUl.A08;
                if (numValueOf == null) {
                    return;
                }
                float f = tUl.A01;
                if (f <= 0.0f) {
                    return;
                }
                int iIntValue2 = numValueOf.intValue();
                int iAlpha2 = Color.alpha(iIntValue2);
                if (f < 2.0f) {
                    iAlpha2 = AbstractC36435HSq.A0A(iAlpha2, f / 2.0f);
                }
                if (iAlpha2 != 255) {
                    int iRed5 = 0;
                    int iGreen5 = 0;
                    int iBlue5 = 0;
                    int iAlpha3 = 0;
                    int i9 = 0;
                    for (int i10 = 0; i10 < i5; i10++) {
                        int i11 = iArr3[i10];
                        if (Color.alpha(i11) > 0 && Color.alpha(i11) < 255) {
                            i9++;
                            iRed5 += Color.red(i11);
                            iGreen5 += Color.green(i11);
                            iBlue5 += Color.blue(i11);
                            iAlpha3 += Color.alpha(i11);
                        }
                    }
                    if (i9 == 0) {
                        return;
                    }
                    int iA013 = A01(iRed5, iGreen5, iBlue5, iAlpha3, i9);
                    Integer num = tUl.A06;
                    if (num == null) {
                        throw AnonymousClass001.A0O();
                    }
                    iA01 = A00(iIntValue2, iAlpha2, A00(iA013, Color.alpha(iA013), num.intValue()));
                }
            } else {
                if (rectA022 == null) {
                    return;
                }
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                int iWidth3 = rectA022.width();
                int iHeight3 = rectA022.height();
                int i12 = iWidth3 * iHeight3;
                int[] iArr5 = new int[i12];
                Bitmap bitmap3 = tUl.A04;
                if (bitmap3 == null) {
                    return;
                }
                bitmap3.getPixels(iArr5, 0, iWidth3, 0, 0, iWidth3, iHeight3);
                for (int i13 = 0; i13 < i12; i13++) {
                    if (Color.alpha(iArr5[i13]) > 0) {
                        AnonymousClass001.A1J(hashSetA0x4, i13);
                    }
                }
                int[] iArr6 = new int[i12];
                tUl.A03.getPixels(iArr6, 0, iWidth3, rectA022.left, rectA022.top, iWidth3, iHeight3);
                Iterator it4 = hashSetA0x4.iterator();
                int size4 = hashSetA0x4.size();
                HashSet hashSetA0x5 = AnonymousClass001.A0x();
                int iGreen6 = 0;
                int iRed6 = 0;
                while (it4.hasNext()) {
                    int iA082 = C18P.A08(it4);
                    A05(hashSetA0x5, hashSetA0x4, iA082, iWidth3, iHeight3);
                    if (Color.alpha(iArr5[iA082]) < Color.alpha(tUl.A02)) {
                        size4--;
                    } else {
                        int i14 = iArr6[iA082];
                        iRed6 += Color.red(i14);
                        iGreen6 += Color.green(i14);
                        iBlue += Color.blue(i14);
                    }
                }
                if (size4 == 0) {
                    return;
                }
                tUl.A07 = Integer.valueOf(A01(iRed6, iGreen6, iBlue, size4 * 255, size4));
                Iterator it5 = hashSetA0x5.iterator();
                int size5 = hashSetA0x5.size();
                int iGreen7 = 0;
                int iBlue6 = 0;
                int iRed7 = 0;
                while (it5.hasNext()) {
                    int i15 = iArr6[C18P.A08(it5)];
                    iRed7 += Color.red(i15);
                    iGreen7 += Color.green(i15);
                    iBlue6 += Color.blue(i15);
                }
                if (size5 == 0) {
                    return;
                } else {
                    iA01 = A01(iRed7, iGreen7, iBlue6, size5 * 255, size5);
                }
            }
            numValueOf = Integer.valueOf(iA01);
        } else {
            if (rectA022 == null) {
                return;
            }
            HashSet hashSetA0x6 = AnonymousClass001.A0x();
            int iWidth4 = rectA022.width();
            int iHeight4 = rectA022.height();
            int i16 = iWidth4 * iHeight4;
            int[] iArr7 = new int[i16];
            tUl.A03.getPixels(iArr7, 0, iWidth4, rectA022.left, rectA022.top, iWidth4, iHeight4);
            boolean z = false;
            for (int i17 = 0; i17 < i16; i17++) {
                if (tUl.A02 == iArr7[i17]) {
                    int i18 = i17 / iWidth4;
                    int i19 = i17 % iWidth4;
                    AnonymousClass001.A1J(hashSetA0x6, i17);
                    if (i18 > 0) {
                        if (i19 > 0) {
                            AnonymousClass001.A1J(hashSetA0x6, (((i18 - 1) * iWidth4) + i19) - 1);
                        }
                        int i20 = ((i18 - 1) * iWidth4) + i19;
                        AnonymousClass001.A1J(hashSetA0x6, i20);
                        if (i19 < iWidth4 - 1) {
                            AnonymousClass001.A1J(hashSetA0x6, i20 + 1);
                        }
                    }
                    if (i19 > 0) {
                        AnonymousClass001.A1J(hashSetA0x6, ((i18 * iWidth4) + i19) - 1);
                    }
                    int i21 = iWidth4 - 1;
                    if (i19 < i21) {
                        AnonymousClass001.A1J(hashSetA0x6, (i18 * iWidth4) + i19 + 1);
                    }
                    int i22 = iHeight4 - 1;
                    if (i18 < i22 && i19 > 0) {
                        AnonymousClass001.A1J(hashSetA0x6, (((i18 + 1) * iWidth4) + i19) - 1);
                    }
                    if (i18 < i22) {
                        AnonymousClass001.A1J(hashSetA0x6, ((i18 + 1) * iWidth4) + i19);
                    }
                    if (i18 < i22 && i19 < i21) {
                        AnonymousClass001.A1J(hashSetA0x6, ((i18 + 1) * iWidth4) + i19 + 1);
                    }
                    z = true;
                }
            }
            numValueOf = null;
            tUl.A07 = !z ? null : Integer.valueOf(tUl.A02);
            HashSet hashSetA0x7 = AnonymousClass001.A0x();
            Iterator it6 = hashSetA0x6.iterator();
            while (it6.hasNext()) {
                A05(hashSetA0x7, hashSetA0x6, C18P.A08(it6), iWidth4, iHeight4);
            }
            SparseIntArray sparseIntArray = new SparseIntArray();
            Iterator it7 = hashSetA0x7.iterator();
            int i23 = 0;
            int i24 = 0;
            int iRed8 = 0;
            int iGreen8 = 0;
            int iBlue7 = 0;
            while (it7.hasNext()) {
                int i25 = iArr7[C18P.A08(it7)];
                int i26 = sparseIntArray.get(i25, 0) + 1;
                sparseIntArray.put(i25, i26);
                if (i26 > i24) {
                    numValueOf = Integer.valueOf(i25);
                    i24 = i26;
                }
                iRed8 += Color.red(i25);
                iGreen8 += Color.green(i25);
                iBlue7 += Color.blue(i25);
                i23++;
            }
            if (i23 == 0) {
                return;
            }
            if (i24 / i23 <= 0.7f) {
                iA01 = A01(iRed8, iGreen8, iBlue7, i23 * 255, i23);
                numValueOf = Integer.valueOf(iA01);
            }
        }
        tUl.A06 = numValueOf;
    }

    public static void A04(Set set, Set set2, int i) {
        Integer numValueOf = Integer.valueOf(i);
        if (set.contains(numValueOf)) {
            return;
        }
        set2.add(numValueOf);
    }

    public static final void A05(Set set, Set set2, int i, int i2, int i3) {
        int i4 = i / i2;
        int i5 = i % i2;
        if (i4 > 0) {
            if (i5 > 0) {
                A04(set2, set, (((i4 - 1) * i2) + i5) - 1);
            }
            int i6 = ((i4 - 1) * i2) + i5;
            A04(set2, set, i6);
            if (i5 < i2 - 1) {
                A04(set2, set, i6 + 1);
            }
        }
        if (i5 > 0) {
            A04(set2, set, ((i4 * i2) + i5) - 1);
        }
        int i7 = i2 - 1;
        if (i5 < i7) {
            A04(set2, set, (i4 * i2) + i5 + 1);
        }
        int i8 = i3 - 1;
        if (i4 < i8 && i5 > 0) {
            A04(set2, set, (((i4 + 1) * i2) + i5) - 1);
        }
        if (i4 < i8) {
            A04(set2, set, ((i4 + 1) * i2) + i5);
        }
        if (i4 >= i8 || i5 >= i7) {
            return;
        }
        Integer numValueOf = Integer.valueOf(((i4 + 1) * i2) + i5 + 1);
        if (set2.contains(numValueOf)) {
            return;
        }
        set.add(numValueOf);
    }
}
