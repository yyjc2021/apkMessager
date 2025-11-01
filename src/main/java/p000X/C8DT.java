package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8DT, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8DT {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C8DT[] A01;
    public static final C8DT A02;
    public static final C8DT A03;
    public static final C8DT A04;
    public static final C8DT A05;
    public static final C8DT A06;
    public static final C8DT A07;
    public final int order;

    static {
        C8DT c8dt = new C8DT("VIRTUAL", 0, -1);
        A07 = c8dt;
        C8DT c8dt2 = new C8DT("PREVIEW", 1, 0);
        A06 = c8dt2;
        C8DT c8dt3 = new C8DT("CAPTURE", 2, 1);
        A02 = c8dt3;
        C8DT c8dt4 = new C8DT("CAPTURE_IMAGE", 3, 2);
        A03 = c8dt4;
        C8DT c8dt5 = new C8DT("OVERLAY", 4, 3);
        A04 = c8dt5;
        C8DT c8dt6 = new C8DT("PEER", 5, 4);
        A05 = c8dt6;
        C8DT[] c8dtArr = {c8dt, c8dt2, c8dt3, c8dt4, c8dt5, c8dt6};
        A01 = c8dtArr;
        A00 = AbstractC269016z.A00(c8dtArr);
    }

    public C8DT(String str, int i, int i2) {
        this.order = i2;
    }

    public static C8DT valueOf(String str) {
        return (C8DT) Enum.valueOf(C8DT.class, str);
    }

    public static C8DT[] values() {
        return (C8DT[]) A01.clone();
    }
}
