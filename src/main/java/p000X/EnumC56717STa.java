package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: X.STa, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56717STa {
    public static final EnumC56717STa A00;
    public static final EnumC56717STa A01;
    public static final EnumC56717STa A02;
    public final int mCppValue;

    static {
        new EnumC56717STa(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, 0);
        new EnumC56717STa("ATTITUDE", 1, 1);
        new EnumC56717STa("GRAVITY", 2, 2);
        new EnumC56717STa("ACCELERATION", 3, 3);
        new EnumC56717STa("ROTATION_RATE", 4, 4);
        A01 = new EnumC56717STa("RAW_GYROSCOPE", 5, 5);
        A00 = new EnumC56717STa("RAW_ACCELEROMETER", 6, 6);
        A02 = new EnumC56717STa("RAW_MAGNETOMETER", 7, 7);
    }

    public EnumC56717STa(String str, int i, int i2) {
        this.mCppValue = i2;
    }
}
