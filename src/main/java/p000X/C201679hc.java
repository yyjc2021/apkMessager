package p000X;

/* renamed from: X.9hc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201679hc {
    public float A00;
    public float A01;
    public int A02;
    public long A03;

    public boolean equals(Object obj) {
        if (!(obj instanceof C201679hc)) {
            return false;
        }
        C201679hc c201679hc = (C201679hc) obj;
        return c201679hc.A01 == this.A01 && c201679hc.A00 == this.A00 && c201679hc.A03 == this.A03 && c201679hc.A02 == this.A02;
    }

    public int hashCode() {
        return AnonymousClass002.A01(this.A03, C18N.A01(Float.floatToIntBits(this.A01) * 31, this.A00)) + this.A02;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RotaryScrollEvent(verticalScrollPixels=");
        sbA0k.append(this.A01);
        sbA0k.append(",horizontalScrollPixels=");
        sbA0k.append(this.A00);
        sbA0k.append(",uptimeMillis=");
        sbA0k.append(this.A03);
        sbA0k.append(",deviceId=");
        sbA0k.append(this.A02);
        return C18P.A0o(sbA0k);
    }
}
