package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FOi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32532FOi implements C4BU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32532FOi[] A01;
    public static final EnumC32532FOi A02;
    public static final EnumC32532FOi A03;
    public static final EnumC32532FOi A04;
    public static final EnumC32532FOi A05;
    public final String _loggingName;

    static {
        EnumC32532FOi enumC32532FOi = new EnumC32532FOi("MESSAGES", 0, "Messages");
        A04 = enumC32532FOi;
        EnumC32532FOi enumC32532FOi2 = new EnumC32532FOi("MORE_PEOPLE", 1, "More People");
        A05 = enumC32532FOi2;
        EnumC32532FOi enumC32532FOi3 = new EnumC32532FOi("DISCOVER", 2, "Discover");
        A03 = enumC32532FOi3;
        EnumC32532FOi enumC32532FOi4 = new EnumC32532FOi("CM_THREADS", 3, "Chats in your communities");
        A02 = enumC32532FOi4;
        EnumC32532FOi[] enumC32532FOiArr = {enumC32532FOi, enumC32532FOi2, enumC32532FOi3, enumC32532FOi4, new EnumC32532FOi("PHONE_CONTACTS", 4, "More phone contacts")};
        A01 = enumC32532FOiArr;
        A00 = AbstractC269016z.A00(enumC32532FOiArr);
    }

    public EnumC32532FOi(String str, int i, String str2) {
        this._loggingName = str2;
    }

    public static EnumC32532FOi valueOf(String str) {
        return (EnumC32532FOi) Enum.valueOf(EnumC32532FOi.class, str);
    }

    public static EnumC32532FOi[] values() {
        return (EnumC32532FOi[]) A01.clone();
    }

    @Override // p000X.C4BU
    public String AxF() {
        return this._loggingName;
    }
}
