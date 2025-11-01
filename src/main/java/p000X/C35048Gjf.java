package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.UserKey;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.Gjf */
/* loaded from: classes7.dex */
public final class C35048Gjf implements C4EL {
    public final C273418w A00 = C273518x.A00(16755);

    @NeverInline
    public C35048Gjf() {
    }

    @Override // p000X.C4EL
    public void BeT(FbUserSession fbUserSession, SettableFuture settableFuture, Collection collection, Collection collection2) {
        C24750yX.A0J(collection2, settableFuture);
        C1TG c1tg = (C1TG) C1C7.A05(fbUserSession, 65702);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            String str = ((UserKey) it.next()).f3830id;
            if (str != null) {
                arrayListA0t.add(str);
            }
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj : arrayListA0t) {
            if (((String) obj).length() > 0) {
                arrayListA0t2.add(obj);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(collection);
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            AnonymousClass001.A1J(arrayListA1R, ((C26W) it2.next()).dbValue);
        }
        EDN edn = new EDN(18, settableFuture, fbUserSession, this);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1tg.mMailboxApiHandleMetaProvider.ARm(1);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, edn);
        if (interfaceExecutorC879147rARm.CtE(new C30265EFs(mailboxFutureImplA06, c1tg, arrayListA0t2, arrayListA1R, 13))) {
            return;
        }
        mailboxFutureImplA06.A08();
    }
}
