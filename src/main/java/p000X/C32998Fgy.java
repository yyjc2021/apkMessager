package p000X;

/* renamed from: X.Fgy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32998Fgy {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C32998Fgy c32998Fgy = (C32998Fgy) obj;
                String str = this.A00;
                String str2 = c32998Fgy.A00;
                if (str != null) {
                    if (str.equals(str2)) {
                    }
                } else if (str2 != null) {
                    return false;
                }
                String str3 = this.A01;
                String str4 = c32998Fgy.A01;
                if (str3 != null) {
                    return str3.equals(str4);
                }
                if (str4 == null) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = C18P.A06(this.A00) * 31;
        String str = this.A01;
        return iA06 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return AbstractC10760Rg.A12("SuggestedReelModel{reelThumbnailUrl='", this.A00, "', reelUrl='", this.A01, "'}");
    }
}
