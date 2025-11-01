package p000X;

/* loaded from: classes11.dex */
public final class S22 implements InterfaceC163837l8 {
    public final /* synthetic */ S21 A00;

    public S22(S21 s21) {
        this.A00 = s21;
    }

    private void A00(Object obj) {
        S21 s21 = this.A00;
        synchronized (s21) {
            s21.A00 = obj;
        }
        C4CM c4cm = s21.A03;
        if (c4cm.BZf()) {
            c4cm.Co1(s21.A04);
            S21.A02(s21);
        } else {
            if (s21.A05.getAndSet(true)) {
                return;
            }
            c4cm.Chr(s21.A04, "TransformedData_emitResult");
        }
    }

    @Override // p000X.InterfaceC163837l8
    public void ClC(Object obj) {
        A00(obj);
    }

    @Override // p000X.InterfaceC163837l8
    public void ClG(Object obj) {
        A00(obj);
    }
}
