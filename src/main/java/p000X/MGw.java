package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MGw {
    public static final /* synthetic */ MGw[] A00;
    public static final MGw A01;
    public final String mServerValue = "openid_connect";

    static {
        MGw mGw = new MGw();
        A01 = mGw;
        A00 = new MGw[]{mGw};
    }

    public static MGw valueOf(String str) {
        return (MGw) Enum.valueOf(MGw.class, str);
    }

    public static MGw[] values() {
        return (MGw[]) A00.clone();
    }
}
