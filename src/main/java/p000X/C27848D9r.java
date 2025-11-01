package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.D9r */
/* loaded from: classes6.dex */
public final class C27848D9r {
    public C4AO A00;
    public final C273418w A01 = AbstractC165607oQ.A0K();

    public static final Integer A00(String str) {
        if (str == null) {
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -791707519) {
            if (str.equals("weekly")) {
                return C0RG.A01;
            }
            return null;
        }
        if (iHashCode == 95346201) {
            if (str.equals("daily")) {
                return C0RG.A00;
            }
            return null;
        }
        if (iHashCode == 2002414854 && str.equals("one_time")) {
            return C0RG.A0C;
        }
        return null;
    }

    @NeverInline
    public static final void A01(FbUserSession fbUserSession, long j) {
        C24750yX.A0G(fbUserSession, 0);
        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 82519);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        if (interfaceExecutorC879147rA0P.CtE(new C28276DSw(28, j, mailboxFeatureA0Z, mailboxFutureImplA04))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }

    public static final void A02(FbUserSession fbUserSession, List list, long j) {
        C24750yX.A0G(fbUserSession, 0);
        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 82519);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        if (interfaceExecutorC879147rA0P.CtE(new DT2(12, j, list, mailboxFeatureA0Z, mailboxFutureImplA04))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }

    public final void A03(FbUserSession fbUserSession, String str, long j) {
        CBK cbk = (CBK) C1C7.A05(fbUserSession, 82519);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = cbk.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new GxF(cbk, mailboxFutureImplA04, new C25754CBs(interfaceExecutorC879147rARm, cbk), str, 5, j), false);
        this.A00 = mailboxFutureImplA04;
    }

    public final void A04(E8F e8f) {
        ED7 ed7 = new ED7(10, e8f, this);
        C4AO c4ao = this.A00;
        if (c4ao != null) {
            c4ao.addResultCallback(C273418w.A0E(this.A01), new C22388Ako((Function1) ed7, 132));
        }
    }
}
