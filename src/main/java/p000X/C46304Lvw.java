package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.nativetemplates.p080fb.action.zeroopenzeroratedcheckoutv2.OpenZeroRatedCheckoutActivity;
import com.facebook.quicklog.reliability.UserFlowLogger;
import java.util.ArrayList;
import org.json.JSONException;

/* renamed from: X.Lvw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46304Lvw extends AbstractC41993JtO {
    public C273418w A00;
    public L02 A01;

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00e6  */
    @Override // p000X.AbstractC41993JtO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A07(C118825ig c118825ig) throws JSONException {
        long jGenerateFlowId;
        L02 l02 = this.A01;
        String string = l02.getString(35);
        String string2 = l02.getString(36);
        int i = l02.getInt(38, 0);
        String string3 = l02.getString(41);
        ArrayList<String> arrayListA0v = AnonymousClass001.A0v(l02.AwH(45));
        String strBGC = l02.BGC(43, "{}");
        C24750yX.A0C(strBGC);
        C271818c c271818cA00 = C271818c.A00(65687);
        try {
            String string4 = C18N.A18(strBGC).getString("qpl_join_id");
            if (string4 == null || string4.length() <= 0) {
                jGenerateFlowId = 0;
            } else {
                jGenerateFlowId = ((UserFlowLogger) c271818cA00.get()).generateFlowId(725618802, 0);
                try {
                    C18O.A1I((UserFlowLogger) c271818cA00.get(), "checkout_iab", jGenerateFlowId, true);
                    ((UserFlowLogger) c271818cA00.get()).flowAnnotate(jGenerateFlowId, C18M.A00(208), string4);
                    ((UserFlowLogger) c271818cA00.get()).flowAnnotate(jGenerateFlowId, "checkout_url", string);
                    ((UserFlowLogger) c271818cA00.get()).flowAnnotate(jGenerateFlowId, AbstractC76793hO.A00(210), AbstractC76793hO.A00(231));
                    ((UserFlowLogger) c271818cA00.get()).flowAnnotate(jGenerateFlowId, AbstractC76793hO.A00(211), false);
                    ((UserFlowLogger) c271818cA00.get()).flowAnnotate(jGenerateFlowId, AbstractC76793hO.A00(209), System.currentTimeMillis());
                } catch (JSONException e) {
                    e = e;
                    C18960nH.A0H("FBZeroOpenZeroRatedCheckoutV2Action", "Failed to parse extras.", e);
                    if (string != null) {
                    }
                }
            }
        } catch (JSONException e2) {
            e = e2;
            jGenerateFlowId = 0;
        }
        if (string != null) {
            ((C42024Ju1) C273418w.A0D(this.A00)).A06();
            if (jGenerateFlowId != 0) {
                ((UserFlowLogger) c271818cA00.get()).flowEndFail(jGenerateFlowId, "checkout_url is null", null);
                return;
            }
            return;
        }
        Context context = c118825ig.A00;
        Intent intentA0E = C18N.A0E(context, OpenZeroRatedCheckoutActivity.class);
        intentA0E.putExtra("CHECKOUT_URL", string);
        intentA0E.putExtra("PROXY_HOST", string2);
        intentA0E.putExtra("PROXY_PORT", i);
        intentA0E.putExtra("SESSION_ID", string3);
        intentA0E.putStringArrayListExtra("URL_ALLOWLIST", arrayListA0v);
        intentA0E.putExtra("flow_id", jGenerateFlowId);
        intentA0E.putExtra("EXTRAS", strBGC);
        if (jGenerateFlowId != 0) {
            ((UserFlowLogger) c271818cA00.get()).flowMarkPoint(jGenerateFlowId, "intent_create_initiated");
        }
        AbstractC10200Or.A09(context, intentA0E);
    }
}
