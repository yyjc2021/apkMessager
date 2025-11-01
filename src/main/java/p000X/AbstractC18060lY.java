package p000X;

import com.facebook.common.util.ExifOrientation;

/* renamed from: X.0lY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC18060lY {
    public static final ExifOrientation A00(int i) {
        for (ExifOrientation exifOrientation : ExifOrientation.A00) {
            if (i == exifOrientation.exifValue) {
                return exifOrientation;
            }
        }
        throw AbstractC10760Rg.A03("Invalid ExifInterface Orientation: ", i);
    }
}
