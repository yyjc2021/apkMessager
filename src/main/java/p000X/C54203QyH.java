package p000X;

/* renamed from: X.QyH */
/* loaded from: classes10.dex */
public final class C54203QyH implements InterfaceC164057lV {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;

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
            if (obj != null && getClass() == obj.getClass()) {
                C54203QyH c54203QyH = (C54203QyH) obj;
                if (this.A02 != c54203QyH.A02 || this.A01 != c54203QyH.A01 || this.A00 != c54203QyH.A00 || this.A04 != c54203QyH.A04 || this.A03 != c54203QyH.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.A03, AnonymousClass002.A01(this.A04, AnonymousClass002.A01(this.A00, AnonymousClass002.A01(this.A01, AnonymousClass002.A01(this.A02, 527)))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Motion photo metadata: photoStartPosition=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC36434HSp.A00(164));
        sbA0k.append(this.A01);
        sbA0k.append(", photoPresentationTimestampUs=");
        sbA0k.append(this.A00);
        sbA0k.append(", videoStartPosition=");
        sbA0k.append(this.A04);
        sbA0k.append(", videoSize=");
        return AbstractC50863Ofy.A0u(sbA0k, this.A03);
    }
}
