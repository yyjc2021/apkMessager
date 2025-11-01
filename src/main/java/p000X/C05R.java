package p000X;

/* renamed from: X.05R, reason: invalid class name */
/* loaded from: classes.dex */
public final class C05R {
    public final int A00;
    public final int A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C05R) {
                C05R c05r = (C05R) obj;
                if (this.A00 != c05r.A00 || this.A01 != c05r.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00 * 31) + this.A01;
    }

    public String toString() {
        return AbstractC10760Rg.A0g("CrashResilientEventSchemaKey(markerId=", ", schemaVersion=", ')', this.A00, this.A01);
    }

    public C05R(int i, int i2) {
        this.A00 = i;
        this.A01 = i2;
    }
}
