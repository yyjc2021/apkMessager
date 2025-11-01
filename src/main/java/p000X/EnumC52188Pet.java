package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pet, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52188Pet {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52188Pet[] A01;
    public static final EnumC52188Pet A02;
    public static final EnumC52188Pet A03;
    public static final EnumC52188Pet A04;
    public static final EnumC52188Pet A05;
    public static final EnumC52188Pet A06;
    public static final EnumC52188Pet A07;
    public static final EnumC52188Pet A08;
    public static final EnumC52188Pet A09;
    public static final EnumC52188Pet A0A;

    static {
        EnumC52188Pet enumC52188Pet = new EnumC52188Pet("UNPREPARED", 0);
        A0A = enumC52188Pet;
        EnumC52188Pet enumC52188Pet2 = new EnumC52188Pet("PREPARING", 1);
        A06 = enumC52188Pet2;
        EnumC52188Pet enumC52188Pet3 = new EnumC52188Pet("READY", 2);
        A07 = enumC52188Pet3;
        EnumC52188Pet enumC52188Pet4 = new EnumC52188Pet("PLAYING", 3);
        A05 = enumC52188Pet4;
        EnumC52188Pet enumC52188Pet5 = new EnumC52188Pet("PAUSED", 4);
        A03 = enumC52188Pet5;
        EnumC52188Pet enumC52188Pet6 = new EnumC52188Pet("SEEKING", 5);
        A09 = enumC52188Pet6;
        EnumC52188Pet enumC52188Pet7 = new EnumC52188Pet("PLAYBACK_COMPLETE", 6);
        A04 = enumC52188Pet7;
        EnumC52188Pet enumC52188Pet8 = new EnumC52188Pet("ERROR", 7);
        A02 = enumC52188Pet8;
        EnumC52188Pet enumC52188Pet9 = new EnumC52188Pet("RELEASED", 8);
        A08 = enumC52188Pet9;
        EnumC52188Pet[] enumC52188PetArr = {enumC52188Pet, enumC52188Pet2, enumC52188Pet3, enumC52188Pet4, enumC52188Pet5, enumC52188Pet6, enumC52188Pet7, enumC52188Pet8, enumC52188Pet9};
        A01 = enumC52188PetArr;
        A00 = AbstractC269016z.A00(enumC52188PetArr);
    }

    public EnumC52188Pet(String str, int i) {
    }

    public static EnumC52188Pet valueOf(String str) {
        return (EnumC52188Pet) Enum.valueOf(EnumC52188Pet.class, str);
    }

    public static EnumC52188Pet[] values() {
        return (EnumC52188Pet[]) A01.clone();
    }
}
