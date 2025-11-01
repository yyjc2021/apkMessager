package p000X;

/* renamed from: X.6Lv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132686Lv {
    public static final C132686Lv A01 = new C132686Lv(new C132676Lu().A00());
    public final C132696Lw A00;

    public C132686Lv(C132696Lw c132696Lw) {
        this.A00 = c132696Lw;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C132686Lv) {
            return this.A00.equals(((C132686Lv) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
