package p000X;

/* loaded from: classes10.dex */
public enum PfB {
    UNKOWN("UNKOWN"),
    NO_UPSELL("NO_UPSELL"),
    UPSELL("UPSELL"),
    UPSELL_WITH_SMS("UPSELL_WITH_SMS");

    public final String dialogState;

    PfB(String str) {
        this.dialogState = str;
    }
}
