package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class LBZ {
    public C22775ArS A00;
    public Long A01;
    public C4AO A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final AbstractC63362tn A06;

    public LBZ(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = ECF.A0a();
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 16585);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 65699);
        this.A06 = new LCT(this);
    }

    public static final void A00(LBZ lbz) {
        C22775ArS c22775ArS = lbz.A00;
        if (c22775ArS == null || c22775ArS.A01 == null) {
            return;
        }
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(lbz.A04);
        Long lValueOf = Long.valueOf(c22775ArS.A00);
        String str = c22775ArS.A02;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new Ns8(mailboxFeatureA0Z, lValueOf, mailboxFutureImplA04, str, 0), false);
        synchronized (lbz) {
            C4AO c4ao = lbz.A02;
            if (c4ao != null) {
                c4ao.cancel();
            }
            lbz.A02 = mailboxFutureImplA04;
        }
        mailboxFutureImplA04.Cwv(C273418w.A0E(lbz.A03));
        mailboxFutureImplA04.D4A(new L7P(c22775ArS, lbz, 20));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0034 A[Catch: all -> 0x0079, TryCatch #0 {, blocks: (B:33:0x0001, B:35:0x000c, B:37:0x0012, B:39:0x001a, B:41:0x001e, B:42:0x0022, B:44:0x0028, B:46:0x0034, B:48:0x0038, B:50:0x003e, B:53:0x0048, B:52:0x0046), top: B:59:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized C6CQ A01(OV1 ov1, String str, long j) {
        C6CQ c6cq;
        C24750yX.A0G(ov1, 2);
        C22775ArS c22775ArS = this.A00;
        if (c22775ArS != null && c22775ArS.A00 == j && C24750yX.areEqual(c22775ArS.A02, str)) {
            C22775ArS c22775ArS2 = this.A00;
            if (C24750yX.areEqual(c22775ArS2 != null ? (OV1) c22775ArS2.A01 : null, ov1)) {
                AnonymousClass289 anonymousClass289 = C6CQ.A03;
                c6cq = new C6CQ(this.A01, str, j);
            }
        } else {
            C22775ArS c22775ArS3 = this.A00;
            if (c22775ArS3 == null || c22775ArS3.A00 != j || !C24750yX.areEqual(c22775ArS3.A02, str)) {
                this.A01 = null;
            }
            this.A00 = new C22775ArS(ov1, str, j);
            C52742Wq c52742Wq = (C52742Wq) C273418w.A0D(this.A04);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52742Wq.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new Ns7(c52742Wq, mailboxFutureImplA04, str, 1, j), false);
            A00(this);
            AnonymousClass289 anonymousClass2892 = C6CQ.A03;
            c6cq = new C6CQ(this.A01, str, j);
        }
        return c6cq;
    }

    public final void A02() {
        AbstractC45281yp.A00(this.A06, AbstractC22356AkH.A0Z(this.A05));
    }

    @NeverInline
    public final void A03() {
        AbstractC45281yp.A01(this.A06, AbstractC22356AkH.A0Z(this.A05));
    }

    public final synchronized void A04(OV1 ov1) {
        C24750yX.A0G(ov1, 0);
        C22775ArS c22775ArS = this.A00;
        if (C24750yX.areEqual(c22775ArS != null ? (OV1) c22775ArS.A01 : null, ov1)) {
            C22775ArS c22775ArS2 = this.A00;
            if (c22775ArS2 == null) {
                throw AnonymousClass001.A0O();
            }
            long j = c22775ArS2.A00;
            String str = c22775ArS2.A02;
            C24750yX.A0G(str, 1);
            this.A00 = new C22775ArS((OV1) null, str, j);
        }
    }
}
