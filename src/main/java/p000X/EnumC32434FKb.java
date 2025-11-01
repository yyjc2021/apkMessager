package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FKb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32434FKb {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32434FKb[] A01;
    public static final EnumC32434FKb A02;
    public static final EnumC32434FKb A03;
    public static final EnumC32434FKb A04;

    static {
        EnumC32434FKb enumC32434FKb = new EnumC32434FKb("ONE_TO_ONE", 0);
        A04 = enumC32434FKb;
        EnumC32434FKb enumC32434FKb2 = new EnumC32434FKb("MULTIPICKER", 1);
        A02 = enumC32434FKb2;
        EnumC32434FKb enumC32434FKb3 = new EnumC32434FKb("OMNIPICKER", 2);
        A03 = enumC32434FKb3;
        EnumC32434FKb[] enumC32434FKbArr = {enumC32434FKb, enumC32434FKb2, enumC32434FKb3, new EnumC32434FKb("GROUP_PINNED", 3)};
        A01 = enumC32434FKbArr;
        A00 = AbstractC269016z.A00(enumC32434FKbArr);
    }

    public EnumC32434FKb(String str, int i) {
    }

    public static EnumC32434FKb valueOf(String str) {
        return (EnumC32434FKb) Enum.valueOf(EnumC32434FKb.class, str);
    }

    public static EnumC32434FKb[] values() {
        return (EnumC32434FKb[]) A01.clone();
    }
}
