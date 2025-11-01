package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.0dR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC14340dR {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC14340dR[] A01;
    public static final EnumC14340dR A02;
    public static final EnumC14340dR A03;

    static {
        EnumC14340dR enumC14340dR = new EnumC14340dR("USER", 0);
        A03 = enumC14340dR;
        EnumC14340dR enumC14340dR2 = new EnumC14340dR("DEVICE", 1);
        A02 = enumC14340dR2;
        EnumC14340dR[] enumC14340dRArr = {enumC14340dR, enumC14340dR2};
        A01 = enumC14340dRArr;
        A00 = AbstractC269016z.A00(enumC14340dRArr);
    }

    public static EnumC14340dR valueOf(String str) {
        return (EnumC14340dR) Enum.valueOf(EnumC14340dR.class, str);
    }

    public static EnumC14340dR[] values() {
        return (EnumC14340dR[]) A01.clone();
    }

    public EnumC14340dR(String str, int i) {
    }
}
