package p000X;

import android.content.Context;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.chatheads.interstitialnux.ChatHeadsInterstitialNuxFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.2Aj */
/* loaded from: classes2.dex */
public final class C48192Aj {
    public Runnable A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05 = C273518x.A00(66042);
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final Context A09;

    public C48192Aj() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A09 = contextA00;
        this.A06 = C273318u.A00(82421);
        this.A07 = C273518x.A00(65777);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A04 = C273318u.A01(contextA002, 100091);
        Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA003);
        this.A03 = C273318u.A01(contextA003, 67037);
        Context contextA004 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA004);
        this.A08 = C273318u.A01(contextA004, 67053);
        this.A02 = C273518x.A00(82905);
        this.A01 = C273518x.A00(67647);
    }

    public static final void A00(C0X0 c0x0) {
        if (c0x0 != null) {
            new ChatHeadsInterstitialNuxFragment().A0x(c0x0, "chat_heads_interstitial_tag");
        }
    }

    public static final void A01(FbUserSession fbUserSession, C48192Aj c48192Aj) {
        ((C461120t) C273418w.A0D(c48192Aj.A01)).A01();
        C5Vq c5Vq = (C5Vq) C273418w.A0D(c48192Aj.A05);
        C5Vq.A01(C5Vq.A00(c5Vq, AnonymousClass000.A00(220)), fbUserSession, c5Vq);
    }

    public static final void A02(FbUserSession fbUserSession, C48192Aj c48192Aj, ThreadSummary threadSummary) {
        String strA00 = AnonymousClass000.A00(225);
        C27427Cuu c27427Cuu = (C27427Cuu) C273418w.A0D(c48192Aj.A06);
        Context context = c48192Aj.A09;
        c27427Cuu.A00(context);
        if (Build.VERSION.SDK_INT >= 30 && ((C48202Ak) C273418w.A0D(c48192Aj.A03)).A01()) {
            ((C34442GSc) C273418w.A0D(c48192Aj.A04)).A06(context, fbUserSession, threadSummary);
            return;
        }
        ((C461120t) C273418w.A0D(c48192Aj.A01)).A01();
        C5Vq c5Vq = (C5Vq) C273418w.A0D(c48192Aj.A05);
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        c5Vq.A03(fbUserSession, threadKey, null, null, strA00, false, AbstractC125395vI.A04(threadSummary, threadSummary.A1r));
    }

    public static final boolean A03(C48192Aj c48192Aj) {
        C0M4 c0m4 = c48192Aj.A03.A00;
        if (((C48202Ak) c0m4.get()).A01() || !((L77) c48192Aj.A07.A00.get()).A0B()) {
            return ((C48202Ak) c0m4.get()).A01() && ((C40331pT) c48192Aj.A08.A00.get()).A02();
        }
        return true;
    }

    public final void A04(C0X0 c0x0, final FbUserSession fbUserSession, final ThreadSummary threadSummary) {
        if (A03(this)) {
            A02(fbUserSession, this, threadSummary);
            return;
        }
        this.A00 = new Runnable() { // from class: X.3Yv
            public static final String __redex_internal_original_name = "ChatHeadsOpenHelper$openChatHead$1";

            @Override // java.lang.Runnable
            public final void run() {
                C48192Aj.A02(fbUserSession, this, threadSummary);
            }
        };
        if (!((C48202Ak) C273418w.A0D(this.A03)).A01()) {
            A00(c0x0);
            return;
        }
        boolean zA03 = ((C40331pT) C273418w.A0D(this.A08)).A03();
        C273418w.A0G(this.A02);
        Context context = this.A09;
        if (zA03) {
            GLY.A00(context, c0x0);
        } else {
            GLY.A01(context, c0x0);
        }
    }
}
