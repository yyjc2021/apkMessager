package p000X;

import android.content.Context;
import com.facebook.messaging.chatheads.view.ChatHeadsFullView;
import com.facebook.messaging.friending.plugins.friendaccept.jewel.actionhandler.FriendAcceptedJewelActionHandler;
import com.facebook.messaging.friending.plugins.friendremove.jewel.actionhandler.FriendRemovedJewelActionHandler;
import com.facebook.messaging.inbox.jewel.plugins.birthday.actionhandler.BirthdayJewelActionHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.newfriendbump.plugins.jewel.actionhandler.NewFriendBumpJewelActionHandler;
import com.facebook.messaging.notify.replyreminder.plugins.jewel.actionhandler.E2eeMessageReminderJewelActionHandler;
import com.facebook.messaging.rtc.plugins.missedcall.actionhandler.E2eeMissedCallJewelActionHandler;
import com.facebook.messaging.rtc.plugins.ommissedcall.actionhandler.OmMissedCallJewelActionHandler;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.papaya.client.platform.PlatformRichJobSchedulingGuard;
import com.facebook.user.model.User;
import com.facebook.zero.common.zerobalance.ZeroBalanceUrlConfig;
import com.facebook.zero.zerobalance.ping.ZeroBalancePingController;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CancellationException;

/* loaded from: classes11.dex */
public final class S1W implements C4LW {

    /* renamed from: $t */
    public final int f3309$t;
    public final Object A00;

    public S1W(Object obj, int i) {
        this.f3309$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        Context context;
        C0NH c0nh;
        String str;
        String str2;
        switch (this.f3309$t) {
            case 0:
                C56628SMg c56628SMg = (C56628SMg) this.A00;
                c56628SMg.A05 = null;
                if (!(th instanceof CancellationException)) {
                    c0nh = c56628SMg.A0F;
                    str = "ChatHeadTextBubbleView";
                    str2 = "handleTimeout onFailure";
                    c0nh.softReport(str, str2, th);
                    break;
                }
                break;
            case 1:
                C18960nH.A0I("ManageMessagesFragmentPresenter", "Failed to get user from repository", th);
                break;
            case 2:
                if (!(th instanceof CancellationException)) {
                    C56319S0n c56319S0n = (C56319S0n) this.A00;
                    int i = C56319S0n.A1m;
                    c0nh = c56319S0n.A0T;
                    str = "ChatHeadWindowManager";
                    str2 = "Failed hiding all chat heads windows";
                    c0nh.softReport(str, str2, th);
                    break;
                }
                break;
            case 3:
                if (!(th instanceof CancellationException)) {
                    C56319S0n c56319S0n2 = (C56319S0n) this.A00;
                    int i2 = C56319S0n.A1m;
                    c0nh = c56319S0n2.A0T;
                    str = "ChatHeadWindowManager";
                    str2 = "Got exception opening chat head popup ChatThreadView";
                    c0nh.softReport(str, str2, th);
                    break;
                }
                break;
            case 4:
                if (!(th instanceof CancellationException)) {
                    C56319S0n c56319S0n3 = (C56319S0n) this.A00;
                    int i3 = C56319S0n.A1m;
                    c0nh = c56319S0n3.A0T;
                    str = "ChatHeadWindowManager";
                    str2 = "hidden future in onDismissedAll failed";
                    c0nh.softReport(str, str2, th);
                    break;
                }
                break;
            case 6:
                C18960nH.A0H("ChatHeadInboxButtonView", "Failed to fetch QP", th);
                break;
            case 7:
                context = ((FriendAcceptedJewelActionHandler) this.A00).A00;
                AbstractC47201MeA.A00(context);
                break;
            case 8:
                context = ((FriendRemovedJewelActionHandler) this.A00).A00;
                AbstractC47201MeA.A00(context);
                break;
            case 9:
                context = ((BirthdayJewelActionHandler) this.A00).A00;
                AbstractC47201MeA.A00(context);
                break;
            case 10:
                ((C56337S1g) this.A00).A0A = C112275Ns.A00;
                break;
            case 11:
                context = ((NewFriendBumpJewelActionHandler) this.A00).A00;
                AbstractC47201MeA.A00(context);
                break;
            case 12:
                context = ((E2eeMessageReminderJewelActionHandler) this.A00).A00;
                AbstractC47201MeA.A00(context);
                break;
            case 13:
                context = ((E2eeMissedCallJewelActionHandler) this.A00).A00;
                AbstractC47201MeA.A00(context);
                break;
            case 14:
                context = ((OmMissedCallJewelActionHandler) this.A00).A00;
                AbstractC47201MeA.A00(context);
                break;
            case 16:
                ((PlatformRichJobSchedulingGuard) this.A00).A01();
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ThreadKey threadKeyA0V;
        C27620Cyl c27620Cyl;
        Object obj2;
        switch (this.f3309$t) {
            case 0:
                C56628SMg c56628SMg = (C56628SMg) this.A00;
                c56628SMg.A05 = null;
                C58329TAd c58329TAd = c56628SMg.A04;
                if (c58329TAd != null) {
                    C56319S0n.A0f(c58329TAd.A00, 0);
                    return;
                }
                return;
            case 1:
                User user = (User) obj;
                if (user != null) {
                    ((C57185SiF) this.A00).A02.A0J(user);
                    return;
                }
                return;
            case 2:
                C56319S0n c56319S0n = (C56319S0n) this.A00;
                c56319S0n.A1h = true;
                C56319S0n.A0d(c56319S0n);
                return;
            case 3:
                return;
            case 4:
                C56319S0n c56319S0n2 = (C56319S0n) this.A00;
                int i = C56319S0n.A1m;
                if ((!c56319S0n2.A19.A04.isEmpty()) || c56319S0n2.A17 == null) {
                    return;
                }
                if (!c56319S0n2.A1e) {
                    c56319S0n2.A1D();
                }
                c56319S0n2.A17.A01();
                return;
            case 5:
                ((ChatHeadsFullView) this.A00).A0M.setVisibility(8);
                return;
            case 6:
                if (obj != null) {
                    C56335S1e c56335S1e = (C56335S1e) this.A00;
                    c56335S1e.A07 = true;
                    c56335S1e.A0X();
                    return;
                }
                return;
            case 7:
                threadKeyA0V = AbstractC22356AkH.A0V(obj);
                c27620Cyl = ((FriendAcceptedJewelActionHandler) this.A00).A04;
                break;
            case 8:
                threadKeyA0V = AbstractC22356AkH.A0V(obj);
                c27620Cyl = ((FriendRemovedJewelActionHandler) this.A00).A04;
                break;
            case 9:
                threadKeyA0V = AbstractC22356AkH.A0V(obj);
                c27620Cyl = ((BirthdayJewelActionHandler) this.A00).A04;
                break;
            case 10:
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                C56337S1g c56337S1g = (C56337S1g) this.A00;
                InterfaceC163977lN interfaceC163977lNA00 = C56337S1g.A00(c56337S1g, (User) obj);
                c56337S1g.A0A = interfaceC163977lNA00;
                if (c56337S1g.A0B) {
                    interfaceC163977lNA00.A6p(c56337S1g.A04);
                    return;
                }
                return;
            case 11:
                threadKeyA0V = AbstractC22356AkH.A0V(obj);
                c27620Cyl = ((NewFriendBumpJewelActionHandler) this.A00).A04;
                break;
            case 12:
                threadKeyA0V = AbstractC22356AkH.A0V(obj);
                c27620Cyl = ((E2eeMessageReminderJewelActionHandler) this.A00).A04;
                break;
            case 13:
                threadKeyA0V = AbstractC22356AkH.A0V(obj);
                c27620Cyl = ((E2eeMissedCallJewelActionHandler) this.A00).A04;
                break;
            case 14:
                threadKeyA0V = AbstractC22356AkH.A0V(obj);
                c27620Cyl = ((OmMissedCallJewelActionHandler) this.A00).A04;
                break;
            case 15:
                long jA09 = AbstractC93754aD.A09((Number) obj);
                C119605kR c119605kR = (C119605kR) this.A00;
                C48c c48cA0A = C273418w.A0A(c119605kR.A01);
                c48cA0A.CkB(AbstractC462821t.A01((C462721s) C273418w.A0D(c119605kR.A03), C1DM.A7A), jA09);
                c48cA0A.commitImmediately();
                return;
            case 16:
                ((PlatformRichJobSchedulingGuard) this.A00).A01();
                return;
            default:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null || (obj2 = abstractC1519679d.A03) == null) {
                    return;
                }
                HT4 ht4 = (HT4) obj2;
                if (ht4.A0O(C56538SDc.class, 423024264) == null || ((HT4) ht4.A0O(C56538SDc.class, 423024264)).A0L(480327690, C56541SDf.class, -2050210974) == null) {
                    return;
                }
                C56541SDf c56541SDf = (C56541SDf) ((HT4) ht4.A0O(C56538SDc.class, 423024264)).A0L(480327690, C56541SDf.class, -2050210974);
                ZeroBalanceUrlConfig zeroBalanceUrlConfig = new ZeroBalanceUrlConfig();
                zeroBalanceUrlConfig.mPingTimeoutSeconds = c56541SDf.getIntValue(-1445592876);
                zeroBalanceUrlConfig.mTimeoutTotalFreePingsRetries = c56541SDf.getIntValue(816941486);
                zeroBalanceUrlConfig.mTimeoutTotalPaidPingsRetries = c56541SDf.getIntValue(-1349997042);
                zeroBalanceUrlConfig.mTimeoutTotalExternalPingsRetries = c56541SDf.getIntValue(720953421);
                zeroBalanceUrlConfig.mRedirectTotalPingRetries = c56541SDf.getIntValue(2059052503);
                zeroBalanceUrlConfig.mZbDisableInterval = zeroBalanceUrlConfig.mZbDisableInterval;
                if (c56541SDf.A0x() != null) {
                    String strA0t = AbstractC165647oU.A0K(c56541SDf.A0x(), C56539SDd.class, 2051881282, 109653389).A0t(-1538001636);
                    if (strA0t != null) {
                        zeroBalanceUrlConfig.mTimeoutFreeUrl = strA0t;
                    }
                    String strA0t2 = AbstractC165647oU.A0K(c56541SDf.A0x(), C56539SDd.class, 2051881282, 109653389).A0t(916132220);
                    if (strA0t2 != null) {
                        zeroBalanceUrlConfig.mTimeoutPaidUrl = strA0t2;
                    }
                    String strA0t3 = AbstractC165647oU.A0K(c56541SDf.A0x(), C56539SDd.class, 2051881282, 109653389).A0t(-1385596165);
                    if (strA0t3 != null) {
                        zeroBalanceUrlConfig.mTimeoutExternalUrl = strA0t3;
                    }
                }
                if (c56541SDf.A0w() != null) {
                    String strA0t4 = AbstractC165647oU.A0K(c56541SDf.A0w(), C56539SDd.class, 2051881282, 109653389).A0t(-1538001636);
                    if (strA0t4 != null) {
                        zeroBalanceUrlConfig.mRedirectedFreeUrl = strA0t4;
                    }
                    String strA0t5 = AbstractC165647oU.A0K(c56541SDf.A0w(), C56539SDd.class, 2051881282, 109653389).A0t(916132220);
                    if (strA0t5 != null) {
                        zeroBalanceUrlConfig.mRedirectedPaidUrl = strA0t5;
                    }
                    String strA0t6 = AbstractC165647oU.A0K(c56541SDf.A0w(), C56539SDd.class, 2051881282, 109653389).A0t(-1385596165);
                    if (strA0t6 != null) {
                        zeroBalanceUrlConfig.mRedirectedExternalUrl = strA0t6;
                    }
                }
                JSF jsf = (JSF) this.A00;
                try {
                    String strA0T = C37991kY.A00().A0T(zeroBalanceUrlConfig);
                    C48c c48cA0V = C18P.A0V(jsf.A01);
                    c48cA0V.CkF((C28051Cd) C18O.A0N().A0e.getValue(), strA0T);
                    c48cA0V.commit();
                } catch (IOException unused) {
                }
                Iterator it = jsf.A02.iterator();
                while (it.hasNext()) {
                    ZeroBalancePingController zeroBalancePingController = ((C40703JOv) it.next()).A00;
                    THF thfA00 = ZeroBalancePingController.A00(zeroBalancePingController);
                    synchronized (thfA00.A09) {
                        if (thfA00.A05) {
                            thfA00.A00 = thfA00.A01;
                            C59352Tmo c59352Tmo = thfA00.A03;
                            c59352Tmo.getClass();
                            Iterator itA0u = C18O.A0u(c59352Tmo.A09);
                            while (itA0u.hasNext()) {
                                TMh tMh = (TMh) itA0u.next();
                                tMh.A02.remove(c59352Tmo);
                                ListenableFuture listenableFuture = tMh.A00;
                                if (listenableFuture != null) {
                                    listenableFuture.cancel(false);
                                }
                            }
                            thfA00.A02(thfA00.A02);
                        }
                    }
                    zeroBalancePingController.A07("configs_fetch");
                    it.remove();
                }
                return;
        }
        C141006ie c141006ie = new C141006ie();
        c141006ie.A08 = threadKeyA0V;
        c141006ie.A02(EnumC28021Bz.A1P);
        c27620Cyl.A00(new ThreadViewParams(c141006ie));
    }
}
