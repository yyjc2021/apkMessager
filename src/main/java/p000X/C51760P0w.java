package p000X;

/* renamed from: X.P0w, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51760P0w extends C0JW {
    public int A00;
    public long A01;
    public EnumC52199Pfh A02;
    public Integer A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C51760P0w) {
                C51760P0w c51760P0w = (C51760P0w) obj;
                if (this.A02 != c51760P0w.A02 || this.A00 != c51760P0w.A00 || this.A03 != c51760P0w.A03 || this.A01 != c51760P0w.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA06 = (C18N.A06(this.A02) + this.A00) * 31;
        int iIntValue = this.A03.intValue();
        switch (iIntValue) {
            case 1:
                str = "FLUSH_APPEND";
                break;
            case 2:
                str = "DURATION_BASED";
                break;
            default:
                str = "APPEND";
                break;
        }
        return ((iA06 + str.hashCode() + iIntValue) * 31) + C18O.A00(this.A01);
    }
}
