package p000X;

/* renamed from: X.Pun, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52867Pun {
    public int A00;
    public C53527QMs A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (!(obj instanceof C52867Pun)) {
            return false;
        }
        C52867Pun c52867Pun = (C52867Pun) obj;
        return this.A01 == c52867Pun.A01 && this.A00 == c52867Pun.A00 && this.A03.equals(c52867Pun.A03) && this.A02.equals(c52867Pun.A02);
    }

    public int hashCode() {
        return AbstractC44814L6t.A03(this.A01, Integer.valueOf(this.A00), this.A03, this.A02);
    }

    public String toString() {
        return String.format("(status=%s, keyId=%s, keyType='%s', keyPrefix='%s')", this.A01, Integer.valueOf(this.A00), this.A03, this.A02);
    }
}
