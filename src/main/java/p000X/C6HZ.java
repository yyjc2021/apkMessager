package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.6HZ */
/* loaded from: classes4.dex */
public final class C6HZ extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C6HZ[] A01;
    public static final C6HZ A02;
    public static final C6HZ A03;
    public static final C6HZ A04;
    public static final C6HZ A05;
    public static final C6HZ A06;

    static {
        C6HZ c6hz = new C6HZ("MEDIA_PICKER", 0);
        A04 = c6hz;
        C6HZ c6hz2 = new C6HZ("CAMERA", 1);
        A02 = c6hz2;
        C6HZ c6hz3 = new C6HZ("PALETTE", 2);
        A06 = c6hz3;
        C6HZ c6hz4 = new C6HZ("CUSTOM_IMAGE", 3);
        A03 = c6hz4;
        C6HZ c6hz5 = new C6HZ("NONE", 4);
        A05 = c6hz5;
        C6HZ[] c6hzArr = {c6hz, c6hz2, c6hz3, c6hz4, c6hz5};
        A01 = c6hzArr;
        A00 = AbstractC269016z.A00(c6hzArr);
    }

    public C6HZ(String str, int i) {
        super(str, i);
    }

    public static C6HZ valueOf(String str) {
        return (C6HZ) Enum.valueOf(C6HZ.class, str);
    }

    public static C6HZ[] values() {
        return (C6HZ[]) A01.clone();
    }
}
