package p000X;

/* loaded from: classes11.dex */
public enum SUZ {
    HALF(0),
    SINGLE(1),
    DOUBLE(2);

    public static final SUZ[] A00 = new SUZ[values().length];
    public short flatbufID;

    static {
        for (SUZ suz : values()) {
            A00[suz.flatbufID] = suz;
        }
    }

    SUZ(short s) {
        this.flatbufID = s;
    }
}
