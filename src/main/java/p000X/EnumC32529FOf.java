package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FOf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32529FOf implements C4BU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32529FOf[] A01;
    public static final EnumC32529FOf A02;
    public static final EnumC32529FOf A03;
    public final String loggingName;

    static {
        EnumC32529FOf enumC32529FOf = new EnumC32529FOf("FIRST", 0, "first");
        A02 = enumC32529FOf;
        EnumC32529FOf enumC32529FOf2 = new EnumC32529FOf("SEE_MORE", 1, "see_more");
        A03 = enumC32529FOf2;
        EnumC32529FOf[] enumC32529FOfArr = {enumC32529FOf, enumC32529FOf2};
        A01 = enumC32529FOfArr;
        A00 = AbstractC269016z.A00(enumC32529FOfArr);
    }

    public EnumC32529FOf(String str, int i, String str2) {
        this.loggingName = str2;
    }

    public static EnumC32529FOf valueOf(String str) {
        return (EnumC32529FOf) Enum.valueOf(EnumC32529FOf.class, str);
    }

    public static EnumC32529FOf[] values() {
        return (EnumC32529FOf[]) A01.clone();
    }

    @Override // p000X.C4BU
    public String AxF() {
        throw C0RU.createAndThrow();
    }
}
