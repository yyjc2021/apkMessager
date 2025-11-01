package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8JC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8JC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C8JC[] A01;
    public static final C8JC A02;
    public static final C8JC A03;
    public static final C8JC A04;
    public static final C8JC A05;
    public static final C8JC A06;
    public static final C8JC A07;
    public static final C8JC A08;

    static {
        C8JC c8jc = new C8JC("EFFECT", 0);
        A06 = c8jc;
        C8JC c8jc2 = new C8JC("BACKGROUNDS", 1);
        A05 = c8jc2;
        C8JC c8jc3 = new C8JC("FILTERS", 2);
        A07 = c8jc3;
        C8JC c8jc4 = new C8JC("AVATAR_PRESETS", 3);
        A04 = c8jc4;
        C8JC c8jc5 = new C8JC("AVATAR_EMOTES", 4);
        A03 = c8jc5;
        C8JC c8jc6 = new C8JC("AVATAR_BACKGROUNDS", 5);
        A02 = c8jc6;
        C8JC c8jc7 = new C8JC("NONE", 6);
        A08 = c8jc7;
        C8JC[] c8jcArr = {c8jc, c8jc2, c8jc3, c8jc4, c8jc5, c8jc6, c8jc7};
        A01 = c8jcArr;
        A00 = AbstractC269016z.A00(c8jcArr);
    }

    public C8JC(String str, int i) {
    }

    public static C8JC valueOf(String str) {
        return (C8JC) Enum.valueOf(C8JC.class, str);
    }

    public static C8JC[] values() {
        return (C8JC[]) A01.clone();
    }
}
