package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.orca.notify.mute.MuteNotificationsDialogFragment;
import com.facebook.proxygen.TraceFieldType;
import java.text.ParseException;

/* renamed from: X.1pQ */
/* loaded from: classes2.dex */
public final class C40301pQ implements C4HN {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C0M4 A01;
    public final /* synthetic */ C0M4 A02;

    public C40301pQ(FbUserSession fbUserSession, C0M4 c0m4, C0M4 c0m42) {
        this.A01 = c0m4;
        this.A00 = fbUserSession;
        this.A02 = c0m42;
    }

    @Override // p000X.C4HN
    public DialogInterfaceC37358Hog ALz(Context context, EnumC28011By enumC28011By, ThreadKey threadKey, HNM hnm, int i) {
        GRc gRc = (GRc) this.A01.get();
        FbUserSession fbUserSession = this.A00;
        String strA0e = C18O.A0e();
        C24750yX.A0I(fbUserSession, context);
        C24750yX.A0G(strA0e, 4);
        return gRc.A04(context, fbUserSession, enumC28011By, threadKey, FL9.A0B, (((C40321pS) C273418w.A0D(gRc.A09)).A0A(fbUserSession, threadKey.A06) && C18N.A1X(C273418w.A09(gRc.A04), 36315559100491626L)) ? EnumC32452FKu.A04 : EnumC32452FKu.A03, null, hnm, null, strA0e, null, null, null, null, null, i);
    }

    @Override // p000X.C4HN
    public MuteNotificationsDialogFragment AM0(ThreadKey threadKey, FL9 fl9, EnumC32452FKu enumC32452FKu) {
        return AM1(null, threadKey, fl9, enumC32452FKu, null, null, null, null);
    }

    @Override // p000X.C4HN
    public MuteNotificationsDialogFragment AM1(EnumC28011By enumC28011By, ThreadKey threadKey, FL9 fl9, EnumC32452FKu enumC32452FKu, MigColorScheme migColorScheme, String str, String str2, String str3) {
        String strA0e = C18O.A0e();
        C24750yX.A0G(threadKey, 0);
        C24750yX.A0J(fl9, strA0e);
        boolean zA1W = C18O.A1W(enumC32452FKu, EnumC32452FKu.A05);
        MuteNotificationsDialogFragment muteNotificationsDialogFragment = new MuteNotificationsDialogFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("thread_key", threadKey);
        bundleA0G.putSerializable("mute_type", enumC32452FKu);
        bundleA0G.putSerializable(ECE.A00(620), fl9);
        bundleA0G.putBoolean(ECE.A00(559), zA1W);
        bundleA0G.putString(TraceFieldType.RequestID, strA0e);
        bundleA0G.putString("message", str);
        bundleA0G.putString("community_id", str2);
        bundleA0G.putString("group_id", str3);
        bundleA0G.putParcelable(AbstractC93724aA.A00(70), migColorScheme);
        bundleA0G.putSerializable("folder_name", enumC28011By);
        muteNotificationsDialogFragment.setArguments(bundleA0G);
        return muteNotificationsDialogFragment;
    }

    @Override // p000X.C4HN
    public boolean Bkv(FbUserSession fbUserSession, EnumC28011By enumC28011By, ThreadKey threadKey, FL9 fl9, EnumC32452FKu enumC32452FKu, Integer num) throws ParseException {
        GRc gRc = (GRc) this.A01.get();
        String strA0e = C18O.A0e();
        C24750yX.A0I(fbUserSession, threadKey);
        C18O.A1N(num, 3, strA0e);
        C35511Gta c35511GtaA00 = ((GCY) C273418w.A0D(gRc.A05)).A00(num);
        if (c35511GtaA00 == null || enumC32452FKu == EnumC32452FKu.A05) {
            return false;
        }
        GRc.A01(fbUserSession, enumC28011By, threadKey, c35511GtaA00, fl9, enumC32452FKu, gRc, strA0e);
        return true;
    }

    @Override // p000X.C4HN
    public void DGh() {
        C40321pS c40321pS = (C40321pS) this.A02.get();
        ((HRV) C18O.A0d(c40321pS.A00, 98526)).DJD(this.A00, 0L);
        C18N.A1I(C18P.A0V(c40321pS.A03).putBoolean(C1DM.A0I, true).putBoolean(C1DM.A0H, true), C1DM.A3E, true);
    }

    @Override // p000X.C4HN
    public void DGi(FbUserSession fbUserSession, EnumC28011By enumC28011By, ThreadKey threadKey, FL9 fl9, String str, String str2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P;
        C1070751e c1070751eA07;
        int iA03;
        MailboxCallback c44870L9j;
        String str3;
        GRc gRc = (GRc) this.A01.get();
        String strA0e = C18O.A0e();
        boolean zA0U = C24750yX.A0U(fbUserSession, threadKey);
        C24750yX.A0G(strA0e, 5);
        ((C34142G8t) C273418w.A0D(gRc.A07)).A00(threadKey, null, fl9, EnumC32452FKu.A04, strA0e, C18O.A1W(enumC28011By, EnumC28011By.A09));
        if (str != null) {
            C273418w.A0G(gRc.A01);
            int iOrdinal = fl9.ordinal();
            String str4 = "thread_long_press_settings";
            if (iOrdinal == zA0U) {
                str3 = "channel_list";
            } else if (iOrdinal == 1) {
                str3 = "thread_settings";
                str4 = "mute_bell_button";
            } else if (iOrdinal != 2) {
                str3 = "messenger";
                str4 = "thread_mute_setting_dialog";
            } else {
                str3 = "thread_notifications_menu";
                str4 = "thread_mute_toggle";
            }
            CommunityMessagingLoggerModel communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, null, null, null, null, str4, str3, null, null, null, null);
            C33727Fuc c33727Fuc = (C33727Fuc) C273418w.A0D(gRc.A01);
            String str5 = communityMessagingLoggerModel.A0A;
            ((C22724AqU) C273418w.A0D(c33727Fuc.A00)).A03(new CommunityMessagingLoggerModel(null, null, str, str2, C18O.A0g(threadKey), null, communityMessagingLoggerModel.A09, str5, "channel_level_unmute_all_notif", null, null, null));
        }
        C32720Fa5 c32720Fa5 = (C32720Fa5) C1C7.A01(null, gRc.A00.A00.A00, fbUserSession, 98424);
        if (threadKey.A1D()) {
            C37781kC c37781kC = (C37781kC) C273418w.A0D(c32720Fa5.A02);
            long j = threadKey.A01;
            interfaceExecutorC879147rA0P = C18N.A0P(c37781kC, zA0U ? 1 : 0);
            c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
            iA03 = AbstractC62092re.A02(c1070751eA07, "runTamClientThreadUnmute");
            c44870L9j = new S1L(c1070751eA07, c37781kC, iA03, 6, j);
        } else {
            MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(c32720Fa5.A01);
            String strA01 = ((C112785Qg) C273418w.A0D(c32720Fa5.A03)).A01(threadKey);
            interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, zA0U ? 1 : 0);
            c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
            iA03 = AbstractC62092re.A03(c1070751eA07, "unmuteThreadWithThreadIdentifier");
            c44870L9j = new C44870L9j(mailboxFeature, c1070751eA07, strA01, iA03, 2);
        }
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, c44870L9j, zA0U), iA03);
        NotificationSetting notificationSetting = NotificationSetting.A06;
        ThreadKey threadKeyA0M = threadKey;
        if (ThreadKey.A0q(threadKey)) {
            threadKeyA0M = ThreadKey.A0M(threadKey.A02, threadKey.A05);
        }
        GRc.A03(threadKeyA0M, notificationSetting, gRc);
        GRc.A03(C2PZ.A00(threadKey), notificationSetting, gRc);
        C273418w.A0G(gRc.A07);
        C35291fi c35291fi = (C35291fi) C273418w.A0D(gRc.A0B);
        if (C66252zF.A00 == null) {
            synchronized (C66252zF.class) {
                if (C66252zF.A00 == null) {
                    C66252zF.A00 = new C66252zF(c35291fi);
                }
            }
        }
        C66252zF c66252zF = C66252zF.A00;
        C2R7 c2r7 = new C2R7("set");
        c2r7.A0E("pigeon_reserved_keyword_obj_type", "notification_settings");
        c2r7.A0A(threadKey, "thread_key");
        c2r7.A0E("value", "unmute");
        c2r7.A0E("pigeon_reserved_keyword_module", "ConversationsSettingsView");
        c66252zF.A03(c2r7);
        ((GCE) C273418w.A0D(gRc.A08)).A00(threadKey, zA0U);
        GRc.A02(fbUserSession, threadKey, null, gRc);
    }
}
