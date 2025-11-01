package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.mutators.DeleteThreadDialogFragment;
import com.facebook.messaging.service.model.FetchThreadByParticipantsResult;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EZ1 extends AbstractC45222La6 {

    /* renamed from: $t */
    public final int f1722$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public EZ1(int i, Object obj, Object obj2, Object obj3) {
        this.f1722$t = i;
        this.A02 = obj3;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        switch (this.f1722$t) {
            case 0:
                C39214IjK c39214IjK = (C39214IjK) this.A02;
                if (c39214IjK != null) {
                    c39214IjK.A0F((FbUserSession) this.A01);
                    return;
                }
                return;
            case 1:
                OperationResult operationResultA0B = ECH.A0B(obj);
                C34665GdJ c34665GdJ = (C34665GdJ) this.A02;
                c34665GdJ.A01 = null;
                c34665GdJ.A05 = null;
                C32739Faa c32739Faa = (C32739Faa) this.A01;
                if (c34665GdJ.A02 == null) {
                    c34665GdJ.A00.DBI("ThreadViewByParticipantsLoader", "Load succeeded but callback is null.");
                    return;
                }
                try {
                    FetchThreadByParticipantsResult fetchThreadByParticipantsResult = (FetchThreadByParticipantsResult) operationResultA0B.A09();
                    C4G2 c4g2 = c34665GdJ.A02;
                    if (c4g2 != null) {
                        ImmutableList immutableList = fetchThreadByParticipantsResult.A00;
                        C24750yX.A0B(immutableList);
                        C32842Fd9 c32842Fd9 = new C32842Fd9();
                        c32842Fd9.A00 = immutableList;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c4g2.CHR(c32739Faa, c32842Fd9);
                        return;
                    }
                    return;
                } catch (C36180HHt e) {
                    c34665GdJ.A00.DBI("ThreadViewByParticipantsLoader", "Error fetching thread key.");
                    ServiceException serviceExceptionA00 = ServiceException.A00(e);
                    C24750yX.A0C(serviceExceptionA00);
                    C34665GdJ.A00(serviceExceptionA00, c32739Faa, c34665GdJ);
                    return;
                }
            default:
                DeleteThreadDialogFragment deleteThreadDialogFragment = (DeleteThreadDialogFragment) this.A02;
                DeleteThreadDialogFragment.A08(deleteThreadDialogFragment);
                Object obj2 = this.A01;
                Object obj3 = this.A00;
                if (obj2 == null || !deleteThreadDialogFragment.A0C) {
                    return;
                }
                C273418w c273418w = deleteThreadDialogFragment.A04;
                if (c273418w == null) {
                    C24750yX.A0O("mailboxShim");
                    throw C0RU.createAndThrow();
                }
                MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c273418w);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, EDK.A01(mailboxFeatureA0Z, mailboxFutureImplA04, 67), false);
                mailboxFutureImplA04.addResultCallback(new EDN(27, obj2, obj3, deleteThreadDialogFragment));
                return;
        }
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        switch (this.f1722$t) {
            case 0:
                C39214IjK c39214IjK = (C39214IjK) this.A02;
                if (c39214IjK != null) {
                    C40894JWx.A00((FbUserSession) this.A01, c39214IjK);
                    return;
                }
                return;
            case 1:
                C24750yX.A0G(serviceException, 0);
                C34665GdJ c34665GdJ = (C34665GdJ) this.A02;
                c34665GdJ.A01 = null;
                c34665GdJ.A05 = null;
                C34665GdJ.A00(serviceException, (C32739Faa) this.A01, c34665GdJ);
                return;
            default:
                C24750yX.A0G(serviceException, 0);
                DeleteThreadDialogFragment deleteThreadDialogFragment = (DeleteThreadDialogFragment) this.A02;
                deleteThreadDialogFragment.A01 = null;
                InterfaceC36376HQb interfaceC36376HQb = deleteThreadDialogFragment.A05;
                if (interfaceC36376HQb != null) {
                    interfaceC36376HQb.Bzo();
                }
                Context context = deleteThreadDialogFragment.A0F;
                if (context != null) {
                    C273418w c273418w = deleteThreadDialogFragment.A03;
                    if (c273418w == null) {
                        C24750yX.A0O("errorDialogs");
                        throw C0RU.createAndThrow();
                    }
                    C125865w9 c125865w9 = (C125865w9) C273418w.A0D(c273418w);
                    GD1 gd1A00 = GRP.A00(context);
                    gd1A00.A01(2132026101);
                    gd1A00.A03 = serviceException;
                    gd1A00.A02 = GU3.A00;
                    GRP.A01(gd1A00, c125865w9);
                    return;
                }
                return;
        }
    }
}
