package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.38s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC681638s {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC681638s[] A01;
    public static final EnumC681638s A02;
    public static final EnumC681638s A03;
    public static final EnumC681638s A04;
    public static final EnumC681638s A05;
    public static final EnumC681638s A06;
    public static final EnumC681638s A07;
    public static final EnumC681638s A08;
    public static final EnumC681638s A09;
    public static final EnumC681638s A0A;
    public static final EnumC681638s A0B;
    public static final EnumC681638s A0C;
    public final String key;

    static {
        EnumC681638s enumC681638s = new EnumC681638s("PAID", 0, "payment_received");
        A0A = enumC681638s;
        EnumC681638s enumC681638s2 = new EnumC681638s("SHIPPED", 1, "order_dispatched");
        A0C = enumC681638s2;
        EnumC681638s enumC681638s3 = new EnumC681638s("ORDERED", 2, "order_created");
        A08 = enumC681638s3;
        EnumC681638s enumC681638s4 = new EnumC681638s("BOOKED", 3, "appointment_booked");
        A04 = enumC681638s4;
        EnumC681638s enumC681638s5 = new EnumC681638s("LEAD", 4, "lead_identified");
        A07 = enumC681638s5;
        EnumC681638s enumC681638s6 = new EnumC681638s("AUTO_LEAD", 5, "auto_identified_lead");
        A03 = enumC681638s6;
        EnumC681638s enumC681638s7 = new EnumC681638s("PRIORITY", 6, "priority");
        A0B = enumC681638s7;
        EnumC681638s enumC681638s8 = new EnumC681638s("HIGH_INTENT", 7, "high_intent");
        A06 = enumC681638s8;
        EnumC681638s enumC681638s9 = new EnumC681638s("OUTBOUND", 8, "outbound");
        A09 = enumC681638s9;
        EnumC681638s enumC681638s10 = new EnumC681638s("AD_INQUIRY", 9, "ad_inquiry");
        A02 = enumC681638s10;
        EnumC681638s enumC681638s11 = new EnumC681638s("EMPTY", 10, "");
        A05 = enumC681638s11;
        EnumC681638s[] enumC681638sArr = {enumC681638s, enumC681638s2, enumC681638s3, enumC681638s4, enumC681638s5, enumC681638s6, enumC681638s7, enumC681638s8, enumC681638s9, enumC681638s10, enumC681638s11};
        A01 = enumC681638sArr;
        A00 = AbstractC269016z.A00(enumC681638sArr);
    }

    public EnumC681638s(String str, int i, String str2) {
        this.key = str2;
    }

    public static EnumC681638s valueOf(String str) {
        return (EnumC681638s) Enum.valueOf(EnumC681638s.class, str);
    }

    public static EnumC681638s[] values() {
        return (EnumC681638s[]) A01.clone();
    }
}
