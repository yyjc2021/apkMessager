package p000X;

/* renamed from: X.Skt */
/* loaded from: classes11.dex */
public final class C57306Skt {
    public long A00;

    public boolean equals(Object obj) {
        return (obj instanceof C57306Skt) && this.A00 == ((C57306Skt) obj).A00;
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        long j = this.A00;
        return j == 0 ? "Unspecified" : j == 4294967296L ? "Sp" : j == 8589934592L ? "Em" : "Invalid";
    }
}
