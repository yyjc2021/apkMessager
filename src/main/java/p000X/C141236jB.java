package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import java.util.Set;

/* renamed from: X.6jB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C141236jB implements InterfaceC30531Og {
    public static final Set A03 = AbstractC061004r.A0G(new Integer[]{153, 155});
    public final C273418w A00;
    public final Context A01;
    public final FbUserSession A02;

    public C141236jB(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 65705);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        boolean zContains;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
            throw C18P.A0c(str);
        }
        OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
        C24750yX.A0G(onThreadOpened, 0);
        ThreadKey threadKey = onThreadOpened.A01;
        ThreadPreviewParams threadPreviewParams = (ThreadPreviewParams) onThreadOpened.A02.A02(null, ThreadPreviewParams.class);
        if (threadPreviewParams == null || threadPreviewParams.A03) {
            return;
        }
        if (!C24750yX.areEqual(threadPreviewParams.A02, "cc_inbox_upsells") || !ThreadKey.A0a(threadKey)) {
            if (ThreadKey.A0a(threadKey)) {
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                C1DO c1do = C1DO.A0A;
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                boolean zAcD = mobileConfigUnsafeContext.AcD(c1do, 36319957147139942L);
                zContains = mobileConfigUnsafeContext.AcD(c1do, 36319957147074405L);
                if (!zAcD) {
                    if (!zContains) {
                        return;
                    }
                }
            } else if (!ThreadKey.A0b(threadKey)) {
                zContains = A03.contains(Integer.valueOf(threadPreviewParams.A00));
                if (!zContains) {
                }
            }
        }
        int i = threadPreviewParams.A00;
        MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(this.A00);
        long jA0x = threadKey.A0x();
        C17700kr c17700kr = C17700kr.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        if (interfaceExecutorC879147rA0P.CtE(new C56267RzJ(i, 1, jA0x, mailboxFeature, c17700kr, mailboxFutureImplA04))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }
}
