package p000X;

import androidx.compose.runtime.MutableState;

/* renamed from: X.TbQ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58713TbQ implements InterfaceC60088U7i, InterfaceC60089U7j, InterfaceC60059U5t {
    public int A00;
    public int A01;
    public C59765TxH A02;
    public MutableState A03;
    public InterfaceC60088U7i A04;
    public Object A05;
    public boolean A06;

    @Override // p000X.InterfaceC60089U7j
    public C58713TbQ ChE() {
        if (this.A06) {
            throw AnonymousClass001.A0P("Pin should not be called on an already disposed item ");
        }
        if (this.A01 == 0) {
            this.A02.A00.add(this);
            InterfaceC60089U7j interfaceC60089U7j = (InterfaceC60089U7j) this.A03.getValue();
            this.A04 = interfaceC60089U7j != null ? interfaceC60089U7j.ChE() : null;
        }
        this.A01++;
        return this;
    }

    @Override // p000X.InterfaceC60088U7i
    public void release() {
        if (this.A06) {
            return;
        }
        int i = this.A01;
        if (i <= 0) {
            throw AnonymousClass001.A0P("Release should only be called once");
        }
        int i2 = i - 1;
        this.A01 = i2;
        if (i2 == 0) {
            this.A02.A00.remove(this);
            InterfaceC60088U7i interfaceC60088U7i = this.A04;
            if (interfaceC60088U7i != null) {
                interfaceC60088U7i.release();
            }
            this.A04 = null;
        }
    }
}
