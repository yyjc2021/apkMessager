package p000X;

import com.google.common.collect.ImmutableMap;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6mB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC142866mB {
    public static final ImmutableMap A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC142866mB[] A02;
    public static final EnumC142866mB A03;
    public static final EnumC142866mB A04;
    public static final EnumC142866mB A05;
    public final String dbName;

    static {
        EnumC142866mB enumC142866mB = new EnumC142866mB("STATIC", 0, "static");
        A05 = enumC142866mB;
        EnumC142866mB enumC142866mB2 = new EnumC142866mB("ANIMATED", 1, "animated");
        A03 = enumC142866mB2;
        EnumC142866mB enumC142866mB3 = new EnumC142866mB("PREVIEW", 2, "preview");
        A04 = enumC142866mB3;
        EnumC142866mB[] enumC142866mBArr = {enumC142866mB, enumC142866mB2, enumC142866mB3};
        A02 = enumC142866mBArr;
        A01 = AbstractC269016z.A00(enumC142866mBArr);
        A00 = ImmutableMap.m426of((Object) enumC142866mB.dbName, (Object) enumC142866mB, (Object) enumC142866mB2.dbName, (Object) enumC142866mB2, (Object) enumC142866mB3.dbName, (Object) enumC142866mB3);
    }

    public EnumC142866mB(String str, int i, String str2) {
        this.dbName = str2;
    }

    public static EnumC142866mB valueOf(String str) {
        return (EnumC142866mB) Enum.valueOf(EnumC142866mB.class, str);
    }

    public static EnumC142866mB[] values() {
        return (EnumC142866mB[]) A02.clone();
    }
}
