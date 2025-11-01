package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IwJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39874IwJ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39874IwJ[] A01;
    public static final EnumC39874IwJ A02;
    public static final EnumC39874IwJ A03;
    public static final EnumC39874IwJ A04;
    public final String accessibilityRole;

    static {
        EnumC39874IwJ enumC39874IwJ = new EnumC39874IwJ("CHECK_BOX", 0, "android.widget.CompoundButton");
        A02 = enumC39874IwJ;
        EnumC39874IwJ enumC39874IwJ2 = new EnumC39874IwJ("SWITCH", 1, "android.widget.Switch");
        A04 = enumC39874IwJ2;
        EnumC39874IwJ enumC39874IwJ3 = new EnumC39874IwJ("RADIO_BUTTON", 2, "android.widget.RadioButton");
        A03 = enumC39874IwJ3;
        EnumC39874IwJ[] enumC39874IwJArr = {enumC39874IwJ, enumC39874IwJ2, enumC39874IwJ3};
        A01 = enumC39874IwJArr;
        A00 = AbstractC269016z.A00(enumC39874IwJArr);
    }

    public EnumC39874IwJ(String str, int i, String str2) {
        this.accessibilityRole = str2;
    }

    public static EnumC39874IwJ valueOf(String str) {
        return (EnumC39874IwJ) Enum.valueOf(EnumC39874IwJ.class, str);
    }

    public static EnumC39874IwJ[] values() {
        return (EnumC39874IwJ[]) A01.clone();
    }
}
