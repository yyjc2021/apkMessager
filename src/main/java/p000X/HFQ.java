package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes7.dex */
public final class HFQ implements Runnable {
    public static final String __redex_internal_original_name = "RecentThreadsLoader$load$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ C34679GdX A02;
    public final /* synthetic */ SettableFuture A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;

    public HFQ(ThreadKey threadKey, C34679GdX c34679GdX, SettableFuture settableFuture, String str, int i, boolean z, boolean z2) {
        this.A02 = c34679GdX;
        this.A03 = settableFuture;
        this.A00 = i;
        this.A05 = z;
        this.A06 = z2;
        this.A04 = str;
        this.A01 = threadKey;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C34679GdX c34679GdX = this.A02;
        CallerContext callerContext = C34679GdX.A09;
        C273418w.A0G(c34679GdX.A04);
        C273418w.A0G(c34679GdX.A06);
        FbUserSession fbUserSession = c34679GdX.A01;
        if (C31351Sk.A05(C18N.A1X(C1CO.A08(), 36321507630597778L))) {
            SettableFuture settableFuture = this.A03;
            C52X c52x = (C52X) C273318u.A05(c34679GdX.A00, 99315);
            int i = this.A00;
            boolean z = this.A05;
            String str = this.A04;
            ThreadKey threadKey = this.A01;
            SettableFuture settableFutureA0f = C18N.A0f();
            if (threadKey != null) {
                ((MobileConfigUnsafeContext) C273418w.A09(c52x.A05)).Ac4(36323002280464090L);
            }
            C35650Gwz c35650Gwz = new C35650Gwz(c52x, fbUserSession, settableFutureA0f, str, 8);
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            C52Y c52y = (C52Y) AbstractC93754aD.A0m(c52x.A00, fbUserSession, 98472);
            Boolean boolA0K = AnonymousClass001.A0K();
            Integer numValueOf = Integer.valueOf(i);
            Boolean boolA0q = AbstractC22353AkE.A0q(z);
            Boolean boolA0b = C18P.A0b(C273418w.A09(c52x.A06), 36317045160161278L);
            C0M4 c0m4 = c52x.A05.A00;
            Boolean boolValueOf = Boolean.valueOf(((C31351Sk) c0m4.get()).A06());
            ImmutableList immutableListM410of = ImmutableList.m410of();
            c0m4.get();
            Boolean boolValueOf2 = Boolean.valueOf(C31351Sk.A02());
            Boolean boolA0b2 = C18P.A0b(interfaceC90164IoA08, 36322426753141628L);
            Boolean boolA0b3 = C18P.A0b(C1CO.A09(c0m4), 36323779667841684L);
            Boolean boolA0b4 = C18P.A0b(C1CO.A09(c0m4), 36323002280398553L);
            PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(c52x.A04).A00("1231747217564692");
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c52y, 0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c35650Gwz);
            if (!interfaceExecutorC879147rA0P.CtE(new C52Z(c52y, mailboxFutureImplA06, privacyContextA00, boolA0K, boolA0q, boolA0b, false, boolValueOf, false, false, boolValueOf2, boolA0K, boolA0b2, false, boolA0b3, boolA0b4, numValueOf, immutableListM410of))) {
                mailboxFutureImplA06.A08();
            }
            settableFuture.setFuture(settableFutureA0f);
        }
        SettableFuture settableFuture2 = this.A03;
        int i2 = this.A00;
        boolean z2 = this.A05;
        boolean z3 = this.A06;
        String str2 = this.A04;
        SettableFuture settableFutureA0f2 = C18N.A0f();
        C1NO c1no = (C1NO) C273418w.A0D(c34679GdX.A05);
        EnumC28011By enumC28011By = EnumC28011By.A0M;
        EnumC28201Db enumC28201Db = EnumC28201Db.A02;
        HashSet hashSetA05 = C1NO.A05(null, enumC28011By, enumC28201Db, c1no);
        if (hashSetA05.size() == 1 && hashSetA05.contains(EnumC30351Ng.MSYS)) {
            C34679GdX.A00(c34679GdX, ((C30401Np) AbstractC29061Hl.A04(c34679GdX.A00, fbUserSession, 16581)).A02(enumC28011By, enumC28201Db, C18N.A08(C1CO.A08(), 36595213011061401L)).A07.A01, settableFutureA0f2, str2, i2, z2, z3);
        } else {
            C37061is c37061isA03 = ((C61612qq) C273418w.A0D(c34679GdX.A07)).A03(c34679GdX.A00, fbUserSession);
            c37061isA03.A03 = new C34696Gdo(c34679GdX, settableFutureA0f2, str2, i2, z2, z3);
            c37061isA03.A07 = new C35507GtW(c37061isA03, settableFutureA0f2, new AtomicBoolean(false));
            c37061isA03.A09(enumC28011By);
            c37061isA03.A0A(C28L.A00(C34679GdX.A09, enumC28201Db, 0, false, false, false));
        }
        settableFuture2.setFuture(settableFutureA0f2);
    }
}
