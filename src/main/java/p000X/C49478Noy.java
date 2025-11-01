package p000X;

import com.facebook.abtest.p003qe.protocol.sync.QuickExperimentLoggingParams;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.http.interfaces.RequestPriority;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Noy */
/* loaded from: classes9.dex */
public final class C49478Noy implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "QuickExperimentLoggingMethod";
    public final MaI A00 = (MaI) AbstractC272018e.A05(131843);

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        QuickExperimentLoggingParams quickExperimentLoggingParams = (QuickExperimentLoggingParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("testexpt:qe:%s", quickExperimentLoggingParams.A02);
        String strA00 = AnonymousClass000.A00(229);
        if (strLocaleSafe != null) {
            arrayListA0t.add(new BasicNameValuePair(strA00, strLocaleSafe));
        }
        String str = quickExperimentLoggingParams.A04;
        if (str != null) {
            arrayListA0t.add(new BasicNameValuePair("hash", str));
        }
        String str2 = quickExperimentLoggingParams.A01;
        if (str2 != null) {
            arrayListA0t.add(new BasicNameValuePair("log_event", str2));
        }
        String str3 = quickExperimentLoggingParams.A00;
        if (str3 != null) {
            arrayListA0t.add(new BasicNameValuePair("log_event_name", str3));
        }
        String str4 = quickExperimentLoggingParams.A03;
        if (str4 != null) {
            arrayListA0t.add(new BasicNameValuePair("log_data", str4));
        }
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        c864640tA0G.A0D = "log_to_qe";
        c864640tA0G.A0F = "/me/test_experiments";
        c864640tA0G.A0E = "POST";
        c864640tA0G.A0J = arrayListA0t;
        c864640tA0G.A03(RequestPriority.CAN_WAIT);
        return AbstractC44811L6q.A0B(c864640tA0G);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}
