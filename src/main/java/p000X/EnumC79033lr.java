package p000X;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.3lr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC79033lr {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC79033lr[] A01;

    @Deprecated(message = "Please use MdsIconButton in jcf/mds/litho/components instead")
    public static final EnumC79033lr A02;
    public static final EnumC79033lr A03;
    public static final EnumC79033lr A04;

    static {
        EnumC79033lr enumC79033lr = new EnumC79033lr("DEFAULT", 0);
        A02 = enumC79033lr;
        EnumC79033lr enumC79033lr2 = new EnumC79033lr("OPAQUE", 1);
        A03 = enumC79033lr2;
        EnumC79033lr enumC79033lr3 = new EnumC79033lr("TRANSPARENT_ENABLED", 2);
        A04 = enumC79033lr3;
        EnumC79033lr[] enumC79033lrArr = {enumC79033lr, enumC79033lr2, enumC79033lr3};
        A01 = enumC79033lrArr;
        A00 = AbstractC269016z.A00(enumC79033lrArr);
    }

    public EnumC79033lr(String str, int i) {
    }

    public static EnumC79033lr valueOf(String str) {
        return (EnumC79033lr) Enum.valueOf(EnumC79033lr.class, str);
    }

    public static EnumC79033lr[] values() {
        return (EnumC79033lr[]) A01.clone();
    }
}
