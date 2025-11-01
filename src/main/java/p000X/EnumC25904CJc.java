package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25904CJc {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25904CJc[] A01;
    public static final EnumC25904CJc A02;
    public static final EnumC25904CJc A03;
    public static final EnumC25904CJc A04;

    static {
        EnumC25904CJc enumC25904CJc = new EnumC25904CJc("INTRO", 0);
        A02 = enumC25904CJc;
        EnumC25904CJc enumC25904CJc2 = new EnumC25904CJc("WIN", 1);
        A04 = enumC25904CJc2;
        EnumC25904CJc enumC25904CJc3 = new EnumC25904CJc("LOSE", 2);
        A03 = enumC25904CJc3;
        EnumC25904CJc[] enumC25904CJcArr = {enumC25904CJc, enumC25904CJc2, enumC25904CJc3};
        A01 = enumC25904CJcArr;
        A00 = AbstractC269016z.A00(enumC25904CJcArr);
    }

    public EnumC25904CJc(String str, int i) {
    }

    @NeverInline
    public static EnumC25904CJc valueOf(String str) {
        return (EnumC25904CJc) Enum.valueOf(EnumC25904CJc.class, str);
    }

    public static EnumC25904CJc[] values() {
        return (EnumC25904CJc[]) A01.clone();
    }
}
