package p000X;

/* loaded from: classes10.dex */
public enum Pil implements AnonymousClass088 {
    NOTIF_CLICKED("notif_clicked"),
    /* JADX INFO: Fake field, exist only in values array */
    NOTIF_DISMISSED("notif_dismissed"),
    NOTIF_DISPLAYED("notif_displayed"),
    NOTIF_RECEIVED_PUSH("notif_received_push");

    public final String mValue;

    Pil(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
