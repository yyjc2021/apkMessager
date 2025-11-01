package p000X;

import java.util.Arrays;

/* renamed from: X.Otv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51474Otv extends AbstractC51147Okx {
    public String A00;
    public boolean A01;
    public boolean A02;
    public AbstractC51147Okx[] A03;
    public String[] A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C51474Otv c51474Otv = (C51474Otv) obj;
                if (this.A02 != c51474Otv.A02 || this.A01 != c51474Otv.A01 || !AbstractC57752iI.A00(this.A00, c51474Otv.A00) || !Arrays.equals(this.A04, c51474Otv.A04) || !Arrays.equals(this.A03, c51474Otv.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((527 + (this.A02 ? 1 : 0)) * 31) + (this.A01 ? 1 : 0)) * 31) + C18P.A06(this.A00);
    }
}
