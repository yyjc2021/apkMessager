package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.66f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1290566f {
    public static final void A00(final InterfaceC164947n1 interfaceC164947n1, final InterfaceC55862RrG interfaceC55862RrG, C4KV c4kv, String str, ScheduledExecutorService scheduledExecutorService, final long j) {
        C1290766h c1290766h = new C1290766h(c4kv);
        int i = (int) j;
        if (interfaceC164947n1 != null) {
            try {
                interfaceC164947n1.markerPoint(i, "content_token_query_start");
            } catch (Throwable th) {
                C18960nH.A0H("[MP] ArmadilloMediaMetaDataProvider", AbstractC10760Rg.A0u("retrieveMetadataFromACT exception throws, attachmentPk: ", ", contentToken: ", str, j), th);
                interfaceC55862RrG.C4W(null, AnonymousClass001.A0Z(th, "retrieveMetadataFromACT exception throws: ", AnonymousClass001.A0k()));
                return;
            }
        }
        Long lValueOf = Long.valueOf(j);
        C1290966j c1290966j = new C1290966j(interfaceC164947n1, interfaceC55862RrG, str, i, j);
        MailboxCallback mailboxCallback = new MailboxCallback() { // from class: X.66k
            @Override // com.facebook.msys.mca.MailboxCallback
            public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
                String str2 = (String) obj;
                long j2 = j;
                InterfaceC164947n1 interfaceC164947n12 = interfaceC164947n1;
                if (interfaceC164947n12 != null) {
                    interfaceC164947n12.markerPoint((int) j2, "received_optimistic_path_directly");
                }
                InterfaceC55862RrG interfaceC55862RrG2 = interfaceC55862RrG;
                C24750yX.A0F(str2);
                interfaceC55862RrG2.CIf(str2);
            }
        };
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1290766h.mMailboxApiHandleMetaProvider.ARm(2);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C1291166l(c1290966j, c1290766h, mailboxCallback, mailboxFutureImpl, lValueOf, str))) {
            mailboxFutureImpl.A08();
        }
        mailboxFutureImpl.A5X(new ED3(interfaceC55862RrG, 0), scheduledExecutorService);
    }

    public final C22I A01(C1290166a c1290166a, C4KV c4kv, long j) {
        C22I c22i = new C22I();
        if (j < 0) {
            C18960nH.A0E("[MP] ArmadilloMediaMetaDataProvider", AbstractC10760Rg.A0X("attachmentPk ", j, " is invalid"));
            c22i.A03();
        } else {
            C1XD c1xd = new C1XD(c4kv);
            ELY ely = new ELY(2, j, c22i, c1290166a, this);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c1xd, 0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, ely);
            if (!interfaceExecutorC879147rA0P.CtE(new Rz1(2, j, c1xd, mailboxFutureImplA06))) {
                mailboxFutureImplA06.cancel(false);
                return c22i;
            }
        }
        return c22i;
    }

    public final void A02(C1290166a c1290166a, InterfaceC164947n1 interfaceC164947n1, InterfaceC55862RrG interfaceC55862RrG, C4KV c4kv, String str, String str2, ScheduledExecutorService scheduledExecutorService, long j) {
        String str3;
        Long lValueOf = Long.valueOf(j);
        int i = (int) j;
        if (j < 0) {
            C18960nH.A0N("[MP] ArmadilloMediaMetaDataProvider", "attachmentPk %d is invalid", lValueOf);
            if (interfaceC164947n1 != null) {
                interfaceC164947n1.markerPoint(i, "attachment_pk_invalid");
            }
            str3 = "attachmentPk is invalid";
        } else if (str != null) {
            if (interfaceC164947n1 != null) {
                interfaceC164947n1.markerPoint(i, "primary_content_token_query_start");
            }
            A00(interfaceC164947n1, new R5E(c1290166a, interfaceC164947n1, interfaceC55862RrG, this, c4kv, str2, str, scheduledExecutorService, i, j), c4kv, str, scheduledExecutorService, j);
            return;
        } else {
            str3 = "primaryContentToken is empty";
            C18960nH.A0E("[MP] ArmadilloMediaMetaDataProvider", "primaryContentToken is empty");
            if (interfaceC164947n1 != null) {
                interfaceC164947n1.markerPoint(i, "primary_content_token_empty");
            }
        }
        interfaceC55862RrG.C4W(null, str3);
    }
}
