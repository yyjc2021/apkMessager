package p000X;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes9.dex */
public final class MF6 {
    public static final MF6 A00 = new MF6("API", 0, 0);
    public static final MF6 A01;
    public int mValue;

    static {
        new MF6("API2", 1, 1);
        new MF6("STORAGE", 2, 2);
        A01 = new MF6("DEBUG_UI_API", 3, 6);
        new MF6("DEBUG_UI_STORAGE", 4, 7);
        new MF6("EARLY_ACCESS", 5, 8);
        new MF6("RN", 6, 10);
        new MF6("SERVICE", 7, 11);
        new MF6("BATCH_API", 8, 12);
    }

    public MF6(String str, int i, int i2) {
        this.mValue = i2;
    }
}
