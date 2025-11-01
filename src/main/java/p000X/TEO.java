package p000X;

/* loaded from: classes11.dex */
public final class TEO {
    public final C59779TxW A00 = C59779TxW.A02(new C57243SjV[16]);

    public final void A00(Throwable th) {
        C59779TxW c59779TxW = this.A00;
        int i = c59779TxW.A00;
        InterfaceC89104Dm[] interfaceC89104DmArr = new InterfaceC89104Dm[i];
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC89104DmArr[i2] = ((C57243SjV) c59779TxW.A01[i2]).A01;
        }
        for (int i3 = 0; i3 < i; i3++) {
            interfaceC89104DmArr[i3].ADx(th);
        }
        if (c59779TxW.A00 != 0) {
            throw AnonymousClass001.A0P("uncancelled requests present");
        }
    }
}
