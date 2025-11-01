package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Amb */
/* loaded from: classes6.dex */
public final class C22497Amb implements InterfaceC76223ei {

    /* renamed from: $t */
    public final int f953$t;
    public final Object A00;

    @NeverInline
    public C22497Amb(Object obj, int i) {
        this.f953$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:207:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:233:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC76223ei
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void CXC(Set set) throws NumberFormatException {
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxFutureImpl mailboxFutureImplA06;
        MailboxCallback edn;
        MailboxFeature mailboxFeatureA0Z;
        long j;
        PrivacyContext privacyContextA0c;
        int i;
        C27361CtQ c27361CtQ;
        C23949BSm c23949BSm;
        String str;
        C27361CtQ c27361CtQ2;
        C23949BSm c23949BSm2;
        String str2;
        Number number;
        C23883BPk c23883BPk;
        switch (this.f953$t) {
            case 0:
                if (set.contains("get_all_chat_templates")) {
                    D55 d55 = (D55) this.A00;
                    C52742Wq c52742Wq = (C52742Wq) C273418w.A0D(d55.A07);
                    PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(d55.A09).A00("369054765319706");
                    C22388Ako c22388AkoA00 = C22388Ako.A00(d55, 38);
                    z = false;
                    interfaceExecutorC879147rARm = c52742Wq.mMailboxApiHandleMetaProvider.ARm(0);
                    mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22388AkoA00);
                    edn = new EDN(c52742Wq, mailboxFutureImplA06, privacyContextA00, 11);
                    if (interfaceExecutorC879147rARm.CtE(edn)) {
                        mailboxFutureImplA06.cancel(z);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (set == null || !set.contains("filtered_threads_ranges_info")) {
                    return;
                }
                D3T.A00((D3T) this.A00);
                return;
            case 2:
                C24750yX.A0G(set, 0);
                if (set.contains("CUKShouldShowCombinedThreadCreation")) {
                    C29054DmG.A04(this.A00, null, AbstractC93754aD.A10(), 13);
                    return;
                }
                return;
            case 3:
                C24750yX.A0G(set, 0);
                if (set.contains("CUKIsInteropOptedIn")) {
                    C29054DmG.A04(this.A00, null, AbstractC93754aD.A10(), 14);
                    return;
                }
                return;
            case 4:
                if (!set.contains("get_community_rules")) {
                    return;
                }
                CVL cvl = (CVL) this.A00;
                C273418w c273418wA0F = AbstractC22354AkF.A0F();
                mailboxFeatureA0Z = AbstractC22357AkI.A0Z(cvl.A04);
                j = cvl.A00;
                privacyContextA0c = AbstractC22361AkM.A0c(cvl.A05);
                C22463Am3 c22463Am3A00 = C22463Am3.A00(c273418wA0F, cvl, 42);
                z = false;
                interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22463Am3A00);
                i = 3;
                edn = new C35646Gwv(i, j, privacyContextA0c, mailboxFeatureA0Z, mailboxFutureImplA06);
                if (interfaceExecutorC879147rARm.CtE(edn)) {
                }
                break;
            case 5:
                if (!set.contains("get_community_joined_channel") || (c23949BSm = (c27361CtQ = (C27361CtQ) this.A00).A07) == null || (str = c23949BSm.A01) == null) {
                    return;
                }
                ((D4S) C273418w.A0D(c27361CtQ.A01)).A00("thread_type_mutation_start");
                mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c27361CtQ.A03);
                j = Long.parseLong(str);
                privacyContextA0c = AbstractC22357AkI.A0f(c27361CtQ.A05).A00("1897100123826373");
                C28271DSr c28271DSr = new C28271DSr(str, c27361CtQ, 1);
                z = false;
                interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c28271DSr);
                i = 12;
                edn = new C35646Gwv(i, j, privacyContextA0c, mailboxFeatureA0Z, mailboxFutureImplA06);
                if (interfaceExecutorC879147rARm.CtE(edn)) {
                }
                break;
            case 6:
                if (!set.contains(ECE.A00(524)) || (c23949BSm2 = (c27361CtQ2 = (C27361CtQ) this.A00).A07) == null || (str2 = c23949BSm2.A01) == null || (number = (Number) c23949BSm2.A00) == null) {
                    return;
                }
                long jLongValue = number.longValue();
                ((D4S) C273418w.A0D(c27361CtQ2.A01)).A00("join_listener_start");
                ((C52742Wq) C273418w.A0D(c27361CtQ2.A03)).A01(new C28271DSr(str2, c27361CtQ2, 2), AbstractC22357AkI.A0f(c27361CtQ2.A05).A00("1897100123826373"), jLongValue);
                return;
            case 7:
                if (!set.contains("get_community_members_range")) {
                    if (set.contains("get_community_member")) {
                        C23116AxS.A00((C23116AxS) this.A00);
                        return;
                    }
                    return;
                } else {
                    C23116AxS c23116AxS = (C23116AxS) this.A00;
                    long j2 = c23116AxS.A01;
                    C52742Wq c52742Wq2 = (C52742Wq) AbstractC29061Hl.A06(c23116AxS.A03, 65699);
                    boolean z2 = c23116AxS.A0H;
                    c52742Wq2.A0E(C22388Ako.A00(c23116AxS, 60), AbstractC22361AkM.A0c(c23116AxS.A06), c23116AxS.A00, j2, z2);
                    return;
                }
            case 8:
                C24750yX.A0G(set, 0);
                if (set.contains("group_membership_requests")) {
                    CZR czr = (CZR) this.A00;
                    C22388Ako.A04(((C140206hE) C273418w.A0D(czr.A0B)).A00(null, AbstractC22356AkH.A0k(czr.A01())), czr, 68);
                    return;
                }
                return;
            case 9:
                if (set.contains("encrypted_backups_banners_list")) {
                    CVN cvn = (CVN) this.A00;
                    ((C23O) C273418w.A0D(cvn.A05)).A00(new C22366AkS(cvn, 15));
                    return;
                }
                return;
            case 10:
                if (set.contains("eb_pin_reminder_banner_list")) {
                    C27324Csg.A00((C27324Csg) this.A00);
                    return;
                }
                return;
            case 11:
                C28039DJk c28039DJk = (C28039DJk) this.A00;
                if (!set.contains(c28039DJk.A04) || (c23883BPk = c28039DJk.A02) == null) {
                    return;
                }
                C22458Aly.A03(c23883BPk, c28039DJk, AbstractC42831uN.A02(c28039DJk.A05), 48);
                return;
            case 12:
                C24750yX.A0G(set, 0);
                if (set.contains(C18M.A00(304))) {
                    C25707C6e c25707C6e = (C25707C6e) this.A00;
                    C23150Ay2 c23150Ay2 = c25707C6e.A04;
                    if (c23150Ay2 != null) {
                        c23150Ay2.A02();
                        C23150Ay2 c23150Ay22 = c25707C6e.A04;
                        if (c23150Ay22 != null) {
                            c23150Ay22.A03();
                            C23150Ay2 c23150Ay23 = c25707C6e.A04;
                            if (c23150Ay23 != null) {
                                C273418w.A0J(c23150Ay23.A04, C28534DcO.A00(c23150Ay23, 50), ((C1XT) C273418w.A0D(c23150Ay23.A05)).A04());
                                return;
                            }
                        }
                    }
                    C24750yX.A0O("viewModel");
                    throw C0RU.createAndThrow();
                }
                return;
            case 13:
                if (!set.contains("public_chats_members_list_range")) {
                    if (set.contains("public_chats_members_list")) {
                        C23115AxR c23115AxR = (C23115AxR) this.A00;
                        C23115AxR.A00(c23115AxR.A01, c23115AxR);
                        return;
                    }
                    return;
                }
                C23115AxR c23115AxR2 = (C23115AxR) this.A00;
                MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A04(c23115AxR2.A00, c23115AxR2.A01, 68617);
                long jA0w = c23115AxR2.A03.A0w();
                int i2 = c23115AxR2.A04.value;
                C22388Ako c22388AkoA002 = C22388Ako.A00(c23115AxR2, 111);
                z = false;
                interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22388AkoA002);
                edn = new DT1(i2, 6, jA0w, mailboxFeature, mailboxFutureImplA06);
                if (interfaceExecutorC879147rARm.CtE(edn)) {
                }
                break;
            default:
                if (set.contains("fetch_color_filter_setting")) {
                    C96934gO c96934gO = (C96934gO) this.A00;
                    C1E6.A0D(C28534DcO.A00(c96934gO, 72), c96934gO.A00());
                    return;
                }
                return;
        }
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }
}
