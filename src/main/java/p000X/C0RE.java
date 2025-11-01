package p000X;

import com.facebook.common.util.ExifOrientation;
import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.RegularImmutableBiMap;

/* renamed from: X.0RE */
/* loaded from: classes.dex */
public abstract class C0RE {
    public static final ImmutableBiMap A00;
    public static final ImmutableBiMap A01;

    public static final int A00(ExifOrientation exifOrientation) {
        C24750yX.A0G(exifOrientation, 0);
        return A01(exifOrientation);
    }

    public static final int A01(ExifOrientation exifOrientation) {
        Number number = (Number) A00.get(exifOrientation);
        if (number != null) {
            return number.intValue();
        }
        return 0;
    }

    public static final ExifOrientation A02(ExifOrientation exifOrientation, int i) {
        ExifOrientation exifOrientation2 = (ExifOrientation) A01.get(Integer.valueOf(i));
        return exifOrientation2 == null ? exifOrientation : exifOrientation2;
    }

    static {
        C184698mQ c184698mQA00 = ImmutableBiMap.A00();
        c184698mQA00.A02(ExifOrientation.A04, 0);
        c184698mQA00.A02(ExifOrientation.A07, 90);
        c184698mQA00.A02(ExifOrientation.A05, 180);
        c184698mQA00.A02(ExifOrientation.A06, 270);
        RegularImmutableBiMap regularImmutableBiMapA01 = c184698mQA00.A01();
        A00 = regularImmutableBiMapA01;
        RegularImmutableBiMap regularImmutableBiMapA00 = regularImmutableBiMapA01.A00();
        C24750yX.A0C(regularImmutableBiMapA00);
        A01 = regularImmutableBiMapA00;
    }
}
