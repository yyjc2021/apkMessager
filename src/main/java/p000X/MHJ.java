package p000X;

/* loaded from: classes9.dex */
public enum MHJ {
    CONTIGUOUS(1),
    CHANNELS_LAST(2),
    CHANNELS_LAST_3D(3);

    public final int jniCode;

    MHJ(int i) {
        this.jniCode = i;
    }
}
