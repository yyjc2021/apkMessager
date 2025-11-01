package p000X;

import com.facebook.http.interfaces.RequestPriority;
import com.facebook.surveyplatform.remix.integration.SurveyResponsePostingParam;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Nov */
/* loaded from: classes9.dex */
public final class C49475Nov implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "PostSurveyResponseMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        SurveyResponsePostingParam surveyResponsePostingParam = (SurveyResponsePostingParam) obj;
        ImmutableMap immutableMap = surveyResponsePostingParam.A00;
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        Iterator itA15 = ECH.A15(immutableMap);
        while (itA15.hasNext()) {
            AbstractC93764aE.A11(c2l6A0v, itA15);
        }
        String string = c2l6A0v.toString();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("answers", surveyResponsePostingParam.A01));
        arrayListA0t.add(new BasicNameValuePair("pages", surveyResponsePostingParam.A02));
        arrayListA0t.add(new BasicNameValuePair("session_blob", surveyResponsePostingParam.A03));
        arrayListA0t.add(new BasicNameValuePair("context", string));
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("disable_event_logging", Boolean.toString(surveyResponsePostingParam.A05)), arrayListA0t);
        ECF.A1P(c864640tA0M, "postSurveyResponse");
        c864640tA0M.A0F = AbstractC10760Rg.A0Z(surveyResponsePostingParam.A04, "/responses");
        c864640tA0M.A03(RequestPriority.CAN_WAIT);
        c864640tA0M.A0J = arrayListA0t;
        return AbstractC44811L6q.A0B(c864640tA0M);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}
