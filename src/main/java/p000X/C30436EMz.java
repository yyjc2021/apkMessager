package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableList;

/* renamed from: X.EMz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30436EMz implements HOs {
    public final /* synthetic */ C30431EMu A00;

    public C30436EMz(C30431EMu c30431EMu) {
        this.A00 = c30431EMu;
    }

    @Override // p000X.HOs
    public void ATV() {
        C30431EMu c30431EMu = this.A00;
        C30431EMu.A00(c30431EMu, true);
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c30431EMu.A0C);
        if (mailboxFeatureA0Z != null) {
            long jA0w = c30431EMu.A0J.A0w();
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, C35681Gye.A00(mailboxFeatureA0Z, mailboxFutureImplA04, 10, jA0w), false);
        }
        MailboxFeature mailboxFeatureA0Z2 = AbstractC22357AkI.A0Z(c30431EMu.A0C);
        if (mailboxFeatureA0Z2 != null) {
            C17700kr c17700kr = C17700kr.A00;
            long jA0w2 = c30431EMu.A0J.A0w();
            InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = mailboxFeatureA0Z2.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
            if (interfaceExecutorC879147rARm2.CtE(new C35646Gwv(4, jA0w2, mailboxFutureImplA042, mailboxFeatureA0Z2, c17700kr))) {
                return;
            }
            mailboxFutureImplA042.cancel(false);
        }
    }

    @Override // p000X.HOs
    public void CH9(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        C30431EMu c30431EMu = this.A00;
        c30431EMu.A0N.set(immutableList);
        AbstractC22357AkI.A0G(c30431EMu.A0B).A00(c30431EMu, new S1V(EnumC37081iu.A05, immutableList));
    }
}
