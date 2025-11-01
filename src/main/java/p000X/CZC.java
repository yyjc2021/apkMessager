package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.proactivewarning.model.ProactiveWarningInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class CZC {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public final void A00(C0X0 c0x0, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ProactiveWarningInfo proactiveWarningInfo, ThreadSummary threadSummary, C141496jf c141496jf, Function0 function0) {
        C24750yX.A0G(fbUserSession, 0);
        A02(fbUserSession, threadSummary);
        if (function0 != null) {
            function0.invoke();
        }
        ((D9C) C273418w.A0D(this.A02)).A04(fbUserSession, threadSummary, EnumC113315Th.A0H, proactiveWarningInfo.A02);
        if (c141496jf != null) {
            c141496jf.A05(C0RG.A01);
        }
        if (c0x0 == null || enumC113335Tj == null || proactiveWarningInfo.A02 == null) {
            return;
        }
        C273418w.A07(this.A04).A06(new RunnableC28900Dib(c0x0, fbUserSession, enumC113335Tj, this, proactiveWarningInfo, threadSummary));
    }

    public final void A01(FbUserSession fbUserSession, ProactiveWarningInfo proactiveWarningInfo, ThreadSummary threadSummary, C141496jf c141496jf, Function0 function0) {
        C24750yX.A0I(fbUserSession, threadSummary);
        D9C d9c = (D9C) C273418w.A0D(this.A02);
        String str = proactiveWarningInfo.A02;
        EnumC113315Th enumC113315Th = EnumC113315Th.A0H;
        if (C18N.A1X(C273418w.A09(d9c.A03), 36317659339567876L) && str != null) {
            ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
            boolean zA0q = ThreadKey.A0q(threadKeyA0b);
            String strA0g = zA0q ? C18O.A0g(threadKeyA0b) : null;
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1342));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7u("feedback_tags", C24750yX.A07(str));
                Long lA01 = D9C.A01(c62112rgA0A, fbUserSession, d9c, threadKeyA0b, threadSummary);
                c62112rgA0A.A5N("is_other_user_mo", AbstractC22364AkP.A0b(fbUserSession, d9c, strA0g));
                c62112rgA0A.A6X("other_user_id", zA0q ? lA01 : null);
                AbstractC93734aB.A1M(c62112rgA0A, enumC113315Th.serverEntryPoint);
                c62112rgA0A.Beo();
            }
        }
        if (c141496jf != null) {
            c141496jf.A05(C0RG.A0C);
        }
        A02(fbUserSession, threadSummary);
        if (function0 != null) {
            function0.invoke();
        }
    }

    @NeverInline
    public final void A02(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0G(fbUserSession, 0);
        C118945is c118945is = (C118945is) C273418w.A0D(this.A03);
        String strA0z = threadSummary.A0i.A0z();
        C24750yX.A0C(strA0z);
        c118945is.A00(fbUserSession, strA0z, 0, true);
    }
}
