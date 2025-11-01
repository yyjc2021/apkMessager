package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;

/* renamed from: X.6rv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C146106rv implements C4ZN {
    @Override // p000X.C4ZN
    public InterfaceC90034Hy B6l() {
        return null;
    }

    @Override // p000X.C4ZN
    public C2D2 Cix(Bitmap bitmap, C4KU c4ku) {
        C24750yX.A0G(bitmap, 0);
        C24750yX.A0G(c4ku, 1);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width - 1;
        int i2 = height - 1;
        int[] iArr = new int[width * height];
        int i3 = 0;
        int i4 = 0;
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i5 = 0; i5 < height; i5++) {
            for (int i6 = 0; i6 < width; i6++) {
                if (Color.alpha(iArr[(i5 * width) + i6]) > 0) {
                    if (i6 < i) {
                        i = i6;
                    } else if (i6 > i4) {
                        i4 = i6;
                    }
                    if (i5 < i2) {
                        i2 = i5;
                    } else if (i5 > i3) {
                        i3 = i5;
                    }
                }
            }
        }
        if (i4 < i || i3 < i2) {
            return c4ku.A05(bitmap, i, i2, 1, 1);
        }
        C2D2 c2d2A05 = c4ku.A05(bitmap, i, i2, (i4 - i) + 1, (i3 - i2) + 1);
        int width2 = ((Bitmap) c2d2A05.A09()).getWidth();
        int height2 = ((Bitmap) c2d2A05.A09()).getHeight();
        int iMax = (Math.max(width2, height2) - width2) / 2;
        if (iMax <= 0) {
            return c2d2A05;
        }
        int i7 = width2 + (iMax * 2);
        Bitmap.Config config = ((Bitmap) c2d2A05.A09()).getConfig();
        if (config == null) {
            throw AnonymousClass001.A0O();
        }
        C2D2 c2d2A04 = c4ku.A04(config, i7, height2);
        new Canvas((Bitmap) c2d2A04.A09()).drawBitmap((Bitmap) c2d2A05.A09(), iMax, 0.0f, (Paint) null);
        return c2d2A04;
    }

    @Override // p000X.C4ZN
    public String getName() {
        return "TrimTransparentEdgesPostprocessor";
    }
}
