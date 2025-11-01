package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.enforcementfairness.bottomsheet.takedown.thread.groupthread.GroupThreadLimitWarningBottomSheetFragment;
import com.facebook.messaging.wellbeing.enforcementfairness.plugins.takedown.thread.channel.BroadcastChannelTakeDownWarningDialogImplementation;
import com.facebook.messaging.wellbeing.enforcementfairness.plugins.takedown.thread.community.CommunityThreadTakeDownWarningDialogImplementation;
import com.facebook.messaging.wellbeing.enforcementfairness.plugins.takedown.thread.groupthread.GroupThreadLimitWarningDialogImplementation;
import com.facebook.messaging.wellbeing.selfremediation.plugins.threadwarning.warningcard.GroupThreadWarningCardImplementation;
import com.facebook.messaging.wellbeing.selfremediation.threadwarning.GroupThreadWarningCardFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.quicklog.reliability.UserFlowConfig;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.GtY */
/* loaded from: classes7.dex */
public final class C35509GtY implements InterfaceC93394Yz {
    public C33950Fyj A00;

    public static final void A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0G(fbUserSession, 0);
        C02M.A05("ThreadWarningLauncher.showOnOpenThreadFromChatHead", 1389167776);
        try {
            C461721e c461721e = (C461721e) C272118f.A01(98532);
            C5Vq c5Vq = (C5Vq) C272118f.A01(66042);
            c461721e.A00(threadSummary, 4);
            C5Vq.A01(C5Vq.A00(c5Vq, AnonymousClass000.A00(62)), fbUserSession, c5Vq);
            C02M.A00(1127250258);
        } catch (Throwable th) {
            C02M.A00(1819476657);
            throw th;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:171:0x017b. Please report as an issue. */
    public final void A01(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, int i) {
        GQJ gqj;
        FOV fov;
        GroupThreadLimitWarningBottomSheetFragment groupThreadLimitWarningBottomSheetFragment;
        StringBuilder sbA0k;
        String strA00;
        GroupThreadWarningCardFragment groupThreadWarningCardFragment;
        boolean zA0V = C24750yX.A0V(context, threadSummary);
        C24750yX.A0G(c0x0, 2);
        C24750yX.A0G(fbUserSession, 4);
        C02M.A05("ThreadWarningLauncher.show", 1824512443);
        try {
            C33950Fyj c33950Fyj = new C33950Fyj((C134086Rh) C1Y5.A00("com_facebook_messaging_threadwarning_plugins_interfaces_dialog_ThreadWarningDialogInterfaceSpec", "All", new Object[]{context, threadSummary, Integer.valueOf(i), fbUserSession}));
            this.A00 = c33950Fyj;
            C134096Ri c134096Ri = c33950Fyj.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c134096Ri.A08;
            c1ye.A05("messaging.threadwarning.dialog.ThreadWarningDialogInterfaceSpec", "show");
            try {
                try {
                    try {
                        if (C134096Ri.A06(c134096Ri)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04(AbstractC93724aA.A00(411), "show");
                            GroupThreadWarningCardImplementation groupThreadWarningCardImplementation = c134096Ri.A03;
                            C33972FzA c33972FzA = (C33972FzA) C273418w.A0D(groupThreadWarningCardImplementation.A02);
                            ThreadSummary threadSummary2 = groupThreadWarningCardImplementation.A03;
                            int i2 = groupThreadWarningCardImplementation.A00;
                            C24750yX.A0G(threadSummary2, zA0V ? 1 : 0);
                            CHG chg = MigBottomSheetDialogFragment.A00;
                            if (C0A8.A01(c0x0)) {
                                Bundle bundleA0G = C18N.A0G();
                                bundleA0G.putParcelable("thread_summary", new OpaqueParcelable(threadSummary2));
                                bundleA0G.putInt("entrypoint", i2);
                                groupThreadWarningCardFragment = new GroupThreadWarningCardFragment();
                                groupThreadWarningCardFragment.setArguments(bundleA0G);
                                groupThreadWarningCardFragment.A0x(c0x0, "GroupThreadWarningCardFragment");
                            } else {
                                groupThreadWarningCardFragment = null;
                            }
                            c33972FzA.A00 = groupThreadWarningCardFragment;
                        } else if (C134096Ri.A05(c134096Ri)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04(AbstractC93724aA.A00(410), "show");
                            GroupThreadLimitWarningDialogImplementation groupThreadLimitWarningDialogImplementation = c134096Ri.A02;
                            FbUserSession fbUserSession2 = groupThreadLimitWarningDialogImplementation.A01;
                            ThreadSummary threadSummary3 = groupThreadLimitWarningDialogImplementation.A04;
                            EnumC134146Rn enumC134146RnA00 = AbstractC134136Rm.A00(fbUserSession2, threadSummary3);
                            if (enumC134146RnA00 != null) {
                                C34361GJw c34361GJw = (C34361GJw) C273418w.A0D(groupThreadLimitWarningDialogImplementation.A03);
                                ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary3);
                                int i3 = groupThreadLimitWarningDialogImplementation.A00;
                                Map map = c34361GJw.A01;
                                synchronized (map) {
                                    try {
                                        gqj = (GQJ) map.get(threadKeyA0b);
                                        if (gqj == null) {
                                            long jGenerateNewFlowId = enumC134146RnA00.A00() ? AbstractC93744aC.A0O(c34361GJw.A00).generateNewFlowId(392445811) : enumC134146RnA00 == EnumC134146Rn.A03 ? AbstractC93744aC.A0O(c34361GJw.A00).generateNewFlowId(975580492) : 0L;
                                            String str = threadKeyA0b.A15() ? "armadillo_thread" : "open_thread";
                                            if (i3 == 2) {
                                                sbA0k = AnonymousClass001.A0k();
                                                strA00 = "inbox_";
                                            } else if (i3 == 3) {
                                                sbA0k = AnonymousClass001.A0k();
                                                strA00 = "search_";
                                            } else if (i3 == 4) {
                                                sbA0k = AnonymousClass001.A0k();
                                                strA00 = "chat_head_";
                                            } else if (i3 == 5) {
                                                sbA0k = AnonymousClass001.A0k();
                                                strA00 = AbstractC93724aA.A00(1431);
                                            } else if (i3 != 6) {
                                                sbA0k = AnonymousClass001.A0k();
                                                strA00 = AbstractC76793hO.A00(230);
                                            } else {
                                                sbA0k = AnonymousClass001.A0k();
                                                strA00 = "new_message_";
                                            }
                                            gqj = new GQJ(fbUserSession2, enumC134146RnA00, threadKeyA0b, c34361GJw, new UserFlowConfig(C18P.A0n(strA00, str, sbA0k), false), AbstractC93744aC.A0O(c34361GJw.A00), jGenerateNewFlowId);
                                            map.put(threadKeyA0b, gqj);
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                ReqContext reqContextA04 = C03H.A04("GroupThreadLimitWarningDialogImplementation", 0);
                                try {
                                    GAJ gaj = (GAJ) groupThreadLimitWarningDialogImplementation.A05.getValue();
                                    switch (enumC134146RnA00.ordinal()) {
                                        case 0:
                                            fov = FOV.A04;
                                            GAJ.A00(fov, gaj);
                                            break;
                                        case 8:
                                            fov = FOV.A0E;
                                            GAJ.A00(fov, gaj);
                                            break;
                                        case 9:
                                            fov = FOV.A0F;
                                            GAJ.A00(fov, gaj);
                                            break;
                                        case 10:
                                            fov = FOV.A0G;
                                            GAJ.A00(fov, gaj);
                                            break;
                                        case 11:
                                            fov = FOV.A0H;
                                            GAJ.A00(fov, gaj);
                                            break;
                                        case 12:
                                            fov = FOV.A0C;
                                            GAJ.A00(fov, gaj);
                                            break;
                                        case 13:
                                            fov = FOV.A0D;
                                            GAJ.A00(fov, gaj);
                                            break;
                                        case 14:
                                            fov = FOV.A08;
                                            GAJ.A00(fov, gaj);
                                            break;
                                        case 15:
                                            fov = FOV.A09;
                                            GAJ.A00(fov, gaj);
                                            break;
                                        case 16:
                                            fov = FOV.A0A;
                                            GAJ.A00(fov, gaj);
                                            break;
                                        case 17:
                                            fov = FOV.A0B;
                                            GAJ.A00(fov, gaj);
                                            break;
                                        case 18:
                                            fov = FOV.A06;
                                            GAJ.A00(fov, gaj);
                                            break;
                                        case 19:
                                            fov = FOV.A07;
                                            GAJ.A00(fov, gaj);
                                            break;
                                    }
                                    if (GQJ.A01(gqj)) {
                                        gqj.A06.flowStartIfNotOngoing(gqj.A02, gqj.A05);
                                    }
                                    C33958Fyr c33958Fyr = (C33958Fyr) C273418w.A0D(groupThreadLimitWarningDialogImplementation.A02);
                                    CHG chg2 = MigBottomSheetDialogFragment.A00;
                                    if (C0A8.A01(c0x0)) {
                                        groupThreadLimitWarningBottomSheetFragment = new GroupThreadLimitWarningBottomSheetFragment();
                                        Bundle bundleA0G2 = C18N.A0G();
                                        bundleA0G2.putParcelable("thread_summary", threadSummary3);
                                        bundleA0G2.putInt("thread_warning_entry_point", i3);
                                        groupThreadLimitWarningBottomSheetFragment.setArguments(bundleA0G2);
                                        groupThreadLimitWarningBottomSheetFragment.A0x(c0x0, "CSAMThreadMetadataWarningBottomSheetFragment");
                                    } else {
                                        groupThreadLimitWarningBottomSheetFragment = null;
                                    }
                                    c33958Fyr.A00 = groupThreadLimitWarningBottomSheetFragment;
                                    if (groupThreadLimitWarningBottomSheetFragment == null && GQJ.A01(gqj)) {
                                        gqj.A06.flowEndFail(gqj.A02, AbstractC10760Rg.A0k("Failed to create Group Block BottomSheet", ", warning_type=", gqj.A03.name()), null);
                                        C34361GJw.A00(gqj.A04, gqj.A08);
                                    }
                                    if (reqContextA04 != null) {
                                        reqContextA04.close();
                                    }
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        C0GM.A00(reqContextA04, th2);
                                        throw th3;
                                    }
                                }
                            }
                        } else {
                            if (!C134096Ri.A03(c134096Ri)) {
                                if (C134096Ri.A04(c134096Ri)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04(AbstractC93724aA.A00(409), "show");
                                    CommunityThreadTakeDownWarningDialogImplementation communityThreadTakeDownWarningDialogImplementation = c134096Ri.A01;
                                    ((GAK) C273418w.A0D(communityThreadTakeDownWarningDialogImplementation.A02)).A00(communityThreadTakeDownWarningDialogImplementation.A00, communityThreadTakeDownWarningDialogImplementation.A01, communityThreadTakeDownWarningDialogImplementation.A03);
                                }
                                c1ye.A00();
                                C02M.A00(-2026030753);
                            }
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04(AbstractC93724aA.A00(408), "show");
                            BroadcastChannelTakeDownWarningDialogImplementation broadcastChannelTakeDownWarningDialogImplementation = c134096Ri.A00;
                            ((GAK) C273418w.A0D(broadcastChannelTakeDownWarningDialogImplementation.A02)).A00(broadcastChannelTakeDownWarningDialogImplementation.A00, broadcastChannelTakeDownWarningDialogImplementation.A01, broadcastChannelTakeDownWarningDialogImplementation.A03);
                        }
                        C18P.A18(c1ye);
                        c1ye.A00();
                        C02M.A00(-2026030753);
                    } catch (Throwable th4) {
                        C18P.A18(c1ye);
                        throw th4;
                    }
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th5) {
                c1ye.A00();
                throw th5;
            }
        } catch (Throwable th6) {
            C02M.A00(-1156647320);
            throw th6;
        }
    }

    public final void A02(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0G(fbUserSession, 0);
        C02M.A05("ThreadWarningLauncher.showOnOpenThreadFromBubbles", -1911791593);
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                C461721e c461721e = (C461721e) C272118f.A01(98532);
                C34442GSc c34442GSc = (C34442GSc) AbstractC272018e.A07(context, 100091);
                c461721e.A00(threadSummary, 4);
                c34442GSc.A07(AbstractC22352AkD.A0b(threadSummary));
                C02M.A05("ThreadWarningLauncher.launchInbox", 249749129);
                try {
                    C06I c06i = (C06I) C272118f.A01(3);
                    C272118f.A01(98402);
                    Intent intent = new Intent("com.facebook.orca.notify.SECURE_VIEW", AbstractC93734aB.A0H("fb-messenger://threads"));
                    intent.addFlags(268435456);
                    c06i.A06().A0B(context, intent);
                    C02M.A00(-176812897);
                } catch (Throwable th) {
                    C02M.A00(1426277574);
                    throw th;
                }
            }
            C02M.A00(-934461486);
        } catch (Throwable th2) {
            C02M.A00(-1501228393);
            throw th2;
        }
    }

    @Override // p000X.InterfaceC93394Yz
    public void dismiss() {
        String strA00;
        C33950Fyj c33950Fyj = this.A00;
        if (c33950Fyj != null) {
            C134096Ri c134096Ri = c33950Fyj.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c134096Ri.A08;
            c1ye.A05("messaging.threadwarning.dialog.ThreadWarningDialogInterfaceSpec", "dismiss");
            try {
                try {
                    try {
                        if (C134096Ri.A06(c134096Ri)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04(AbstractC93724aA.A00(411), "dismiss");
                            C33972FzA c33972FzA = (C33972FzA) C273418w.A0D(c134096Ri.A03.A02);
                            GroupThreadWarningCardFragment groupThreadWarningCardFragment = c33972FzA.A00;
                            if (groupThreadWarningCardFragment != null) {
                                groupThreadWarningCardFragment.A0z();
                            }
                            c33972FzA.A00 = null;
                        } else if (C134096Ri.A05(c134096Ri)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04(AbstractC93724aA.A00(410), "dismiss");
                            GroupThreadLimitWarningDialogImplementation groupThreadLimitWarningDialogImplementation = c134096Ri.A02;
                            FbUserSession fbUserSession = groupThreadLimitWarningDialogImplementation.A01;
                            ThreadSummary threadSummary = groupThreadLimitWarningDialogImplementation.A04;
                            EnumC134146Rn enumC134146RnA00 = AbstractC134136Rm.A00(fbUserSession, threadSummary);
                            if (enumC134146RnA00 != null) {
                                GQJ gqjA01 = ((C34361GJw) C273418w.A0D(groupThreadLimitWarningDialogImplementation.A03)).A01(AbstractC22352AkD.A0b(threadSummary));
                                ReqContext reqContextA04 = C03H.A04("GroupThreadLimitWarningDialogImplementation", 0);
                                try {
                                    ((GAJ) groupThreadLimitWarningDialogImplementation.A05.getValue()).A01(fbUserSession, enumC134146RnA00);
                                    if (gqjA01 != null) {
                                        GQJ.A00(fbUserSession, gqjA01);
                                    }
                                    C33958Fyr c33958Fyr = (C33958Fyr) C273418w.A0D(groupThreadLimitWarningDialogImplementation.A02);
                                    C09Z c09z = c33958Fyr.A00;
                                    if (c09z != null) {
                                        c09z.A0z();
                                    }
                                    c33958Fyr.A00 = null;
                                    if (reqContextA04 != null) {
                                        reqContextA04.close();
                                    }
                                } finally {
                                }
                            }
                        } else {
                            if (C134096Ri.A03(c134096Ri)) {
                                atomicIntegerA15.getAndIncrement();
                                strA00 = AbstractC93724aA.A00(408);
                            } else if (C134096Ri.A04(c134096Ri)) {
                                atomicIntegerA15.getAndIncrement();
                                strA00 = AbstractC93724aA.A00(409);
                            }
                            c1ye.A04(strA00, "dismiss");
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            } finally {
                c1ye.A00();
            }
        }
        this.A00 = null;
    }
}
