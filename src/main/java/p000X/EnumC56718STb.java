package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: X.STb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56718STb {
    public boolean mClockSkewDetected;
    public final int value;
    public static final EnumC56718STb A01 = new EnumC56718STb("CHANNEL_CONNECTING", 0, 0);
    public static final EnumC56718STb A00 = new EnumC56718STb("CHANNEL_CONNECTED", 1, 1);
    public static final EnumC56718STb A02 = new EnumC56718STb("CHANNEL_DISCONNECTED", 2, 2);

    static {
        new EnumC56718STb(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 3, 3);
    }

    public EnumC56718STb(String str, int i, int i2) {
        this.value = i2;
    }
}
