package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.pageadminnotifications.MsysPageAdminNotificationHandlerPluginImplementation;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2sW */
/* loaded from: classes2.dex */
public final class C62622sW implements InterfaceC76223ei {

    /* renamed from: $t */
    public final int f182$t;
    public final Object A00;

    public C62622sW(Object obj, int i) {
        this.f182$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC76223ei
    public final void CXC(Set set) throws NumberFormatException {
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxFutureImpl mailboxFutureImplA06;
        MailboxCallback af0;
        switch (this.f182$t) {
            case 0:
                if (set.contains("fetch_encrypted_backups_status_trigger")) {
                    ((Function0) this.A00).invoke();
                    return;
                }
                return;
            case 1:
                if (set.contains("fetch_linked_accounts")) {
                    C1BN.A09();
                    C2WJ.A00((C2WJ) this.A00);
                    return;
                }
                return;
            case 2:
                if (set.contains("get_all_community_folders")) {
                    C52722Wo c52722Wo = (C52722Wo) this.A00;
                    c52722Wo.A00(c52722Wo.A00);
                    return;
                }
                return;
            case 3:
                if (set.contains("persistent_menu_ctas_view_by_threadKey")) {
                    ((C51482Pr) this.A00).A05.clear();
                }
                if (set.contains("persistent_menu_setting_by_threadKey")) {
                    ((C51482Pr) this.A00).A06.clear();
                }
                if (set.contains("persistent_menu_ctas_view_by_threadKey") || set.contains("persistent_menu_setting_by_threadKey")) {
                    C51482Pr c51482Pr = (C51482Pr) this.A00;
                    if (c51482Pr.A00 != null) {
                        C18N.A14(c51482Pr.A01).execute(new Runnable() { // from class: X.3WO
                            public static final String __redex_internal_original_name = "PlatformMenuDataProvider$1$1";

                            @Override // java.lang.Runnable
                            public void run() {
                                C137166bk c137166bk = ((C51482Pr) this.A00.A00).A00;
                                if (c137166bk != null) {
                                    c137166bk.A00();
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (set.contains("infinite_retroactive_backup_ongoing_banner")) {
                    C471725o.A00((C471725o) this.A00);
                    return;
                }
                return;
            case 5:
                if (set.contains("encrypted_backups_banners_list")) {
                    C471925q.A00((C471925q) this.A00);
                    return;
                }
                return;
            case 6:
                if (set.contains("copresent_users_in_thread")) {
                    try {
                        C2WD c2wd = (C2WD) this.A00;
                        long j = Long.parseLong(((C125295v3) C273418w.A0D(c2wd.A03)).A01);
                        if (Long.valueOf(j) != null) {
                            MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(c2wd.A01);
                            C28270DSq c28270DSq = new C28270DSq(c2wd, j, 1);
                            z = false;
                            interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                            mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c28270DSq);
                            af0 = new AF0(1, j, mailboxFeature, mailboxFutureImplA06);
                            break;
                        } else {
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        C78343kV.A03.A06("MsysCopresenceUsersNotificationHandler", "Formatting error %s", ((C125295v3) C273418w.A0D(((C2WD) this.A00).A03)).A01);
                        return;
                    }
                } else {
                    return;
                }
            case 7:
                C37761kA c37761kA = (C37761kA) this.A00;
                if (set.contains("TamClientErrorNotificationsHandleNew")) {
                    C37781kC c37781kC = c37761kA.A05;
                    ECr eCr = new ECr(c37761kA, 57);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c37781kC.mMailboxApiHandleMetaProvider.ARm(0);
                    C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm2);
                    int iA00 = AbstractC62092re.A00(eCr, c1070751eA07, "loadTamClientErrorNotificationsHandleNew");
                    C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm2, new C28285DTf(c1070751eA07, c37781kC, iA00, 8), false), iA00);
                    return;
                }
                return;
            case 8:
                C52702Wk c52702Wk = (C52702Wk) this.A00;
                if (set.contains("OrcaUserVisibleErrorNotifications")) {
                    C2Wm c2Wm = c52702Wk.A03;
                    C187208rO c187208rO = new C187208rO(c52702Wk, 12);
                    z = false;
                    interfaceExecutorC879147rARm = c2Wm.mMailboxApiHandleMetaProvider.ARm(0);
                    mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c187208rO);
                    af0 = new C187678sK(c2Wm, mailboxFutureImplA06, 22);
                    break;
                } else {
                    return;
                }
            case 9:
                if (set.contains("not_presented_page_admin_notifications")) {
                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                    if (!((C2AO) C272118f.A01(66068)).A0A() && C18N.A1X(interfaceC90164IoA08, 36323122537844627L)) {
                        MsysPageAdminNotificationHandlerPluginImplementation msysPageAdminNotificationHandlerPluginImplementation = (MsysPageAdminNotificationHandlerPluginImplementation) this.A00;
                        MailboxFeature mailboxFeature2 = (MailboxFeature) AbstractC29061Hl.A06(msysPageAdminNotificationHandlerPluginImplementation.A00, 81924);
                        ECr eCr2 = new ECr(msysPageAdminNotificationHandlerPluginImplementation, 63);
                        z = false;
                        interfaceExecutorC879147rARm = mailboxFeature2.mMailboxApiHandleMetaProvider.ARm(0);
                        mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, eCr2);
                        af0 = new EDK(mailboxFeature2, mailboxFutureImplA06, 65);
                        break;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                break;
            case 10:
                if (set.contains("AllRtcThreadOngoingCalls")) {
                    C2N7.A00((C2N7) this.A00);
                    return;
                }
                return;
            case 11:
                if (set.contains("RtcCallEventsHandleNew")) {
                    final C2W9 c2w9 = (C2W9) this.A00;
                    c2w9.A05.A00.get();
                    if (!C2W8.A02()) {
                        C2W9.A00(c2w9);
                        return;
                    }
                    Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0C(contextA00);
                    C1I7 c1i7 = (C1I7) AbstractC272018e.A08(contextA00, null, 67032);
                    c1i7.A01 = new Runnable() { // from class: X.2y0
                        public static final String __redex_internal_original_name = "MsysCallAdminMessagesHandler$storedProcedureChangedListener$1$task$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C2W9.A00(c2w9);
                        }
                    };
                    c1i7.A03("CheckForNewRtcCallEvents");
                    c1i7.A02("ForUiThread");
                    ((C1IT) c2w9.A00.A00.get()).A03(c1i7.A01(), "None");
                    return;
                }
                return;
            case 12:
                if (set.contains("proModeBusinessToolsSettingsState")) {
                    AnonymousClass251.A00((AnonymousClass251) this.A00, null);
                    return;
                }
                return;
            case 13:
                if (set.contains("user_prefs_int")) {
                    C2WE c2we = (C2WE) this.A00;
                    MailboxFeature mailboxFeature3 = (MailboxFeature) C273418w.A0D(c2we.A07);
                    PrivacyContext privacyContextA00 = ((C48272Au) C273418w.A0D(c2we.A08)).A00("3172025686357200");
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm3 = mailboxFeature3.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm3);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm3, new C56228Ryc(mailboxFeature3, mailboxFutureImplA04, privacyContextA00, "avatar_effect_id", 4), false);
                    mailboxFutureImplA04.Cwv(C273418w.A0E(c2we.A09)).D4A(new C187208rO(c2we, 27));
                    return;
                }
                return;
            case 14:
                if (set.contains("message_expiration_banners_list")) {
                    C23I.A00((C23I) this.A00);
                    return;
                }
                return;
            case 15:
                if (set.contains("SecureMessageFetchUnreadPeerDeviceChangeAlert")) {
                    C1XT c1xt = (C1XT) this.A00;
                    c1xt.A06(c1xt.A06.now() - (TimeUnit.DAYS.toMillis(1L) * C1XP.A00(c1xt.A04)));
                    return;
                }
                return;
            case 16:
                if (set.contains("rich_status_for_all_users") || set.contains("note_mentions_all")) {
                    C475927m c475927m = (C475927m) this.A00;
                    ReentrantReadWriteLock.ReadLock lock = c475927m.A06.readLock();
                    lock.lock();
                    try {
                        Iterator it = c475927m.A05.iterator();
                        while (it.hasNext()) {
                            ((HOJ) it.next()).CHq(null);
                        }
                        return;
                    } finally {
                        lock.unlock();
                    }
                }
                return;
            default:
                if (set.contains("user_prefs_string")) {
                    ((C52682Wi) ((C2Vc) this.A00).A02.A00.get()).A00();
                }
                if (set.contains("user_prefs_int")) {
                    ((C52642Wd) C273418w.A0D(((C2Vc) this.A00).A01)).A00();
                }
                if (set.contains("user_prefs_bool")) {
                    ((C52662Wf) C273418w.A0D(((C2Vc) this.A00).A00)).A00();
                    return;
                }
                return;
        }
        if (interfaceExecutorC879147rARm.CtE(af0)) {
            return;
        }
        mailboxFutureImplA06.cancel(z);
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }
}
