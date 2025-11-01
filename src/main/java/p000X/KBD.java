package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.suggestedreply.model.ReplyEntry;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes8.dex */
public final class KBD implements InterfaceC44436Kwe {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C41586Jk2 A03;
    public final /* synthetic */ EBB A04;
    public final /* synthetic */ MigColorScheme A05;

    public KBD(Context context, FbUserSession fbUserSession, C41586Jk2 c41586Jk2, EBB ebb, MigColorScheme migColorScheme, long j) {
        this.A04 = ebb;
        this.A03 = c41586Jk2;
        this.A02 = fbUserSession;
        this.A00 = j;
        this.A05 = migColorScheme;
        this.A01 = context;
    }

    @Override // p000X.InterfaceC44436Kwe
    public void ByN(boolean z, Integer num) {
        MigColorScheme migColorScheme;
        String string;
        String string2;
        K0A k0a;
        C24750yX.A0G(num, 1);
        if (z) {
            EBB ebb = this.A04;
            ebb.BSc("suggested_reply");
            if (num == C0RG.A00 || num == C0RG.A0C) {
                migColorScheme = this.A05;
                string = this.A01.getString(2132023110);
                string2 = "";
                k0a = null;
            } else {
                if (num != C0RG.A0Y) {
                    return;
                }
                C41586Jk2 c41586Jk2 = this.A03;
                FbUserSession fbUserSession = this.A02;
                C0M4 c0m4 = c41586Jk2.A00;
                if (!C18N.A1W(C18N.A0Q(c0m4), C41586Jk2.A02)) {
                    AbstractC22359AkK.A1Q(C18P.A0V(c0m4), C41586Jk2.A01);
                }
                migColorScheme = this.A05;
                Context context = this.A01;
                string = context.getString(2132033744);
                string2 = context.getString(2132033745);
                k0a = new K0A(fbUserSession, context, 25);
            }
            ebb.DAZ(k0a, migColorScheme, string, string2);
        }
    }

    @Override // p000X.InterfaceC44436Kwe
    public void CYU(ReplyEntry replyEntry) {
        EBB ebb = this.A04;
        ebb.CxZ(replyEntry.A06);
        ebb.BSc("suggested_reply");
        ebb.Cy2();
        C41586Jk2 c41586Jk2 = this.A03;
        FbUserSession fbUserSession = this.A02;
        C0M4 c0m4 = c41586Jk2.A00;
        if (!C18N.A1W(C18N.A0Q(c0m4), C41586Jk2.A02)) {
            AbstractC22359AkK.A1Q(C18P.A0V(c0m4), C41586Jk2.A01);
        }
        JXV jxv = (JXV) AbstractC272018e.A05(115337);
        long j = this.A00;
        String str = replyEntry.A09;
        C24750yX.A0C(str);
        C24750yX.A0G(fbUserSession, 0);
        C62112rg c62112rgA0A = C18O.A0A(jxv.A01(), C18M.A00(1037));
        if (c62112rgA0A.isSampled()) {
            AbstractC36436HSr.A1I(c62112rgA0A);
            C37691Hv4 c37691Hv4 = new C37691Hv4();
            c37691Hv4.A07("suggestion_source", str);
            AbstractC36439HSu.A1H(c37691Hv4, c62112rgA0A, fbUserSession);
            c62112rgA0A.A7f("consumer_id", String.valueOf(j));
            c62112rgA0A.A5q(EnumC56828SXq.SUGGESTED_REPLY, "suggestion_type");
            c62112rgA0A.Beo();
        }
    }
}
