package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5XY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5XY {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C5XY[] A01;
    public static final C5XY A02;
    public static final C5XY A03;

    static {
        C5XY c5xy = new C5XY("GROUP", 0);
        A03 = c5xy;
        C5XY c5xy2 = new C5XY("CHAT", 1);
        A02 = c5xy2;
        C5XY[] c5xyArr = {c5xy, c5xy2};
        A01 = c5xyArr;
        A00 = AbstractC269016z.A00(c5xyArr);
    }

    public C5XY(String str, int i) {
    }

    public static C5XY valueOf(String str) {
        return (C5XY) Enum.valueOf(C5XY.class, str);
    }

    public static C5XY[] values() {
        return (C5XY[]) A01.clone();
    }
}
