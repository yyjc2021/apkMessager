package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.page.customcommand.AiPageCustomCommand;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.41r */
/* loaded from: classes3.dex */
public final class C866941r {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final Map A03;

    public C866941r(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A03 = new LinkedHashMap();
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 82268);
        this.A02 = C273518x.A00(67762);
    }

    public static final List A00(C866941r c866941r, String str, boolean z) {
        C24750yX.A0G(str, 0);
        if (C18N.A1X(C273418w.A09(c866941r.A02), 36321052367209558L)) {
            List list = (List) c866941r.A03.get(str);
            if (z) {
                return list;
            }
            if (list != null) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : list) {
                    if (!((AiPageCustomCommand) obj).A06) {
                        arrayListA0t.add(obj);
                    }
                }
                return arrayListA0t;
            }
        }
        return null;
    }

    public final void A01(String str, Function1 function1) {
        C24750yX.A0G(str, 0);
        this.A02.A00.get();
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052367209558L)) {
            function1.invoke(C17700kr.A00);
            return;
        }
        C4O0 c4o0 = (C4O0) this.A01.A00.get();
        C91284Ny c91284Ny = new C91284Ny(this, str, function1);
        c4o0.A03.set(true);
        MailboxFeature mailboxFeature = (MailboxFeature) c4o0.A01.A00.get();
        long j = Long.parseLong(str);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C30401ELk(0, j, mailboxFeature, mailboxFutureImpl))) {
            mailboxFutureImpl.cancel(false);
        }
        c4o0.A00 = mailboxFutureImpl;
        mailboxFutureImpl.addResultCallback((Executor) c4o0.A02.A00.get(), new EDD(c91284Ny, c4o0, 1));
    }
}
