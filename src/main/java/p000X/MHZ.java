package p000X;

/* loaded from: classes9.dex */
public enum MHZ {
    UNKNOWN(0),
    DELETED(1),
    FAILED(2),
    CANCELED(3),
    PENDING(4),
    /* JADX INFO: Fake field, exist only in values array */
    DELETING(5);

    public final int mInstallStateId;

    MHZ(int i) {
        this.mInstallStateId = i;
    }
}
