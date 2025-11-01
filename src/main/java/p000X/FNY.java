package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FNY implements AnonymousClass088 {
    public static final /* synthetic */ FNY[] A00;
    public static final FNY A01;
    public final String mValue = "button";

    static {
        FNY fny = new FNY();
        A01 = fny;
        A00 = new FNY[]{fny};
    }

    public static FNY valueOf(String str) {
        return (FNY) Enum.valueOf(FNY.class, str);
    }

    public static FNY[] values() {
        return (FNY[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
