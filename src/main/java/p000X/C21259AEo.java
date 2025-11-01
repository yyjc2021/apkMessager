package p000X;

import android.view.View;
import com.facebook.xapp.messaging.xma.event.OnXmaCtaClicked;

/* renamed from: X.AEo, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21259AEo implements InterfaceC22008Ae5 {
    public final /* synthetic */ long A00;
    public final /* synthetic */ InterfaceC1519178w A01;
    public final /* synthetic */ C113955Wf A02;
    public final /* synthetic */ C9ME A03;

    public C21259AEo(InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf, C9ME c9me, long j) {
        this.A03 = c9me;
        this.A02 = c113955Wf;
        this.A01 = interfaceC1519178w;
        this.A00 = j;
    }

    @Override // p000X.InterfaceC22008Ae5
    public final void Bus(View view, C41681s6 c41681s6, InterfaceC22121Ag3 interfaceC22121Ag3, AnonymousClass834 anonymousClass834) {
        C24750yX.A0G(view, 1);
        C9ME c9me = this.A03;
        InterfaceC22078AfE interfaceC22078AfE = c9me.A05;
        C113955Wf c113955Wf = this.A02;
        InterfaceC1519178w interfaceC1519178w = this.A01;
        if (!interfaceC22078AfE.Buz(view, interfaceC1519178w, c113955Wf)) {
            C18960nH.A0G("HScrollAttachmentWrapperComponent", AbstractC165647oU.A0a(interfaceC1519178w));
        }
        OnXmaCtaClicked.A00(interfaceC1519178w, c9me.A03, c113955Wf, Integer.valueOf((int) this.A00));
    }
}
