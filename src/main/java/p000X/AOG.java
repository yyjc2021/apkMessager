package p000X;

import android.app.Activity;
import android.view.View;

/* loaded from: classes5.dex */
public final class AOG implements C4LW {
    public final /* synthetic */ C176178Kg A00;
    public final /* synthetic */ boolean A01;

    public AOG(C176178Kg c176178Kg, boolean z) {
        this.A00 = c176178Kg;
        this.A01 = z;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C24750yX.A0G(obj, 0);
        if (obj == C8FE.A04 || obj == C8FE.A03) {
            return;
        }
        C176178Kg c176178Kg = this.A00;
        if (C8r3.A0S(c176178Kg) && C8r3.A0N(c176178Kg) != null) {
            Ff4 ff4 = (Ff4) C273418w.A0D(c176178Kg.A0F);
            Object objA0N = C8r3.A0N(c176178Kg);
            C24750yX.A0K(objA0N, "null cannot be cast to non-null type android.view.View");
            ff4.A00((Activity) AnonymousClass039.A00(((View) ((InterfaceC22322Ajj) C8r3.A0N(c176178Kg))).getContext(), Activity.class), (View) objA0N, C0RG.A01, this.A01);
        }
        int i = AbstractC165637oT.A1Y(c176178Kg.A09) ? 2132035206 : 2132035204;
        if (C8r3.A0S(c176178Kg)) {
            ((InterfaceC22322Ajj) C8r3.A0N(c176178Kg)).A8i(AbstractC165607oQ.A0j(c176178Kg.A0a).BNf(), i);
        }
    }
}
