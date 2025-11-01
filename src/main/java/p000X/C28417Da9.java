package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.xapp.messaging.message.threadheader.event.OnThreadHeaderDescriptionFullImpressionEvent;

/* renamed from: X.Da9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28417Da9 implements InterfaceC30531Og {
    public Context A00;
    public C2ON A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public ThreadKey A07;

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.message.threadheader.event.OnThreadHeaderDescriptionFullImpressionEvent")) {
            throw C18P.A0c(str);
        }
        OnThreadHeaderDescriptionFullImpressionEvent onThreadHeaderDescriptionFullImpressionEvent = (OnThreadHeaderDescriptionFullImpressionEvent) interfaceC872644c;
        C24750yX.A0G(onThreadHeaderDescriptionFullImpressionEvent, 0);
        ThreadKey threadKey = this.A07;
        if (threadKey.A13() && onThreadHeaderDescriptionFullImpressionEvent.A00.A01.A00(D2T.A01) != null) {
            FbUserSession fbUserSession = this.A02;
            long j = threadKey.A05;
            long j2 = threadKey.A02;
            C62112rg c62112rgA0A = C18O.A0A(AbstractC22354AkF.A04(fbUserSession, 0), C18M.A00(2044));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A6X("viewer_fbid", Long.valueOf(j));
                c62112rgA0A.A7f("surface", "ai_agent_thread");
                c62112rgA0A.A7f("component", "genai_prompt");
                c62112rgA0A.A6X("author_id", Long.valueOf(j2));
                c62112rgA0A.Beo();
            }
        }
        C23920BQx c23920BQx = (C23920BQx) onThreadHeaderDescriptionFullImpressionEvent.A00.A01.A00(C23920BQx.A02);
        if (c23920BQx == null || !AbstractC22357AkI.A0P(this.A03).A1T(C18O.A0g(threadKey))) {
            return;
        }
        C45401z8 c45401z8A0Q = AbstractC22357AkI.A0Q(this.A06);
        FbUserSession fbUserSession2 = this.A02;
        FbSharedPreferences fbSharedPreferencesA03 = C45401z8.A03(c45401z8A0Q);
        C29071Hm c29071HmA05 = C45401z8.A05(c45401z8A0Q);
        String strA00 = AbstractC93724aA.A00(1384);
        if (!AbstractC22355AkG.A1X(fbSharedPreferencesA03, c29071HmA05, strA00)) {
            ((C143036mS) C273418w.A0D(this.A05)).A0P(this.A00, fbUserSession2, EnumC25928CKa.A0L, c23920BQx.A00, c23920BQx.A01, false);
            C45401z8 c45401z8A0Q2 = AbstractC22357AkI.A0Q(this.A06);
            AbstractC22360AkL.A1K(C45401z8.A02(c45401z8A0Q2), C45401z8.A05(c45401z8A0Q2), strA00, zA0Q);
        }
        if (c23920BQx.A00 instanceof C113505Ud) {
            C2J8 c2j8A0d = AbstractC22357AkI.A0d(this.A04);
            C2ON c2on = this.A01;
            C24750yX.A0G(fbUserSession2, 0);
            C24750yX.A0G(c2on, zA0Q ? 1 : 0);
            C2J8.A0F(c2on, c2j8A0d, 71);
        }
    }
}
