package p000X;

/* loaded from: classes10.dex */
public enum PfI {
    SCALAR(false),
    VECTOR(true),
    PACKED_VECTOR(true),
    MAP(false);

    public final boolean isList;

    PfI(boolean isList) {
        this.isList = isList;
    }
}
