package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.build.BuildConstants;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class D3Y {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public BTM A03;
    public ThreadKey A04;
    public InterfaceC30104E8q A05;
    public String A06;
    public String A07;
    public String A08;
    public Map A09;

    public static final void A00(BTM btm, D3Y d3y, Integer num, Integer num2, String str) {
        String string;
        String strA0y;
        String str2;
        String str3;
        String str4;
        List list;
        C31728ErT c31728ErT;
        String str5;
        ThreadKey threadKeyBIw;
        ThreadKey threadKeyBIw2;
        ThreadKey threadKeyBIw3;
        C2M9 c2m9;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_smart_compose_events");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X(C18M.A00(232), Long.valueOf(C273418w.A00(d3y.A02)));
            InterfaceC30104E8q interfaceC30104E8q = d3y.A05;
            if (interfaceC30104E8q == null || (threadKeyBIw3 = interfaceC30104E8q.BIw()) == null || (c2m9 = threadKeyBIw3.A06) == null || (string = c2m9.toString()) == null) {
                string = "";
            }
            c62112rgA0A.A7f("thread_type", string);
            c62112rgA0A.A7f(C18M.A00(70), String.valueOf(BuildConstants.A01()));
            InterfaceC30104E8q interfaceC30104E8q2 = d3y.A05;
            c62112rgA0A.A5N("is_e2ee", (interfaceC30104E8q2 == null || (threadKeyBIw2 = interfaceC30104E8q2.BIw()) == null) ? null : Boolean.valueOf(ThreadKey.A0Y(threadKeyBIw2)));
            InterfaceC30104E8q interfaceC30104E8q3 = d3y.A05;
            if (interfaceC30104E8q3 == null || (threadKeyBIw = interfaceC30104E8q3.BIw()) == null || (strA0y = threadKeyBIw.A0y()) == null) {
                strA0y = "";
            }
            c62112rgA0A.A7f("thread_id", strA0y);
            switch (num.intValue()) {
                case 0:
                    str2 = "QUERY";
                    break;
                case 1:
                    str2 = "SUGGEST";
                    break;
                case 2:
                    str2 = "MATCH";
                    break;
                default:
                    str2 = "ERROR";
                    break;
            }
            c62112rgA0A.A7f("event_type", str2);
            c62112rgA0A.A7f("model_id", d3y.A06);
            String str6 = "";
            if (btm != null && (str5 = btm.A01) != null) {
                str6 = str5;
            }
            c62112rgA0A.A7f("smart_compose_batch_id", str6);
            Double dValueOf = null;
            if (btm != null && (list = (List) btm.A00) != null && (c31728ErT = (C31728ErT) AbstractC12100Xa.A0V(list)) != null) {
                dValueOf = Double.valueOf(c31728ErT.A00);
            }
            c62112rgA0A.A5g("confidence_level", dValueOf);
            A01(d3y);
            c62112rgA0A.A7f("smart_compose_message_session_id", d3y.A08);
            if (str == null) {
                str = "";
            }
            c62112rgA0A.A7f("error_message", str);
            if (btm == null || (str3 = btm.A02) == null) {
                str3 = "";
            }
            c62112rgA0A.A7f(AbstractC76793hO.A00(4), str3);
            if (btm == null || (str4 = btm.A03) == null) {
                str4 = "";
            }
            c62112rgA0A.A7f(AbstractC56223RyW.A00(219), str4);
            c62112rgA0A.A7f("match_type", num2 != null ? 1 - num2.intValue() != 0 ? "CLICK" : "MATCH" : "");
            c62112rgA0A.Beo();
        }
    }

    public static final void A01(D3Y d3y) {
        ThreadKey threadKey = d3y.A04;
        if (threadKey != null) {
            InterfaceC30104E8q interfaceC30104E8q = d3y.A05;
            if (threadKey.equals(interfaceC30104E8q != null ? interfaceC30104E8q.BIw() : null)) {
                return;
            }
        }
        InterfaceC30104E8q interfaceC30104E8q2 = d3y.A05;
        d3y.A04 = interfaceC30104E8q2 != null ? interfaceC30104E8q2.BIw() : null;
    }
}
