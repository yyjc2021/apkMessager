package p000X;

/* renamed from: X.R2w, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54372R2w implements InterfaceC55634Rlw {
    public final /* synthetic */ P2N A00;

    public C54372R2w(P2N p2n) {
        this.A00 = p2n;
    }

    @Override // p000X.InterfaceC55634Rlw
    public final void Cjd(P30 p30) {
        String str;
        P2N p2n = this.A00;
        p2n.A07 = p30;
        QRD qrd = p2n.A04;
        if (qrd == null) {
            str = "arEngineHelper";
        } else {
            C53456QIc c53456QIc = p2n.A05;
            if (c53456QIc == null) {
                str = "glRenderersListUpdatedNotifier";
            } else {
                C53627QTx c53627QTx = p2n.A06;
                if (c53627QTx != null) {
                    qrd.A01(c53456QIc, c53627QTx, p30);
                    return;
                }
                str = "onReleaseListener";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
