package p000X;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: X.6gB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC139616gB {
    public static final EnumC139616gB A03;
    public static final EnumC139616gB A04;
    public static final EnumC139616gB A05;
    public static final EnumC139616gB A06;
    public static final EnumC139616gB A07;
    public final C6OF mHttpPriority;
    public static final EnumC139616gB A00 = new EnumC139616gB(new C6OF((byte) 3, true), "DEFAULT", 0);
    public static final EnumC139616gB A02 = new EnumC139616gB(new C6OF((byte) 4, false), "PREFETCH", 1);
    public static final EnumC139616gB A01 = new EnumC139616gB(new C6OF((byte) 3, false), "IMPORTANT_PREFETCH", 2);

    static {
        new EnumC139616gB(new C6OF((byte) 4, true), "PREFETCH_INCREMENTAL", 3);
        new EnumC139616gB(new C6OF((byte) 3, true), "IMPORTANT_PREFETCH_INCREMENTAL", 4);
        A05 = new EnumC139616gB(new C6OF((byte) 5, false), "UNIMPORTANT_PREFETCH", 5);
        new EnumC139616gB(new C6OF((byte) 5, true), "UNIMPORTANT_PREFETCH_INCREMENTAL", 6);
        A06 = new EnumC139616gB(new C6OF((byte) 6, false), "VERY_UNIMPORTANT_PREFETCH", 7);
        new EnumC139616gB(new C6OF((byte) 6, true), "VERY_UNIMPORTANT_PREFETCH_INCREMENTAL", 8);
        A03 = new EnumC139616gB(new C6OF((byte) 0, false), "STREAMING", 9);
        new EnumC139616gB(new C6OF((byte) 2, false), "WARMUP", 10);
        A07 = new EnumC139616gB(new C6OF((byte) 2, true), "WARMUP_INCREMENTAL", 11);
        A04 = new EnumC139616gB(new C6OF((byte) 0, true), "STREAMING_INCREMENTAL", 12);
    }

    public EnumC139616gB(C6OF c6of, String str, int i) {
        this.mHttpPriority = c6of;
    }
}
