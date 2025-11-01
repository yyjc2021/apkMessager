package p000X;

/* renamed from: X.QyG, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54202QyG implements InterfaceC164057lV {
    public long A00;
    public long A01;
    public long A02;

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ byte[] BP2() {
        return null;
    }

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ C132756Mc BP3() {
        return null;
    }

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ void Chk(C132536Lg c132536Lg) {
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C54202QyG) {
                C54202QyG c54202QyG = (C54202QyG) obj;
                if (this.A00 != c54202QyG.A00 || this.A01 != c54202QyG.A01 || this.A02 != c54202QyG.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.A02, AnonymousClass002.A01(this.A01, AnonymousClass002.A01(this.A00, 527)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Mp4Timestamp: creation time=");
        sbA0k.append(this.A00);
        sbA0k.append(", modification time=");
        sbA0k.append(this.A01);
        sbA0k.append(", timescale=");
        return AbstractC50863Ofy.A0u(sbA0k, this.A02);
    }
}
