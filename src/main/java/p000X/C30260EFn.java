package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.capability.plugins.accountcapability.msysaccountcapabilitiesstore.MsysAccountCapabilitiesStoreImplementation;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.msys.threadlist.plugins.core.itemsupplier.ThreadListItemSupplierImplementation;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* renamed from: X.EFn */
/* loaded from: classes7.dex */
public final class C30260EFn implements InterfaceC76223ei {

    /* renamed from: $t */
    public final int f1638$t;
    public final Object A00;

    public C30260EFn(Object obj, int i) {
        this.f1638$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:223:0x02b1  */
    @Override // p000X.InterfaceC76223ei
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void CXC(Set set) {
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxFutureImpl mailboxFutureImplA06;
        MailboxCallback c35646Gwv;
        C30217EDn c30217EDn;
        C0M4 c0m4;
        C4LW c4lw;
        ListenableFuture listenableFuture;
        ListenableFuture listenableFutureA02;
        switch (this.f1638$t) {
            case 0:
                if (set.contains("get_account_capabilities")) {
                    ((MsysAccountCapabilitiesStoreImplementation) this.A00).A00(null);
                    break;
                }
                break;
            case 1:
                if (set.contains("get_community_folder")) {
                    C32926FfB c32926FfB = (C32926FfB) this.A00;
                    c32926FfB.A00(c32926FfB.A00);
                    break;
                }
                break;
            case 2:
                if (set.contains(AbstractC22351AkC.A00(536)) || set.contains(AbstractC22351AkC.A00(537))) {
                    GKZ gkz = (GKZ) this.A00;
                    C273418w.A0E(gkz.A06).execute(new H9i(gkz));
                    break;
                }
                break;
            case 3:
                if (set.contains("get_all_invite_presets")) {
                    F0C f0c = (F0C) this.A00;
                    MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A04(f0c.A02, f0c.A03, 65699);
                    long j = f0c.A00;
                    PrivacyContext privacyContextA0c = AbstractC22361AkM.A0c(f0c.A04);
                    C22388Ako c22388Ako = new C22388Ako(f0c, 54);
                    z = false;
                    interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                    mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22388Ako);
                    c35646Gwv = new C35646Gwv(5, j, privacyContextA0c, mailboxFeature, mailboxFutureImplA06);
                    if (interfaceExecutorC879147rARm.CtE(c35646Gwv)) {
                        mailboxFutureImplA06.cancel(z);
                        break;
                    }
                }
                break;
            case 4:
                if (set.contains("thread_list")) {
                    C30431EMu c30431EMu = (C30431EMu) this.A00;
                    if (!c30431EMu.A0M.get()) {
                        C30431EMu.A00(c30431EMu, false);
                    }
                }
                if (set.contains("get_channel_list_active_count_with_folder_id")) {
                    C30431EMu c30431EMu2 = (C30431EMu) this.A00;
                    C182888j7 c182888j7 = (C182888j7) C273418w.A0D(c30431EMu2.A06);
                    FbUserSession fbUserSession = c30431EMu2.A03;
                    if (c182888j7.A00(fbUserSession)) {
                        C273418w.A0G(c30431EMu2.A09);
                        if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36317710879896390L)) {
                            C32766FbC c32766FbC = (C32766FbC) C273418w.A0D(c30431EMu2.A08);
                            long jA0w = c30431EMu2.A0J.A0w();
                            SettableFuture settableFutureA0f = C18N.A0f();
                            F7b f7b = (F7b) C273418w.A0D(c32766FbC.A03);
                            Long lValueOf = Long.valueOf(jA0w);
                            PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(c32766FbC.A04).A00("681066249448173");
                            EDK edkA01 = EDK.A01(settableFutureA0f, c32766FbC, 64);
                            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(f7b, 0);
                            MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, edkA01);
                            C18P.A1A(mailboxFutureImplA062, interfaceExecutorC879147rA0P, new C30265EFs(f7b, mailboxFutureImplA062, privacyContextA00, lValueOf, 2), false);
                            EDM.A02(settableFutureA0f, c30431EMu2, C273418w.A0E(c30431EMu2.A0G), 17);
                            break;
                        }
                    }
                }
                break;
            case 5:
                if (set.contains("get_community_folder")) {
                    C30429EMs.A00((C30429EMs) this.A00);
                    break;
                }
                break;
            case 6:
                if (set.contains("get_all_group_thread_results")) {
                    C30458EOg c30458EOg = (C30458EOg) this.A00;
                    if (!c30458EOg.A08) {
                        MailboxFeature mailboxFeature2 = (MailboxFeature) AbstractC29061Hl.A04(c30458EOg.A02, c30458EOg.A03, 65699);
                        long j2 = c30458EOg.A00;
                        long j3 = c30458EOg.A01;
                        int iA00 = AbstractC33074FjW.A00(c30458EOg.A07);
                        PrivacyContext privacyContextA0c2 = AbstractC22361AkM.A0c(c30458EOg.A05);
                        ECr eCrA00 = ECr.A00(c30458EOg, 26);
                        z = false;
                        interfaceExecutorC879147rARm = mailboxFeature2.mMailboxApiHandleMetaProvider.ARm(0);
                        mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, eCrA00);
                        c35646Gwv = new C35685Gyi(iA00, 0, j2, j3, mailboxFeature2, privacyContextA0c2, mailboxFutureImplA06);
                        if (interfaceExecutorC879147rARm.CtE(c35646Gwv)) {
                        }
                    }
                }
                break;
            case 7:
                if (set.contains(AbstractC22351AkC.A00(152))) {
                    EWI ewi = (EWI) this.A00;
                    ewi.A0X.clear();
                    EWI.A05(ewi);
                    break;
                }
                break;
            case 8:
                if (set.contains("story_settings_participant_list")) {
                    C32924Fex c32924Fex = (C32924Fex) this.A00;
                    if (c32924Fex.A02 != null) {
                        c32924Fex.A00();
                        break;
                    }
                }
                break;
            case 9:
                if (set.contains("orca_thread_list_remote_range")) {
                    ThreadListItemSupplierImplementation threadListItemSupplierImplementation = (ThreadListItemSupplierImplementation) this.A00;
                    StaticUnitConfig staticUnitConfig = ThreadListItemSupplierImplementation.A0h;
                    C18960nH.A0F(C18M.A00(803), AbstractC10760Rg.A1D("[LoadMoreDebug] SP changed, isFragmentVisible=", threadListItemSupplierImplementation.A0d));
                    if (!threadListItemSupplierImplementation.A0d) {
                        threadListItemSupplierImplementation.A0b = true;
                        break;
                    } else {
                        ThreadListItemSupplierImplementation.A06(threadListItemSupplierImplementation);
                        break;
                    }
                }
                break;
            case 10:
                break;
            case 11:
                if (set.contains(C18M.A00(222))) {
                    G41 g41 = (G41) this.A00;
                    if (g41.A00 != null) {
                        C1OF.A02(AnonymousClass001.A08("com.facebook.orca.ACTION_page_global_change_mute"), (C1OF) C273418w.A0D(g41.A02));
                        break;
                    }
                }
                break;
            case 12:
                if (set != null && set.contains("room_list")) {
                    C34701Gdt c34701Gdt = (C34701Gdt) this.A00;
                    C34701Gdt.A00(c34701Gdt.A01, c34701Gdt);
                    break;
                }
                break;
            case 13:
                if (set.contains("search_nullstate_pymk")) {
                    GJ5 gj5 = (GJ5) this.A00;
                    ((ExecutorService) C273318u.A05(gj5.A01, 16419)).submit(new RunnableC36003HAx(gj5), C36202HJe.A00);
                    break;
                }
                break;
            case 14:
                if (set != null && set.contains("orca_contact_list")) {
                    G5V.A00((G5V) this.A00);
                    break;
                }
                break;
            case 15:
                if (set.contains("fb_friend_updates")) {
                    c30217EDn = (C30217EDn) this.A00;
                    C2AH c2ahA00 = C30217EDn.A00(c30217EDn);
                    C4LW c4lw2 = c30217EDn.A0C;
                    c0m4 = c30217EDn.A0A.A00;
                    ECI.A1L(c0m4, c4lw2, c2ahA00);
                    SettableFuture settableFutureA0f2 = C18N.A0f();
                    F7n f7n = (F7n) C273418w.A0D(c30217EDn.A06);
                    PrivacyContext privacyContextA002 = AbstractC22357AkI.A0f(c30217EDn.A09).A00("245371884248188");
                    ECr eCr = new ECr(settableFutureA0f2, 93);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = f7n.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA063 = AbstractC62092re.A06(interfaceExecutorC879147rARm2, eCr);
                    C18P.A1A(mailboxFutureImplA063, interfaceExecutorC879147rARm2, new EDN(mailboxFutureImplA063, privacyContextA002, f7n, 54), false);
                    listenableFutureA02 = settableFutureA0f2;
                    c4lw = c30217EDn.A0D;
                    listenableFuture = listenableFutureA02;
                    ECI.A1L(c0m4, c4lw, listenableFuture);
                    break;
                }
                break;
            case 16:
                if (set.contains("fb_friend_updates")) {
                    C30217EDn c30217EDn2 = (C30217EDn) this.A00;
                    ListenableFuture listenableFutureA00 = C30217EDn.A00(c30217EDn2);
                    c4lw = c30217EDn2.A0C;
                    c0m4 = c30217EDn2.A08.A00;
                    listenableFuture = listenableFutureA00;
                    ECI.A1L(c0m4, c4lw, listenableFuture);
                    break;
                }
                break;
            case 17:
                if (set.contains("content_discovery_life_events")) {
                    c30217EDn = (C30217EDn) this.A00;
                    C2AH c2ahA01 = C30217EDn.A01(c30217EDn);
                    C4LW c4lw3 = c30217EDn.A0C;
                    c0m4 = c30217EDn.A0A.A00;
                    ECI.A1L(c0m4, c4lw3, c2ahA01);
                    listenableFutureA02 = C30217EDn.A02(c30217EDn);
                    c4lw = c30217EDn.A0D;
                    listenableFuture = listenableFutureA02;
                    ECI.A1L(c0m4, c4lw, listenableFuture);
                    break;
                }
                break;
            case 18:
                if (set.contains("ContactNamoji")) {
                    G5O g5o = (G5O) this.A00;
                    ((F81) C273418w.A0D(g5o.A05)).A00(ECr.A00(g5o, 109), g5o.A00);
                    break;
                }
                break;
            default:
                if (set != null) {
                    GzF gzF = (GzF) this.A00;
                    if (set.contains("recent_calls")) {
                        gzF.A03.A00();
                        break;
                    }
                }
                break;
        }
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
        Iterable iterable;
        if (10 - this.f1638$t == 0) {
            boolean zA0V = C24750yX.A0V(set, map);
            if (set.contains(C18M.A00(1947))) {
                ThreadListItemSupplierImplementation threadListItemSupplierImplementation = (ThreadListItemSupplierImplementation) this.A00;
                if (threadListItemSupplierImplementation.A0d) {
                    ThreadListItemSupplierImplementation.A05(threadListItemSupplierImplementation);
                } else {
                    threadListItemSupplierImplementation.A0c = zA0V;
                }
                Object obj = map.get(C18M.A00(786));
                if (!(obj instanceof Set) || (iterable = (Iterable) obj) == null) {
                    return;
                }
                AbstractC12100Xa.A0b(", ", "", "", iterable, null, -1);
            }
        }
    }
}
