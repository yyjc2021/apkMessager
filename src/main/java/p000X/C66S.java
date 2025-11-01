package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.66S, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C66S {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C66S[] A01;
    public static final C66S A02;
    public static final C66S A03;
    public static final C66S A04;
    public static final C66S A05;
    public final int value;

    static {
        C66S c66s = new C66S("FULL_FETCH", 0, 1);
        A05 = c66s;
        C66S c66s2 = new C66S("DISK_CACHE", 1, 2);
        A03 = c66s2;
        C66S c66s3 = new C66S("ENCODED_MEMORY_CACHE", 2, 3);
        A04 = c66s3;
        C66S c66s4 = new C66S("BITMAP_MEMORY_CACHE", 3, 4);
        A02 = c66s4;
        C66S[] c66sArr = {c66s, c66s2, c66s3, c66s4};
        A01 = c66sArr;
        A00 = AbstractC269016z.A00(c66sArr);
    }

    public C66S(String str, int i, int i2) {
        this.value = i2;
    }

    public static C66S valueOf(String str) {
        return (C66S) Enum.valueOf(C66S.class, str);
    }

    public static C66S[] values() {
        return (C66S[]) A01.clone();
    }
}
