package p000X;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5ma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC120715ma {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC120715ma[] A01;
    public static final EnumC120715ma A02;

    @Deprecated(message = "Please use MdsSegmentedControl in jcf/mds/litho/components instead")
    public static final EnumC120715ma A03;

    static {
        EnumC120715ma enumC120715ma = new EnumC120715ma("EVEN_WIDTH", 0);
        A03 = enumC120715ma;
        EnumC120715ma enumC120715ma2 = new EnumC120715ma("CENTERED", 1);
        A02 = enumC120715ma2;
        EnumC120715ma[] enumC120715maArr = {enumC120715ma, enumC120715ma2};
        A01 = enumC120715maArr;
        A00 = AbstractC269016z.A00(enumC120715maArr);
    }

    public EnumC120715ma(String str, int i) {
    }

    public static EnumC120715ma valueOf(String str) {
        return (EnumC120715ma) Enum.valueOf(EnumC120715ma.class, str);
    }

    public static EnumC120715ma[] values() {
        return (EnumC120715ma[]) A01.clone();
    }
}
