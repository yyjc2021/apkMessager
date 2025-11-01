package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import java.util.concurrent.Executor;

/* renamed from: X.7sl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167577sl implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final ThreadKey A04;

    public C167577sl(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(threadKey, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A00 = context;
        this.A04 = threadKey;
        this.A01 = fbUserSession;
        this.A02 = C273518x.A00(67028);
        this.A03 = C273318u.A00(67893);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnResume")) {
            throw C18P.A0c(str);
        }
        C1I7 c1i7 = (C1I7) C273318u.A05(this.A00, 67032);
        C1IT c1it = (C1IT) this.A02.A00.get();
        c1i7.A01 = new Runnable() { // from class: X.7sq
            public static final String __redex_internal_original_name = "ThreadViewCutoverMigrationTriggerHandler$onResume$1";

            @Override // java.lang.Runnable
            public final void run() {
                C167577sl c167577sl = this.A00;
                C167707sy c167707sy = (C167707sy) c167577sl.A03.A00.get();
                FbUserSession fbUserSession = c167577sl.A01;
                ThreadKey threadKey = c167577sl.A04;
                C131266Fs c131266Fs = (C131266Fs) C1C7.A02(null, fbUserSession, 66407);
                long j = threadKey.A01;
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = c131266Fs.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                if (!interfaceExecutorC879147rARm.CtE(new Rz1(c131266Fs, mailboxFutureImpl, 6, j))) {
                    mailboxFutureImpl.cancel(false);
                }
                mailboxFutureImpl.Cwv((Executor) c167707sy.A00.get());
            }
        };
        c1i7.A02(ServerW3CShippingAddressConstants.DEFAULT);
        c1i7.A03("RunCutoverMigration");
        c1it.A03(c1i7.A01(), "KeepExisting");
    }
}
