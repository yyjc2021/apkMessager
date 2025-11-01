package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6SE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6SE {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C6SE[] A01;
    public static final C6SE A02;
    public static final C6SE A03;
    public static final C6SE A04;
    public static final C6SE A05;
    public static final C6SE A06;
    public static final C6SE A07;
    public static final C6SE A08;
    public static final C6SE A09;
    public static final C6SE A0A;
    public static final C6SE A0B;
    public static final C6SE A0C;
    public static final C6SE A0D;
    public static final C6SE A0E;
    public static final C6SE A0F;
    public final int type;

    static {
        C6SE c6se = new C6SE("DEFAULT", 0, 0);
        A03 = c6se;
        C6SE c6se2 = new C6SE("COLLAGE", 1, 1);
        A02 = c6se2;
        C6SE c6se3 = new C6SE("VIDEO", 2, 2);
        A0D = c6se3;
        C6SE c6se4 = new C6SE("MESSENGER_ICON", 3, 3);
        A08 = c6se4;
        C6SE c6se5 = new C6SE("INSTAGRAM_ICON", 4, 4);
        A05 = c6se5;
        C6SE c6se6 = new C6SE("SHOPPING", 5, 5);
        A0B = c6se6;
        C6SE c6se7 = new C6SE("UPCOMING_EVENT", 6, 6);
        A0C = c6se7;
        C6SE c6se8 = new C6SE("LIVE", 7, 7);
        A06 = c6se8;
        C6SE c6se9 = new C6SE("REELS_ICON", 8, 8);
        A0A = c6se9;
        C6SE c6se10 = new C6SE("YOU_TUBE_VIDEO", 9, 10);
        A0F = c6se10;
        C6SE c6se11 = new C6SE("YOU_TUBE_SHORTS", 10, 11);
        A0E = c6se11;
        C6SE c6se12 = new C6SE("PILL", 11, 14);
        A09 = c6se12;
        C6SE c6se13 = new C6SE("MESSENGER_CHANNEL_IMAGE", 12, 15);
        A07 = c6se13;
        C6SE c6se14 = new C6SE("DXMA_LIVE", 13, 17);
        A04 = c6se14;
        C6SE[] c6seArr = {c6se, c6se2, c6se3, c6se4, c6se5, c6se6, c6se7, c6se8, c6se9, c6se10, c6se11, c6se12, c6se13, c6se14, new C6SE("DXMA_LIVE_ENDED", 14, 18)};
        A01 = c6seArr;
        A00 = AbstractC269016z.A00(c6seArr);
    }

    public C6SE(String str, int i, int i2) {
        this.type = i2;
    }

    public static C6SE valueOf(String str) {
        return (C6SE) Enum.valueOf(C6SE.class, str);
    }

    public static C6SE[] values() {
        return (C6SE[]) A01.clone();
    }
}
