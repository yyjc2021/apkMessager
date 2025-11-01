package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetManager;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelKt;
import androidx.room.util.DBUtil__DBUtil_androidKt;
import androidx.work.impl.WorkDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.aibot.plugins.core.promptsheet.composerentrypoint.MetaAIPromptSheetComposerEntryPointImpl;
import com.facebook.messaging.threadview.plugins.floatingpill.eventhandler.peoplesummary.PeopleSummaryFloatingPillEventHandler;
import com.facebook.messaging.tincan.tincanoverwamsys.plugins.pushnotificationhandler.pushnotificationhandler.SecureMessageOverWAPushNotificationHandlerImplementation;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.messaging.peoplesummary.repository.PeopleSummaryRepository;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AlA */
/* loaded from: classes6.dex */
public final class C22410AlA extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f889$t;
    public final Object A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22410AlA(String str, Object obj, int i) {
        super(0);
        this.f889$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    public static Object A00(C22410AlA c22410AlA) {
        int i;
        String str = c22410AlA.A01;
        if (C24750yX.areEqual(str, EnumC78313kS.A1m.eventName)) {
            i = 1;
        } else {
            i = 5;
            if (C24750yX.areEqual(str, EnumC78313kS.A1f.eventName)) {
                i = 0;
            }
        }
        String strA0Z = AbstractC10760Rg.A0Z("event_", str);
        AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) c22410AlA.A00;
        HashMap map = abstractC22375Akb.A0E;
        Number number = (Number) map.get(strA0Z);
        int iIntValue = number != null ? number.intValue() : 0;
        if (iIntValue < i) {
            abstractC22375Akb.A0D.markerPoint(729355407, AbstractC10760Rg.A0P(strA0Z, '_', iIntValue + 1));
        }
        map.put(strA0Z, Integer.valueOf(iIntValue + 1));
        return C0Es.A00;
    }

    public static Object A01(C22410AlA c22410AlA) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        PeopleSummaryFloatingPillEventHandler peopleSummaryFloatingPillEventHandler = (PeopleSummaryFloatingPillEventHandler) c22410AlA.A00;
        long seconds = timeUnit.toSeconds(C273418w.A00(peopleSummaryFloatingPillEventHandler.A04));
        PeopleSummaryRepository peopleSummaryRepository = peopleSummaryFloatingPillEventHandler.A08;
        String str = c22410AlA.A01;
        C24750yX.A0G(str, 0);
        AnonymousClass473 anonymousClass473 = peopleSummaryRepository.A01;
        String strA0Z = AbstractC10760Rg.A0Z("SUMMARY_LAST_SEEN_TIMESTAMP_KEY_", str);
        C18O.A1K(anonymousClass473, 0, strA0Z);
        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
        C29071Hm c29071Hm = (C29071Hm) AbstractC29061Hl.A06(anonymousClass473, 131496);
        C48c c48cEdit = fbSharedPreferencesA0W.edit();
        c48cEdit.CkB(c29071Hm.A00(strA0Z), seconds);
        c48cEdit.commit();
        return C0Es.A00;
    }

    public static Object A02(C22410AlA c22410AlA) {
        AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) c22410AlA.A00;
        if (abstractC22375Akb.A0B) {
            QuickPerformanceLogger quickPerformanceLogger = abstractC22375Akb.A0D;
            quickPerformanceLogger.markerAnnotate(729355407, "mws_send_message_counter", abstractC22375Akb.A03);
            quickPerformanceLogger.markerAnnotate(729355407, "mqtt_connection_counter", abstractC22375Akb.A01);
            quickPerformanceLogger.markerAnnotate(729355407, "chatd_connection_counter", abstractC22375Akb.A00);
            quickPerformanceLogger.markerAnnotate(729355407, "notification_counter", abstractC22375Akb.A04);
            quickPerformanceLogger.markerAnnotate(729355407, "fail_reason", c22410AlA.A01);
            quickPerformanceLogger.markerEnd(729355407, (short) 3);
        } else {
            abstractC22375Akb.A0D.markerDrop(729355407);
        }
        ScheduledFuture scheduledFuture = abstractC22375Akb.A06;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        abstractC22375Akb.A06 = null;
        abstractC22375Akb.A02();
        return C0Es.A00;
    }

    public static Object A03(C22410AlA c22410AlA, int i) {
        CKN ckn;
        switch (i) {
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                String str = c22410AlA.A01;
                C24750yX.A0G(str, 0);
                CKN[] cknArrValues = CKN.values();
                int length = cknArrValues.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        ckn = cknArrValues[i2];
                        if (!C24750yX.areEqual(ckn.name(), str)) {
                            i2++;
                        }
                    } else {
                        ckn = CKN.A08;
                    }
                }
                ((C41787JnY) c22410AlA.A00).A01.CL1(ckn);
                break;
            case 49:
                ((C41787JnY) c22410AlA.A00).A01.CL5(AbstractC18180ln.A0e(c22410AlA.A01));
                break;
            default:
                MetaAIPromptSheetComposerEntryPointImpl metaAIPromptSheetComposerEntryPointImpl = (MetaAIPromptSheetComposerEntryPointImpl) c22410AlA.A00;
                C21479AOh c21479AOh = new C21479AOh(c22410AlA.A01, metaAIPromptSheetComposerEntryPointImpl, 0);
                Context context = metaAIPromptSheetComposerEntryPointImpl.A01.A05.A00;
                if (context == null) {
                    context = metaAIPromptSheetComposerEntryPointImpl.A00;
                }
                C22367AkT c22367AkTA0G = C18O.A0G();
                if (c22367AkTA0G != null) {
                    c22367AkTA0G.A0N(context, metaAIPromptSheetComposerEntryPointImpl.A02, metaAIPromptSheetComposerEntryPointImpl.A09, c21479AOh);
                    break;
                }
                break;
        }
        return C0Es.A00;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C22410AlA c22410AlA;
        final C101914pP c101914pP;
        Function1 function1;
        Object value;
        InterfaceC60214UDw interfaceC60214UDwA01;
        int iA05;
        E6D e6d;
        boolean z;
        String str;
        int i;
        boolean z2;
        C23924BRb c23924BRb;
        QuickPerformanceLogger quickPerformanceLoggerA00;
        String string;
        String str2;
        int i2;
        QuickPerformanceLogger quickPerformanceLogger;
        int i3;
        StringBuilder sbA0k;
        int i4;
        AbstractC22375Akb abstractC22375Akb;
        QuickPerformanceLogger quickPerformanceLogger2;
        int i5;
        StringBuilder sbA0k2;
        String str3;
        int i6;
        StringBuilder sbA0k3;
        String str4;
        Object objA0o;
        D90 d90;
        String str5;
        int i7 = this.f889$t;
        switch (i7) {
            case 0:
                String str6 = this.A01;
                c101914pP = (C101914pP) this.A00;
                AbstractC118475hm.A02(c101914pP, str6);
                AbstractC103644sy.A00(c101914pP.A04, c101914pP.A07);
                return C0Es.A00;
            case 1:
                c101914pP = (C101914pP) this.A00;
                final WorkDatabase workDatabase = c101914pP.A04;
                C24750yX.A0C(workDatabase);
                final String str7 = this.A01;
                workDatabase.A0D(new Runnable() { // from class: X.Dgi
                    public static final String __redex_internal_original_name = "CancelWorkRunnable$forTag$1$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        WorkDatabase workDatabase2 = workDatabase;
                        String str8 = str7;
                        C101914pP c101914pP2 = c101914pP;
                        Iterator itA10 = AbstractC22353AkE.A10(DBUtil__DBUtil_androidKt.A02(((C102894rF) workDatabase2.A0M()).A02, new C44820L7b(str8, 7), true, false));
                        while (itA10.hasNext()) {
                            AbstractC118475hm.A01(c101914pP2, AnonymousClass001.A0h(itA10));
                        }
                    }
                });
                AbstractC103644sy.A00(c101914pP.A04, c101914pP.A07);
                return C0Es.A00;
            case 2:
                return new C40889JWs((ComponentActivity) this.A00, this.A01);
            case 3:
                function1 = ((C25203BsF) this.A00).A06;
                function1.invoke(this.A01);
                return C0Es.A00;
            case 4:
                DKB dkb = (DKB) this.A00;
                Context context = dkb.A00;
                FbUserSession fbUserSession = dkb.A04;
                String str8 = this.A01;
                AbstractC27677Czm.A00(context, fbUserSession, str8);
                C2ON c2on = dkb.A03;
                AbstractC27677Czm.A01(fbUserSession, context);
                if (c2on != C2ON.A0B) {
                    dkb.A02.A0v();
                } else if (dkb instanceof C0E) {
                    C24750yX.A0G(str8, 0);
                    AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModelA0Q = AbstractC22356AkH.A0Q(((C0E) dkb).A00);
                    C0WC c0wc = aiBotImmersivePreviewTabViewModelA0Q.A0C;
                    do {
                        value = c0wc.getValue();
                        BST bst = (BST) value;
                        InterfaceC60216UDy interfaceC60216UDy = bst.A04;
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Iterator<E> it = interfaceC60216UDy.iterator();
                        while (true) {
                            String str9 = null;
                            if (it.hasNext()) {
                                Object next = it.next();
                                AbstractC26073CQq abstractC26073CQq = (AbstractC26073CQq) next;
                                if ((abstractC26073CQq instanceof C0G) && (c23924BRb = ((C0G) abstractC26073CQq).A00) != null) {
                                    str9 = c23924BRb.A0I;
                                }
                                AbstractC22358AkJ.A1V(str9, str8, next, arrayListA0t);
                            } else {
                                interfaceC60214UDwA01 = TSj.A01(arrayListA0t);
                                iA05 = bst.A00;
                                if (iA05 >= interfaceC60214UDwA01.size()) {
                                    iA05 = AnonymousClass001.A05(interfaceC60214UDwA01);
                                }
                                if (iA05 < 0) {
                                    iA05 = 0;
                                }
                                e6d = bst.A02;
                                z = bst.A05;
                                str = bst.A03;
                                i = bst.A01;
                                z2 = bst.A06;
                                C24750yX.A0G(e6d, 0);
                            }
                        }
                    } while (!c0wc.AH4(value, new BST(e6d, str, interfaceC60214UDwA01, iA05, i, z, z2)));
                    C22550AnU.A0D(aiBotImmersivePreviewTabViewModelA0Q, str8, ViewModelKt.getViewModelScope(aiBotImmersivePreviewTabViewModelA0Q), 9);
                }
                return C0Es.A00;
            case 5:
                C137756cn c137756cn = (C137756cn) this.A00;
                c137756cn.A02(AbstractC10760Rg.A0N(this.A01, '@'), C0RG.A0j);
                ((C136726b0) c137756cn.A01.A08).A00.A1h();
                return C0Es.A00;
            case 6:
            case 7:
            default:
                return A03(this, i7);
            case 8:
                D8Q d8q = (D8Q) this.A00;
                AbstractC93744aC.A0O(d8q.A02).flowEndCancel(d8q.A00, this.A01);
                d8q.A00 = 0L;
                return C0Es.A00;
            case 9:
                C1T0 c1t0 = (C1T0) this.A00;
                if (c1t0.A00 <= 1) {
                    quickPerformanceLoggerA00 = C1T0.A00(c1t0);
                    string = "first_caller";
                    str2 = this.A01;
                    i2 = 729359070;
                    quickPerformanceLoggerA00.markerAnnotate(i2, string, str2);
                }
                return C0Es.A00;
            case 10:
                ((C1T6) this.A00).A0E = this.A01;
                return C0Es.A00;
            case 11:
                C1T1 c1t1 = (C1T1) this.A00;
                if (C1T1.A05(c1t1, 1)) {
                    C1T1.A00(c1t1).markerAnnotate(729351308, 1, "notification_processing_flow", this.A01);
                }
                return C0Es.A00;
            case 12:
                ((C1T2) this.A00).A06 = this.A01;
                return C0Es.A00;
            case 13:
                quickPerformanceLoggerA00 = ((AbstractC22375Akb) this.A00).A0D;
                string = "message_dropped_reason";
                str2 = this.A01;
                i2 = 729355407;
                quickPerformanceLoggerA00.markerAnnotate(i2, string, str2);
                return C0Es.A00;
            case 14:
                quickPerformanceLoggerA00 = ((AbstractC22375Akb) this.A00).A0D;
                string = "push_processing_error";
                str2 = this.A01;
                i2 = 729355407;
                quickPerformanceLoggerA00.markerAnnotate(i2, string, str2);
                return C0Es.A00;
            case 15:
                AbstractC22375Akb abstractC22375Akb2 = (AbstractC22375Akb) this.A00;
                int i8 = abstractC22375Akb2.A03;
                if (i8 <= 5) {
                    abstractC22375Akb2.A0D.markerPoint(729355407, AbstractC10760Rg.A0P(this.A01, '_', i8));
                }
                return C0Es.A00;
            case 16:
                return A02(this);
            case 17:
                AbstractC22375Akb abstractC22375Akb3 = (AbstractC22375Akb) this.A00;
                int i9 = abstractC22375Akb3.A05 + 1;
                abstractC22375Akb3.A05 = i9;
                if (i9 <= 5) {
                    quickPerformanceLogger = abstractC22375Akb3.A0D;
                    i3 = 729355407;
                    quickPerformanceLogger.markerPoint(729355407, AbstractC10760Rg.A0V("rtc_engine_init_start_", i9));
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("rtc_engine_status_");
                    i4 = abstractC22375Akb3.A05;
                    sbA0k.append(i4);
                    quickPerformanceLogger.markerAnnotate(i3, sbA0k.toString(), this.A01);
                }
                return C0Es.A00;
            case 18:
                abstractC22375Akb = (AbstractC22375Akb) this.A00;
                abstractC22375Akb.A09 = false;
                int i10 = abstractC22375Akb.A01;
                if (i10 <= 5) {
                    quickPerformanceLogger2 = abstractC22375Akb.A0D;
                    i5 = 729355407;
                    quickPerformanceLogger2.markerPoint(729355407, AbstractC10760Rg.A0V("mqtt_network_disconnected_", i10));
                    sbA0k2 = AnonymousClass001.A0k();
                    str3 = "mqtt_disconnect_reason_";
                    sbA0k2.append(str3);
                    sbA0k2.append(abstractC22375Akb.A01);
                    quickPerformanceLogger2.markerAnnotate(i5, sbA0k2.toString(), this.A01);
                }
                abstractC22375Akb.A01++;
                return C0Es.A00;
            case 19:
                abstractC22375Akb = (AbstractC22375Akb) this.A00;
                abstractC22375Akb.A09 = false;
                int i11 = abstractC22375Akb.A01;
                if (i11 <= 5) {
                    quickPerformanceLogger2 = abstractC22375Akb.A0D;
                    i5 = 729355407;
                    quickPerformanceLogger2.markerPoint(729355407, AbstractC10760Rg.A0V(C18M.A00(1820), i11));
                    sbA0k2 = AnonymousClass001.A0k();
                    str3 = "mqtt_connect_failed_reason_";
                    sbA0k2.append(str3);
                    sbA0k2.append(abstractC22375Akb.A01);
                    quickPerformanceLogger2.markerAnnotate(i5, sbA0k2.toString(), this.A01);
                }
                abstractC22375Akb.A01++;
                return C0Es.A00;
            case 20:
                AbstractC22375Akb abstractC22375Akb4 = (AbstractC22375Akb) this.A00;
                i6 = abstractC22375Akb4.A01;
                if (i6 <= 5) {
                    quickPerformanceLoggerA00 = abstractC22375Akb4.A0D;
                    sbA0k3 = AnonymousClass001.A0k();
                    str4 = "mqtt_connection_info_";
                    sbA0k3.append(str4);
                    sbA0k3.append(i6);
                    string = sbA0k3.toString();
                    str2 = this.A01;
                    i2 = 729355407;
                    quickPerformanceLoggerA00.markerAnnotate(i2, string, str2);
                }
                return C0Es.A00;
            case 21:
                AbstractC22375Akb abstractC22375Akb5 = (AbstractC22375Akb) this.A00;
                abstractC22375Akb5.A09 = false;
                int i12 = abstractC22375Akb5.A01;
                if (i12 <= 5) {
                    quickPerformanceLogger = abstractC22375Akb5.A0D;
                    i3 = 729355407;
                    quickPerformanceLogger.markerPoint(729355407, AbstractC10760Rg.A0V("mqtt_connecting_", i12));
                    sbA0k = new StringBuilder();
                    sbA0k.append("mqtt_connection_reason_");
                    i4 = abstractC22375Akb5.A01;
                    sbA0k.append(i4);
                    quickPerformanceLogger.markerAnnotate(i3, sbA0k.toString(), this.A01);
                }
                return C0Es.A00;
            case 22:
                return A00(this);
            case 23:
                AbstractC22375Akb abstractC22375Akb6 = (AbstractC22375Akb) this.A00;
                i6 = abstractC22375Akb6.A03;
                if (i6 <= 5) {
                    quickPerformanceLoggerA00 = abstractC22375Akb6.A0D;
                    sbA0k3 = AnonymousClass001.A0k();
                    str4 = "mws_send_message_exception_";
                    sbA0k3.append(str4);
                    sbA0k3.append(i6);
                    string = sbA0k3.toString();
                    str2 = this.A01;
                    i2 = 729355407;
                    quickPerformanceLoggerA00.markerAnnotate(i2, string, str2);
                }
                return C0Es.A00;
            case 24:
                C113065Rv c113065Rv = (C113065Rv) this.A00;
                AbstractC93744aC.A0O(c113065Rv.A03).flowEndCancel(c113065Rv.A00, this.A01);
                c113065Rv.A00 = 0L;
                c113065Rv.A01 = null;
                return C0Es.A00;
            case 25:
                DMU dmu = (DMU) this.A00;
                UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(dmu.A06);
                long j = dmu.A03;
                userFlowLoggerA0O.flowMarkPoint(j, this.A01);
                AbstractC93744aC.A0O(dmu.A06).flowEndCancel(j, CancelReason.USER_CANCELLED);
                return C0Es.A00;
            case 26:
                DMU dmu2 = (DMU) this.A00;
                AbstractC93744aC.A0O(dmu2.A06).flowEndFail(dmu2.A03, this.A01, null);
                return C0Es.A00;
            case 27:
                return new DNT((C25019BpA) this.A00, this.A01);
            case 28:
                ((C95214d3) this.A00).A0E(this.A01);
                return C0Es.A00;
            case 29:
                return AbstractC165607oQ.A0A(((C145826rK) this.A00).A04).append((CharSequence) AbstractC10760Rg.A0N(this.A01, ' '));
            case 30:
                AbstractC272018e.A05(69356);
                F32 f32 = (F32) this.A00;
                return new C209649yE(f32.A00, f32.A01, this.A01, new EGH(f32, 32));
            case 31:
                C5Z c5z = (C5Z) this.A00;
                Context context2 = c5z.A00;
                C273318u.A05(context2, 69356);
                return new C209649yE(context2, c5z.A01, this.A01, new EGH(c5z, 39));
            case 32:
                function1 = ((C24418BfT) this.A00).A03;
                function1.invoke(this.A01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return A01(this);
            case 34:
                C1XT c1xtA00 = SecureMessageOverWAPushNotificationHandlerImplementation.A00((SecureMessageOverWAPushNotificationHandlerImplementation) this.A00);
                String str10 = this.A01;
                C1XD c1xd = c1xtA00.A00.A06;
                InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c1xd);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
                C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new S0X(c1xd, mailboxFutureImplA04, str10, 0));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C1XT c1xtA002 = SecureMessageOverWAPushNotificationHandlerImplementation.A00((SecureMessageOverWAPushNotificationHandlerImplementation) this.A00);
                String str11 = this.A01;
                try {
                    C1XD c1xd2 = c1xtA002.A00.A06;
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0I2 = C18O.A0I(c1xd2);
                    MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0I2);
                    C18P.A19(mailboxFutureImplA042, interfaceExecutorC879147rA0I2, new S0X(c1xd2, mailboxFutureImplA042, str11, 1));
                } catch (Exception e) {
                    C18960nH.A0H(C18M.A00(842), "logNotificationSynced failed", e);
                }
                return C0Es.A00;
            case 36:
                C33963Fyw c33963Fyw = (C33963Fyw) C273418w.A0D(((C32808FcS) this.A00).A04);
                String str12 = this.A01;
                C24750yX.A0G(str12, 0);
                C25731CAv c25731CAv = c33963Fyw.A00;
                int iA00 = C33963Fyw.A00(str12);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c25731CAv, 0);
                MailboxFutureImpl mailboxFutureImplA043 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                C18P.A1A(mailboxFutureImplA043, interfaceExecutorC879147rA0P, new DT3(iA00, 1, c25731CAv, new C25740CBe(c25731CAv, interfaceExecutorC879147rA0P), mailboxFutureImplA043), false);
                return mailboxFutureImplA043;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                AbstractC65232xP abstractC65232xP = (AbstractC65232xP) this.A00;
                abstractC65232xP.A01.flowEndCancel(abstractC65232xP.A00, this.A01);
                abstractC65232xP.A00 = 0L;
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                InterfaceC76563fY interfaceC76563fY = ((C58042ip) this.A00).A0C;
                if (interfaceC76563fY != null) {
                    interfaceC76563fY.updateRegionPreference(this.A01);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                String str13 = this.A01;
                AssetManager assetManager = ((C26177CWd) this.A00).A00;
                C24750yX.A0I(str13, assetManager);
                return new C27254CrS(str13, assetManager);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                throw AnonymousClass001.A0R("invoke");
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                String str14 = this.A01;
                String str15 = (String) NMy.A01.get(str14);
                if (str15 != null) {
                    str14 = str15;
                }
                AbstractC27805D5f abstractC27805D5f = (AbstractC27805D5f) NMy.A02.remove(str14);
                if (abstractC27805D5f != null) {
                    int iOrdinal = ((MGK) this.A00).ordinal();
                    if (iOrdinal == 0) {
                        abstractC27805D5f.A02();
                    } else if (iOrdinal == 1) {
                        abstractC27805D5f.A04();
                    } else if (iOrdinal == 2) {
                        abstractC27805D5f.A05();
                    } else {
                        if (iOrdinal != 3) {
                            throw C18N.A16();
                        }
                        abstractC27805D5f.A03();
                    }
                }
                C06E c06e = NMy.A03;
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                for (Object obj : c06e) {
                    if (AbstractC18140lj.A0d((String) obj, AbstractC10760Rg.A0M(str14, '$'), false)) {
                        arrayListA0t2.add(obj);
                    }
                }
                Iterator it2 = arrayListA0t2.iterator();
                while (it2.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it2);
                    Activity activityA00 = NEW.A00.A00(strA0h);
                    if (activityA00 != null) {
                        activityA00.finish();
                    }
                    c06e.remove(strA0h);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                InterfaceC50565OYz interfaceC50565OYz = ((LT8) this.A00).A0L;
                if (interfaceC50565OYz == null) {
                    return null;
                }
                interfaceC50565OYz.Cmi(this.A01, AbstractC44809L6o.A00(272), AbstractC44809L6o.A00(237));
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                objA0o = this.A00;
                d90 = (D90) objA0o;
                str5 = this.A01;
                C24750yX.A0G(str5, 0);
                if (str5.equals(d90.A00) && C273418w.A0C(d90.A02).isMarkerOn(755121316)) {
                    C273418w.A0C(d90.A02).markerPoint(755121316, "user_cancel_loading");
                    D90.A01(d90, (short) 4);
                }
                return C0Es.A00;
            case 44:
                c22410AlA = new C22410AlA(this.A01, this.A00, 43);
                return AbstractC22352AkD.A0K(c22410AlA);
            case 45:
                objA0o = AbstractC165617oR.A0o(this.A00);
                d90 = (D90) objA0o;
                str5 = this.A01;
                C24750yX.A0G(str5, 0);
                if (str5.equals(d90.A00)) {
                    C273418w.A0C(d90.A02).markerPoint(755121316, "user_cancel_loading");
                    D90.A01(d90, (short) 4);
                    break;
                }
                return C0Es.A00;
            case 46:
                c22410AlA = new C22410AlA(this.A01, this.A00, 45);
                return AbstractC22352AkD.A0K(c22410AlA);
            case 47:
                C46268LvK c46268LvK = (C46268LvK) C273418w.A0D(((CT5) this.A00).A01);
                String str16 = this.A01;
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = c46268LvK.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA044 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                if (!interfaceExecutorC879147rARm.CtE(new Ns8(c46268LvK, mailboxFutureImplA044, new C25749CBn(interfaceExecutorC879147rARm, c46268LvK), str16, 10))) {
                    mailboxFutureImplA044.cancel(false);
                }
                return mailboxFutureImplA044;
        }
    }
}
