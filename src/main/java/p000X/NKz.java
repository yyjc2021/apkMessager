package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;

/* loaded from: classes9.dex */
public final class NKz {
    public static final /* synthetic */ void A00(Context context, FbUserSession fbUserSession, OTA ota, NKz nKz, QuickPerformanceLogger quickPerformanceLogger, String str, String str2, String str3, HttpResponse httpResponse, int i) {
        String strValueOf;
        String str4;
        int statusCode = httpResponse.getStatusLine().getStatusCode();
        if (200 > statusCode || statusCode >= 300) {
            strValueOf = String.valueOf(httpResponse.getStatusLine().getStatusCode());
            str4 = "http_response_error";
        } else {
            HttpEntity entity = httpResponse.getEntity();
            if (entity != null && entity.getContentLength() != 0) {
                quickPerformanceLogger.markerPoint(646459455, i, "http_response_success");
                quickPerformanceLogger.markerEnd(646459455, i, (short) 2);
                new LWV(context, fbUserSession, ota, nKz, quickPerformanceLogger, str, str2, str3, entity, i).A01(new Void[0]);
                return;
            }
            str4 = "http_response_error";
            strValueOf = "empty_http_response";
        }
        quickPerformanceLogger.markerAnnotate(646459455, i, str4, strValueOf);
        quickPerformanceLogger.markerPoint(646459455, i, str4);
        quickPerformanceLogger.markerEnd(646459455, i, (short) 3);
        ota.ASY(str2, false);
    }

    public static final /* synthetic */ void A01(Context context, OTA ota, QuickPerformanceLogger quickPerformanceLogger, String str, String str2, String str3, HttpEntity httpEntity, int i) throws IOException {
        String str4;
        try {
            quickPerformanceLogger.markerStart(646461712, i);
            quickPerformanceLogger.markerAnnotate(646461712, i, "script_name", str2);
            quickPerformanceLogger.markerAnnotate(646461712, i, "file_name", str);
            BufferedInputStream bufferedInputStream = new BufferedInputStream(httpEntity.getContent());
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(context.openFileOutput(str, 0));
                try {
                    AbstractC267816n.A00(bufferedInputStream, bufferedOutputStream);
                    bufferedOutputStream.close();
                    bufferedInputStream.close();
                    C28051Cd c28051CdA05 = AbstractC47556MkM.A01.A05(C18O.A0K(AbstractC47482Mir.A00, "iabjs_ota/"), str2, true);
                    C48c c48cEdit = AbstractC47556MkM.A00.edit();
                    c48cEdit.CkF(c28051CdA05, str3);
                    c48cEdit.commitImmediately();
                    LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC22356AkH.A1b("autofill_test_android", C50335OMx.A00, C18N.A17("autofill_contact_enhanced", C50334OMw.A00)));
                    linkedHashMapA07.put("ai_agent_web_chat_suppression_ota", OMt.A00);
                    linkedHashMapA07.put("ai_agent_web_context_ota", C50332OMu.A00);
                    linkedHashMapA07.put("browser_declutter", C50333OMv.A00);
                    Function0 function0 = (Function0) linkedHashMapA07.get(str2);
                    if (function0 != null) {
                        function0.invoke();
                    }
                    quickPerformanceLogger.markerEnd(646461712, i, (short) 2);
                    ota.ASY(str2, true);
                } finally {
                }
            } finally {
            }
        } catch (FileNotFoundException e) {
            e = e;
            str4 = "file_not_found error";
            quickPerformanceLogger.markerAnnotate(646461712, i, str4, e.getMessage());
            quickPerformanceLogger.markerPoint(646461712, i, str4);
            quickPerformanceLogger.markerEnd(646461712, i, (short) 3);
            ota.ASY(str2, false);
        } catch (IOException e2) {
            e = e2;
            str4 = "io_error";
            quickPerformanceLogger.markerAnnotate(646461712, i, str4, e.getMessage());
            quickPerformanceLogger.markerPoint(646461712, i, str4);
            quickPerformanceLogger.markerEnd(646461712, i, (short) 3);
            ota.ASY(str2, false);
        }
    }

    public void A02(Context context, OTA ota, String str, String str2, String str3, String str4) {
        C24750yX.A0G(ota, 5);
        if (str == null || str2 == null || str3 == null || str4 == null) {
            return;
        }
        C29051Hk c29051Hk = AbstractC47556MkM.A01;
        QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
        int iA00 = ECG.A00();
        quickPerformanceLoggerA0m.markerStart(646459455, iA00);
        quickPerformanceLoggerA0m.markerAnnotate(646459455, iA00, "script_name", str3);
        quickPerformanceLoggerA0m.markerAnnotate(646459455, iA00, "script_url", str);
        quickPerformanceLoggerA0m.markerAnnotate(646459455, iA00, "script_version", str4);
        C60192oE c60192oE = (C60192oE) C272118f.A01(16900);
        Executor executorA18 = ECI.A18();
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        OJm oJm = OJm.A00;
        AbstractC93754aD.A1L(fbUserSessionA08, oJm);
        C2q2 c2q2A00 = AbstractC85523yc.A00(str2, oJm, new HttpGet(str));
        c2q2A00.A07 = RequestPriority.INTERACTIVE;
        c2q2A00.A04 = ((MobileConfigUnsafeContext) C1CO.A08()).AxJ(36605666961727207L, 10000L);
        ListenableFuture listenableFuture = c60192oE.A00(c2q2A00.A00()).A02;
        C24750yX.A0C(listenableFuture);
        C1E6.A0E(new O51(context, fbUserSessionA08, ota, this, quickPerformanceLoggerA0m, str2, str3, str4, iA00), listenableFuture, executorA18);
    }
}
