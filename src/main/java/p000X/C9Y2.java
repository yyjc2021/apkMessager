package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9Y2, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9Y2 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9Y2[] A01;
    public static final C9Y2 A02;
    public static final C9Y2 A03;

    static {
        C9Y2 c9y2 = new C9Y2("RTC", 0);
        A03 = c9y2;
        C9Y2 c9y22 = new C9Y2("ALOHA", 1);
        A02 = c9y22;
        C9Y2[] c9y2Arr = {c9y2, c9y22, new C9Y2("TALK", 2)};
        A01 = c9y2Arr;
        A00 = AbstractC269016z.A00(c9y2Arr);
    }

    public C9Y2(String str, int i) {
    }

    public static C9Y2 valueOf(String str) {
        return (C9Y2) Enum.valueOf(C9Y2.class, str);
    }

    public static C9Y2[] values() {
        return (C9Y2[]) A01.clone();
    }
}
