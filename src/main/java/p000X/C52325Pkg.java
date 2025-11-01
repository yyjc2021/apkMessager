package p000X;

/* renamed from: X.Pkg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52325Pkg extends IllegalStateException {
    public final int currentCapacity;
    public final int requiredCapacity;

    public C52325Pkg(int i, int i2) {
        super(AbstractC10760Rg.A0q("Buffer too small (", " < ", ")", i, i2));
        this.currentCapacity = i;
        this.requiredCapacity = i2;
    }
}
