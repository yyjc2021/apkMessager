package p000X;

import com.facebook.payments.cart.model.PaymentsCartParams;
import java.util.List;

/* renamed from: X.Ntz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49690Ntz implements OYQ {
    public List A00;

    @Override // p000X.OYQ
    public void A5d(OYP oyp) {
        this.A00.add(oyp);
    }

    @Override // p000X.OYQ
    public void ATp(PaymentsCartParams paymentsCartParams, String str) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.OYQ
    public boolean BRC() {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.OYQ
    public void CoS(OYP oyp) {
        this.A00.remove(oyp);
    }

    @Override // p000X.OYQ
    public void DBw(PaymentsCartParams paymentsCartParams) {
        throw AnonymousClass001.A0p();
    }
}
