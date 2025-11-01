package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pe6 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pe6[] A01;
    public static final Pe6 A02;
    public static final Pe6 A03;
    public static final Pe6 A04;

    static {
        Pe6 pe6 = new Pe6("SHORT_FORM_VIDEO", 0);
        A02 = pe6;
        Pe6 pe62 = new Pe6("UNIFIED_VIDEO_SHARE_SHEET", 1);
        A03 = pe62;
        Pe6 pe63 = new Pe6("UNSUPPORTED_SURFACE", 2);
        A04 = pe63;
        Pe6[] pe6Arr = {pe6, pe62, pe63};
        A01 = pe6Arr;
        A00 = AbstractC269016z.A00(pe6Arr);
    }

    public Pe6(String str, int i) {
    }

    public static Pe6 valueOf(String str) {
        return (Pe6) Enum.valueOf(Pe6.class, str);
    }

    public static Pe6[] values() {
        return (Pe6[]) A01.clone();
    }
}
