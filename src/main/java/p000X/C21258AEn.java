package p000X;

import android.view.View;
import com.facebook.xapp.messaging.xma.event.OnXmaCtaClicked;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.AEn */
/* loaded from: classes5.dex */
public final class C21258AEn implements InterfaceC22008Ae5 {

    /* renamed from: $t */
    public final int f790$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public C21258AEn(int i, Object obj, Object obj2, Object obj3) {
        this.f790$t = i;
        this.A02 = obj3;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.InterfaceC22008Ae5
    public final void Bus(View view, C41681s6 c41681s6, InterfaceC22121Ag3 interfaceC22121Ag3, AnonymousClass834 anonymousClass834) {
        C113955Wf c113955Wf;
        InterfaceC1519178w interfaceC1519178w;
        InterfaceC875945w interfaceC875945w;
        switch (this.f790$t) {
            case 0:
                A12 a12 = (A12) this.A00;
                C201709hf c201709hf = (C201709hf) this.A02;
                A12.A01(view, c201709hf.A00, c201709hf, a12, A12.A00(c201709hf));
                return;
            case 1:
                C24750yX.A0G(view, 1);
                C195969Lr c195969Lr = (C195969Lr) this.A02;
                c113955Wf = c195969Lr.A03;
                interfaceC1519178w = (InterfaceC1519178w) ((C186418px) this.A01).A00;
                if (!c195969Lr.A05.Buz(view, interfaceC1519178w, c113955Wf)) {
                    C18960nH.A0G("LiveLocationCustomTemplateXmaComponent", AbstractC165647oU.A0a(interfaceC1519178w));
                }
                interfaceC875945w = c195969Lr.A02;
                break;
            case 2:
                C24750yX.A0G(view, 1);
                C9LY c9ly = (C9LY) this.A02;
                c113955Wf = c9ly.A02;
                interfaceC1519178w = (InterfaceC1519178w) ((C186418px) this.A00).A00;
                C24750yX.A0K(c113955Wf, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.XmaMessage");
                if (!c9ly.A04.Buz(view, interfaceC1519178w, c113955Wf)) {
                    C18960nH.A0G("OpgP2pCustomTemplateXmaComponent", AbstractC165647oU.A0a(interfaceC1519178w));
                }
                interfaceC875945w = c9ly.A01;
                break;
            case 3:
                C24750yX.A0G(view, 1);
                ANB anb = (ANB) this.A02;
                C113955Wf c113955Wf2 = (C113955Wf) this.A01;
                ANB.A01(view, c113955Wf2.A04, c113955Wf2, anb);
                return;
            default:
                C24750yX.A0G(view, 1);
                C9OQ c9oq = (C9OQ) this.A02;
                C113955Wf c113955Wf3 = (C113955Wf) this.A01;
                C9OQ.A05(view, c113955Wf3.A04, c113955Wf3, c9oq, null);
                return;
        }
        OnXmaCtaClicked.A00(interfaceC1519178w, interfaceC875945w, c113955Wf, null);
    }
}
