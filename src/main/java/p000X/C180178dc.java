package p000X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.8dc */
/* loaded from: classes5.dex */
public final class C180178dc {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;

    public C180178dc(Context context) {
        C24750yX.A0G(context, 1);
        this.A02 = C273318u.A01(context, 115352);
        this.A01 = C273518x.A00(131670);
        this.A00 = C273318u.A01(context, 66203);
    }

    public void A00(Context context, ThreadKey threadKey, ThreadSummary threadSummary) {
        String strA00;
        NFC nfc;
        String strA002 = AbstractC93724aA.A00(165);
        boolean zA0U = C24750yX.A0U(context, threadKey);
        String strA003 = ECE.A00(6);
        FragmentActivity fragmentActivityA0K = AbstractC165627oS.A0K(context);
        if (fragmentActivityA0K == null || !strA003.equals(strA003)) {
            strA00 = "QUICK_PROMOTION";
            nfc = (NFC) C273418w.A0D(this.A02);
        } else {
            FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
            C121635o5 c121635o5 = (C121635o5) C273418w.A0D(this.A01);
            InterstitialTrigger interstitialTrigger = new InterstitialTrigger(543, (String) null);
            C27331Csp c27331Csp = new C27331Csp(context, fragmentActivityA0K, threadKey, threadSummary, this);
            C24750yX.A0G(fbUserSessionA08, zA0U ? 1 : 0);
            if (C121635o5.A01(context, fbUserSessionA08, c121635o5, interstitialTrigger, C23873BPa.class, c27331Csp)) {
                return;
            }
            NFC nfc2 = (NFC) C273418w.A0D(this.A02);
            strA00 = AbstractC93724aA.A00(721);
            nfc = nfc2;
        }
        nfc.A02(threadKey, threadSummary, strA002, strA003, strA00);
    }
}
