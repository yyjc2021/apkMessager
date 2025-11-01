package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IvX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39826IvX {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39826IvX[] A01;
    public static final EnumC39826IvX A02;
    public static final EnumC39826IvX A03;
    public static final EnumC39826IvX A04;
    public static final EnumC39826IvX A05;
    public static final EnumC39826IvX A06;
    public static final EnumC39826IvX A07;

    static {
        EnumC39826IvX enumC39826IvX = new EnumC39826IvX(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A05 = enumC39826IvX;
        EnumC39826IvX enumC39826IvX2 = new EnumC39826IvX("IMAGE", 1);
        A04 = enumC39826IvX2;
        EnumC39826IvX enumC39826IvX3 = new EnumC39826IvX("FLASH_IMAGE", 2);
        A02 = enumC39826IvX3;
        EnumC39826IvX enumC39826IvX4 = new EnumC39826IvX("VIDEO", 3);
        A07 = enumC39826IvX4;
        EnumC39826IvX enumC39826IvX5 = new EnumC39826IvX("UPLOADED_IMAGE", 4);
        A06 = enumC39826IvX5;
        EnumC39826IvX enumC39826IvX6 = new EnumC39826IvX("FLASH_RECAP_VIDEO", 5);
        A03 = enumC39826IvX6;
        EnumC39826IvX[] enumC39826IvXArr = {enumC39826IvX, enumC39826IvX2, enumC39826IvX3, enumC39826IvX4, enumC39826IvX5, enumC39826IvX6};
        A01 = enumC39826IvXArr;
        A00 = AbstractC269016z.A00(enumC39826IvXArr);
    }

    public EnumC39826IvX(String str, int i) {
    }

    public static EnumC39826IvX valueOf(String str) {
        return (EnumC39826IvX) Enum.valueOf(EnumC39826IvX.class, str);
    }

    public static EnumC39826IvX[] values() {
        return (EnumC39826IvX[]) A01.clone();
    }
}
