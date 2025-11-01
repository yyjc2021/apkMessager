package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DW6 implements InterfaceC44536KyI {

    /* renamed from: $t */
    public final int f1370$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public DW6(Object obj, Object obj2, int i) {
        this.f1370$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.InterfaceC44536KyI
    public void CV8() {
        int i = this.f1370$t;
        Object obj = this.A01;
        if (i == 0) {
            C41681s6 c41681s6 = (C41681s6) obj;
            if (c41681s6.A02 != null) {
                c41681s6.A0T(AbstractC22361AkM.A0H(1, false), "updateState:CustomerFeedbackRootComponent.updateIsKeyboardOpenState");
                return;
            }
            return;
        }
        C25145BrC c25145BrC = (C25145BrC) obj;
        if (c25145BrC.A0M) {
            C1071651o c1071651o = c25145BrC.A05;
            if ((c1071651o != null ? c1071651o.A00 : null) != C0RG.A00 || AbstractC165627oS.A1a(c25145BrC.A0F)) {
                return;
            }
            ((C2JG) this.A00).A02();
            c25145BrC.A0C.CGW();
        }
    }

    @Override // p000X.InterfaceC44536KyI
    public void CV9(int i) {
    }

    @Override // p000X.InterfaceC44536KyI
    public void CVA(int i) {
        if (this.f1370$t != 0) {
            ((C25145BrC) this.A01).A0C.CGZ();
            return;
        }
        DialogC39082Ift dialogC39082Ift = (DialogC39082Ift) this.A00;
        if (dialogC39082Ift != null && dialogC39082Ift.isShowing()) {
            dialogC39082Ift.A0F(true, true);
        }
        C41681s6 c41681s6 = (C41681s6) this.A01;
        if (c41681s6.A02 != null) {
            c41681s6.A0T(AbstractC165627oS.A0W(true, 1), "updateState:CustomerFeedbackRootComponent.updateIsKeyboardOpenState");
        }
    }
}
