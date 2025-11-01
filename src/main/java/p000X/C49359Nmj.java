package p000X;

import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Nmj */
/* loaded from: classes9.dex */
public final class C49359Nmj implements E9G {
    public final /* synthetic */ MZ2 A00;

    public C49359Nmj(MZ2 mz2) {
        this.A00 = mz2;
    }

    @Override // p000X.E9G
    public void CKG() throws JSONException {
        MZ2 mz2 = this.A00;
        if (mz2.A05 != null && mz2.A06 != null) {
            NQ6 nq6 = mz2.A03;
            nq6.A0D.A0P = true;
            NQ6.A03(nq6);
            C47978MrT c47978MrT = mz2.A05;
            String str = mz2.A06;
            JSONObject jSONObjectA01 = NQ6.A01(nq6);
            try {
                String str2 = nq6.A0L;
                if (str2 != null) {
                    jSONObjectA01.put("playerID", str2);
                }
            } catch (JSONException unused) {
            }
            C24750yX.A0G(str, 0);
            LID lid = c47978MrT.A01;
            QuicksilverWebviewService quicksilverWebviewService = lid.A0M;
            if (quicksilverWebviewService != null) {
                quicksilverWebviewService.CsM(str, jSONObjectA01);
            }
            ((C48412N3v) C273418w.A0D(lid.A0J)).A04();
        }
        mz2.A06 = null;
    }

    @Override // p000X.E9G
    public void CcL(String str, String str2) {
        NQ6 nq6 = this.A00.A03;
        nq6.A0M = str;
        nq6.A0N = str2;
    }
}
