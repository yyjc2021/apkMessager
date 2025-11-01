package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.SessionedNotificationCenter;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.2sz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62912sz implements MailboxCallback {

    /* renamed from: $t */
    public final int f211$t;
    public final Object A00;
    public final Object A01;

    public C62912sz(C2AT c2at, SettableFuture settableFuture, int i) {
        this.f211$t = i;
        if (9 - i != 0) {
            this.A01 = c2at;
            this.A00 = settableFuture;
        } else {
            this.A00 = c2at;
            this.A01 = settableFuture;
        }
    }

    public static void A00(Object obj, Object obj2) {
        ECS ecs;
        long j;
        long j2;
        C62912sz c62912sz = (C62912sz) obj;
        MailboxNullable mailboxNullable = (MailboxNullable) obj2;
        if (mailboxNullable == null || (ecs = (ECS) mailboxNullable.value) == null) {
            C18960nH.A0F("MsysThreadListAdapter", "loadThreadRangesInfoV2 get unexpected null");
            return;
        }
        if (C18N.A04(ecs) > 0) {
            j = ecs.mResultSet.getLong(0, 5);
            j2 = ecs.mResultSet.getLong(0, 7);
        } else {
            j = 0;
            j2 = Long.MAX_VALUE;
        }
        Number number = (Number) c62912sz.A00;
        if (number.intValue() == 0) {
            ((C1O5) c62912sz.A01).A00 = Long.valueOf(j2);
        }
        C1O5 c1o5 = (C1O5) c62912sz.A01;
        ((AbstractC63092tJ) C273418w.A0D(c1o5.A0H)).A0I("thread_ranges_query");
        C2S9 c2s9 = (C2S9) C273418w.A0D(c1o5.A09);
        Long lValueOf = Long.valueOf(j);
        Long lValueOf2 = Long.valueOf(j2);
        C72033So c72033So = new MailboxCallback() { // from class: X.3So
            @Override // com.facebook.msys.mca.MailboxCallback
            public /* bridge */ /* synthetic */ void onCompletion(Object obj3) {
                Boolean bool = (Boolean) obj3;
                if (bool == null || !bool.booleanValue()) {
                    C18960nH.A0F("MsysThreadListAdapter", "threadsRangesQuery failed");
                }
            }
        };
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c2s9.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c72033So);
        if (interfaceExecutorC879147rARm.CtE(new NsQ(c2s9, mailboxFutureImplA06, number, lValueOf, Long.MIN_VALUE, lValueOf2, 0, 0))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0149  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C32781af c32781af;
        SettableFuture settableFuture;
        C51742Qx c51742Qx;
        AbstractC62992t9 abstractC62992t9;
        ArrayList arrayList;
        int i;
        MailboxNullable mailboxNullable;
        Object objValueOf;
        ImmutableList immutableListM410of;
        Executor executor;
        Runnable runnable;
        MessengerWebViewParams messengerWebViewParams;
        Uri uriA04;
        EnumC77883jb enumC77883jb;
        AbstractC38141kx abstractC38141kxA0G;
        boolean z;
        boolean z2;
        boolean z3;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullable2;
        C187168rJ c187168rJ;
        String str;
        String str2;
        switch (this.f211$t) {
            case 0:
                mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable == null || mailboxNullable.value == null) {
                    ((AbstractC62992t9) this.A01).set(null);
                }
                abstractC62992t9 = (AbstractC62992t9) this.A01;
                abstractC62992t9.set(objValueOf);
                return;
            case 1:
                ((AbstractC62992t9) this.A01).set(obj);
                return;
            case 2:
                MailboxNullable mailboxNullable3 = (MailboxNullable) obj;
                Object obj2 = mailboxNullable3.value;
                if (obj2 != null) {
                    C18960nH.A0O("AdvancedCryptoTransport", "Login type is %s", obj2);
                    String strA00 = AbstractC51732Qw.A00(C0RG.A0Y);
                    Object obj3 = mailboxNullable3.value;
                    if (strA00.equals(obj3)) {
                        c32781af = (C32781af) this.A00;
                        settableFuture = (SettableFuture) this.A01;
                        c51742Qx = C51742Qx.A06;
                    } else {
                        if (AbstractC51732Qw.A00(C0RG.A0j).equals(obj3)) {
                            C32781af c32781af2 = (C32781af) this.A00;
                            SettableFuture settableFuture2 = (SettableFuture) this.A01;
                            C32781af c32781af3 = C32781af.$redex_init_class;
                            c32781af2.A02 = new C72093Sw(c32781af2, settableFuture2, 0);
                            SessionedNotificationCenter sessionedNotificationCenter = c32781af2.A07.getSessionedNotificationCenter();
                            C4BH c4bh = c32781af2.A02;
                            Preconditions.checkNotNull(c4bh);
                            sessionedNotificationCenter.addObserver(c4bh, "MCAMailboxAdvancedCryptoTransportDidRegistrationNotification", 1, null);
                            return;
                        }
                        if (AbstractC51732Qw.A00(C0RG.A00).equals(obj3)) {
                            c32781af = (C32781af) this.A00;
                            settableFuture = (SettableFuture) this.A01;
                            c51742Qx = C51742Qx.A05;
                        } else if (AbstractC51732Qw.A00(C0RG.A0u).equals(obj3)) {
                            c32781af = (C32781af) this.A00;
                            settableFuture = (SettableFuture) this.A01;
                            c51742Qx = C51742Qx.A04;
                        } else if (AbstractC51732Qw.A00(C0RG.A0C).equals(obj3)) {
                            c32781af = (C32781af) this.A00;
                            settableFuture = (SettableFuture) this.A01;
                            c51742Qx = C51742Qx.A03;
                        } else if (AbstractC51732Qw.A00(C0RG.A0N).equals(obj3)) {
                            c32781af = (C32781af) this.A00;
                            settableFuture = (SettableFuture) this.A01;
                            c51742Qx = C51742Qx.A0A;
                        }
                    }
                    C32781af.A03(c32781af, c51742Qx, settableFuture);
                    return;
                }
                C18960nH.A0F("AdvancedCryptoTransport", "Login type is not returned");
                c32781af = (C32781af) this.A00;
                settableFuture = (SettableFuture) this.A01;
                c51742Qx = C51742Qx.A02;
                C32781af.A03(c32781af, c51742Qx, settableFuture);
                return;
            case 3:
                C18960nH.A0F("AdvancedCryptoTransport", "Login cancelled");
                C32781af c32781af4 = (C32781af) this.A00;
                C32781af c32781af5 = C32781af.$redex_init_class;
                c32781af4.A0A = false;
                ((AbstractC62992t9) this.A01).cancel(false);
                return;
            case 4:
                mailboxNullable = (MailboxNullable) obj;
                abstractC62992t9 = (AbstractC62992t9) this.A01;
                objValueOf = mailboxNullable == null ? null : mailboxNullable.value;
                abstractC62992t9.set(objValueOf);
                return;
            case 5:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullable2 = new MailboxNullable(null);
                c187168rJ = new C187168rJ(this, 8);
                str = "MCAMailboxFXCAL";
                str2 = "FetchLinkedAccounts";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullable2, 0, 0, str, str2, c187168rJ);
                return;
            case 6:
                MailboxNullable mailboxNullable4 = (MailboxNullable) obj;
                C51482Pr c51482Pr = (C51482Pr) this.A00;
                Map map = c51482Pr.A05;
                Object obj4 = this.A01;
                Object obj5 = mailboxNullable4.value;
                if (obj5 == null || ((ECS) obj5).mResultSet.getCount() == 0) {
                    immutableListM410of = ImmutableList.m410of();
                } else {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    for (int i2 = 0; i2 < ((ECS) mailboxNullable4.value).mResultSet.getCount(); i2++) {
                        Boolean nullableBoolean = ((ECS) mailboxNullable4.value).mResultSet.getNullableBoolean(i2, 7);
                        String string = null;
                        if (nullableBoolean == null || !nullableBoolean.booleanValue()) {
                            messengerWebViewParams = null;
                        } else {
                            Integer nullableInteger = ((ECS) mailboxNullable4.value).mResultSet.getNullableInteger(i2, 8);
                            float f = 1.0f;
                            if (nullableInteger != null) {
                                int iIntValue = nullableInteger.intValue();
                                if (iIntValue == 1) {
                                    f = 0.6f;
                                } else if (iIntValue == 2) {
                                    f = 0.8f;
                                }
                            }
                            messengerWebViewParams = new MessengerWebViewParams(null, null, f, false, false, false, false, false, false, false);
                        }
                        String string2 = ((ECS) mailboxNullable4.value).mResultSet.getString(i2, 2);
                        C24750yX.A0G(string2, 0);
                        String strA0Y = AbstractC18140lj.A0Y(string2, "menu_", "");
                        Locale locale = Locale.US;
                        C24750yX.A0D(locale);
                        String upperCase = strA0Y.toUpperCase(locale);
                        C24750yX.A0C(upperCase);
                        C3jX c3jXA00 = AbstractC77843jV.A00(upperCase);
                        if (c3jXA00 == null && "menu_web_url".equals(string2)) {
                            c3jXA00 = C3jX.A0H;
                        }
                        try {
                            String string3 = ((ECS) mailboxNullable4.value).mResultSet.getString(i2, 6);
                            String strA0J = null;
                            if (string3 != null && (abstractC38141kxA0G = C37991kY.A00().A0F(string3).A0G("postback")) != null) {
                                strA0J = C0FA.A0J(abstractC38141kxA0G.A0G("cta_id"), null);
                            }
                            string = strA0J;
                        } catch (IOException e) {
                            C18960nH.A0H("PlatformMenuDataProvider", "invalid json format of platform token", e);
                        }
                        if (c3jXA00 != C3jX.A0H) {
                            if (c3jXA00 != null) {
                            }
                        } else if (((ECS) mailboxNullable4.value).mResultSet.getString(i2, 4) != null) {
                            c3jXA00 = C3jX.A0D;
                        }
                        C77873ja c77873ja = new C77873ja();
                        if (string == null) {
                            string = Integer.toString(((ECS) mailboxNullable4.value).mResultSet.getInteger(i2, 1));
                        }
                        c77873ja.A0E = string;
                        c77873ja.A0I = ((ECS) mailboxNullable4.value).mResultSet.getString(i2, 3);
                        c77873ja.A01(((ECS) mailboxNullable4.value).mResultSet.getString(i2, 4));
                        c77873ja.A00(((ECS) mailboxNullable4.value).mResultSet.getString(i2, 5));
                        c77873ja.A07 = c3jXA00;
                        String string4 = ((ECS) mailboxNullable4.value).mResultSet.getString(i2, 4);
                        if (string4 != null) {
                            try {
                                uriA04 = C0C4.A04(string4);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                            if (uriA04 == null) {
                                enumC77883jb = EnumC77883jb.A03;
                                c77873ja.A06 = enumC77883jb;
                                c77873ja.A0G = Long.toString(((ECS) mailboxNullable4.value).mResultSet.getLong(i2, 0));
                                c77873ja.A0A = messengerWebViewParams;
                                builder.add((Object) new CallToAction(c77873ja));
                            } else {
                                if (!"instantgames".equals(uriA04.getAuthority())) {
                                    List<String> pathSegments = uriA04.getPathSegments();
                                    if (pathSegments.isEmpty() || !"fantasy_games".equals(pathSegments.get(0))) {
                                    }
                                    c77873ja.A06 = enumC77883jb;
                                    c77873ja.A0G = Long.toString(((ECS) mailboxNullable4.value).mResultSet.getLong(i2, 0));
                                    c77873ja.A0A = messengerWebViewParams;
                                    builder.add((Object) new CallToAction(c77873ja));
                                }
                                enumC77883jb = EnumC77883jb.A02;
                                c77873ja.A06 = enumC77883jb;
                                c77873ja.A0G = Long.toString(((ECS) mailboxNullable4.value).mResultSet.getLong(i2, 0));
                                c77873ja.A0A = messengerWebViewParams;
                                builder.add((Object) new CallToAction(c77873ja));
                            }
                        }
                    }
                    immutableListM410of = builder.build();
                }
                map.put(obj4, immutableListM410of);
                if (c51482Pr.A00 != null) {
                    executor = (Executor) c51482Pr.A01.get();
                    runnable = new Runnable() { // from class: X.8B5
                        public static final String __redex_internal_original_name = "PlatformMenuDataProvider$2$1";

                        @Override // java.lang.Runnable
                        public void run() {
                            C137166bk c137166bk = ((C51482Pr) this.A00.A00).A00;
                            if (c137166bk != null) {
                                c137166bk.A00();
                            }
                        }
                    };
                    executor.execute(runnable);
                    return;
                }
                return;
            case 7:
                MailboxNullable mailboxNullable5 = (MailboxNullable) obj;
                Object obj6 = mailboxNullable5.value;
                if (obj6 != null) {
                    if (((ECS) obj6).mResultSet.getCount() == 0) {
                        C51482Pr c51482Pr2 = (C51482Pr) this.A00;
                        Map map2 = c51482Pr2.A06;
                        Number number = (Number) this.A01;
                        map2.put(number, C76953hj.A02);
                        MailboxFeature mailboxFeature = (MailboxFeature) c51482Pr2.A02.get();
                        long jLongValue = number.longValue();
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                        if (interfaceExecutorC879147rARm.CtE(new AF0(0, jLongValue, mailboxFeature, mailboxFutureImplA04))) {
                            return;
                        }
                        mailboxFutureImplA04.cancel(false);
                        return;
                    }
                    boolean z4 = ((ECS) mailboxNullable5.value).mResultSet.getBoolean(0, 0);
                    boolean z5 = ((ECS) mailboxNullable5.value).mResultSet.getBoolean(0, 1);
                    C76953hj c76953hj = new C76953hj();
                    c76953hj.A00 = z4;
                    c76953hj.A01 = z5;
                    C51482Pr c51482Pr3 = (C51482Pr) this.A00;
                    c51482Pr3.A06.put(this.A01, c76953hj);
                    if (c51482Pr3.A00 != null) {
                        executor = (Executor) c51482Pr3.A01.get();
                        runnable = new Runnable() { // from class: X.8B6
                            public static final String __redex_internal_original_name = "PlatformMenuDataProvider$3$1";

                            @Override // java.lang.Runnable
                            public void run() {
                                C137166bk c137166bk = ((C51482Pr) this.A00.A00).A00;
                                if (c137166bk != null) {
                                    c137166bk.A00();
                                }
                            }
                        };
                        executor.execute(runnable);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                A00(this, obj);
                return;
            case 9:
                C2AT c2at = (C2AT) this.A00;
                ((InterfaceC17960lN) c2at.A09.A00.get()).now();
                ECS ecs = (ECS) ((MailboxNullable) obj).value;
                if (ecs != null) {
                    int count = ecs.mResultSet.getCount();
                    for (int i3 = 0; i3 < count; i3++) {
                        c2at.A0N.put(Long.valueOf(ecs.mResultSet.getLong(i3, 0)), new C03R(ecs.mResultSet.getNullableLong(i3, 1), ecs.mResultSet.getNullableLong(i3, 2)));
                    }
                }
                abstractC62992t9 = (AbstractC62992t9) this.A01;
                z = true;
                objValueOf = Boolean.valueOf(z);
                abstractC62992t9.set(objValueOf);
                return;
            case 10:
                ECS ecs2 = (ECS) ((MailboxNullable) obj).value;
                if (ecs2 != null) {
                    C2AT c2at2 = (C2AT) this.A01;
                    abstractC62992t9 = (AbstractC62992t9) this.A00;
                    int count2 = ecs2.mResultSet.getCount();
                    for (int i4 = 0; i4 < count2; i4++) {
                        Map map3 = c2at2.A0L;
                        Long lValueOf = Long.valueOf(ecs2.mResultSet.getLong(i4, 1));
                        Integer nullableInteger2 = ecs2.mResultSet.getNullableInteger(i4, 0);
                        Integer numValueOf = Integer.valueOf(ecs2.mResultSet.getInteger(i4, 2));
                        if (nullableInteger2 != null) {
                            z2 = true;
                            if (nullableInteger2.intValue() != 1 || numValueOf == null || numValueOf.intValue() != 0) {
                                z2 = false;
                            }
                        }
                        map3.put(lValueOf, Boolean.valueOf(z2));
                    }
                    z = true;
                    objValueOf = Boolean.valueOf(z);
                    abstractC62992t9.set(objValueOf);
                    return;
                }
                return;
            case 11:
                ECS ecs3 = (ECS) ((MailboxNullable) obj).value;
                if (ecs3 == null) {
                    return;
                }
                C2AT c2at3 = (C2AT) this.A01;
                abstractC62992t9 = (AbstractC62992t9) this.A00;
                int count3 = ecs3.mResultSet.getCount();
                int i5 = 0;
                while (true) {
                    z = true;
                    if (i5 >= count3) {
                        objValueOf = Boolean.valueOf(z);
                        abstractC62992t9.set(objValueOf);
                        return;
                    }
                    Integer numValueOf2 = Integer.valueOf(ecs3.mResultSet.getInteger(i5, 0));
                    Integer numValueOf3 = Integer.valueOf(ecs3.mResultSet.getInteger(i5, 2));
                    if (numValueOf2 != null) {
                        z3 = numValueOf2.intValue() == 1 && numValueOf3 != null && numValueOf3.intValue() == 0;
                    }
                    if (ecs3.mResultSet.getInteger(i5, 3) != 1) {
                        z = false;
                    }
                    c2at3.A0K.put(Long.valueOf(ecs3.mResultSet.getLong(i5, 1)), new C672132o(ecs3.mResultSet.getString(i5, 4), z3, z));
                    i5++;
                }
            case 12:
                C02M.A05("MessengerMsysSlimMailbox.onCompletion", 1001028098);
                MessengerPerUserMsysMailbox messengerPerUserMsysMailbox = (MessengerPerUserMsysMailbox) this.A00;
                synchronized (messengerPerUserMsysMailbox) {
                    List list = messengerPerUserMsysMailbox.A0B;
                    arrayList = new ArrayList(list);
                    list.clear();
                }
                C18960nH.A0O("com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox", "%d callsite(s) from runWithSlimMailboxSerialized() are going to be called", Integer.valueOf(arrayList.size()));
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    ((MailboxCallback) arrayList.get(i6)).onCompletion(obj);
                }
                C1WL c1wl = (C1WL) messengerPerUserMsysMailbox.A02.get();
                FbUserSession fbUserSession = messengerPerUserMsysMailbox.A00;
                ((AbstractC63092tJ) c1wl.A00.A00.get()).A0I("slim_mailbox_complete");
                ((AbstractC63092tJ) c1wl.A04.A00.get()).A0I("slim_mailbox_complete");
                ((AbstractC63092tJ) c1wl.A07.A00.get()).A0I("slim_mailbox_complete");
                C31431Ss c31431Ss = (C31431Ss) messengerPerUserMsysMailbox.A03.get();
                synchronized (c31431Ss) {
                    C24750yX.A0G(fbUserSession, 0);
                    C31501Sz c31501Sz = (C31501Sz) c31431Ss.A04.A00.get();
                    if (c31501Sz.A04) {
                        C31501Sz.A00(c31501Sz).markerPoint(729356554, "slimsys_end");
                    }
                    C1T0 c1t0 = (C1T0) c31431Ss.A05.A00.get();
                    C1T0.A01(c1t0, new C2r6(c1t0, 31));
                    C1WD c1wd = (C1WD) c31431Ss.A0B.A00.get();
                    AbstractC22375Akb.A01(c1wd, new C22396Akw(c1wd, 4));
                }
                if (((C30341Nf) messengerPerUserMsysMailbox.A07.get()).A0F(fbUserSession)) {
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A01);
                    if (mobileConfigUnsafeContext.Ac4(36313287064951770L)) {
                        final C1WZ c1wzA00 = ((C1WT) C272118f.A01(68028)).A00(fbUserSession);
                        AbstractC31881Wz.A00 = mobileConfigUnsafeContext.Ac4(36323887042679623L) ? new C77463ik() : new C4Hp() { // from class: X.1Wy
                            @Override // p000X.C4Hp
                            public C54832cQ AOC(String str3) throws Throwable {
                                List listA01 = c1wzA00.A01(str3);
                                ArrayList arrayList2 = new ArrayList(listA01.size());
                                Iterator it = listA01.iterator();
                                while (it.hasNext()) {
                                    arrayList2.add(((InetAddress) it.next()).getHostAddress());
                                }
                                return new C54832cQ(arrayList2, 1);
                            }
                        };
                    }
                    if (mobileConfigUnsafeContext.Ac4(36313287064886233L)) {
                        ((Executor) C272118f.A01(16414)).execute(new Runnable() { // from class: X.3Wu
                            public static final String __redex_internal_original_name = "MessengerPerUserMsysMailbox$1$2";

                            @Override // java.lang.Runnable
                            public void run() throws UnknownHostException {
                                C272118f.A01(147875);
                                try {
                                    InetAddress.getAllByName("chat-e2ee-mini.facebook.com");
                                    InetAddress.getAllByName("chat-e2ee.facebook.com");
                                } catch (UnknownHostException e2) {
                                    C18960nH.A0Q("ActDnsWarmup", e2, "Failed to resolve DNS");
                                }
                            }
                        });
                        if (mobileConfigUnsafeContext.Ac4(36313287064427479L)) {
                            ((Executor) C272118f.A01(16413)).execute(new Runnable() { // from class: X.1X0
                                public static final String __redex_internal_original_name = "MessengerPerUserMsysMailbox$1$3";

                                @Override // java.lang.Runnable
                                public void run() {
                                    ((C1X1) ((MessengerPerUserMsysMailbox) this.A00.A00).A08.get()).A00();
                                }
                            });
                        }
                    } else if (mobileConfigUnsafeContext.Ac4(36313287064427479L)) {
                    }
                    C02M.A00(i);
                    return;
                }
                if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A01)).Ac4(36313819641552748L)) {
                    ((Executor) C272118f.A01(16414)).execute(new Runnable() { // from class: X.2h0
                        public static final String __redex_internal_original_name = "MessengerPerUserMsysMailbox$1$4";

                        @Override // java.lang.Runnable
                        public void run() {
                            ((C57072h1) ((MessengerPerUserMsysMailbox) this.A00.A00).A01.get()).A00();
                        }
                    });
                }
                i = -1609744603;
                C02M.A00(i);
                return;
            case 13:
                MailboxCallback mailboxCallback = (MailboxCallback) this.A01;
                C02M.A05(AbstractC10760Rg.A0k("MessengerMsysMailbox.onCompletion:<cls>", mailboxCallback.getClass().getName(), "</cls>"), 2119191481);
                if (obj == null) {
                    C1RM.A00(obj);
                    throw C0RU.createAndThrow();
                }
                mailboxCallback.onCompletion(obj);
                i = 1051742551;
                C02M.A00(i);
                return;
            case 14:
                ((Mailbox) obj).addStoredProcedureChangedListener((InterfaceC76223ei) this.A01);
                return;
            case 15:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullable2 = new MailboxNullable(null);
                c187168rJ = new C187168rJ(this, 10);
                str = "MCAMailboxRTC";
                str2 = "AllRtcThreadOngoingCalls";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullable2, 0, 0, str, str2, c187168rJ);
                return;
            case 16:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullable2 = new MailboxNullable(null);
                c187168rJ = new C187168rJ(this, 14);
                str = "MCAMailboxSyncStates";
                str2 = "SyncStateSnapshot";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullable2, 0, 0, str, str2, c187168rJ);
                return;
            case 17:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullable2 = new MailboxNullable(null);
                c187168rJ = new C187168rJ(this, 19);
                str = "MCAMailboxUserPrefsBool";
                str2 = "UserPrefsBool";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullable2, 0, 0, str, str2, c187168rJ);
                return;
            default:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullable2 = new MailboxNullable(null);
                c187168rJ = new C187168rJ(this, 23);
                str = "MCAMailboxUserPrefsString";
                str2 = "UserPrefsString";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullable2, 0, 0, str, str2, c187168rJ);
                return;
        }
    }

    public C62912sz(Object obj, Object obj2, int i) {
        this.f211$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }
}
