package p000X;

import com.facebook.api.reportableentity.NegativeFeedbackActionOnReportableEntityMethod$Params;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.NoW */
/* loaded from: classes9.dex */
public final class C49450NoW implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "NegativeFeedbackActionOnReportableEntityMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        NegativeFeedbackActionOnReportableEntityMethod$Params negativeFeedbackActionOnReportableEntityMethod$Params = (NegativeFeedbackActionOnReportableEntityMethod$Params) obj;
        if (negativeFeedbackActionOnReportableEntityMethod$Params == null) {
            throw AnonymousClass001.A0P("params should not be null");
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("reportable_ent_token", negativeFeedbackActionOnReportableEntityMethod$Params.A02));
        arrayListA0t.add(new BasicNameValuePair(AbstractC165597oP.A00(28), negativeFeedbackActionOnReportableEntityMethod$Params.A01));
        arrayListA0t.add(new BasicNameValuePair("action", negativeFeedbackActionOnReportableEntityMethod$Params.A00.name()));
        arrayListA0t.add(new BasicNameValuePair("undo", String.valueOf(negativeFeedbackActionOnReportableEntityMethod$Params.A03)));
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("format", "json"), arrayListA0t);
        ECF.A1P(c864640tA0M, "negativeFeedbackActionOnReportableEntity");
        ECH.A1H(c864640tA0M, "reportable_ent_nfx_actions", arrayListA0t);
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC44814L6t.A1D(c867842a);
        return null;
    }
}
