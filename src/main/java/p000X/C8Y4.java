package p000X;

/* renamed from: X.8Y4, reason: invalid class name */
/* loaded from: classes5.dex */
public enum C8Y4 {
    DEFAULT_QUICK_REPLY,
    CONVERSATION_STARTER;

    public static C8Y4 A00(int i) {
        if (i < 0 || i >= values().length) {
            throw AbstractC10760Rg.A03("Unknown view type ", i);
        }
        return values()[i];
    }
}
