package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FOh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32531FOh implements C4BU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32531FOh[] A01;
    public static final EnumC32531FOh A02;
    public static final EnumC32531FOh A03;
    public static final EnumC32531FOh A04;
    public final String loggingName;

    static {
        EnumC32531FOh enumC32531FOh = new EnumC32531FOh("SEE_ALL", 0, "see_all");
        A04 = enumC32531FOh;
        EnumC32531FOh enumC32531FOh2 = new EnumC32531FOh("MESSAGE_MULTIPLE", 1, "message_multiple");
        A02 = enumC32531FOh2;
        EnumC32531FOh enumC32531FOh3 = new EnumC32531FOh("MESSAGE_SINGLE", 2, "message_single");
        A03 = enumC32531FOh3;
        EnumC32531FOh[] enumC32531FOhArr = {enumC32531FOh, enumC32531FOh2, enumC32531FOh3};
        A01 = enumC32531FOhArr;
        A00 = AbstractC269016z.A00(enumC32531FOhArr);
    }

    public EnumC32531FOh(String str, int i, String str2) {
        this.loggingName = str2;
    }

    public static EnumC32531FOh valueOf(String str) {
        return (EnumC32531FOh) Enum.valueOf(EnumC32531FOh.class, str);
    }

    public static EnumC32531FOh[] values() {
        return (EnumC32531FOh[]) A01.clone();
    }

    @Override // p000X.C4BU
    public String AxF() {
        return this.loggingName;
    }
}
