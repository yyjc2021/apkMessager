package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8I5, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8I5 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C8I5[] A01;
    public static final C8I5 A02;
    public static final C8I5 A03;
    public static final C8I5 A04;
    public static final C8I5 A05;
    public static final C8I5 A06;
    public static final C8I5 A07;
    public static final C8I5 A08;
    public static final C8I5 A09;
    public static final C8I5 A0A;
    public static final C8I5 A0B;
    public static final C8I5 A0C;
    public static final C8I5 A0D;

    static {
        C8I5 c8i5 = new C8I5("BACKGROUND", 0);
        A04 = c8i5;
        C8I5 c8i52 = new C8I5("CALL_START", 1);
        A05 = c8i52;
        C8I5 c8i53 = new C8I5("TRAY_OPEN", 2);
        A0C = c8i53;
        C8I5 c8i54 = new C8I5("DUMPAPP", 3);
        A0A = c8i54;
        C8I5 c8i55 = new C8I5("APP_START_DISK_PULL", 4);
        A02 = c8i55;
        C8I5 c8i56 = new C8I5("DEBUG_BUILD_ACTIVITY", 5);
        A06 = c8i56;
        C8I5 c8i57 = new C8I5("INTERACTIVE", 6);
        A0B = c8i57;
        C8I5 c8i58 = new C8I5("DEBUG_INTERACTIVE_FROM_PEER", 7);
        A08 = c8i58;
        C8I5 c8i59 = new C8I5("DEBUG_GROUP_EFFECT", 8);
        A07 = c8i59;
        C8I5 c8i510 = new C8I5("DEBUG_UI_CLICK", 9);
        A09 = c8i510;
        C8I5 c8i511 = new C8I5("AVATAR_PRESET_FETCH", 10);
        A03 = c8i511;
        C8I5 c8i512 = new C8I5("USER_SCROLL", 11);
        A0D = c8i512;
        C8I5[] c8i5Arr = {c8i5, c8i52, c8i53, c8i54, c8i55, c8i56, c8i57, c8i58, c8i59, c8i510, c8i511, c8i512};
        A01 = c8i5Arr;
        A00 = AbstractC269016z.A00(c8i5Arr);
    }

    public C8I5(String str, int i) {
    }

    public static C8I5 valueOf(String str) {
        return (C8I5) Enum.valueOf(C8I5.class, str);
    }

    public static C8I5[] values() {
        return (C8I5[]) A01.clone();
    }
}
