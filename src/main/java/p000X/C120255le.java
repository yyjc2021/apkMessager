package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5le */
/* loaded from: classes4.dex */
public final class C120255le extends C36821iQ {
    public final /* synthetic */ C120245ld A00;
    public final /* synthetic */ SettableFuture A01;

    @NeverInline
    public C120255le(C120245ld c120245ld, SettableFuture settableFuture) {
        this.A00 = c120245ld;
        this.A01 = settableFuture;
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        this.A01.setException((Throwable) obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0049  */
    @Override // p000X.C36821iQ, p000X.C4G2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
        SettableFuture settableFuture;
        ImmutableList immutableList;
        C36061h6 c36061h6 = (C36061h6) obj2;
        C120245ld c120245ld = this.A00;
        C0M4 c0m4 = c120245ld.A02;
        C31351Sk c31351Sk = (C31351Sk) c0m4.get();
        FbUserSession fbUserSession = c120245ld.A01;
        if (c31351Sk.A07(fbUserSession)) {
            c0m4.get();
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession2 = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322169055627891L)) {
                C52X c52x = (C52X) AbstractC272018e.A07(c120245ld.A00, 99315);
                C24750yX.A0G(fbUserSession, 0);
                SettableFuture settableFuture2 = new SettableFuture();
                EGD egd = new EGD(4, fbUserSession, settableFuture2, c52x);
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                C52Y c52y = (C52Y) C1C7.A03(c52x.A00.A00.A00, fbUserSession, 98472);
                c52x.A06.A00.get();
                Boolean boolValueOf = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317045160161278L));
                C0M4 c0m42 = c52x.A05.A00;
                Boolean boolValueOf2 = Boolean.valueOf(((C31351Sk) c0m42.get()).A06());
                ImmutableList immutableListM410of = ImmutableList.m410of();
                c0m42.get();
                Boolean boolValueOf3 = Boolean.valueOf(C31351Sk.A02());
                Boolean boolValueOf4 = Boolean.valueOf(((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36322426753141628L));
                c0m42.get();
                Boolean boolValueOf5 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323779667841684L));
                c0m42.get();
                Boolean boolValueOf6 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323002280398553L));
                PrivacyContext privacyContextA00 = ((C48272Au) c52x.A04.A00.get()).A00("1231747217564692");
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52y.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                mailboxFutureImpl.D4A(egd);
                if (!interfaceExecutorC879147rARm.CtE(new C52Z(c52y, mailboxFutureImpl, privacyContextA00, true, true, boolValueOf, false, boolValueOf2, false, false, boolValueOf3, true, boolValueOf4, false, boolValueOf5, boolValueOf6, 30, immutableListM410of))) {
                    mailboxFutureImpl.cancel(false);
                }
                this.A01.setFuture(settableFuture2);
                return;
            }
        } else {
            c0m4.get();
            C24750yX.A0G(fbUserSession, 0);
        }
        if (((C31351Sk) c0m4.get()).A07(fbUserSession)) {
            c0m4.get();
            if (C31351Sk.A05(C18N.A1X(C1CO.A0A(fbUserSession), 36322169055234672L))) {
                settableFuture = this.A01;
                immutableList = c36061h6.A04;
            } else {
                if (((C31351Sk) c0m4.get()).A07(fbUserSession)) {
                    c0m4.get();
                    ((MobileConfigUnsafeContext) C1CO.A0A(fbUserSession)).Ac4(36322169055169135L);
                }
                settableFuture = this.A01;
                immutableList = c36061h6.A06;
            }
        }
        settableFuture.set(immutableList);
    }
}
