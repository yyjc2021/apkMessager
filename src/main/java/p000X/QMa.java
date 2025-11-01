package p000X;

/* loaded from: classes10.dex */
public final class QMa {
    public final /* synthetic */ C54481R7o A00;

    public QMa(C54481R7o c54481R7o) {
        this.A00 = c54481R7o;
    }

    public void A00(C52455Pnf c52455Pnf) {
        byte[] bArr = c52455Pnf.A01;
        C54481R7o c54481R7o = this.A00;
        if (bArr == null) {
            c54481R7o.A09 = C18N.A0g();
            c54481R7o.A07 = new C55160RbY("Could not retrieve data from photo processor.");
        } else {
            c54481R7o.A09 = AnonymousClass001.A0K();
            c54481R7o.A08 = c52455Pnf;
            if (c54481R7o.A06) {
                if (c54481R7o.A00.A01[((r2.A00 + 3) - 1) % 3] == null) {
                    return;
                }
            }
        }
        c54481R7o.A02.A01();
    }
}
