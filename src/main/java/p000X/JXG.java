package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes8.dex */
public final class JXG {
    public final C0M4 A03 = AbstractC93744aC.A0F();
    public final C0M4 A05 = C271818c.A00(81950);
    public final C0M4 A04 = AbstractC36436HSr.A0Z();
    public final C0M4 A02 = AbstractC36436HSr.A0d();
    public final C0M4 A06 = AbstractC36436HSr.A0b();
    public final C0M4 A07 = AbstractC93744aC.A0H();
    public volatile String A08 = "none";
    public AtomicBoolean A00 = AbstractC93744aC.A10();
    public AtomicLong A01 = new AtomicLong(0);

    public void A00(Context context, FbUserSession fbUserSession, String str, String str2, String str3, String str4, String str5) {
        NetworkCapabilities networkCapabilities;
        NetworkCapabilities networkCapabilities2;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(AnonymousClass000.A00(67));
            if (connectivityManager != null && (networkCapabilities2 = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) != null) {
                if (networkCapabilities2.hasTransport(1) && C18N.A1X(C1CO.A08(), 36310632789509164L)) {
                    return;
                }
            }
        } catch (Exception unused) {
        }
        if (this.A00.getAndSet(true)) {
            return;
        }
        if (C18N.A1X(C1CO.A08(), 36310632786363399L)) {
            long jA0D = C18P.A0D(this.A07);
            if (jA0D != 0 && jA0D - this.A01.get() < 120000) {
                return;
            } else {
                this.A01.set(jA0D);
            }
        }
        JY7 jy7A00 = JY7.A05.A00(str, str5, 238950006, true, true);
        jy7A00.A01(str2, str3, str4, "");
        AbstractC36437HSs.A1S(jy7A00, C18M.A00(1929));
        boolean z = false;
        try {
            ConnectivityManager connectivityManager2 = (ConnectivityManager) context.getSystemService(AnonymousClass000.A00(67));
            if (connectivityManager2 != null && (networkCapabilities = connectivityManager2.getNetworkCapabilities(connectivityManager2.getActiveNetwork())) != null) {
                if (networkCapabilities.hasTransport(1)) {
                    z = true;
                }
            }
        } catch (Exception unused2) {
        }
        jy7A00.A00("client_is_wifi", z ? "true" : "false");
        C57422hk c57422hk = (C57422hk) AbstractC272018e.A07(FbInjector.A00(), 16826);
        jy7A00.A00(TraceFieldType.NetworkType, c57422hk.A02());
        jy7A00.A00("network_key", c57422hk.A00().toString());
        jy7A00.A00("is_zr_on_wifi", C18N.A1X(C1CO.A08(), 36310632785576958L) ? C18N.A1X(C1CO.A08(), 36314240545530032L) : C18N.A1W(C18N.A0Q(this.A03), C18N.A0T(C18O.A0N().A02)) ? "true" : "false");
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, str);
        AbstractC36437HSs.A1P(graphQlQueryParamSetA0U, (C84883x4) this.A05.get());
        graphQlQueryParamSetA0U.A05(AnonymousClass000.A00(46), Integer.valueOf(jy7A00.A00));
        graphQlQueryParamSetA0U.A06(C18M.A00(208), jy7A00.A04);
        C84783ws c84783ws = new C84783ws(I7O.class, null, "FetchOlympusFbTransitionNuxQuery", null, "fbandroid", null, -1427263140, 0, 3191516647L, 3191516647L, false, true);
        AbstractC22364AkP.A0y(graphQlQueryParamSetA0U, c84783ws);
        C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
        C1OB c1ob = (C1OB) C1C7.A04(fbUserSession, 16586);
        AbstractC93734aB.A1N(c84793wtA07, 453586272481763L);
        C1E6.A0E(new KJW(context, fbUserSession, this, jy7A00, str, 4), c1ob.A06(c84793wtA07), (Executor) C272118f.A01(16436));
    }
}
