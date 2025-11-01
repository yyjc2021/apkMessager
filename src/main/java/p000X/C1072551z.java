package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;

/* renamed from: X.51z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1072551z {
    public static C1072551z A05;
    public static final PorterDuff.Mode A06 = PorterDuff.Mode.SRC_IN;
    public static final AnonymousClass520 A07 = new AnonymousClass520(6);
    public TypedValue A00;
    public InterfaceC161097gZ A01;
    public WeakHashMap A02;
    public boolean A03;
    public final WeakHashMap A04 = new WeakHashMap(0);

    public static synchronized PorterDuffColorFilter A00(PorterDuff.Mode mode, int i) {
        PorterDuffColorFilter porterDuffColorFilter;
        AnonymousClass520 anonymousClass520 = A07;
        int i2 = (i + 31) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) anonymousClass520.A03(Integer.valueOf(mode.hashCode() + i2));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
            anonymousClass520.A05(Integer.valueOf(C18N.A07(mode, i2)), porterDuffColorFilter);
        }
        return porterDuffColorFilter;
    }

    public static synchronized C1072551z A01() {
        C1072551z c1072551z;
        c1072551z = A05;
        if (c1072551z == null) {
            c1072551z = new C1072551z();
            A05 = c1072551z;
        }
        return c1072551z;
    }

    public static void A02(PorterDuff.Mode mode, Drawable drawable, int i) {
        drawable.mutate().setColorFilter(AnonymousClass525.A00(mode, i));
    }

    public static void A03(Drawable drawable, C157177Yq c157177Yq, int[] iArr) {
        ColorStateList colorStateList;
        int[] state = drawable.getState();
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            if (c157177Yq.A02) {
                colorStateList = c157177Yq.A00;
            } else {
                if (!c157177Yq.A03) {
                    drawable.clearColorFilter();
                    return;
                }
                colorStateList = null;
            }
            PorterDuff.Mode mode = c157177Yq.A03 ? c157177Yq.A01 : A06;
            drawable.setColorFilter((colorStateList == null || mode == null) ? null : A00(mode, colorStateList.getColorForState(iArr, 0)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0132 A[Catch: all -> 0x01a8, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0006, B:7:0x000e, B:9:0x0016, B:11:0x001a, B:64:0x012a, B:67:0x0132, B:69:0x0136, B:70:0x013d, B:72:0x0145, B:73:0x014f, B:75:0x0153, B:77:0x015b, B:78:0x015f, B:80:0x0163, B:82:0x0168, B:83:0x016b, B:85:0x0172, B:86:0x0177, B:88:0x017d, B:91:0x0184, B:92:0x019a, B:18:0x0030, B:20:0x003f, B:22:0x0045, B:23:0x0068, B:24:0x006f, B:34:0x00ab, B:35:0x00af, B:40:0x00e5, B:42:0x00eb, B:44:0x00ef, B:45:0x00f7, B:46:0x00fa, B:48:0x0100, B:51:0x0105, B:53:0x010c, B:55:0x0112, B:58:0x0117), top: B:98:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized ColorStateList A04(Context context, int i) {
        ColorStateList colorStateListA02;
        int i2;
        int i3;
        int i4;
        int iA01;
        C0AF c0af;
        WeakHashMap weakHashMap = this.A02;
        colorStateListA02 = null;
        if (weakHashMap != null && (c0af = (C0AF) weakHashMap.get(context)) != null) {
            colorStateListA02 = (ColorStateList) AbstractC07690Bw.A00(c0af, i);
        }
        if (colorStateListA02 == null) {
            InterfaceC161097gZ interfaceC161097gZ = this.A01;
            if (interfaceC161097gZ != null) {
                AnonymousClass526 anonymousClass526 = (AnonymousClass526) interfaceC161097gZ;
                if (i == 2132475925) {
                    i3 = C01872._name_removed__res_0x7f18001a;
                    colorStateListA02 = AbstractC08530Ft.A02(context, i3);
                    if (colorStateListA02 != null) {
                        WeakHashMap weakHashMap2 = this.A02;
                        if (weakHashMap2 == null) {
                            weakHashMap2 = new WeakHashMap();
                            this.A02 = weakHashMap2;
                        }
                        C0AF c0af2 = (C0AF) weakHashMap2.get(context);
                        if (c0af2 == null) {
                            c0af2 = new C0AF();
                            this.A02.put(context, c0af2);
                        }
                        int i5 = c0af2.A00;
                        if (i5 == 0 || i > c0af2.A02[i5 - 1]) {
                            if (c0af2.A01 && i5 >= c0af2.A02.length) {
                                AbstractC07690Bw.A01(c0af2);
                            }
                            int i6 = c0af2.A00;
                            int[] iArr = c0af2.A02;
                            if (i6 >= iArr.length) {
                                int i7 = (i6 + 1) * 4;
                                int i8 = 4;
                                while (true) {
                                    i2 = (1 << i8) - 12;
                                    if (i7 <= i2) {
                                        break;
                                    }
                                    i8++;
                                    if (i8 >= 32) {
                                        i2 = i7;
                                        break;
                                    }
                                }
                                int i9 = i2 / 4;
                                int[] iArrCopyOf = Arrays.copyOf(iArr, i9);
                                C24750yX.A0C(iArrCopyOf);
                                c0af2.A02 = iArrCopyOf;
                                Object[] objArrCopyOf = Arrays.copyOf(c0af2.A03, i9);
                                C24750yX.A0C(objArrCopyOf);
                                c0af2.A03 = objArrCopyOf;
                            }
                            c0af2.A02[i6] = i;
                            c0af2.A03[i6] = colorStateListA02;
                            c0af2.A00 = i6 + 1;
                        } else {
                            c0af2.A08(i, colorStateListA02);
                        }
                    }
                } else {
                    if (i == 2132410407) {
                        i3 = C01872._name_removed__res_0x7f18001c;
                    } else {
                        if (i == 2132475951) {
                            int[][] iArr2 = new int[3][];
                            int[] iArr3 = new int[3];
                            ColorStateList colorStateListA022 = AnonymousClass523.A02(context, R.attr._name_removed__res_0x7f040250);
                            if (colorStateListA022 == null || !colorStateListA022.isStateful()) {
                                iArr2[0] = AnonymousClass523.A02;
                                iArr3[0] = AnonymousClass523.A00(context, R.attr._name_removed__res_0x7f040250);
                                iArr2[1] = AnonymousClass523.A01;
                                iArr3[1] = AnonymousClass523.A01(context, R.attr._name_removed__res_0x7f04023d);
                                iArr2[2] = AnonymousClass523.A03;
                                iArr3[2] = AnonymousClass523.A01(context, R.attr._name_removed__res_0x7f040250);
                            } else {
                                int[] iArr4 = AnonymousClass523.A02;
                                iArr2[0] = iArr4;
                                iArr3[0] = colorStateListA022.getColorForState(iArr4, 0);
                                iArr2[1] = AnonymousClass523.A01;
                                iArr3[1] = AnonymousClass523.A01(context, R.attr._name_removed__res_0x7f04023d);
                                iArr2[2] = AnonymousClass523.A03;
                                iArr3[2] = colorStateListA022.getDefaultColor();
                            }
                            colorStateListA02 = new ColorStateList(iArr2, iArr3);
                        } else {
                            if (i == 2132475919) {
                                i4 = R.attr._name_removed__res_0x7f04023c;
                            } else if (i == 2132475915) {
                                iA01 = 0;
                                int iA012 = AnonymousClass523.A01(context, R.attr._name_removed__res_0x7f04023e);
                                colorStateListA02 = new ColorStateList(new int[][]{AnonymousClass523.A02, AnonymousClass523.A05, AnonymousClass523.A04, AnonymousClass523.A03}, new int[]{AnonymousClass523.A00(context, R.attr._name_removed__res_0x7f04023c), AbstractC43351vP.A05(iA012, iA01), AbstractC43351vP.A05(iA012, iA01), iA01});
                            } else if (i == 2132475918) {
                                i4 = R.attr._name_removed__res_0x7f04023a;
                            } else if (i != R.drawable.abc_spinner_mtrl_am_alpha && i != 2132475948) {
                                int[] iArr5 = anonymousClass526.A04;
                                for (int i10 = 0; i10 < 7; i10++) {
                                    if (iArr5[i10] == i) {
                                        colorStateListA02 = AnonymousClass523.A02(context, R.attr._name_removed__res_0x7f04023f);
                                        break;
                                    }
                                }
                                int[] iArr6 = anonymousClass526.A05;
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= 2) {
                                        int[] iArr7 = anonymousClass526.A03;
                                        int i12 = 0;
                                        while (true) {
                                            if (i12 < 4) {
                                                if (iArr7[i12] == i) {
                                                    i3 = C01872._name_removed__res_0x7f180018;
                                                    break;
                                                }
                                                i12++;
                                            } else if (i == 2132475945) {
                                                i3 = C01872._name_removed__res_0x7f18001b;
                                            }
                                        }
                                    } else {
                                        if (iArr6[i11] == i) {
                                            i3 = C01872._name_removed__res_0x7f180019;
                                            break;
                                        }
                                        i11++;
                                    }
                                }
                                colorStateListA02 = null;
                            }
                            iA01 = AnonymousClass523.A01(context, i4);
                            int iA0122 = AnonymousClass523.A01(context, R.attr._name_removed__res_0x7f04023e);
                            colorStateListA02 = new ColorStateList(new int[][]{AnonymousClass523.A02, AnonymousClass523.A05, AnonymousClass523.A04, AnonymousClass523.A03}, new int[]{AnonymousClass523.A00(context, R.attr._name_removed__res_0x7f04023c), AbstractC43351vP.A05(iA0122, iA01), AbstractC43351vP.A05(iA0122, iA01), iA01});
                        }
                        if (colorStateListA02 != null) {
                        }
                    }
                    colorStateListA02 = AbstractC08530Ft.A02(context, i3);
                    if (colorStateListA02 != null) {
                    }
                }
            } else {
                colorStateListA02 = null;
                if (colorStateListA02 != null) {
                }
            }
        }
        return colorStateListA02;
    }

    public synchronized Drawable A05(Context context, int i) {
        return A06(context, i, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x022a, code lost:
    
        if (r15 == com.facebook.orca.R.drawable.abc_dialog_material_background) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x022c, code lost:
    
        r0 = android.R.attr.colorBackground;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e5 A[Catch: all -> 0x0265, TryCatch #0 {, blocks: (B:4:0x0002, B:6:0x0006, B:8:0x0012, B:10:0x0016, B:124:0x025b, B:125:0x0264, B:12:0x0023, B:14:0x0027, B:15:0x002e, B:25:0x0069, B:30:0x0074, B:51:0x012e, B:33:0x0092, B:35:0x00b0, B:37:0x00b6, B:39:0x00bc, B:40:0x00c7, B:42:0x00d0, B:44:0x00d6, B:46:0x00dc, B:47:0x00f8, B:48:0x010f, B:60:0x0154, B:62:0x015a, B:64:0x0160, B:68:0x0170, B:69:0x0177, B:77:0x01b7, B:78:0x01db, B:76:0x018f, B:80:0x01e5, B:81:0x01ee, B:113:0x023a, B:115:0x024b, B:92:0x0201, B:93:0x0205, B:96:0x020a, B:100:0x0213, B:101:0x0217, B:103:0x021b, B:104:0x021e, B:112:0x0230, B:84:0x01f3, B:119:0x0254), top: B:129:0x0002 }] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v19, types: [android.graphics.drawable.Drawable, android.graphics.drawable.LayerDrawable] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r3v7, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized Drawable A06(Context context, int i, boolean z) {
        ?? Mutate;
        int i2;
        int iRound;
        PorterDuff.Mode mode;
        int i3;
        Drawable drawableFindDrawableByLayerId;
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        WeakReference weakReference;
        if (!this.A03) {
            this.A03 = true;
            Drawable drawableA05 = A05(context, C01903.abc_vector_test);
            if (drawableA05 == null || (!(drawableA05 instanceof AnonymousClass522) && !"android.graphics.drawable.VectorDrawable".equals(AnonymousClass001.A0Y(drawableA05)))) {
                this.A03 = false;
                throw AnonymousClass001.A0P("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
        TypedValue typedValue = this.A00;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.A00 = typedValue;
        }
        context.getResources().getValue(i, typedValue, true);
        long j = (typedValue.assetCookie << 32) | typedValue.data;
        try {
            WeakHashMap weakHashMap = this.A04;
            AnonymousClass033 anonymousClass033 = (AnonymousClass033) weakHashMap.get(context);
            Mutate = 0;
            Mutate = 0;
            Mutate = 0;
            if (anonymousClass033 != null && (weakReference = (WeakReference) anonymousClass033.A06(j)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    Mutate = constantState.newDrawable(context.getResources());
                } else {
                    anonymousClass033.A0B(j);
                }
            }
            if (Mutate == 0) {
                if (this.A01 == null) {
                    Mutate = 0;
                } else {
                    if (i == 2132475923) {
                        Mutate = new LayerDrawable(new Drawable[]{A05(context, C01903.abc_cab_background_internal_bg), A05(context, C01892.abc_cab_background_top_mtrl_alpha)});
                    } else if (i == 2132475944) {
                        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190002);
                        Drawable drawableA052 = A05(context, C01903.abc_star_black_48dp);
                        Drawable drawableA053 = A05(context, C01903.abc_star_half_black_48dp);
                        if ((drawableA052 instanceof BitmapDrawable) && drawableA052.getIntrinsicWidth() == dimensionPixelSize && drawableA052.getIntrinsicHeight() == dimensionPixelSize) {
                            bitmapDrawable = (BitmapDrawable) drawableA052;
                            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
                        } else {
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(bitmapCreateBitmap);
                            drawableA052.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                            drawableA052.draw(canvas);
                            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
                        }
                        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
                        if (!(drawableA053 instanceof BitmapDrawable) || drawableA053.getIntrinsicWidth() != dimensionPixelSize || drawableA053.getIntrinsicHeight() != dimensionPixelSize) {
                            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                            drawableA053.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                            drawableA053.draw(canvas2);
                            drawableA053 = new BitmapDrawable(bitmapCreateBitmap2);
                        }
                        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, drawableA053, bitmapDrawable2});
                        layerDrawable.setId(0, android.R.id.background);
                        layerDrawable.setId(1, android.R.id.secondaryProgress);
                        layerDrawable.setId(2, android.R.id.progress);
                        Mutate = layerDrawable;
                    } else {
                        Mutate = 0;
                    }
                    if (Mutate != 0) {
                        Mutate.setChangingConfigurations(typedValue.changingConfigurations);
                        Drawable.ConstantState constantState2 = Mutate.getConstantState();
                        if (constantState2 != null) {
                            AnonymousClass033 anonymousClass0332 = (AnonymousClass033) weakHashMap.get(context);
                            if (anonymousClass0332 == null) {
                                anonymousClass0332 = new AnonymousClass033();
                                weakHashMap.put(context, anonymousClass0332);
                            }
                            anonymousClass0332.A0D(j, AbstractC93734aB.A1C(constantState2));
                        }
                    }
                }
            }
            if (Mutate == 0) {
                Mutate = context.getDrawable(i);
            }
            if (Mutate != 0) {
                ColorStateList colorStateListA04 = A04(context, i);
                if (colorStateListA04 != null) {
                    Mutate = Mutate.mutate();
                    Mutate.setTintList(colorStateListA04);
                    if (this.A01 != null && i == 2132475951) {
                        Mutate.setTintMode(PorterDuff.Mode.MULTIPLY);
                    }
                } else {
                    InterfaceC161097gZ interfaceC161097gZ = this.A01;
                    if (interfaceC161097gZ != null) {
                        LayerDrawable layerDrawable2 = Mutate;
                        if (i == 2132475947) {
                            LayerDrawable layerDrawable3 = layerDrawable2;
                            Drawable drawableFindDrawableByLayerId2 = layerDrawable3.findDrawableByLayerId(android.R.id.background);
                            int iA01 = AnonymousClass523.A01(context, R.attr._name_removed__res_0x7f04023f);
                            mode = AnonymousClass525.A02;
                            A02(mode, drawableFindDrawableByLayerId2, iA01);
                            A02(mode, layerDrawable3.findDrawableByLayerId(android.R.id.secondaryProgress), AnonymousClass523.A01(context, R.attr._name_removed__res_0x7f04023f));
                            drawableFindDrawableByLayerId = layerDrawable3.findDrawableByLayerId(android.R.id.progress);
                            i3 = R.attr._name_removed__res_0x7f04023d;
                        } else {
                            if (i == 2132475944) {
                                LayerDrawable layerDrawable4 = layerDrawable2;
                                Drawable drawableFindDrawableByLayerId3 = layerDrawable4.findDrawableByLayerId(android.R.id.background);
                                int iA00 = AnonymousClass523.A00(context, R.attr._name_removed__res_0x7f04023f);
                                mode = AnonymousClass525.A02;
                                A02(mode, drawableFindDrawableByLayerId3, iA00);
                                Drawable drawableFindDrawableByLayerId4 = layerDrawable4.findDrawableByLayerId(android.R.id.secondaryProgress);
                                i3 = R.attr._name_removed__res_0x7f04023d;
                                A02(mode, drawableFindDrawableByLayerId4, AnonymousClass523.A01(context, R.attr._name_removed__res_0x7f04023d));
                                drawableFindDrawableByLayerId = layerDrawable4.findDrawableByLayerId(android.R.id.progress);
                            }
                            if (interfaceC161097gZ == null) {
                                AnonymousClass526 anonymousClass526 = (AnonymousClass526) interfaceC161097gZ;
                                PorterDuff.Mode mode2 = AnonymousClass525.A02;
                                int[] iArr = anonymousClass526.A02;
                                boolean z2 = false;
                                int i4 = 0;
                                while (true) {
                                    if (iArr[i4] != i) {
                                        i4++;
                                        if (i4 >= 3) {
                                            break;
                                        }
                                    } else {
                                        z2 = true;
                                        break;
                                    }
                                }
                                if (z2) {
                                    i2 = R.attr._name_removed__res_0x7f04023f;
                                } else {
                                    int[] iArr2 = anonymousClass526.A01;
                                    int i5 = 0;
                                    while (true) {
                                        if (iArr2[i5] == i) {
                                            i2 = R.attr._name_removed__res_0x7f04023d;
                                            break;
                                        }
                                        i5++;
                                        if (i5 >= 7) {
                                            int[] iArr3 = anonymousClass526.A00;
                                            int i6 = 0;
                                            while (true) {
                                                if (iArr3[i6] == i) {
                                                    mode2 = PorterDuff.Mode.MULTIPLY;
                                                    break;
                                                }
                                                i6++;
                                                if (i6 >= 3) {
                                                    if (i == 2132410393) {
                                                        iRound = Math.round(40.8f);
                                                        i2 = android.R.attr.colorForeground;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                iRound = -1;
                                Drawable drawableMutate = Mutate.mutate();
                                drawableMutate.setColorFilter(AnonymousClass525.A00(mode2, AnonymousClass523.A01(context, i2)));
                                if (iRound != -1) {
                                    drawableMutate.setAlpha(iRound);
                                }
                            } else if (z) {
                                Mutate = 0;
                            }
                        }
                        A02(mode, drawableFindDrawableByLayerId, AnonymousClass523.A01(context, i3));
                    } else if (interfaceC161097gZ == null) {
                    }
                }
            }
            if (Mutate != 0) {
                AnonymousClass521.A02(Mutate);
            }
        } catch (Throwable th) {
            throw th;
        }
        return Mutate;
    }
}
