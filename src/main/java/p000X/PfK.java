package p000X;

/* loaded from: classes10.dex */
public enum PfK {
    SCALAR(false),
    VECTOR(true),
    PACKED_VECTOR(true),
    MAP(false);

    public final boolean isList;

    PfK(boolean isList) {
        this.isList = isList;
    }
}
