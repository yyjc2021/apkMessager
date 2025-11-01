package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CLj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25963CLj {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25963CLj[] A01;
    public static final EnumC25963CLj A02;
    public static final EnumC25963CLj A03;
    public static final EnumC25963CLj A04;
    public static final EnumC25963CLj A05;
    public final CJP entryPoint;
    public final EnumC25941CKn flowType;
    public final boolean isFromSettingToggle;

    static {
        EnumC25941CKn enumC25941CKn = EnumC25941CKn.A03;
        CJP cjp = CJP.A02;
        EnumC25963CLj enumC25963CLj = new EnumC25963CLj(enumC25941CKn, cjp, "NuxSetup", 0);
        A03 = enumC25963CLj;
        EnumC25941CKn enumC25941CKn2 = EnumC25941CKn.A02;
        EnumC25963CLj enumC25963CLj2 = new EnumC25963CLj(enumC25941CKn2, cjp, "NuxRestore", 1);
        A02 = enumC25963CLj2;
        CJP cjp2 = CJP.A03;
        EnumC25963CLj enumC25963CLj3 = new EnumC25963CLj(enumC25941CKn, cjp2, "SettingSetup", 2);
        A05 = enumC25963CLj3;
        EnumC25963CLj enumC25963CLj4 = new EnumC25963CLj(enumC25941CKn2, cjp2, "SettingRestore", 3);
        A04 = enumC25963CLj4;
        EnumC25963CLj[] enumC25963CLjArr = {enumC25963CLj, enumC25963CLj2, enumC25963CLj3, enumC25963CLj4, new EnumC25963CLj(enumC25941CKn, CJP.A04, "SettingToggleSetup", 4)};
        A01 = enumC25963CLjArr;
        A00 = AbstractC269016z.A00(enumC25963CLjArr);
    }

    public EnumC25963CLj(EnumC25941CKn enumC25941CKn, CJP cjp, String str, int i) {
        this.flowType = enumC25941CKn;
        this.entryPoint = cjp;
        this.isFromSettingToggle = C18O.A1W(cjp, CJP.A04);
    }

    public static EnumC25963CLj valueOf(String str) {
        return (EnumC25963CLj) Enum.valueOf(EnumC25963CLj.class, str);
    }

    public static EnumC25963CLj[] values() {
        return (EnumC25963CLj[]) A01.clone();
    }
}
