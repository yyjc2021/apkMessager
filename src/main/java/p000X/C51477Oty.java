package p000X;

import java.util.Arrays;

/* renamed from: X.Oty, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51477Oty extends AbstractC51147Okx {
    public String A00;
    public byte[] A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C51477Oty c51477Oty = (C51477Oty) obj;
                if (!AbstractC57752iI.A00(this.A00, c51477Oty.A00) || !Arrays.equals(this.A01, c51477Oty.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC50865Og0.A0F(this.A01, (527 + C18P.A06(this.A00)) * 31);
    }

    @Override // p000X.AbstractC51147Okx
    public String toString() {
        return AbstractC10760Rg.A0k(super.A00, ": owner=", this.A00);
    }
}
