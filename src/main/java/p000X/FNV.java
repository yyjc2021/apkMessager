package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FNV implements AnonymousClass088 {
    public static final /* synthetic */ FNV[] A00;
    public static final FNV A01;
    public final String mValue = "os_settings_update";

    static {
        FNV fnv = new FNV();
        A01 = fnv;
        A00 = new FNV[]{fnv};
    }

    public static FNV valueOf(String str) {
        return (FNV) Enum.valueOf(FNV.class, str);
    }

    public static FNV[] values() {
        return (FNV[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
