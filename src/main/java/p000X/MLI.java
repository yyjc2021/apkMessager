package p000X;

/* loaded from: classes9.dex */
public enum MLI implements InterfaceC24470xs {
    INITED(1),
    DECLINED(2),
    TRANSFER_INITED(3),
    TRANSFER_COMPLETED(4),
    TRANSFER_FAILED(5),
    CANCELED(6);

    public final int value;

    MLI(int i) {
        this.value = i;
    }

    public static MLI A00(int i) {
        switch (i) {
            case 1:
                return INITED;
            case 2:
                return DECLINED;
            case 3:
                return TRANSFER_INITED;
            case 4:
                return TRANSFER_COMPLETED;
            case 5:
                return TRANSFER_FAILED;
            case 6:
                return CANCELED;
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
