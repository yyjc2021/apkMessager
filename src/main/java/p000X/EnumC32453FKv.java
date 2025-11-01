package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FKv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32453FKv {
    public static final EnumC32453FKv[] A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC32453FKv[] A02;
    public static final EnumC32453FKv A03;
    public static final EnumC32453FKv A04;
    public static final EnumC32453FKv A05;

    static {
        EnumC32453FKv enumC32453FKv = new EnumC32453FKv("ButtonOK", 0);
        A04 = enumC32453FKv;
        EnumC32453FKv enumC32453FKv2 = new EnumC32453FKv("ButtonDismiss", 1);
        A03 = enumC32453FKv2;
        EnumC32453FKv enumC32453FKv3 = new EnumC32453FKv("ButtonTryAgain", 2);
        A05 = enumC32453FKv3;
        EnumC32453FKv[] enumC32453FKvArr = {enumC32453FKv, enumC32453FKv2, enumC32453FKv3};
        A02 = enumC32453FKvArr;
        C268916y c268916yA00 = AbstractC269016z.A00(enumC32453FKvArr);
        A01 = c268916yA00;
        A00 = (EnumC32453FKv[]) c268916yA00.toArray(new EnumC32453FKv[0]);
    }

    public EnumC32453FKv(String str, int i) {
    }

    public static EnumC32453FKv valueOf(String str) {
        return (EnumC32453FKv) Enum.valueOf(EnumC32453FKv.class, str);
    }

    public static EnumC32453FKv[] values() {
        return (EnumC32453FKv[]) A02.clone();
    }
}
