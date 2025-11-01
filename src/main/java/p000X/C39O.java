package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.39O, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C39O implements InterfaceC14230dF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C39O[] A01;
    public static final C39O A02;
    public final EnumC14340dR backupFeatureCategory;
    public final String feature = "com.facebook.messenger.nonce";

    static {
        C39O c39o = new C39O(EnumC14340dR.A02);
        A02 = c39o;
        C39O[] c39oArr = {c39o};
        A01 = c39oArr;
        A00 = AbstractC269016z.A00(c39oArr);
    }

    public C39O(EnumC14340dR enumC14340dR) {
        this.backupFeatureCategory = enumC14340dR;
    }

    public static C39O valueOf(String str) {
        return (C39O) Enum.valueOf(C39O.class, str);
    }

    public static C39O[] values() {
        return (C39O[]) A01.clone();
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
