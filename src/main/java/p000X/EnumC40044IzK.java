package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IzK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC40044IzK implements AnonymousClass088 {
    public static final /* synthetic */ EnumC40044IzK[] A00;
    public static final EnumC40044IzK A01;
    public final String mValue = "reshare";

    static {
        EnumC40044IzK enumC40044IzK = new EnumC40044IzK();
        A01 = enumC40044IzK;
        A00 = new EnumC40044IzK[]{enumC40044IzK};
    }

    public static EnumC40044IzK valueOf(String str) {
        return (EnumC40044IzK) Enum.valueOf(EnumC40044IzK.class, str);
    }

    public static EnumC40044IzK[] values() {
        return (EnumC40044IzK[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
