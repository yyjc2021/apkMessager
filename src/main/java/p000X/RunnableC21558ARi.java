package p000X;

import android.net.Uri;
import com.facebook.messaging.communitymessaging.plugins.adminactions.admodremovemessagecta.AdmodRemoveMessageCtaImplementation;

/* renamed from: X.ARi, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21558ARi implements Runnable {
    public static final String __redex_internal_original_name = "AdmodRemoveMessageCtaImplementation$getAdminMessageWithLinkViewModel$1$1";
    public final /* synthetic */ AdmodRemoveMessageCtaImplementation A00;
    public final /* synthetic */ C8Y9 A01;

    public RunnableC21558ARi(AdmodRemoveMessageCtaImplementation admodRemoveMessageCtaImplementation, C8Y9 c8y9) {
        this.A01 = c8y9;
        this.A00 = admodRemoveMessageCtaImplementation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strA0A = this.A01.A0A("action_url");
        Uri uriA04 = null;
        if (strA0A != null) {
            try {
                uriA04 = C0C4.A04(strA0A);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        this.A00.A00(uriA04);
    }
}
