package p000X;

import android.graphics.Bitmap;
import java.util.Arrays;

/* loaded from: classes8.dex */
public abstract class JEI {
    public static final int A00(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width];
        int iHashCode = 0;
        for (int i = 0; i < height; i++) {
            bitmap.getPixels(iArr, 0, width, 0, i, width, 1);
            iHashCode += Arrays.hashCode(iArr);
        }
        return iHashCode;
    }
}
