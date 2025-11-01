package p000X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.adminactions.logging.AdminActionsLoggingExtras;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.8Wo */
/* loaded from: classes5.dex */
public final class C177708Wo {
    public int A00;
    public MutableLiveData A01;
    public final C22G A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C22724AqU A07;
    public final C273418w A08;

    public C177708Wo(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 16585);
        this.A06 = C273518x.A00(68574);
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 65699);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 66922);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 100309);
        this.A02 = (C22G) C272118f.A01(67682);
        this.A07 = (C22724AqU) AbstractC272018e.A05(83048);
        this.A01 = new MutableLiveData();
    }

    public static final C52742Wq A00(C177708Wo c177708Wo) {
        return (C52742Wq) C273418w.A0D(c177708Wo.A08);
    }

    public static final String A01(Boolean bool) {
        return C18O.A1Y(bool, true) ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT;
    }

    public static final LinkedHashMap A02(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        return C05A.A07(C18N.A17("delete_posts", A01(bool)), C18N.A17("delete_comments", A01(bool2)), C18N.A17("delete_poll_options", A01(bool3)), C18N.A17("delete_pending_invites", A01(bool4)));
    }

    public final MutableLiveData A03(int i, long j, long j2, long j3) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        C52742Wq c52742WqA00 = A00(this);
        long jA00 = C1289065j.A00(j, Long.valueOf(j2));
        PrivacyContext privacyContextA00 = ((C48272Au) C273418w.A0D(this.A06)).A00("447151659733423");
        C187738sR c187738sR = new C187738sR(mutableLiveData, this, 13);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52742WqA00.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c187738sR);
        if (!interfaceExecutorC879147rARm.CtE(new ENI(i, 0, jA00, j3, c52742WqA00, mailboxFutureImplA06, privacyContextA00))) {
            mailboxFutureImplA06.cancel(false);
        }
        return mutableLiveData;
    }

    public final MutableLiveData A04(Context context, int i, long j) {
        String str;
        String strA00;
        C24750yX.A0G(context, 2);
        MutableLiveData mutableLiveData = new MutableLiveData();
        C52742Wq c52742WqA00 = A00(this);
        PrivacyContext privacyContextA00 = ((C48272Au) C273418w.A0D(this.A06)).A00("447151659733423");
        C187738sR c187738sR = new C187738sR(mutableLiveData, this, 4);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52742WqA00.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c187738sR);
        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C56267RzJ(i, 0, j, c52742WqA00, mailboxFutureImplA06, privacyContextA00), false);
        String str2 = "invited_to_be_admin_popup";
        String strA002 = AbstractC76793hO.A00(56);
        if (i != 0) {
            strA00 = AbstractC22351AkC.A00(22);
            if (i != 1) {
                str2 = "invited_to_be_mod_popup";
                if (i != 2) {
                    str = "decline_to_be_moderator";
                } else {
                    str = "accept_to_be_moderator";
                    strA00 = strA002;
                }
            } else {
                str = "decline_to_be_admin";
            }
        } else {
            str = "accept_to_be_admin";
            strA00 = strA002;
        }
        this.A07.A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(j), null, null, null, strA00, str2, str, C18M.A00(1078), null, null));
        return mutableLiveData;
    }

    public final MutableLiveData A05(Context context, Long l, Long l2, long j, long j2) {
        C24750yX.A0G(context, 2);
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (l != null) {
            long jA00 = C1289065j.A00(l.longValue(), l2);
            AbstractC45281yp.A00(new C28267DSn(mutableLiveData, this, jA00), (C4GJ) C273418w.A0D(this.A05));
            C52742Wq c52742WqA00 = A00(this);
            int i = CommunityMemberListSource.A0I.value;
            Long lValueOf = Long.valueOf(j2);
            PrivacyContext privacyContextA00 = ((C48272Au) C273418w.A0D(this.A06)).A00("447151659733423");
            C187358rd c187358rd = new C187358rd(this, 4);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52742WqA00.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c187358rd);
            if (!interfaceExecutorC879147rARm.CtE(new C59039ThE(c52742WqA00, mailboxFutureImplA06, privacyContextA00, lValueOf, i, jA00, j))) {
                mailboxFutureImplA06.cancel(false);
            }
        }
        return mutableLiveData;
    }

    public final MutableLiveData A06(C5SY c5sy, Integer num, long j) {
        C24750yX.A0G(num, 0);
        MutableLiveData mutableLiveData = new MutableLiveData();
        C52742Wq c52742WqA00 = A00(this);
        int i = c5sy.value;
        int i2 = num.intValue() != 0 ? 1 : 0;
        C187738sR c187738sR = new C187738sR(mutableLiveData, this, 11);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c52742WqA00, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c187738sR);
        if (!interfaceExecutorC879147rA0P.CtE(new C59019Tgq(c52742WqA00, mailboxFutureImplA06, mailboxFutureImplA04, i, i2, j))) {
            mailboxFutureImplA04.cancel(false);
            mailboxFutureImplA06.cancel(false);
        }
        return mutableLiveData;
    }

    public final MutableLiveData A07(C5SY c5sy, Integer num, List list, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P;
        MailboxFutureImpl mailboxFutureImplA04;
        MailboxFutureImpl mailboxFutureImplA06;
        C59053ThS c59053ThS;
        C24750yX.A0G(num, 0);
        MutableLiveData mutableLiveData = new MutableLiveData();
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            C52742Wq c52742WqA00 = A00(this);
            int i = c5sy.value;
            if (iIntValue != 1) {
                C187738sR c187738sR = new C187738sR(mutableLiveData, this, 10);
                interfaceExecutorC879147rA0P = C18N.A0P(c52742WqA00, 0);
                mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c187738sR);
                c59053ThS = new C59053ThS(c52742WqA00, mailboxFutureImplA06, mailboxFutureImplA04, list, i, 0, j);
            } else {
                C187738sR c187738sR2 = new C187738sR(mutableLiveData, this, 9);
                interfaceExecutorC879147rA0P = C18N.A0P(c52742WqA00, 0);
                mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c187738sR2);
                c59053ThS = new C59053ThS(c52742WqA00, mailboxFutureImplA06, mailboxFutureImplA04, list, i, 1, j);
            }
        } else {
            C52742Wq c52742WqA002 = A00(this);
            int i2 = c5sy.value;
            C187738sR c187738sR3 = new C187738sR(mutableLiveData, this, 8);
            interfaceExecutorC879147rA0P = C18N.A0P(c52742WqA002, 0);
            mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c187738sR3);
            c59053ThS = new C59053ThS(c52742WqA002, mailboxFutureImplA06, mailboxFutureImplA04, list, i2, 2, j);
        }
        if (!interfaceExecutorC879147rA0P.CtE(c59053ThS)) {
            mailboxFutureImplA04.cancel(false);
            mailboxFutureImplA06.cancel(false);
        }
        return mutableLiveData;
    }

    public final MutableLiveData A08(ParcelableSecondaryData parcelableSecondaryData, Boolean bool, Boolean bool2, Long l, Long l2, String str, List list, int i, long j, long j2, long j3) {
        String str2;
        String str3;
        AdminActionsLoggingExtras adminActionsLoggingExtras;
        LinkedHashMap linkedHashMapA0w = null;
        if (i != 0) {
            str2 = "unsuspend_member_in_group_confirmed";
            str3 = "unsuspend_member_button";
        } else {
            str2 = "suspend_member_in_group_confirmed";
            str3 = "suspend_member_button";
            if (l2 != null && bool != null) {
                linkedHashMapA0w = AbstractC165637oT.A0w(C18M.A00(508), String.valueOf(l2.longValue() * 1000), C18N.A17("share_status", A01(bool)));
                linkedHashMapA0w.put(AbstractC22351AkC.A00(143), A01(bool2));
            }
        }
        this.A07.A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(j3), String.valueOf(j), String.valueOf(l), String.valueOf(j2), str3, AbstractC22351AkC.A00(80), str2, (parcelableSecondaryData == null || (adminActionsLoggingExtras = (AdminActionsLoggingExtras) ParcelableSecondaryData.A01(parcelableSecondaryData, AdminActionsLoggingExtras.class, null)) == null) ? null : adminActionsLoggingExtras.A01, null, linkedHashMapA0w));
        MutableLiveData mutableLiveData = new MutableLiveData();
        C52742Wq c52742WqA00 = A00(this);
        long jA00 = C1289065j.A00(j, Long.valueOf(j3));
        Long lValueOf = Long.valueOf(AbstractC93754aD.A0A(l2));
        Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
        C187738sR c187738sR = new C187738sR(mutableLiveData, this, 12);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52742WqA00.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c187738sR);
        if (!interfaceExecutorC879147rARm.CtE(new C59077Thq(c52742WqA00, mailboxFutureImplA06, boolValueOf, lValueOf, str, list, i, jA00, j2))) {
            mailboxFutureImplA06.cancel(false);
        }
        return mutableLiveData;
    }

    public final MutableLiveData A09(ParcelableSecondaryData parcelableSecondaryData, Long l, int i, long j, long j2, long j3, long j4, boolean z, boolean z2) {
        AdminActionsLoggingExtras adminActionsLoggingExtras;
        Boolean boolValueOf = Boolean.valueOf(z);
        LinkedHashMap linkedHashMapA02 = A02(boolValueOf, boolValueOf, boolValueOf, boolValueOf);
        linkedHashMapA02.put(AbstractC22351AkC.A00(143), A01(Boolean.valueOf(z2)));
        this.A07.A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(j4), String.valueOf(j), String.valueOf(l), String.valueOf(j2), "block_from_group_button", "messenger", "group_admin_block_participant", (parcelableSecondaryData == null || (adminActionsLoggingExtras = (AdminActionsLoggingExtras) ParcelableSecondaryData.A01(parcelableSecondaryData, AdminActionsLoggingExtras.class, null)) == null) ? null : adminActionsLoggingExtras.A01, null, linkedHashMapA02));
        MutableLiveData mutableLiveData = new MutableLiveData();
        C52742Wq c52742WqA00 = A00(this);
        long jA00 = C1289065j.A00(j, Long.valueOf(j4));
        PrivacyContext privacyContextA00 = ((C48272Au) C273418w.A0D(this.A06)).A00("447151659733423");
        C187738sR c187738sR = new C187738sR(mutableLiveData, this, 7);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52742WqA00.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c187738sR);
        if (!interfaceExecutorC879147rARm.CtE(new C59088Ti1(c52742WqA00, mailboxFutureImplA06, privacyContextA00, i, jA00, j2, j3, z, z, z, z))) {
            mailboxFutureImplA06.cancel(false);
        }
        return mutableLiveData;
    }

    public final MutableLiveData A0A(Integer num, long j, long j2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P;
        MailboxFutureImpl mailboxFutureImplA04;
        MailboxFutureImpl mailboxFutureImplA06;
        int i;
        C24750yX.A0G(num, 2);
        MutableLiveData mutableLiveData = new MutableLiveData();
        int iIntValue = num.intValue();
        C56583SIx c56583SIx = (C56583SIx) C273418w.A0D(this.A04);
        if (iIntValue != 0) {
            C187738sR c187738sR = new C187738sR(mutableLiveData, this, 6);
            interfaceExecutorC879147rA0P = C18N.A0P(c56583SIx, 0);
            mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c187738sR);
            i = 7;
        } else {
            C187738sR c187738sR2 = new C187738sR(mutableLiveData, this, 5);
            interfaceExecutorC879147rA0P = C18N.A0P(c56583SIx, 0);
            mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c187738sR2);
            i = 6;
        }
        if (!interfaceExecutorC879147rA0P.CtE(new C59115TiS(mailboxFutureImplA06, mailboxFutureImplA04, c56583SIx, i, j, j2))) {
            mailboxFutureImplA04.cancel(false);
            mailboxFutureImplA06.cancel(false);
        }
        return mutableLiveData;
    }

    public final void A0B(long j, long j2, long j3) {
        C52742Wq c52742WqA00 = A00(this);
        AFA afa = AFA.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52742WqA00.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, afa);
        if (interfaceExecutorC879147rARm.CtE(new C58999TgW(c52742WqA00, mailboxFutureImplA06, j, j2, j3))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
