package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pf0 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pf0[] A01;
    public static final Pf0 A02;
    public static final Pf0 A03;
    public static final Pf0 A04;
    public static final Pf0 A05;
    public static final Pf0 A06;
    public static final Pf0 A07;
    public static final Pf0 A08;
    public static final Pf0 A09;
    public static final Pf0 A0A;
    public static final Pf0 A0B;
    public static final Pf0 A0C;
    public static final Pf0 A0D;
    public static final Pf0 A0E;
    public static final Pf0 A0F;
    public static final Pf0 A0G;
    public static final Pf0 A0H;
    public static final Pf0 A0I;
    public static final Pf0 A0J;
    public static final Pf0 A0K;
    public static final Pf0 A0L;
    public static final Pf0 A0M;
    public static final Pf0 A0N;

    static {
        Pf0 pf0 = new Pf0("DO_NOT_REFERENCE", 0);
        A02 = pf0;
        Pf0 pf02 = new Pf0("PLAY", 1);
        A05 = pf02;
        Pf0 pf03 = new Pf0("RELEASE", 2);
        A07 = pf03;
        Pf0 pf04 = new Pf0("PREPARE", 3);
        A06 = pf04;
        Pf0 pf05 = new Pf0("STOP", 4);
        A0E = pf05;
        Pf0 pf06 = new Pf0("PAUSE", 5);
        A04 = pf06;
        Pf0 pf07 = new Pf0("DO_WORK", 6);
        A03 = pf07;
        Pf0 pf08 = new Pf0("SEEK", 7);
        A0A = pf08;
        Pf0 pf09 = new Pf0("SET_RANGE", 8);
        A0D = pf09;
        Pf0 pf010 = new Pf0("UPDATE_MEDIA_COMPOSITION", 9);
        A0K = pf010;
        Pf0 pf011 = new Pf0("UPDATE_AUDIO_EFFECTS", 10);
        A0G = pf011;
        Pf0 pf012 = new Pf0("UPDATE_ALL_EFFECTS", 11);
        A0F = pf012;
        Pf0 pf013 = new Pf0("SEND_RENDERER_EVENT", 12);
        A0B = pf013;
        Pf0 pf014 = new Pf0("UPDATE_TRIM", 13);
        A0N = pf014;
        Pf0 pf015 = new Pf0("UPDATE_MEDIA_EFFECT", 14);
        A0L = pf015;
        Pf0 pf016 = new Pf0("UPDATE_IGLU_EFFECT_PARAMETER", 15);
        A0I = pf016;
        Pf0 pf017 = new Pf0("UPDATE_IGLU_EFFECT_PARAMETER_MAP", 16);
        A0J = pf017;
        Pf0 pf018 = new Pf0("UPDATE_PLAYER_SURFACE", 17);
        A0M = pf018;
        Pf0 pf019 = new Pf0("UPDATE_FPS", 18);
        A0H = pf019;
        Pf0 pf020 = new Pf0("REMOVE_KEYFRAME", 19);
        A09 = pf020;
        Pf0 pf021 = new Pf0("REMOVE_ALL_KEYFRAMES", 20);
        A08 = pf021;
        Pf0 pf022 = new Pf0("SET_KEYFRAMES", 21);
        A0C = pf022;
        Pf0[] pf0Arr = {pf0, pf02, pf03, pf04, pf05, pf06, pf07, pf08, pf09, pf010, pf011, pf012, pf013, pf014, pf015, pf016, pf017, pf018, pf019, pf020, pf021, pf022, new Pf0("HANDLE_DEBUG_REQUEST", 22)};
        A01 = pf0Arr;
        A00 = AbstractC269016z.A00(pf0Arr);
    }

    public Pf0(String str, int i) {
    }

    public static Pf0 valueOf(String str) {
        return (Pf0) Enum.valueOf(Pf0.class, str);
    }

    public static Pf0[] values() {
        return (Pf0[]) A01.clone();
    }
}
