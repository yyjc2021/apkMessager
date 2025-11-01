package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FOg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32530FOg implements C4BU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32530FOg[] A01;
    public static final EnumC32530FOg A02;
    public static final EnumC32530FOg A03;
    public static final EnumC32530FOg A04;
    public final String _loggingName;

    static {
        EnumC32530FOg enumC32530FOg = new EnumC32530FOg("FINISHED", 0, "finished");
        A04 = enumC32530FOg;
        EnumC32530FOg enumC32530FOg2 = new EnumC32530FOg("CANCELED", 1, "canceled");
        A02 = enumC32530FOg2;
        EnumC32530FOg enumC32530FOg3 = new EnumC32530FOg("FAILED", 2, "failed");
        A03 = enumC32530FOg3;
        EnumC32530FOg[] enumC32530FOgArr = {enumC32530FOg, enumC32530FOg2, enumC32530FOg3};
        A01 = enumC32530FOgArr;
        A00 = AbstractC269016z.A00(enumC32530FOgArr);
    }

    public EnumC32530FOg(String str, int i, String str2) {
        this._loggingName = str2;
    }

    public static EnumC32530FOg valueOf(String str) {
        return (EnumC32530FOg) Enum.valueOf(EnumC32530FOg.class, str);
    }

    public static EnumC32530FOg[] values() {
        return (EnumC32530FOg[]) A01.clone();
    }

    @Override // p000X.C4BU
    public String AxF() {
        return this._loggingName;
    }
}
