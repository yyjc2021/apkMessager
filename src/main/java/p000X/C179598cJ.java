package p000X;

/* renamed from: X.8cJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C179598cJ {
    public final String A00;
    public final int A01;

    public C179598cJ(String str, int i) {
        this.A00 = str;
        this.A01 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C179598cJ) {
                C179598cJ c179598cJ = (C179598cJ) obj;
                if (!C24750yX.areEqual(this.A00, c179598cJ.A00) || this.A01 != c179598cJ.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00.hashCode() * 31) + this.A01;
    }

    public String toString() {
        return AbstractC10760Rg.A0p("HookKey(globalKey=", this.A00, C18M.A00(119), ')', this.A01);
    }
}
