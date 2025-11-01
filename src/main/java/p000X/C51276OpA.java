package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.OpA, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51276OpA extends AbstractC51275Op9 {
    public static Font A00(FontFamily fontFamily, int i) {
        FontStyle fontStyle = new FontStyle((i & 1) != 0 ? 700 : 400, AnonymousClass001.A1N(i & 2) ? 1 : 0);
        Font font = fontFamily.getFont(0);
        FontStyle style = font.getStyle();
        int iA0D = (AbstractC36435HSq.A0D(fontStyle.getWeight(), style.getWeight()) / 100) + (fontStyle.getSlant() == style.getSlant() ? 0 : 2);
        for (int i2 = 1; i2 < fontFamily.getSize(); i2++) {
            Font font2 = fontFamily.getFont(i2);
            FontStyle style2 = font2.getStyle();
            int iA0D2 = (AbstractC36435HSq.A0D(fontStyle.getWeight(), style2.getWeight()) / 100) + (fontStyle.getSlant() == style2.getSlant() ? 0 : 2);
            if (iA0D2 < iA0D) {
                font = font2;
                iA0D = iA0D2;
            }
        }
        return font;
    }

    @Override // p000X.AbstractC51275Op9
    public Typeface A01(Context context, Resources resources, C54179Qxl c54179Qxl, int i) throws IOException {
        Typeface typefaceBuild = null;
        try {
            FontFamily.Builder builder = null;
            for (PrD prD : c54179Qxl.A00) {
                try {
                    Font fontBuild = new Font.Builder(resources, prD.A00).setWeight(prD.A02).setSlant(prD.A05 ? 1 : 0).setTtcIndex(prD.A01).setFontVariationSettings(prD.A04).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            typefaceBuild = new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(A00(fontFamilyBuild, i).getStyle()).build();
            return typefaceBuild;
        } catch (Exception unused2) {
            return typefaceBuild;
        }
    }

    @Override // p000X.AbstractC51275Op9
    public Typeface A02(Context context, Resources resources, String str, int i, int i2) throws IOException {
        try {
            Font fontBuild = new Font.Builder(resources, i).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p000X.AbstractC51275Op9
    public Typeface A03(Context context, C52630Pqc[] c52630PqcArr, int i) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily.Builder builder = null;
            for (C52630Pqc c52630Pqc : c52630PqcArr) {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(c52630Pqc.A03, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(c52630Pqc.A02).setSlant(c52630Pqc.A04 ? 1 : 0).setTtcIndex(c52630Pqc.A01).build();
                            if (builder == null) {
                                builder = new FontFamily.Builder(fontBuild);
                            } else {
                                builder.addFont(fontBuild);
                            }
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                            }
                            throw th;
                        }
                    } else {
                        continue;
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(A00(fontFamilyBuild, i).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // p000X.AbstractC51275Op9
    public C52630Pqc A04(C52630Pqc[] c52630PqcArr, int i) {
        throw AnonymousClass001.A0T("Do not use this function in API 29 or later.");
    }
}
