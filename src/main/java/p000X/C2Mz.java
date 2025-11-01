package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2Mz, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2Mz {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C2Mz[] A01;
    public static final C2Mz A02;
    public static final C2Mz A03;
    public final int value;

    static {
        C2Mz c2Mz = new C2Mz("NEEDS_ADMIN_APPROVAL", 0, 1);
        A02 = c2Mz;
        C2Mz c2Mz2 = new C2Mz("NONE", 1, 0);
        A03 = c2Mz2;
        C2Mz[] c2MzArr = {c2Mz, c2Mz2};
        A01 = c2MzArr;
        A00 = AbstractC269016z.A00(c2MzArr);
    }

    public C2Mz(String str, int i, int i2) {
        this.value = i2;
    }

    public static C2Mz valueOf(String str) {
        return (C2Mz) Enum.valueOf(C2Mz.class, str);
    }

    public static C2Mz[] values() {
        return (C2Mz[]) A01.clone();
    }
}
