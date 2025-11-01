package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.xapp.messaging.xma.event.OnXmaCtaClicked;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.AEm, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21257AEm implements InterfaceC22008Ae5 {

    /* renamed from: $t */
    public final int f789$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C21257AEm(Object obj, Object obj2, int i) {
        this.f789$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC22008Ae5
    public final void Bus(View view, C41681s6 c41681s6, InterfaceC22121Ag3 interfaceC22121Ag3, AnonymousClass834 anonymousClass834) {
        HT4 ht4;
        switch (this.f789$t) {
            case 0:
                C25079Bq8 c25079Bq8 = (C25079Bq8) this.A01;
                int i = C25079Bq8.A08;
                c25079Bq8.A06.invoke();
                break;
            case 1:
                C24750yX.A0G(c41681s6, 0);
                I8V i8vBHs = ((InterfaceC22305AjS) this.A01).BHs();
                if (i8vBHs != null && (ht4 = (HT4) i8vBHs.A0W(C9FO.class, -1313668385, -346776721, 1782986365)) != null && ht4.A0m() != null) {
                    C44827L7j c44827L7j = (C44827L7j) AbstractC165617oR.A0o(this.A00);
                    Context contextA00 = C41681s6.A00(c41681s6);
                    N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.fbpay.offer_card");
                    n3iA0D.A02(AbstractC44809L6o.A00(487), ht4.A0m());
                    AbstractC165607oQ.A1F(contextA00, c44827L7j, n3iA0D);
                    break;
                }
                break;
            default:
                C24750yX.A0G(view, 1);
                C188298uG c188298uG = (C188298uG) this.A01;
                InterfaceC164647mX interfaceC164647mX = c188298uG.A03;
                InterfaceC1519178w interfaceC1519178w = (InterfaceC1519178w) ((C186418px) this.A00).A00;
                C24750yX.A0K(interfaceC164647mX, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.XmaMessage");
                C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
                if (!c188298uG.A05.Buz(view, interfaceC1519178w, c113955Wf)) {
                    C18960nH.A0G("StandardGenericCustomTemplateXmaRenderer", AbstractC165647oU.A0a(interfaceC1519178w));
                }
                OnXmaCtaClicked.A00(interfaceC1519178w, c188298uG.A02, c113955Wf, null);
                break;
        }
    }
}
