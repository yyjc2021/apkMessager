package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.threadviewbutton.plugins.notificationcontrol.implementation.NotificationControlButton;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.titlebarbutton.options.ThreadedRepliesTitleBarOptionsButtonImpl;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.titlebarbutton.subthreadlistbutton.SubThreadListButton;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.entrypoint.TASEntrypointButton;
import com.facebook.messaging.payments.p2m.qrscanner.QRScannerFragment;
import com.facebook.messaging.payments.plugins.core.qrscannerbutton.ThreadViewTitleBarQRScannerButtonImplementation;
import com.facebook.messaging.rtc.plugins.threadviewbutton.callrequest.implementation.BICCallRequestButton;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.94H */
/* loaded from: classes5.dex */
public final class C94H implements S2B {

    /* renamed from: $t */
    public final int f645$t;
    public final Object A00;

    public C94H(Object obj, int i) {
        this.f645$t = i;
        this.A00 = obj;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        String str;
        ThreadKey threadKey;
        EA0 ea0;
        int i;
        String strA0g;
        ThreadSummary threadSummary;
        String strA0t;
        long j;
        ThreadKey threadKey2;
        switch (this.f645$t) {
            case 0:
                C24750yX.A0G(view, 0);
                NotificationControlButton notificationControlButton = (NotificationControlButton) this.A00;
                FbUserSession fbUserSession = notificationControlButton.A02;
                C60U c60u = notificationControlButton.A09;
                ThreadSummary threadSummary2 = c60u.A03;
                if (threadSummary2 != null) {
                    NotificationSetting notificationSettingB2U = threadSummary2.B2U();
                    boolean zA02 = notificationSettingB2U != null ? notificationSettingB2U.A02() : true;
                    ThreadKey threadKey3 = notificationControlButton.A08;
                    if (!threadKey3.A1I()) {
                        ((GC4) C273418w.A0D(notificationControlButton.A04)).A00(notificationControlButton.A00, fbUserSession, AbstractC44921yC.A00(view), threadKey3, c60u, notificationControlButton.A0A, notificationControlButton.A0C, 1009, true);
                        C22724AqU c22724AqU = (C22724AqU) C273418w.A0D(notificationControlButton.A03);
                        ThreadKey threadKey4 = threadSummary2.A0g;
                        if (threadKey4 == null || (strA0g = C18O.A0g(threadKey4)) == null) {
                            strA0g = "";
                        }
                        c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, strA0g, null, C18O.A0g(threadSummary2.A0i), null, "thread", "thread_view", C18M.A00(222), null, null, null));
                        return;
                    }
                    if (!zA02) {
                        ((C4HN) C273418w.A0D(notificationControlButton.A06)).DGi(fbUserSession, threadSummary2.A0c, threadKey3, FL9.A06, null, null);
                        return;
                    }
                    ThreadKey threadKey5 = threadSummary2.A0g;
                    if (threadKey5 != null) {
                        Context context = notificationControlButton.A00;
                        ((C4HN) C273418w.A0D(notificationControlButton.A06)).AM1(threadSummary2.A0c, threadKey3, FL9.A09, EnumC32452FKu.A03, ((C135306Wa) C273418w.A0D(notificationControlButton.A07)).A01(context, fbUserSession, threadSummary2), ((C40321pS) AbstractC272018e.A07(context, 16689)).A02(C2PZ.A00(threadKey5)).A02() ^ true ? C18N.A0t(context, 2132033630) : null, null, null).A0x(notificationControlButton.A01, "notification_control_button");
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ThreadedRepliesTitleBarOptionsButtonImpl threadedRepliesTitleBarOptionsButtonImpl = (ThreadedRepliesTitleBarOptionsButtonImpl) this.A00;
                if (view == null || (threadSummary = threadedRepliesTitleBarOptionsButtonImpl.A03.A03) == null) {
                    return;
                }
                AbstractC272018e.A05(147657);
                MigColorScheme migColorScheme = threadedRepliesTitleBarOptionsButtonImpl.A05.A0E;
                C24750yX.A0C(migColorScheme);
                TA0 ta0 = (TA0) C1Y5.A00("com_facebook_messaging_communitymessaging_threadedreplies_plugins_interfaces_titlebaroptionsmenuitem_ThreadedRepliesTitleBarOptionsMenuItemInterfaceSpec", "All", new Object[]{threadedRepliesTitleBarOptionsButtonImpl.A00, threadSummary, threadedRepliesTitleBarOptionsButtonImpl.A01, threadedRepliesTitleBarOptionsButtonImpl.A07, threadedRepliesTitleBarOptionsButtonImpl.A04, threadedRepliesTitleBarOptionsButtonImpl.A06, threadedRepliesTitleBarOptionsButtonImpl.A02});
                C57236SjN c57236SjN = new C57236SjN();
                c57236SjN.A00 = ta0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Context context2 = view.getContext();
                EOX eoxA01 = ((GQ3) AbstractC272018e.A05(68400)).A01(view, migColorScheme);
                C24750yX.A0F(context2);
                for (int i2 : c57236SjN.A00()) {
                    TRt tRt = c57236SjN.A00.A00;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = tRt.A09;
                    c1ye.A05("messaging.communitymessaging.threadedreplies.titlebaroptionsmenuitem.ThreadedRepliesTitleBarOptionsMenuItemInterfaceSpec", "getLabel");
                    if (i2 == 1) {
                        try {
                            if (TRt.A00(tRt)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04(AbstractC56223RyW.A00(176), "getLabel");
                                try {
                                    try {
                                        strA0t = C18N.A0t(tRt.A05.A00, 2132021600);
                                        j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                        c1ye.A00();
                                        eoxA01.A04.add(0, i2, 0, strA0t);
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                        } finally {
                            c1ye.A00();
                        }
                    } else if (i2 == 2) {
                        if (TRt.A01(tRt)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04(AbstractC56223RyW.A00(177), "getLabel");
                            strA0t = C18N.A0t(tRt.A06.A00, 2132031630);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            eoxA01.A04.add(0, i2, 0, strA0t);
                        }
                    } else if (i2 == 3 && TRt.A02(tRt)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04(AbstractC56223RyW.A00(178), "getLabel");
                        Context context3 = tRt.A07.A00;
                        strA0t = context3.getString(2132031631, context3.getString(2132022450));
                        C24750yX.A0C(strA0t);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                        c1ye.A00();
                        eoxA01.A04.add(0, i2, 0, strA0t);
                    }
                }
                eoxA01.A01 = new TYB(c57236SjN, 1);
                eoxA01.A01();
                return;
            case 2:
                C24750yX.A0G(view, 0);
                SubThreadListButton subThreadListButton = (SubThreadListButton) this.A00;
                C60U c60u2 = subThreadListButton.A03;
                ThreadSummary threadSummary3 = c60u2.A03;
                if (threadSummary3 == null || (threadKey2 = threadSummary3.A0i) == null) {
                    return;
                }
                FbUserSession fbUserSession2 = subThreadListButton.A01;
                ((Cw1) AbstractC29061Hl.A06(fbUserSession2, 82791)).A01(C0RG.A00, threadKey2.A04);
                ((GC4) C273418w.A0D(subThreadListButton.A02)).A00(subThreadListButton.A00, fbUserSession2, AbstractC44921yC.A00(view), threadKey2, c60u2, subThreadListButton.A04, subThreadListButton.A06, 1022, true);
                return;
            case 3:
                TASEntrypointButton tASEntrypointButton = (TASEntrypointButton) this.A00;
                C182928jD c182928jD = (C182928jD) C273418w.A0D(tASEntrypointButton.A04);
                ThreadKey threadKey6 = tASEntrypointButton.A06;
                String strValueOf = String.valueOf(threadKey6.A05);
                String strA0q = AbstractC165617oR.A0q(threadKey6.A02);
                C24750yX.A0G(strA0q, 2);
                C182928jD.A00(EnumC182938jE.CLICK, EnumC182948jF.ENTRYPOINT, c182928jD, strValueOf, strA0q);
                ((C41H) C273418w.A0D(tASEntrypointButton.A03)).A00(tASEntrypointButton.A00, tASEntrypointButton.A01, threadKey6, "chat_header");
                return;
            case 4:
                C24750yX.A0G(view, 0);
                ThreadViewTitleBarQRScannerButtonImplementation threadViewTitleBarQRScannerButtonImplementation = (ThreadViewTitleBarQRScannerButtonImplementation) this.A00;
                FbUserSession fbUserSession3 = threadViewTitleBarQRScannerButtonImplementation.A01;
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                C60U c60u3 = threadViewTitleBarQRScannerButtonImplementation.A04;
                User user = (User) c60u3.A06.A02("otherUser", null);
                Long lValueOf = null;
                if (user == null || (str = user.A17) == null) {
                    throw C18N.A0j();
                }
                ThreadSummary threadSummary4 = c60u3.A03;
                if (threadSummary4 != null && (threadKey = threadSummary4.A0i) != null) {
                    lValueOf = Long.valueOf(threadKey.A05);
                }
                Map mapA0x = C18O.A0x("page_id", str);
                ((C48662NFe) C273418w.A0D(threadViewTitleBarQRScannerButtonImplementation.A03)).A01(null, MKV.QR_SCAN_ICON, FOL.A02, MKQ.SCAN_TO_PAY, EnumC46657MKj.A01, fbUserSession3, C18O.A0c(str), lValueOf, null, null, C05A.A0E());
                C6HV c6hv = C6HV.A0b;
                C24750yX.A0G(interfaceC875145mA00, 1);
                QRScannerFragment qRScannerFragment = new QRScannerFragment();
                qRScannerFragment.A01 = c6hv;
                qRScannerFragment.A02 = mapA0x;
                interfaceC875145mA00.DA6(qRScannerFragment, C0RG.A0j, "QrScannerFragment");
                return;
            case 5:
                BICCallRequestButton bICCallRequestButton = (BICCallRequestButton) this.A00;
                C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                ThreadKey threadKey7 = bICCallRequestButton.A04;
                String strValueOf2 = String.valueOf(threadKey7 != null ? Long.valueOf(threadKey7.A05) : null);
                if (strValueOf2 == null) {
                    throw AnonymousClass001.A0P("viewerUserId should not be null");
                }
                String strValueOf3 = String.valueOf(threadKey7 != null ? Long.valueOf(threadKey7.A02) : null);
                if (strValueOf3 == null) {
                    throw AnonymousClass001.A0P("otherUserId should not be null");
                }
                N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.ctx.gbg.bic_request_calling_optin");
                n3iA0D.A02("page_id", strValueOf2);
                n3iA0D.A02("user_id", strValueOf3);
                c44827L7jA06.A0A(bICCallRequestButton.A00, bICCallRequestButton.A01, new MSGBloksBottomSheetBehavior(true, true, true), null, n3iA0D.A00(), 20, 25);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1026));
                if (c62112rgA0A.isSampled()) {
                    try {
                        AbstractC76803hP.A0T(c62112rgA0A, strValueOf2, "page_id");
                        AbstractC76803hP.A0T(c62112rgA0A, strValueOf3, "user_id");
                        c62112rgA0A.Beo();
                        return;
                    } catch (NumberFormatException e2) {
                        C18960nH.A0N("BICCallRequestButton", "logClickEvent failed with exception! pageId:%s userId:%s Exception:%s", strValueOf2, strValueOf3, e2.getMessage());
                        return;
                    }
                }
                return;
            case 6:
                C24750yX.A0G(view, 0);
                ea0 = (EA0) this.A00;
                i = 16;
                break;
            case 7:
                C24750yX.A0G(view, 0);
                ea0 = (EA0) this.A00;
                i = 25;
                break;
            default:
                ((C141416jX) this.A00).A00();
                return;
        }
        ea0.BsJ(view, null, i);
    }
}
