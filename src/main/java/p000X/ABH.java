package p000X;

/* loaded from: classes5.dex */
public final class ABH implements U9Q {
    public U9Q A00;
    public U9Q A01;

    @Override // p000X.U9Q
    public int AiN() {
        return C0DG.A01(this.A01.AiN(), this.A00.AiN());
    }

    @Override // p000X.U9Q
    public int Aw8() {
        return C0DG.A01(this.A01.Aw8(), this.A00.Aw8());
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                ABH abh = (ABH) obj;
                if (this.A01 != abh.A01 || this.A00 != abh.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C0CV.A00(this.A01, this.A00);
    }
}
