package p000X;

import android.content.Context;
import com.facebook.fbservice.service.ServiceException;

/* loaded from: classes6.dex */
public final class B6R extends AbstractC45222La6 {
    public Context A00;
    public C1CI A01;
    public InterfaceC36376HQb A02;
    public boolean A03;

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        if (this.A03) {
            Context context = this.A00;
            this.A01.A06(new RunnableC28745Dg6((C133746Pz) AbstractC165627oS.A12(context, 49494), C18N.A0t(context, 2132031666)));
        }
        InterfaceC36376HQb interfaceC36376HQb = this.A02;
        if (interfaceC36376HQb != null) {
            interfaceC36376HQb.Bzu();
        }
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        InterfaceC36376HQb interfaceC36376HQb = this.A02;
        if (interfaceC36376HQb != null) {
            interfaceC36376HQb.Bzo();
        }
    }
}
