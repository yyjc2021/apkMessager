package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Izy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC40084Izy implements InterfaceC44094Kqz {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC40084Izy[] A01;
    public static final EnumC40084Izy A02;
    public static final EnumC40084Izy A03;
    public static final EnumC40084Izy A04;
    public final EnumC41571rt iconColor;
    public final SY2 iconName;

    static {
        EnumC40084Izy enumC40084Izy = new EnumC40084Izy(null, EnumC41571rt.A1x, "DEFAULT", 0);
        A02 = enumC40084Izy;
        EnumC40084Izy enumC40084Izy2 = new EnumC40084Izy(SY2.A5E, EnumC41571rt.A1G, "SUCCESS", 1);
        A04 = enumC40084Izy2;
        EnumC40084Izy enumC40084Izy3 = new EnumC40084Izy(SY2.A56, EnumC41571rt.A0z, "ERROR", 2);
        A03 = enumC40084Izy3;
        EnumC40084Izy[] enumC40084IzyArr = {enumC40084Izy, enumC40084Izy2, enumC40084Izy3};
        A01 = enumC40084IzyArr;
        A00 = AbstractC269016z.A00(enumC40084IzyArr);
    }

    public EnumC40084Izy(SY2 sy2, EnumC41571rt enumC41571rt, String str, int i) {
        this.iconColor = enumC41571rt;
        this.iconName = sy2;
    }

    public static EnumC40084Izy valueOf(String str) {
        return (EnumC40084Izy) Enum.valueOf(EnumC40084Izy.class, str);
    }

    public static EnumC40084Izy[] values() {
        return (EnumC40084Izy[]) A01.clone();
    }
}
