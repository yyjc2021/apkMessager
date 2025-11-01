package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CKw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25950CKw {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25950CKw[] A01;
    public static final EnumC25950CKw A02;
    public static final EnumC25950CKw A03;
    public final int value;

    static {
        EnumC25950CKw enumC25950CKw = new EnumC25950CKw("FXAccountItemEligibilityEligible", 0, 0);
        A02 = enumC25950CKw;
        EnumC25950CKw enumC25950CKw2 = new EnumC25950CKw("FXAccountItemEligibilityIneligible", 1, 1);
        A03 = enumC25950CKw2;
        EnumC25950CKw[] enumC25950CKwArr = {enumC25950CKw, enumC25950CKw2, new EnumC25950CKw("FXAccountItemEligibilityNoData", 2, 2)};
        A01 = enumC25950CKwArr;
        A00 = AbstractC269016z.A00(enumC25950CKwArr);
    }

    public EnumC25950CKw(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC25950CKw valueOf(String str) {
        return (EnumC25950CKw) Enum.valueOf(EnumC25950CKw.class, str);
    }

    public static EnumC25950CKw[] values() {
        return (EnumC25950CKw[]) A01.clone();
    }
}
