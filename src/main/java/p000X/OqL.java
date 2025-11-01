package p000X;

/* loaded from: classes10.dex */
public final class OqL {
    public Integer A00;
    public boolean A01;
    public final int A02;

    public OqL(int i, boolean z) {
        this.A01 = z;
        this.A02 = i;
        try {
            this.A00 = C0RG.A00;
        } catch (IllegalArgumentException unused) {
            this.A00 = null;
            this.A01 = false;
        }
    }

    public static final OqL A00() {
        return new OqL(0, false);
    }

    public OqL() {
        this(0, false);
    }
}
