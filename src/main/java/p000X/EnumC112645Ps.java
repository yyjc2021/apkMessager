package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5Ps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC112645Ps {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC112645Ps[] A01;
    public static final EnumC112645Ps A02;
    public static final EnumC112645Ps A03;

    static {
        EnumC112645Ps enumC112645Ps = new EnumC112645Ps("NORMAL", 0);
        A03 = enumC112645Ps;
        EnumC112645Ps enumC112645Ps2 = new EnumC112645Ps("DESTRUCTIVE", 1);
        A02 = enumC112645Ps2;
        EnumC112645Ps[] enumC112645PsArr = {enumC112645Ps, enumC112645Ps2};
        A01 = enumC112645PsArr;
        A00 = AbstractC269016z.A00(enumC112645PsArr);
    }

    public EnumC112645Ps(String str, int i) {
    }

    public static EnumC112645Ps valueOf(String str) {
        return (EnumC112645Ps) Enum.valueOf(EnumC112645Ps.class, str);
    }

    public static EnumC112645Ps[] values() {
        return (EnumC112645Ps[]) A01.clone();
    }
}
