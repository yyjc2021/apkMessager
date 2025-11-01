package p000X;

/* renamed from: X.BQu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23917BQu extends C0JW {

    /* renamed from: $t */
    public final int f1053$t;
    public final long A00;

    public C23917BQu(long j, int i) {
        this.f1053$t = i;
        this.A00 = j;
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f1053$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                break;
            case 1:
            default:
                return super.equals(obj);
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                break;
        }
        if (!(obj instanceof C23917BQu)) {
            return false;
        }
        C23917BQu c23917BQu = (C23917BQu) obj;
        return c23917BQu.f1053$t == i && this.A00 == c23917BQu.A00;
    }

    public int hashCode() {
        switch (this.f1053$t) {
            case 0:
            case 2:
                return C18O.A00(this.A00);
            case 1:
            default:
                return super.hashCode();
        }
    }
}
