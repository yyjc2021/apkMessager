package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CIz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25901CIz {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25901CIz[] A01;
    public static final EnumC25901CIz A02;
    public static final EnumC25901CIz A03;

    static {
        EnumC25901CIz enumC25901CIz = new EnumC25901CIz("AUTO_SEGMENTATION", 0);
        A02 = enumC25901CIz;
        EnumC25901CIz enumC25901CIz2 = new EnumC25901CIz("MANUAL_REFINEMENT", 1);
        A03 = enumC25901CIz2;
        EnumC25901CIz[] enumC25901CIzArr = {enumC25901CIz, enumC25901CIz2};
        A01 = enumC25901CIzArr;
        A00 = AbstractC269016z.A00(enumC25901CIzArr);
    }

    public EnumC25901CIz(String str, int i) {
    }

    public static EnumC25901CIz valueOf(String str) {
        return (EnumC25901CIz) Enum.valueOf(EnumC25901CIz.class, str);
    }

    public static EnumC25901CIz[] values() {
        return (EnumC25901CIz[]) A01.clone();
    }
}
