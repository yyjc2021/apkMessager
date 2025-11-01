package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rtc.expression.RtcVideoExpressionInitializer;
import java.util.EnumMap;

/* loaded from: classes5.dex */
public final class AUC implements Runnable {
    public static final String __redex_internal_original_name = "RtcVideoExpressionInitializer$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C175488Hc A01;
    public final /* synthetic */ RtcVideoExpressionInitializer A02;

    public AUC(FbUserSession fbUserSession, C175488Hc c175488Hc, RtcVideoExpressionInitializer rtcVideoExpressionInitializer) {
        this.A02 = rtcVideoExpressionInitializer;
        this.A00 = fbUserSession;
        this.A01 = c175488Hc;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        this.A02.A02.get();
        if (C18N.A1X(C1CO.A0A(this.A00), 36313497516252419L)) {
            C175488Hc c175488Hc = this.A01;
            if (!C175488Hc.A00(c175488Hc).A05().isEmpty()) {
                return;
            }
            c175488Hc.A06(new C209399xV(C8I5.A02, C9Y2.A03, AbstractC165607oQ.A0y(new EnumMap(C8I3.class)), 86400, null));
        }
    }
}
