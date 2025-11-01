package p000X;

/* renamed from: X.K5j */
/* loaded from: classes8.dex */
public final class C42381K5j implements HMQ {
    public final /* synthetic */ ViewOnTouchListenerC42249K0g A00;
    public final /* synthetic */ InterfaceC44543KyP A01;

    public C42381K5j(ViewOnTouchListenerC42249K0g viewOnTouchListenerC42249K0g, InterfaceC44543KyP interfaceC44543KyP) {
        this.A00 = viewOnTouchListenerC42249K0g;
        this.A01 = interfaceC44543KyP;
    }

    @Override // p000X.HMQ
    public void CaN(I04 i04) {
        InterfaceC44543KyP interfaceC44543KyP = this.A01;
        if (interfaceC44543KyP != null) {
            ViewOnTouchListenerC42249K0g viewOnTouchListenerC42249K0g = this.A00;
            AbstractC36766Hcw.A01(viewOnTouchListenerC42249K0g.A06, viewOnTouchListenerC42249K0g.A04, C44871L9k.A01, interfaceC44543KyP);
        }
        ViewOnTouchListenerC42249K0g viewOnTouchListenerC42249K0g2 = this.A00;
        if (viewOnTouchListenerC42249K0g2.A06.getBoolean(40, false)) {
            viewOnTouchListenerC42249K0g2.A03.A01(ECE.A00(54));
        }
    }
}
