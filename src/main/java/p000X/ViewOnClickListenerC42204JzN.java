package p000X;

import android.view.View;

/* renamed from: X.JzN */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42204JzN implements View.OnClickListener {
    public final /* synthetic */ C40263J7e A00;

    public ViewOnClickListenerC42204JzN(C40263J7e c40263J7e) {
        this.A00 = c40263J7e;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC44555Kyb interfaceC44555Kyb;
        int iA05 = C0DX.A05(813766978);
        JMS jms = this.A00.A04;
        if (jms != null && (interfaceC44555Kyb = jms.A00.A0c) != null) {
            interfaceC44555Kyb.CaM();
        }
        C0DX.A0B(1981817051, iA05);
    }
}
