package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class HC7 implements Runnable {
    public static final String __redex_internal_original_name = "MontageHiddenUserHelper$unhideMontage$2";
    public final /* synthetic */ C57772iK A00;
    public final /* synthetic */ UserKey A01;

    public HC7(C57772iK c57772iK, UserKey userKey) {
        this.A01 = userKey;
        this.A00 = c57772iK;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UserKey userKey = this.A01;
        ImmutableList immutableListA0y = AbstractC93734aB.A0y(userKey.f3830id);
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC93754aD.A0l(65603);
        ImmutableList immutableListM410of = ImmutableList.m410of();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C30265EFs(14, immutableListM410of, mailboxFutureImplA04, mailboxFeature, immutableListA0y), false);
        EDK.A03(mailboxFutureImplA04, userKey, this.A00, 29);
    }
}
