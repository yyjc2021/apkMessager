package p000X;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;

/* renamed from: X.2eh */
/* loaded from: classes2.dex */
public final class C55942eh {
    public C3An A00;
    public String A01;
    public final C273418w A03 = C273518x.A00(65727);
    public final Handler A02 = new Handler(Looper.getMainLooper());
    public final Runnable A04 = new Runnable() { // from class: X.2ei
        public static final String __redex_internal_original_name = "NavigationDedupModule$cleanEventAfterTimeoutRunnable$1";

        public RunnableC55952ei() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C55942eh c55942eh = this.A00;
            if (c55942eh.A00 != null) {
                c55942eh.A00 = null;
            }
        }
    };

    public static final String A00(C55942eh c55942eh, String str) {
        String strA00;
        Uri uriA02 = C0C4.A02(new C83953vD(C273418w.A06(c55942eh.A03), AnonymousClass000.A00(187)), str);
        if (uriA02 == null) {
            return null;
        }
        String scheme = uriA02.getScheme();
        if (scheme != null && scheme.equals("fbrpc")) {
            strA00 = AbstractC76793hO.A00(227);
        } else {
            if (!C24750yX.A0W("https://l.", 1, str)) {
                return str;
            }
            strA00 = "u";
        }
        return uriA02.getQueryParameter(strA00);
    }
}
