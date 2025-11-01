package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MFH {
    public static final /* synthetic */ MFH[] A00;
    public static final MFH A01;

    static {
        MFH mfh = new MFH();
        A01 = mfh;
        A00 = new MFH[]{mfh};
    }

    public static MFH valueOf(String str) {
        return (MFH) Enum.valueOf(MFH.class, str);
    }

    public static MFH[] values() {
        return (MFH[]) A00.clone();
    }
}
