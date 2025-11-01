package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import java.util.Map;

/* renamed from: X.23Q, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C23Q {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C0K4 A03;
    public final C273418w A04;

    public C23Q(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 65707);
        this.A01 = C273318u.A00(115544);
        this.A02 = C273518x.A00(68574);
        this.A03 = AnonymousClass016.A00(C0RG.A0C, C23Y.A00);
    }

    public static final C479629e A00(C23Q c23q) {
        return (C479629e) c23q.A04.A00.get();
    }

    public final C4H6 A01(Context context, InterstitialTriggerContext interstitialTriggerContext, Long l, String str) {
        if (!C18P.A1Z(this.A03)) {
            SettableFuture settableFutureA0f = C18N.A0f();
            if (l == null) {
                return settableFutureA0f;
            }
            C479629e c479629eA00 = A00(this);
            long jLongValue = l.longValue();
            c479629eA00.A00(new Gx8(context, interstitialTriggerContext, this, settableFutureA0f, str, 3), ((C48272Au) C273418w.A0D(this.A02)).A00("410344603372464"), jLongValue);
            return settableFutureA0f;
        }
        if (l == null) {
            IllegalArgumentException illegalArgumentExceptionA0L = AnonymousClass001.A0L("CTA ID cannot be null");
            FJ2 fj2 = new FJ2();
            fj2.setException(illegalArgumentExceptionA0L);
            return fj2;
        }
        C29974E3p c29974E3p = new C29974E3p(47, this, l);
        C43786Kl8 c43786Kl8 = new C43786Kl8(null, interstitialTriggerContext, this, context, str, 4);
        C479529d c479529d = new C479529d();
        c29974E3p.invoke(c479529d.A00(c43786Kl8, false, false));
        return c479529d.A00;
    }

    public final ListenableFuture A02(InterstitialTrigger interstitialTrigger, int i) {
        Integer numA00 = AbstractC479329b.A00(C23Z.A00(C23Z.A0A(interstitialTrigger.A00)));
        if (numA00 == null) {
            ListenableFuture listenableFuture = C1FJ.A01;
            C24750yX.A0C(listenableFuture);
            return listenableFuture;
        }
        int iIntValue = numA00.intValue();
        InterstitialTriggerContext interstitialTriggerContext = interstitialTrigger.A01;
        ImmutableMap immutableMap = interstitialTriggerContext != null ? interstitialTriggerContext.A00 : null;
        C479429c c479429c = C479429c.A00;
        C24750yX.A0G(c479429c, 0);
        C479529d c479529d = new C479529d();
        C62232rt c62232rt = new C62232rt(c479529d.A00(new ECa(c479429c, 39), false, false), 23);
        C479629e c479629eA00 = A00(this);
        Integer numValueOf = Integer.valueOf(iIntValue);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c479629eA00.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        mailboxFutureImpl.D4A(c62232rt);
        if (!interfaceExecutorC879147rARm.CtE(new C479729f(mailboxFutureImpl, c479629eA00, numValueOf, immutableMap, i))) {
            mailboxFutureImpl.cancel(false);
        }
        return c479529d.A00;
    }

    public final void A03(Context context, Long l, String str, List list, Map map) {
        C24750yX.A0G(context, 2);
        if (l != null) {
            A00(this).A00(null, ((C48272Au) C273418w.A0D(this.A02)).A00("410344603372464"), l.longValue()).addResultCallback(new Gx8(context, this, map, list, str, 2));
        }
    }

    public final void A04(String str, Map map, long j) {
        if (j > 0) {
            C479629e c479629eA00 = A00(this);
            L9E l9e = new L9E(map, this, str, 1, j);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c479629eA00.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, l9e);
            if (interfaceExecutorC879147rARm.CtE(new C56245Ryu(13, j, c479629eA00, mailboxFutureImplA06))) {
                return;
            }
            mailboxFutureImplA06.cancel(false);
        }
    }
}
