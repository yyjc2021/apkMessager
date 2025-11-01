package p000X;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.encryptedbackups.statemanager.model.RecoveryCodeGenerationException;
import com.facebook.advancedcryptotransport.model.SecurityAlert;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.encryptedbackups.mca.MailboxEncryptedBackupsJNI;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.friending.messenger.MessengerQPMoreDetailsActivity;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.communitymessaging.adminactions.mutememberoptions.model.CommunityRule;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import com.facebook.messaging.communitymessaging.model.CommunityNewBadgeStatus;
import com.facebook.messaging.communitymessaging.model.MemberRequestApprovalSetting;
import com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.model.DeviceInfo;
import com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.model.UserAction;
import com.facebook.messaging.encryptedbackups.utils.lce.Lce;
import com.facebook.messaging.encryptedbackups.utils.lce.MaybeRetryableError;
import com.facebook.messaging.memories.e2ee.OnDeviceMemoriesController;
import com.facebook.messaging.memories.model.MemoryListItemModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummary;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.msys.cql.dataclasses.ThreadMetadataAdapter;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.stickers.model.Sticker;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Am3 */
/* loaded from: classes6.dex */
public final class C22463Am3 implements MailboxCallback {

    /* renamed from: $t */
    public final int f934$t;
    public final Object A00;
    public final Object A01;

    public C22463Am3(C26925Clo c26925Clo, C27354CtI c27354CtI, int i) {
        this.f934$t = i;
        if (56 - i != 0) {
            this.A01 = c27354CtI;
            this.A00 = c26925Clo;
        } else {
            this.A00 = c26925Clo;
            this.A01 = c27354CtI;
        }
    }

    public static C22463Am3 A00(Object obj, Object obj2, int i) {
        return new C22463Am3(obj, obj2, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(int i, Object obj, Object obj2) throws NumberFormatException {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullableA0R;
        C22420AlK c22420AlKA01;
        String str;
        String str2;
        C22463Am3 c22463Am3;
        Object obj3;
        List listA02;
        Object obj4;
        boolean z;
        Integer nullableInteger;
        switch (i) {
            case 59:
                A05(obj2, obj);
                break;
            case 60:
                A0B(obj2, obj);
                break;
            case 61:
                A0A(obj2, obj);
                break;
            case 62:
                C22463Am3 c22463Am32 = (C22463Am3) obj;
                ECS ecsA0e = AbstractC22352AkD.A0e(obj2);
                if (ecsA0e != null) {
                    int iA04 = C18N.A04(ecsA0e);
                    z = false;
                    if ((Integer.valueOf(iA04) == null || iA04 != 0) && ((nullableInteger = ecsA0e.mResultSet.getNullableInteger(0, 3)) == null || nullableInteger.intValue() != 0)) {
                        z = true;
                    }
                }
                B4Y b4y = (B4Y) c22463Am32.A01;
                b4y.A0D = z;
                b4y.A0B = z;
                B4Y.A01(b4y);
                ((AbstractC89134Dp) c22463Am32.A00).DGk();
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                C22463Am3 c22463Am33 = (C22463Am3) obj;
                MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) obj2;
                mailboxObservableImpl.addResultCallback(new C22570Anp(44, c22463Am33.A00, c22463Am33.A01, mailboxObservableImpl));
                break;
            case 64:
                C22463Am3 c22463Am34 = (C22463Am3) obj;
                ECS ecsA0e2 = AbstractC22352AkD.A0e(obj2);
                if (ecsA0e2 != null) {
                    int iA042 = C18N.A04(ecsA0e2);
                    if (Integer.valueOf(iA042) != null && iA042 == 0) {
                        C25725C6x c25725C6x = (C25725C6x) c22463Am34.A01;
                        if (c25725C6x.A06) {
                            C25725C6x.A01(c25725C6x, (C4GJ) c22463Am34.A00);
                            break;
                        }
                    }
                }
                C25725C6x c25725C6x2 = (C25725C6x) c22463Am34.A01;
                boolean zA1V = ecsA0e2 != null ? AbstractC165627oS.A1V(ecsA0e2.mResultSet.getInteger(0, 0)) : false;
                c25725C6x2.A07 = zA1V;
                c25725C6x2.A07 = zA1V;
                AnonymousClass001.A09().post(new RunnableC28631DeG(c25725C6x2));
                break;
            case 65:
                C22463Am3 c22463Am35 = (C22463Am3) obj;
                C27367CtX c27367CtX = (C27367CtX) c22463Am35.A01;
                if (c27367CtX.A09 && c27367CtX.A08) {
                    CBE cbe = (CBE) AbstractC29061Hl.A06((AnonymousClass473) c22463Am35.A00, 82862);
                    long j = c27367CtX.A00;
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = cbe.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new DT2(9, j, new C25751CBp(interfaceExecutorC879147rARm, cbe), cbe, mailboxFutureImplA04), false);
                    C22388Ako.A04(mailboxFutureImplA04, c27367CtX, 123);
                    break;
                }
                break;
            case 66:
                A09(obj2, obj);
                break;
            case 67:
                c22463Am3 = (C22463Am3) obj;
                C26066CQj c26066CQj = (C26066CQj) obj2;
                C24750yX.A0G(c26066CQj, 0);
                obj4 = c26066CQj.A00;
                listA02 = C27853DAg.A05(!(obj4 instanceof List) ? (List) obj4 : null);
                ((AbstractC62992t9) c22463Am3.A00).set(listA02);
                break;
            case 68:
                c22463Am3 = (C22463Am3) obj;
                C26067CQk c26067CQk = (C26067CQk) obj2;
                C24750yX.A0G(c26067CQk, 0);
                obj4 = c26067CQk.A00;
                listA02 = C27853DAg.A05(!(obj4 instanceof List) ? (List) obj4 : null);
                ((AbstractC62992t9) c22463Am3.A00).set(listA02);
                break;
            case 69:
                c22463Am3 = (C22463Am3) obj;
                C26068CQl c26068CQl = (C26068CQl) obj2;
                C24750yX.A0G(c26068CQl, 0);
                obj4 = c26068CQl.A00;
                listA02 = C27853DAg.A05(!(obj4 instanceof List) ? (List) obj4 : null);
                ((AbstractC62992t9) c22463Am3.A00).set(listA02);
                break;
            case 70:
                c22463Am3 = (C22463Am3) obj;
                C26069CQm c26069CQm = (C26069CQm) obj2;
                C24750yX.A0G(c26069CQm, 0);
                obj4 = c26069CQm.A00;
                listA02 = C27853DAg.A05(!(obj4 instanceof List) ? (List) obj4 : null);
                ((AbstractC62992t9) c22463Am3.A00).set(listA02);
                break;
            case 71:
                A08(obj2, obj);
                break;
            case 72:
                c22463Am3 = (C22463Am3) obj;
                C26099CRs c26099CRs = (C26099CRs) obj2;
                C24750yX.A0G(c26099CRs, 0);
                if (c26099CRs.A01) {
                    obj3 = c26099CRs.A00;
                    listA02 = D8N.A02(!(obj3 instanceof List) ? (List) obj3 : null);
                    ((AbstractC62992t9) c22463Am3.A00).set(listA02);
                    break;
                }
                ((AbstractC62992t9) c22463Am3.A00).set(C17700kr.A00);
                break;
            case 73:
                c22463Am3 = (C22463Am3) obj;
                C26100CRt c26100CRt = (C26100CRt) obj2;
                C24750yX.A0G(c26100CRt, 0);
                if (c26100CRt.A01) {
                    obj3 = c26100CRt.A00;
                    listA02 = D8N.A02(!(obj3 instanceof List) ? (List) obj3 : null);
                    ((AbstractC62992t9) c22463Am3.A00).set(listA02);
                    break;
                }
                ((AbstractC62992t9) c22463Am3.A00).set(C17700kr.A00);
                break;
            case 74:
                A06(obj2, obj);
                break;
            case 75:
                A07(obj2, obj);
                break;
            case 76:
                C22463Am3 c22463Am36 = (C22463Am3) obj;
                C27848D9r c27848D9r = (C27848D9r) c22463Am36.A01;
                ((MailboxObservableImpl) obj2).addResultCallback(C273418w.A0E(c27848D9r.A01), new C22463Am3((E8F) c22463Am36.A00, c27848D9r, 75));
                break;
            case 77:
                C22463Am3 c22463Am37 = (C22463Am3) obj;
                mailbox = (Mailbox) obj2;
                mailboxFutureImpl = (MailboxFutureImpl) c22463Am37.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(c22463Am37, 70);
                str = "MCAMailboxNotificationSettings";
                str2 = "NotificationSettings";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 0, str, str2, c22420AlKA01);
                break;
            case 78:
                C22463Am3 c22463Am38 = (C22463Am3) obj;
                mailbox = (Mailbox) obj2;
                mailboxFutureImpl = (MailboxFutureImpl) c22463Am38.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(c22463Am38, 102);
                str = "MCAMailboxTopBanners";
                str2 = "EbPinReminderBannerList";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 0, str, str2, c22420AlKA01);
                break;
            case 79:
                C22463Am3 c22463Am39 = (C22463Am3) obj;
                C5RU c5ru = (C5RU) obj2;
                C148506w7 c148506w7 = (C148506w7) c22463Am39.A01;
                C24750yX.A0F(c5ru);
                C148506w7.A02(c5ru, (Sticker) c22463Am39.A00, c148506w7, true);
                break;
            case 80:
            case 81:
                C22463Am3 c22463Am310 = (C22463Am3) obj;
                if (!AnonymousClass001.A1U(obj2)) {
                    C273418w.A07(((DYZ) c22463Am310.A01).A01).A06(new RunnableC28671Deu((Context) c22463Am310.A00));
                    break;
                }
                break;
            default:
                A0H(obj2, obj, i);
                break;
        }
    }

    public static void A02(Object obj, Object obj2) {
        C22463Am3 c22463Am3 = (C22463Am3) obj2;
        C25783CCv c25783CCv = (C25783CCv) ((MailboxNullable) obj).value;
        if (c25783CCv == null || C18N.A04(c25783CCv) <= 0) {
            C77 c77 = (C77) c22463Am3.A01;
            if (c77.A07) {
                C77.A01(c77, (C4GJ) c22463Am3.A00);
                return;
            }
            return;
        }
        ThreadMetadataAdapter threadMetadataAdapter = c25783CCv.A00;
        if (threadMetadataAdapter == null) {
            threadMetadataAdapter = new ThreadMetadataAdapter();
            c25783CCv.A00 = threadMetadataAdapter;
        }
        C89174Dt c89174Dt = (C89174Dt) threadMetadataAdapter.getNullableAdaptedObject(0, new C28923Diy(c25783CCv, 6));
        boolean zA0C = c89174Dt != null ? c89174Dt.A00.A0C(736036101) : false;
        C77 c772 = (C77) c22463Am3.A01;
        boolean z = !zA0C;
        c772.A08 = z;
        c772.A08 = z;
        AnonymousClass001.A09().post(new RunnableC28614Ddp(c772));
    }

    public static void A03(Object obj, Object obj2) {
        ECS ecs;
        C22463Am3 c22463Am3 = (C22463Am3) obj2;
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        if (mailboxNullable == null || (ecs = (ECS) mailboxNullable.value) == null) {
            return;
        }
        CVL cvl = (CVL) c22463Am3.A01;
        C273418w c273418w = (C273418w) c22463Am3.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C066307b c066307bA14 = AbstractC22359AkK.A14(ecs);
        ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA14);
        Iterator it = c066307bA14.iterator();
        while (it.hasNext()) {
            int iA03 = AbstractC22352AkD.A03(it);
            String strA0p = AbstractC22357AkI.A0p(ecs, iA03);
            if (strA0p != null) {
                String strA0q = AbstractC22357AkI.A0q(ecs, iA03);
                long jA0A = AbstractC22358AkJ.A0A(ecs, iA03);
                CommunityRule communityRule = new CommunityRule();
                communityRule.A02 = strA0p;
                communityRule.A01 = strA0q;
                communityRule.A00 = jA0A;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(communityRule);
            }
            AbstractC22352AkD.A1X(arrayListA1R);
        }
        AbstractC22357AkI.A0G(c273418w).A00(cvl.A02, arrayListA0t);
    }

    public static void A04(Object obj, Object obj2) {
        C27361CtQ c27361CtQ;
        C22G c22gA0G;
        MutableLiveData mutableLiveData;
        C27341Ct0 c27341Ct0;
        C22463Am3 c22463Am3 = (C22463Am3) obj2;
        if (!AnonymousClass001.A1U(obj)) {
            c27361CtQ = (C27361CtQ) c22463Am3.A01;
            c22gA0G = AbstractC22357AkI.A0G(c27361CtQ.A02);
            mutableLiveData = c27361CtQ.A00;
            c27341Ct0 = new C27341Ct0();
            c27341Ct0.A06 = false;
            c27341Ct0.A05 = true;
            c27341Ct0.A02 = "joining_channel";
        } else {
            if (!((C23949BSm) c22463Am3.A00).A03) {
                return;
            }
            c27361CtQ = (C27361CtQ) c22463Am3.A01;
            c22gA0G = AbstractC22357AkI.A0G(c27361CtQ.A02);
            mutableLiveData = c27361CtQ.A00;
            c27341Ct0 = new C27341Ct0();
            c27341Ct0.A06 = true;
            c27341Ct0.A05 = false;
        }
        c22gA0G.A00(mutableLiveData, new CommunityMessagingThreadSummary(c27341Ct0));
        C27361CtQ.A00(c27361CtQ);
    }

    public static void A05(Object obj, Object obj2) {
        C27554CxP c27554CxP;
        CKA cka;
        C22463Am3 c22463Am3 = (C22463Am3) obj2;
        ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
        if (ecsA0n == null) {
            c27554CxP = (C27554CxP) c22463Am3.A01;
            C27591CyC c27591CyC = c27554CxP.A07;
            C273418w.A0C(c27591CyC.A01).markerAnnotate(976894884, "minos_verification_error", 0);
            C273418w.A0C(c27591CyC.A01).markerEnd(976894884, (short) 3);
            cka = CKA.A03;
        } else {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            int iA04 = C18N.A04(ecsA0n);
            for (int i = 0; i < iA04; i++) {
                byte[] blob = ecsA0n.mResultSet.getBlob(i, 1);
                if (blob != null) {
                    arrayListA0t.add(AbstractC22356AkH.A0s(ecsA0n.mResultSet, i, 0));
                    arrayListA0t2.add(blob);
                }
            }
            List list = (List) c22463Am3.A00;
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            for (Object obj3 : list) {
                if (!arrayListA0t.contains(obj3)) {
                    arrayListA0t3.add(obj3);
                }
            }
            if (arrayListA0t3.size() < list.size()) {
                if (!arrayListA0t3.isEmpty()) {
                    C273418w.A0C(((C27554CxP) c22463Am3.A01).A07.A01).markerAnnotate(976894884, "missing_minos_epoch_head_userids", C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, arrayListA0t3, null));
                }
                ArrayList arrayListA0d = AbstractC12100Xa.A0d(arrayListA0t, arrayListA0t2);
                HashMap mapA0w = AnonymousClass001.A0w();
                C24750yX.A0G(arrayListA0d, 0);
                C05A.A0F(arrayListA0d, mapA0w);
                C27554CxP c27554CxP2 = (C27554CxP) c22463Am3.A01;
                C273418w.A0C(c27554CxP2.A07.A01).markerPoint(976894884, "send_graphql_request");
                C26944Cm7 c26944Cm7 = (C26944Cm7) C273418w.A0D(c27554CxP2.A04);
                FbUserSession fbUserSession = c27554CxP2.A01;
                List listA07 = C18N.A1V(C1DO.A0A, C1CO.A08(), 36324123266143436L) ? C24750yX.A07("cloudflare") : C17700kr.A00;
                Context context = c27554CxP2.A00;
                C29067Dmc c29067Dmc = new C29067Dmc(c27554CxP2, 6);
                C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(c27554CxP2, 42);
                C24750yX.A0G(fbUserSession, 0);
                C24750yX.A0G(context, 3);
                ArrayList arrayListA0u = AnonymousClass001.A0u(mapA0w.size());
                Iterator itA10 = AnonymousClass001.A10(mapA0w);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    String strA0j = AnonymousClass001.A0j(entryA13);
                    byte[] bArr = (byte[]) entryA13.getValue();
                    C58472je c58472jeA0H = AbstractC22352AkD.A0H(146);
                    C24750yX.A0G(strA0j, 0);
                    c58472jeA0H.A0A("account_fbid", strA0j);
                    c58472jeA0H.A0A("epoch_head", Base64.encodeToString(bArr, 2));
                    arrayListA0u.add(c58472jeA0H);
                }
                C1OB c1obA0M = AbstractC22353AkE.A0M(fbUserSession);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A07("requested_accounts", arrayListA0u);
                graphQlQueryParamSetA0U.A07("auditor_ids", listA07);
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23662BGx.class, null, "MSGKeyTransparencyLookupQuery", null, "fbandroid", null, -329189615, 0, 1661129760L, 1661129760L, false, true));
                AbstractC93754aD.A1B(c84793wtA0F, false);
                c26944Cm7.A00 = c1obA0M.ASb(new C28014DIl((Function1) c22433AlXA0v, 17), new C58925Tf7(mapA0w, c29067Dmc, 6), c84793wtA0F);
                return;
            }
            c27554CxP = (C27554CxP) c22463Am3.A01;
            c27554CxP.A07.A00("missing_minos_epoch_heads");
            cka = CKA.A02;
        }
        c27554CxP.A01(cka, CJ0.A02);
    }

    public static void A06(Object obj, Object obj2) {
        C22463Am3 c22463Am3 = (C22463Am3) obj2;
        ECS ecsA0e = AbstractC22352AkD.A0e(obj);
        ImmutableList.Builder builder = ImmutableList.builder();
        if (ecsA0e != null) {
            int iA04 = C18N.A04(ecsA0e);
            for (int i = 0; i < iA04; i++) {
                long j = ecsA0e.mResultSet.getLong(i, 0);
                String strA0n = AbstractC22357AkI.A0n(ecsA0e, i);
                String strA0o = AbstractC22357AkI.A0o(ecsA0e, i);
                String strA0p = AbstractC22357AkI.A0p(ecsA0e, i);
                String strA0q = AbstractC22357AkI.A0q(ecsA0e, i);
                Long nullableLong = ecsA0e.mResultSet.getNullableLong(i, 5);
                Long nullableLong2 = ecsA0e.mResultSet.getNullableLong(i, 6);
                Long lA0h = AbstractC22357AkI.A0h(ecsA0e, i);
                String string = ecsA0e.mResultSet.getString(i, 10);
                Integer numA00 = C27848D9r.A00(AbstractC22357AkI.A0w(ecsA0e, i));
                Long nullableLong3 = ecsA0e.mResultSet.getNullableLong(i, 12);
                BQY bqy = new BQY();
                bqy.A00 = j;
                bqy.A0A = strA0n;
                bqy.A09 = strA0o;
                bqy.A07 = strA0p;
                bqy.A08 = strA0q;
                bqy.A05 = nullableLong;
                bqy.A02 = nullableLong2;
                bqy.A03 = lA0h;
                bqy.A06 = string;
                bqy.A01 = numA00;
                bqy.A04 = nullableLong3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) bqy);
            }
        }
        ((E8F) c22463Am3.A00).CQR(C1C4.A01(builder));
    }

    public static void A07(Object obj, Object obj2) {
        C22463Am3 c22463Am3 = (C22463Am3) obj2;
        ECS ecsA0e = AbstractC22352AkD.A0e(obj);
        C066307b c066307bA09 = AbstractC066207a.A09(0, ecsA0e != null ? C18N.A04(ecsA0e) : 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = c066307bA09.iterator();
        while (it.hasNext()) {
            int iA03 = AbstractC22352AkD.A03(it);
            if (ecsA0e != null) {
                long jA07 = AbstractC22353AkE.A07(ecsA0e, iA03, 0);
                String strA0n = AbstractC22357AkI.A0n(ecsA0e, iA03);
                String strA0o = AbstractC22357AkI.A0o(ecsA0e, iA03);
                Long nullableLong = ecsA0e.mResultSet.getNullableLong(iA03, 3);
                Long nullableLong2 = ecsA0e.mResultSet.getNullableLong(iA03, 4);
                String strA0s = AbstractC22357AkI.A0s(ecsA0e, iA03);
                Integer numA00 = C27848D9r.A00(AbstractC22357AkI.A0t(ecsA0e, iA03));
                Long lA0h = AbstractC22357AkI.A0h(ecsA0e, iA03);
                BQY bqy = new BQY();
                bqy.A00 = jA07;
                bqy.A0A = strA0n;
                bqy.A09 = strA0o;
                bqy.A07 = null;
                bqy.A08 = null;
                bqy.A05 = null;
                bqy.A02 = nullableLong;
                bqy.A03 = nullableLong2;
                bqy.A06 = strA0s;
                bqy.A01 = numA00;
                bqy.A04 = lA0h;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(bqy);
            }
        }
        ((E8F) c22463Am3.A00).CQR(arrayListA0t);
    }

    public static void A08(Object obj, Object obj2) throws NumberFormatException {
        C22463Am3 c22463Am3 = (C22463Am3) obj2;
        C26101CRu c26101CRu = (C26101CRu) obj;
        C24750yX.A0G(c26101CRu, 0);
        if (!c26101CRu.A01) {
            ((AbstractC62992t9) c22463Am3.A00).set(C05A.A0E());
            return;
        }
        Object obj3 = c26101CRu.A00;
        Map map = obj3 instanceof Map ? (Map) obj3 : null;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (map != null) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                Object key = entryA13.getKey();
                Object value = entryA13.getValue();
                C24750yX.A0K(key, "null cannot be cast to non-null type kotlin.String");
                int i = Integer.parseInt((String) key);
                Iterator<E> it = C22N.A00.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (((C22N) next).value == i) {
                            if (next != null) {
                                C24750yX.A0K(value, AbstractC44809L6o.A00(0));
                                linkedHashMapA10.put(next, value);
                            }
                        }
                    }
                }
            }
        }
        ((AbstractC62992t9) c22463Am3.A00).set(linkedHashMapA10);
    }

    public static void A09(Object obj, Object obj2) {
        C22463Am3 c22463Am3 = (C22463Am3) obj2;
        C26102CRv c26102CRv = (C26102CRv) obj;
        C24750yX.A0G(c26102CRv, 0);
        if (!c26102CRv.A01) {
            ((AbstractC62992t9) c22463Am3.A00).set(C05A.A0E());
            return;
        }
        Object obj3 = c26102CRv.A00;
        Map map = obj3 instanceof Map ? (Map) obj3 : null;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (map != null) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                Object key = entryA13.getKey();
                Object value = entryA13.getValue();
                C24750yX.A0K(key, "null cannot be cast to non-null type kotlin.String");
                C24750yX.A0K(value, AbstractC36434HSp.A00(372));
                AnonymousClass001.A1B(key, AnonymousClass001.A07(value), linkedHashMapA10);
            }
        }
        ((AbstractC62992t9) c22463Am3.A00).set(linkedHashMapA10);
    }

    public static void A0A(Object obj, Object obj2) {
        C22463Am3 c22463Am3 = (C22463Am3) obj2;
        ECS ecsA0e = AbstractC22352AkD.A0e(obj);
        if (ecsA0e != null) {
            int iA04 = C18N.A04(ecsA0e);
            for (int i = 0; i < iA04; i++) {
                String strA0n = AbstractC22357AkI.A0n(ecsA0e, i);
                C24750yX.A0C(strA0n);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                int length = strA0n.length();
                for (int i2 = 0; i2 < length; i2++) {
                    AbstractC22364AkP.A19(strA0n, sbA0k, i2);
                }
                AnonymousClass001.A1B(sbA0k.toString(), ecsA0e.mResultSet.getLong(i, 0), (Map) c22463Am3.A01);
            }
            ((InterfaceC89424Fb) c22463Am3.A00).DGA(c22463Am3.A01);
        }
    }

    public static void A0B(Object obj, Object obj2) {
        C48c c48cA0A;
        C22463Am3 c22463Am3 = (C22463Am3) obj2;
        ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
        if (ecsA0n != null) {
            long jA06 = AbstractC22353AkE.A06(ecsA0n);
            c48cA0A = C273418w.A0A((C273418w) c22463Am3.A00);
            c48cA0A.CkB(((C25A) AbstractC165617oR.A0o(c22463Am3.A01)).A02(), jA06);
        } else {
            c48cA0A = C273418w.A0A((C273418w) c22463Am3.A00);
            c48cA0A.Co4(((C25A) AbstractC165617oR.A0o(c22463Am3.A01)).A02());
        }
        c48cA0A.commit();
    }

    public static void A0C(Object obj, Object obj2) {
        AbstractC62992t9 abstractC62992t9;
        Object obj3;
        C22463Am3 c22463Am3 = (C22463Am3) obj;
        MailboxNullable mailboxNullable = (MailboxNullable) obj2;
        ImmutableList immutableListBuild = null;
        if (mailboxNullable == null || (obj3 = mailboxNullable.value) == null) {
            abstractC62992t9 = (AbstractC62992t9) c22463Am3.A01;
        } else {
            ECS ecs = (ECS) obj3;
            int iA04 = C18N.A04(ecs);
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            for (int i = 0; i < iA04; i++) {
                String strA0r = AbstractC22357AkI.A0r(ecs, i);
                Integer numValueOf = Integer.valueOf(AbstractC22357AkI.A02(ecs, i));
                String string = numValueOf != null ? numValueOf.toString() : null;
                C32781af c32781af = C32781af.$redex_init_class;
                Integer num = ("Secure storage".equals(strA0r) || "65539".equals(string)) ? C0RG.A01 : C0RG.A00;
                if (num != C0RG.A01 || ((C32781af) c22463Am3.A00).A05.A05) {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    C2N6.A07(num, "deviceEndpointType");
                    HashSet hashSetA0e = AbstractC93764aE.A0e("deviceEndpointType", hashSetA0x, hashSetA0x);
                    Integer numA00 = AbstractC26225CZh.A00(AbstractC22357AkI.A01(ecs, i));
                    C2N6.A07(numA00, "deviceChangeType");
                    HashSet hashSetA13 = AbstractC22362AkN.A13("deviceChangeType", hashSetA0e);
                    C2N6.A07(numValueOf, "deviceId");
                    Long lValueOf = Long.valueOf(ecs.mResultSet.getLong(i, 4));
                    C2N6.A07(lValueOf, "createdTimestampMillis");
                    String strA0t = AbstractC22357AkI.A0t(ecs, i);
                    Integer numA002 = C32781af.A00(AbstractC22357AkI.A0s(ecs, i));
                    C2N6.A07(numA002, "platform");
                    HashSet hashSetA132 = AbstractC22362AkN.A13("platform", hashSetA13);
                    SecurityAlert securityAlert = new SecurityAlert();
                    C2N6.A07(lValueOf, "createdTimestampMillis");
                    securityAlert.A04 = lValueOf;
                    securityAlert.A00 = numA00;
                    securityAlert.A01 = num;
                    C2N6.A07(numValueOf, "deviceId");
                    securityAlert.A02 = numValueOf;
                    securityAlert.A05 = strA0t;
                    securityAlert.A06 = strA0r;
                    securityAlert.A03 = numA002;
                    securityAlert.A07 = Collections.unmodifiableSet(hashSetA132);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x.add((Object) securityAlert);
                }
            }
            abstractC62992t9 = (AbstractC62992t9) c22463Am3.A01;
            immutableListBuild = builderA0x.build();
        }
        abstractC62992t9.set(immutableListBuild);
    }

    public static void A0D(Object obj, Object obj2) {
        C22463Am3 c22463Am3 = (C22463Am3) obj;
        ECS ecsA0e = AbstractC22352AkD.A0e(obj2);
        if (ecsA0e == null) {
            ((InterfaceC30101E8n) c22463Am3.A00).Bqg(C17700kr.A00, true);
            return;
        }
        C066307b c066307bA09 = AbstractC066207a.A09(0, C18N.A04(ecsA0e));
        C26760Cj7 c26760Cj7 = (C26760Cj7) c22463Am3.A01;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = c066307bA09.iterator();
        while (it.hasNext()) {
            int iA03 = AbstractC22352AkD.A03(it);
            String strA0s = AbstractC22357AkI.A0s(ecsA0e, iA03);
            if (C24750yX.areEqual(strA0s, "")) {
                strA0s = "\u1f44d";
            }
            BasicEmoji basicEmojiA03 = C2IP.A03((C2IP) AbstractC165627oS.A0y(c26760Cj7.A00), strA0s);
            if (basicEmojiA03 != null) {
                String strA0s2 = AbstractC22356AkH.A0s(ecsA0e.mResultSet, iA03, 4);
                String strA0t = AbstractC22357AkI.A0t(ecsA0e, iA03);
                C24750yX.A0C(strA0t);
                String string = ecsA0e.mResultSet.getString(iA03, 10);
                C24750yX.A0C(string);
                String strA0z = AbstractC22357AkI.A0z(ecsA0e, iA03);
                C24750yX.A0C(strA0z);
                String strA0p = AbstractC22357AkI.A0p(ecsA0e, iA03);
                C24750yX.A0C(strA0p);
                String strA0s3 = AbstractC22356AkH.A0s(ecsA0e.mResultSet, iA03, 0);
                String strA0n = AbstractC22357AkI.A0n(ecsA0e, iA03);
                C24750yX.A0C(strA0n);
                BWS bws = new BWS();
                bws.f1127id = strA0s2;
                bws.url = strA0t;
                bws.fallbackUrl = string;
                bws.label = strA0z;
                bws.emoji = basicEmojiA03;
                bws.templateName = strA0p;
                bws.instructionKeyId = strA0s3;
                bws.instructionKeyName = strA0n;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(bws);
            }
        }
        ((InterfaceC30101E8n) c22463Am3.A00).Bqg(arrayListA0t, false);
    }

    public static void A0E(Object obj, Object obj2) {
        Cxj cxj;
        short s;
        C22463Am3 c22463Am3 = (C22463Am3) obj;
        ECS ecsA0e = AbstractC22352AkD.A0e(obj2);
        if (ecsA0e == null || C18N.A04(ecsA0e) == 0) {
            ((Cxj) C273418w.A0D(((Cx1) c22463Am3.A01).A02)).A00(null, (short) 3);
            return;
        }
        Integer nullableInteger = ecsA0e.mResultSet.getNullableInteger(0, 2);
        if (nullableInteger == null || nullableInteger.intValue() != 3370006) {
            cxj = (Cxj) C273418w.A0D(((Cx1) c22463Am3.A01).A02);
            s = 3;
        } else {
            cxj = (Cxj) C273418w.A0D(((Cx1) c22463Am3.A01).A02);
            s = 4;
        }
        cxj.A00(nullableInteger, s);
    }

    public static void A0F(Object obj, Object obj2) {
        Object objFromNullable;
        ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj2);
        CZ1 cz1 = null;
        C22I c22i = (C22I) ((C22463Am3) obj).A00;
        if (ecsA0n != null) {
            if (C18N.A04(ecsA0n) != 0) {
                Long nullableLong = ecsA0n.mResultSet.getNullableLong(0, 11);
                Long lValueOf = Long.valueOf(AbstractC22353AkE.A06(ecsA0n));
                Integer numValueOf = Integer.valueOf(ecsA0n.mResultSet.getInteger(0, 13));
                cz1 = new CZ1();
                cz1.A02 = nullableLong;
                cz1.A01 = lValueOf;
                cz1.A00 = numValueOf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            objFromNullable = Optional.fromNullable(cz1);
        } else {
            objFromNullable = Absent.INSTANCE;
        }
        c22i.A05(objFromNullable);
    }

    public static void A0G(Object obj, Object obj2) {
        C22463Am3 c22463Am3 = (C22463Am3) obj;
        ECS ecsA0e = AbstractC22352AkD.A0e(obj2);
        if (ecsA0e != null) {
            C26798Cjj c26798Cjj = (C26798Cjj) c22463Am3.A01;
            MutableLiveData mutableLiveData = (MutableLiveData) c22463Am3.A00;
            C066307b c066307bA14 = AbstractC22359AkK.A14(ecsA0e);
            ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA14);
            Iterator it = c066307bA14.iterator();
            while (it.hasNext()) {
                String strA0p = AbstractC22357AkI.A0p(ecsA0e, AbstractC22352AkD.A03(it));
                C22G c22g = c26798Cjj.A00;
                if (strA0p == null) {
                    strA0p = "";
                }
                c22g.A00(mutableLiveData, strA0p);
                AbstractC22352AkD.A1X(arrayListA1R);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:371:0x02d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0H(Object obj, Object obj2, int i) {
        C22463Am3 c22463Am3;
        Object objA0K;
        Uri uriA04;
        int i2;
        ECS ecs;
        String str;
        C0WC c0wc;
        Lce.Error error;
        String str2;
        Object obj3;
        switch (i) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C22463Am3 c22463Am32 = (C22463Am3) obj2;
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable == null || (obj3 = mailboxNullable.value) == null) {
                    return;
                }
                ThreadKey threadKey = (ThreadKey) c22463Am32.A01;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_customthreads_no_longer_available_dialog");
                if (c62112rgA0A.isSampled()) {
                    AbstractC22354AkF.A19(c62112rgA0A);
                    c62112rgA0A.A7f("picker_location", "chat_theme_preview");
                    AbstractC22361AkM.A18(c62112rgA0A, threadKey);
                    c62112rgA0A.A7f("thread_key", obj3.toString());
                    c62112rgA0A.Beo();
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                A03(obj, obj2);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                A04(obj, obj2);
                return;
            case 44:
            default:
                return;
            case 45:
                c22463Am3 = (C22463Am3) obj2;
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e != null && C18N.A04(ecsA0e) != 0) {
                    C23107AxE c23107AxE = (C23107AxE) c22463Am3.A01;
                    D4Q.A00((D4Q) C273418w.A0D(c23107AxE.A03), "FETCH_DEVICE_KEYS_SUCCESS");
                    C0WC c0wc2 = c23107AxE.A06;
                    objA0K = AnonymousClass001.A0K();
                    AbstractC22356AkH.A1U(c0wc2, objA0K);
                    break;
                } else {
                    return;
                }
            case 46:
                c22463Am3 = (C22463Am3) obj2;
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                if (mailboxNullable2 == null || (objA0K = mailboxNullable2.value) == null) {
                    ((D4Q) C273418w.A0D(((C23107AxE) c22463Am3.A01).A03)).A01("FAILED_TO_LOAD_QUERY");
                    ((InterfaceC09350Kg) c22463Am3.A00).resumeWith(C0AX.A00(AnonymousClass001.A0T("Failed to load OTID for point query")));
                    return;
                }
                break;
            case 47:
                C22463Am3 c22463Am33 = (C22463Am3) obj2;
                MailboxNullable mailboxNullable3 = (MailboxNullable) obj;
                if (mailboxNullable3 == null || (ecs = (ECS) mailboxNullable3.value) == null || C18N.A04(ecs) == 0) {
                    C23107AxE c23107AxE2 = (C23107AxE) c22463Am33.A01;
                    if (AbstractC22359AkK.A1a(c23107AxE2.A06)) {
                        D4Q d4q = (D4Q) C273418w.A0D(c23107AxE2.A03);
                        Long l = d4q.A00;
                        if (l != null) {
                            long jLongValue = l.longValue();
                            AbstractC93744aC.A0O(d4q.A01).flowMarkPoint(jLongValue, "FETCH_SENDER_DEVICE_KEYS_ERROR", "");
                            AbstractC93744aC.A0O(d4q.A01).flowAnnotate(jLongValue, "FAILURE_REASON", "NO_KEYS_FOUND");
                        }
                        C23107AxE.A01(c23107AxE2);
                    }
                } else {
                    C23107AxE c23107AxE3 = (C23107AxE) c22463Am33.A01;
                    D4Q.A00((D4Q) C273418w.A0D(c23107AxE3.A03), "FETCH_SENDER_DEVICE_KEYS_SUCCESS");
                    UserAction userAction = (UserAction) c23107AxE3.A07.getValue();
                    if (userAction != null) {
                        UserAction.Action action = userAction.A00;
                        int i3 = 0;
                        if (action instanceof UserAction.Action.Edit) {
                            int iA04 = C18N.A04(ecs);
                            long j = 0;
                            int i4 = -1;
                            while (true) {
                                if (i3 < iA04) {
                                    Long lA0h = AbstractC22357AkI.A0h(ecs, i3);
                                    if (lA0h != null) {
                                        long jLongValue2 = lA0h.longValue();
                                        if (jLongValue2 > j) {
                                            i4 = i3;
                                            j = jLongValue2;
                                        }
                                        if (ecs.mResultSet.getBoolean(i3, 5)) {
                                            C24750yX.A0K(action, "null cannot be cast to non-null type com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.model.UserAction.Action.Edit");
                                            Long l2 = ((UserAction.Action.Edit) action).A00;
                                            if (l2 == null || jLongValue2 != l2.longValue() || i3 == -1) {
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                    i3++;
                                } else {
                                    C24750yX.A0K(action, "null cannot be cast to non-null type com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.model.UserAction.Action.Edit");
                                    if (((UserAction.Action.Edit) action).A00 == null) {
                                        i3 = i4;
                                    }
                                }
                            }
                            C23107AxE.A01(c23107AxE3);
                        } else if (C24750yX.areEqual(action, UserAction.Action.TopLevelMessage.A00)) {
                            int iA042 = C18N.A04(ecs);
                            while (i3 < iA042) {
                                if (!ecs.mResultSet.getBoolean(i3, 3)) {
                                    i3++;
                                } else if (i3 == -1 && ecs.mResultSet.getInteger(i3, 7) == 0) {
                                    byte[] blob = ecs.mResultSet.getBlob(i3, 2);
                                    if (blob != null) {
                                        c0wc = c23107AxE3.A05;
                                        String strA00 = AbstractC33410FpB.A00(blob);
                                        DeviceInfo deviceInfo = new DeviceInfo();
                                        deviceInfo.A00 = strA00;
                                        deviceInfo.A01 = "Device";
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        Lce.Content content = new Lce.Content();
                                        content.A00 = deviceInfo;
                                        error = content;
                                    } else {
                                        Integer nullableInteger = ecs.mResultSet.getNullableInteger(i3, 6);
                                        if (nullableInteger != null && nullableInteger.intValue() == 0) {
                                            c0wc = c23107AxE3.A05;
                                            Application application = c23107AxE3.application;
                                            C24750yX.A0K(application, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
                                            String string = application.getString(2132035130, Arrays.copyOf(new Object[0], 0));
                                            C24750yX.A0C(string);
                                            MaybeRetryableError maybeRetryableError = new MaybeRetryableError(string, false);
                                            Lce.Error error2 = new Lce.Error();
                                            error2.A00 = maybeRetryableError;
                                            error = error2;
                                        }
                                        C23107AxE.A01(c23107AxE3);
                                    }
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    AbstractC22352AkD.A1W(c0wc, null, error);
                                } else {
                                    C23107AxE.A01(c23107AxE3);
                                }
                            }
                            C23107AxE.A01(c23107AxE3);
                        } else {
                            if (!C24750yX.areEqual(action, UserAction.Action.Reaction.A00)) {
                                throw C18N.A16();
                            }
                            int iA043 = C18N.A04(ecs);
                            while (i3 < iA043) {
                                if (ecs.mResultSet.getBoolean(i3, 4)) {
                                    String strValueOf = String.valueOf(ecs.mResultSet.getNullableLong(i3, 1));
                                    UserAction.User user = userAction.A01;
                                    if (user instanceof UserAction.User.Self) {
                                        str = ((UserAction.User.Self) user).A00;
                                    } else {
                                        if (!(user instanceof UserAction.User.Other)) {
                                            throw C18N.A16();
                                        }
                                        str = ((UserAction.User.Other) user).A01;
                                    }
                                    if (C24750yX.areEqual(strValueOf, str)) {
                                        if (i3 == -1) {
                                            C23107AxE.A01(c23107AxE3);
                                        }
                                    }
                                }
                                i3++;
                            }
                            C23107AxE.A01(c23107AxE3);
                        }
                    }
                }
                ((InterfaceC09350Kg) c22463Am33.A00).resumeWith(null);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C22463Am3 c22463Am34 = (C22463Am3) obj2;
                if (AbstractC22359AkK.A1Y(((MailboxNullable) obj).value)) {
                    C273418w.A0E(((C21u) c22463Am34.A01).A08).execute(new RunnableC28598DdQ((C26863Ckn) c22463Am34.A00));
                    return;
                }
                return;
            case 49:
                C22463Am3 c22463Am35 = (C22463Am3) obj2;
                ViewModel viewModel = (ViewModel) c22463Am35.A01;
                C22458Aly.A03(c22463Am35.A00, viewModel, ViewModelKt.getViewModelScope(viewModel), 40);
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                C22463Am3 c22463Am36 = (C22463Am3) obj2;
                Object obj4 = ((MailboxNullable) obj).value;
                if (obj4 != null) {
                    InterfaceC89424Fb interfaceC89424Fb = (InterfaceC89424Fb) c22463Am36.A00;
                    CSZ csz = (CSZ) c22463Am36.A01;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator it = ((AbstractCollection) obj4).iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (next instanceof HashMap) {
                            Map map = (Map) next;
                            Number numberA0m = C18N.A0m("thread_type", map);
                            if (numberA0m != null) {
                                long jLongValue3 = numberA0m.longValue();
                                String strA0c = AnonymousClass001.A0c("thread_key", map);
                                String strA0c2 = AnonymousClass001.A0c("thread_join_key", map);
                                ThreadKey threadKeyA01 = C2M7.A01(strA0c != null ? AbstractC18180ln.A0g(strA0c) : null, null, strA0c2 != null ? AbstractC18180ln.A0g(strA0c2) : null, (int) jLongValue3, AbstractC22355AkG.A06(csz.A00));
                                String str3 = (String) map.get("thread_name");
                                if (str3 != null && (str2 = (String) map.get("sender_name")) != null) {
                                    String strA0c3 = AnonymousClass001.A0c("sender_full_name", map);
                                    if (strA0c3 == null) {
                                        strA0c3 = "";
                                    }
                                    Number numberA0m2 = C18N.A0m("timestamp_ms", map);
                                    if (numberA0m2 != null) {
                                        long jLongValue4 = numberA0m2.longValue();
                                        String str4 = (String) map.get("message_text");
                                        if (str4 != null) {
                                            BQD bqd = new BQD();
                                            bqd.A05 = str3;
                                            bqd.A03 = str2;
                                            bqd.A02 = strA0c3;
                                            bqd.A00 = jLongValue4;
                                            bqd.A04 = str4;
                                            bqd.A01 = threadKeyA01;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            arrayListA0t.add(bqd);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    interfaceC89424Fb.DGA(arrayListA0t);
                    return;
                }
                return;
            case 51:
                C22463Am3 c22463Am37 = (C22463Am3) obj2;
                C22458Aly.A03(obj, c22463Am37.A00, AbstractC42831uN.A02(((C28039DJk) c22463Am37.A01).A06), 49);
                return;
            case 52:
                C22463Am3 c22463Am38 = (C22463Am3) obj2;
                C22380Akg.A09(obj, c22463Am38.A00, AbstractC42831uN.A02(((C28039DJk) c22463Am38.A01).A06), 0);
                return;
            case 53:
                C22463Am3 c22463Am39 = (C22463Am3) obj2;
                ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
                if (ecsA0n == null || C18N.A04(ecsA0n) == 0) {
                    return;
                }
                ((InterfaceC30074E7l) c22463Am39.A00).CQU(new SJQ(ecsA0n.mResultSet.getChildResultSet(0, 4)), ((C58396TCx) c22463Am39.A01).A03);
                return;
            case 54:
                C22463Am3 c22463Am310 = (C22463Am3) obj2;
                SJQ sjq = (SJQ) AbstractC22359AkK.A0z(obj);
                if (sjq != null) {
                    ((InterfaceC30074E7l) c22463Am310.A00).CQU(sjq, ((C58396TCx) c22463Am310.A01).A03);
                    return;
                }
                return;
            case 55:
                C22463Am3 c22463Am311 = (C22463Am3) obj2;
                C6FA c6fa = (C6FA) obj;
                ((OnDeviceMemoriesController) c22463Am311.A01).A07 = c6fa;
                C22388Ako.A04(c6fa, c22463Am311.A00, 87);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                C22463Am3 c22463Am312 = (C22463Am3) obj2;
                ECS ecsA0e2 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e2 == null) {
                    ((C26925Clo) c22463Am312.A00).A00.A04.D60(U5H.A01);
                    return;
                }
                C066307b c066307bA14 = AbstractC22359AkK.A14(ecsA0e2);
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                for (Object obj5 : c066307bA14) {
                    String strA16 = AbstractC93734aB.A16(ecsA0e2, AnonymousClass001.A01(obj5), 0);
                    C24750yX.A0C(strA16);
                    while (true) {
                        if (i2 < strA16.length()) {
                            i2 = Character.isDigit(strA16.charAt(i2)) ? i2 + 1 : 0;
                        } else {
                            arrayListA0t2.add(obj5);
                        }
                    }
                }
                C27354CtI c27354CtI = (C27354CtI) c22463Am312.A01;
                ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0t2);
                Iterator it2 = arrayListA0t2.iterator();
                while (it2.hasNext()) {
                    int iA08 = C18P.A08(it2);
                    String strA162 = AbstractC93734aB.A16(ecsA0e2, iA08, 0);
                    C24750yX.A0C(strA162);
                    long jA0A = AbstractC22358AkJ.A0A(ecsA0e2, iA08);
                    String strA0o = AbstractC22357AkI.A0o(ecsA0e2, iA08);
                    C24750yX.A0C(strA0o);
                    int integer = ecsA0e2.mResultSet.getInteger(iA08, 17);
                    String strA0p = AbstractC22357AkI.A0p(ecsA0e2, iA08);
                    C24750yX.A0C(strA0p);
                    long j2 = ecsA0e2.mResultSet.getLong(iA08, 4);
                    C0C9 c0c9 = (C0C9) C273418w.A0D(c27354CtI.A04);
                    String strA0u = AbstractC22357AkI.A0u(ecsA0e2, iA08);
                    String strA0v = AbstractC22357AkI.A0v(ecsA0e2, iA08);
                    Long nullableLong = ecsA0e2.mResultSet.getNullableLong(iA08, 10);
                    String strA04 = c0c9.A04(nullableLong != null ? nullableLong : null, strA0u, strA0v, false);
                    if (strA04 != null) {
                        uriA04 = null;
                        try {
                            uriA04 = C0C4.A04(strA04);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                    } else {
                        uriA04 = null;
                    }
                    arrayListA1S.add(new MemoryListItemModel(uriA04, ecsA0e2.mResultSet.getNullableBoolean(iA08, 7), ecsA0e2.mResultSet.getNullableInteger(iA08, 12), ecsA0e2.mResultSet.getNullableInteger(iA08, 13), ecsA0e2.mResultSet.getNullableLong(iA08, 10), ecsA0e2.mResultSet.getNullableLong(iA08, 5), ecsA0e2.mResultSet.getNullableLong(iA08, 6), strA162, strA0o, strA0p, AbstractC22357AkI.A0w(ecsA0e2, iA08), AbstractC22357AkI.A0y(ecsA0e2, iA08), AbstractC22357AkI.A0z(ecsA0e2, iA08), AbstractC22357AkI.A10(ecsA0e2, iA08), null, integer, jA0A, j2, 0L));
                }
                C26925Clo c26925Clo = (C26925Clo) c22463Am312.A00;
                InterfaceC60216UDy interfaceC60216UDyA00 = TSj.A00(arrayListA1S);
                C24750yX.A0G(interfaceC60216UDyA00, 0);
                AbstractC22356AkH.A1U(c26925Clo.A00.A04, interfaceC60216UDyA00);
                return;
            case 57:
                C22463Am3 c22463Am313 = (C22463Am3) obj2;
                C25742CBg c25742CBg = (C25742CBg) obj;
                C27354CtI c27354CtI2 = (C27354CtI) c22463Am313.A01;
                c27354CtI2.A01 = c25742CBg;
                c25742CBg.addResultCallback(C273418w.A0E(c27354CtI2.A06), new C22463Am3((C26925Clo) c22463Am313.A00, c27354CtI2, 56));
                return;
            case 58:
                A02(obj, obj2);
                return;
        }
        ((InterfaceC09350Kg) c22463Am3.A00).resumeWith(objA0K);
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
        C22I c22i;
        Object objA00;
        Object obj2;
        Object c27625Cyq;
        List list;
        ArrayList arrayListA03;
        Object next;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        Object objA0R;
        C22420AlK c22420AlKA01;
        String str;
        String str2;
        AbstractC62992t9 abstractC62992t9;
        Object community;
        int i2;
        AccountSession accountSession;
        NotificationScope notificationScopeA00;
        int i3;
        String str3;
        MutableLiveData mutableLiveData;
        Object obj3;
        C62112rg c62112rgA0A;
        Object obj4;
        C22G c22g;
        Object obj5;
        int i4 = this.f934$t;
        switch (i4) {
            case 0:
                C26106CRz c26106CRz = (C26106CRz) obj;
                C24750yX.A0G(c26106CRz, 0);
                c22i = (C22I) this.A00;
                Number number = c26106CRz.A00;
                Long lA0n = number != null ? AbstractC22360AkL.A0n(number.longValue()) : null;
                Number number2 = c26106CRz.A01;
                Long lA0n2 = number2 != null ? AbstractC22360AkL.A0n(number2.longValue()) : null;
                C26210CYr c26210CYr = new C26210CYr();
                c26210CYr.A00 = lA0n;
                c26210CYr.A01 = lA0n2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c27625Cyq = c26210CYr;
                objA00 = new C93844aN(c27625Cyq);
                c22i.A05(objA00);
                return;
            case 1:
                CS0 cs0 = (CS0) obj;
                C3K0 c3k0 = (C3K0) this.A01;
                c3k0.A02.markerPoint(1021655643, c3k0.A01, "eb_manager_generate_recovery_code_and_virtual_device_id_end");
                if (cs0 == null || (obj2 = cs0.A00) == null) {
                    c3k0.A04("recovery code is null");
                    c22i = (C22I) this.A00;
                    objA00 = C23227AzL.A00(new RecoveryCodeGenerationException());
                    c22i.A05(objA00);
                    return;
                }
                c3k0.A00();
                c22i = (C22I) this.A00;
                c27625Cyq = obj2;
                objA00 = new C93844aN(c27625Cyq);
                c22i.A05(objA00);
                return;
            case 2:
                A0F(this, obj);
                return;
            case 3:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                String str4 = null;
                if (mailboxNullable != null && (list = (List) mailboxNullable.value) != null && (arrayListA03 = C22B.A03(list)) != null) {
                    Iterator it = arrayListA03.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((CZH) next).A00 == CLS.A0D) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    CZH czh = (CZH) next;
                    if (czh != null) {
                        str4 = czh.A06;
                    }
                }
                c22i = (C22I) this.A00;
                c27625Cyq = new C27625Cyq(true, str4);
                objA00 = new C93844aN(c27625Cyq);
                c22i.A05(objA00);
                return;
            case 4:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 0);
                str = "MCAMailboxAccountSyncedFields";
                str2 = "FetchAccountSyncedFields";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                return;
            case 5:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                if (mailboxNullable2 == null || mailboxNullable2.value == null) {
                    ((AbstractC62992t9) this.A01).set(null);
                }
                abstractC62992t9 = (AbstractC62992t9) this.A01;
                community = mailboxNullable2.value;
                abstractC62992t9.set(community);
                return;
            case 6:
                A0C(this, obj);
                return;
            case 7:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 3);
                str = "MCAMailboxAvatarQuickReactions";
                str2 = "AvatarQuickReactionStickersAndroid";
                i = 0;
                i2 = i;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                return;
            case 8:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 5);
                str = "MCAMailboxAvatarsInfo";
                str2 = "IssueAvatarPrivacyDisclaimerSeen";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                return;
            case 9:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 27);
                str = "MCAMailboxCommunity";
                str2 = "RemovePendingMemberChatSuggestionRequests";
                i2 = 1;
                L7B l7b = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                return;
            case 10:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 31);
                str = "MCAMailboxContactUpload";
                str2 = "ContactsWithPhoneNumbersGet";
                i = 0;
                i2 = i;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                return;
            case 11:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 32);
                str = "MCAMailboxCuckoo";
                str2 = "CUKFetchEligibleThirdPartyAppsByOptInStatus";
                i = 0;
                i2 = 1;
                L7B l7b2 = CBS.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                return;
            case 12:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 33);
                str = "MCAMailboxCuckoo";
                str2 = "CUKFetchEligibleThirdPartyApps";
                i = 0;
                i2 = 1;
                L7B l7b22 = CBS.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                return;
            case 13:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 35);
                str = "MCAMailboxCuckoo";
                str2 = "CUKIsInteropOptedIn";
                i = 0;
                i2 = 1;
                L7B l7b222 = CBS.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                return;
            case 14:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 37);
                str = "MCAMailboxCuckoo";
                str2 = "CUKShouldShowFolderItem";
                i = 0;
                i2 = 1;
                L7B l7b2222 = CBS.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                return;
            case 15:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 38);
                str = "MCAMailboxCuckoo";
                str2 = "CUKShouldShowCombinedThreadCreation";
                i = 0;
                i2 = 1;
                L7B l7b22222 = CBS.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                return;
            case 16:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 39);
                str = "MCAMailboxCuckoo";
                str2 = "CUKIsInteropSettingCombined";
                i = 0;
                L7B l7b3 = CBS.A00;
                i2 = i;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                return;
            case 17:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 40);
                str = "MCAMailboxCuckoo";
                str2 = "CUKUpdateThirdPartyInteropOnboardingState";
                i2 = 1;
                L7B l7b222222 = CBS.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                return;
            case 18:
                accountSession = (AccountSession) obj;
                String str5 = (String) C22C.A00.A00(57);
                notificationScopeA00 = accountSession.getSessionedNotificationCenterCallbackManager().A00(new C28290DTk(this, 2), str5);
                ((MailboxFutureImpl) this.A01).setNotification(str5, notificationScopeA00);
                i3 = 25;
                MailboxEncryptedBackupsJNI.dispatchVOO(i3, accountSession, notificationScopeA00);
                return;
            case 19:
                accountSession = (AccountSession) obj;
                String str6 = (String) C22C.A00.A00(56);
                notificationScopeA00 = accountSession.getSessionedNotificationCenterCallbackManager().A00(new C28290DTk(this, 3), str6);
                ((MailboxFutureImpl) this.A01).setNotification(str6, notificationScopeA00);
                i3 = 34;
                MailboxEncryptedBackupsJNI.dispatchVOO(i3, accountSession, notificationScopeA00);
                return;
            case 20:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 45);
                str = "MCAMailboxFamilyCenterSupervision";
                str2 = "IsScreenTimeCollectionEnabled";
                i = 0;
                i2 = i;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                return;
            case 21:
                Context context = (Context) this.A00;
                AbstractC165627oS.A0N().A06(new RunnableC43092KXo(context, (MessengerQPMoreDetailsActivity) this.A01, AbstractC22352AkD.A0L(context), AnonymousClass001.A1O(((C5RU) obj).A00)));
                return;
            case 22:
                MailboxNullable mailboxNullable3 = (MailboxNullable) obj;
                ECS ecs = mailboxNullable3 != null ? (ECS) mailboxNullable3.value : null;
                String strA00 = AbstractC50862Ofx.A00(3);
                C22I c22i2 = (C22I) this.A00;
                if (ecs == null) {
                    str3 = "fetchReceiverFetchCDNUrl, receiverFetchMapping is null";
                } else {
                    if (C18N.A04(ecs) > 0) {
                        String strA0o = AbstractC22357AkI.A0o(ecs, 0);
                        if (strA0o != null) {
                            c22i2.A05(strA0o);
                            return;
                        }
                        c22i2.A03();
                        return;
                    }
                    str3 = "fetchReceiverFetchCDNUrl receiverFetchMapping is empty";
                }
                C18960nH.A0E(strA00, str3);
                c22i2.A03();
                return;
            case 23:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 60);
                str = "MCAMailboxMemories";
                str2 = "FetchMessengerMemories";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                return;
            case 24:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 61);
                str = "MCAMailboxMemories";
                str2 = "RecordConsentPogImpression";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                return;
            case 25:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 62);
                str = "MCAMailboxMemories";
                str2 = "RecordConsentPogOpen";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c22420AlKA01);
                return;
            case 26:
                A0D(this, obj);
                return;
            case 27:
            case 28:
                int i5 = ((C5RU) obj).A00;
                C22G c22gA0G = AbstractC22357AkI.A0G(((C27436Cv4) this.A01).A00);
                mutableLiveData = (MutableLiveData) this.A00;
                if (i5 == 0) {
                    obj5 = EnumC25890CIk.A03;
                    c22g = c22gA0G;
                } else {
                    obj5 = EnumC25890CIk.A02;
                    c22g = c22gA0G;
                }
                c22g.A00(mutableLiveData, obj5);
                return;
            case 29:
            case 30:
            case 31:
                ((C177708Wo) this.A01).A02.A00((MutableLiveData) this.A00, obj);
                return;
            case 32:
                A0E(this, obj);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                MailboxNullable mailboxNullable4 = (MailboxNullable) obj;
                if (mailboxNullable4 != null) {
                    Cx1 cx1 = (Cx1) this.A01;
                    FbUserSession fbUserSession = (FbUserSession) this.A00;
                    Number number3 = (Number) mailboxNullable4.value;
                    if (number3 != null) {
                        long jLongValue = number3.longValue();
                        cx1.A00 = new C49633Nrt(1, jLongValue, fbUserSession, cx1);
                        C4GJ c4gjA0l = AbstractC22359AkK.A0l(fbUserSession);
                        InterfaceC76223ei interfaceC76223ei = cx1.A00;
                        C24750yX.A0K(interfaceC76223ei, "null cannot be cast to non-null type com.facebook.msys.mca.Mailbox.StoredProcedureChangedListener");
                        AbstractC45281yp.A00(interfaceC76223ei, c4gjA0l);
                        C22G c22gA0G2 = AbstractC22357AkI.A0G(cx1.A03);
                        mutableLiveData = cx1.A01;
                        C25652C0h c25652C0h = new C25652C0h();
                        c25652C0h.A00 = jLongValue;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        obj5 = c25652C0h;
                        c22g = c22gA0G2;
                        c22g.A00(mutableLiveData, obj5);
                        return;
                    }
                    return;
                }
                return;
            case 34:
                A0G(this, obj);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                int i6 = ((C5RU) obj).A00;
                C22G c22g2 = ((C26798Cjj) this.A01).A00;
                mutableLiveData = (MutableLiveData) this.A00;
                if (i6 == 0) {
                    obj5 = EnumC25892CIm.A03;
                    c22g = c22g2;
                } else {
                    obj5 = EnumC25892CIm.A02;
                    c22g = c22g2;
                }
                c22g.A00(mutableLiveData, obj5);
                return;
            case 36:
                C26189CXi c26189CXi = (C26189CXi) this.A01;
                AbstractC22358AkJ.A12(c26189CXi.A00, c26189CXi.A0B, 2132023324);
                AbstractC22352AkD.A1R(this.A00);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                if (obj != null) {
                    D3L d3l = (D3L) this.A01;
                    FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                    d3l.A01 = new C35628Gwd(fbUserSession2, d3l);
                    C4GJ c4gjA0a = AbstractC22357AkI.A0a(fbUserSession2);
                    InterfaceC76223ei interfaceC76223ei2 = d3l.A01;
                    C24750yX.A0K(interfaceC76223ei2, "null cannot be cast to non-null type com.facebook.msys.mca.Mailbox.StoredProcedureChangedListener");
                    AbstractC45281yp.A00(interfaceC76223ei2, c4gjA0a);
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                D3L.A00((FbUserSession) this.A00, (D3L) this.A01);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                MailboxNullable mailboxNullable5 = (MailboxNullable) obj;
                if (mailboxNullable5 == null || (obj3 = mailboxNullable5.value) == null) {
                    return;
                }
                ThreadKey threadKey = (ThreadKey) this.A01;
                c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_customthreads_click_upload");
                if (c62112rgA0A.isSampled()) {
                    AbstractC22354AkF.A19(c62112rgA0A);
                    c62112rgA0A.A7f("picker_location", "chat_theme_preview");
                    c62112rgA0A.A7f("thread_key", obj3.toString());
                    AbstractC22361AkM.A18(c62112rgA0A, threadKey);
                    c62112rgA0A.Beo();
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                MailboxNullable mailboxNullable6 = (MailboxNullable) obj;
                if (mailboxNullable6 == null || (obj4 = mailboxNullable6.value) == null) {
                    return;
                }
                ThreadKey threadKey2 = (ThreadKey) this.A01;
                c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(482));
                if (c62112rgA0A.isSampled()) {
                    AbstractC22354AkF.A19(c62112rgA0A);
                    c62112rgA0A.A7f("picker_location", "chat_theme_picker");
                    AbstractC22361AkM.A18(c62112rgA0A, threadKey2);
                    c62112rgA0A.A7f("thread_key", obj4.toString());
                    c62112rgA0A.Beo();
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            default:
                A01(i4, this, obj);
                return;
            case 44:
                MailboxNullable mailboxNullable7 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable7, 0);
                ECS ecs2 = (ECS) mailboxNullable7.value;
                if (ecs2 != null) {
                    if (ecs2.mResultSet.getCount() > 0) {
                        abstractC62992t9 = (AbstractC62992t9) this.A00;
                        HashSet hashSet = new HashSet();
                        EnumC50832Ma enumC50832Ma = (EnumC50832Ma) ((Map) EnumC50832Ma.A00.getValue()).get(ecs2.mResultSet.getNullableInteger(0, 17));
                        EnumC50842Md enumC50842Md = (EnumC50842Md) ((Map) EnumC50842Md.A00.getValue()).get(ecs2.mResultSet.getNullableInteger(0, 50));
                        CommunityMessagingFbGroupType communityMessagingFbGroupTypeA00 = AbstractC22720AqQ.A00(ecs2.mResultSet.getNullableInteger(0, 22));
                        CommunityMessagingCommunityType communityMessagingCommunityTypeA00 = AbstractC22717AqK.A00(ecs2.mResultSet.getNullableInteger(0, 41));
                        String strValueOf = String.valueOf(ecs2.mResultSet.getLong(0, 1));
                        if (strValueOf != null) {
                            Boolean nullableBoolean = ecs2.mResultSet.getNullableBoolean(0, 11);
                            Boolean nullableBoolean2 = ecs2.mResultSet.getNullableBoolean(0, 15);
                            String strValueOf2 = String.valueOf(ecs2.mResultSet.getLong(0, 0));
                            if (strValueOf2 != null) {
                                String string = ecs2.mResultSet.getString(0, 16);
                                String string2 = ecs2.mResultSet.getString(0, 2);
                                if (string2 != null) {
                                    Long nullableLong = ecs2.mResultSet.getNullableLong(0, 12);
                                    String strValueOf3 = String.valueOf(ecs2.mResultSet.getString(0, 4));
                                    if (strValueOf3 != null) {
                                        Long nullableLong2 = ecs2.mResultSet.getNullableLong(0, 28);
                                        String string3 = ecs2.mResultSet.getString(0, 23);
                                        if (string3 == null) {
                                            string3 = "";
                                        }
                                        int i7 = (int) ecs2.mResultSet.getLong(0, 3);
                                        int i8 = (int) ecs2.mResultSet.getLong(0, 29);
                                        Long nullableLong3 = ecs2.mResultSet.getNullableLong(0, 24);
                                        int iLongValue = nullableLong3 != null ? (int) nullableLong3.longValue() : 0;
                                        int integer = ecs2.mResultSet.getInteger(0, 30);
                                        Integer nullableInteger = ecs2.mResultSet.getNullableInteger(0, 40);
                                        if (nullableInteger == null) {
                                            nullableInteger = null;
                                        }
                                        Integer numA00 = AbstractC182178hg.A00(nullableInteger);
                                        if (!hashSet.contains("groupParticipationApprovalStatus")) {
                                            HashSet hashSet2 = new HashSet(hashSet);
                                            hashSet = hashSet2;
                                            hashSet2.add("groupParticipationApprovalStatus");
                                        }
                                        String string4 = ecs2.mResultSet.getString(0, 32);
                                        Long nullableLong4 = ecs2.mResultSet.getNullableLong(0, 39);
                                        long jLongValue2 = nullableLong4 != null ? nullableLong4.longValue() : 0L;
                                        Long nullableLong5 = ecs2.mResultSet.getNullableLong(0, 31);
                                        int iLongValue2 = nullableLong5 != null ? (int) nullableLong5.longValue() : 0;
                                        String string5 = ecs2.mResultSet.getString(0, 34);
                                        Long nullableLong6 = ecs2.mResultSet.getNullableLong(0, 33);
                                        int iLongValue3 = nullableLong6 != null ? (int) nullableLong6.longValue() : 0;
                                        Integer nullableInteger2 = ecs2.mResultSet.getNullableInteger(0, 35);
                                        if (nullableInteger2 == null) {
                                            nullableInteger2 = null;
                                        }
                                        MemberRequestApprovalSetting memberRequestApprovalSetting = (MemberRequestApprovalSetting) MemberRequestApprovalSetting.A00.get(nullableInteger2);
                                        if (memberRequestApprovalSetting == null) {
                                            memberRequestApprovalSetting = MemberRequestApprovalSetting.A03;
                                        }
                                        if (!hashSet.contains("memberRequestApprovalSetting")) {
                                            HashSet hashSet3 = new HashSet(hashSet);
                                            hashSet = hashSet3;
                                            hashSet3.add("memberRequestApprovalSetting");
                                        }
                                        long j = ecs2.mResultSet.getLong(0, 13);
                                        Long nullableLong7 = ecs2.mResultSet.getNullableLong(0, 54);
                                        int iLongValue4 = nullableLong7 != null ? (int) nullableLong7.longValue() : 0;
                                        Integer nullableInteger3 = ecs2.mResultSet.getNullableInteger(0, 36);
                                        if (nullableInteger3 == null) {
                                            nullableInteger3 = null;
                                        }
                                        CommunityNewBadgeStatus communityNewBadgeStatus = (CommunityNewBadgeStatus) CommunityNewBadgeStatus.A00.get(nullableInteger3);
                                        if (communityNewBadgeStatus == null) {
                                            communityNewBadgeStatus = CommunityNewBadgeStatus.A03;
                                        }
                                        if (!hashSet.contains("communityNewBadgeStatus")) {
                                            HashSet hashSet4 = new HashSet(hashSet);
                                            hashSet = hashSet4;
                                            hashSet4.add("communityNewBadgeStatus");
                                        }
                                        Integer nullableInteger4 = ecs2.mResultSet.getNullableInteger(0, 42);
                                        if (nullableInteger4 == null) {
                                            nullableInteger4 = null;
                                        }
                                        EnumC22730Aqb enumC22730Aqb = (EnumC22730Aqb) EnumC22730Aqb.A00.get(nullableInteger4);
                                        if (enumC22730Aqb == null) {
                                            enumC22730Aqb = EnumC22730Aqb.A03;
                                        }
                                        if (!hashSet.contains("communityChatsAdminAssistRegistrationStatus")) {
                                            HashSet hashSet5 = new HashSet(hashSet);
                                            hashSet = hashSet5;
                                            hashSet5.add("communityChatsAdminAssistRegistrationStatus");
                                        }
                                        Long nullableLong8 = ecs2.mResultSet.getNullableLong(0, 43);
                                        long jLongValue3 = nullableLong8 != null ? nullableLong8.longValue() : -1L;
                                        Integer nullableInteger5 = ecs2.mResultSet.getNullableInteger(0, 44);
                                        if (nullableInteger5 == null) {
                                            nullableInteger5 = null;
                                        }
                                        Integer numA002 = AbstractC22718AqM.A00(nullableInteger5);
                                        if (!hashSet.contains("attachEventToChatPermission")) {
                                            HashSet hashSet6 = new HashSet(hashSet);
                                            hashSet = hashSet6;
                                            hashSet6.add("attachEventToChatPermission");
                                        }
                                        Long nullableLong9 = ecs2.mResultSet.getNullableLong(0, 45);
                                        int iLongValue5 = nullableLong9 != null ? (int) nullableLong9.longValue() : 0;
                                        Boolean nullableBoolean3 = ecs2.mResultSet.getNullableBoolean(0, 14);
                                        boolean zBooleanValue = nullableBoolean3 != null ? nullableBoolean3.booleanValue() : false;
                                        Integer nullableInteger6 = ecs2.mResultSet.getNullableInteger(0, 46);
                                        Integer numA003 = AbstractC22719AqN.A00(nullableInteger6 != null ? nullableInteger6 : null);
                                        if (!hashSet.contains("pauseStatus")) {
                                            HashSet hashSet7 = new HashSet(hashSet);
                                            hashSet = hashSet7;
                                            hashSet7.add("pauseStatus");
                                        }
                                        Long nullableLong10 = ecs2.mResultSet.getNullableLong(0, 51);
                                        int iLongValue6 = nullableLong10 != null ? (int) nullableLong10.longValue() : 0;
                                        Long nullableLong11 = ecs2.mResultSet.getNullableLong(0, 56);
                                        long jLongValue4 = nullableLong11 != null ? nullableLong11.longValue() : 0L;
                                        Long nullableLong12 = ecs2.mResultSet.getNullableLong(0, 57);
                                        long jLongValue5 = nullableLong12 != null ? nullableLong12.longValue() : 0L;
                                        Boolean nullableBoolean4 = ecs2.mResultSet.getNullableBoolean(0, 52);
                                        community = new Community(enumC22730Aqb, communityMessagingCommunityTypeA00, enumC50832Ma, communityMessagingFbGroupTypeA00, enumC50842Md, communityNewBadgeStatus, memberRequestApprovalSetting, nullableBoolean, nullableBoolean2, numA002, numA00, numA003, nullableLong2, nullableLong, string3, string4, strValueOf, strValueOf2, string, string2, strValueOf3, string5, hashSet, i8, 0, iLongValue3, 0, iLongValue, integer, 0, i7, iLongValue4, iLongValue6, iLongValue5, iLongValue2, 0, jLongValue2, j, jLongValue3, jLongValue4, jLongValue5, zBooleanValue, nullableBoolean4 != null ? nullableBoolean4.booleanValue() : false);
                                        abstractC62992t9.set(community);
                                        return;
                                    }
                                    C2N6.A07(strValueOf3, "profilePicUrl");
                                } else {
                                    C2N6.A07(string2, "name");
                                }
                            } else {
                                C2N6.A07(strValueOf2, "id");
                            }
                        } else {
                            C2N6.A07(strValueOf, "groupId");
                        }
                        throw C0RU.createAndThrow();
                    }
                }
                ((AbstractC62992t9) this.A00).setException(C28971Djp.A00);
                return;
        }
    }

    public C22463Am3(C22B c22b, C22I c22i, int i) {
        this.f934$t = i;
        switch (i) {
            case 0:
            case 3:
                this.A00 = c22i;
                this.A01 = c22b;
                break;
            case 1:
            case 2:
            default:
                this.A01 = c22b;
                this.A00 = c22i;
                break;
        }
    }

    public C22463Am3(C23107AxE c23107AxE, InterfaceC89104Dm interfaceC89104Dm, int i) {
        this.f934$t = i;
        switch (i) {
            case 45:
            case 47:
                this.A01 = c23107AxE;
                this.A00 = interfaceC89104Dm;
                break;
            case 46:
            default:
                this.A00 = interfaceC89104Dm;
                this.A01 = c23107AxE;
                break;
        }
    }

    public C22463Am3(CBS cbs, MailboxFutureImpl mailboxFutureImpl, int i) {
        this.f934$t = i;
        this.A00 = cbs;
        this.A01 = mailboxFutureImpl;
    }

    @NeverInline
    public C22463Am3(Object obj, Object obj2, int i) {
        this.f934$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @NeverInline
    public C22463Am3(E8F e8f, C27848D9r c27848D9r, int i) {
        this.f934$t = i;
        switch (i) {
            case 74:
            case 76:
                this.A01 = c27848D9r;
                this.A00 = e8f;
                break;
            case 75:
            default:
                this.A00 = e8f;
                this.A01 = c27848D9r;
                break;
        }
    }
}
