package p000X;

/* renamed from: X.6OF, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6OF {
    public static final C6OF A02 = new C6OF();
    public byte A00;
    public boolean A01;

    public C6OF(byte b, boolean z) {
        this.A00 = b;
        this.A01 = z;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj != null && (obj instanceof C6OF)) {
                C6OF c6of = (C6OF) obj;
                if (this.A00 != c6of.A00 || this.A01 != c6of.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(new Boolean(this.A01), new Byte(this.A00).hashCode());
    }

    public C6OF() {
        this.A00 = (byte) 3;
        this.A01 = true;
    }
}
