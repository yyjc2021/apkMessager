package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.02E */
/* loaded from: classes.dex */
public final class C02E extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C02E[] A01;
    public static final C02E A02;
    public static final C02E A03;
    public static final C02E A04;
    public static final C02E A05;
    public final String postfix;

    static {
        C02E c02e = new C02E("MAIN", 0, "");
        A03 = c02e;
        C02E c02e2 = new C02E("X86", 1, ".config.x86");
        A04 = c02e2;
        C02E c02e3 = new C02E("X86_64", 2, ".config.x86_64");
        A05 = c02e3;
        C02E c02e4 = new C02E("ARMV7", 3, ".config.armeabi_v7a");
        A02 = c02e4;
        C02E[] c02eArr = {c02e, c02e2, c02e3, c02e4, new C02E("ARM64", 4, ".config.arm64_v8a")};
        A01 = c02eArr;
        A00 = AbstractC269016z.A00(c02eArr);
    }

    public static C02E valueOf(String str) {
        return (C02E) Enum.valueOf(C02E.class, str);
    }

    public static C02E[] values() {
        return (C02E[]) A01.clone();
    }

    public C02E(String str, int i, String str2) {
        super(str, i);
        this.postfix = str2;
    }
}
