package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9Y8, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9Y8 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9Y8[] A01;
    public static final C9Y8 A02;
    public static final C9Y8 A03;
    public static final C9Y8 A04;

    static {
        C9Y8 c9y8 = new C9Y8("StartInput", 0);
        A03 = c9y8;
        C9Y8 c9y82 = new C9Y8("StopInput", 1);
        A04 = c9y82;
        C9Y8 c9y83 = new C9Y8("ShowKeyboard", 2);
        A02 = c9y83;
        C9Y8[] c9y8Arr = {c9y8, c9y82, c9y83, new C9Y8("HideKeyboard", 3)};
        A01 = c9y8Arr;
        A00 = AbstractC269016z.A00(c9y8Arr);
    }

    public C9Y8(String str, int i) {
    }

    public static C9Y8 valueOf(String str) {
        return (C9Y8) Enum.valueOf(C9Y8.class, str);
    }

    public static C9Y8[] values() {
        return (C9Y8[]) A01.clone();
    }
}
