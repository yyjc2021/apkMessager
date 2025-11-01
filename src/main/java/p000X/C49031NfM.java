package p000X;

/* renamed from: X.NfM, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49031NfM implements OT7 {
    public final /* synthetic */ OT8 A00;
    public final /* synthetic */ InterfaceC50506OVx A01;

    public C49031NfM(OT8 ot8, InterfaceC50506OVx interfaceC50506OVx) {
        this.A00 = ot8;
        this.A01 = interfaceC50506OVx;
    }

    @Override // p000X.OT7
    public void onDismiss() {
        OT8 ot8 = this.A00;
        if (ot8 != null) {
            ot8.onDismiss();
        }
        this.A01.AOj();
    }
}
