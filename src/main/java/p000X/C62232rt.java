package p000X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.Log;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.endtoend.EndToEnd;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.msys.threadlist.plugins.core.itemsupplier.ThreadListItemSupplierImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.config.infranosqlite.MsysInfraNoSqliteObjectHolder;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AppStateHandler;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.mci.SessionedNotificationCenter;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.2rt */
/* loaded from: classes2.dex */
public final class C62232rt implements MailboxCallback {

    /* renamed from: $t */
    public final int f143$t;
    public final Object A00;

    public C62232rt(Function1 function1, int i) {
        this.f143$t = i;
        if (i != 0) {
            this.A00 = function1;
        } else {
            this.A00 = function1;
        }
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public final /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
        ECS ecs;
        boolean z;
        String string;
        String string2;
        String string3;
        String string4;
        EnumC31401Sp enumC31401SpA00;
        int i;
        MailboxCallback[] mailboxCallbackArr;
        String str;
        Object obj2;
        AbstractC62992t9 abstractC62992t9;
        Object nullableLong;
        switch (this.f143$t) {
            case 1:
                C99384kb c99384kb = (C99384kb) obj;
                ScheduledExecutorService scheduledExecutorService = AbstractC99344kW.A01;
                C99334kV c99334kV = (C99334kV) this.A00;
                if (!c99384kb.A02) {
                    C18960nH.A0E("[MP] MediaBankStorageManagement", "Failed to fetch EB status");
                    return;
                }
                boolean z2 = c99384kb.A01;
                long jLongValue = c99384kb.A00.longValue();
                C2X6 c2x6 = c99334kV.A00;
                c2x6.A03 = true;
                c2x6.A02 = z2;
                c2x6.A00 = jLongValue;
                C2X6.A00(c2x6);
                return;
            case 2:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable == null || (ecs = (ECS) mailboxNullable.value) == null) {
                    return;
                }
                C52732Wp c52732Wp = (C52732Wp) this.A00;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ecs.mResultSet.getCount();
                C066307b c066307bA09 = AbstractC066207a.A09(0, ecs.mResultSet.getCount());
                ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(c066307bA09, 10));
                Iterator it = c066307bA09.iterator();
                while (it.hasNext()) {
                    int iA00 = ((AbstractC09700Me) it).A00();
                    linkedHashMap.put(Long.valueOf(ecs.mResultSet.getLong(iA00, 0)), Capabilities.A01.A03(new long[]{ecs.mResultSet.getLong(iA00, 9), ecs.mResultSet.getLong(iA00, 37), ecs.mResultSet.getLong(iA00, 38)}));
                    arrayList.add(C0Es.A00);
                }
                if (c52732Wp != null) {
                    c52732Wp.A00.A00 = linkedHashMap;
                    return;
                }
                return;
            case 3:
            case 4:
                C273418w.A0H(((C51372Pc) this.A00).A02);
                return;
            case 5:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                if (mailboxNullable2 == null || (obj2 = mailboxNullable2.value) == null) {
                    throw AnonymousClass001.A0T("error in fetch contact share settings");
                }
                ((MailboxCallback) this.A00).onCompletion(obj2);
                return;
            case 6:
                ((AbstractC62992t9) this.A00).set(obj);
                return;
            case 7:
                abstractC62992t9 = (AbstractC62992t9) this.A00;
                nullableLong = ((MailboxNullable) obj).value;
                abstractC62992t9.set(nullableLong);
                return;
            case 8:
                final MailboxNullable mailboxNullable3 = (MailboxNullable) obj;
                ((Executor) ((C2XE) this.A00).A00.A04.get()).execute(new Runnable() { // from class: X.56E
                    public static final String __redex_internal_original_name = "ContactsMsysListener$1$1$1";

                    /* JADX WARN: Removed duplicated region for block: B:36:0x0115  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void run() {
                        boolean z3;
                        Object obj3 = mailboxNullable3.value;
                        if (obj3 != null) {
                            C2XD c2xd = ((C2XE) this.A00).A00;
                            ECS ecs2 = (ECS) obj3;
                            if (ecs2.mResultSet.getCount() != 0) {
                                ImmutableList.Builder builder = ImmutableList.builder();
                                for (int i2 = 0; i2 < ecs2.mResultSet.getCount(); i2++) {
                                    C478028m c478028m = (C478028m) c2xd.A08.get();
                                    FbUserSession fbUserSession = c2xd.A03;
                                    C1CP c1cp = new C1CP();
                                    c1cp.A01(EnumC27841Bf.FACEBOOK, String.valueOf(ecs2.mResultSet.getLong(i2, 0)));
                                    c1cp.A0S = new Name(ecs2.mResultSet.getString(i2, 1), ecs2.mResultSet.getString(i2, 2), ecs2.mResultSet.getString(i2, 3));
                                    String string5 = ecs2.mResultSet.getString(i2, 4);
                                    String string6 = ecs2.mResultSet.getString(i2, 5);
                                    if (!AbstractC29281Ij.A0A(string5) || !AbstractC29281Ij.A0A(string6)) {
                                        c1cp.A0h = C478028m.A02(fbUserSession, string5, string6);
                                    }
                                    c1cp.A25 = ecs2.mResultSet.getBoolean(i2, 6);
                                    c1cp.A24 = ecs2.mResultSet.getBoolean(i2, 7);
                                    c1cp.A0j = C2LF.A00(Integer.valueOf(ecs2.mResultSet.getInteger(i2, 8)));
                                    boolean z4 = false;
                                    c1cp.A1q = ecs2.mResultSet.getInteger(i2, 10) == 2;
                                    c1cp.A2A = ecs2.mResultSet.getInteger(i2, 10) == 1;
                                    Long nullableLong2 = ecs2.mResultSet.getNullableLong(i2, 11);
                                    if (nullableLong2 != null) {
                                        c1cp.A0E = nullableLong2.longValue();
                                    }
                                    Long nullableLong3 = ecs2.mResultSet.getNullableLong(i2, 12);
                                    if (nullableLong3 != null) {
                                        c1cp.A0F = nullableLong3.longValue();
                                    }
                                    Long nullableLong4 = ecs2.mResultSet.getNullableLong(i2, 13);
                                    c1cp.A0I = nullableLong4 == null ? 0L : AbstractC93734aB.A07(nullableLong4.longValue());
                                    int integer = ecs2.mResultSet.getInteger(i2, 14);
                                    C26W c26wA00 = ((C477628h) c478028m.A01.get()).A00(integer);
                                    c1cp.A1W = c26wA00.graphQlParamValue;
                                    c1cp.A1b = c26wA00 == C26W.A0C;
                                    if (integer != 2) {
                                        z3 = integer == 3;
                                    }
                                    c1cp.A2H = z3;
                                    c1cp.A24 = integer == 11;
                                    c1cp.A25 = integer == 12;
                                    c1cp.A28 = integer == 4;
                                    c1cp.A00(C478028m.A00(integer));
                                    c1cp.A27 = integer == 20;
                                    if (integer == 22) {
                                        z4 = true;
                                    }
                                    c1cp.A2K = z4;
                                    builder.add((Object) new User(c1cp));
                                }
                                ImmutableList immutableListBuild = builder.build();
                                if (EndToEnd.isRunningEndToEndTest() && c2xd.A02 != null) {
                                    C4GG it2 = immutableListBuild.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            break;
                                        }
                                        if (!c2xd.A02.equals(((User) it2.next()).A17)) {
                                            C0M4 c0m4 = c2xd.A06;
                                            C18N.A0V(c0m4).markerStart(26425574);
                                            C18N.A0V(c0m4).markerEnd(26425574, (short) 2);
                                            break;
                                        }
                                    }
                                }
                                ((C1O8) c2xd.A07.get()).A00(c2xd.A03, immutableListBuild);
                            }
                        }
                    }
                });
                return;
            case 9:
                Mailbox mailbox = (Mailbox) obj;
                C24750yX.A0G(mailbox, 0);
                SessionedNotificationCenter sessionedNotificationCenter = mailbox.getAccountSession().getSessionedNotificationCenter();
                C24750yX.A0C(sessionedNotificationCenter);
                C1O5 c1o5 = (C1O5) this.A00;
                sessionedNotificationCenter.addObserver(c1o5.A0P, "MCDLSTaskDispatchNotification", 1, null);
                C272118f.A01(67352);
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340340324963082L)) {
                    sessionedNotificationCenter.addObserver(c1o5.A0O, "MCIDatabaseCommitNotificationV1", 1, null);
                    return;
                }
                return;
            case 10:
                C2N7 c2n7 = (C2N7) this.A00;
                ConcurrentHashMap concurrentHashMap = c2n7.A04;
                concurrentHashMap.clear();
                ECS ecs2 = (ECS) ((MailboxNullable) obj).value;
                if (ecs2 != null) {
                    int count = ecs2.mResultSet.getCount();
                    for (int i2 = 0; i2 < count; i2++) {
                        long j = ecs2.mResultSet.getLong(i2, 0);
                        String string5 = ecs2.mResultSet.getString(i2, 1);
                        boolean z3 = ecs2.mResultSet.getBoolean(i2, 2);
                        Long nullableLong2 = ecs2.mResultSet.getNullableLong(i2, 3);
                        if (nullableLong2 == null) {
                            AbstractC78323kT.A00(EnumC78313kS.A1O, null, null, string5, C03S.A01(new C03R("thread_key", String.valueOf(j))));
                            nullableLong2 = Long.valueOf(((InterfaceC17960lN) c2n7.A00.A00.get()).now());
                        }
                        concurrentHashMap.put(Long.valueOf(j), new C2N8(nullableLong2, string5, z3));
                    }
                    return;
                }
                return;
            case 11:
                final MailboxNullable mailboxNullable4 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable4, 0);
                final C2W9 c2w9 = (C2W9) this.A00;
                c2w9.A05.A00.get();
                if (!C2W8.A02()) {
                    C2W9.A01(c2w9, mailboxNullable4);
                    return;
                }
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA00);
                C1I7 c1i7 = (C1I7) AbstractC272018e.A08(contextA00, null, 67032);
                c1i7.A01 = new Runnable() { // from class: X.2xx
                    public static final String __redex_internal_original_name = "MsysCallAdminMessagesHandler$checkForNewCallEvents$1$onCompletion$task$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2W9.A01(c2w9, mailboxNullable4);
                    }
                };
                c1i7.A03("HandleNewRtcCallEvents");
                c1i7.A02("ForUiThread");
                ((C1IT) c2w9.A00.A00.get()).A03(c1i7.A01(), "None");
                return;
            case 12:
                ThreadListItemSupplierImplementation threadListItemSupplierImplementation = (ThreadListItemSupplierImplementation) this.A00;
                StaticUnitConfig staticUnitConfig = ThreadListItemSupplierImplementation.A0h;
                threadListItemSupplierImplementation.A0V = (C1Uz) obj;
                return;
            case 13:
                C1X1 c1x1 = (C1X1) this.A00;
                Set set = C1X1.A0B;
                ((C1XT) C273418w.A0D(c1x1.A05)).A07();
                return;
            case 14:
                abstractC62992t9 = (AbstractC62992t9) this.A00;
                ECS ecs3 = (ECS) ((MailboxNullable) obj).value;
                nullableLong = ecs3 != null ? ecs3.mResultSet.getNullableLong(0, 3) : null;
                abstractC62992t9.set(nullableLong);
                return;
            case 15:
                MailboxNullable mailboxNullable5 = (MailboxNullable) obj;
                boolean z4 = false;
                C24750yX.A0G(mailboxNullable5, 0);
                Object obj3 = mailboxNullable5.value;
                if (obj3 != null) {
                    ECS ecs4 = (ECS) obj3;
                    C23I c23i = (C23I) this.A00;
                    Iterable iterableA09 = AbstractC066207a.A09(0, ecs4.mResultSet.getCount());
                    if ((iterableA09 instanceof Collection) && ((Collection) iterableA09).isEmpty()) {
                        z = false;
                    } else {
                        Iterator it2 = iterableA09.iterator();
                        while (it2.hasNext()) {
                            if (ecs4.mResultSet.getInteger(((AbstractC09700Me) it2).A00(), 1) == 16) {
                                z = true;
                            }
                        }
                        z = false;
                    }
                    boolean z5 = ecs4.mResultSet.getCount() == 0;
                    if (!z || z5) {
                        string = "";
                        string2 = "";
                        string3 = "";
                        string4 = "";
                    } else {
                        string = ecs4.mResultSet.getString(0, 7);
                        string2 = ecs4.mResultSet.getString(0, 8);
                        string3 = ecs4.mResultSet.getString(0, 10);
                        string4 = ecs4.mResultSet.getString(0, 26);
                        C24750yX.A0F(string);
                        C24750yX.A0F(string2);
                        C24750yX.A0F(string3);
                        C24750yX.A0F(string4);
                        z4 = true;
                    }
                    C23I.A01(c23i, string, string2, string3, string4, z4);
                    return;
                }
                return;
            case 16:
                ((Mailbox) obj).addStoredProcedureChangedListener(((C1XT) this.A00).A0F);
                return;
            case 17:
                Number number = (Number) obj;
                C2R1 c2r1 = (C2R1) this.A00;
                C24750yX.A0K(number, AbstractC44809L6o.A00(0));
                c2r1.A01 = number.longValue();
                return;
            case 18:
                ECS ecs5 = (ECS) ((MailboxNullable) obj).value;
                if (ecs5 != null) {
                    C2Aq c2Aq = (C2Aq) this.A00;
                    ecs5.mResultSet.getCount();
                    if (ecs5.mResultSet.getCount() != 0) {
                        ArrayList arrayList2 = new ArrayList();
                        int count2 = ecs5.mResultSet.getCount();
                        for (int i3 = 0; i3 < count2; i3++) {
                            long j2 = ecs5.mResultSet.getLong(i3, 0);
                            Long nullableLong3 = ecs5.mResultSet.getNullableLong(i3, 3);
                            long j3 = ecs5.mResultSet.getLong(i3, 2);
                            String string6 = ecs5.mResultSet.getString(i3, 5);
                            if (string6 == null) {
                                string6 = "";
                            }
                            long j4 = ecs5.mResultSet.getLong(i3, 4);
                            long j5 = ecs5.mResultSet.getLong(i3, 7);
                            EnumEntries enumEntries = C21j.A01;
                            String string7 = ecs5.mResultSet.getString(i3, 6);
                            C24750yX.A0C(string7);
                            C21j c21j = (C21j) C21j.A00.get(string7);
                            if (c21j != null) {
                                Map map = EnumC79923nS.A00;
                                String string8 = ecs5.mResultSet.getString(i3, 1);
                                C24750yX.A0C(string8);
                                EnumC79923nS enumC79923nS = (EnumC79923nS) EnumC79923nS.A00.get(string8);
                                if (enumC79923nS != null) {
                                    arrayList2.add(new C51012Nm(c21j, enumC79923nS, nullableLong3, string6, j2, j3, j4, j5));
                                }
                            }
                        }
                        ((C50962Nh) c2Aq.A04.A00.get()).A00.D60(arrayList2);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                Mailbox mailbox2 = (Mailbox) obj;
                Execution.executeInternal(new AbstractRunnableC50869Og6() { // from class: X.2TM
                    public static final String __redex_internal_original_name = "MsysAppStateHandler$5";

                    @Override // java.lang.Runnable
                    public void run() {
                        AppStateHandler appStateHandlerA00 = MsysInfraNoSqliteObjectHolder.A00();
                        if (appStateHandlerA00 == null) {
                            Log.e(AbstractC93724aA.A00(797), "appState is null when attempting to set regular app state update");
                        } else {
                            appStateHandlerA00.setRegularAppStateUpdate(true);
                            appStateHandlerA00.setDisableAppStatePersistence(true);
                        }
                    }
                }, mailbox2.getAccountSession(), 2, 0, 0L, false);
                C30761Pn c30761Pn = (C30761Pn) this.A00;
                C2TP c2tp = (C2TP) C272118f.A01(16794);
                c2tp.A01.get();
                C2TP.A00(c2tp);
                L7B l7b = C2TU.A00;
                C2TU c2tu = new C2TU(new C2SA(mailbox2));
                DisplayMetrics displayMetrics = c30761Pn.A01.getResources().getDisplayMetrics();
                int i4 = displayMetrics.widthPixels;
                int i5 = displayMetrics.heightPixels;
                float fMin = Math.min(1.0f, Math.min(1.0f, 2048.0f / Math.max(1, Math.max(i5, i4))));
                float f = i4;
                Integer numValueOf = Integer.valueOf((int) (f * 0.3f));
                float f2 = i5;
                Integer numValueOf2 = Integer.valueOf((int) (f2 * 0.3f));
                Integer numValueOf3 = Integer.valueOf((int) (f * 0.15f));
                Integer numValueOf4 = Integer.valueOf((int) (f2 * 0.15f));
                Integer numValueOf5 = Integer.valueOf((int) (f * fMin));
                Integer numValueOf6 = Integer.valueOf((int) (f2 * fMin));
                List listAsList = Arrays.asList(1, 2, 3, 4, 5, 7, 12);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = c2tu.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                if (!interfaceExecutorC879147rARm.CtE(new C2TV(mailboxFutureImpl, c2tu, numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, listAsList))) {
                    mailboxFutureImpl.cancel(false);
                }
                L7B l7b2 = C52312Tn.A00;
                C52312Tn c52312Tn = new C52312Tn(new C2SA(mailbox2));
                JSONObject jSONObject = new JSONObject();
                try {
                    AbstractC34721ec.A00.A00.get();
                    String string9 = jSONObject.toString();
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c52312Tn.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(interfaceExecutorC879147rARm2);
                    if (interfaceExecutorC879147rARm2.CtE(new L7O(c52312Tn, mailboxFutureImpl2, string9, 2))) {
                        return;
                    }
                    mailboxFutureImpl2.cancel(false);
                    return;
                } catch (JSONException unused) {
                    return;
                }
            case 20:
                return;
            case 21:
            case 22:
                ((Runnable) this.A00).run();
                return;
            case 23:
            default:
                ((Function1) this.A00).invoke(obj);
                return;
            case 24:
                Mailbox mailbox3 = (Mailbox) obj;
                C31381Sn c31381Sn = (C31381Sn) this.A00;
                synchronized (c31381Sn) {
                    if (mailbox3 == null) {
                        C0OO.A00(mailbox3);
                        throw C0RU.createAndThrow();
                    }
                    c31381Sn.A01 = mailbox3;
                    enumC31401SpA00 = c31381Sn.A04.A00(C0RG.A01);
                    ConcurrentLinkedQueue concurrentLinkedQueue = c31381Sn.A07;
                    mailboxCallbackArr = (MailboxCallback[]) concurrentLinkedQueue.toArray(new MailboxCallback[0]);
                    concurrentLinkedQueue.clear();
                }
                C31361Sl c31361Sl = c31381Sn.A05;
                synchronized (c31381Sn) {
                    C2U9 c2u9 = c31381Sn.A00;
                    if (c2u9 == null) {
                        c2u9 = new C2U9((C2U4) C1Y5.A00("com_facebook_msys_config_plugins_interfaces_flipper_FlipperPluginInterfaceSpec", "Flipper", new Object[]{c31361Sl.A00.A01.A07}));
                        c31381Sn.A00 = c2u9;
                    }
                    C2U6 c2u6 = c2u9.A00.A00;
                    C1Y5.A04.getAndIncrement();
                    C1YE c1ye = c2u6.A00;
                    c1ye.A05("msys.config.flipper.FlipperPluginInterfaceSpec", "maybeInitializeFlipper");
                    c1ye.A00();
                }
                Object obj4 = c31361Sl.A0I.get();
                if (obj4 == null) {
                    C1RM.A00(obj4);
                    throw C0RU.createAndThrow();
                }
                if (!((Boolean) obj4).booleanValue()) {
                    C31381Sn.A03(c31381Sn, mailbox3);
                }
                for (MailboxCallback mailboxCallback : mailboxCallbackArr) {
                    mailboxCallback.onCompletion(mailbox3);
                }
                if (enumC31401SpA00 == EnumC31401Sp.A08) {
                    C31381Sn.A02(c31381Sn);
                    return;
                }
                return;
            case 25:
                ((Mailbox) this.A00).m558lambda$shutdown$2$comfacebookmsysmcaMailbox(null);
                return;
            case 26:
                ((Mailbox) this.A00).m560lambda$shutdownAndEncrypt$4$comfacebookmsysmcaMailbox(null);
                return;
            case 27:
                ((Mailbox) this.A00).m557lambda$logoutAndEncrypt$1$comfacebookmsysmcaMailbox(null);
                return;
            case 28:
                ((Mailbox) this.A00).m559lambda$shutdownAndDelete$3$comfacebookmsysmcaMailbox(null);
                return;
            case 29:
                ((Mailbox) this.A00).m556lambda$logoutAndDelete$0$comfacebookmsysmcaMailbox(null);
                return;
            case 30:
                MailboxNullable mailboxNullable6 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable6, 0);
                ECS ecs6 = (ECS) mailboxNullable6.value;
                if (ecs6 == null) {
                    str = "MsysUserPrefsBoolRepository";
                    C18960nH.A0G(str, "Database error unable to load the user preference");
                    return;
                }
                int count3 = ecs6.mResultSet.getCount();
                for (int i6 = 0; i6 < count3; i6++) {
                    Map map2 = ((C52662Wf) this.A00).A02;
                    C24750yX.A0C(map2);
                    map2.put(ecs6.mResultSet.getString(i6, 0), Boolean.valueOf(ecs6.mResultSet.getBoolean(i6, 1)));
                }
                return;
            case 31:
                MailboxNullable mailboxNullable7 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable7, 0);
                ECS ecs7 = (ECS) mailboxNullable7.value;
                if (ecs7 == null) {
                    str = "MsysUserPrefsIntRepository";
                    C18960nH.A0G(str, "Database error unable to load the user preference");
                    return;
                }
                int count4 = ecs7.mResultSet.getCount();
                for (int i7 = 0; i7 < count4; i7++) {
                    Map map3 = ((C52642Wd) this.A00).A03;
                    C24750yX.A0C(map3);
                    map3.put(ecs7.mResultSet.getString(i7, 0), Long.valueOf(ecs7.mResultSet.getLong(i7, 1)));
                }
                return;
            case 32:
                MailboxNullable mailboxNullable8 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable8, 0);
                ECS ecs8 = (ECS) mailboxNullable8.value;
                if (ecs8 == null) {
                    str = "MsysUserPrefsStringRepository";
                    C18960nH.A0G(str, "Database error unable to load the user preference");
                    return;
                }
                int count5 = ecs8.mResultSet.getCount();
                for (int i8 = 0; i8 < count5; i8++) {
                    Map map4 = ((C52682Wi) this.A00).A02;
                    C24750yX.A0C(map4);
                    map4.put(ecs8.mResultSet.getString(i8, 0), ecs8.mResultSet.getString(i8, 1));
                }
                return;
        }
    }

    @NeverInline
    public C62232rt(Object obj, int i) {
        this.f143$t = i;
        this.A00 = obj;
    }
}
