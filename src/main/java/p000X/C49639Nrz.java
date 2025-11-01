package p000X;

import android.os.ConditionVariable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.databaseredactor.mca.MailboxDatabaseRedactorJNI;
import com.facebook.messaging.contacts.ranking.featurewallet.PpmlInitializer;
import com.facebook.messaging.contacts.ranking.featurewallet.task.OdmlRerankerWorker;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.minospushnotification.mca.MailboxMinosPushNotificationJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.reactionv2.mca.MailboxReactionV2JNI;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Nrz */
/* loaded from: classes9.dex */
public final class C49639Nrz implements MailboxCallback {

    /* renamed from: $t */
    public final int f2911$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C49639Nrz(int i, Object obj, Object obj2, Object obj3) {
        this.f2911$t = i;
        this.A00 = obj2;
        this.A02 = obj3;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:294:0x03f2  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
        String string;
        C22I c22i;
        boolean z;
        Object obj2;
        InterfaceC90164Io interfaceC90164IoA08;
        long j;
        switch (this.f2911$t) {
            case 0:
                QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) this.A01;
                quickPerformanceLogger.markerPoint(1021655097, "persist_keys_end");
                Object obj3 = ((MailboxNullable) obj).value;
                Number number = obj3 instanceof Number ? (Number) obj3 : null;
                if (number == null) {
                    string = StrictModeDI.empty;
                    quickPerformanceLogger.markerAnnotate(1021655097, "persist_result", string);
                    quickPerformanceLogger.markerAnnotate(1021655097, "failure_reason", "persist_failure");
                    quickPerformanceLogger.markerEnd(1021655097, (short) 3);
                    c22i = (C22I) this.A00;
                    z = false;
                } else if (number.intValue() == 0) {
                    quickPerformanceLogger.markerAnnotate(1021655097, "persist_result", "success");
                    quickPerformanceLogger.markerEnd(1021655097, (short) 2);
                    c22i = (C22I) this.A00;
                    z = true;
                } else {
                    string = number.toString();
                    if (string == null) {
                    }
                    quickPerformanceLogger.markerAnnotate(1021655097, "persist_result", string);
                    quickPerformanceLogger.markerAnnotate(1021655097, "failure_reason", "persist_failure");
                    quickPerformanceLogger.markerEnd(1021655097, (short) 3);
                    c22i = (C22I) this.A00;
                    z = false;
                }
                c22i.A05(Boolean.valueOf(z));
                return;
            case 1:
                AccountSession accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C46260LvC.A00, 1);
                NotificationScope notificationScopeA01 = accountSession.getSessionedNotificationCenterCallbackManager().A01(new C44816L6x(strA1G, this, 14), strA1G, 1);
                ECF.A1U(notificationScopeA01, this.A01, strA1G);
                MailboxDatabaseRedactorJNI.dispatchVOOO(0, accountSession, this.A02, notificationScopeA01);
                return;
            case 2:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, false, 0, 1, null, (PrivacyContext) this.A02, "MCAMailboxGlobalDeleteSettings", "DisableGlobalDeleteSenderMitigationNux", L7S.A00(this, 17));
                return;
            case 3:
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
                L7S l7sA00 = L7S.A00(this, 25);
                L7B l7b = C140206hE.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0R, 0, 0, "MCAMailboxMemberRequests", "GroupMembershipRequestCount", l7sA00);
                return;
            case 4:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                ECS ecs = (ECS) mailboxNullable.value;
                if (ecs == null || C18N.A04(ecs) != 1) {
                    return;
                }
                Object obj4 = mailboxNullable.value;
                if (obj4 == null) {
                    throw AnonymousClass001.A0O();
                }
                ECS ecs2 = (ECS) obj4;
                Object obj5 = this.A02;
                String string2 = ecs2.mResultSet.getString(0, 2);
                if (string2 != null) {
                    int i = Integer.parseInt(string2);
                    if (i == 1) {
                        obj2 = this.A01;
                        interfaceC90164IoA08 = C1CO.A08();
                        j = 36325665160846019L;
                    } else {
                        if (i != 2) {
                            return;
                        }
                        obj2 = this.A01;
                        interfaceC90164IoA08 = C1CO.A08();
                        j = 36325665160911556L;
                    }
                    if (C18N.A1X(interfaceC90164IoA08, j)) {
                        C101754p6 c101754p6 = new C101754p6((C4GJ) this.A00);
                        Integer numValueOf = Integer.valueOf(ecs2.mResultSet.getInteger(0, 0));
                        Long lValueOf = Long.valueOf(ecs2.mResultSet.getLong(0, 3));
                        String string3 = ecs2.mResultSet.getString(0, 2);
                        Integer numValueOf2 = Integer.valueOf(string3 != null ? Integer.parseInt(string3) : 0);
                        String string4 = ecs2.mResultSet.getString(0, 1);
                        C24750yX.A0C(string4);
                        c101754p6.A03(numValueOf, lValueOf, numValueOf2, C18O.A0w(string4, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)).addResultCallback(new L7P(obj2, obj5, 5));
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e != null) {
                    int integer = ecsA0e.mResultSet.getInteger(0, 2);
                    Map map = MHY.A00;
                    Integer numValueOf3 = Integer.valueOf(integer);
                    MHY mhy = (MHY) map.get(numValueOf3);
                    if (mhy == null) {
                        mhy = MHY.A03;
                    }
                    int iOrdinal = mhy.ordinal();
                    if (iOrdinal == 0) {
                        C46892MUz c46892MUz = (C46892MUz) this.A02;
                        ((C22G) C273418w.A0D(c46892MUz.A03)).A00(c46892MUz.A00, numValueOf3);
                        return;
                    } else {
                        if (iOrdinal != 1 && iOrdinal != 2) {
                            throw C18N.A16();
                        }
                        C46892MUz c46892MUz2 = (C46892MUz) this.A02;
                        ((C22G) C273418w.A0D(c46892MUz2.A03)).A00(c46892MUz2.A00, numValueOf3);
                        AbstractC45281yp.A01((InterfaceC76223ei) this.A01, (C4GJ) AbstractC165617oR.A0m(c46892MUz2.A02, (AnonymousClass473) this.A00, 16585));
                        return;
                    }
                }
                return;
            case 6:
                ECS ecsA0e2 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e2 != null) {
                    OdmlRerankerWorker odmlRerankerWorker = (OdmlRerankerWorker) this.A02;
                    List list = (List) this.A00;
                    List list2 = (List) this.A01;
                    int iA04 = C18N.A04(ecsA0e2);
                    for (int i2 = 0; i2 < iA04; i2++) {
                        if (odmlRerankerWorker.isStopped() && ((C104234uA) C273418w.A0D(odmlRerankerWorker.A04)).A0E) {
                            return;
                        }
                        list.add(String.valueOf(ecsA0e2.mResultSet.getLong(i2, 0)));
                        list2.add(Integer.valueOf(ecsA0e2.mResultSet.getInteger(i2, 3)));
                    }
                    list.size();
                    if (list.isEmpty() || list2.isEmpty()) {
                        return;
                    }
                    String strA0b = AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", list, null, -1);
                    FbUserSession fbUserSession = odmlRerankerWorker.A00;
                    String str = ((FbUserSessionImpl) fbUserSession).A00;
                    C28061Ce c28061CeA01 = AbstractC122935qb.A01(str);
                    C0M4 c0m4 = odmlRerankerWorker.A05.A00;
                    C48c c48cA0U = C18P.A0U(c0m4);
                    c48cA0U.CkF(c28061CeA01, strA0b);
                    c48cA0U.commit();
                    String strA0b2 = AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", list2, null, -1);
                    C28061Ce c28061CeA02 = AbstractC122935qb.A02(str);
                    C48c c48cA0U2 = C18P.A0U(c0m4);
                    c48cA0U2.CkF(c28061CeA02, strA0b2);
                    c48cA0U2.commit();
                    if (odmlRerankerWorker.isStopped() && ((C104234uA) C273418w.A0D(odmlRerankerWorker.A04)).A0E) {
                        return;
                    }
                    ((C123945sU) AbstractC29061Hl.A06(fbUserSession, 131871)).A00();
                    if (odmlRerankerWorker.isStopped() && ((C104234uA) C273418w.A0D(odmlRerankerWorker.A04)).A0E) {
                        return;
                    }
                    PpmlInitializer ppmlInitializer = (PpmlInitializer) AbstractC272018e.A05(49413);
                    ppmlInitializer.A02();
                    AbstractRunnableC50869Og6 abstractRunnableC50869Og6 = ppmlInitializer.A04;
                    Execution.initialize();
                    Execution.executeOnMainContext(abstractRunnableC50869Og6, 0, 0L, true);
                    ppmlInitializer.A03(C0RG.A0C);
                    return;
                }
                return;
            case 7:
                C140416hc c140416hc = (C140416hc) ((MailboxNullable) obj).value;
                if (c140416hc != null) {
                    LBl lBl = (LBl) this.A02;
                    ConcurrentHashMap concurrentHashMap = lBl.A0E;
                    concurrentHashMap.clear();
                    C30301Nb c30301Nb = (C30301Nb) C273418w.A0D(lBl.A08);
                    FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                    ImmutableList immutableListA00 = c30301Nb.A00(fbUserSession2);
                    int iA042 = C18N.A04(c140416hc);
                    for (int i3 = 0; i3 < iA042; i3++) {
                        int i4 = (int) c140416hc.mResultSet.getLong(i3, 0);
                        ConcurrentHashMap concurrentHashMap2 = lBl.A0D;
                        Integer numValueOf4 = Integer.valueOf(i4);
                        S1Z s1z = (S1Z) concurrentHashMap2.get(numValueOf4);
                        C1F6 c1f6 = new C1F6();
                        c1f6.A07(immutableListA00);
                        if (s1z != null) {
                            c1f6.A07(ImmutableList.copyOf(s1z.A03()));
                        }
                        ImmutableSet immutableSetBuild = c1f6.build();
                        C24750yX.A0C(immutableSetBuild);
                        HashMap map2 = lBl.A0B;
                        Integer num = map2.containsKey(numValueOf4) ? (Integer) map2.get(numValueOf4) : null;
                        ViewOnClickListenerC48808NbL viewOnClickListenerC48808NbL = null;
                        C27334Css c27334CssA00 = null;
                        C27334Css c27334CssA002 = null;
                        String string5 = c140416hc.mResultSet.getString(i3, 7);
                        ECF.A1Y(string5);
                        String string6 = c140416hc.mResultSet.getString(i3, 8);
                        String string7 = c140416hc.mResultSet.getString(i3, 26);
                        boolean z2 = c140416hc.mResultSet.getBoolean(i3, 59);
                        boolean zA1P = AnonymousClass001.A1P(c140416hc.mResultSet.getInteger(i3, 1), 8);
                        ThreadKey threadKey = (ThreadKey) this.A01;
                        C82c c82c = lBl.A01;
                        View.OnClickListener onClickListenerA00 = null;
                        if (c82c != null) {
                            if (AbstractC061004r.A0J(c82c.A01(), i4)) {
                                C82c c82c2 = lBl.A01;
                                if (c82c2 != null) {
                                    onClickListenerA00 = c82c2.A00(threadKey, i4);
                                }
                            }
                            String string8 = c140416hc.mResultSet.getString(i3, 25);
                            if (string8 != null && string8.length() != 0 && immutableSetBuild.contains(string8)) {
                                viewOnClickListenerC48808NbL = new ViewOnClickListenerC48808NbL(fbUserSession2, threadKey, lBl, s1z, c140416hc, string8, i3, 0);
                            }
                            String string9 = c140416hc.mResultSet.getString(i3, 11);
                            if (string9 != null && string9.length() != 0 && immutableSetBuild.contains(string9)) {
                                String string10 = c140416hc.mResultSet.getString(i3, 10);
                                C24750yX.A0C(string10);
                                c27334CssA00 = AbstractC47232Mef.A00(new ViewOnClickListenerC48808NbL(fbUserSession2, threadKey, lBl, s1z, c140416hc, string9, i3, 1), string10);
                            }
                            String string11 = c140416hc.mResultSet.getString(i3, 17);
                            if (string11 != null && string11.length() != 0 && immutableSetBuild.contains(string11)) {
                                String string12 = c140416hc.mResultSet.getString(i3, 16);
                                C24750yX.A0C(string12);
                                c27334CssA002 = AbstractC47232Mef.A00(new ViewOnClickListenerC48808NbL(fbUserSession2, threadKey, lBl, s1z, c140416hc, string11, i3, 2), string12);
                            }
                            concurrentHashMap.put(numValueOf4, new C6YA(viewOnClickListenerC48808NbL, onClickListenerA00, null, null, c27334CssA00, c27334CssA002, null, string7, string6, string5, null, num, zA1P ? 1 : 0, z2));
                        }
                        C24750yX.A0O("dismissButtonClickListener");
                        throw C0RU.createAndThrow();
                    }
                    C273418w.A0E(lBl.A05).execute(new O8L(lBl));
                    return;
                }
                return;
            case 8:
                ECS ecsA0e3 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e3 != null) {
                    Object objA0h = AbstractC93744aC.A0h(MHY.A00, ecsA0e3.mResultSet.getInteger(0, 2));
                    if (objA0h == null) {
                        objA0h = MHY.A03;
                    }
                    ((Function2) this.A01).invoke(objA0h, new C22371AkX(42, this.A00, this.A02));
                    return;
                }
                return;
            case 9:
            case 10:
            default:
                ((AtomicReference) this.A02).set(obj);
                ((ConditionVariable) this.A01).open();
                return;
            case 11:
                AccountSession accountSession2 = (AccountSession) obj;
                String strA1G2 = ECF.A1G(C46263LvF.A00, 6);
                NotificationScope notificationScopeA00 = C49662Nsw.A00(accountSession2.getSessionedNotificationCenterCallbackManager(), this, strA1G2, 7);
                ECF.A1U(notificationScopeA00, this.A02, strA1G2);
                MailboxMinosPushNotificationJNI.dispatchVOOO(2, accountSession2, this.A01, notificationScopeA00);
                return;
            case 12:
                MailboxReactionV2JNI.dispatchVOO(1, obj, ((AbstractC89134Dp) this.A02).A00);
                ((MailboxObservableImpl) this.A01).setResult(null);
                return;
        }
    }
}
