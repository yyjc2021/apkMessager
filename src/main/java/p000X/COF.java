package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class COF implements InterfaceC14230dF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ COF[] A01;
    public static final COF A02;
    public final EnumC14340dR backupFeatureCategory;
    public final String feature = "com.facebook.machine_id";

    static {
        COF cof = new COF(EnumC14340dR.A02);
        A02 = cof;
        COF[] cofArr = {cof};
        A01 = cofArr;
        A00 = AbstractC269016z.A00(cofArr);
    }

    public COF(EnumC14340dR enumC14340dR) {
        this.backupFeatureCategory = enumC14340dR;
    }

    public static COF valueOf(String str) {
        return (COF) Enum.valueOf(COF.class, str);
    }

    public static COF[] values() {
        return (COF[]) A01.clone();
    }

    @Override // p000X.InterfaceC14230dF
    public EnumC14340dR Aaz() {
        return this.backupFeatureCategory;
    }

    @Override // p000X.InterfaceC14230dF
    public String getId() {
        return this.feature;
    }
}
