package p000X;

import android.content.Context;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.6Zh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C136026Zh {
    public ThreadSummary A00;
    public C154917Le A01;
    public MigColorScheme A02;
    public boolean A03;
    public final FbUserSession A04;
    public final C135956Za A07;
    public final FrameLayout A08;
    public final C41681s6 A09;
    public final C273418w A05 = C273318u.A00(147864);
    public final C4KZ A06 = new C187818sd(this, 2);
    public final E8H A0A = new C187828se(this, 2);

    public C136026Zh(Context context, FrameLayout frameLayout, FbUserSession fbUserSession, C135956Za c135956Za) {
        this.A04 = fbUserSession;
        this.A08 = frameLayout;
        this.A07 = c135956Za;
        this.A09 = new C41681s6(context);
    }

    public static final void A00(C136026Zh c136026Zh) {
        C154917Le c154917Le;
        LithoView lithoView;
        if (c136026Zh.A00 != null) {
            Context context = c136026Zh.A09.A0C;
            MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(context, 66203);
            MigColorScheme migColorScheme = c136026Zh.A02;
            if (migColorScheme != null) {
                migColorSchemeA0Z = migColorScheme;
            }
            ThreadSummary threadSummary = c136026Zh.A00;
            if (threadSummary != null) {
                A4Y a4y = (A4Y) AbstractC29061Hl.A06(c136026Zh.A04, 69165);
                E8H e8h = c136026Zh.A0A;
                C24750yX.A0J(e8h, migColorSchemeA0Z);
                if (ThreadKey.A0k(threadSummary.A0i)) {
                    int iB7S = migColorSchemeA0Z.B7S();
                    String string = context.getString(2132034702);
                    String string2 = context.getString(2132034702);
                    C24750yX.A0G(string2, 0);
                    FbUserSession fbUserSession = a4y.A01;
                    int iA00 = A4Y.A00(threadSummary, a4y, migColorSchemeA0Z);
                    C29Y c29y = C29X.A02;
                    C9OR c9or = new C9OR(fbUserSession, C61692qy.A01(null, C0RG.A01, "android.widget.Button", 0), e8h, migColorSchemeA0Z, null, null, string2, string, null, iA00, iB7S, false, false);
                    if (c136026Zh.A01 == null) {
                        C154917Le c154917Le2 = new C154917Le(context);
                        c136026Zh.A01 = c154917Le2;
                        c136026Zh.A08.addView(c154917Le2, A4Y.A09.A00(context));
                    }
                    C154917Le c154917Le3 = c136026Zh.A01;
                    if (c154917Le3 != null && (lithoView = c154917Le3.A00) != null) {
                        lithoView.A10(c9or);
                    }
                    C154917Le c154917Le4 = c136026Zh.A01;
                    if (c154917Le4 != null) {
                        c154917Le4.setVisibility(0);
                    }
                    if (!c136026Zh.A03 && (c154917Le = c136026Zh.A01) != null) {
                        AbstractC41102JcB.A00(context, c154917Le, -50);
                    }
                    c136026Zh.A03 = true;
                }
            }
        }
    }
}
