package p000X;

/* renamed from: X.GgH */
/* loaded from: classes7.dex */
public final class C34840GgH implements InterfaceC44229KtB {

    /* renamed from: $t */
    public final int f1831$t;
    public final Object A00;

    public C34840GgH(Object obj, int i) {
        this.f1831$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44229KtB
    public void C15() {
        C34107G5o c34107G5o;
        C30281EGj c30281EGj;
        switch (this.f1831$t) {
            case 0:
                ((ViewOnTouchListenerC42249K0g) this.A00).A03.A01("bk.action.navigation.ResumeStoryViewer");
                return;
            case 1:
                c34107G5o = ((C35023GjG) this.A00).A08;
                break;
            case 2:
                c34107G5o = ((C35024GjH) this.A00).A07;
                break;
            case 3:
                C27125CpH c27125CpH = ((C27230Cqz) this.A00).A00;
                if (c27125CpH != null) {
                    c27125CpH.A00.A05(new C8t9(false, 3));
                    return;
                }
                return;
            case 4:
                C30300EHf c30300EHf = ((EKN) this.A00).A01;
                if (c30300EHf == null || (c30281EGj = c30300EHf.A00) == null) {
                    return;
                }
                C30281EGj.A00(c30281EGj).A01(EnumC30323EIe.A0E);
                return;
            default:
                ((EKN) this.A00).A00(false);
                return;
        }
        c34107G5o.A0B = false;
        C34107G5o.A00(c34107G5o);
    }
}
