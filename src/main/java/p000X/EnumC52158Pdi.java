package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pdi, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52158Pdi {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52158Pdi[] A01;
    public static final EnumC52158Pdi A02;
    public static final EnumC52158Pdi A03;

    static {
        EnumC52158Pdi enumC52158Pdi = new EnumC52158Pdi("PENDING", 0);
        A03 = enumC52158Pdi;
        EnumC52158Pdi enumC52158Pdi2 = new EnumC52158Pdi("APPLIED", 1);
        A02 = enumC52158Pdi2;
        EnumC52158Pdi[] enumC52158PdiArr = {enumC52158Pdi, enumC52158Pdi2};
        A01 = enumC52158PdiArr;
        A00 = AbstractC269016z.A00(enumC52158PdiArr);
    }

    public EnumC52158Pdi(String str, int i) {
    }

    public static EnumC52158Pdi valueOf(String str) {
        return (EnumC52158Pdi) Enum.valueOf(EnumC52158Pdi.class, str);
    }

    public static EnumC52158Pdi[] values() {
        return (EnumC52158Pdi[]) A01.clone();
    }
}
