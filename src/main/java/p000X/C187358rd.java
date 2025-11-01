package p000X;

import android.content.res.Resources;
import com.facebook.messaging.quickpromotion.chatentity.plugins.usercontrol.usercontroldataload.UserControlDataLoad;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.SessionedNotificationCenter;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.8rd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187358rd implements MailboxCallback {

    /* renamed from: $t */
    public final int f493$t;
    public final Object A00;

    public C187358rd(Function1 function1, int i) {
        this.f493$t = i;
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 6:
            case 13:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
                this.A00 = function1;
                break;
            default:
                this.A00 = function1;
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:109:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0378  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws Resources.NotFoundException {
        Object obj2;
        Object string;
        AbstractC62992t9 abstractC62992t9;
        Object objValueOf;
        Number number;
        MailboxNullable mailboxNullable;
        Long lA0Y;
        Number number2;
        Function1 function1;
        Object objA0Y;
        C180548eO c180548eO;
        C195029Hz c195029Hz;
        Function1 function12;
        Object obj3;
        switch (this.f493$t) {
            case 0:
                ECS ecs = (ECS) ((MailboxNullable) obj).value;
                if (ecs != null) {
                    if (ecs.mResultSet.getCount() != 0) {
                        long j = ecs.mResultSet.getLong(0, 1);
                        String string2 = ecs.mResultSet.getString(0, 4);
                        C24750yX.A0C(string2);
                        long j2 = ecs.mResultSet.getLong(0, 3);
                        boolean z = ecs.mResultSet.getBoolean(0, 8);
                        boolean z2 = ecs.mResultSet.getBoolean(0, 6);
                        boolean z3 = ecs.mResultSet.getBoolean(0, 7);
                        int integer = ecs.mResultSet.getInteger(0, 9);
                        Integer numA00 = AbstractC141346jQ.A00(ecs.mResultSet.getString(0, 10));
                        Boolean nullableBoolean = ecs.mResultSet.getNullableBoolean(0, 11);
                        string = new C141366jS(numA00, string2, integer, j, j2, z, z2, z3, nullableBoolean != null ? nullableBoolean.booleanValue() : false);
                    } else {
                        string = null;
                    }
                    ((Function1) this.A00).invoke(string);
                    return;
                }
                return;
            case 1:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                if (mailboxNullable2 != null && (obj2 = mailboxNullable2.value) != null) {
                    string = obj2.toString();
                }
                ((Function1) this.A00).invoke(string);
                return;
            case 2:
                MailboxNullable mailboxNullable3 = (MailboxNullable) obj;
                if (mailboxNullable3 == null || (number2 = (Number) mailboxNullable3.value) == null) {
                    return;
                }
                function1 = (Function1) this.A00;
                objA0Y = AbstractC93744aC.A0Y(number2);
                function1.invoke(objA0Y);
                return;
            case 3:
                ECS ecs2 = (ECS) ((MailboxNullable) obj).value;
                if (ecs2 == null || C18N.A04(ecs2) <= 0) {
                    ((AnonymousClass794) this.A00).A09(null);
                    return;
                }
                C5OG c5og = (C5OG) this.A00;
                c5og.A00 = C18N.A04(ecs2);
                C5OG.A00(c5og);
                return;
            case 4:
                Number number3 = (Number) ((MailboxNullable) obj).value;
                if (number3 != null) {
                    ((C177708Wo) this.A00).A00 = number3.intValue();
                    return;
                }
                return;
            case 5:
                Mailbox mailbox = (Mailbox) obj;
                if (mailbox.getNotificationCenter() != null) {
                    C181128ff c181128ff = (C181128ff) this.A00;
                    if (c181128ff.A00 != null) {
                        mailbox.getAccountSession().getSessionedNotificationCenter().removeEveryObserver(c181128ff.A00);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                Function1 function13 = (Function1) this.A00;
                AccountSession accountSession = ((Mailbox) obj).getAccountSession();
                C24750yX.A0C(accountSession);
                function13.invoke(accountSession);
                return;
            case 7:
                Mailbox mailbox2 = (Mailbox) obj;
                C24750yX.A0G(mailbox2, 0);
                SessionedNotificationCenter sessionedNotificationCenter = mailbox2.getAccountSession().getSessionedNotificationCenter();
                C24750yX.A0C(sessionedNotificationCenter);
                C179908d1 c179908d1 = (C179908d1) this.A00;
                sessionedNotificationCenter.addObserver(c179908d1.A04, "MCAMediaSendAddedPendingSendNotification", 1, null);
                sessionedNotificationCenter.addObserver(c179908d1.A07, "MCAMediaSendProgressNotification", 1, null);
                sessionedNotificationCenter.addObserver(c179908d1.A08, "MCAMediaSendSuccessNotification", 1, null);
                sessionedNotificationCenter.addObserver(c179908d1.A06, "MCAMediaSendFailureNotification", 1, null);
                sessionedNotificationCenter.addObserver(c179908d1.A05, "MCAMediaSendCancellationNotification", 1, null);
                return;
            case 8:
                MailboxNullable mailboxNullable4 = (MailboxNullable) obj;
                abstractC62992t9 = (AbstractC62992t9) this.A00;
                objValueOf = Integer.valueOf((mailboxNullable4 == null || (number = (Number) mailboxNullable4.value) == null) ? 0 : number.intValue());
                abstractC62992t9.set(objValueOf);
                return;
            case 9:
            case 10:
                abstractC62992t9 = (AbstractC62992t9) this.A00;
                objValueOf = ((MailboxNullable) obj).value;
                abstractC62992t9.set(objValueOf);
                return;
            case 11:
                return;
            case 12:
                InterfaceC22166Agu interfaceC22166Agu = (InterfaceC22166Agu) this.A00;
                if (interfaceC22166Agu != null) {
                    interfaceC22166Agu.CIe();
                    return;
                }
                return;
            case 13:
                MailboxNullable mailboxNullable5 = (MailboxNullable) obj;
                function1 = (Function1) this.A00;
                objA0Y = (mailboxNullable5 == null || (obj3 = mailboxNullable5.value) == null) ? null : obj3.toString();
                function1.invoke(objA0Y);
                return;
            case 14:
            case 16:
            case 18:
            case 32:
            default:
                function12 = (Function1) this.A00;
                function12.invoke(obj);
                return;
            case 15:
                MailboxNullable mailboxNullable6 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable6, 0);
                ECS ecs3 = (ECS) mailboxNullable6.value;
                if (ecs3 != null) {
                    if (C18N.A04(ecs3) == 0) {
                        c180548eO = ((UserControlDataLoad) this.A00).A05;
                        c195029Hz = null;
                    } else {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        int iA04 = C18N.A04(ecs3);
                        for (int i = 0; i < iA04; i++) {
                            String strA16 = AbstractC93734aB.A16(ecs3, i, 0);
                            C24750yX.A0C(strA16);
                            long j3 = ecs3.mResultSet.getLong(i, 1);
                            int integer2 = ecs3.mResultSet.getInteger(i, 2);
                            int integer3 = ecs3.mResultSet.getInteger(i, 3);
                            boolean z4 = ecs3.mResultSet.getBoolean(i, 8);
                            String string3 = ecs3.mResultSet.getString(i, 4);
                            String string4 = ecs3.mResultSet.getString(i, 5);
                            String string5 = ecs3.mResultSet.getString(i, 6);
                            String string6 = ecs3.mResultSet.getString(i, 7);
                            C9HH c9hh = new C9HH();
                            c9hh.A07 = strA16;
                            c9hh.A02 = j3;
                            c9hh.A01 = integer2;
                            c9hh.A00 = integer3;
                            c9hh.A08 = z4;
                            c9hh.A06 = string3;
                            c9hh.A04 = string4;
                            c9hh.A05 = string5;
                            c9hh.A03 = string6;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0t.add(c9hh);
                        }
                        c180548eO = ((UserControlDataLoad) this.A00).A05;
                        ImmutableList immutableListA00 = AbstractC07670Bu.A00(arrayListA0t);
                        c195029Hz = new C195029Hz();
                        c195029Hz.A00 = immutableListA00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    c180548eO.A03(c195029Hz, "chatEntityUserControlData");
                    return;
                }
                return;
            case 17:
                ((C187078r9) this.A00).A01(((C22547AnR) obj).A00.intValue() < 2);
                return;
            case 19:
                AbstractC62992t9 abstractC62992t92 = (AbstractC62992t9) this.A00;
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                abstractC62992t92.set(obj);
                return;
            case 20:
                mailboxNullable = (MailboxNullable) obj;
                abstractC62992t9 = (AbstractC62992t9) this.A00;
                Number number4 = (Number) mailboxNullable.value;
                objValueOf = number4 == null ? Long.valueOf(number4.longValue()) : null;
                abstractC62992t9.set(objValueOf);
                return;
            case 21:
                ((Function0) this.A00).invoke();
                return;
            case 22:
                mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                abstractC62992t9 = (AbstractC62992t9) this.A00;
                Number number42 = (Number) mailboxNullable.value;
                if (number42 == null) {
                }
                abstractC62992t9.set(objValueOf);
                return;
            case 23:
                MailboxNullable mailboxNullable7 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable7, 0);
                Number number5 = (Number) mailboxNullable7.value;
                int iIntValue = number5 != null ? number5.intValue() : 0;
                function1 = (Function1) this.A00;
                objA0Y = Integer.valueOf(iIntValue);
                function1.invoke(objA0Y);
                return;
            case 24:
            case 25:
            case 28:
                function12 = (Function1) this.A00;
                C24750yX.A0F(obj);
                function12.invoke(obj);
                return;
            case 26:
                if (!C18O.A1Y(obj, true)) {
                    return;
                }
                function12 = (Function1) this.A00;
                function12.invoke(obj);
                return;
            case 27:
                function1 = (Function1) this.A00;
                Boolean bool = (Boolean) ((MailboxNullable) obj).value;
                objA0Y = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                function1.invoke(objA0Y);
                return;
            case 29:
                ECS ecs4 = (ECS) ((MailboxNullable) obj).value;
                boolean z5 = true;
                if (ecs4 != null && C18N.A04(ecs4) <= 0) {
                    z5 = false;
                }
                ((C122625pu) C273418w.A0D(((C122615pt) this.A00).A01)).A00(z5);
                return;
            case 30:
                MailboxNullable mailboxNullable8 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable8, 0);
                Number number6 = (Number) mailboxNullable8.value;
                if (number6 != null) {
                    lA0Y = AbstractC93744aC.A0Y(number6);
                    if (lA0Y != null) {
                        AbstractC78323kT.A02("cutover_thread_call_attempt", C17700kr.A00, null);
                    }
                } else {
                    lA0Y = null;
                }
                ((AbstractC62992t9) this.A00).set(lA0Y);
                return;
            case 31:
                CQLResultSet cQLResultSet = (CQLResultSet) obj;
                ((C5S8) this.A00).A03.setResult(new MailboxNullable(cQLResultSet == null ? null : new C5SJ(cQLResultSet)));
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                if (((Boolean) obj).booleanValue()) {
                    return;
                }
                C273418w.A06(((C147276ty) this.A00).A00).DBH(new C09D(C09D.A01("SdkDraftMessageWriter", "Save draft failed using SDK API")));
                return;
            case 34:
                ((InterfaceC17960lN) C273418w.A0D(((C141896kN) this.A00).A02)).now();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                InterfaceC90664Ky interfaceC90664Ky = (InterfaceC90664Ky) obj;
                interfaceC90664Ky.DGk();
                Class<?> cls = interfaceC90664Ky.getClass();
                Map map = C08O.A03;
                C24750yX.A0G(cls, 1);
                AbstractC069208n.A01(cls);
                ((C4AO) this.A00).cancel();
                return;
            case 36:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ((InterfaceC22283Aj3) this.A00).Bfc(zBooleanValue, zBooleanValue ? null : "Send thread read receipt via MailboxSDK failed");
                return;
        }
    }

    @NeverInline
    public C187358rd(Object obj, int i) {
        this.f493$t = i;
        this.A00 = obj;
    }
}
