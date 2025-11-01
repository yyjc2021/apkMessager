package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class GBR {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public ThreadKey A07;
    public ThreadSummary A08;

    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(EnumC28011By enumC28011By, GBR gbr, String str, String str2, String str3) {
        EnumC32452FKu enumC32452FKu;
        EnumC28011By enumC28011By2 = enumC28011By;
        ThreadSummary threadSummary = gbr.A08;
        if (threadSummary != null) {
            C4HN c4hn = (C4HN) C273418w.A0D(gbr.A04);
            ThreadKey threadKey = gbr.A07;
            ThreadSummary threadSummary2 = gbr.A08;
            if (threadSummary2 != null) {
                C40321pS c40321pSA0Q = ECH.A0Q(gbr.A05);
                FbUserSession fbUserSession = gbr.A02;
                if (c40321pSA0Q.A0C(fbUserSession, threadSummary2)) {
                    AbstractC22360AkL.A1B(gbr.A03, fbUserSession);
                    enumC32452FKu = C18N.A1X(C1CO.A08(), 36315559100491626L) ? EnumC32452FKu.A04 : (ECF.A1b(threadSummary2) || C2TH.A04(threadSummary2)) ? EnumC32452FKu.A03 : EnumC32452FKu.A05;
                }
            }
            FL9 fl9 = FL9.A07;
            MigColorScheme migColorSchemeA01 = ((C135306Wa) C273418w.A0D(gbr.A06)).A01(gbr.A00, gbr.A02, threadSummary);
            if (enumC28011By == null) {
                enumC28011By2 = threadSummary.A0c;
            }
            c4hn.AM1(enumC28011By2, threadKey, fl9, enumC32452FKu, migColorSchemeA01, str, str2, str3).A0x(gbr.A01, "mute_dialog");
        }
    }

    public final void A01(Long l, Long l2) {
        ThreadSummary threadSummary = this.A08;
        if (!ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null) || l == null) {
            A00(null, this, null, null, null);
            return;
        }
        long jLongValue = l.longValue();
        C29979E3u c29979E3u = new C29979E3u(45, l, (Object) null, this, l2);
        GEZ.A01(this.A00, this.A02, new C35038GjV(c29979E3u), this.A07, jLongValue);
    }
}
