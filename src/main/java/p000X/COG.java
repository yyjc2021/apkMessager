package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class COG implements InterfaceC14230dF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ COG[] A01;
    public static final COG A02;
    public final EnumC14340dR backupFeatureCategory;
    public final String feature = "com.messenger.previously.authenticated.nonce";

    static {
        COG cog = new COG(EnumC14340dR.A02);
        A02 = cog;
        COG[] cogArr = {cog};
        A01 = cogArr;
        A00 = AbstractC269016z.A00(cogArr);
    }

    public COG(EnumC14340dR enumC14340dR) {
        this.backupFeatureCategory = enumC14340dR;
    }

    public static COG valueOf(String str) {
        return (COG) Enum.valueOf(COG.class, str);
    }

    public static COG[] values() {
        return (COG[]) A01.clone();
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
