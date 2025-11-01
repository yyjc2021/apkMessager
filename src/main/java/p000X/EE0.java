package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class EE0 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EE0[] A01;
    public static final EE0 A02;
    public static final EE0 A03;
    public static final EE0 A04;

    static {
        EE0 ee0 = new EE0("LOADING", 0);
        A04 = ee0;
        EE0 ee02 = new EE0("LOADED", 1);
        A02 = ee02;
        EE0 ee03 = new EE0("LOADED_EMPTY", 2);
        A03 = ee03;
        EE0[] ee0Arr = {ee0, ee02, ee03};
        A01 = ee0Arr;
        A00 = AbstractC269016z.A00(ee0Arr);
    }

    public EE0(String str, int i) {
    }

    public static EE0 valueOf(String str) {
        return (EE0) Enum.valueOf(EE0.class, str);
    }

    public static EE0[] values() {
        return (EE0[]) A01.clone();
    }
}
