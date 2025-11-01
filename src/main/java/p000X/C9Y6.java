package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9Y6, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9Y6 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9Y6[] A01;
    public static final C9Y6 A02;
    public static final C9Y6 A03;

    static {
        C9Y6 c9y6 = new C9Y6("IS_STICKER_FAVORITED", 0);
        A03 = c9y6;
        C9Y6 c9y62 = new C9Y6("FOR_BUTTON_RAIL", 1);
        A02 = c9y62;
        C9Y6[] c9y6Arr = {c9y6, c9y62};
        A01 = c9y6Arr;
        A00 = AbstractC269016z.A00(c9y6Arr);
    }

    public C9Y6(String str, int i) {
    }

    public static C9Y6 valueOf(String str) {
        return (C9Y6) Enum.valueOf(C9Y6.class, str);
    }

    public static C9Y6[] values() {
        return (C9Y6[]) A01.clone();
    }
}
