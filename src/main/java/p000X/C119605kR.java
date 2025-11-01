package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.5kR */
/* loaded from: classes4.dex */
public final class C119605kR {
    public final C273418w A01 = C273518x.A00(65663);
    public final C273418w A03 = C273318u.A00(67220);
    public final C05E A00 = C05E.A01();
    public final C273418w A02 = C273518x.A00(16436);

    public static final SettableFuture A00(FbUserSession fbUserSession) {
        MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A05(fbUserSession, 82610);
        SettableFuture settableFutureA0f = C18N.A0f();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C56257Rz9(mailboxFeature, mailboxFutureImplA04, 3), false);
        mailboxFutureImplA04.addResultCallback(new C187358rd(settableFutureA0f, 22));
        return settableFutureA0f;
    }

    public final long A01() {
        double dAkL = ((FbSharedPreferences) this.A01.A00.get()).AkL(AbstractC462821t.A01((C462721s) this.A03.A00.get(), C1DM.A6w), 0.0d);
        return dAkL > 0.0d ? (long) (dAkL * 1000.0d * 1000.0d * 1000.0d) : this.A00.A07(C0RG.A00);
    }

    public final long A02() {
        C0M4 c0m4 = this.A01.A00;
        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
        C28061Ce c28061Ce = C1DM.A7B;
        C0M4 c0m42 = this.A03.A00;
        long jAxM = fbSharedPreferencesA0R.AxM(AbstractC462821t.A01((C462721s) c0m42.get(), c28061Ce), -1L);
        if (jAxM > 0) {
            return jAxM;
        }
        return C18N.A0R(c0m4).AxM(AbstractC462821t.A01((C462721s) c0m42.get(), C1DM.A7A), -1L);
    }
}
