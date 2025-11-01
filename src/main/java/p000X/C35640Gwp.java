package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.notificationmessages.model.NotificationMessageManageParam;
import com.facebook.messaging.business.notificationmessages.plugins.implementations.optout.MsysNotificationMessagesOptoutCtaHandler;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.reverbfirstmessagetimestamp.mca.MailboxReverbFirstMessageTimestampJNI;
import com.facebook.stories.mca.MailboxStoriesJNI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gwp */
/* loaded from: classes7.dex */
public final class C35640Gwp implements MailboxCallback {

    /* renamed from: $t */
    public final int f1959$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C35640Gwp(Object obj, Object obj2, String str, int i) {
        this.f1959$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:349:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:588:0x05b6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:590:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:594:0x01aa A[SYNTHETIC] */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
        String string;
        ECS ecs;
        String str;
        int i;
        boolean z;
        String string2;
        ThreadKey threadKeyA01;
        int integer;
        C0M4 c0m4;
        ImmutableList immutableListA03;
        Integer nullableInteger;
        Uri uriA00;
        List listA0w;
        C34232GDu c34232GDu;
        String strA0t;
        List listA0w2;
        C51b c51b;
        EL0 el0;
        C2LD c2ldA00;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        Object objA0R;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA02;
        String str2;
        String str3;
        switch (this.f1959$t) {
            case 0:
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A01;
                MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
                ECV ecvA02 = ECV.A02(this, 9);
                L7B l7b = C52Y.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl2, mailboxNullableA0R, 0, 0, "MCAMailboxBroadcastFlow", "CheckPendingTasksStatus", ecvA02);
                return;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 84);
                str2 = "MCAMailboxEchoReaders";
                str3 = "ReverbEchoGetEchoMessageMinSortOrderForThread";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, 0, 0, str2, str3, dbConnectionResolutionCallbackA02);
                return;
            case 2:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, false, 0, 1, "MCAMailboxFTS", "MessengerFTSUniversalSearchQueryMessages", ECV.A02(this, 90));
                return;
            case 3:
                MailboxFutureImpl mailboxFutureImpl3 = (MailboxFutureImpl) this.A01;
                MailboxNullable mailboxNullableA0R2 = AbstractC165617oR.A0R();
                ECV ecvA022 = ECV.A02(this, 93);
                L7B l7b2 = F87.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl3, mailboxNullableA0R2, 0, 0, "MCAMailboxGroupLinks", "PendingInvitationQuery", ecvA022);
                return;
            case 4:
                ECS ecs2 = (ECS) obj;
                if (C18N.A04(ecs2) <= 0 || ecs2.mResultSet.getNullableLong(0, 11) == null) {
                    return;
                }
                HVy hVy = NotificationMessageManageParam.CREATOR;
                NotificationMessageManageParam notificationMessageManageParam = new NotificationMessageManageParam(String.valueOf(ecs2.mResultSet.getNullableLong(0, 11)), FiL.A00(C0RG.A01));
                MsysNotificationMessagesOptoutCtaHandler msysNotificationMessagesOptoutCtaHandler = (MsysNotificationMessagesOptoutCtaHandler) this.A01;
                FbUserSession fbUserSession = msysNotificationMessagesOptoutCtaHandler.A02;
                if (!C18N.A1X(C1CO.A08(), 36326227799596031L)) {
                    ((C6UH) C273418w.A0D(msysNotificationMessagesOptoutCtaHandler.A03)).A00(msysNotificationMessagesOptoutCtaHandler.A00, msysNotificationMessagesOptoutCtaHandler.A01, fbUserSession, notificationMessageManageParam, msysNotificationMessagesOptoutCtaHandler.A05, msysNotificationMessagesOptoutCtaHandler.A06, false, null);
                    return;
                }
                boolean zA1Y = AbstractC22359AkK.A1Y(((Map) this.A00).get(this.A02));
                CHG chg = MigBottomSheetDialogFragment.A00;
                AbstractC26297Cb6.A00(msysNotificationMessagesOptoutCtaHandler.A01, new C35020GjD(), msysNotificationMessagesOptoutCtaHandler.A05, msysNotificationMessagesOptoutCtaHandler.A06, zA1Y);
                return;
            case 5:
                C32827Fcu c32827Fcu = (C32827Fcu) this.A01;
                c32827Fcu.A07.A03("report_completed");
                ((FeedbackReportFragment) this.A00).A1U();
                C135286Vy c135286Vy = c32827Fcu.A03;
                FbUserSession fbUserSession2 = c32827Fcu.A01;
                ThreadKey threadKey = c32827Fcu.A0A;
                String str4 = this.A02;
                FRXParams fRXParams = c32827Fcu.A05;
                EnumC113335Tj enumC113335Tj = fRXParams.A00;
                C24750yX.A0C(enumC113335Tj);
                EnumC113315Th enumC113315Th = fRXParams.A09;
                C24750yX.A0C(enumC113315Th);
                c135286Vy.A0B(fbUserSession2, enumC113335Tj, threadKey, enumC113315Th, str4, null);
                return;
            case 6:
                if (!AnonymousClass001.A1U(obj)) {
                    throw AnonymousClass001.A0T(AbstractC10760Rg.A0k(this.A02, "AdvancedCrypto", AbstractC93744aC.A0n((ThreadKey) this.A01)));
                }
                return;
            case 7:
                ECS ecs3 = (ECS) obj;
                if (C18N.A04(ecs3) <= 0 || (string = ecs3.mResultSet.getString(0, 9)) == null || string.length() == 0) {
                    return;
                }
                C35881H5t.A00((Context) this.A00, (C35881H5t) this.A01, string, this.A02);
                return;
            case 8:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                Object obj2 = mailboxNullable.value;
                if (obj2 == null || (ecs = (ECS) obj2) == null) {
                    return;
                }
                Set set = (Set) this.A00;
                C34407GPx c34407GPx = (C34407GPx) this.A01;
                String str5 = this.A02;
                int iA04 = C18N.A04(ecs);
                for (int i2 = 0; i2 < iA04; i2++) {
                    long jA07 = AbstractC22353AkE.A07(ecs, i2, 0);
                    Long nullableLong = ecs.mResultSet.getNullableLong(i2, 1);
                    Integer nullableInteger2 = ecs.mResultSet.getNullableInteger(i2, 2);
                    boolean z2 = !set.contains(Long.valueOf(jA07));
                    C273418w.A0G(c34407GPx.A05);
                    if (c34407GPx.A00 == null) {
                        str = "fbUserSession";
                        break;
                    } else {
                        long j = i2;
                        String strValueOf = String.valueOf(jA07);
                        if (nullableInteger2 == null) {
                            i = Integer.MIN_VALUE;
                        } else {
                            int iIntValue = nullableInteger2.intValue();
                            if (iIntValue == 2) {
                                i = 3;
                            } else if (iIntValue == 16 || iIntValue == -2) {
                                i = 1;
                            }
                        }
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1630));
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A6X("thread_id", nullableLong);
                            c62112rgA0A.A7f("contact_id_from_ranking_source", strValueOf);
                            c62112rgA0A.A6X("relative_position", Long.valueOf(j));
                            c62112rgA0A.A5N("filtered_in_top_contact", Boolean.valueOf(z2));
                            ECJ.A12(c62112rgA0A, TraceFieldType.TransportType, i);
                            c62112rgA0A.A7f("bcf_session_id", str5);
                            c62112rgA0A.Beo();
                        }
                    }
                }
                return;
            case 9:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable2, 0);
                C34407GPx c34407GPx2 = (C34407GPx) this.A01;
                C0M4 c0m42 = c34407GPx2.A04.A00;
                C33931FyK c33931FyK = (C33931FyK) c0m42.get();
                str = "fbUserSession";
                if (c34407GPx2.A00 != null) {
                    ECS ecs4 = (ECS) mailboxNullable2.value;
                    int iA042 = ecs4 != null ? C18N.A04(ecs4) : -1;
                    C273418w.A0C(c33931FyK.A00).markerPoint(276892616, "top_contacts/query_end");
                    C273418w.A0C(c33931FyK.A00).markerAnnotate(276892616, "num_top_contacts", iA042);
                    C0M4 c0m43 = c34407GPx2.A0A.A00;
                    AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) c0m43.get();
                    ECS ecs5 = (ECS) mailboxNullable2.value;
                    abstractC63092tJ.A0P("num_total_suggested_fetched", ecs5 != null ? C18N.A04(ecs5) : -1);
                    AbstractC63092tJ abstractC63092tJ2 = (AbstractC63092tJ) c0m43.get();
                    EnumC32514FNq enumC32514FNq = (EnumC32514FNq) this.A00;
                    abstractC63092tJ2.A0V("rtr_source", enumC32514FNq.name());
                    LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                    if (mailboxNullable2.value == null) {
                        if (c34407GPx2.A0J) {
                            GLP glp = (GLP) C273418w.A0D(c34407GPx2.A09);
                            FbUserSession fbUserSession3 = c34407GPx2.A00;
                            if (fbUserSession3 != null) {
                                FO6 fo6 = C34407GPx.A0K;
                                C273418w.A0G(c34407GPx2.A0C);
                                glp.A01(enumC32514FNq, fo6, fbUserSession3, "BcfTopContacts result set is empty.", 1, 0, C3KG.A00());
                            }
                        }
                        C273418w.A06(c34407GPx2.A08).DBI("BroadcastFlowSuggestionsFetcher", "Failed to load top contacts from MSYS!");
                        return;
                    }
                    C02M.A05("BcfTopContacts.fetchTopContacts#mailboxCallback", 493235166);
                    ECS ecs6 = (ECS) mailboxNullable2.value;
                    if (ecs6 == null) {
                        return;
                    }
                    String str6 = this.A02;
                    C33931FyK c33931FyK2 = (C33931FyK) c0m42.get();
                    if (c34407GPx2.A00 != null) {
                        C273418w.A0C(c33931FyK2.A00).markerPoint(276892616, "top_contacts/build_model_start");
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        int iA043 = C18N.A04(ecs6);
                        int i3 = 0;
                        int i4 = 0;
                        int i5 = 0;
                        int i6 = 0;
                        int i7 = 0;
                        int i8 = 0;
                        int i9 = 0;
                        int i10 = 0;
                        while (true) {
                            String strA16 = "";
                            if (i4 < iA043) {
                                Long nullableLong2 = ecs6.mResultSet.getNullableLong(i4, 0);
                                if (nullableLong2 != null) {
                                    long jLongValue = nullableLong2.longValue();
                                    linkedHashSetA1B.add(nullableLong2);
                                    int integer2 = ecs6.mResultSet.getInteger(i4, 2);
                                    boolean zA1Y2 = C18O.A1Y(ecs6.mResultSet.getNullableBoolean(i4, 40), true);
                                    Long nullableLong3 = ecs6.mResultSet.getNullableLong(i4, 5);
                                    long jA0A = AbstractC93754aD.A0A(ecs6.mResultSet.getNullableLong(i4, 35));
                                    Long nullableLong4 = ecs6.mResultSet.getNullableLong(i4, 41);
                                    if (integer2 != -2) {
                                        if (integer2 != -1) {
                                            if (integer2 == 1) {
                                                FbUserSession fbUserSession4 = c34407GPx2.A00;
                                                if (fbUserSession4 == null) {
                                                    break;
                                                } else {
                                                    threadKeyA01 = ECI.A0P(fbUserSession4, jLongValue);
                                                    i5++;
                                                }
                                            } else if (integer2 == 2) {
                                                threadKeyA01 = ThreadKey.A0A(jLongValue);
                                                i3++;
                                            } else if (integer2 != 16) {
                                                if (integer2 != 18) {
                                                    i7++;
                                                } else {
                                                    threadKeyA01 = ThreadKey.A05(jLongValue);
                                                    i8++;
                                                }
                                            }
                                            integer = ecs6.mResultSet.getInteger(i4, 2);
                                            if (integer != -2) {
                                                if (integer == -1 || integer == 1) {
                                                    Long nullableLong5 = ecs6.mResultSet.getNullableLong(i4, ThreadKey.A0q(threadKeyA01) ? 0 : 34);
                                                    if (nullableLong5 != null) {
                                                        long jLongValue2 = nullableLong5.longValue();
                                                        Integer nullableInteger3 = ecs6.mResultSet.getNullableInteger(i4, 36);
                                                        if (nullableInteger3 == null || (c2ldA00 = C2MH.A00(nullableInteger3)) == null) {
                                                            c2ldA00 = C2LD.A0L;
                                                        }
                                                        c0m4 = c34407GPx2.A0B.A00;
                                                        immutableListA03 = ((C34232GDu) c0m4.get()).A01(c2ldA00, Integer.valueOf(ecs6.mResultSet.getInteger(i4, 13)), String.valueOf(jLongValue2), ecs6.mResultSet.getString(i4, 33));
                                                        if (immutableListA03 != null) {
                                                            Integer nullableInteger4 = ecs6.mResultSet.getNullableInteger(i4, 16);
                                                            boolean z3 = (nullableInteger4 != null && nullableInteger4.intValue() == 34) || ((nullableInteger = ecs6.mResultSet.getNullableInteger(i4, 16)) != null && nullableInteger.intValue() == 51);
                                                            String strA0q = AbstractC22357AkI.A0q(ecs6, i4);
                                                            if (strA0q == null) {
                                                                strA0q = AbstractC22357AkI.A0p(ecs6, i4);
                                                            }
                                                            C2MQ c2mqA0U = ECG.A0U(threadKeyA01);
                                                            c2mqA0U.A1s = strA0q;
                                                            c2mqA0U.A21 = ecs6.mResultSet.getString(i4, 21);
                                                            c2mqA0U.A2L = zA1Y2;
                                                            c2mqA0U.A1Z = zA1Y2 ? nullableLong2 : null;
                                                            c2mqA0U.A1B = immutableListA03;
                                                            c2mqA0U.A29 = true;
                                                            if (integer2 == -2 || integer2 == 16) {
                                                                String string3 = ecs6.mResultSet.getString(i4, 7);
                                                                if (string3 == null || (listA0w = C18O.A0w(string3, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)) == null || listA0w.size() != 1) {
                                                                    uriA00 = null;
                                                                } else {
                                                                    c34232GDu = (C34232GDu) c0m4.get();
                                                                    if (c34407GPx2.A00 == null) {
                                                                        break;
                                                                    } else {
                                                                        String strA162 = AbstractC93734aB.A16(ecs6, i4, 7);
                                                                        strA0t = (strA162 == null || (listA0w2 = C18O.A0w(strA162, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)) == null) ? null : (String) AbstractC12100Xa.A0V(listA0w2);
                                                                        uriA00 = c34232GDu.A00(ecs6.mResultSet.getNullableLong(i4, 9), strA0t, AbstractC22357AkI.A0u(ecs6, i4));
                                                                    }
                                                                }
                                                            } else {
                                                                c34232GDu = (C34232GDu) c0m4.get();
                                                                if (c34407GPx2.A00 == null) {
                                                                    break;
                                                                } else {
                                                                    strA0t = AbstractC22357AkI.A0t(ecs6, i4);
                                                                    uriA00 = c34232GDu.A00(ecs6.mResultSet.getNullableLong(i4, 9), strA0t, AbstractC22357AkI.A0u(ecs6, i4));
                                                                }
                                                            }
                                                            c2mqA0U.A0S = uriA00;
                                                            C34232GDu c34232GDu2 = (C34232GDu) c0m4.get();
                                                            if (c34407GPx2.A00 == null) {
                                                                break;
                                                            } else {
                                                                c2mqA0U.A0Q = c34232GDu2.A00(ecs6.mResultSet.getNullableLong(i4, 12), ecs6.mResultSet.getString(i4, 10), AbstractC22357AkI.A0w(ecs6, i4));
                                                                c2mqA0U.A0c = integer2 == 18 ? EnumC28011By.A0E : EnumC28011By.A0M;
                                                                c2mqA0U.A0g = nullableLong3 != null ? ThreadKey.A05(nullableLong3.longValue()) : null;
                                                                c2mqA0U.A0N = jA0A;
                                                                c2mqA0U.A1Y = nullableLong4;
                                                                ThreadSummary threadSummaryA0q = ECF.A0q(c2mqA0U);
                                                                FOT fot = z3 ? FOT.A02 : FOT.A01;
                                                                if (C18N.A04(ecs6) > 0 && ecs6.mResultSet.getString(0, 19) != null) {
                                                                    strA16 = AbstractC93734aB.A16(ecs6, 0, 19);
                                                                }
                                                                String str7 = c34407GPx2.A02;
                                                                if (str7 == null) {
                                                                    str = "sectionTag";
                                                                    break;
                                                                } else {
                                                                    int iA00 = ECS.A00(ecs6, i4, 2);
                                                                    if (iA00 == -2) {
                                                                        c51b = C51b.A0F;
                                                                        Double nullableDouble = ecs6.mResultSet.getNullableDouble(i4, 15);
                                                                        C273418w.A0G(c34407GPx2.A0E);
                                                                        C28061Ce c28061Ce = GLI.A06;
                                                                        if (z3) {
                                                                            el0 = EL0.A06;
                                                                        } else {
                                                                            int iOrdinal = enumC32514FNq.ordinal();
                                                                            el0 = iOrdinal != 0 ? iOrdinal != 1 ? EL0.A0B : EL0.A0A : EL0.A0C;
                                                                        }
                                                                        EnumC38231l6 enumC38231l6 = EnumC38231l6.A04;
                                                                        GsO gsO = new GsO();
                                                                        gsO.A02 = threadSummaryA0q;
                                                                        gsO.A01 = fot;
                                                                        gsO.A06 = strA16;
                                                                        gsO.A07 = str7;
                                                                        gsO.A00 = nullableDouble != null ? 0.0d : nullableDouble.doubleValue();
                                                                        gsO.A05 = el0;
                                                                        gsO.A04 = c51b;
                                                                        gsO.A03 = null;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        builderA0x.add((Object) gsO);
                                                                        if (!z3) {
                                                                            i6++;
                                                                        }
                                                                    } else {
                                                                        if (iA00 == -1 || iA00 == 1) {
                                                                            c51b = C51b.A07;
                                                                        } else if (iA00 != 2) {
                                                                            c51b = iA00 != 18 ? C51b.A0T : C51b.A05;
                                                                        }
                                                                        Double nullableDouble2 = ecs6.mResultSet.getNullableDouble(i4, 15);
                                                                        C273418w.A0G(c34407GPx2.A0E);
                                                                        C28061Ce c28061Ce2 = GLI.A06;
                                                                        if (z3) {
                                                                        }
                                                                        EnumC38231l6 enumC38231l62 = EnumC38231l6.A04;
                                                                        GsO gsO2 = new GsO();
                                                                        gsO2.A02 = threadSummaryA0q;
                                                                        gsO2.A01 = fot;
                                                                        gsO2.A06 = strA16;
                                                                        gsO2.A07 = str7;
                                                                        gsO2.A00 = nullableDouble2 != null ? 0.0d : nullableDouble2.doubleValue();
                                                                        gsO2.A05 = el0;
                                                                        gsO2.A04 = c51b;
                                                                        gsO2.A03 = null;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        builderA0x.add((Object) gsO2);
                                                                        if (!z3) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                } else if (integer != 2 && integer != 16) {
                                                    if (integer == 18) {
                                                        c0m4 = c34407GPx2.A0B.A00;
                                                        C34232GDu c34232GDu3 = (C34232GDu) c0m4.get();
                                                        if (c34407GPx2.A00 == null) {
                                                            break;
                                                        } else {
                                                            immutableListA03 = c34232GDu3.A02(ecs6.mResultSet.getString(i4, 31), ecs6.mResultSet.getString(i4, 33));
                                                            if (immutableListA03 != null) {
                                                            }
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                            }
                                            c0m4 = c34407GPx2.A0B.A00;
                                            C34232GDu c34232GDu4 = (C34232GDu) c0m4.get();
                                            if (c34407GPx2.A00 == null) {
                                                break;
                                            } else {
                                                immutableListA03 = c34232GDu4.A03(ecs6.mResultSet.getString(i4, 31), ecs6.mResultSet.getString(i4, 28), ecs6.mResultSet.getString(i4, 30), ecs6.mResultSet.getString(i4, 29), ecs6.mResultSet.getString(i4, 33), ecs6.mResultSet.getString(i4, 32));
                                                if (immutableListA03 != null) {
                                                }
                                            }
                                        } else {
                                            if (zA1Y2) {
                                                FbUserSession fbUserSession5 = c34407GPx2.A00;
                                                if (fbUserSession5 == null) {
                                                    break;
                                                } else {
                                                    threadKeyA01 = ECI.A0P(fbUserSession5, jLongValue);
                                                }
                                            } else {
                                                threadKeyA01 = ThreadKey.A02(jLongValue);
                                            }
                                            i9++;
                                            integer = ecs6.mResultSet.getInteger(i4, 2);
                                            if (integer != -2) {
                                            }
                                            c0m4 = c34407GPx2.A0B.A00;
                                            C34232GDu c34232GDu42 = (C34232GDu) c0m4.get();
                                            if (c34407GPx2.A00 == null) {
                                            }
                                        }
                                    }
                                    threadKeyA01 = ThreadKey.A01(jLongValue);
                                    i10++;
                                    integer = ecs6.mResultSet.getInteger(i4, 2);
                                    if (integer != -2) {
                                    }
                                    c0m4 = c34407GPx2.A0B.A00;
                                    C34232GDu c34232GDu422 = (C34232GDu) c0m4.get();
                                    if (c34407GPx2.A00 == null) {
                                    }
                                }
                                i4++;
                            } else {
                                C273418w.A0G(c34407GPx2.A06);
                                if (c34407GPx2.A00 != null) {
                                    if (C18N.A1X(C1CO.A03(), 72341968117571647L)) {
                                        C35640Gwp c35640Gwp = new C35640Gwp(linkedHashSetA1B, c34407GPx2, str6, 8);
                                        FbUserSession fbUserSession6 = c34407GPx2.A00;
                                        if (fbUserSession6 != null) {
                                            MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession6, 98472);
                                            PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(c34407GPx2.A0D).A00("1231747217564692");
                                            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
                                            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c35640Gwp);
                                            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new EDN(2, mailboxFutureImplA06, mailboxFeatureA0Z, privacyContextA00), false);
                                            z = c34407GPx2.A0J;
                                            if (z) {
                                                ((GLP) C273418w.A0D(c34407GPx2.A09)).A02(C34407GPx.A0K);
                                            }
                                            c34407GPx2.A0I.set(builderA0x.build());
                                            if (z) {
                                                C33931FyK c33931FyK3 = (C33931FyK) c0m42.get();
                                                if (c34407GPx2.A00 != null) {
                                                }
                                            } else {
                                                GLP glp2 = (GLP) C273418w.A0D(c34407GPx2.A09);
                                                FbUserSession fbUserSession7 = c34407GPx2.A00;
                                                if (fbUserSession7 != null) {
                                                    FO6 fo62 = C34407GPx.A0K;
                                                    int iA044 = C18N.A04(ecs6);
                                                    C273418w.A0G(c34407GPx2.A0C);
                                                    glp2.A01(enumC32514FNq, fo62, fbUserSession7, "", 0, iA044, C3KG.A00());
                                                    C33931FyK c33931FyK32 = (C33931FyK) c0m42.get();
                                                    if (c34407GPx2.A00 != null) {
                                                        C273418w.A0C(c33931FyK32.A00).markerPoint(276892616, "top_contacts/build_model_end");
                                                        C273418w.A0C(c33931FyK32.A00).markerAnnotate(276892616, "num_top_threads_to_render", i6);
                                                        ((AbstractC63092tJ) c0m43.get()).A0P("num_top_threads_to_render", i6);
                                                        ((AbstractC63092tJ) c0m43.get()).A0P("group_type_one_to_one_count", i5);
                                                        ((AbstractC63092tJ) c0m43.get()).A0P("group_type_group_thread_count", i3);
                                                        ((AbstractC63092tJ) c0m43.get()).A0P("group_type_community_group_count", i8);
                                                        ((AbstractC63092tJ) c0m43.get()).A0P("group_type_tam_one_to_one_temporary_count", i9);
                                                        ((AbstractC63092tJ) c0m43.get()).A0P("group_type_tam_encrypted_over_wa_group_count", i10);
                                                        ((AbstractC63092tJ) c0m43.get()).A0P("group_type_other_count", i7);
                                                        if (C18N.A04(ecs6) <= 0 || (string2 = ecs6.mResultSet.getString(0, 19)) == null) {
                                                            string2 = "";
                                                        }
                                                        ((AbstractC63092tJ) c0m43.get()).A0V(TraceFieldType.RequestID, string2);
                                                        C02M.A00(-806997594);
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        z = c34407GPx2.A0J;
                                        if (z) {
                                        }
                                        c34407GPx2.A0I.set(builderA0x.build());
                                        if (z) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 10:
                GCK.A00((GCK) this.A00, (FND) this.A01, this.A02, AbstractC93754aD.A0s(((MailboxNullable) obj).value));
                return;
            case 11:
                int iA01 = AnonymousClass001.A01(obj);
                if (iA01 == (3 - C0RG.A0Y.intValue() != 0 ? 4 : 3)) {
                    C34347GJe.A00.A00((FbUserSession) this.A00, this.A02, "connection_state_connected");
                }
                ((C1ZI) this.A01).Bet("notif_processing", AbstractC10760Rg.A0V("Work manager job (Mailbox callback), memState: ", iA01));
                AbstractC872243y.A00().C8D(this.A02, iA01);
                return;
            case 12:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 121);
                str2 = "MCAMailboxMessengerSafeBrowsing";
                str3 = "EvaluateUrl";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, 0, 0, str2, str3, dbConnectionResolutionCallbackA02);
                return;
            case 13:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = new C34064G2q();
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 163);
                str2 = "MCAMailboxReplyReminderDigest";
                str3 = "IsOmThreadEligible";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, 0, 0, str2, str3, dbConnectionResolutionCallbackA02);
                return;
            case 14:
                AccountSession accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(F84.A00, 0);
                NotificationScope notificationScopeA01 = ((C41651s1) accountSession.getNotificationCenterCallbackManager()).A01(new C35687Gyl(this, 11), strA1G, Execution.getExecutionContext() != 0 ? Execution.getExecutionContext() : 1);
                ECF.A1U(notificationScopeA01, this.A01, strA1G);
                MailboxReverbFirstMessageTimestampJNI.dispatchVOOO(0, accountSession, this.A02, notificationScopeA01);
                return;
            case 15:
                Mailbox mailbox2 = (Mailbox) obj;
                String strA1G2 = ECF.A1G(C2TU.A00, 0);
                NotificationScope notificationScopeA00 = ECO.A00(mailbox2.getSessionedNotificationCenterCallbackManager(), this, strA1G2, 44);
                ECF.A1U(notificationScopeA00, this.A01, strA1G2);
                MailboxStoriesJNI.dispatchVOOO(5, mailbox2, this.A02, notificationScopeA00);
                return;
            default:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                objA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA02 = C30184ECb.A00(this, 73);
                str2 = "MCAMailboxVoiceMessages";
                str3 = "FetchVoiceMessagesProgress";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, 0, 0, str2, str3, dbConnectionResolutionCallbackA02);
                return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
