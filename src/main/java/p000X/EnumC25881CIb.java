package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CIb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25881CIb {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25881CIb[] A01;
    public static final EnumC25881CIb A02;
    public static final EnumC25881CIb A03;

    static {
        EnumC25881CIb enumC25881CIb = new EnumC25881CIb("THUMBNAIL", 0);
        A03 = enumC25881CIb;
        EnumC25881CIb enumC25881CIb2 = new EnumC25881CIb("IMAGE", 1);
        A02 = enumC25881CIb2;
        EnumC25881CIb[] enumC25881CIbArr = {enumC25881CIb, enumC25881CIb2};
        A01 = enumC25881CIbArr;
        A00 = AbstractC269016z.A00(enumC25881CIbArr);
    }

    public EnumC25881CIb(String str, int i) {
    }

    public static EnumC25881CIb valueOf(String str) {
        return (EnumC25881CIb) Enum.valueOf(EnumC25881CIb.class, str);
    }

    public static EnumC25881CIb[] values() {
        return (EnumC25881CIb[]) A01.clone();
    }
}
