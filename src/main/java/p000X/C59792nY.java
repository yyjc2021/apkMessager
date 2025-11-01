package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.2nY */
/* loaded from: classes2.dex */
public final class C59792nY {
    public InterfaceC89254Ef A00;
    public ImmutableList A01;
    public final C273418w A02;
    public final C273418w A03;
    public final AbstractC63362tn A04;
    public final ConcurrentHashMap A05;
    public final FbUserSession A06;
    public final MailboxCallback A07;

    public C59792nY(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A06 = fbUserSession;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of);
        this.A01 = immutableListM410of;
        this.A05 = new ConcurrentHashMap();
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 66260);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 66145);
        this.A04 = new C63472u6(this);
        this.A07 = new C62522sM(this, 5);
    }

    public static final void A00(C59792nY c59792nY) {
        ImmutableList immutableList = c59792nY.A01;
        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(immutableList, 10));
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((ThreadKey) it.next()).A0w()));
        }
        C59802nZ c59802nZ = (C59802nZ) c59792nY.A02.A00.get();
        MailboxCallback mailboxCallback = c59792nY.A07;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c59802nZ.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (mailboxCallback != null) {
            mailboxFutureImpl.D4A(mailboxCallback);
        }
        if (interfaceExecutorC879147rARm.CtE(new C59812na(mailboxFutureImpl, c59802nZ, arrayList))) {
            return;
        }
        mailboxFutureImpl.cancel(false);
    }

    public final void A01(InterfaceC89254Ef interfaceC89254Ef) {
        if (interfaceC89254Ef != null) {
            this.A00 = interfaceC89254Ef;
        }
        if (!this.A01.isEmpty()) {
            this.A05.clear();
            A00(this);
        }
        ((C23K) this.A03.A00.get()).A00(this.A04);
    }
}
