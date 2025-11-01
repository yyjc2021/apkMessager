package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8KP, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8KP {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C43961wV A07;
    public final String A08;
    public final Function0 A09;
    public final MigColorScheme A0A;
    public final Function0 A0B;

    public C8KP(FbUserSession fbUserSession, MigColorScheme migColorScheme, C43961wV c43961wV, String str, Function0 function0, Function0 function02) {
        C24750yX.A0G(migColorScheme, 5);
        C24750yX.A0G(fbUserSession, 6);
        this.A08 = str;
        this.A07 = c43961wV;
        this.A09 = function0;
        this.A0B = function02;
        this.A0A = migColorScheme;
        this.A00 = fbUserSession;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 82460);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 68165);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 66071);
        this.A06 = C273318u.A00(67456);
        this.A05 = C273318u.A00(66848);
        this.A04 = C273318u.A00(67458);
    }

    public static final C22575Anu A00(final C8KP c8kp, boolean z, boolean z2) {
        FbUserSession fbUserSession = c8kp.A00;
        ImmutableList immutableList = ((C1917291p) c8kp.A04.A00.get()).A00;
        MigColorScheme migColorScheme = c8kp.A0A;
        E85 e85 = new E85() { // from class: X.8xM
            @Override // p000X.E85
            public final void C2j(String str) {
                C24750yX.A0G(str, 0);
                C8KP c8kp2 = this.A00;
                ((CWK) C273418w.A0D(c8kp2.A03)).A00(c8kp2.A08, str);
                C8KP.A01(AbstractC93744aC.A09(c8kp2.A07));
            }
        };
        E82 e82 = new E82() { // from class: X.8xN
            @Override // p000X.E82
            public final void CNp() {
                C8KP c8kp2 = this.A00;
                c8kp2.A09.invoke();
                C8KP.A01(AbstractC93744aC.A09(c8kp2.A07));
            }
        };
        C186548qD c186548qD = new C186548qD(c8kp, 11);
        c8kp.A05.A00.get();
        return new C22575Anu(fbUserSession, e82, e85, migColorScheme, immutableList, c186548qD, c8kp.A0B, z, z2);
    }

    @NeverInline
    public static final void A01(View view) {
        try {
            view.performHapticFeedback(3);
        } catch (IllegalArgumentException e) {
            C18P.A0O().softReport("EmojiReactionTrayDisplayer", "Unable to perform haptic feedback", e);
        }
    }
}
