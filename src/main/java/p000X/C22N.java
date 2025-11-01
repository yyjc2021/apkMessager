package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.22N, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C22N {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C22N[] A01;
    public static final C22N A02;
    public static final C22N A03;
    public static final C22N A04;
    public static final C22N A05;
    public static final C22N A06;
    public static final C22N A07;
    public static final C22N A08;
    public static final C22N A09;
    public static final C22N A0A;
    public static final C22N A0B;
    public static final C22N A0C;
    public final int value;

    static {
        C22N c22n = new C22N("NONE", 0, 0);
        A08 = c22n;
        C22N c22n2 = new C22N("STICKER", 1, 1);
        A0A = c22n2;
        C22N c22n3 = new C22N("IMAGE", 2, 2);
        A07 = c22n3;
        C22N c22n4 = new C22N("ANIMATED_IMAGE", 3, 3);
        A02 = c22n4;
        C22N c22n5 = new C22N("VIDEO", 4, 4);
        A0B = c22n5;
        C22N c22n6 = new C22N("AUDIO", 5, 5);
        A03 = c22n6;
        C22N c22n7 = new C22N("FILE", 6, 6);
        A06 = c22n7;
        C22N c22n8 = new C22N("XMA", 7, 7);
        A0C = c22n8;
        C22N c22n9 = new C22N("EPHEMERAL_IMAGE", 8, 8);
        A04 = c22n9;
        C22N c22n10 = new C22N("EPHEMERAL_VIDEO", 9, 9);
        A05 = c22n10;
        C22N c22n11 = new C22N("SELFIE_STICKER", 10, 10);
        A09 = c22n11;
        C22N[] c22nArr = {c22n, c22n2, c22n3, c22n4, c22n5, c22n6, c22n7, c22n8, c22n9, c22n10, c22n11, new C22N("THIRD_PARTY_STICKER", 11, 15)};
        A01 = c22nArr;
        A00 = AbstractC269016z.A00(c22nArr);
    }

    public C22N(String str, int i, int i2) {
        this.value = i2;
    }

    public static C22N valueOf(String str) {
        return (C22N) Enum.valueOf(C22N.class, str);
    }

    public static C22N[] values() {
        return (C22N[]) A01.clone();
    }
}
