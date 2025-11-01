package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Peb, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52171Peb {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52171Peb[] A01;
    public static final EnumC52171Peb A02;
    public static final EnumC52171Peb A03;
    public static final EnumC52171Peb A04;
    public static final EnumC52171Peb A05;
    public static final EnumC52171Peb A06;

    static {
        EnumC52171Peb enumC52171Peb = new EnumC52171Peb("NONE", 0);
        A05 = enumC52171Peb;
        EnumC52171Peb enumC52171Peb2 = new EnumC52171Peb("LOADING", 1);
        A04 = enumC52171Peb2;
        EnumC52171Peb enumC52171Peb3 = new EnumC52171Peb("SONG_ADDED", 2);
        A06 = enumC52171Peb3;
        EnumC52171Peb enumC52171Peb4 = new EnumC52171Peb("ERROR", 3);
        A03 = enumC52171Peb4;
        EnumC52171Peb enumC52171Peb5 = new EnumC52171Peb("CLOSED", 4);
        A02 = enumC52171Peb5;
        EnumC52171Peb[] enumC52171PebArr = {enumC52171Peb, enumC52171Peb2, enumC52171Peb3, enumC52171Peb4, enumC52171Peb5};
        A01 = enumC52171PebArr;
        A00 = AbstractC269016z.A00(enumC52171PebArr);
    }

    public EnumC52171Peb(String str, int i) {
    }

    public static EnumC52171Peb valueOf(String str) {
        return (EnumC52171Peb) Enum.valueOf(EnumC52171Peb.class, str);
    }

    public static EnumC52171Peb[] values() {
        return (EnumC52171Peb[]) A01.clone();
    }
}
