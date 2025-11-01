package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FLH {
    public static final /* synthetic */ FLH[] A00;
    public static final FLH A01;
    public String name = "avatar_collection";

    static {
        FLH flh = new FLH();
        A01 = flh;
        A00 = new FLH[]{flh};
    }

    public static FLH valueOf(String str) {
        return (FLH) Enum.valueOf(FLH.class, str);
    }

    public static FLH[] values() {
        return (FLH[]) A00.clone();
    }
}
