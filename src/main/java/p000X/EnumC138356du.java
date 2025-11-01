package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6du, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC138356du {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC138356du[] A01;
    public static final EnumC138356du A02;
    public static final EnumC138356du A03;
    public static final EnumC138356du A04;
    public final String value;

    static {
        EnumC138356du enumC138356du = new EnumC138356du("ON", 0, "on");
        A03 = enumC138356du;
        EnumC138356du enumC138356du2 = new EnumC138356du("OFF", 1, "off");
        A02 = enumC138356du2;
        EnumC138356du enumC138356du3 = new EnumC138356du("UNSET", 2, "unset");
        A04 = enumC138356du3;
        EnumC138356du[] enumC138356duArr = {enumC138356du, enumC138356du2, enumC138356du3};
        A01 = enumC138356duArr;
        A00 = AbstractC269016z.A00(enumC138356duArr);
    }

    public EnumC138356du(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC138356du valueOf(String str) {
        return (EnumC138356du) Enum.valueOf(EnumC138356du.class, str);
    }

    public static EnumC138356du[] values() {
        return (EnumC138356du[]) A01.clone();
    }
}
