package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import org.apache.http.HttpResponse;

/* loaded from: classes9.dex */
public final class O51 implements C4LW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ OTA A03;
    public final /* synthetic */ NKz A04;
    public final /* synthetic */ QuickPerformanceLogger A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;

    public O51(Context context, FbUserSession fbUserSession, OTA ota, NKz nKz, QuickPerformanceLogger quickPerformanceLogger, String str, String str2, String str3, int i) {
        this.A04 = nKz;
        this.A02 = fbUserSession;
        this.A01 = context;
        this.A06 = str;
        this.A07 = str2;
        this.A08 = str3;
        this.A05 = quickPerformanceLogger;
        this.A00 = i;
        this.A03 = ota;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        QuickPerformanceLogger quickPerformanceLogger = this.A05;
        int i = this.A00;
        quickPerformanceLogger.markerAnnotate(646459455, i, "execute_http_request_error", th.getMessage());
        quickPerformanceLogger.markerPoint(646459455, i, "execute_http_request_error");
        quickPerformanceLogger.markerEnd(646459455, i, (short) 3);
        this.A03.ASY(this.A07, false);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HttpResponse httpResponse = (HttpResponse) obj;
        C24750yX.A0G(httpResponse, 0);
        NKz nKz = this.A04;
        FbUserSession fbUserSession = this.A02;
        Context context = this.A01;
        String str = this.A06;
        String str2 = this.A07;
        String str3 = this.A08;
        NKz.A00(context, fbUserSession, this.A03, nKz, this.A05, str, str2, str3, httpResponse, this.A00);
    }
}
