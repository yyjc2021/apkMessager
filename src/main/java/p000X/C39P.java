package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.39P, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C39P implements InterfaceC14230dF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C39P[] A01;
    public static final C39P A02;
    public static final C39P A03;
    public final EnumC14340dR backupFeatureCategory;
    public final String feature;

    static {
        EnumC14340dR enumC14340dR = EnumC14340dR.A03;
        C39P c39p = new C39P(enumC14340dR, "RECOVERY_CODE", "rc", 0);
        A03 = c39p;
        C39P c39p2 = new C39P(enumC14340dR, "LOCKBOX_SECRET", "ls", 1);
        A02 = c39p2;
        C39P[] c39pArr = {c39p, c39p2};
        A01 = c39pArr;
        A00 = AbstractC269016z.A00(c39pArr);
    }

    public C39P(EnumC14340dR enumC14340dR, String str, String str2, int i) {
        this.feature = str2;
        this.backupFeatureCategory = enumC14340dR;
    }

    public static C39P valueOf(String str) {
        return (C39P) Enum.valueOf(C39P.class, str);
    }

    public static C39P[] values() {
        return (C39P[]) A01.clone();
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
