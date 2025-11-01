package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pg0 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pg0[] A01;
    public static final Pg0 A02;
    public static final Pg0 A03;
    public static final Pg0 A04;
    public static final Pg0 A05;
    public static final Pg0 A06;
    public static final Pg0 A07;
    public static final Pg0 A08;
    public static final Pg0 A09;
    public static final Pg0 A0A;
    public static final Pg0 A0B;
    public static final Pg0 A0C;
    public final float letterSpacing;
    public final float lineSpacingMultiplier;

    static {
        Pg0 pg0 = new Pg0("MODERN", 0.0f, 0.85f, 0);
        A08 = pg0;
        Pg0 pg02 = new Pg0("NEON", 0.0f, 0.7f, 1);
        A09 = pg02;
        Pg0 pg03 = new Pg0("TYPEWRITER", -0.05f, 1.1f, 2);
        A0B = pg03;
        Pg0 pg04 = new Pg0("TYPEWRITER_IG", 0.0f, 1.1f, 3);
        A0C = pg04;
        Pg0 pg05 = new Pg0("STRONG", 0.0f, 0.9f, 4);
        A0A = pg05;
        Pg0 pg06 = new Pg0("MEME", 0.0f, 0.7f, 5);
        A07 = pg06;
        Pg0 pg07 = new Pg0("ELEGANT", 0.2f, 1.4f, 6);
        A04 = pg07;
        Pg0 pg08 = new Pg0("ELEGANT_IG", 0.0f, 1.4f, 7);
        A05 = pg08;
        Pg0 pg09 = new Pg0("DIRECTIONAL", 0.0f, 1.0f, 8);
        A03 = pg09;
        Pg0 pg010 = new Pg0("LITERATURE", 0.0f, 1.15f, 9);
        A06 = pg010;
        Pg0 pg011 = new Pg0("CLASSIC", 0.0f, 1.0f, 10);
        A02 = pg011;
        Pg0[] pg0Arr = {pg0, pg02, pg03, pg04, pg05, pg06, pg07, pg08, pg09, pg010, pg011};
        A01 = pg0Arr;
        A00 = AbstractC269016z.A00(pg0Arr);
    }

    public Pg0(String str, float f, float f2, int i) {
        this.letterSpacing = f;
        this.lineSpacingMultiplier = f2;
    }

    public static Pg0 valueOf(String str) {
        return (Pg0) Enum.valueOf(Pg0.class, str);
    }

    public static Pg0[] values() {
        return (Pg0[]) A01.clone();
    }
}
