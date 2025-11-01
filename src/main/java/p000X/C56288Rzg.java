package p000X;

/* renamed from: X.Rzg, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56288Rzg implements UAb, InterfaceC60122U8z {
    public InterfaceC60122U8z A00;
    public boolean A01;
    public final UAb A02;
    public final U7A A03;
    public final U7A A04;
    public final TEL A05;
    public final TEL A06;

    public C56288Rzg(UAb uAb, U7A u7a, U7A u7a2, TEL tel, TEL tel2) {
        this.A02 = uAb;
        this.A06 = tel;
        this.A05 = tel2;
        this.A04 = u7a;
        this.A03 = u7a2;
    }

    @Override // p000X.UAb
    public void BwM() {
        if (this.A01) {
            return;
        }
        this.A01 = true;
        this.A02.BwM();
    }

    @Override // p000X.UAb
    public void CHa(Object obj) {
        if (this.A01) {
            return;
        }
        this.A02.CHa(obj);
    }

    @Override // p000X.UAb
    public void CXY(InterfaceC60122U8z interfaceC60122U8z) {
        if (EnumC56292Rzk.A02(this.A00, interfaceC60122U8z)) {
            this.A00 = interfaceC60122U8z;
            this.A02.CXY(this);
        }
    }

    @Override // p000X.InterfaceC60122U8z
    public void dispose() {
        this.A00.dispose();
    }

    @Override // p000X.UAb
    public void onError(Throwable th) {
        if (this.A01) {
            AbstractC57730SuB.A00(th);
        } else {
            this.A01 = true;
            this.A02.onError(th);
        }
    }
}
