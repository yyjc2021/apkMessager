package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CKm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25940CKm {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25940CKm[] A01;
    public static final EnumC25940CKm A02;
    public static final EnumC25940CKm A03;
    public final int index;

    static {
        EnumC25940CKm enumC25940CKm = new EnumC25940CKm("EMOJI", 0, 0);
        A03 = enumC25940CKm;
        EnumC25940CKm enumC25940CKm2 = new EnumC25940CKm("AVATAR", 1, 1);
        A02 = enumC25940CKm2;
        EnumC25940CKm[] enumC25940CKmArr = {enumC25940CKm, enumC25940CKm2};
        A01 = enumC25940CKmArr;
        A00 = AbstractC269016z.A00(enumC25940CKmArr);
    }

    public EnumC25940CKm(String str, int i, int i2) {
        this.index = i2;
    }

    public static EnumC25940CKm valueOf(String str) {
        return (EnumC25940CKm) Enum.valueOf(EnumC25940CKm.class, str);
    }

    public static EnumC25940CKm[] values() {
        return (EnumC25940CKm[]) A01.clone();
    }
}
