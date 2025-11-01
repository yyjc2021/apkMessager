package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FOe, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32528FOe implements C4BU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32528FOe[] A01;
    public static final EnumC32528FOe A02;
    public static final EnumC32528FOe A03;
    public final String loggingName;

    static {
        EnumC32528FOe enumC32528FOe = new EnumC32528FOe("NON_INTEGRATED_MESSAGE_SEARCH", 0, "non_integrated_message_search");
        A03 = enumC32528FOe;
        EnumC32528FOe enumC32528FOe2 = new EnumC32528FOe("INTEGRATED_MESSAGE_SEARCH", 1, "integrated_message_search");
        A02 = enumC32528FOe2;
        EnumC32528FOe[] enumC32528FOeArr = {enumC32528FOe, enumC32528FOe2};
        A01 = enumC32528FOeArr;
        A00 = AbstractC269016z.A00(enumC32528FOeArr);
    }

    public EnumC32528FOe(String str, int i, String str2) {
        this.loggingName = str2;
    }

    public static EnumC32528FOe valueOf(String str) {
        return (EnumC32528FOe) Enum.valueOf(EnumC32528FOe.class, str);
    }

    public static EnumC32528FOe[] values() {
        return (EnumC32528FOe[]) A01.clone();
    }

    @Override // p000X.C4BU
    public String AxF() {
        return this.loggingName;
    }
}
