package p000X;

/* renamed from: X.OkO, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51118OkO {
    public static final C51118OkO A02 = new C51118OkO();
    public final int A00;
    public final int A01;

    static {
        new C51118OkO(0, 0);
    }

    public C51118OkO(int i, int i2) {
        if (i < 0 && i != -1) {
            throw AnonymousClass001.A0L("Failed requirement.");
        }
        this.A01 = i;
        this.A00 = i2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C51118OkO)) {
            return false;
        }
        C51118OkO c51118OkO = (C51118OkO) obj;
        return c51118OkO.A01 == this.A01 && c51118OkO.A00 == this.A00;
    }

    public int hashCode() {
        return this.A01 ^ this.A00;
    }

    public String toString() {
        return AbstractC10760Rg.A0g("PlayPosition{startFromPosition=", ", lastStartPosition=", '}', this.A01, this.A00);
    }

    public C51118OkO() {
        this.A01 = -1;
        this.A00 = -1;
    }
}
