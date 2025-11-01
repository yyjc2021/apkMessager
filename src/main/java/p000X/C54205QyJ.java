package p000X;

import java.util.Arrays;

/* renamed from: X.QyJ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54205QyJ implements InterfaceC164057lV {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public String A05;
    public String A06;
    public byte[] A07;

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ byte[] BP2() {
        return null;
    }

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ C132756Mc BP3() {
        return null;
    }

    @Override // p000X.InterfaceC164057lV
    public void Chk(C132536Lg c132536Lg) {
        c132536Lg.A01(this.A07, this.A03);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C54205QyJ c54205QyJ = (C54205QyJ) obj;
                if (this.A03 != c54205QyJ.A03 || !this.A06.equals(c54205QyJ.A06) || !this.A05.equals(c54205QyJ.A05) || this.A04 != c54205QyJ.A04 || this.A02 != c54205QyJ.A02 || this.A01 != c54205QyJ.A01 || this.A00 != c54205QyJ.A00 || !Arrays.equals(this.A07, c54205QyJ.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC50865Og0.A0F(this.A07, (((((((AnonymousClass001.A04(this.A05, AnonymousClass001.A04(this.A06, (527 + this.A03) * 31)) + this.A04) * 31) + this.A02) * 31) + this.A01) * 31) + this.A00) * 31);
    }

    public String toString() {
        return AbstractC10760Rg.A0x("Picture: mimeType=", this.A06, ", description=", this.A05);
    }
}
