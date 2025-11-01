package p000X;

/* renamed from: X.8XZ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8XZ implements C4LW {
    public C8W8 A00;
    public C2CD A01;
    public C41681s6 A02;
    public AbstractC201269gn A03;
    public boolean A04;
    public boolean A05;
    public final C138196db A06;
    public final C8XX A07;
    public final C138206dc A08;
    public final InterfaceC12750aj A09;

    public C8XZ(C8W8 c8w8, C2CD c2cd, C41681s6 c41681s6, C138196db c138196db, AbstractC201269gn abstractC201269gn, C8XX c8xx, C138206dc c138206dc, InterfaceC12750aj interfaceC12750aj, boolean z, boolean z2) {
        C24750yX.A0G(c138196db, 2);
        C24750yX.A0G(c138206dc, 3);
        C24750yX.A0G(interfaceC12750aj, 10);
        this.A02 = c41681s6;
        this.A06 = c138196db;
        this.A08 = c138206dc;
        this.A03 = abstractC201269gn;
        this.A07 = c8xx;
        this.A05 = z;
        this.A00 = c8w8;
        this.A01 = c2cd;
        this.A04 = z2;
        this.A09 = interfaceC12750aj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        ((C0NH) this.A09.get()).softReport("Messenger:ImagePipelineWrapper:PhotoComponentImageRequestsListener:onFailure", th);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        if (obj != null) {
            C41681s6 c41681s6 = this.A02;
            boolean z = this.A05;
            C138196db c138196db = this.A06;
            C138206dc c138206dc = this.A08;
            AbstractC201269gn abstractC201269gn = this.A03;
            C8XX c8xx = this.A07;
            C8W8 c8w8 = this.A00;
            C2CD c2cd = this.A01;
            boolean z2 = this.A04;
            if (c41681s6.A02 != null) {
                c41681s6.A0S(new C52122Sr(new Object[]{Boolean.valueOf(z), obj, c138196db, c138206dc, abstractC201269gn, c8xx, c8w8, c2cd, Boolean.valueOf(z2)}, 0), "updateState:PhotoComponent.onUpdateDraweeController");
            }
        }
    }
}
