package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6lr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC142686lr {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC142686lr[] A01;
    public static final EnumC142686lr A02;
    public static final EnumC142686lr A03;
    public static final EnumC142686lr A04;

    static {
        EnumC142686lr enumC142686lr = new EnumC142686lr("HIDDEN", 0);
        A02 = enumC142686lr;
        EnumC142686lr enumC142686lr2 = new EnumC142686lr("PREVIEW", 1);
        A03 = enumC142686lr2;
        EnumC142686lr enumC142686lr3 = new EnumC142686lr("REVEAL", 2);
        A04 = enumC142686lr3;
        EnumC142686lr[] enumC142686lrArr = {enumC142686lr, enumC142686lr2, enumC142686lr3};
        A01 = enumC142686lrArr;
        A00 = AbstractC269016z.A00(enumC142686lrArr);
    }

    public EnumC142686lr(String str, int i) {
    }

    public static EnumC142686lr valueOf(String str) {
        return (EnumC142686lr) Enum.valueOf(EnumC142686lr.class, str);
    }

    public static EnumC142686lr[] values() {
        return (EnumC142686lr[]) A01.clone();
    }
}
