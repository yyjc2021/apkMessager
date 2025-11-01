package p000X;

import com.facebook.http.interfaces.RequestPriority;
import com.facebook.structuredsurvey.api.PostSurveyImpressionsParams;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Nou */
/* loaded from: classes9.dex */
public final class C49474Nou implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "PostSurveyImpressionsMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        PostSurveyImpressionsParams postSurveyImpressionsParams = (PostSurveyImpressionsParams) obj;
        ImmutableMap immutableMap = postSurveyImpressionsParams.A00;
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        Iterator itA15 = ECH.A15(immutableMap);
        while (itA15.hasNext()) {
            AbstractC93764aE.A11(c2l6A0v, itA15);
        }
        String string = c2l6A0v.toString();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("session_blob", postSurveyImpressionsParams.A04));
        arrayListA0t.add(new BasicNameValuePair("impression_event", postSurveyImpressionsParams.A01));
        arrayListA0t.add(new BasicNameValuePair("survey_rendering_engine", postSurveyImpressionsParams.A03));
        arrayListA0t.add(new BasicNameValuePair("ux_phase", postSurveyImpressionsParams.A02));
        arrayListA0t.add(new BasicNameValuePair("ux_mode", postSurveyImpressionsParams.A06));
        arrayListA0t.add(new BasicNameValuePair("device_time", String.valueOf(System.currentTimeMillis())));
        arrayListA0t.add(new BasicNameValuePair("context", string));
        return new C864740u(RequestPriority.CAN_WAIT, C0RG.A01, "postResponse", "POST", AbstractC10760Rg.A0Z(postSurveyImpressionsParams.A05, "/impressions"), arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}
