package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.liteclient.report.BrowserRapidReportingHostActivity;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.privacy.zone.api.ZonedValue;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.OFg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50172OFg implements Runnable {
    public static final String __redex_internal_original_name = "BrowserReportingOrchestrator$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C48641NDw A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public RunnableC50172OFg(FbUserSession fbUserSession, C48641NDw c48641NDw, String str, String str2, String str3, String str4) {
        this.A01 = c48641NDw;
        this.A00 = fbUserSession;
        this.A04 = str;
        this.A02 = str2;
        this.A03 = str3;
        this.A05 = str4;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0135 A[PHI: r1
      0x0135: PHI (r1v13 java.lang.String) = (r1v12 java.lang.String), (r1v18 java.lang.String) binds: [B:48:0x0120, B:52:0x0132] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws JSONException {
        C58462jc c58462jc;
        C58462jc c58462jcA0K;
        C38022I4p c38022I4p;
        Object objInvoke;
        String strA0c;
        Object objDHK;
        C48641NDw c48641NDw = this.A01;
        FbUserSession fbUserSession = this.A00;
        String str = this.A05;
        C48181MvR c48181MvR = c48641NDw.A01;
        String str2 = c48181MvR.A01;
        C48012Ms4 c48012Ms4 = (C48012Ms4) c48181MvR.A03.get(str2);
        if (c48012Ms4 != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C4GG it = C18N.A0d(c48012Ms4.A02).iterator();
            boolean z = false;
            while (it.hasNext()) {
                MQ9 mq9 = (MQ9) it.next();
                if (mq9.A01) {
                    z = true;
                } else {
                    C58472je c58472jeA0H = AbstractC22352AkD.A0H(89);
                    ZonedValue zonedValue = mq9.A00;
                    Integer num = C0RG.A07;
                    boolean zA1X = C18N.A1X(C1CO.A08(), 36310576949559804L);
                    C24750yX.A0I(zonedValue, num);
                    if (zA1X) {
                        OY9 oy9 = AbstractC130926Dw.A00;
                        if (oy9 == null) {
                            oy9 = C130936Dx.A00;
                        }
                        objDHK = oy9.DHK(zonedValue, num);
                    } else {
                        objDHK = zonedValue.A01;
                    }
                    String str3 = (String) objDHK;
                    c58472jeA0H.A0A("url", str3);
                    if (z) {
                        c58472jeA0H.A0A("redirection_reason", "CLICK");
                        z = false;
                    } else {
                        c58472jeA0H.A0A("redirection_reason", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
                    }
                    Uri uriA0D = AbstractC44812L6r.A0D(str3);
                    if (uriA0D != null && uriA0D.getHost() != null) {
                        try {
                            String hostAddress = InetAddress.getByName(uriA0D.getHost()).getHostAddress();
                            if (hostAddress != null) {
                                c58472jeA0H.A0A(C18M.A00(204), hostAddress);
                            }
                        } catch (UnknownHostException unused) {
                        }
                    }
                    arrayListA0t.add(c58472jeA0H);
                }
            }
            EZI ezi = new EZI(13);
            try {
                strA0c = AnonymousClass001.A0c(str2, c48181MvR.A05);
            } catch (JSONException unused2) {
            }
            if (strA0c != null) {
                String string = C18N.A18(new JSONArray(strA0c).getString(0)).getString(ECE.A00(92));
                if (string == null) {
                    string = str;
                    if (str != null) {
                    }
                }
                ezi.A0A("content_id", string);
                if (str != null) {
                    ezi.A0A("thread_id", str);
                }
            }
            String strA0c2 = AnonymousClass001.A0c(str2, c48181MvR.A05);
            if (strA0c2 != null) {
                ezi.A0A("tracking_codes", strA0c2);
                C48149Mui c48149Mui = (C48149Mui) c48641NDw.A06.get();
                C0M4 c0m4 = c48149Mui.A01.A00;
                if (C18N.A1X((InterfaceC90164Io) c0m4.get(), 36325798302604044L) || C18N.A1X((InterfaceC90164Io) c0m4.get(), 36325798302735117L)) {
                    C48355Mzt c48355Mzt = c48149Mui.A04;
                    String strOptString = (String) c48355Mzt.A00(strA0c2);
                    if (strOptString != null) {
                        C29103DnC c29103DnC = new C29103DnC(strOptString, 3);
                        synchronized (c48355Mzt.A02) {
                            OL4 ol4 = c48355Mzt.A01;
                            objInvoke = ol4.get(strA0c2);
                            if (objInvoke == null) {
                                objInvoke = c29103DnC.invoke();
                                ol4.put(strA0c2, objInvoke);
                            }
                        }
                        if (objInvoke != null) {
                            c48149Mui.A02.A00(objInvoke);
                        }
                    } else if (strA0c2.length() != 0) {
                        try {
                            strOptString = C18N.A18(strA0c2).optString("ei");
                            if (strOptString == null) {
                            }
                        } catch (JSONException unused3) {
                        }
                    }
                }
            }
            ezi.A0A(Property.SYMBOL_Z_ORDER_SOURCE, "MSGR");
            ezi.A0B("redirect_chain", arrayListA0t);
            C45408LdR c45408LdR = new C45408LdR();
            c45408LdR.A02(ezi, "input");
            c45408LdR.A02(((C84883x4) c48641NDw.A05.get()).A00(), "nt_context");
            C99824lL c99824lL = new C99824lL(c45408LdR);
            Context context = c48641NDw.A00;
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            AbstractC93734aB.A1N(c99824lL, 718770159051174L);
            try {
                Object obj = ((AbstractC1519679d) ((GraphQLResult) c1obA02.A04(c99824lL).get())).A03;
                if (obj != null && (c58462jcA0K = C18N.A0K((c58462jc = (C58462jc) obj), 782239731, -1765610735)) != null && (c38022I4p = (C38022I4p) c58462jcA0K.A0L(947624312, C38022I4p.class, 2015130118)) != null) {
                    String strA0t = c58462jc.A0t(1338727505);
                    if (strA0t != null) {
                        String strA0m = c58462jcA0K.A0m();
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putBoolean("EXTRA_REPORT_SUCCEED", true);
                        N4N.A00(context, bundleA0G, "ACTION_REPORT_RESULT", false);
                        Intent intentA0E = C18N.A0E(context, BrowserRapidReportingHostActivity.class);
                        NQ3.A06(intentA0E, c38022I4p, AbstractC36434HSp.A00(393));
                        intentA0E.putExtra("report_id", strA0t);
                        intentA0E.putExtra(AbstractC36434HSp.A00(332), strA0m);
                        intentA0E.putExtra("screenshot_uri", this.A04);
                        intentA0E.putExtra("html_source_uri", this.A02);
                        intentA0E.putExtra("image_urls", this.A03);
                        intentA0E.addFlags(268435456);
                        intentA0E.addFlags(65536);
                        AbstractC10200Or.A09(context, intentA0E);
                        return;
                    }
                }
            } catch (Exception e) {
                C18960nH.A0J("BrowserReportingOrchestrator", "Unable to create report", e);
            }
            Bundle bundleA0G2 = C18N.A0G();
            bundleA0G2.putBoolean("EXTRA_REPORT_SUCCEED", false);
            N4N.A00(context, bundleA0G2, "ACTION_REPORT_RESULT", false);
        }
    }
}
