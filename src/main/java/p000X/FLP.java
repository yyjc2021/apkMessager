package p000X;

/* loaded from: classes7.dex */
public enum FLP {
    MESSAGES_QUEUE_TYPE("m"),
    CONTACTS_QUEUE_TYPE("c"),
    VOIP_QUEUE_TYPE("v"),
    PAYMENTS_QUEUE_TYPE("p2p");

    public final String apiString;

    FLP(String str) {
        this.apiString = str;
    }
}
