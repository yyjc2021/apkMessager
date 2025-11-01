package p000X;

import com.facebook.http.interfaces.RequestPriority;
import com.facebook.surveyplatform.remix.integration.SurveyEventLoggingParam;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes9.dex */
public final class NpA implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "PostSurveyEventMethod";
    public final C0M4 A00 = AbstractC93744aC.A0H();

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        SurveyEventLoggingParam surveyEventLoggingParam = (SurveyEventLoggingParam) obj;
        ImmutableMap immutableMap = surveyEventLoggingParam.A00;
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        Iterator itA15 = ECH.A15(immutableMap);
        while (itA15.hasNext()) {
            AbstractC93764aE.A11(c2l6A0v, itA15);
        }
        String string = c2l6A0v.toString();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("session_blob", surveyEventLoggingParam.A04));
        arrayListA0t.add(new BasicNameValuePair("core_event", surveyEventLoggingParam.A01));
        arrayListA0t.add(new BasicNameValuePair("impression_event", surveyEventLoggingParam.A06));
        arrayListA0t.add(new BasicNameValuePair("survey_rendering_engine", surveyEventLoggingParam.A03));
        arrayListA0t.add(new BasicNameValuePair("ux_phase", surveyEventLoggingParam.A02));
        arrayListA0t.add(new BasicNameValuePair("ux_mode", surveyEventLoggingParam.A07));
        arrayListA0t.add(new BasicNameValuePair("device_time", String.valueOf(C18P.A0D(this.A00))));
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("context", string), arrayListA0t);
        ECF.A1P(c864640tA0M, "postSurveyEvent");
        c864640tA0M.A0F = AbstractC10760Rg.A0Z(surveyEventLoggingParam.A05, "/impressions");
        c864640tA0M.A06 = C0RG.A01;
        c864640tA0M.A0J = arrayListA0t;
        c864640tA0M.A03(RequestPriority.CAN_WAIT);
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}
