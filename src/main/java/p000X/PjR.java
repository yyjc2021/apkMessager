package p000X;

/* loaded from: classes10.dex */
public enum PjR implements InterfaceC55587Rku {
    UNKNOWN_THREAD_TYPE(0),
    OPEN_ONE_TO_ONE(1),
    OPEN_GROUP(2),
    E2EE_OVER_WA_ONE_TO_ONE(3),
    E2EE_OVER_WA_GROUP(4),
    FOLDER(5),
    MARKETPLACE(6),
    UNRECOGNIZED(-1);

    public final int value;

    PjR(int i) {
        this.value = i;
    }
}
