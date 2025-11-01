package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.ContextThemeWrapper;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.deletemessage.p040ui.DeleteMessagesDialogFragment;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$color.C01872;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.6U6 */
/* loaded from: classes4.dex */
public final class C6U6 implements InterfaceC22216Aht {
    public DialogInterfaceC37358Hog A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C0M4 A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final InterfaceC187048r6 A0J;
    public final InterfaceC12750aj A0K;
    public final C273418w A0D = C273318u.A00(100646);
    public final C273418w A0A = C273318u.A00(148219);

    public C6U6(Context context, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6) {
        this.A01 = context;
        this.A0J = interfaceC187048r6;
        this.A02 = fbUserSession;
        C273318u.A01(context, 67178);
        this.A0E = C273318u.A00(67179);
        this.A0F = C273518x.A00(16710);
        this.A08 = C273318u.A01(context, 66203);
        this.A0B = C273518x.A00(67605);
        this.A0I = C273518x.A00(65687);
        this.A0H = C273318u.A01(context, 114934);
        this.A0C = C273518x.A00(32785);
        this.A04 = C273518x.A00(32879);
        this.A05 = C273518x.A00(131146);
        this.A0G = C273318u.A00(68289);
        this.A09 = C273318u.A00(83048);
        this.A06 = C273518x.A00(68559);
        this.A07 = C273518x.A00(148152);
        this.A03 = C27791Ba.A00(context, 49494);
        this.A0K = new C187298rX(context, 28);
    }

    public static final void A00(Context context, C0X0 c0x0, Message message, ThreadSummary threadSummary, InterfaceC141096ir interfaceC141096ir, C6U6 c6u6, long j, boolean z) {
        if (C0A8.A01(c0x0)) {
            Resources resources = context.getResources();
            AbstractC93744aC.A0O(c6u6.A0I).flowMarkPoint(j, "delete_dialog_open");
            boolean zA04 = C2TH.A04(threadSummary);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBoolean("isCutoverThread", z);
            bundleA0G.putParcelable("message", message);
            bundleA0G.putParcelable("params", null);
            bundleA0G.putBoolean("isChannel", zA04);
            DeleteMessagesDialogFragment deleteMessagesDialogFragment = new DeleteMessagesDialogFragment();
            deleteMessagesDialogFragment.setArguments(bundleA0G);
            deleteMessagesDialogFragment.A0x(c0x0, "delete_message_dialog_tag");
            deleteMessagesDialogFragment.A04 = new G4E(resources, message, interfaceC141096ir, c6u6, j);
        }
    }

    public final void A01() {
        DialogC37892Hzi dialogC37892Hzi;
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog = this.A00;
        if (dialogInterfaceC37358Hog != null) {
            dialogInterfaceC37358Hog.dismiss();
            this.A00 = null;
        }
        C41849JqU c41849JqU = (C41849JqU) ((QFJ) this.A0A.A00.get()).A00.A00.get();
        DialogC37892Hzi dialogC37892Hzi2 = c41849JqU.A00;
        if (dialogC37892Hzi2 == null || !dialogC37892Hzi2.isShowing() || (dialogC37892Hzi = c41849JqU.A00) == null) {
            return;
        }
        dialogC37892Hzi.dismiss();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0026  */
    @Override // p000X.InterfaceC22216Aht
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MenuDialogItem AK6(Context context, Parcelable parcelable, Message message, String str) {
        int i;
        C24750yX.A0G(message, 1);
        ThreadKey threadKey = message.A0V;
        if (threadKey == null) {
            threadKey = null;
        }
        GSX gsx = new GSX();
        gsx.A02 = FN2.A0K.f1747id;
        if (threadKey != null) {
            C273418w.A0G(this.A06);
            i = C143016mQ.A00(this.A02, threadKey) ? 2132025721 : 2132025734;
        }
        gsx.A03 = i;
        gsx.A01 = ((C45761zk) C273418w.A0D(this.A0F)).A01();
        gsx.A00 = C01872._name_removed__res_0x7f1802b7;
        gsx.A06 = "delete";
        return new MenuDialogItem(gsx);
    }

    @Override // p000X.InterfaceC22216Aht
    public String Ach() {
        return "CLick on Menu Item: Delete";
    }

    @Override // p000X.InterfaceC22216Aht
    public FN2 Auk() {
        return FN2.A0K;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0184  */
    @Override // p000X.InterfaceC22216Aht
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean CEj(Context context, View view, C0X0 c0x0, MenuDialogItem menuDialogItem, Message message, ThreadSummary threadSummary, InterfaceC141096ir interfaceC141096ir, InterfaceC165037nE interfaceC165037nE, MigColorScheme migColorScheme, boolean z) {
        boolean zA06;
        int i;
        DialogC37892Hzi dialogC37892Hzi;
        int i2;
        C24750yX.A0G(context, 0);
        C18Q.A0J(1, view, c0x0, interfaceC165037nE, interfaceC141096ir);
        AbstractC93764aE.A14(menuDialogItem, threadSummary, message);
        C24750yX.A0G(migColorScheme, 9);
        ((C34360GJv) C273418w.A0D(this.A0D)).A01(FN2.A0K.name());
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey.A17()) {
            C22724AqU c22724AqU = (C22724AqU) C273418w.A0D(this.A09);
            ThreadKey threadKey2 = threadSummary.A0g;
            String strA0g = threadKey2 != null ? C18O.A0g(threadKey2) : null;
            String strValueOf = String.valueOf(threadSummary.A06);
            ParticipantInfo participantInfo = message.A0L;
            c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, strA0g, strValueOf, C18O.A0g(threadKey), participantInfo != null ? participantInfo.A0G.f3830id : null, AbstractC76793hO.A00(213), "more_actions_button", "admin_remove_message", "thread_view", null, AbstractC26305CbE.A00(context, this.A02, threadSummary)));
        }
        C0M4 c0m4 = this.A0I.A00;
        long jGenerateNewFlowId = ((UserFlowLogger) c0m4.get()).generateNewFlowId(57147393);
        C18O.A1I((UserFlowLogger) c0m4.get(), "delete_menu_item", jGenerateNewFlowId, false);
        FbUserSession fbUserSession = this.A02;
        if (C0A8.A01(c0x0)) {
            C0M4 c0m42 = this.A0E.A00;
            boolean zA05 = ((A60) c0m42.get()).A05(fbUserSession, message, threadSummary);
            if (zA05) {
                zA06 = false;
            } else {
                A60 a60 = (A60) c0m42.get();
                C273418w.A0G(this.A0G);
                ParticipantInfo participantInfo2 = message.A0L;
                zA06 = a60.A06(fbUserSession, message, threadSummary, C9z1.A00(context, fbUserSession, threadSummary, participantInfo2 != null ? participantInfo2.A0G : null, threadSummary.A13));
            }
            boolean zA04 = ((A60) c0m42.get()).A04(context, fbUserSession, message, threadSummary);
            QFJ qfj = (QFJ) C273418w.A0D(this.A0A);
            MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(this.A0J);
            C208139uO c208139uO = new C208139uO(context, c0x0, fbUserSession, message, threadSummary, interfaceC141096ir, this, jGenerateNewFlowId, z);
            boolean zA03 = C4IA.A03(message);
            if (A60.A00(fbUserSession, (A60) c0m42.get(), message, threadSummary)) {
                boolean z2 = AbstractC165597oP.A00(180).equals(threadSummary.A25);
                C273418w.A0G(this.A06);
                boolean zA00 = C143016mQ.A00(fbUserSession, threadKey);
                C273418w.A0G(this.A07);
                boolean zA1X = C18N.A1X(C1CO.A03(), 72343458471225299L);
                C41849JqU c41849JqU = (C41849JqU) C273418w.A0D(qfj.A00);
                AbstractC272018e.A05(100131);
                FFv fFv = new FFv(new ContextThemeWrapper(context, migColorSchemeA0m.Ajy()));
                if (zA05 && zA04) {
                    i = 2132021525;
                    if (zA00) {
                        i = 2132021524;
                    }
                } else if (zA03) {
                    i = 2132021523;
                    if (zA00) {
                        i = 2132021521;
                    }
                } else {
                    if (z2) {
                        i = 2132021522;
                        if (zA00) {
                            i = 2132021561;
                        }
                    }
                    fFv.A06 = true;
                    ((C37903Hzt) fFv).A02 = migColorSchemeA0m.BCT();
                    fFv.A05 = false;
                    ((C37903Hzt) fFv).A00 = C0CS.A00(context, C5CC.A00(C0RG.A0N));
                    if (zA05) {
                        C41849JqU.A00(new MenuItemOnMenuItemClickListenerC21092A7a(c208139uO, 2), EnumC34141dR.A3f, c41849JqU, migColorSchemeA0m, fFv, zA00 ? 2132021538 : 2132034939);
                    }
                    if (zA06) {
                        C41849JqU.A00(new MenuItemOnMenuItemClickListenerC21092A7a(c208139uO, 1), EnumC34141dR.A3f, c41849JqU, migColorSchemeA0m, fFv, 2132021548);
                    }
                    if (zA04) {
                        MenuItemOnMenuItemClickListenerC21092A7a menuItemOnMenuItemClickListenerC21092A7a = new MenuItemOnMenuItemClickListenerC21092A7a(c208139uO, 0);
                        if (zA1X) {
                            i2 = 2132021540;
                        } else {
                            i2 = 2132021520;
                            if (zA00) {
                                i2 = 2132021539;
                            }
                        }
                        C41849JqU.A00(menuItemOnMenuItemClickListenerC21092A7a, EnumC34141dR.A3f, c41849JqU, migColorSchemeA0m, fFv, i2);
                    }
                    DialogC37892Hzi dialogC37892Hzi2 = new DialogC37892Hzi(context, migColorSchemeA0m.AcM());
                    DialogC37892Hzi.A00(context, dialogC37892Hzi2, fFv);
                    c41849JqU.A00 = dialogC37892Hzi2;
                    dialogC37892Hzi2.show();
                    dialogC37892Hzi = c41849JqU.A00;
                    if (dialogC37892Hzi != null) {
                        dialogC37892Hzi.A06 = new C21162AAs(c208139uO);
                    }
                }
                fFv.A0S(i);
                fFv.A06 = true;
                ((C37903Hzt) fFv).A02 = migColorSchemeA0m.BCT();
                fFv.A05 = false;
                ((C37903Hzt) fFv).A00 = C0CS.A00(context, C5CC.A00(C0RG.A0N));
                if (zA05) {
                }
                if (zA06) {
                }
                if (zA04) {
                }
                DialogC37892Hzi dialogC37892Hzi22 = new DialogC37892Hzi(context, migColorSchemeA0m.AcM());
                DialogC37892Hzi.A00(context, dialogC37892Hzi22, fFv);
                c41849JqU.A00 = dialogC37892Hzi22;
                dialogC37892Hzi22.show();
                dialogC37892Hzi = c41849JqU.A00;
                if (dialogC37892Hzi != null) {
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0074  */
    @Override // p000X.InterfaceC22216Aht
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean D8k(Context context, Parcelable parcelable, Message message, ThreadSummary threadSummary, Capabilities capabilities, boolean z) {
        C24750yX.A0G(context, 0);
        C18O.A1M(message, 1, capabilities);
        FbUserSession fbUserSession = this.A02;
        if (!C18N.A1X(C1CO.A08(), 36325325856069902L) && message.A04() != C2A9.A0M && threadSummary != null && !C2A7.A0P(message) && !C2A7.A0u(message)) {
            if (!((C4IH) C273418w.A0D(this.A0B)).A03(C5T5.A02(threadSummary))) {
                ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318191915382320L);
                boolean z2 = C2A7.A0V(message) ? false : true;
                C0M4 c0m4 = this.A0E.A00;
                if (!((A60) c0m4.get()).A04(context, fbUserSession, message, threadSummary)) {
                    boolean z3 = ((A60) c0m4.get()).A05(fbUserSession, message, threadSummary);
                    A60 a60 = (A60) c0m4.get();
                    C273418w.A0G(this.A0G);
                    ParticipantInfo participantInfo = message.A0L;
                    boolean zA06 = a60.A06(fbUserSession, message, threadSummary, C9z1.A00(context, fbUserSession, threadSummary, participantInfo != null ? participantInfo.A0G : null, capabilities));
                    if (z2 && (z3 || zA06)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
