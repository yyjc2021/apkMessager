package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.neo.threadviewbannerentrypoint.KidThreadBannerNotificationsManager;
import com.facebook.messaging.threadview.notificationbanner.view.ThreadViewAggregatedNotificationView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Objects;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.6Vq */
/* loaded from: classes4.dex */
public final class C135206Vq {
    public C0X0 A00;
    public InterfaceC89984Hr A01;
    public InterstitialTriggerContext A02;
    public ThreadKey A03;
    public ThreadSummary A04;
    public boolean A05;
    public C6XI A06;
    public final Context A07;
    public final FbUserSession A08;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final C0M4 A0E;
    public final C0M4 A0G;
    public final C0M4 A0H;
    public final C0M4 A0I;
    public final InterfaceC187048r6 A0J;
    public final C135226Vs A0K;
    public final Set A0L;
    public final C0M4 A0D = new C271918d(68409);
    public final C0M4 A0F = new C271818c(16424);
    public final C0M4 A09 = new C271818c(147528);

    public C135206Vq(Context context, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6) {
        C271918d c271918d = new C271918d(131118);
        this.A0B = c271918d;
        this.A0E = new C271918d(68140);
        this.A0L = EnumSet.noneOf(EnumC135216Vr.class);
        this.A0K = new Object() { // from class: X.6Vs
            public C135226Vs() {
            }
        };
        this.A07 = context;
        C271918d c271918d2 = new C271918d(context, 66248);
        this.A0I = c271918d2;
        C271918d c271918d3 = new C271918d(context, 16686);
        this.A0A = c271918d3;
        C271918d c271918d4 = new C271918d(context, 49328);
        this.A0C = c271918d4;
        ((C135236Vt) c271918d4.get()).A01 = fbUserSession;
        this.A0H = new C271918d(68141);
        this.A08 = fbUserSession;
        C27801Bb c27801Bb = new C27801Bb(context, 49356);
        this.A0G = c27801Bb;
        this.A0J = interfaceC187048r6;
        A03(interfaceC187048r6);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        ((C40191pC) c271918d3.get()).A03 = mobileConfigUnsafeContext.Ac4(2342157052190728249L);
        C1F6 c1f6 = new C1F6();
        c1f6.A09((AnonymousClass482) c271918d4.get(), (AnonymousClass482) ((C6WT) c27801Bb.get()).A05.get());
        if (!mobileConfigUnsafeContext.Ac4(36314652862325387L)) {
            c1f6.A08(c271918d2.get());
        }
        ((C40191pC) c271918d3.get()).A06((AnonymousClass448) C272118f.A01(65803), c1f6.build());
        C40191pC c40191pC = (C40191pC) c271918d3.get();
        c40191pC.A08.add(new C44855L8r(this, 1));
        C6WT c6wt = (C6WT) c27801Bb.get();
        c6wt.A01 = this.A06;
        Iterator it = c6wt.A0C.iterator();
        while (it.hasNext()) {
            it.next();
        }
        ((C135316Wb) c271918d.get()).A03 = new C135376Wi(this);
    }

    public static void A00(ThreadKey threadKey, C135206Vq c135206Vq) {
        c135206Vq.A03 = threadKey;
        ((C472025r) ((C40261pM) c135206Vq.A0I.get()).A05.get()).A06 = ThreadKey.A0v(threadKey);
    }

    public static void A01(ThreadSummary threadSummary, C135206Vq c135206Vq) {
        User userA00;
        ThreadSummary threadSummary2 = c135206Vq.A04;
        if (threadSummary != threadSummary2) {
            boolean zEquals = false;
            if (threadSummary2 == null) {
                if (threadSummary == null) {
                    zEquals = true;
                }
            } else if (threadSummary != null) {
                zEquals = threadSummary2.A0i.equals(threadSummary.A0i);
            }
            boolean z = !zEquals;
            c135206Vq.A04 = threadSummary;
            if (threadSummary != null) {
                A00(threadSummary.A0i, c135206Vq);
            }
            C0M4 c0m4 = c135206Vq.A0G;
            if (c0m4 != null && c0m4.get() != null) {
                C6WT c6wt = (C6WT) c0m4.get();
                ThreadSummary threadSummary3 = c135206Vq.A04;
                c6wt.A00 = threadSummary3;
                if (z) {
                    C4LP c4lp = (C4LP) c6wt.A05.get();
                    c4lp.A00.A05(c4lp);
                    c6wt.A0A.clear();
                }
                for (KidThreadBannerNotificationsManager kidThreadBannerNotificationsManager : c6wt.A0C) {
                    if (threadSummary3 != null) {
                        ThreadKey threadKey = threadSummary3.A0i;
                        if (ThreadKey.A0q(threadKey)) {
                            FbUserSession fbUserSession = kidThreadBannerNotificationsManager.A07;
                            User user = null;
                            if (threadKey != null) {
                                long j = threadKey.A02;
                                if (j > 0 && (userA00 = ((C48332Ba) C1C7.A04(fbUserSession, 65744)).A00(UserKey.A00(Long.valueOf(j)))) != null && userA00.A2H) {
                                    user = userA00;
                                }
                            }
                            kidThreadBannerNotificationsManager.A02 = user;
                            if (user != null && user.A2H) {
                                KidThreadBannerNotificationsManager.A00(fbUserSession, kidThreadBannerNotificationsManager);
                            }
                        }
                    }
                }
            }
            C0M4 c0m42 = c135206Vq.A0C;
            if (c0m42 != null && c0m42.get() != null) {
                C135236Vt c135236Vt = (C135236Vt) c0m42.get();
                C0X0 c0x0 = c135206Vq.A00;
                c135236Vt.A00 = c0x0;
                c135236Vt.A0g.A00 = c0x0;
                c135236Vt.A0f.A00 = c0x0;
                ((C7LA) c135236Vt.A0V).A01 = c0x0;
                ((C7LA) c135236Vt.A0W).A01 = c0x0;
                ((C7LA) c135236Vt.A0X).A01 = c0x0;
                ((C6WP) c135236Vt.A0L.get()).A00 = c135236Vt.A00;
                C6WN c6wn = (C6WN) c135236Vt.A0J.get();
                C0X0 c0x02 = c135236Vt.A00;
                c6wn.A00 = c0x02;
                c135236Vt.A0Y.A00 = c0x02;
                c135236Vt.A0Z.A00 = c0x02;
                c135236Vt.A0a.A00 = c0x02;
                C135236Vt c135236Vt2 = (C135236Vt) c0m42.get();
                ThreadSummary threadSummary4 = c135206Vq.A04;
                c135236Vt2.A08 = threadSummary4;
                if (threadSummary4 != null) {
                    C6WK c6wk = (C6WK) c135236Vt2.A0I.get();
                    threadSummary4 = c135236Vt2.A08;
                    c6wk.A00 = String.valueOf(threadSummary4.A0i.A0w());
                }
                c135236Vt2.A0g.A01 = threadSummary4;
                c135236Vt2.A0f.A01 = threadSummary4;
                ((C7LA) c135236Vt2.A0V).A03 = threadSummary4;
                ((C7LA) c135236Vt2.A0W).A03 = threadSummary4;
                ((C7LA) c135236Vt2.A0X).A03 = threadSummary4;
                ((AbstractC46230LuO) c135236Vt2.A0c).A00 = threadSummary4;
                ((C6WM) c135236Vt2.A0H.get()).A00 = c135236Vt2.A08;
                C6WL c6wl = (C6WL) c135236Vt2.A0G.get();
                ThreadSummary threadSummary5 = c135236Vt2.A08;
                c6wl.A02 = threadSummary5;
                ((AbstractC46230LuO) c135236Vt2.A0e).A00 = threadSummary5;
                c135236Vt2.A0O.A00 = threadSummary5;
                c135236Vt2.A0P.A00 = threadSummary5;
                c135236Vt2.A0Q.A00 = threadSummary5;
                c135236Vt2.A0R.A00 = threadSummary5;
                ((C6WO) c135236Vt2.A0K.get()).A00 = c135236Vt2.A08;
                ((C6WP) c135236Vt2.A0L.get()).A01 = c135236Vt2.A08;
                C6WR c6wr = (C6WR) c135236Vt2.A0N.get();
                ThreadSummary threadSummary6 = c135236Vt2.A08;
                c6wr.A00 = threadSummary6;
                c135236Vt2.A0b.A00 = threadSummary6;
                C6WN c6wn2 = (C6WN) c135236Vt2.A0J.get();
                ThreadSummary threadSummary7 = c135236Vt2.A08;
                c6wn2.A02 = threadSummary7;
                C6W6 c6w6 = c135236Vt2.A0S.A02;
                if (c6w6 != null) {
                    c6w6.A00 = threadSummary7;
                }
                C6W6 c6w62 = c135236Vt2.A0U.A02;
                if (c6w62 != null) {
                    c6w62.A00 = threadSummary7;
                }
                C6W6 c6w63 = c135236Vt2.A0T.A02;
                if (c6w63 != null) {
                    c6w63.A00 = threadSummary7;
                }
                C6WQ c6wq = (C6WQ) c135236Vt2.A0M.get();
                ThreadSummary threadSummary8 = c135236Vt2.A08;
                c6wq.A00 = threadSummary8;
                c135236Vt2.A0Y.A01 = threadSummary8;
                c135236Vt2.A0Z.A01 = threadSummary8;
                c135236Vt2.A0a.A01 = threadSummary8;
                ThreadKey threadKey2 = c135206Vq.A03;
                if (threadKey2 != null && !threadKey2.A1L()) {
                    ((C135236Vt) c0m42.get()).A09 = ((C48332Ba) C1C7.A04(c135206Vq.A08, 65744)).A00(ThreadKey.A0R(c135206Vq.A03));
                }
                C135236Vt c135236Vt3 = (C135236Vt) c0m42.get();
                C182308i0 c182308i0 = new InterfaceC50419ORu() { // from class: X.8i0
                    public C182308i0() {
                    }
                };
                ((C7LA) c135236Vt3.A0V).A02 = c182308i0;
                ((C7LA) c135236Vt3.A0W).A02 = c182308i0;
                ((C135236Vt) c0m42.get()).A0A = AbstractC31971Xk.A00(c135206Vq.A07);
                ((C135236Vt) c0m42.get()).A09(c135206Vq.A08);
            }
            if (zEquals) {
                return;
            }
            A02(c135206Vq);
            c135206Vq.A02 = null;
        }
    }

    public static void A02(C135206Vq c135206Vq) {
        C0M4 c0m4 = c135206Vq.A0B;
        if (c0m4.get() != null) {
            C135316Wb c135316Wb = (C135316Wb) c0m4.get();
            if (c135316Wb.A01 != null) {
                c135316Wb.A00();
            }
        }
    }

    public void A03(InterfaceC187048r6 interfaceC187048r6) {
        C6WZ c6wz = (C6WZ) ((C6WT) this.A0G.get()).A05.get();
        InterfaceC187048r6 interfaceC187048r62 = this.A0J;
        c6wz.A02 = interfaceC187048r62;
        ThreadViewAggregatedNotificationView threadViewAggregatedNotificationView = c6wz.A05;
        if (threadViewAggregatedNotificationView != null) {
            threadViewAggregatedNotificationView.D5T(interfaceC187048r62);
        }
        C135236Vt c135236Vt = (C135236Vt) this.A0C.get();
        FbUserSession fbUserSession = this.A08;
        c135236Vt.A07 = interfaceC187048r6;
        LithoView lithoView = c135236Vt.A06;
        if (lithoView != null) {
            lithoView.A10(C135236Vt.A01(fbUserSession, lithoView.A0A, c135236Vt));
        }
        MigColorScheme migColorSchemeA02 = ((C135306Wa) AbstractC272018e.A05(68314)).A02(interfaceC187048r6);
        C40261pM c40261pM = (C40261pM) this.A0I.get();
        if (!Objects.equal(c40261pM.A0E, migColorSchemeA02)) {
            c40261pM.A0E = migColorSchemeA02;
            if (c40261pM.A03 != null) {
                C40261pM.A01(fbUserSession, c40261pM, false);
            }
        }
        C0M4 c0m4 = this.A0B;
        if (c0m4.get() != null) {
            ((C135316Wb) c0m4.get()).A02 = migColorSchemeA02;
        }
    }

    public void A04(C6XI c6xi) {
        this.A06 = c6xi;
        C6WT c6wt = (C6WT) this.A0G.get();
        c6wt.A01 = c6xi;
        Iterator it = c6wt.A0C.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    public void A05(EnumC135216Vr enumC135216Vr, boolean z) {
        Set set = this.A0L;
        boolean zIsEmpty = set.isEmpty();
        if (z) {
            set.remove(enumC135216Vr);
        } else {
            set.add(enumC135216Vr);
        }
        boolean zIsEmpty2 = set.isEmpty();
        if (zIsEmpty != zIsEmpty2) {
            ((C40191pC) this.A0A.get()).A07(zIsEmpty2);
            if (zIsEmpty2) {
                return;
            }
            A02(this);
        }
    }
}
