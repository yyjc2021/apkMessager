package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.SingletonImmutableSet;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5Vq */
/* loaded from: classes4.dex */
public final class C5Vq {
    public static final ImmutableSet A0C = new SingletonImmutableSet("com.facebook.orca.chatheads.ACTION_OPEN_CHAT_HEAD");
    public boolean A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final Context A09;
    public final C1ZI A0A;
    public final Class A0B;

    public C5Vq() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A09 = contextA00;
        this.A06 = C273518x.A00(66011);
        this.A01 = C273518x.A00(147528);
        this.A07 = C273518x.A00(131141);
        this.A05 = C273518x.A00(65727);
        this.A03 = C273518x.A00(163873);
        this.A04 = C273518x.A00(68682);
        this.A08 = C273518x.A00(65777);
        this.A0B = (Class) AbstractC272018e.A05(66040);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A02 = C273318u.A01(contextA002, 67037);
        this.A0A = ((C1ZH) new C271818c(16645).get()).A00("notification_instance");
    }

    @NeverInline
    public static final Intent A00(C5Vq c5Vq, String str) {
        Intent intent = new Intent(c5Vq.A09, (Class<?>) c5Vq.A0B);
        intent.setAction(str);
        return intent;
    }

    public static final void A01(Intent intent, FbUserSession fbUserSession, C5Vq c5Vq) {
        if (c5Vq.A07.A00.get() == C02P.A0Q) {
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            C24750yX.A0C(contextA00);
            if (((Boolean) AbstractC272018e.A07(contextA00, 98399)).booleanValue() && ((L77) c5Vq.A08.A00.get()).A0B() && !((C48202Ak) c5Vq.A02.A00.get()).A01()) {
                intent.putExtra("com.facebook.orca.chatheads.EXTRA_LOGGED_IN_USER_ID", ((FbUserSessionImpl) ((C19p) c5Vq.A06.A00.get()).A02()).A00);
                boolean zContains = A0C.contains(intent.getAction());
                C875645t c875645t = (C875645t) c5Vq.A03.A00.get();
                c875645t.A04(AbstractC90444Ka.A00);
                C23962BSz c23962BSz = C44V.A00;
                C24750yX.A0G(c23962BSz, 1);
                C875645t.A01(c875645t, c23962BSz.A00, String.valueOf(zContains));
                if (!zContains || c5Vq.A00) {
                    A02(intent, c5Vq);
                    return;
                } else {
                    ((InterfaceC88614Az) C273418w.A0D(c5Vq.A01)).DDo(C0RG.A0C, C0RG.A01, new RunnableC36060HDc(intent, fbUserSession, c5Vq), "ChatHeadsInitializer initAfterUiIdle");
                    return;
                }
            }
        }
        c5Vq.A0A.Bet("chat_head", "Not sending intent");
    }

    public static final void A02(Intent intent, C5Vq c5Vq) {
        try {
            ((C5Uq) c5Vq.A04.A00.get()).A00(c5Vq.A09, intent);
        } catch (SecurityException e) {
            C273418w.A06(c5Vq.A05).softReport("ChatHeadsIntentDispatcher", e);
        }
    }

    public final void A03(FbUserSession fbUserSession, ThreadKey threadKey, MessageDeepLinkInfo messageDeepLinkInfo, EnumC28021Bz enumC28021Bz, String str, boolean z, boolean z2) {
        C24750yX.A0G(threadKey, 1);
        Intent intentA00 = A00(this, "com.facebook.orca.chatheads.ACTION_OPEN_CHAT_HEAD");
        intentA00.putExtra("com.facebook.orca.chatheads.EXTRA_INTERNAL_THREAD_KEY", threadKey);
        intentA00.putExtra("com.facebook.orca.chatheads.EXTRA_REASON", str);
        if (enumC28021Bz == null) {
            enumC28021Bz = EnumC28021Bz.A1r;
        }
        intentA00.putExtra("extra_thread_view_source", enumC28021Bz);
        intentA00.putExtra(AnonymousClass000.A00(70), messageDeepLinkInfo);
        intentA00.putExtra("extra_msplit_not_consented", z2);
        ECm eCm = new ECm();
        eCm.A0N = z;
        intentA00.putExtra(AnonymousClass000.A00(327), eCm.A00());
        A01(intentA00, fbUserSession, this);
    }

    @NeverInline
    public final void A04(FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        Intent intentA00 = A00(this, "com.facebook.orca.chatheads.ACTION_REMOVE_CHAT_HEAD");
        intentA00.putExtra(ECE.A00(145), threadKey.toString());
        intentA00.putExtra("com.facebook.orca.chatheads.EXTRA_REASON", str);
        A01(intentA00, fbUserSession, this);
    }
}
