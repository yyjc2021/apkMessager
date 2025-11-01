package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.xapp.messaging.xma.event.OnXmaCtaClicked;

/* renamed from: X.AEp */
/* loaded from: classes5.dex */
public final class C21260AEp implements InterfaceC22008Ae5 {

    /* renamed from: $t */
    public final int f791$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C21260AEp(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f791$t = i;
        this.A01 = obj4;
        this.A00 = obj2;
        this.A02 = obj;
        this.A03 = obj3;
    }

    @Override // p000X.InterfaceC22008Ae5
    public void Bus(View view, C41681s6 c41681s6, InterfaceC22121Ag3 interfaceC22121Ag3, AnonymousClass834 anonymousClass834) {
        switch (this.f791$t) {
            case 0:
                ((InterfaceC44561Kyh) this.A01).BsP((Context) this.A02, (I8B) this.A00);
                break;
            case 1:
                C24750yX.A0G(view, 1);
                C21444AMy c21444AMy = (C21444AMy) this.A03;
                C113955Wf c113955Wf = (C113955Wf) this.A02;
                InterfaceC1519178w interfaceC1519178w = (InterfaceC1519178w) this.A00;
                if (!c21444AMy.A01.Buz(view, interfaceC1519178w, c113955Wf)) {
                    C18960nH.A0G("SharedStackXmaRenderer", AbstractC165647oU.A0a(interfaceC1519178w));
                }
                OnXmaCtaClicked.A00(interfaceC1519178w, c21444AMy.A00, c113955Wf, null);
                break;
            case 2:
                C24750yX.A0G(view, 1);
                ANB anb = (ANB) this.A03;
                ANB.A01(view, (InterfaceC1519178w) ((C186418px) this.A00).A00, (C113955Wf) this.A02, anb);
                break;
            case 3:
                C24750yX.A0G(view, 1);
                C9OQ c9oq = (C9OQ) this.A03;
                C9OQ.A05(view, (InterfaceC1519178w) ((C186418px) this.A00).A00, (C113955Wf) this.A02, c9oq, null);
                break;
        }
    }
}
