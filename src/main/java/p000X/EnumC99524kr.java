package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4kr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC99524kr {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC99524kr[] A01;
    public static final EnumC99524kr A02;
    public static final EnumC99524kr A03;
    public static final EnumC99524kr A04;
    public static final EnumC99524kr A05;
    public static final EnumC99524kr A06;
    public final String value;

    static {
        EnumC99524kr enumC99524kr = new EnumC99524kr("Contact", 0, "CONTACT_AUTOFILL");
        A03 = enumC99524kr;
        EnumC99524kr enumC99524kr2 = new EnumC99524kr("Payment", 1, "PAYMENT_AUTOFILL");
        A06 = enumC99524kr2;
        EnumC99524kr enumC99524kr3 = new EnumC99524kr("Billing", 2, "BILLING_AUTOFILL");
        A02 = enumC99524kr3;
        EnumC99524kr enumC99524kr4 = new EnumC99524kr("Hybrid", 3, "CONTACT_AND_PAYMENT_AUTOFILL");
        A04 = enumC99524kr4;
        EnumC99524kr enumC99524kr5 = new EnumC99524kr("Login", 4, "LOGIN_AUTOFILL");
        A05 = enumC99524kr5;
        EnumC99524kr[] enumC99524krArr = {enumC99524kr, enumC99524kr2, enumC99524kr3, enumC99524kr4, enumC99524kr5};
        A01 = enumC99524krArr;
        A00 = AbstractC269016z.A00(enumC99524krArr);
    }

    public EnumC99524kr(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC99524kr valueOf(String str) {
        return (EnumC99524kr) Enum.valueOf(EnumC99524kr.class, str);
    }

    public static EnumC99524kr[] values() {
        return (EnumC99524kr[]) A01.clone();
    }
}
