package p000X;

import android.content.Context;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* loaded from: classes9.dex */
public final class MZ2 {
    public Context A00;
    public C0M4 A01;
    public NH0 A02;
    public NQ6 A03;
    public LJR A04;
    public C47978MrT A05;
    public String A06;

    public void A00(String str) {
        String str2;
        C47978MrT c47978MrT = this.A05;
        if (c47978MrT != null && (str2 = this.A06) != null) {
            LID lid = c47978MrT.A01;
            QuicksilverWebviewService quicksilverWebviewService = lid.A0M;
            if (quicksilverWebviewService != null) {
                quicksilverWebviewService.Cmi(str2, str, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
            }
            ((C48412N3v) C273418w.A0D(lid.A0J)).A04();
        }
        this.A06 = null;
    }

    public boolean A01() {
        AbstractC93744aC.A17(this.A00);
        if (this.A02.A0P) {
            return false;
        }
        this.A01.get();
        AbstractC93764aE.A0h();
        if (C18N.A1X(C1CO.A08(), 36311964217512093L)) {
            return true;
        }
        AbstractC93764aE.A0h();
        return C18N.A1X(C1CO.A08(), 36311964217643167L);
    }
}
