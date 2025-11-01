package p000X;

import java.util.Arrays;

/* renamed from: X.Otx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51476Otx extends AbstractC51147Okx {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public String A04;
    public AbstractC51147Okx[] A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C51476Otx c51476Otx = (C51476Otx) obj;
                if (this.A01 != c51476Otx.A01 || this.A00 != c51476Otx.A00 || this.A03 != c51476Otx.A03 || this.A02 != c51476Otx.A02 || !AbstractC57752iI.A00(this.A04, c51476Otx.A04) || !Arrays.equals(this.A05, c51476Otx.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((527 + this.A01) * 31) + this.A00) * 31) + ((int) this.A03)) * 31) + ((int) this.A02)) * 31) + C18P.A06(this.A04);
    }
}
