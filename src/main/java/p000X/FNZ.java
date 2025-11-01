package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FNZ implements AnonymousClass088 {
    public static final /* synthetic */ FNZ[] A00;
    public static final FNZ A01;
    public final String mValue = "end_room";

    static {
        FNZ fnz = new FNZ();
        A01 = fnz;
        A00 = new FNZ[]{fnz};
    }

    public static FNZ valueOf(String str) {
        return (FNZ) Enum.valueOf(FNZ.class, str);
    }

    public static FNZ[] values() {
        return (FNZ[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
