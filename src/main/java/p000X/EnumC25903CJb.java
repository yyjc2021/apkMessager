package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25903CJb {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25903CJb[] A01;
    public static final EnumC25903CJb A02;
    public static final EnumC25903CJb A03;
    public static final EnumC25903CJb A04;

    static {
        EnumC25903CJb enumC25903CJb = new EnumC25903CJb("COVER", 0);
        A03 = enumC25903CJb;
        EnumC25903CJb enumC25903CJb2 = new EnumC25903CJb("CONTAIN", 1);
        A02 = enumC25903CJb2;
        EnumC25903CJb enumC25903CJb3 = new EnumC25903CJb("STRETCH", 2);
        A04 = enumC25903CJb3;
        EnumC25903CJb[] enumC25903CJbArr = {enumC25903CJb, enumC25903CJb2, enumC25903CJb3};
        A01 = enumC25903CJbArr;
        A00 = AbstractC269016z.A00(enumC25903CJbArr);
    }

    public EnumC25903CJb(String str, int i) {
    }

    public static EnumC25903CJb valueOf(String str) {
        return (EnumC25903CJb) Enum.valueOf(EnumC25903CJb.class, str);
    }

    public static EnumC25903CJb[] values() {
        return (EnumC25903CJb[]) A01.clone();
    }
}
