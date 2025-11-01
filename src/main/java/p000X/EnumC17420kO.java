package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.0kO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC17420kO {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC17420kO[] A01;
    public static final EnumC17420kO A02;
    public static final EnumC17420kO A03;
    public static final EnumC17420kO A04;
    public static final EnumC17420kO A05;
    public static final EnumC17420kO A06;
    public final String state;

    static {
        EnumC17420kO enumC17420kO = new EnumC17420kO("CREATE", 0, "CREATE");
        A02 = enumC17420kO;
        EnumC17420kO enumC17420kO2 = new EnumC17420kO("START", 1, "START");
        A05 = enumC17420kO2;
        EnumC17420kO enumC17420kO3 = new EnumC17420kO("STOP", 2, "STOP");
        A06 = enumC17420kO3;
        EnumC17420kO enumC17420kO4 = new EnumC17420kO("RESET", 3, "RESET");
        A04 = enumC17420kO4;
        EnumC17420kO enumC17420kO5 = new EnumC17420kO("RELEASE", 4, "RELEASE");
        A03 = enumC17420kO5;
        EnumC17420kO[] enumC17420kOArr = {enumC17420kO, enumC17420kO2, enumC17420kO3, enumC17420kO4, enumC17420kO5};
        A01 = enumC17420kOArr;
        A00 = AbstractC269016z.A00(enumC17420kOArr);
    }

    public static EnumC17420kO valueOf(String str) {
        return (EnumC17420kO) Enum.valueOf(EnumC17420kO.class, str);
    }

    public static EnumC17420kO[] values() {
        return (EnumC17420kO[]) A01.clone();
    }

    public EnumC17420kO(String str, int i, String str2) {
        this.state = str2;
    }
}
