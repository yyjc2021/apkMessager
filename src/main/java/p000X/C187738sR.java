package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.bmop.plugins.bmopcomposerlifecycle.BmopComposerLifeCycleImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.plugins.core.cta.MontageXmaCtaHandler;
import com.facebook.messaging.montage.viewer.MontageViewerActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.threadtheme.mca.MailboxThreadThemeJNI;
import com.facebook.xapp.messaging.admin.event.OnAdminTextVisibleEvent;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8sR */
/* loaded from: classes5.dex */
public final class C187738sR implements MailboxCallback {

    /* renamed from: $t */
    public final int f527$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C187738sR(Object obj, Object obj2, int i) {
        this.f527$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    public static void A00(Object obj, Object obj2) {
        C187738sR c187738sR = (C187738sR) obj;
        C174018An c174018An = (C174018An) obj2;
        C24750yX.A0G(c174018An, 0);
        Number number = c174018An.A01;
        Long lA0Y = number != null ? AbstractC93744aC.A0Y(number) : null;
        if (lA0Y == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        long jLongValue = lA0Y.longValue();
        Number number2 = c174018An.A02;
        if (number2 != null) {
            long jLongValue2 = number2.longValue();
            if (Long.valueOf(jLongValue2) != null) {
                Boolean bool = c174018An.A00;
                if (bool == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                boolean zBooleanValue = bool.booleanValue();
                C140376hY c140376hY = (C140376hY) c187738sR.A01;
                Object obj3 = c187738sR.A00;
                AnonymousClass289 anonymousClass289 = C140376hY.A0C;
                long j = jLongValue2 - 1;
                if (jLongValue >= j || zBooleanValue) {
                    c140376hY.A0A = true;
                    c140376hY.A09(null);
                } else {
                    c140376hY.A09 = true;
                    c140376hY.A09(obj3);
                    if (jLongValue == 0) {
                        ((C30400ELj) AbstractC272018e.A05(81996)).A02(c140376hY.A04, 6);
                    }
                }
                if (jLongValue >= j) {
                    MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(c140376hY.A02);
                    long j2 = c140376hY.A04.A04;
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                    if (interfaceExecutorC879147rA0P.CtE(new C59113TiQ(8, j2, (Object) mailboxFeature, (Object) mailboxFutureImplA04, (Object) 18L))) {
                        return;
                    }
                    mailboxFutureImplA04.cancel(false);
                    return;
                }
                return;
            }
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }

    /* JADX WARN: Removed duplicated region for block: B:222:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:395:? A[RETURN, SYNTHETIC] */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C22G c22g;
        MutableLiveData mutableLiveData;
        Function1 function1;
        ThreadSummary threadSummary;
        Number number;
        Function1 function12;
        Object obj2;
        int i;
        Object c143786nl;
        String strValueOf;
        int iHashCode;
        InterfaceC36410HRk interfaceC36410HRk;
        Object obj3;
        switch (this.f527$t) {
            case 0:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, false, 0, 1, "MCAMailboxCopresence", "TruncateThreadCoPresenceTable", new C187168rJ(this, 5));
                return;
            case 1:
                A00(this, obj);
                return;
            case 2:
                ECS ecs = (ECS) ((MailboxNullable) obj).value;
                if (ecs != null) {
                    int count = ecs.mResultSet.getCount();
                    for (int i2 = 0; i2 < count; i2++) {
                        int i3 = (int) ecs.mResultSet.getLong(i2, 0);
                        Long lValueOf = null;
                        Long lValueOf2 = null;
                        HeterogeneousMap heterogeneousMapA00 = null;
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        String string = "";
                        String str = string;
                        String string2 = string;
                        String str2 = string;
                        C173998Ak c173998Ak = (C173998Ak) this.A01;
                        C0M4 c0m4 = c173998Ak.A02.A00;
                        Drawable drawableA00 = AbstractC210069z9.A00((MigColorScheme) c0m4.get());
                        C2N6.A07(drawableA00, "background");
                        if (i3 == 0) {
                            i = 10011;
                        } else if (i3 == 18) {
                            i = 10028;
                        } else if (i3 == 988) {
                            i = 20;
                        } else if (i3 == 995) {
                            i = 10013;
                        } else if (i3 != 14) {
                            i = 10017;
                            if (i3 != 15) {
                                i = 0;
                            }
                        } else {
                            i = 10014;
                        }
                        MigColorScheme migColorScheme = (MigColorScheme) c0m4.get();
                        C2N6.A07(migColorScheme, "colorScheme");
                        String string3 = ecs.mResultSet.getString(i2, 8);
                        C2N6.A07(string3, "text");
                        C29V c29v = C29V.A09;
                        C29T c29t = C29T.A03;
                        Integer numValueOf = i3 == 995 ? Integer.valueOf(C01892.messenger_qps_messenger_warning_qp_36_alpha) : null;
                        Object obj4 = this.A00;
                        C82c c82c = c173998Ak.A01;
                        if (c82c == null) {
                            C24750yX.A0O("dismissButtonClickListenerInterface");
                            throw C0RU.createAndThrow();
                        }
                        ViewOnClickListenerC42237Jzu viewOnClickListenerC42237Jzu = AbstractC061004r.A0J(c82c.A01(), i3) ? new ViewOnClickListenerC42237Jzu(i3, 1, c173998Ak, obj4) : null;
                        Boolean boolValueOf = Boolean.valueOf(ecs.mResultSet.getBoolean(i2, 59));
                        String string4 = ecs.mResultSet.getString(i2, 25);
                        if (string4 != null && string4.length() != 0) {
                            Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                            AnonymousClass289 anonymousClass289 = C7JW.A04;
                            C7JW c7jw = new C7JW(Long.valueOf(ecs.mResultSet.getLong(i2, 24)), string4, ecs.mResultSet.getString(i2, 58), ecs.mResultSet.getString(i2, 30));
                            C24750yX.A0G(anonymousClass289, 0);
                            C35821gg c35821ggA00 = C35811gf.A00();
                            c35821ggA00.A01(anonymousClass289, c7jw);
                            heterogeneousMapA00 = c35821ggA00.A00();
                            C2N6.A07(heterogeneousMapA00, "metadata");
                            hashSetA0x = AbstractC93764aE.A0e("metadata", hashSetA0x, hashSetA0x);
                        }
                        String string5 = ecs.mResultSet.getString(i2, 11);
                        if (string5 != null && string5.length() != 0) {
                            string = ecs.mResultSet.getString(i2, 10);
                            C2N6.A07(string, "cta1Title");
                            lValueOf = Long.valueOf(ecs.mResultSet.getLong(i2, 9));
                            str = string5;
                        }
                        String string6 = ecs.mResultSet.getString(i2, 17);
                        if (string6 != null && string6.length() != 0) {
                            string2 = ecs.mResultSet.getString(i2, 16);
                            C2N6.A07(string2, "cta2Title");
                            lValueOf2 = Long.valueOf(ecs.mResultSet.getLong(i2, 15));
                            str2 = string6;
                        }
                        C174088Ay c174088Ay = new C174088Ay(drawableA00, null, viewOnClickListenerC42237Jzu, null, c29v, c29t, migColorScheme, heterogeneousMapA00, null, boolValueOf, null, null, null, numValueOf, null, lValueOf, lValueOf2, "", string, str, string2, str2, string3, hashSetA0x, i, false);
                        String string7 = ecs.mResultSet.getString(i2, 7);
                        C24750yX.A0C(string7);
                        String string8 = ecs.mResultSet.getString(i2, 26);
                        ecs.mResultSet.getString(i2, 27);
                        String string9 = ecs.mResultSet.getString(i2, 30);
                        if (i3 == 0) {
                            c143786nl = new C143786nl(null, null, c174088Ay, string8, null, string7, null);
                        } else if (i3 == 18) {
                            c143786nl = new C197149Qi(null, null, c174088Ay, null, null, string7, null);
                        } else if (i3 == 988) {
                            c143786nl = new C140646i2(null, null, c174088Ay, string8, null, string7, string9);
                        } else if (i3 == 995) {
                            c143786nl = new C143766nj(null, null, c174088Ay, string8, null, string7, null);
                        } else if (i3 == 14) {
                            c143786nl = new C140656i3(c174088Ay, string8, string7, true);
                        } else if (i3 == 15) {
                            c143786nl = new C143776nk(null, null, c174088Ay, string8, null, string7, null);
                        }
                        c173998Ak.A07.put(Integer.valueOf(i3), c143786nl);
                    }
                    C173998Ak c173998Ak2 = (C173998Ak) this.A01;
                    for (Object obj5 : c173998Ak2.A06.entrySet()) {
                        C24750yX.A0C(obj5);
                        Map.Entry entry = (Map.Entry) obj5;
                        Number number2 = (Number) entry.getKey();
                        if (((number2 == null || number2.intValue() != 14) && ((number = (Number) entry.getKey()) == null || number.intValue() != 988)) || ecs.mResultSet.getCount() != 0) {
                            function12 = (Function1) entry.getValue();
                            obj2 = c173998Ak2.A07.get(entry.getKey());
                        } else {
                            function12 = (Function1) entry.getValue();
                            obj2 = null;
                        }
                        function12.invoke(obj2);
                    }
                    return;
                }
                return;
            case 3:
                ECS ecs2 = (ECS) ((MailboxNullable) obj).value;
                if (ecs2 != null) {
                    final BmopComposerLifeCycleImplementation bmopComposerLifeCycleImplementation = (BmopComposerLifeCycleImplementation) this.A01;
                    final C180208df c180208df = (C180208df) this.A00;
                    if (ecs2.mResultSet.getCount() > 0) {
                        final boolean z = ecs2.mResultSet.getBoolean(0, 5);
                        ((C1CI) bmopComposerLifeCycleImplementation.A02.A00.get()).A06(new Runnable() { // from class: X.96z
                            public static final String __redex_internal_original_name = "BmopComposerLifeCycleImplementation$assembleCallBack$1$1$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                String strA0r;
                                ThreadKey threadKey;
                                BmopComposerLifeCycleImplementation bmopComposerLifeCycleImplementation2 = bmopComposerLifeCycleImplementation;
                                C48c c48cA0A = C273418w.A0A(bmopComposerLifeCycleImplementation2.A03);
                                C28051Cd c28051Cd = bmopComposerLifeCycleImplementation2.A04;
                                ThreadSummary threadSummary2 = c180208df.A02;
                                if (threadSummary2 == null || (threadKey = threadSummary2.A0i) == null || (strA0r = AbstractC165617oR.A0r(threadKey.A05)) == null) {
                                    strA0r = XplatRemoteAsset.UNKNOWN;
                                }
                                C18N.A1I(c48cA0A, C18O.A0K(c28051Cd, strA0r), z);
                                LithoView lithoView = bmopComposerLifeCycleImplementation2.A00;
                                if (lithoView != null) {
                                    lithoView.requestLayout();
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            case 4:
                c22g = ((C177708Wo) this.A01).A02;
                mutableLiveData = (MutableLiveData) this.A00;
                C24750yX.A0K(obj, C18M.A00(1));
                c22g.A00(mutableLiveData, obj);
                return;
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            default:
                ((C177708Wo) this.A01).A02.A00((MutableLiveData) this.A00, Boolean.valueOf(AnonymousClass001.A1O(((C5RU) obj).A00)));
                return;
            case 7:
            case 12:
            case 13:
                c22g = ((C177708Wo) this.A01).A02;
                mutableLiveData = (MutableLiveData) this.A00;
                c22g.A00(mutableLiveData, obj);
                return;
            case 14:
                Mailbox mailbox = (Mailbox) obj;
                if (mailbox.getNotificationCenter() != null) {
                    C181128ff c181128ff = (C181128ff) this.A01;
                    c181128ff.A00 = new C72093Sw(this.A00, c181128ff, 1);
                    mailbox.getAccountSession().getSessionedNotificationCenter().addObserver(c181128ff.A00, "MessengerCutoverInvalidSendToOpenNotification", 1, null);
                    return;
                }
                return;
            case 15:
                ECS ecs3 = (ECS) ((MailboxNullable) obj).value;
                if (ecs3 == null || C18N.A04(ecs3) == 0 || (strValueOf = String.valueOf(ecs3.mResultSet.getLong(0, 0))) == null) {
                    return;
                }
                MontageXmaCtaHandler montageXmaCtaHandler = (MontageXmaCtaHandler) this.A01;
                Context context = (Context) this.A00;
                C24750yX.A0F(context);
                Intent intentA1B = MontageViewerActivity.A1B(context, EnumC143056mU.A0R, C24750yX.A07(strValueOf));
                C24750yX.A0C(intentA1B);
                montageXmaCtaHandler.A04.A06().A0B(context, intentA1B);
                return;
            case 16:
                C183488kJ c183488kJ = (C183488kJ) obj;
                C112335Oa c112335Oa = c183488kJ.A05;
                if (c112335Oa.mResultSet.getCount() == 0) {
                    function1 = (Function1) this.A00;
                    threadSummary = null;
                } else {
                    C5SN c5snA00 = C5SN.A00(c183488kJ.A00, null, c183488kJ.A01, c183488kJ.A02, null, c112335Oa, null, null);
                    function1 = (Function1) this.A00;
                    threadSummary = ((C45G) ((C5Q4) this.A01).A08.A00.get()).A08(c5snA00, null).A00;
                }
                function1.invoke(threadSummary);
                return;
            case 17:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C5Q4 c5q4 = (C5Q4) this.A01;
                ECS ecs4 = mailboxNullable != null ? (ECS) mailboxNullable.value : null;
                FbUserSession fbUserSession = c5q4.A00;
                boolean zA1X = C18N.A1X(C1CO.A03(), 72343209363384022L);
                String str3 = ((FbUserSessionImpl) fbUserSession).A02;
                if (zA1X && ecs4 != null) {
                    int iA04 = C18N.A04(ecs4);
                    for (int i4 = 0; i4 < iA04; i4++) {
                        C9HM c9hm = new C9HM(str3, ecs4.mResultSet.getLong(i4, 0));
                        C189428w8 c189428w8 = C189428w8.A00;
                        if (!c189428w8.A02(c9hm)) {
                            Boolean nullableBoolean = ecs4.mResultSet.getNullableBoolean(i4, 223);
                            Boolean boolA0K = AnonymousClass001.A0K();
                            boolean zAreEqual = C24750yX.areEqual(nullableBoolean, boolA0K);
                            Long nullableLong = ecs4.mResultSet.getNullableLong(i4, 185);
                            String string10 = ecs4.mResultSet.getString(i4, 213);
                            int integer = ecs4.mResultSet.getInteger(i4, 11);
                            C51763P0z c51763P0zA00 = AbstractC53009Pxm.A00(ecs4.mResultSet.getNullableInteger(i4, 33), nullableLong, ecs4.mResultSet.getNullableLong(i4, 222), ecs4.mResultSet.getNullableLong(i4, 218), ecs4.mResultSet.getNullableLong(i4, 220), string10, ecs4.mResultSet.getString(i4, 214), ecs4.mResultSet.getString(i4, 215), ecs4.mResultSet.getString(i4, 217), ecs4.mResultSet.getString(i4, 219), ecs4.mResultSet.getString(i4, 221), ecs4.mResultSet.getString(i4, 224), integer, zAreEqual, C24750yX.areEqual(ecs4.mResultSet.getNullableBoolean(i4, 216), boolA0K));
                            if (c51763P0zA00 != null) {
                                c189428w8.A01(c9hm, c51763P0zA00);
                            }
                        }
                    }
                }
                ((AbstractC62992t9) this.A00).set(mailboxNullable != null ? mailboxNullable.value : null);
                return;
            case 18:
                C5SA c5sa = (C5SA) this.A01;
                Object obj6 = this.A00;
                if (obj == null) {
                    C24750yX.A0F(obj);
                }
                Map map = c5sa.A0I;
                synchronized (map) {
                    map.put(obj6, obj);
                }
                return;
            case 19:
                MRR mrr = (MRR) obj;
                String str4 = mrr.A00;
                if (!mrr.A01 || str4 == null) {
                    return;
                }
                ((AnonymousClass824) this.A01).A04.put(((GalleryMediaItem) this.A00).A06, str4);
                return;
            case 20:
                Mailbox mailbox2 = (Mailbox) obj;
                String str5 = (String) C113045Rr.A00.A00(2);
                NotificationScope notificationScopeA00 = mailbox2.getSessionedNotificationCenterCallbackManager().A00(new C187408rj(this, 5), str5);
                ((MailboxFutureImpl) this.A01).setNotification(str5, notificationScopeA00);
                MailboxThreadThemeJNI.dispatchVOO(2, mailbox2, notificationScopeA00);
                return;
            case 21:
                String str6 = ((AbstractC187088rA) ((InterfaceC164647mX) this.A00)).A0A;
                if (str6 != null) {
                    iHashCode = str6.hashCode();
                    interfaceC36410HRk = ((C148426vz) this.A01).A05;
                    if (interfaceC36410HRk == null) {
                        AbstractC113835Vp.A00(interfaceC36410HRk, "SEND_MESSAGE_API_END", iHashCode);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                String str7 = ((AbstractC187088rA) ((InterfaceC164647mX) this.A00)).A0A;
                if (str7 == null) {
                    return;
                }
                iHashCode = str7.hashCode();
                interfaceC36410HRk = ((C148526w9) this.A01).A0J;
                if (interfaceC36410HRk == null) {
                }
                break;
            case 23:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                if (mailboxNullable2 == null || (obj3 = mailboxNullable2.value) == null) {
                    return;
                }
                C8A6 c8a6 = (C8A6) this.A01;
                ((DAO) C273418w.A0D(c8a6.A01)).A05(c8a6.A02, obj3.toString(), C18O.A1W(((OnAdminTextVisibleEvent) this.A00).A00.AX7(), C6FS.A1D));
                return;
        }
    }
}
