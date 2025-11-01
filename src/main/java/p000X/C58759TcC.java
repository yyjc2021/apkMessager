package p000X;

/* renamed from: X.TcC, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58759TcC implements U9I {
    public float A00;

    @Override // p000X.U9I
    public float AIQ(float f) {
        return f / this.A00;
    }

    @Override // p000X.U9I
    public float AIU(float f) {
        return f * this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C58759TcC) && Float.compare(this.A00, ((C58759TcC) obj).A00) == 0);
    }

    public int hashCode() {
        return Float.floatToIntBits(this.A00);
    }

    public String toString() {
        float f = this.A00;
        StringBuilder sbA0n = AnonymousClass001.A0n("LinearFontScaleConverter(fontScale=");
        sbA0n.append(f);
        return AnonymousClass001.A0g(sbA0n, ')');
    }
}
