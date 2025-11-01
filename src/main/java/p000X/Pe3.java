package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pe3 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pe3[] A01;
    public static final Pe3 A02;
    public static final Pe3 A03;
    public static final Pe3 A04;

    static {
        Pe3 pe3 = new Pe3("CLIP_LEVEL", 0);
        A02 = pe3;
        Pe3 pe32 = new Pe3("TRACK_LEVEL", 1);
        A03 = pe32;
        Pe3 pe33 = new Pe3("TRANSITION", 2);
        A04 = pe33;
        Pe3[] pe3Arr = {pe3, pe32, pe33};
        A01 = pe3Arr;
        A00 = AbstractC269016z.A00(pe3Arr);
    }

    public Pe3(String str, int i) {
    }

    public static Pe3 valueOf(String str) {
        return (Pe3) Enum.valueOf(Pe3.class, str);
    }

    public static Pe3[] values() {
        return (Pe3[]) A01.clone();
    }
}
