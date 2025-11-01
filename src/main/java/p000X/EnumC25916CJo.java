package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25916CJo {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25916CJo[] A01;
    public static final EnumC25916CJo A02;
    public static final EnumC25916CJo A03;
    public static final EnumC25916CJo A04;
    public static final EnumC25916CJo A05;

    static {
        EnumC25916CJo enumC25916CJo = new EnumC25916CJo("SoftNux", 0);
        A05 = enumC25916CJo;
        EnumC25916CJo enumC25916CJo2 = new EnumC25916CJo("HardNux", 1);
        A02 = enumC25916CJo2;
        EnumC25916CJo enumC25916CJo3 = new EnumC25916CJo("LeakageHardNux", 2);
        A03 = enumC25916CJo3;
        EnumC25916CJo enumC25916CJo4 = new EnumC25916CJo("NewUserFlow", 3);
        A04 = enumC25916CJo4;
        EnumC25916CJo[] enumC25916CJoArr = {enumC25916CJo, enumC25916CJo2, enumC25916CJo3, enumC25916CJo4};
        A01 = enumC25916CJoArr;
        A00 = AbstractC269016z.A00(enumC25916CJoArr);
    }

    public EnumC25916CJo(String str, int i) {
    }

    public static EnumC25916CJo valueOf(String str) {
        return (EnumC25916CJo) Enum.valueOf(EnumC25916CJo.class, str);
    }

    public static EnumC25916CJo[] values() {
        return (EnumC25916CJo[]) A01.clone();
    }
}
