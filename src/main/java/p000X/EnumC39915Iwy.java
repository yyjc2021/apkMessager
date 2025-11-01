package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iwy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39915Iwy {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39915Iwy[] A01;
    public static final EnumC39915Iwy A02;
    public static final EnumC39915Iwy A03;
    public final String accessibilityRole;
    public final SY2 iconName;

    static {
        EnumC39915Iwy enumC39915Iwy = new EnumC39915Iwy(null, "TEXT_BOX", "android.widget.EditText", 0);
        A03 = enumC39915Iwy;
        EnumC39915Iwy enumC39915Iwy2 = new EnumC39915Iwy(SY2.AKe, "DROPDOWN", "android.widget.Button", 1);
        A02 = enumC39915Iwy2;
        EnumC39915Iwy[] enumC39915IwyArr = {enumC39915Iwy, enumC39915Iwy2};
        A01 = enumC39915IwyArr;
        A00 = AbstractC269016z.A00(enumC39915IwyArr);
    }

    public EnumC39915Iwy(SY2 sy2, String str, String str2, int i) {
        this.iconName = sy2;
        this.accessibilityRole = str2;
    }

    public static EnumC39915Iwy valueOf(String str) {
        return (EnumC39915Iwy) Enum.valueOf(EnumC39915Iwy.class, str);
    }

    public static EnumC39915Iwy[] values() {
        return (EnumC39915Iwy[]) A01.clone();
    }
}
