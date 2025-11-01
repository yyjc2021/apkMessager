package p000X;

/* renamed from: X.Put */
/* loaded from: classes10.dex */
public final class C52873Put {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C52873Put c52873Put = (C52873Put) obj;
                if (this.A04 != c52873Put.A04 || this.A03 != c52873Put.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((int) this.A04) * 31) + ((int) this.A03);
    }

    public String toString() {
        String str = String.format("<S t=\"%d\" d=\"%d\"/>", AbstractC50863Ofy.A1Z(Long.valueOf(this.A04), this.A03));
        return this.A05 ? AbstractC10760Rg.A0Z(str, " (p) ") : str;
    }
}
