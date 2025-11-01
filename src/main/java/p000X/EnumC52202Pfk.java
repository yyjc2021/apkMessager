package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pfk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52202Pfk {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52202Pfk[] A01;
    public static final EnumC52202Pfk A02;
    public static final EnumC52202Pfk A03;
    public static final EnumC52202Pfk A04;
    public static final EnumC52202Pfk A05;
    public static final EnumC52202Pfk A06;
    public static final EnumC52202Pfk A07;
    public static final EnumC52202Pfk A08;
    public static final EnumC52202Pfk A09;
    public static final EnumC52202Pfk A0A;
    public final int renderingOrder;

    static {
        EnumC52202Pfk enumC52202Pfk = new EnumC52202Pfk("LAYOUT", 0, 0);
        A05 = enumC52202Pfk;
        EnumC52202Pfk enumC52202Pfk2 = new EnumC52202Pfk("TEMPLATER", 1, 1);
        A08 = enumC52202Pfk2;
        EnumC52202Pfk enumC52202Pfk3 = new EnumC52202Pfk("SEGMENT", 2, 2);
        A07 = enumC52202Pfk3;
        EnumC52202Pfk enumC52202Pfk4 = new EnumC52202Pfk("TRANSITION", 3, 3);
        A09 = enumC52202Pfk4;
        EnumC52202Pfk enumC52202Pfk5 = new EnumC52202Pfk("EFFECT", 4, 4);
        A02 = enumC52202Pfk5;
        EnumC52202Pfk enumC52202Pfk6 = new EnumC52202Pfk("FILTER_PREPROCESS", 5, 5);
        A04 = enumC52202Pfk6;
        EnumC52202Pfk enumC52202Pfk7 = new EnumC52202Pfk("FILTER", 6, 6);
        A03 = enumC52202Pfk7;
        EnumC52202Pfk enumC52202Pfk8 = new EnumC52202Pfk("OVERLAY", 7, 7);
        A06 = enumC52202Pfk8;
        EnumC52202Pfk enumC52202Pfk9 = new EnumC52202Pfk(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 8, Integer.MAX_VALUE);
        A0A = enumC52202Pfk9;
        EnumC52202Pfk[] enumC52202PfkArr = {enumC52202Pfk, enumC52202Pfk2, enumC52202Pfk3, enumC52202Pfk4, enumC52202Pfk5, enumC52202Pfk6, enumC52202Pfk7, enumC52202Pfk8, enumC52202Pfk9};
        A01 = enumC52202PfkArr;
        A00 = AbstractC269016z.A00(enumC52202PfkArr);
    }

    public EnumC52202Pfk(String str, int i, int i2) {
        this.renderingOrder = i2;
    }

    public static EnumC52202Pfk valueOf(String str) {
        return (EnumC52202Pfk) Enum.valueOf(EnumC52202Pfk.class, str);
    }

    public static EnumC52202Pfk[] values() {
        return (EnumC52202Pfk[]) A01.clone();
    }
}
