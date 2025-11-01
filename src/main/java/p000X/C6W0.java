package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.ixt.model.MessengerIXTMessengerFRXInputType;
import com.facebook.user.model.UserKey;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.6W0 */
/* loaded from: classes4.dex */
public final class C6W0 {
    public FeedbackReportFragment A00;
    public boolean A01;
    public final Context A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;

    public C6W0(Context context) {
        C24750yX.A0G(context, 1);
        this.A02 = context;
        this.A05 = C273318u.A01(context, 66697);
        this.A03 = C273518x.A00(65727);
        this.A04 = C273518x.A00(99626);
    }

    public static final MessengerIXTMessengerFRXInputType A00(String str, String str2, String str3, String str4, long j) {
        AbstractC93764aE.A13(str, str2, str3);
        if (AbstractC155697Oq.A00 != null) {
            Locale locale = Locale.ROOT;
            String strA1B = AbstractC93734aB.A1B(locale, str2);
            C2N6.A07(strA1B, "entryPoint");
            if (AbstractC155697Oq.A01 == null) {
                AbstractC155697Oq.A01 = new C47237Mek();
            }
            String strA1B2 = AbstractC93734aB.A1B(locale, str);
            C2N6.A07(strA1B2, "location");
            if (AbstractC155697Oq.A02 == null) {
                AbstractC155697Oq.A02 = new C47237Mek();
            }
            String strA1B3 = AbstractC93734aB.A1B(locale, "open_messenger_frx");
            C2N6.A07(strA1B3, "triggerEventType");
            String strA0e = C18O.A0e();
            C2N6.A07(strA0e, "triggerSessionId");
            return new MessengerIXTMessengerFRXInputType(j, str3, strA1B, strA1B2, str4, "first_screen_messenger_frx", strA1B3, strA0e);
        }
        if (AbstractC155697Oq.A00 == null) {
            AbstractC155697Oq.A00 = new C47237Mek();
        }
        Locale locale2 = Locale.ROOT;
        String strA1B4 = AbstractC93734aB.A1B(locale2, str2);
        C2N6.A07(strA1B4, "entryPoint");
        if (AbstractC155697Oq.A01 == null && AbstractC155697Oq.A01 == null) {
            AbstractC155697Oq.A01 = new C47237Mek();
        }
        String strA1B22 = AbstractC93734aB.A1B(locale2, str);
        C2N6.A07(strA1B22, "location");
        if (AbstractC155697Oq.A02 == null && AbstractC155697Oq.A02 == null) {
            AbstractC155697Oq.A02 = new C47237Mek();
        }
        String strA1B32 = AbstractC93734aB.A1B(locale2, "open_messenger_frx");
        C2N6.A07(strA1B32, "triggerEventType");
        String strA0e2 = C18O.A0e();
        C2N6.A07(strA0e2, "triggerSessionId");
        return new MessengerIXTMessengerFRXInputType(j, str3, strA1B4, strA1B22, str4, "first_screen_messenger_frx", strA1B32, strA0e2);
    }

    private final String A01(Message message) throws JSONException {
        String string = null;
        if ((message != null ? message.A1f : null) == null) {
            return null;
        }
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(message.A1f);
            jSONObjectA15.put("selected_message_ids", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(new JSONArray());
            jSONObjectA15.put("reported_conversation", jSONArray2);
            string = jSONObjectA15.toString();
            return string;
        } catch (JSONException e) {
            C273418w.A06(this.A03).softReport("FRXFragmentLauncher", "Error in Launch FRX Flow: Reported message data JSON error.", e);
            return string;
        }
    }

    public final void A02(C0X0 c0x0, FbUserSession fbUserSession, InterfaceC36265HLr interfaceC36265HLr, InterfaceC36290HMq interfaceC36290HMq, FRXParams fRXParams) {
        C24750yX.A0G(fbUserSession, 0);
        this.A01 = true;
        if (interfaceC36265HLr == null) {
            G9W g9w = (G9W) C272118f.A01(100139);
            EnumC113335Tj enumC113335Tj = fRXParams.A00;
            C24750yX.A0C(enumC113335Tj);
            EnumC113315Th enumC113315Th = fRXParams.A09;
            C24750yX.A0C(enumC113315Th);
            if (C18N.A1X(C273418w.A09(g9w.A01), 36314876201935793L)) {
                C0M4 c0m4 = g9w.A00.A00;
                C18N.A0W(c0m4).markerStart(948451198);
                C18N.A0W(c0m4).markerAnnotate(948451198, "frx_launch_location", enumC113335Tj.serverLocation);
                C18N.A0W(c0m4).markerAnnotate(948451198, ECE.A00(67), enumC113315Th.serverEntryPoint);
            }
        }
        C35071Gk3 c35071Gk3 = new C35071Gk3(c0x0, fbUserSession, interfaceC36265HLr, interfaceC36290HMq, fRXParams, this);
        UserKey userKey = fRXParams.A08;
        if (userKey == null) {
            c35071Gk3.onResult(null);
        } else {
            ((C30299EHe) C273418w.A0D(this.A05)).A03(new C35064Gjv(new C35069Gk1(c35071Gk3), 0), userKey);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x002b, code lost:
    
        if (p000X.AbstractC158037b7.A00(r17, r18.A05, p000X.C0RG.A00, r2.serverEntryPoint) != false) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(C0X0 c0x0, FbUserSession fbUserSession, FRXParams fRXParams) {
        String str;
        String str2;
        String strValueOf;
        String strA01;
        long jA09;
        ThreadKey threadKey;
        C24750yX.A0G(fbUserSession, 0);
        ThreadKey threadKey2 = fRXParams.A04;
        if (threadKey2 != null) {
            if (!fRXParams.A0F) {
                String str3 = fRXParams.A00.serverLocation;
                EnumC113315Th enumC113315Th = fRXParams.A09;
                if (!AbstractC158037b7.A01(fbUserSession, str3, enumC113315Th.serverEntryPoint)) {
                }
            }
            long j = (threadKey2.A1L() || threadKey2.A1P() || ThreadKey.A0i(threadKey2) || ThreadKey.A0b(threadKey2)) ? threadKey2.A04 : threadKey2.A02;
            ThreadSummary threadSummary = fRXParams.A05;
            boolean zA00 = AbstractC113405Tq.A00(threadSummary);
            boolean zA1N = (threadSummary == null || (threadKey = threadSummary.A0i) == null) ? false : threadKey.A1N();
            if (!threadKey2.A15() && !zA00) {
                boolean zA1K = threadKey2.A1K();
                C48264MyG c48264MyG = (C48264MyG) AbstractC272018e.A05(131716);
                Context context = this.A02;
                String str4 = fRXParams.A00.serverLocation;
                String str5 = fRXParams.A09.serverEntryPoint;
                if (zA1K) {
                    strValueOf = fRXParams.A0D;
                    jA09 = AbstractC93734aB.A09(strValueOf);
                    strA01 = A01(fRXParams.A03);
                } else {
                    strValueOf = fRXParams.A0J ? fRXParams.A0D : String.valueOf(j);
                    C24750yX.A0F(strValueOf);
                    strA01 = A01(fRXParams.A03);
                    jA09 = 0;
                }
                c48264MyG.A00(context, A00(str4, str5, strValueOf, strA01, jA09), 948451198);
                return;
            }
            C49592Nr7 c49592Nr7 = new C49592Nr7(c0x0, this, (N64) AbstractC272018e.A05(100754));
            AbstractC272018e.A05(100149);
            EnumC113315Th enumC113315Th2 = fRXParams.A09;
            C24750yX.A0C(enumC113315Th2);
            long jA0x = threadKey2.A0x();
            Message message = fRXParams.A03;
            if (message != null) {
                str = message.A1f;
                str2 = message.A1w;
                if (str2 == null) {
                }
                GQ8.A00(fbUserSession, c49592Nr7, enumC113315Th2, str, str2, null, jA0x, zA00, zA1N);
                return;
            }
            str = null;
            str2 = fRXParams.A0J ? fRXParams.A0D : null;
            GQ8.A00(fbUserSession, c49592Nr7, enumC113315Th2, str, str2, null, jA0x, zA00, zA1N);
            return;
        }
        A02(c0x0, fbUserSession, null, null, fRXParams);
    }
}
