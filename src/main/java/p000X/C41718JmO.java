package p000X;

/* renamed from: X.JmO */
/* loaded from: classes8.dex */
public final class C41718JmO {
    public int A00;
    public int A01;
    public InterfaceC44301KuM A02;
    public Integer A03 = C0RG.A00;

    public static void A00(C41718JmO c41718JmO) {
        if (c41718JmO.A00 == c41718JmO.A01 && c41718JmO.A03 == C0RG.A01) {
            Integer num = C0RG.A0C;
            c41718JmO.A03 = num;
            InterfaceC44301KuM interfaceC44301KuM = c41718JmO.A02;
            if (interfaceC44301KuM != null) {
                interfaceC44301KuM.CD5(num);
            }
        }
    }

    public void A01() {
        this.A01 = 0;
        this.A00 = 0;
        Integer num = C0RG.A00;
        if (num != this.A03) {
            this.A03 = num;
            InterfaceC44301KuM interfaceC44301KuM = this.A02;
            if (interfaceC44301KuM != null) {
                interfaceC44301KuM.CD5(num);
            }
        }
    }

    public void A02() {
        Integer num = C0RG.A01;
        if (num != this.A03) {
            this.A03 = num;
            InterfaceC44301KuM interfaceC44301KuM = this.A02;
            if (interfaceC44301KuM != null) {
                interfaceC44301KuM.CD5(num);
            }
        }
        A00(this);
    }
}
