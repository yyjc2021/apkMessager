package p000X;

/* renamed from: X.Sjt, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57261Sjt {
    public int A00;
    public long A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (obj != null) {
            if (obj != this) {
                if (obj instanceof C57261Sjt) {
                    C57261Sjt c57261Sjt = (C57261Sjt) obj;
                    if (this.A01 != c57261Sjt.A01 || !this.A02.equals(c57261Sjt.A02) || !this.A03.equals(c57261Sjt.A03) || this.A00 != c57261Sjt.A00) {
                    }
                }
            }
            return true;
        }
        return false;
    }
}
