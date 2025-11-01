package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Deprecated
/* loaded from: classes9.dex */
public final class MLE implements OS2 {
    public static final /* synthetic */ MLE[] A00;
    public static final MLE A01;

    static {
        MLE mle = new MLE();
        A01 = mle;
        A00 = new MLE[]{mle};
    }

    public static MLE valueOf(String str) {
        return (MLE) Enum.valueOf(MLE.class, str);
    }

    public static MLE[] values() {
        return (MLE[]) A00.clone();
    }
}
