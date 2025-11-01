package p000X;

import android.app.Dialog;
import android.content.Context;
import com.facebook.messaging.contacts.ranking.featurewallet.PpmlInitializer;

/* loaded from: classes9.dex */
public final class O53 implements C4LW {

    /* renamed from: $t */
    public final int f3007$t;
    public final Object A00;
    public final Object A01;

    public O53(Object obj, Object obj2, int i) {
        this.f3007$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    private final void A00() {
        C0X0 c0x0A00 = AbstractC47094McC.A00((Context) this.A00);
        if (c0x0A00 != null) {
            C09Z c09z = (C09Z) this.A01;
            Dialog dialog = c09z.mDialog;
            if (C0A8.A01(c0x0A00) && dialog != null && dialog.isShowing()) {
                c09z.A0z();
            }
        }
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f3007$t) {
            case 0:
                A00();
                break;
            case 1:
                ((OWG) this.A01).C4e(th, -1);
                break;
            default:
                C18960nH.A0Q("OdmlTaskPpmlInitializer", th, "Failed to load PyTorch native libraries!");
                break;
        }
    }

    @Override // p000X.C4LW
    public void onSuccess(Object obj) {
        switch (this.f3007$t) {
            case 0:
                A00();
                break;
            case 1:
                MSA msa = (MSA) obj;
                int i = msa.A00;
                boolean z = msa.A02;
                OWG owg = (OWG) this.A01;
                if (!z) {
                    owg.CYA(msa.A01, i);
                    break;
                } else {
                    owg.C4e(AnonymousClass001.A0H(AbstractC10760Rg.A0F(i, "Status code: ", " Result: ", msa.A01)), i);
                    break;
                }
            default:
                PpmlInitializer ppmlInitializer = (PpmlInitializer) this.A00;
                if (this.A01 == C0RG.A0C) {
                    ppmlInitializer.A03.run();
                    break;
                }
                break;
        }
    }
}
