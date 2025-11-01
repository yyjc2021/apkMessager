package p000X;

/* loaded from: classes10.dex */
public enum PfJ {
    SCALAR(false),
    VECTOR(true),
    PACKED_VECTOR(true),
    MAP(false);

    public final boolean isList;

    PfJ(boolean isList) {
        this.isList = isList;
    }
}
