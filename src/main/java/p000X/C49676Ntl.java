package p000X;

import android.content.Intent;
import com.facebook.payments.auth.dynamicdescriptor.DDExternalIntentActivity;

/* renamed from: X.Ntl */
/* loaded from: classes9.dex */
public final class C49676Ntl implements InterfaceC50511OWd {
    public final /* synthetic */ C34820Gfu A00;
    public final /* synthetic */ DDExternalIntentActivity A01;

    public C49676Ntl(C34820Gfu c34820Gfu, DDExternalIntentActivity dDExternalIntentActivity) {
        this.A01 = dDExternalIntentActivity;
        this.A00 = c34820Gfu;
    }

    @Override // p000X.InterfaceC50511OWd
    public void CPy(LlZ llZ, Integer num) {
        this.A00.DDQ();
        if (llZ != null && num == C0RG.A01) {
            String strA0w = llZ.A0w();
            if ("IN_PROGRESS".equals(strA0w) || "REQUIRED".equals(strA0w) || "RETRIES_EXCEEDED".equals(strA0w)) {
                DDExternalIntentActivity dDExternalIntentActivity = this.A01;
                C47940Mqr c47940Mqr = (C47940Mqr) AbstractC44810L6p.A0d(dDExternalIntentActivity.A02);
                AnonymousClass066.A00(dDExternalIntentActivity.A00);
                Intent intentA00 = C47940Mqr.A00(dDExternalIntentActivity, c47940Mqr, strA0w, dDExternalIntentActivity.A04);
                if (intentA00 != null) {
                    AbstractC10200Or.A09(dDExternalIntentActivity, intentA00);
                }
            }
        }
        this.A01.finish();
    }

    @Override // p000X.InterfaceC50511OWd
    public void CPz(LlZ llZ) {
        this.A00.DDQ();
        if (llZ != null) {
            String strA0w = llZ.A0w();
            if ("IN_PROGRESS".equals(strA0w) || "REQUIRED".equals(strA0w) || "RETRIES_EXCEEDED".equals(strA0w)) {
                DDExternalIntentActivity dDExternalIntentActivity = this.A01;
                C47940Mqr c47940Mqr = (C47940Mqr) AbstractC44810L6p.A0d(dDExternalIntentActivity.A02);
                AnonymousClass066.A00(dDExternalIntentActivity.A00);
                Intent intentA00 = C47940Mqr.A00(dDExternalIntentActivity, c47940Mqr, strA0w, dDExternalIntentActivity.A04);
                if (intentA00 != null) {
                    AbstractC10200Or.A09(dDExternalIntentActivity, intentA00);
                }
            }
        }
        this.A01.finish();
    }
}
