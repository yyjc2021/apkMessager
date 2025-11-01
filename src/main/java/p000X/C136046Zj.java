package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;

/* renamed from: X.6Zj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C136046Zj {
    public int A00;
    public ThreadSummary A01;
    public C154917Le A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final FbUserSession A06;
    public final InterfaceC165367nq A08;
    public final C135976Zc A0A;
    public final FrameLayout A0B;
    public final C41681s6 A0C;
    public final C273418w A07 = C273318u.A00(147864);
    public final C4KZ A09 = new C187818sd(this, 4);
    public final E8H A0D = new C187828se(this, 5);

    public C136046Zj(Context context, FrameLayout frameLayout, FbUserSession fbUserSession, InterfaceC165367nq interfaceC165367nq, C135976Zc c135976Zc) {
        this.A06 = fbUserSession;
        this.A0B = frameLayout;
        this.A08 = interfaceC165367nq;
        this.A0A = c135976Zc;
        this.A0C = new C41681s6(context);
    }

    public static final void A00(C136046Zj c136046Zj) {
        String strA01;
        String string;
        String strA0l;
        if (c136046Zj.A01 == null) {
            return;
        }
        Context context = c136046Zj.A0C.A0C;
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(context, 66203);
        A4Y a4y = (A4Y) AbstractC29061Hl.A06(c136046Zj.A06, 69165);
        ThreadSummary threadSummary = c136046Zj.A01;
        if (threadSummary == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        E8H e8h = c136046Zj.A0D;
        C24750yX.A0J(e8h, migColorSchemeA0Z);
        UserKey userKey = null;
        C4GG c4ggA0e = C18N.A0e(threadSummary.A1B);
        while (true) {
            if (!c4ggA0e.hasNext()) {
                strA01 = "";
                break;
            }
            ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(c4ggA0e);
            String strA15 = AbstractC93734aB.A15(threadSummary.A0i);
            ParticipantInfo participantInfo = threadParticipantA0j.A05;
            UserKey userKey2 = participantInfo.A0G;
            if (C24750yX.areEqual(strA15, userKey2.f3830id)) {
                userKey = userKey2;
                strA01 = A4Y.A01(participantInfo, a4y);
                break;
            }
        }
        int iB7S = migColorSchemeA0Z.B7S();
        int i = 2132034912;
        boolean zA0q = ThreadKey.A0q(threadSummary.A0i);
        Resources resourcesA06 = AbstractC93744aC.A06(a4y.A05);
        if (zA0q) {
            string = resourcesA06.getString(2132032892);
            strA0l = AbstractC93744aC.A0l(AbstractC93744aC.A06(a4y.A05), strA01, 2132034906);
            C24750yX.A0G(strA0l, 0);
            i = 2132034913;
        } else {
            string = resourcesA06.getString(2132032894);
            strA0l = AbstractC93744aC.A0l(AbstractC93744aC.A06(a4y.A05), strA01, 2132034914);
            C24750yX.A0G(strA0l, 0);
        }
        FbUserSession fbUserSession = a4y.A01;
        int iA00 = A4Y.A00(threadSummary, a4y, migColorSchemeA0Z);
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(null, new C61692qy(C0RG.A01, "android.widget.Button", 0));
        String string2 = AbstractC93744aC.A06(a4y.A05).getString(i);
        if (string2 != null) {
            c29x = C61692qy.A01(c29x, C0RG.A0C, string2, 0);
        }
        C9OR c9or = new C9OR(fbUserSession, c29x, e8h, migColorSchemeA0Z, userKey, null, strA0l, string, null, iA00, iB7S, false, false);
        if (c136046Zj.A02 == null) {
            C154917Le c154917Le = new C154917Le(context);
            c136046Zj.A02 = c154917Le;
            AbstractC93764aE.A0m(context, c154917Le, c136046Zj.A0B);
        }
        C154917Le c154917Le2 = c136046Zj.A02;
        if (c154917Le2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        LithoView lithoView = c154917Le2.A00;
        if (lithoView != null) {
            lithoView.A10(c9or);
        }
        C154917Le c154917Le3 = c136046Zj.A02;
        if (c154917Le3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c154917Le3.setVisibility(0);
        if (!c136046Zj.A05) {
            C154917Le c154917Le4 = c136046Zj.A02;
            if (c154917Le4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            AbstractC41102JcB.A00(context, c154917Le4, 50);
        }
        c136046Zj.A05 = true;
    }

    public static final void A01(C136046Zj c136046Zj) {
        C154917Le c154917Le;
        if (c136046Zj.A00 == 0 && c136046Zj.A03) {
            if (c136046Zj.A04 || c136046Zj.A05) {
                return;
            }
            A00(c136046Zj);
            return;
        }
        if (c136046Zj.A05 && (c154917Le = c136046Zj.A02) != null) {
            AbstractC41102JcB.A01(c154917Le);
        }
        c136046Zj.A05 = false;
    }
}
