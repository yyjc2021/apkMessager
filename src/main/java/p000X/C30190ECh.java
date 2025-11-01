package p000X;

import com.facebook.advancedcryptotransport.mca.MailboxAdvancedCryptoTransportJNI;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.ECh */
/* loaded from: classes7.dex */
public final class C30190ECh implements MailboxCallback {

    /* renamed from: $t */
    public final int f1608$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C30190ECh(Object obj, Object obj2, int i) {
        this.f1608$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        Object mailboxNullable;
        MailboxFeature.DbConnectionResolutionCallback ecv;
        String str;
        String str2;
        Number number;
        InterfaceC36417HRx interfaceC36417HRx;
        ImmutableList immutableListM410of;
        ThreadKey threadKeyA01;
        String strA0z;
        Mailbox mailbox2;
        MailboxFutureImpl mailboxFutureImpl2;
        MailboxNullable mailboxNullableA0R;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA02;
        String str3;
        String str4;
        Object obj2;
        Mailbox mailbox3;
        MailboxFutureImpl mailboxFutureImpl3;
        int i;
        boolean z;
        MailboxFeature.DbConnectionResolutionCallback ecv2;
        String str5;
        String str6;
        switch (this.f1608$t) {
            case 0:
                Object objDispatchOO = MailboxAdvancedCryptoTransportJNI.dispatchOO(18, obj);
                MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) this.A01;
                if (objDispatchOO == null) {
                    objDispatchOO = null;
                }
                mailboxObservableImpl.setResult(ECF.A0x(objDispatchOO));
                return;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullable = new MailboxNullable(null);
                ecv = new ECV(this, 8);
                str = "MCAMailboxBadgeCount";
                str2 = "UnreadUnmutedThreadsCount";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullable, 0, 1, str, str2, ecv);
                return;
            case 2:
                mailbox3 = (Mailbox) obj;
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A01;
                i = 0;
                z = false;
                ecv2 = new ECV(this, 111);
                str5 = "MCAMailboxMemories";
                str6 = "FetchMemoriesForInboxTray";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox3, mailboxFutureImpl3, z, i, 1, str5, str6, ecv2);
                return;
            case 3:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                ((Function1) this.A00).invoke(new G00((ThreadKey) this.A01, (mailboxNullable2 == null || (number = (Number) mailboxNullable2.value) == null) ? 0L : number.longValue()));
                return;
            case 4:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e == null || C18N.A04(ecsA0e) <= 0) {
                    interfaceC36417HRx = (InterfaceC36417HRx) this.A00;
                    immutableListM410of = ImmutableList.m410of();
                } else {
                    interfaceC36417HRx = (InterfaceC36417HRx) this.A00;
                    C066307b c066307bA14 = AbstractC22359AkK.A14(ecsA0e);
                    C119485kD c119485kD = (C119485kD) this.A01;
                    ArrayList arrayListA1S = AnonymousClass177.A1S(c066307bA14);
                    Iterator it = c066307bA14.iterator();
                    while (it.hasNext()) {
                        int iA00 = ((AbstractC09700Me) it).A00();
                        FbUserSession fbUserSession = c119485kD.A00;
                        long jA07 = AbstractC22353AkE.A07(ecsA0e, iA00, 0);
                        switch (((C2M8) C273418w.A0D(c119485kD.A02)).A00(ecsA0e.mResultSet.getInteger(iA00, 12)).ordinal()) {
                            case 0:
                                threadKeyA01 = ECI.A0P(fbUserSession, jA07);
                                strA0z = threadKeyA01.A0z();
                                break;
                            case 1:
                                threadKeyA01 = ThreadKey.A0A(jA07);
                                strA0z = threadKeyA01.A0z();
                                break;
                            case 12:
                                threadKeyA01 = ThreadKey.A02(jA07);
                                strA0z = threadKeyA01.A0z();
                                break;
                            case 13:
                                threadKeyA01 = ThreadKey.A01(jA07);
                                strA0z = threadKeyA01.A0z();
                                break;
                            case 16:
                                threadKeyA01 = ThreadKey.A05(jA07);
                                strA0z = threadKeyA01.A0z();
                                break;
                            case 23:
                                threadKeyA01 = ThreadKey.A0D(jA07);
                                strA0z = threadKeyA01.A0z();
                                break;
                            default:
                                strA0z = null;
                                break;
                        }
                        LiveLocationSession liveLocationSession = null;
                        if (strA0z != null) {
                            String strA10 = ECH.A10(null, ecsA0e.mResultSet.getNullableLong(iA00, 2));
                            long j = ecsA0e.mResultSet.getLong(iA00, 7);
                            C2N6.A07(strA0z, "groupishId");
                            String strValueOf = strA10 == null ? String.valueOf(ecsA0e.mResultSet.getNullableLong(iA00, 1)) : strA10;
                            C2N6.A07(strValueOf, "sessionId");
                            LiveLocationSession liveLocationSession2 = new LiveLocationSession(null, AbstractC22357AkI.A0v(ecsA0e, iA00), strA0z, null, ECH.A10(null, ecsA0e.mResultSet.getNullableLong(iA00, 10)), strValueOf, "", ECS.A00(ecsA0e, iA00, 12), j, ecsA0e.mResultSet.getLong(iA00, 6), AnonymousClass001.A1T(strA10));
                            if ((ECS.A00(ecsA0e, iA00, 12) == -1 || ECS.A00(ecsA0e, iA00, 12) == -2) && !C18O.A1Y(ecsA0e.mResultSet.getNullableBoolean(iA00, 11), true)) {
                                C119555kK c119555kK = (C119555kK) AbstractC29061Hl.A06(fbUserSession, 65708);
                                ((C34964GiH) AbstractC29061Hl.A06(fbUserSession, 100930)).DDP(new C34582Gbt(), liveLocationSession2);
                                c119555kK.A00(null, C8A2.A01(strA0z).A0x());
                            } else {
                                liveLocationSession = liveLocationSession2;
                            }
                        }
                        arrayListA1S.add(liveLocationSession);
                    }
                    immutableListM410of = ImmutableList.copyOf((Collection) AbstractC12100Xa.A0j(arrayListA1S));
                }
                interfaceC36417HRx.onSuccess(immutableListM410of);
                return;
            case 5:
                MailboxNullable mailboxNullable3 = (MailboxNullable) obj;
                if (mailboxNullable3 == null || (obj2 = mailboxNullable3.value) == null || ((ECS) obj2).mResultSet.getCount() <= 0) {
                    return;
                }
                HN4 hn4 = (HN4) this.A01;
                ((ECS) mailboxNullable3.value).mResultSet.getInteger(0, 1);
                ((ECS) mailboxNullable3.value).mResultSet.getBoolean(0, 2);
                hn4.C63(((ECS) mailboxNullable3.value).mResultSet.getBoolean(0, 4));
                return;
            case 6:
                C5QB c5qb = (C5QB) obj;
                Number number2 = c5qb.A02;
                if (number2 != null) {
                    int iIntValue = number2.intValue();
                    synchronized (C5QC.A01) {
                        C5QC.A00 = iIntValue;
                    }
                }
                C2JS c2js = c5qb.A00;
                C2JT c2jt = c5qb.A01;
                ArrayList arrayList = new ArrayList();
                Object next = null;
                if (c2js == null || c2jt == null) {
                    C18960nH.A0G("MsysAdvancedCryptoLookupService", "orcaThreadList/orcaParticipantList == null");
                } else if (c2js.mResultSet.getCount() == 0) {
                    C18960nH.A0F("MsysAdvancedCryptoLookupService", "orcaThreadList.count() == 0");
                } else {
                    ArrayList arrayListA00 = c2jt.A00();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it2 = arrayListA00.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        C50792Lr c50792Lr = (C50792Lr) next2;
                        List listA1H = AbstractC16250gj.A1H(c50792Lr.A0E, c50792Lr.A08);
                        Object arrayList2 = linkedHashMap.get(listA1H);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            linkedHashMap.put(listA1H, arrayList2);
                        }
                        ((List) arrayList2).add(next2);
                    }
                    ArrayList arrayListA002 = c2js.A00();
                    C5Q4 c5q4 = (C5Q4) this.A01;
                    Iterator it3 = arrayListA002.iterator();
                    while (it3.hasNext()) {
                        C50802Ls c50802Ls = (C50802Ls) it3.next();
                        List list = (List) linkedHashMap.get(AbstractC16250gj.A1H(c50802Ls.A1V, Integer.valueOf(c50802Ls.A0B)));
                        if (list == null) {
                            list = C17700kr.A00;
                        }
                        ThreadSummary threadSummary = ((C45G) c5q4.A08.A00.get()).A09(c50802Ls, list, null).A00;
                        C24750yX.A0C(threadSummary);
                        arrayList.add(threadSummary);
                    }
                    Iterator it4 = arrayList.iterator();
                    if (it4.hasNext()) {
                        next = it4.next();
                        if (it4.hasNext()) {
                            long j2 = ((ThreadSummary) next).A0A;
                            do {
                                Object next3 = it4.next();
                                long j3 = ((ThreadSummary) next3).A0A;
                                if (j2 < j3) {
                                    next = next3;
                                    j2 = j3;
                                }
                            } while (it4.hasNext());
                        }
                    }
                }
                ((AbstractC62992t9) this.A00).set(next);
                return;
            case 7:
                Object obj3 = ((MailboxNullable) obj).value;
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A01;
                if (obj3 == null) {
                    abstractC62992t9.setException(AnonymousClass001.A0P("server thread key is null"));
                    return;
                } else {
                    abstractC62992t9.set(obj3.toString());
                    return;
                }
            case 8:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 114);
                str3 = "MCAMailboxMessengerFolderMetadata";
                str4 = "FolderMetadataInteropFolder";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, mailboxNullableA0R, 0, 0, str3, str4, dbConnectionResolutionCallbackA02);
                return;
            case 9:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullable = new C34056G2g();
                ecv = ECV.A02(this, 118);
                str = "MCAMailboxMessengerSafeBrowsing";
                str2 = "GetPreloadQueryBuilderData";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullable, 0, 1, str, str2, ecv);
                return;
            case 10:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = new MailboxNullable(null);
                dbConnectionResolutionCallbackA02 = new ECV(this, 130);
                str3 = "MCAMailboxOrcaContactList";
                str4 = "OrcaContactPresenceList";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, mailboxNullableA0R, 0, 0, str3, str4, dbConnectionResolutionCallbackA02);
                return;
            case 11:
                MailboxFutureImpl mailboxFutureImpl4 = (MailboxFutureImpl) this.A01;
                MailboxNullable mailboxNullableA0R2 = AbstractC165617oR.A0R();
                ECV ecvA02 = ECV.A02(this, 158);
                L7B l7b = C5Y9.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl4, mailboxNullableA0R2, 0, 1, "MCAMailboxReplyReminder", "RemovePresentedReplyReminders", ecvA02);
                return;
            case 12:
                MailboxFutureImpl mailboxFutureImpl5 = (MailboxFutureImpl) this.A01;
                MailboxNullable mailboxNullableA0R3 = AbstractC165617oR.A0R();
                C30184ECb c30184ECbA00 = C30184ECb.A00(this, 62);
                L7B l7b2 = F86.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl5, mailboxNullableA0R3, 0, 0, "MCAMailboxThread", "HasPendingThreads", c30184ECbA00);
                return;
            case 13:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = new MailboxNullable(null);
                dbConnectionResolutionCallbackA02 = new C30184ECb(this, 64);
                str3 = "MCAMailboxThreadList";
                str4 = "GetFavoritedThreadsCount";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, mailboxNullableA0R, 0, 0, str3, str4, dbConnectionResolutionCallbackA02);
                return;
            case 14:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullable = new MailboxNullable(null);
                ecv = new C30184ECb(this, 66);
                str = "MCAMailboxUnifiedBadgeCount";
                str2 = "UnifiedTopThreadsAndMissedCallsBadgeCount";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullable, 0, 1, str, str2, ecv);
                return;
            default:
                mailbox3 = (Mailbox) obj;
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A01;
                i = 0;
                z = false;
                ecv2 = C30184ECb.A00(this, 68);
                str5 = "MCAMailboxUrlBlackhole";
                str6 = "BlackholeResetUrls";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox3, mailboxFutureImpl3, z, i, 1, str5, str6, ecv2);
                return;
        }
    }
}
