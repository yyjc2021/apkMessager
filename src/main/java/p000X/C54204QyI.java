package p000X;

/* renamed from: X.QyI */
/* loaded from: classes10.dex */
public final class C54204QyI implements InterfaceC164057lV {
    public int A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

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
        String str = this.A03;
        if (str != null) {
            c132536Lg.A0E = str;
        }
        String str2 = this.A02;
        if (str2 != null) {
            c132536Lg.A0D = str2;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C54204QyI c54204QyI = (C54204QyI) obj;
                if (this.A00 != c54204QyI.A00 || !AbstractC57752iI.A00(this.A02, c54204QyI.A02) || !AbstractC57752iI.A00(this.A03, c54204QyI.A03) || !AbstractC57752iI.A00(this.A04, c54204QyI.A04) || this.A05 != c54204QyI.A05 || this.A01 != c54204QyI.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((527 + this.A00) * 31) + C18P.A06(this.A02)) * 31) + C18P.A06(this.A03)) * 31) + AbstractC50863Ofy.A0E(this.A04)) * 31) + (this.A05 ? 1 : 0)) * 31) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("IcyHeaders: name=\"");
        sbA0k.append(this.A03);
        sbA0k.append("\", genre=\"");
        sbA0k.append(this.A02);
        sbA0k.append("\", bitrate=");
        sbA0k.append(this.A00);
        sbA0k.append(", metadataInterval=");
        return AbstractC93734aB.A1A(sbA0k, this.A01);
    }
}
