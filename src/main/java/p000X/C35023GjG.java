package p000X;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.montageads.models.SingleMontageAd;

/* renamed from: X.GjG, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35023GjG implements HQX {
    public Context A00;
    public ViewGroup A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public GDI A07;
    public C34107G5o A08;
    public SingleMontageAd A09;
    public Runnable A0A;

    @Override // p000X.HQX
    public void BrI() {
        AbstractC93734aB.A0I(this.A04).removeCallbacks(this.A0A);
    }

    @Override // p000X.HQX
    public void Brn(C62082rd c62082rd, SingleMontageAd singleMontageAd, int i) {
        this.A09 = singleMontageAd;
    }

    @Override // p000X.HQX
    public void CG1() {
    }

    @Override // p000X.HQX
    public void CKL(boolean z) {
        long jA0E = C18P.A0E(this.A03);
        if (z) {
            C1C7.A04(this.A02, 163997);
            if (C18N.A1X(C1CO.A08(), 36311831070117927L)) {
                this.A0A = new H9Z(this);
                AbstractC93734aB.A0I(this.A04).postDelayed(this.A0A, 3000L);
                return;
            }
            return;
        }
        if (jA0E >= 0 || this.A0A == null) {
            return;
        }
        C0M4 c0m4 = this.A04;
        if (AbstractC93734aB.A0I(c0m4).hasCallbacks(this.A0A)) {
            AbstractC93734aB.A0I(c0m4).removeCallbacks(this.A0A);
        }
    }
}
