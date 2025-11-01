package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pdm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52159Pdm {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52159Pdm[] A01;
    public static final EnumC52159Pdm A02;
    public static final EnumC52159Pdm A03;

    static {
        EnumC52159Pdm enumC52159Pdm = new EnumC52159Pdm("NOT_IMPORTANT", 0);
        A03 = enumC52159Pdm;
        EnumC52159Pdm enumC52159Pdm2 = new EnumC52159Pdm("EDIT_FROM_TIMELINE", 1);
        A02 = enumC52159Pdm2;
        EnumC52159Pdm[] enumC52159PdmArr = {enumC52159Pdm, enumC52159Pdm2};
        A01 = enumC52159PdmArr;
        A00 = AbstractC269016z.A00(enumC52159PdmArr);
    }

    public EnumC52159Pdm(String str, int i) {
    }

    public static EnumC52159Pdm valueOf(String str) {
        return (EnumC52159Pdm) Enum.valueOf(EnumC52159Pdm.class, str);
    }

    public static EnumC52159Pdm[] values() {
        return (EnumC52159Pdm[]) A01.clone();
    }
}
