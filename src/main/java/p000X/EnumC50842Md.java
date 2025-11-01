package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2Md, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC50842Md {
    public static final C0K4 A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC50842Md[] A02;
    public static final EnumC50842Md A03;
    public static final EnumC50842Md A04;
    public static final EnumC50842Md A05;
    public final int value;

    static {
        EnumC50842Md enumC50842Md = new EnumC50842Md("TAKEN_DOWN", 0, 1);
        A05 = enumC50842Md;
        EnumC50842Md enumC50842Md2 = new EnumC50842Md("RESTORED", 1, 2);
        A04 = enumC50842Md2;
        EnumC50842Md enumC50842Md3 = new EnumC50842Md("GEO_BLOCKED", 2, 3);
        A03 = enumC50842Md3;
        EnumC50842Md[] enumC50842MdArr = {enumC50842Md, enumC50842Md2, enumC50842Md3};
        A02 = enumC50842MdArr;
        A01 = AbstractC269016z.A00(enumC50842MdArr);
        A00 = AnonymousClass016.A01(C50852Me.A00);
    }

    public EnumC50842Md(String str, int i, int i2) {
        this.value = i2;
    }

    @NeverInline
    public static EnumC50842Md valueOf(String str) {
        return (EnumC50842Md) Enum.valueOf(EnumC50842Md.class, str);
    }

    public static EnumC50842Md[] values() {
        return (EnumC50842Md[]) A02.clone();
    }
}
