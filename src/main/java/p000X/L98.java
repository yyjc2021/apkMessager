package p000X;

import android.content.SharedPreferences;
import android.util.Log;
import com.google.firebase.iid.FirebaseInstanceId;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class L98 implements Runnable {
    public static final String __redex_internal_original_name = "zzo";
    public final /* synthetic */ L82 A00;
    public final /* synthetic */ AnonymousClass416 A01;

    public L98(L82 l82, AnonymousClass416 anonymousClass416) {
        this.A00 = l82;
        this.A01 = anonymousClass416;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            L82 l82 = this.A00;
            OSR osr = l82.A00;
            Object objA05 = this.A01.A05();
            L81 l81 = (L81) osr;
            FirebaseInstanceId firebaseInstanceId = l81.A00;
            String str = l81.A01;
            String str2 = l81.A02;
            String str3 = (String) objA05;
            C34181dW c34181dW = FirebaseInstanceId.A08;
            String strA05 = firebaseInstanceId.A04.A05();
            synchronized (c34181dW) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                    jSONObjectA15.put("token", str3);
                    jSONObjectA15.put("appVersion", strA05);
                    jSONObjectA15.put("timestamp", jCurrentTimeMillis);
                    String string = jSONObjectA15.toString();
                    if (string != null) {
                        SharedPreferences.Editor editorEdit = c34181dW.A01.edit();
                        editorEdit.putString(C34181dW.A01(str, str2), string);
                        editorEdit.commit();
                    }
                } catch (JSONException e) {
                    String strValueOf = String.valueOf(e);
                    Log.w(C18M.A00(743), C18P.A0n("Failed to encode token: ", strValueOf, AnonymousClass001.A0l(C18O.A04(strValueOf) + 24)));
                }
            }
            C64342vn c64342vn = new C64342vn(str3);
            AnonymousClass416 anonymousClass416 = new AnonymousClass416();
            anonymousClass416.A0D(c64342vn);
            Executor executor = C41O.A01;
            anonymousClass416.A03(l82, executor);
            anonymousClass416.A0B(l82, executor);
            anonymousClass416.A07(l82, executor);
        } catch (OK7 e2) {
            e = e2;
            boolean z = e.getCause() instanceof Exception;
            L82 l822 = this.A00;
            if (z) {
                e = (Exception) e.getCause();
            }
            l822.onFailure(e);
        } catch (CancellationException unused) {
            this.A00.BtE();
        } catch (Exception e3) {
            this.A00.onFailure(e3);
        }
    }
}
