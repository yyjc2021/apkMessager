package p000X;

/* renamed from: X.TmZ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59337TmZ implements InterfaceC60103U8d {
    public C5HQ A00;
    public InterfaceC60103U8d A01;
    public boolean A02;

    @Override // p000X.InterfaceC60103U8d
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public void CTG(Sfi sfi) {
        if (sfi.A01) {
            C5HQ c5hq = this.A00;
            if (c5hq != null) {
                c5hq.A00();
                this.A00 = null;
            }
            if (this.A02) {
                return;
            }
            this.A02 = true;
            this.A01.CTG(sfi.A00);
        }
    }
}
