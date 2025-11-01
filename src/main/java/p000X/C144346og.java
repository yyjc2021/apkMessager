package p000X;

import android.content.Context;
import android.view.animation.DecelerateInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.overscroll.p069ui.OverScrollActionBehavior;
import com.facebook.messaging.threadview.overscroll.p069ui.OverScrollIndicator;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.6og */
/* loaded from: classes4.dex */
public final class C144346og {
    public int A00;
    public ThreadKey A01;
    public E8I A02;
    public MigColorScheme A03;
    public ThreadThemeInfo A04;
    public final Context A05;
    public final FbUserSession A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C144356oh A0A;
    public final PrivacyContext A0B;
    public final C19p A0C;

    public C144346og(Context context) {
        this.A05 = context;
        C19p c19p = (C19p) C272118f.A01(66011);
        this.A0C = c19p;
        FbUserSession fbUserSessionA02 = c19p.A02();
        this.A06 = fbUserSessionA02;
        this.A07 = AbstractC29061Hl.A02(fbUserSessionA02, 131547);
        this.A08 = C273318u.A00(68481);
        PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, "AdvancedCrypto");
        C24750yX.A0C(privacyContextNewPrivacyContextWithTransportKeyNative);
        this.A0B = privacyContextNewPrivacyContextWithTransportKeyNative;
        this.A09 = C273518x.A00(16421);
        this.A0A = new C144356oh(this);
    }

    public static final E8I A00(C144346og c144346og) {
        E8I e8i = c144346og.A02;
        E8I e8i2 = e8i;
        if (e8i == null) {
            Context context = c144346og.A05;
            OverScrollActionBehavior overScrollActionBehavior = new OverScrollActionBehavior();
            overScrollActionBehavior.A0C = context;
            overScrollActionBehavior.A00 = AbstractC81593qX.A00(200.0f);
            overScrollActionBehavior.A01 = AbstractC81593qX.A00(60.0f);
            overScrollActionBehavior.A02 = AbstractC81593qX.A00(60.0f);
            overScrollActionBehavior.A03 = AbstractC81593qX.A00(24.0f);
            overScrollActionBehavior.A0F = new DecelerateInterpolator(1.3f);
            overScrollActionBehavior.A07 = -1.0f;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c144346og.A02 = overScrollActionBehavior;
            e8i2 = overScrollActionBehavior;
        }
        e8i2.Czz(c144346og.A04);
        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(c144346og.A05, 66203);
        OverScrollActionBehavior overScrollActionBehavior2 = (OverScrollActionBehavior) e8i2;
        overScrollActionBehavior2.A0I = migColorScheme;
        OverScrollIndicator overScrollIndicator = overScrollActionBehavior2.A0H;
        if (overScrollIndicator != null) {
            overScrollIndicator.A01 = migColorScheme;
        }
        E8I e8i3 = c144346og.A02;
        if (e8i3 != null) {
            OverScrollActionBehavior overScrollActionBehavior3 = (OverScrollActionBehavior) e8i3;
            overScrollActionBehavior3.A0I = migColorScheme;
            OverScrollIndicator overScrollIndicator2 = overScrollActionBehavior3.A0H;
            if (overScrollIndicator2 != null) {
                overScrollIndicator2.A01 = migColorScheme;
            }
        }
        overScrollActionBehavior2.A0L = true;
        return e8i3;
    }

    public static final void A01(C144346og c144346og) {
        ThreadKey threadKey = c144346og.A01;
        if (threadKey != null) {
            C5Q4 c5q4 = (C5Q4) AbstractC29061Hl.A06(((MXJ) C273418w.A0D(c144346og.A07)).A00, 68027);
            long j = threadKey.A01;
            SettableFuture settableFutureA0f = C18N.A0f();
            try {
                MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(c5q4.A03);
                C187358rd c187358rd = new C187358rd(settableFutureA0f, 8);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c187358rd);
                C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new Rz1(0, j, mailboxFeature, mailboxFutureImplA06), false);
                C273418w.A0J(c144346og.A09, new O4X(c144346og), settableFutureA0f);
            } catch (InterruptedException unused) {
                throw AnonymousClass001.A0T("Failed to fetch thread ephemeral option.");
            } catch (CancellationException unused2) {
                throw AnonymousClass001.A0T("Failed to fetch thread ephemeral option.");
            } catch (ExecutionException unused3) {
                throw AnonymousClass001.A0T("Failed to fetch thread ephemeral option.");
            }
        }
    }

    public static final void A02(C144346og c144346og) {
        MigColorScheme migColorScheme;
        ThreadKey threadKey = c144346og.A01;
        if (threadKey == null || (migColorScheme = c144346og.A03) == null) {
            return;
        }
        FbUserSession fbUserSession = c144346og.A06;
        C29973E3o c29973E3o = new C29973E3o(c144346og, 4);
        C24750yX.A0G(fbUserSession, 3);
        MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A05(fbUserSession, 66234);
        C33291be c33291be = new C33291be();
        c33291be.A01 = 1;
        c33291be.A00 = 2;
        int iA01 = AnonymousClass001.A01(migColorScheme.CsK(c33291be.A00()));
        Executor executorA1F = AbstractC93734aB.A1F(16398);
        Integer numValueOf = Integer.valueOf(threadKey.A15() ? 4096 : 0);
        Long lValueOf = Long.valueOf(threadKey.A0x());
        Long lA0c = C18O.A0c(((FbUserSessionImpl) fbUserSession).A00);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new Gx9(2, mailboxFeature, lA0c, mailboxFutureImplA04, numValueOf, lValueOf), false);
        mailboxFutureImplA04.addResultCallback(executorA1F, new EDH(iA01, 2, c29973E3o, fbUserSession));
    }
}
