package p000X;

import com.facebookpay.offsite.models.message.PriceTableAnnotation$Companion;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MHk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46602MHk {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC46602MHk[] A02;
    public static final EnumC46602MHk A03;
    public static final EnumC46602MHk A04;
    public static final EnumC46602MHk A05;
    public static final EnumC46602MHk A06;
    public static final EnumC46602MHk A07;
    public static final EnumC46602MHk A08;
    public static final EnumC46602MHk A09;
    public final String rawText;

    static {
        EnumC46602MHk enumC46602MHk = new EnumC46602MHk(PriceTableAnnotation$Companion.SUBTOTAL, 0, PriceTableAnnotation$Companion.SUBTOTAL);
        A07 = enumC46602MHk;
        EnumC46602MHk enumC46602MHk2 = new EnumC46602MHk("TAX", 1, PriceTableAnnotation$Companion.ESTIMATED_TAX);
        A08 = enumC46602MHk2;
        EnumC46602MHk enumC46602MHk3 = new EnumC46602MHk("SHIPPING", 2, "SHIPPING");
        A06 = enumC46602MHk3;
        EnumC46602MHk enumC46602MHk4 = new EnumC46602MHk("DISCOUNT", 3, PriceTableAnnotation$Companion.OFFER);
        A03 = enumC46602MHk4;
        EnumC46602MHk enumC46602MHk5 = new EnumC46602MHk("PRE_TAX_DISCOUNT", 4, "PRE_TAX_DISCOUNT");
        A05 = enumC46602MHk5;
        EnumC46602MHk enumC46602MHk6 = new EnumC46602MHk(PriceTableAnnotation$Companion.FEE, 5, PriceTableAnnotation$Companion.FEE);
        A04 = enumC46602MHk6;
        EnumC46602MHk enumC46602MHk7 = new EnumC46602MHk(PriceTableAnnotation$Companion.TOTAL, 6, PriceTableAnnotation$Companion.TOTAL);
        A09 = enumC46602MHk7;
        EnumC46602MHk[] enumC46602MHkArr = {enumC46602MHk, enumC46602MHk2, enumC46602MHk3, enumC46602MHk4, enumC46602MHk5, enumC46602MHk6, enumC46602MHk7, new EnumC46602MHk(PriceTableAnnotation$Companion.FULFILLMENT, 7, PriceTableAnnotation$Companion.FULFILLMENT)};
        A02 = enumC46602MHkArr;
        A01 = AbstractC269016z.A00(enumC46602MHkArr);
        EnumC46602MHk[] enumC46602MHkArrValues = values();
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC22361AkM.A01(enumC46602MHkArrValues.length));
        for (EnumC46602MHk enumC46602MHk8 : enumC46602MHkArrValues) {
            linkedHashMapA0s.put(enumC46602MHk8.rawText, enumC46602MHk8);
        }
        A00 = linkedHashMapA0s;
    }

    public EnumC46602MHk(String str, int i, String str2) {
        this.rawText = str2;
    }

    public static EnumC46602MHk valueOf(String str) {
        return (EnumC46602MHk) Enum.valueOf(EnumC46602MHk.class, str);
    }

    public static EnumC46602MHk[] values() {
        return (EnumC46602MHk[]) A02.clone();
    }
}
