package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FNW implements AnonymousClass088 {
    public static final /* synthetic */ FNW[] A00;
    public static final FNW A01;
    public final String mValue = "friend";

    static {
        FNW fnw = new FNW();
        A01 = fnw;
        A00 = new FNW[]{fnw};
    }

    public static FNW valueOf(String str) {
        return (FNW) Enum.valueOf(FNW.class, str);
    }

    public static FNW[] values() {
        return (FNW[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
