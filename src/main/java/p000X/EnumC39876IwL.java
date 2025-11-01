package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IwL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39876IwL {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39876IwL[] A01;
    public static final EnumC39876IwL A02;
    public static final EnumC39876IwL A03;
    public static final EnumC39876IwL A04;
    public final EnumC40026Iyq cornerRadius;

    static {
        EnumC39876IwL enumC39876IwL = new EnumC39876IwL(EnumC40026Iyq.A0G, "SMALL", 0);
        A04 = enumC39876IwL;
        EnumC39876IwL enumC39876IwL2 = new EnumC39876IwL(EnumC40026Iyq.A0B, "MEDIUM", 1);
        A03 = enumC39876IwL2;
        EnumC39876IwL enumC39876IwL3 = new EnumC39876IwL(EnumC40026Iyq.A0D, "LARGE", 2);
        A02 = enumC39876IwL3;
        EnumC39876IwL[] enumC39876IwLArr = {enumC39876IwL, enumC39876IwL2, enumC39876IwL3};
        A01 = enumC39876IwLArr;
        A00 = AbstractC269016z.A00(enumC39876IwLArr);
    }

    public EnumC39876IwL(EnumC40026Iyq enumC40026Iyq, String str, int i) {
        this.cornerRadius = enumC40026Iyq;
    }

    public static EnumC39876IwL valueOf(String str) {
        return (EnumC39876IwL) Enum.valueOf(EnumC39876IwL.class, str);
    }

    public static EnumC39876IwL[] values() {
        return (EnumC39876IwL[]) A01.clone();
    }
}
