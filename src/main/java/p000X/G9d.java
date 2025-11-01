package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableSet;

/* loaded from: classes7.dex */
public final class G9d {
    public final C273418w A01 = C273518x.A00(98417);
    public final C273418w A00 = C273518x.A00(100399);

    public final void A00(Context context, FbUserSession fbUserSession, ImmutableSet immutableSet) throws NumberFormatException {
        C24750yX.A0I(context, fbUserSession);
        C24750yX.A0G(immutableSet, 2);
        C1OF c1of = (C1OF) C272118f.A01(16587);
        AbstractC29061Hl.A06(fbUserSession, 99073);
        C868442g c868442g = (C868442g) C272118f.A01(99625);
        if (C18N.A1X(AbstractC165617oR.A0Q(this.A00), 72341693239795184L)) {
            G87 g87 = (G87) C273418w.A0D(this.A01);
            Object objA0N = AbstractC12100Xa.A0N(immutableSet);
            C24750yX.A0C(objA0N);
            g87.A00((String) objA0N);
        }
        Object objA0N2 = AbstractC12100Xa.A0N(immutableSet);
        C24750yX.A0C(objA0N2);
        String str = (String) objA0N2;
        C24750yX.A0G(str, 2);
        try {
            MailboxFeature mailboxFeature = (MailboxFeature) AbstractC272018e.A07(context, 65603);
            long j = Long.parseLong(str);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new EGZ(1, j, mailboxFutureImplA04, mailboxFeature), false);
        } catch (NumberFormatException e) {
            C18960nH.A0H("MontageMsysStoryOptimisticDeleter", "Failed to delete story", e);
        }
        c1of.A0K(c868442g.A00(fbUserSession), "PendingMontagesDeleterHelper.deletePendingMontage", C17700kr.A00, immutableSet);
    }
}
