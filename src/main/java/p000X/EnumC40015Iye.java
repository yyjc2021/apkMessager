package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iye, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC40015Iye {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC40015Iye[] A01;
    public static final EnumC40015Iye A02;
    public static final EnumC40015Iye A03;
    public static final EnumC40015Iye A04;
    public static final EnumC40015Iye A05;
    public static final EnumC40015Iye A06;
    public static final EnumC40015Iye A07;
    public static final EnumC40015Iye A08;
    public final EnumC41571rt iconColor;

    static {
        EnumC40015Iye enumC40015Iye = new EnumC40015Iye(EnumC41571rt.A1U, "PRIMARY", 0);
        A03 = enumC40015Iye;
        EnumC40015Iye enumC40015Iye2 = new EnumC40015Iye(EnumC41571rt.A1x, "SECONDARY", 1);
        A06 = enumC40015Iye2;
        EnumC40015Iye enumC40015Iye3 = new EnumC40015Iye(EnumC41571rt.A1W, "PRIMARY_ON_MEDIA", 2);
        A05 = enumC40015Iye3;
        EnumC40015Iye enumC40015Iye4 = new EnumC40015Iye(EnumC41571rt.A1z, "SECONDARY_ON_MEDIA", 3);
        A08 = enumC40015Iye4;
        EnumC40015Iye enumC40015Iye5 = new EnumC40015Iye(EnumC41571rt.A1V, "PRIMARY_ON_COLOR", 4);
        A04 = enumC40015Iye5;
        EnumC40015Iye enumC40015Iye6 = new EnumC40015Iye(EnumC41571rt.A1y, "SECONDARY_ON_COLOR", 5);
        A07 = enumC40015Iye6;
        EnumC40015Iye enumC40015Iye7 = new EnumC40015Iye(EnumC41571rt.A01, "HIGHLIGHTED", 6);
        A02 = enumC40015Iye7;
        EnumC40015Iye[] enumC40015IyeArr = {enumC40015Iye, enumC40015Iye2, enumC40015Iye3, enumC40015Iye4, enumC40015Iye5, enumC40015Iye6, enumC40015Iye7};
        A01 = enumC40015IyeArr;
        A00 = AbstractC269016z.A00(enumC40015IyeArr);
    }

    public EnumC40015Iye(EnumC41571rt enumC41571rt, String str, int i) {
        this.iconColor = enumC41571rt;
    }

    public static EnumC40015Iye valueOf(String str) {
        return (EnumC40015Iye) Enum.valueOf(EnumC40015Iye.class, str);
    }

    public static EnumC40015Iye[] values() {
        return (EnumC40015Iye[]) A01.clone();
    }

    public final C41605JkL A00() {
        switch (ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return new C41605JkL(EnumC39816IvN.A05, C0RG.A00, null);
            default:
                throw C18N.A16();
        }
    }
}
