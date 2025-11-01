package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8ve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC189138ve {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC189138ve[] A01;
    public static final EnumC189138ve A02;
    public static final EnumC189138ve A03;
    public static final EnumC189138ve A04;
    public static final EnumC189138ve A05;
    public static final EnumC189138ve A06;
    public static final EnumC189138ve A07;
    public static final EnumC189138ve A08;
    public static final EnumC189138ve A09;
    public static final EnumC189138ve A0A;
    public static final EnumC189138ve A0B;
    public static final EnumC189138ve A0C;
    public final String value;

    static {
        EnumC189138ve enumC189138ve = new EnumC189138ve("UNINITIALIZED", 0, "uninitialized");
        A0B = enumC189138ve;
        EnumC189138ve enumC189138ve2 = new EnumC189138ve("UNPREPARED", 1, "unprepared");
        A0C = enumC189138ve2;
        EnumC189138ve enumC189138ve3 = new EnumC189138ve("PREPARED", 2, "prepared");
        A09 = enumC189138ve3;
        EnumC189138ve enumC189138ve4 = new EnumC189138ve("ATTEMPT_TO_PLAY", 3, "attempt_to_play");
        A03 = enumC189138ve4;
        EnumC189138ve enumC189138ve5 = new EnumC189138ve("PLAYING", 4, "playing");
        A08 = enumC189138ve5;
        EnumC189138ve enumC189138ve6 = new EnumC189138ve("SEEKING", 5, "seeking");
        A0A = enumC189138ve6;
        EnumC189138ve enumC189138ve7 = new EnumC189138ve("ATTEMPT_TO_PAUSE", 6, "attempt_to_pause");
        A02 = enumC189138ve7;
        EnumC189138ve enumC189138ve8 = new EnumC189138ve("PAUSED", 7, "paused");
        A06 = enumC189138ve8;
        EnumC189138ve enumC189138ve9 = new EnumC189138ve("FINISH_ONE_LOOP", 8, "finish_one_loop");
        A05 = enumC189138ve9;
        EnumC189138ve enumC189138ve10 = new EnumC189138ve("PLAYBACK_COMPLETE", 9, "playback_complete");
        A07 = enumC189138ve10;
        EnumC189138ve enumC189138ve11 = new EnumC189138ve("ERROR", 10, "error");
        A04 = enumC189138ve11;
        EnumC189138ve[] enumC189138veArr = {enumC189138ve, enumC189138ve2, enumC189138ve3, enumC189138ve4, enumC189138ve5, enumC189138ve6, enumC189138ve7, enumC189138ve8, enumC189138ve9, enumC189138ve10, enumC189138ve11};
        A01 = enumC189138veArr;
        A00 = AbstractC269016z.A00(enumC189138veArr);
    }

    public EnumC189138ve(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC189138ve valueOf(String str) {
        return (EnumC189138ve) Enum.valueOf(EnumC189138ve.class, str);
    }

    public static EnumC189138ve[] values() {
        return (EnumC189138ve[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
