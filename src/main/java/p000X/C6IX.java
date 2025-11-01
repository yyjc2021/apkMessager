package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6IX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6IX {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C6IX[] A01;
    public static final C6IX A02;
    public static final C6IX A03;
    public static final C6IX A04;
    public static final C6IX A05;
    public static final C6IX A06;
    public static final C6IX A07;
    public static final C6IX A08;
    public static final C6IX A09;
    public static final C6IX A0A;
    public static final C6IX A0B;
    public static final C6IX A0C;
    public final String value;

    static {
        C6IX c6ix = new C6IX("UNINITIALIZED", 0, "uninitialized");
        A0B = c6ix;
        C6IX c6ix2 = new C6IX("UNPREPARED", 1, "unprepared");
        A0C = c6ix2;
        C6IX c6ix3 = new C6IX("PREPARED", 2, "prepared");
        A09 = c6ix3;
        C6IX c6ix4 = new C6IX("ATTEMPT_TO_PLAY", 3, "attempt_to_play");
        A03 = c6ix4;
        C6IX c6ix5 = new C6IX("PLAYING", 4, "playing");
        A08 = c6ix5;
        C6IX c6ix6 = new C6IX("SEEKING", 5, "seeking");
        A0A = c6ix6;
        C6IX c6ix7 = new C6IX("ATTEMPT_TO_PAUSE", 6, "attempt_to_pause");
        A02 = c6ix7;
        C6IX c6ix8 = new C6IX("PAUSED", 7, "paused");
        A06 = c6ix8;
        C6IX c6ix9 = new C6IX("FINISH_ONE_LOOP", 8, "finish_one_loop");
        A05 = c6ix9;
        C6IX c6ix10 = new C6IX("PLAYBACK_COMPLETE", 9, "playback_complete");
        A07 = c6ix10;
        C6IX c6ix11 = new C6IX("ERROR", 10, "error");
        A04 = c6ix11;
        C6IX[] c6ixArr = {c6ix, c6ix2, c6ix3, c6ix4, c6ix5, c6ix6, c6ix7, c6ix8, c6ix9, c6ix10, c6ix11};
        A01 = c6ixArr;
        A00 = AbstractC269016z.A00(c6ixArr);
    }

    public C6IX(String str, int i, String str2) {
        this.value = str2;
    }

    public static C6IX valueOf(String str) {
        return (C6IX) Enum.valueOf(C6IX.class, str);
    }

    public static C6IX[] values() {
        return (C6IX[]) A01.clone();
    }

    public final boolean A00() {
        return this == A03 || this == A08;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
