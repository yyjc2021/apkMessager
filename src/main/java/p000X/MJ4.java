package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MJ4 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MJ4[] A01;
    public static final MJ4 A02;
    public static final MJ4 A03;
    public static final MJ4 A04;
    public static final MJ4 A05;
    public final String tagType;

    static {
        MJ4 mj4 = new MJ4("USER", 0, "User");
        A05 = mj4;
        MJ4 mj42 = new MJ4("PAGE", 1, "Page");
        A02 = mj42;
        MJ4 mj43 = new MJ4("PRODUCT", 2, "Product");
        A03 = mj43;
        MJ4 mj44 = new MJ4(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 3, "Unknown");
        A04 = mj44;
        MJ4[] mj4Arr = {mj4, mj42, mj43, mj44};
        A01 = mj4Arr;
        A00 = AbstractC269016z.A00(mj4Arr);
    }

    public MJ4(String str, int i, String str2) {
        this.tagType = str2;
    }

    public static MJ4 valueOf(String str) {
        return (MJ4) Enum.valueOf(MJ4.class, str);
    }

    public static MJ4[] values() {
        return (MJ4[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.tagType;
    }
}
