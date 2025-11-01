package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.concurrent.TimeUnit;

/* renamed from: X.ECs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC30199ECs {
    public final C0K4 A00 = AnonymousClass016.A01(new C22415AlF(this, 33));

    public long A00() {
        return C18N.A0B(C1CO.A08(), 36599782856266888L);
    }

    public InterfaceC12540aG A01() {
        return C273418w.A03(((F1o) this).A02);
    }

    public InterfaceC17960lN A02() {
        return (InterfaceC17960lN) C273418w.A0D(((F1o) this).A00);
    }

    public FbSharedPreferences A03() {
        return C273418w.A0B(((F1o) this).A01);
    }

    public String A04() {
        return "app_mute";
    }

    public void A05() {
        C273418w.A0G(((F1o) this).A03);
    }

    public final void A06(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        A05();
        if (C18N.A1X(C1CO.A08(), 36318307879696090L)) {
            C62112rg c62112rgA0A = C18O.A0A(A01(), "messenger_notification_banner_events");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("surface", "inbox");
                c62112rgA0A.A7f("mute_type", A04());
                c62112rgA0A.A7f("action", "click");
                c62112rgA0A.Beo();
            }
        }
    }

    public final void A07(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        A05();
        if (C18N.A1X(C1CO.A08(), 36318307879696090L)) {
            long jA00 = A00();
            if (jA00 >= 0) {
                if (jA00 == 0 || TimeUnit.MILLISECONDS.toSeconds(A02().now() - A03().AxM((C28051Cd) this.A00.getValue(), 0L)) >= jA00) {
                    C62112rg c62112rgA0A = C18O.A0A(A01(), "messenger_notification_banner_events");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("surface", "inbox");
                        c62112rgA0A.A7f("mute_type", A04());
                        c62112rgA0A.A7f("action", "impression");
                        c62112rgA0A.Beo();
                        C48c c48cEdit = A03().edit();
                        c48cEdit.CkB((C28051Cd) this.A00.getValue(), A02().now());
                        c48cEdit.commit();
                    }
                }
            }
        }
    }
}
