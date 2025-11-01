package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2Cb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC48592Cb {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC48592Cb[] A01;
    public static final EnumC48592Cb A02;
    public static final EnumC48592Cb A03;
    public static final EnumC48592Cb A04;

    static {
        EnumC48592Cb enumC48592Cb = new EnumC48592Cb("ALWAYS", 0);
        A02 = enumC48592Cb;
        EnumC48592Cb enumC48592Cb2 = new EnumC48592Cb("AUTO", 1);
        A03 = enumC48592Cb2;
        EnumC48592Cb enumC48592Cb3 = new EnumC48592Cb("NEVER", 2);
        A04 = enumC48592Cb3;
        EnumC48592Cb[] enumC48592CbArr = {enumC48592Cb, enumC48592Cb2, enumC48592Cb3};
        A01 = enumC48592CbArr;
        A00 = AbstractC269016z.A00(enumC48592CbArr);
    }

    public EnumC48592Cb(String str, int i) {
    }

    public static EnumC48592Cb valueOf(String str) {
        return (EnumC48592Cb) Enum.valueOf(EnumC48592Cb.class, str);
    }

    public static EnumC48592Cb[] values() {
        return (EnumC48592Cb[]) A01.clone();
    }
}
