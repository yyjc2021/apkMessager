package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.screenshare.gen.ScreenShareModel;
import com.facebook.rsys.state.gen.State;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.gallery.event.SelectionChangedGalleryEvent;
import com.facebook.xapp.messaging.composer.replacement.event.CtaClickEvent;
import com.facebook.xapp.messaging.composer.send.event.MessageSentEvent;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8qK */
/* loaded from: classes5.dex */
public final class C186618qK extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f444$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186618qK(Object obj, int i) {
        super(1);
        this.f444$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, C186618qK c186618qK) {
        String str;
        C24750yX.A0G(obj, 0);
        C125005uV c125005uV = (C125005uV) c186618qK.A00;
        C2QP c2qp = c125005uV.A06;
        FbUserSession fbUserSession = c125005uV.A00;
        C78453ki c78453ki = c125005uV.A03;
        Integer num = (c78453ki.A00 <= 0 || !C18N.A1X(C31991Xn.A01(c125005uV.A05), 72340009621065614L)) ? C0RG.A03 : C0RG.A04;
        Integer numValueOf = Integer.valueOf(c78453ki.AxD().A02);
        User userA04 = c78453ki.A04();
        C2QP.A05(fbUserSession, null, null, null, null, null, null, c2qp, num, numValueOf, (userA04 == null || (str = userA04.A17) == null) ? null : C18O.A0c(str), false, true, false, false);
        return C0Es.A00;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:482:0x03a2 A[Catch: all -> 0x0480, TryCatch #19 {all -> 0x0480, blocks: (B:480:0x0398, B:482:0x03a2, B:483:0x03aa), top: B:734:0x0398, outer: #23 }] */
    /* JADX WARN: Removed duplicated region for block: B:488:0x03ed A[Catch: all -> 0x047a, TryCatch #11 {all -> 0x047a, blocks: (B:486:0x03de, B:488:0x03ed, B:489:0x03f5), top: B:719:0x03de }] */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0427 A[Catch: all -> 0x0474, TryCatch #7 {all -> 0x0474, blocks: (B:491:0x0418, B:493:0x0427, B:494:0x042f), top: B:711:0x0418 }] */
    /* JADX WARN: Removed duplicated region for block: B:499:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0565 A[Catch: all -> 0x05d2, TryCatch #31 {all -> 0x05d2, blocks: (B:539:0x0556, B:541:0x0565, B:542:0x056d), top: B:754:0x0556 }] */
    /* JADX WARN: Removed duplicated region for block: B:546:0x059f A[Catch: all -> 0x05cc, TryCatch #26 {all -> 0x05cc, blocks: (B:544:0x0590, B:546:0x059f, B:547:0x05a7), top: B:745:0x0590 }] */
    /* JADX WARN: Removed duplicated region for block: B:550:0x05c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A01(Object obj, C186618qK c186618qK, int i) throws Throwable {
        C189608wU c189608wU;
        int i2;
        C8US c189358w1;
        C06A c06a;
        C06A c06a2;
        C175648Ht c175648Ht;
        C22446Alm c22446Alm;
        int i3;
        C06A c06a3;
        C06A c06a4;
        C8JI c8ji;
        C22446Alm c22446Alm2;
        C201089gN c201089gNA00;
        Object arrayList;
        Object arrayList2;
        C06A c06a5;
        Object arrayList3;
        Object arrayList4;
        Object arrayList5;
        Object obj2;
        C60S c60s;
        C60U c60uA00;
        C49412Fr c49412Fr;
        C1290065y c1290065y;
        C0K0 c0k0;
        C49412Fr c49412Fr2;
        Object[] objArr;
        int i4;
        C183458kG c183458kG;
        switch (i) {
            case 18:
                c189608wU = (C189608wU) obj;
                C24750yX.A0G(c189608wU, 0);
                C02M.A05("SubscriptionInitializerV3.selectModel", 635235223);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectModel", 1189647659);
                    try {
                        c189608wU.A04.put(C8r5.class, null);
                        C02M.A00(1269011929);
                        C02M.A00(1414323071);
                        C98A c98a = new C072509z() { // from class: X.98A
                            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                            public Object get(Object obj3) {
                                return Boolean.valueOf(((CallModel) obj3).inviteRequestedVideo);
                            }
                        };
                        C02M.A05("SubscriptionInitializerV3.selectProperty", -1210693368);
                        try {
                            C02M.A05("SubscriptionInitializerV3.selectProperty", -1741175012);
                            try {
                                C06A c06a6 = c189608wU.A03;
                                Object arrayList6 = c06a6.get(CallModel.class);
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                    c06a6.put(CallModel.class, arrayList6);
                                }
                                C07260Aa.A04(c98a, 1);
                                ((List) arrayList6).add(c98a);
                                C06A c06a7 = c189608wU.A05;
                                C07260Aa.A04(c98a, 1);
                                c06a7.put(c98a, null);
                                C02M.A00(-818574399);
                                C02M.A00(-641639615);
                                Object obj3 = c186618qK.A00;
                                C1917691t c1917691t = new C1917691t(obj3, 1);
                                C02M.A05("SubscriptionInitializerV3.selectAction", -232035726);
                                try {
                                    c189608wU.A02.put(C8J2.class, c1917691t);
                                    C02M.A00(-1129391523);
                                    c189358w1 = new C189358w1(obj3, 6);
                                    if (c189608wU.A00 != null) {
                                        throw AbstractC165607oQ.A10();
                                    }
                                    c189608wU.A00 = c189358w1;
                                    return C0Es.A00;
                                } catch (Throwable th) {
                                    th = th;
                                    i2 = 17111140;
                                    C02M.A00(i2);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                C02M.A00(-2048381183);
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            i2 = 2035970619;
                        }
                    } catch (Throwable th4) {
                        C02M.A00(-1567905573);
                        throw th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    i2 = -1760801190;
                }
            case 19:
                c189608wU = (C189608wU) obj;
                C24750yX.A0G(c189608wU, 0);
                C91R c91r = C91R.A00;
                C02M.A05("SubscriptionInitializerV3.selectProperty", 961726951);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectProperty", -711934321);
                } catch (Throwable th6) {
                    th = th6;
                    i2 = -1339365863;
                }
                try {
                    C06A c06a8 = c189608wU.A03;
                    Object arrayList7 = c06a8.get(C8r5.class);
                    if (arrayList7 == null) {
                        arrayList7 = new ArrayList();
                        c06a8.put(C8r5.class, arrayList7);
                    }
                    C07260Aa.A04(c91r, 1);
                    ((List) arrayList7).add(c91r);
                    C06A c06a9 = c189608wU.A05;
                    C07260Aa.A04(c91r, 1);
                    c06a9.put(c91r, null);
                    C02M.A00(-392577945);
                    C02M.A00(-1858040008);
                    C02M.A05("SubscriptionInitializerV3.selectModel", -427084269);
                    try {
                        C02M.A05("SubscriptionInitializerV3.selectModel", 2053074162);
                    } catch (Throwable th7) {
                        th = th7;
                        i2 = -298960698;
                    }
                    try {
                        c189608wU.A04.put(C190338xn.class, null);
                        C02M.A00(-265674410);
                        C02M.A00(1810557316);
                        C91T c91t = C91T.A00;
                        C02M.A05("SubscriptionInitializerV3.selectProperty", 1112184975);
                        try {
                            C02M.A05("SubscriptionInitializerV3.selectProperty", -1609397259);
                            try {
                                Object arrayList8 = c06a8.get(C9v0.class);
                                if (arrayList8 == null) {
                                    arrayList8 = new ArrayList();
                                    c06a8.put(C9v0.class, arrayList8);
                                }
                                C07260Aa.A04(c91t, 1);
                                ((List) arrayList8).add(c91t);
                                C07260Aa.A04(c91t, 1);
                                c06a9.put(c91t, null);
                                C02M.A00(1574908608);
                                C02M.A00(1650919160);
                                c189358w1 = new C189358w1(c186618qK.A00, 7);
                                if (c189608wU.A00 != null) {
                                    throw AbstractC165607oQ.A10();
                                }
                                c189608wU.A00 = c189358w1;
                                return C0Es.A00;
                            } catch (Throwable th8) {
                                C02M.A00(-725740499);
                                throw th8;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            i2 = -514478429;
                            C02M.A00(i2);
                            throw th;
                        }
                    } catch (Throwable th10) {
                        C02M.A00(-2003990072);
                        throw th10;
                    }
                } catch (Throwable th11) {
                    C02M.A00(32850978);
                    throw th11;
                }
            case 20:
                C189608wU c189608wU2 = (C189608wU) obj;
                C24750yX.A0G(c189608wU2, 0);
                C175628Hr c175628Hr = C175628Hr.A00;
                Object obj4 = c186618qK.A00;
                HT6 ht6 = new HT6(obj4, 19);
                C02M.A05("SubscriptionInitializerV3.selectProperty", 169052488);
                try {
                    C190548yB c190548yB = new C190548yB(ht6, 2);
                    c06a = c189608wU2.A03;
                    Object arrayList9 = c06a.get(C9v0.class);
                    if (arrayList9 == null) {
                        arrayList9 = new ArrayList();
                        c06a.put(C9v0.class, arrayList9);
                    }
                    C07260Aa.A04(c175628Hr, 1);
                    ((List) arrayList9).add(c175628Hr);
                    c06a2 = c189608wU2.A05;
                    C07260Aa.A04(c175628Hr, 1);
                    c06a2.put(c175628Hr, c190548yB);
                    C02M.A00(578353244);
                    C175638Hs c175638Hs = C175638Hs.A00;
                    HT6 ht62 = new HT6(obj4, 20);
                    C02M.A05("SubscriptionInitializerV3.selectProperty", -797143964);
                    try {
                        C190548yB c190548yB2 = new C190548yB(ht62, 3);
                        Object arrayList10 = c06a.get(CallModel.class);
                        if (arrayList10 == null) {
                            arrayList10 = new ArrayList();
                            c06a.put(CallModel.class, arrayList10);
                        }
                        C07260Aa.A04(c175638Hs, 1);
                        ((List) arrayList10).add(c175638Hs);
                        C07260Aa.A04(c175638Hs, 1);
                        c06a2.put(c175638Hs, c190548yB2);
                        C02M.A00(986156846);
                        c175648Ht = C175648Ht.A00;
                        c22446Alm = new C22446Alm(obj4, 9);
                        C02M.A05("SubscriptionInitializerV3.selectProperty", -208492991);
                    } catch (Throwable th12) {
                        th = th12;
                        i2 = -2031559658;
                    }
                } catch (Throwable th13) {
                    th = th13;
                    i2 = -2033684170;
                }
                try {
                    C187748sS c187748sS = new C187748sS(c22446Alm, 7);
                    Object objA0w = c06a.get(CallModel.class);
                    if (objA0w == null) {
                        objA0w = AbstractC165617oR.A0w(CallModel.class, c06a);
                    }
                    C07260Aa.A04(c175648Ht, 1);
                    ((List) objA0w).add(c175648Ht);
                    C07260Aa.A04(c175648Ht, 1);
                    c06a2.put(c175648Ht, c187748sS);
                    i3 = -1041676970;
                    C02M.A00(i3);
                    return C0Es.A00;
                } catch (Throwable th14) {
                    th = th14;
                    i2 = -280811343;
                    C02M.A00(i2);
                    throw th;
                }
            case 21:
                C189608wU c189608wU3 = (C189608wU) obj;
                C24750yX.A0G(c189608wU3, 0);
                C8JH c8jh = new C072509z() { // from class: X.8JH
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj5) {
                        return ((CallModel) obj5).remoteParticipants;
                    }
                };
                Object obj5 = c186618qK.A00;
                C22446Alm c22446Alm3 = new C22446Alm(obj5, 11);
                C02M.A05("SubscriptionInitializerV3.selectProperty", -2023792402);
                try {
                    C187748sS c187748sS2 = new C187748sS(c22446Alm3, 10);
                    c06a3 = c189608wU3.A03;
                    Object arrayList11 = c06a3.get(CallModel.class);
                    if (arrayList11 == null) {
                        arrayList11 = new ArrayList();
                        c06a3.put(CallModel.class, arrayList11);
                    }
                    C07260Aa.A04(c8jh, 1);
                    ((List) arrayList11).add(c8jh);
                    c06a4 = c189608wU3.A05;
                    C07260Aa.A04(c8jh, 1);
                    c06a4.put(c8jh, c187748sS2);
                    C02M.A00(-69756410);
                    c8ji = new C072509z() { // from class: X.8JI
                        @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                        public Object get(Object obj6) {
                            return ((CallModel) obj6).selfParticipant;
                        }
                    };
                    c22446Alm2 = new C22446Alm(obj5, 12);
                    C02M.A05("SubscriptionInitializerV3.selectProperty", -1193035856);
                } catch (Throwable th15) {
                    th = th15;
                    i2 = 1096604633;
                }
                try {
                    C187748sS c187748sS3 = new C187748sS(c22446Alm2, 11);
                    Object objA0w2 = c06a3.get(CallModel.class);
                    if (objA0w2 == null) {
                        objA0w2 = AbstractC165617oR.A0w(CallModel.class, c06a3);
                    }
                    C07260Aa.A04(c8ji, 1);
                    ((List) objA0w2).add(c8ji);
                    C07260Aa.A04(c8ji, 1);
                    c06a4.put(c8ji, c187748sS3);
                    i3 = 1721061158;
                    C02M.A00(i3);
                    return C0Es.A00;
                } catch (Throwable th16) {
                    th = th16;
                    i2 = -1194299857;
                    C02M.A00(i2);
                    throw th;
                }
            case 22:
                c189608wU = (C189608wU) obj;
                C24750yX.A0G(c189608wU, 0);
                C8JF c8jf = new C072509z() { // from class: X.8JF
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj6) {
                        return Boolean.valueOf(((C189438w9) obj6).A00());
                    }
                };
                C02M.A05("SubscriptionInitializerV3.selectProperty", -1795124653);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectProperty", -1697665233);
                    try {
                        C06A c06a10 = c189608wU.A03;
                        Object arrayList12 = c06a10.get(C189438w9.class);
                        if (arrayList12 == null) {
                            arrayList12 = new ArrayList();
                            c06a10.put(C189438w9.class, arrayList12);
                        }
                        C07260Aa.A04(c8jf, 1);
                        ((List) arrayList12).add(c8jf);
                        C06A c06a11 = c189608wU.A05;
                        C07260Aa.A04(c8jf, 1);
                        c06a11.put(c8jf, null);
                        C02M.A00(1592175892);
                        C02M.A00(-1020311725);
                        c189358w1 = new C191128zA(((C8GP) c186618qK.A00).A0E, 1);
                        if (c189608wU.A00 != null) {
                            throw AbstractC165607oQ.A10();
                        }
                        c189608wU.A00 = c189358w1;
                        return C0Es.A00;
                    } catch (Throwable th17) {
                        C02M.A00(-852598571);
                        throw th17;
                    }
                } catch (Throwable th18) {
                    th = th18;
                    i2 = 1493848216;
                    C02M.A00(i2);
                    throw th;
                }
            case 23:
                C80023nd c80023nd = (C80023nd) obj;
                C24750yX.A0G(c80023nd, 0);
                boolean zA00 = C8JG.A00(c80023nd).A00();
                C8GP c8gp = (C8GP) c186618qK.A00;
                C201089gN c201089gN = c8gp.A01;
                if (zA00) {
                    if (c201089gN == null) {
                        c201089gNA00 = C8GP.A00(c8gp, "CameraStateListener_screen_share_pause_camera");
                        c8gp.A01 = c201089gNA00;
                    }
                } else if (c201089gN != null) {
                    c201089gN.A00(null, "CameraStateListener_screen_share_continue_camera", false);
                    c201089gNA00 = null;
                    c8gp.A01 = c201089gNA00;
                }
                return C0Es.A00;
            case 24:
                c189608wU = (C189608wU) obj;
                C24750yX.A0G(c189608wU, 0);
                C189718wf c189718wf = new C072509z() { // from class: X.8wf
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj6) {
                        return ((State) obj6).localCallId;
                    }
                };
                C02M.A05("SubscriptionInitializerV3.selectProperty", 196676529);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectProperty", 1997216164);
                    try {
                        C06A c06a12 = c189608wU.A03;
                        Object arrayList13 = c06a12.get(State.class);
                        if (arrayList13 == null) {
                            arrayList13 = new ArrayList();
                            c06a12.put(State.class, arrayList13);
                        }
                        C07260Aa.A04(c189718wf, 1);
                        ((List) arrayList13).add(c189718wf);
                        C06A c06a13 = c189608wU.A05;
                        C07260Aa.A04(c189718wf, 1);
                        c06a13.put(c189718wf, null);
                        C02M.A00(-1940101318);
                        C02M.A00(827579297);
                        C176138Kc c176138Kc = (C176138Kc) c186618qK.A00;
                        if (((MobileConfigUnsafeContext) c176138Kc.A0U).Ac4(36326176259791846L)) {
                            AX5 ax5 = AX5.A00;
                            HT6 ht63 = new HT6(c176138Kc, 21);
                            C02M.A05("SubscriptionInitializerV3.selectProperty", 1869153126);
                            try {
                                AbstractC165637oT.A1Q(AbstractC165637oT.A0u(C8r5.class, c06a12), ax5, new C190548yB(ht63, 4), c06a13);
                                C02M.A00(-1905124426);
                                AnonymousClass920 anonymousClass920 = new C072509z() { // from class: X.920
                                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                                    public Object get(Object obj6) {
                                        return Boolean.valueOf(((C189438w9) obj6).A00());
                                    }
                                };
                                C22446Alm c22446Alm4 = new C22446Alm(c176138Kc, 13);
                                C02M.A05("SubscriptionInitializerV3.selectProperty", 1602499845);
                                try {
                                    C187748sS c187748sS4 = new C187748sS(c22446Alm4, 12);
                                    arrayList = c06a12.get(C189438w9.class);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                        c06a12.put(C189438w9.class, arrayList);
                                    }
                                    C07260Aa.A04(anonymousClass920, 1);
                                    ((List) arrayList).add(anonymousClass920);
                                    C07260Aa.A04(anonymousClass920, 1);
                                    c06a13.put(anonymousClass920, c187748sS4);
                                    C02M.A00(-776674175);
                                    S0V s0v = S0V.A00;
                                    C22446Alm c22446Alm5 = new C22446Alm(c176138Kc, 14);
                                    C02M.A05("SubscriptionInitializerV3.selectProperty", 972971074);
                                } catch (Throwable th19) {
                                    th = th19;
                                    i2 = 1060245130;
                                }
                                try {
                                    C187748sS c187748sS5 = new C187748sS(c22446Alm5, 13);
                                    arrayList2 = c06a12.get(ScreenShareModel.class);
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList();
                                        c06a12.put(ScreenShareModel.class, arrayList2);
                                    }
                                    C07260Aa.A04(s0v, 1);
                                    ((List) arrayList2).add(s0v);
                                    C07260Aa.A04(s0v, 1);
                                    c06a13.put(s0v, c187748sS5);
                                    C02M.A00(201461758);
                                    c189358w1 = new C191128zA(c176138Kc.A0Y, 2);
                                    if (c189608wU.A00 != null) {
                                        throw AbstractC165607oQ.A10();
                                    }
                                    c189608wU.A00 = c189358w1;
                                } catch (Throwable th20) {
                                    th = th20;
                                    i2 = -2116611446;
                                    C02M.A00(i2);
                                    throw th;
                                }
                            } catch (Throwable th21) {
                                th = th21;
                                i2 = -173926339;
                                C02M.A00(i2);
                                throw th;
                            }
                        } else {
                            AnonymousClass920 anonymousClass9202 = new C072509z() { // from class: X.920
                                @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                                public Object get(Object obj6) {
                                    return Boolean.valueOf(((C189438w9) obj6).A00());
                                }
                            };
                            C22446Alm c22446Alm42 = new C22446Alm(c176138Kc, 13);
                            C02M.A05("SubscriptionInitializerV3.selectProperty", 1602499845);
                            C187748sS c187748sS42 = new C187748sS(c22446Alm42, 12);
                            arrayList = c06a12.get(C189438w9.class);
                            if (arrayList == null) {
                            }
                            C07260Aa.A04(anonymousClass9202, 1);
                            ((List) arrayList).add(anonymousClass9202);
                            C07260Aa.A04(anonymousClass9202, 1);
                            c06a13.put(anonymousClass9202, c187748sS42);
                            C02M.A00(-776674175);
                            S0V s0v2 = S0V.A00;
                            C22446Alm c22446Alm52 = new C22446Alm(c176138Kc, 14);
                            C02M.A05("SubscriptionInitializerV3.selectProperty", 972971074);
                            C187748sS c187748sS52 = new C187748sS(c22446Alm52, 13);
                            arrayList2 = c06a12.get(ScreenShareModel.class);
                            if (arrayList2 == null) {
                            }
                            C07260Aa.A04(s0v2, 1);
                            ((List) arrayList2).add(s0v2);
                            C07260Aa.A04(s0v2, 1);
                            c06a13.put(s0v2, c187748sS52);
                            C02M.A00(201461758);
                            c189358w1 = new C191128zA(c176138Kc.A0Y, 2);
                            if (c189608wU.A00 != null) {
                            }
                            c189608wU.A00 = c189358w1;
                        }
                        return C0Es.A00;
                    } catch (Throwable th22) {
                        C02M.A00(-956744027);
                        throw th22;
                    }
                } catch (Throwable th23) {
                    th = th23;
                    i2 = -1467258531;
                }
            case 25:
                AbstractC191338zW abstractC191338zW = (AbstractC191338zW) c186618qK.A00;
                abstractC191338zW.A00.A00.invoke(new C186238pf(!(((C189768wk) Optional.fromNullable(((C8r3) abstractC191338zW).A01).orNull()) != null ? r0.A0A : false), 0));
                return C0Es.A00;
            case 26:
                c189608wU = (C189608wU) obj;
                C24750yX.A0G(c189608wU, 0);
                C02M.A05("SubscriptionInitializerV3.selectModel", 1577414875);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectModel", 333951569);
                    try {
                        C06A c06a14 = c189608wU.A04;
                        c06a14.put(C189518wI.class, null);
                        C02M.A00(1477038892);
                        C02M.A00(1582350120);
                        C176128Kb c176128Kb = (C176128Kb) c186618qK.A00;
                        if (((Ff3) c176128Kb.A0C.A00.get()).A00()) {
                            HT6 ht64 = new HT6(c176128Kb, 22);
                            C02M.A05("SubscriptionInitializerV3.selectModel", -695308213);
                            try {
                                c06a14.put(C189528wK.class, new C190548yB(ht64, 5));
                                C02M.A00(-171666680);
                                AX6 ax6 = AX6.A00;
                                C02M.A05("SubscriptionInitializerV3.selectProperty", 272974059);
                                try {
                                    C02M.A05("SubscriptionInitializerV3.selectProperty", -765418167);
                                    try {
                                        c06a5 = c189608wU.A03;
                                        arrayList3 = c06a5.get(C9v0.class);
                                        if (arrayList3 == null) {
                                            arrayList3 = new ArrayList();
                                            c06a5.put(C9v0.class, arrayList3);
                                        }
                                        C07260Aa.A04(ax6, 1);
                                        ((List) arrayList3).add(ax6);
                                        C06A c06a15 = c189608wU.A05;
                                        C07260Aa.A04(ax6, 1);
                                        c06a15.put(ax6, null);
                                        C02M.A00(-196453970);
                                        C02M.A00(1593200999);
                                        AbstractC29061Hl.A06(c176128Kb.A07, 66857);
                                        C22568Ann c22568Ann = new C072509z() { // from class: X.Ann
                                            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                                            public Object get(Object obj6) {
                                                return Boolean.valueOf(((C189508wH) obj6).A02);
                                            }
                                        };
                                        C22446Alm c22446Alm6 = new C22446Alm(c176128Kb, 16);
                                        C02M.A05("SubscriptionInitializerV3.selectProperty", 1450284451);
                                        try {
                                            C187748sS c187748sS6 = new C187748sS(c22446Alm6, 14);
                                            arrayList4 = c06a5.get(C189508wH.class);
                                            if (arrayList4 == null) {
                                                arrayList4 = new ArrayList();
                                                c06a5.put(C189508wH.class, arrayList4);
                                            }
                                            C07260Aa.A04(c22568Ann, 1);
                                            ((List) arrayList4).add(c22568Ann);
                                            C07260Aa.A04(c22568Ann, 1);
                                            c06a15.put(c22568Ann, c187748sS6);
                                            C02M.A00(-1276233675);
                                            C56342S1q c56342S1q = C56342S1q.A00;
                                            C22446Alm c22446Alm7 = new C22446Alm(c176128Kb, 17);
                                            C02M.A05("SubscriptionInitializerV3.selectProperty", 195173453);
                                            try {
                                                C187748sS c187748sS7 = new C187748sS(c22446Alm7, 15);
                                                arrayList5 = c06a5.get(ScreenShareModel.class);
                                                if (arrayList5 == null) {
                                                    arrayList5 = new ArrayList();
                                                    c06a5.put(ScreenShareModel.class, arrayList5);
                                                }
                                                C07260Aa.A04(c56342S1q, 1);
                                                ((List) arrayList5).add(c56342S1q);
                                                C07260Aa.A04(c56342S1q, 1);
                                                c06a15.put(c56342S1q, c187748sS7);
                                                C02M.A00(-1496335978);
                                                C1917691t c1917691t2 = new C1917691t(c176128Kb, 4);
                                                C02M.A05("SubscriptionInitializerV3.selectAction", 2074298547);
                                            } catch (Throwable th24) {
                                                th = th24;
                                                i2 = 711181332;
                                            }
                                        } catch (Throwable th25) {
                                            th = th25;
                                            i2 = 1321184435;
                                        }
                                    } catch (Throwable th26) {
                                        C02M.A00(-936684424);
                                        throw th26;
                                    }
                                } catch (Throwable th27) {
                                    th = th27;
                                    i2 = -1267656490;
                                }
                            } catch (Throwable th28) {
                                th = th28;
                                i2 = -507400323;
                                C02M.A00(i2);
                                throw th;
                            }
                            try {
                                c189608wU.A02.put(C194869Hb.class, c1917691t2);
                                C02M.A00(2065270027);
                                c189358w1 = new C189358w1(c176128Kb, 8);
                                if (c189608wU.A00 != null) {
                                    throw AbstractC165607oQ.A10();
                                }
                                c189608wU.A00 = c189358w1;
                            } catch (Throwable th29) {
                                th = th29;
                                i2 = 1095793674;
                                C02M.A00(i2);
                                throw th;
                            }
                        } else {
                            AX6 ax62 = AX6.A00;
                            C02M.A05("SubscriptionInitializerV3.selectProperty", 272974059);
                            C02M.A05("SubscriptionInitializerV3.selectProperty", -765418167);
                            c06a5 = c189608wU.A03;
                            arrayList3 = c06a5.get(C9v0.class);
                            if (arrayList3 == null) {
                            }
                            C07260Aa.A04(ax62, 1);
                            ((List) arrayList3).add(ax62);
                            C06A c06a152 = c189608wU.A05;
                            C07260Aa.A04(ax62, 1);
                            c06a152.put(ax62, null);
                            C02M.A00(-196453970);
                            C02M.A00(1593200999);
                            AbstractC29061Hl.A06(c176128Kb.A07, 66857);
                            C22568Ann c22568Ann2 = new C072509z() { // from class: X.Ann
                                @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                                public Object get(Object obj6) {
                                    return Boolean.valueOf(((C189508wH) obj6).A02);
                                }
                            };
                            C22446Alm c22446Alm62 = new C22446Alm(c176128Kb, 16);
                            C02M.A05("SubscriptionInitializerV3.selectProperty", 1450284451);
                            C187748sS c187748sS62 = new C187748sS(c22446Alm62, 14);
                            arrayList4 = c06a5.get(C189508wH.class);
                            if (arrayList4 == null) {
                            }
                            C07260Aa.A04(c22568Ann2, 1);
                            ((List) arrayList4).add(c22568Ann2);
                            C07260Aa.A04(c22568Ann2, 1);
                            c06a152.put(c22568Ann2, c187748sS62);
                            C02M.A00(-1276233675);
                            C56342S1q c56342S1q2 = C56342S1q.A00;
                            C22446Alm c22446Alm72 = new C22446Alm(c176128Kb, 17);
                            C02M.A05("SubscriptionInitializerV3.selectProperty", 195173453);
                            C187748sS c187748sS72 = new C187748sS(c22446Alm72, 15);
                            arrayList5 = c06a5.get(ScreenShareModel.class);
                            if (arrayList5 == null) {
                            }
                            C07260Aa.A04(c56342S1q2, 1);
                            ((List) arrayList5).add(c56342S1q2);
                            C07260Aa.A04(c56342S1q2, 1);
                            c06a152.put(c56342S1q2, c187748sS72);
                            C02M.A00(-1496335978);
                            C1917691t c1917691t22 = new C1917691t(c176128Kb, 4);
                            C02M.A05("SubscriptionInitializerV3.selectAction", 2074298547);
                            c189608wU.A02.put(C194869Hb.class, c1917691t22);
                            C02M.A00(2065270027);
                            c189358w1 = new C189358w1(c176128Kb, 8);
                            if (c189608wU.A00 != null) {
                            }
                            c189608wU.A00 = c189358w1;
                        }
                        return C0Es.A00;
                    } catch (Throwable th30) {
                        C02M.A00(62602554);
                        throw th30;
                    }
                } catch (Throwable th31) {
                    th = th31;
                    i2 = 1665567025;
                }
            case 27:
                HZS hzs = (HZS) obj;
                if (hzs != null) {
                    C8Kq c8Kq = (C8Kq) c186618qK.A00;
                    if (!c8Kq.A00) {
                        int[] iArrA01 = C91U.A01(hzs);
                        c8Kq.A01 = iArrA01;
                        c8Kq.A0a(new C91S(iArrA01));
                        c8Kq.A00 = true;
                    }
                }
                return C0Es.A00;
            case 28:
                C189608wU c189608wU4 = (C189608wU) obj;
                C24750yX.A0G(c189608wU4, 0);
                C189848ww c189848ww = new C072509z() { // from class: X.8ww
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj6) {
                        return Boolean.valueOf(((C189508wH) obj6).A00);
                    }
                };
                C176118Ka c176118Ka = (C176118Ka) c186618qK.A00;
                C22446Alm c22446Alm8 = new C22446Alm(c176118Ka, 18);
                C02M.A05("SubscriptionInitializerV3.selectProperty", 991800733);
                try {
                    C187748sS c187748sS8 = new C187748sS(c22446Alm8, 16);
                    C06A c06a16 = c189608wU4.A03;
                    Object arrayList14 = c06a16.get(C189508wH.class);
                    if (arrayList14 == null) {
                        arrayList14 = new ArrayList();
                        c06a16.put(C189508wH.class, arrayList14);
                    }
                    C07260Aa.A04(c189848ww, 1);
                    ((List) arrayList14).add(c189848ww);
                    C06A c06a17 = c189608wU4.A05;
                    C07260Aa.A04(c189848ww, 1);
                    c06a17.put(c189848ww, c187748sS8);
                    C02M.A00(1451393182);
                    AnonymousClass986 anonymousClass986 = new C072509z() { // from class: X.986
                        @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                        public Object get(Object obj6) {
                            return Boolean.valueOf(((C189438w9) obj6).A00());
                        }
                    };
                    C22446Alm c22446Alm9 = new C22446Alm(c176118Ka, 19);
                    C02M.A05("SubscriptionInitializerV3.selectProperty", -682062885);
                    try {
                        C187748sS c187748sS9 = new C187748sS(c22446Alm9, 17);
                        Object arrayList15 = c06a16.get(C189438w9.class);
                        if (arrayList15 == null) {
                            arrayList15 = new ArrayList();
                            c06a16.put(C189438w9.class, arrayList15);
                        }
                        C07260Aa.A04(anonymousClass986, 1);
                        ((List) arrayList15).add(anonymousClass986);
                        C07260Aa.A04(anonymousClass986, 1);
                        c06a17.put(anonymousClass986, c187748sS9);
                        C02M.A00(-1922563850);
                        HT6 ht65 = new HT6(c176118Ka, 23);
                        C02M.A05("SubscriptionInitializerV3.selectModel", -383469326);
                        try {
                            c189608wU4.A04.put(AbstractC191478zr.class, new C190548yB(ht65, 6));
                            C02M.A00(1831281497);
                            if (((Ff3) c176118Ka.A0C.A00.get()).A00()) {
                                C189858wx c189858wx = new C072509z() { // from class: X.8wx
                                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                                    public Object get(Object obj6) {
                                        return ((C189528wK) obj6).A02;
                                    }
                                };
                                HT6 ht66 = new HT6(c176118Ka, 24);
                                C02M.A05("SubscriptionInitializerV3.selectProperty", 252258570);
                                try {
                                    C190548yB c190548yB3 = new C190548yB(ht66, 7);
                                    Object arrayList16 = c06a16.get(C189528wK.class);
                                    if (arrayList16 == null) {
                                        arrayList16 = new ArrayList();
                                        c06a16.put(C189528wK.class, arrayList16);
                                    }
                                    C07260Aa.A04(c189858wx, 1);
                                    ((List) arrayList16).add(c189858wx);
                                    C07260Aa.A04(c189858wx, 1);
                                    c06a17.put(c189858wx, c190548yB3);
                                    i3 = 309854247;
                                    C02M.A00(i3);
                                } catch (Throwable th32) {
                                    th = th32;
                                    i2 = 654369189;
                                    C02M.A00(i2);
                                    throw th;
                                }
                            }
                            return C0Es.A00;
                        } catch (Throwable th33) {
                            th = th33;
                            i2 = 1957454342;
                        }
                    } catch (Throwable th34) {
                        th = th34;
                        i2 = 1293177171;
                    }
                } catch (Throwable th35) {
                    th = th35;
                    i2 = -1812837619;
                }
            case 29:
                HZS hzs2 = (HZS) obj;
                C24750yX.A0G(hzs2, 0);
                C176118Ka c176118Ka2 = (C176118Ka) c186618qK.A00;
                c176118Ka2.A09 = C91U.A01(hzs2);
                C176118Ka.A03(c176118Ka2, ((C40561pr) c176118Ka2.A0J.A00.get()).A01());
                return C0Es.A00;
            case 30:
                C189608wU c189608wU5 = (C189608wU) obj;
                C24750yX.A0G(c189608wU5, 0);
                C8NX c8nx = new C072509z() { // from class: X.8NX
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj6) {
                        return Integer.valueOf(((State) obj6).callState);
                    }
                };
                C22446Alm c22446Alm10 = new C22446Alm(c186618qK.A00, 24);
                C02M.A05("SubscriptionInitializerV3.selectProperty", -1838555666);
                try {
                    C187748sS c187748sS10 = new C187748sS(c22446Alm10, 21);
                    C06A c06a18 = c189608wU5.A03;
                    Object arrayList17 = c06a18.get(State.class);
                    if (arrayList17 == null) {
                        arrayList17 = new ArrayList();
                        c06a18.put(State.class, arrayList17);
                    }
                    C07260Aa.A04(c8nx, 1);
                    ((List) arrayList17).add(c8nx);
                    C06A c06a19 = c189608wU5.A05;
                    C07260Aa.A04(c8nx, 1);
                    c06a19.put(c8nx, c187748sS10);
                    i3 = 662081164;
                    C02M.A00(i3);
                    return C0Es.A00;
                } catch (Throwable th36) {
                    th = th36;
                    i2 = -177966224;
                    C02M.A00(i2);
                    throw th;
                }
            case 31:
                C24750yX.A0G(obj, 0);
                C8SP c8sp = (C8SP) c186618qK.A00;
                synchronized (c8sp) {
                    C8SP c8sp2 = C8SP.$redex_init_class;
                    C200589f8 c200589f8 = (C200589f8) c8sp.A0A.get(obj);
                    if (c200589f8 == null || (obj2 = (C185488ns) c200589f8.A05.getValue()) == null) {
                        obj2 = (InterfaceC186928qq) c8sp.A0B.get(obj);
                    }
                }
                return obj2;
            case 32:
                C60U c60u = (C60U) obj;
                C135516Wx c135516Wx = (C135516Wx) c186618qK.A00;
                C24750yX.A0F(c60u);
                C24750yX.A0G(c60u, 0);
                C60O c60o = c135516Wx.A01;
                if (!c60u.A09) {
                    c60o.A0A = ((C5TE) c60o.A0P.A00.get()).A01(c60o.A0E, c60o.A0G, c60o.A02, c60u.A03, c60u.A05, c60u.A06);
                    c60o.A09();
                }
                ((C1CI) c60o.A0I.A00.get()).A06(new Runnable() { // from class: X.8ei
                    public static final String __redex_internal_original_name = "ThreadViewFragmentViewModel$observe$1$1";
                    public final /* synthetic */ C60U A01;

                    public RunnableC180698ei(C60U c60u2) {
                        c60u = c60u2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        observer.onChanged(c60u);
                    }
                });
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C60P c60p = (C60P) obj;
                c60s = (C60S) c186618qK.A00;
                if (c60s.A00) {
                    if (c60p == null) {
                        C24750yX.A0F(c60p);
                    }
                    c60uA00 = c60s.A05.A00(c60p, (C33901cz) c60s.A04.getValue());
                    c60s.setValue(c60uA00);
                }
                return C0Es.A00;
            case 34:
                C33901cz c33901cz = (C33901cz) obj;
                c60s = (C60S) c186618qK.A00;
                if (c60s.A01 && c60s.A02) {
                    C60P c60p2 = (C60P) c60s.A03.getValue();
                    if (c33901cz == null) {
                        C24750yX.A0F(c33901cz);
                    }
                    c60uA00 = c60s.A05.A00(c60p2, c33901cz);
                    c60s.setValue(c60uA00);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C1OX c1ox = (C1OX) obj;
                C24750yX.A0G(c1ox, 0);
                C6VT c6vt = (C6VT) c186618qK.A00;
                Context context = c6vt.A0H.getContext();
                c1ox.A00(new InterfaceC89224Eb(c6vt.A0G, c6vt.A0L) { // from class: X.6VV
                    public final InterfaceC141096ir A00;
                    public final InterfaceC164967n3 A01;
                    public final InterfaceC90464Kc A02;

                    public C6VV(InterfaceC141096ir interfaceC141096ir, InterfaceC164967n3 interfaceC164967n3) {
                        C24750yX.A0G(interfaceC164967n3, 2);
                        C24750yX.A0G(interfaceC141096ir, 3);
                        this.A01 = interfaceC164967n3;
                        this.A00 = interfaceC141096ir;
                        this.A02 = new C39621o7((Handler) AbstractC272018e.A05(16396));
                    }

                    @Override // p000X.InterfaceC89224Eb
                    public InterfaceC90464Kc AnB() {
                        return this.A02;
                    }
                }, new C22439Ald(c6vt, 13));
                FbUserSession fbUserSession = c6vt.A0E;
                c1ox.A00(new InterfaceC89224Eb(fbUserSession, context) { // from class: X.6VY
                    public final FbUserSession A00;
                    public final InterfaceC90464Kc A01;

                    public C6VY(FbUserSession fbUserSession2, Context context2) {
                        this.A00 = fbUserSession2;
                        this.A01 = new C39701oG(context2, EnumC39691oF.A02);
                    }

                    @Override // p000X.InterfaceC89224Eb
                    public InterfaceC90464Kc AnB() {
                        return this.A01;
                    }
                }, new C22439Ald(c6vt, 14));
                c1ox.A00(new InterfaceC89224Eb(fbUserSession2, context2) { // from class: X.6Vd
                    public final FbUserSession A00;
                    public final InterfaceC90464Kc A01;

                    public C135076Vd(FbUserSession fbUserSession2, Context context2) {
                        this.A00 = fbUserSession2;
                        this.A01 = new C39701oG(context2, EnumC39691oF.A05);
                    }

                    @Override // p000X.InterfaceC89224Eb
                    public InterfaceC90464Kc AnB() {
                        return this.A01;
                    }
                }, new C22439Ald(c6vt, 15));
                return C0Es.A00;
            case 36:
                C49412Fr c49412Fr3 = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr3, 0);
                c49412Fr3.A00(((AnonymousClass661) c186618qK.A00).A00, null, new C0R7() { // from class: X.665
                    @Override // p000X.C0R7, p000X.AbstractC24230xQ
                    public void A02(Object obj6, Object obj7) {
                        ((AnonymousClass666) obj6).A01((C1290065y) obj7);
                    }

                    @Override // p000X.C0R7, p000X.InterfaceC09470Kx
                    public Object get(Object obj6) {
                        return ((AnonymousClass666) obj6).A00;
                    }
                });
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c49412Fr = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr, 0);
                c1290065y = ((C140606hv) c186618qK.A00).A00;
                c0k0 = C140566hr.A00;
                c49412Fr.A01(c1290065y, null, c0k0);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c49412Fr2 = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr2, 0);
                C183458kG c183458kG2 = (C183458kG) c186618qK.A00;
                objArr = new Object[]{Integer.valueOf(c183458kG2.A00), c183458kG2.A01};
                i4 = 31;
                c183458kG = c183458kG2;
                c49412Fr2.A02(new C22446Alm(c183458kG, i4), objArr);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c49412Fr = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr, 0);
                c1290065y = ((C140616hw) c186618qK.A00).A00;
                c0k0 = C140576hs.A00;
                c49412Fr.A01(c1290065y, null, c0k0);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            default:
                if (obj == null) {
                    obj = c186618qK.A00;
                }
                return C1E6.A09(obj);
            case 45:
            case 46:
                return C0Es.A00;
            case 47:
                c49412Fr2 = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr2, 0);
                C127235z4 c127235z4 = (C127235z4) c186618qK.A00;
                CharSequence charSequence = c127235z4.A03;
                c49412Fr2.A01(charSequence, charSequence, C127265z7.A00);
                c49412Fr2.A02(new C22446Alm(c127235z4, 45), new Object[]{C0Es.A00});
                objArr = new Object[]{c127235z4.A02, c127235z4.A04};
                i4 = 46;
                c183458kG = c127235z4;
                c49412Fr2.A02(new C22446Alm(c183458kG, i4), objArr);
                return C0Es.A00;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:332:0x02d3 A[Catch: all -> 0x0341, TryCatch #0 {all -> 0x0341, blocks: (B:330:0x02cd, B:332:0x02d3, B:333:0x02d7), top: B:426:0x02cd, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:338:0x030e A[Catch: all -> 0x033c, TryCatch #12 {all -> 0x033c, blocks: (B:336:0x0300, B:338:0x030e, B:339:0x0316), top: B:448:0x0300 }] */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0539 A[PHI: r0
      0x0539: PHI (r0v20 android.content.Context) = (r0v201 android.content.Context), (r0v202 android.content.Context), (r0v203 android.content.Context) binds: [B:413:0x051b, B:403:0x04ed, B:391:0x04b7] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
        FbUserSession fbUserSession;
        ThreadKey threadKey;
        Context context;
        C2JS c2js;
        C2YD c2yd;
        Function0 function0;
        InterfaceC186928qq interfaceC186928qq;
        C8RR c8rr;
        String str;
        C189608wU c189608wU;
        int i;
        Object objA0w;
        Object arrayList;
        C189358w1 c189358w1;
        C06A c06a;
        C06A c06a2;
        C22573Ans c22573Ans;
        C22446Alm c22446Alm;
        int i2 = this.f444$t;
        switch (i2) {
            case 0:
                final C150716zn c150716zn = (C150716zn) obj;
                C140636i0 c140636i0 = (C140636i0) this.A00;
                ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                Context context2 = c140636i0.A02;
                context = context2;
                if (context2 != null) {
                    c150716zn.A00 = context2;
                    FbUserSession fbUserSession2 = c140636i0.A07;
                    fbUserSession = fbUserSession2;
                    if (fbUserSession2 != null) {
                        c150716zn.A01 = fbUserSession2;
                        ThreadKey threadKey2 = ((AbstractC22421AlL) c140636i0).A0a;
                        threadKey = threadKey2;
                        if (threadKey2 != null) {
                            c150716zn.A02 = threadKey2;
                            return new InterfaceC164527mK(c150716zn) { // from class: X.6zo
                                public HashSet A00;
                                public boolean A01;
                                public final Context A02;
                                public final FbUserSession A03;
                                public final ThreadKey A04;

                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    ThreadKey threadKey3 = c150716zn.A02;
                                    ThreadKey threadKey4 = threadKey3;
                                    if (threadKey3 != null) {
                                        this.A04 = threadKey3;
                                        Context context3 = c150716zn.A00;
                                        threadKey4 = context3;
                                        if (context3 != 0) {
                                            this.A02 = context3;
                                            FbUserSession fbUserSession3 = c150716zn.A01;
                                            threadKey4 = fbUserSession3;
                                            if (fbUserSession3 != 0) {
                                                this.A03 = fbUserSession3;
                                                this.A00 = null;
                                                return;
                                            }
                                        }
                                    }
                                    Preconditions.checkNotNull(threadKey4);
                                    throw C0RU.createAndThrow();
                                }

                                @Override // p000X.InterfaceC164527mK
                                public /* bridge */ /* synthetic */ Set Aqu() {
                                    HashSet hashSet = this.A00;
                                    if (hashSet != null) {
                                        return hashSet;
                                    }
                                    HashSet hashSet2 = new HashSet(Arrays.asList(MessageSentEvent.class));
                                    this.A00 = hashSet2;
                                    return hashSet2;
                                }

                                @Override // p000X.InterfaceC164527mK
                                public String BKa() {
                                    return "ActiveNowConversionComposerPlugin";
                                }

                                @Override // p000X.InterfaceC164527mK
                                public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                    if (composerEvent instanceof MessageSentEvent) {
                                        if (!this.A01) {
                                            this.A01 = true;
                                        }
                                        Context context3 = this.A02;
                                        FbUserSession fbUserSession3 = this.A03;
                                        ThreadKey threadKey3 = this.A04;
                                        C24750yX.A0G(context3, 1);
                                        C24750yX.A0G(fbUserSession3, 2);
                                        C24750yX.A0G(threadKey3, 3);
                                        ((C5Rw) AbstractC272018e.A07(context3, 99300)).A02(threadKey3).A03(new EEL(AbstractC29061Hl.A02(fbUserSession3, 67411), threadKey3));
                                    }
                                }

                                @Override // p000X.InterfaceC164527mK
                                public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                    if (z || this.A01) {
                                        return;
                                    }
                                    this.A01 = true;
                                }
                            };
                        }
                        Preconditions.checkNotNull(threadKey);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(fbUserSession);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(context);
                throw C0RU.createAndThrow();
            case 1:
                C150736zp c150736zp = (C150736zp) obj;
                C140636i0 c140636i02 = (C140636i0) this.A00;
                ImmutableSet immutableSet2 = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession3 = c140636i02.A07;
                context = fbUserSession3;
                if (fbUserSession3 != 0) {
                    c150736zp.A01 = fbUserSession3;
                    C0X0 c0x0 = c140636i02.A06;
                    fbUserSession = c0x0;
                    if (c0x0 != 0) {
                        c150736zp.A00 = c0x0;
                        C143036mS c143036mS = (C143036mS) c140636i02.A09.A00.get();
                        threadKey = c143036mS;
                        if (c143036mS != 0) {
                            c150736zp.A02 = c143036mS;
                            ThreadKey threadKey3 = ((AbstractC22421AlL) c140636i02).A0a;
                            if (threadKey3 != null) {
                                c150736zp.A03 = threadKey3;
                                return new C150746zq(c150736zp);
                            }
                            Preconditions.checkNotNull(threadKey3);
                        } else {
                            Preconditions.checkNotNull(threadKey);
                        }
                    } else {
                        Preconditions.checkNotNull(fbUserSession);
                    }
                } else {
                    Preconditions.checkNotNull(context);
                }
                throw C0RU.createAndThrow();
            case 2:
                final C150786zu c150786zu = (C150786zu) obj;
                C140636i0 c140636i03 = (C140636i0) this.A00;
                ImmutableSet immutableSet3 = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession4 = c140636i03.A07;
                if (fbUserSession4 != null) {
                    c150786zu.A00 = fbUserSession4;
                    return new InterfaceC164527mK(c150786zu) { // from class: X.6zv
                        public C0M4 A00;
                        public HashSet A01;
                        public boolean A02;
                        public final FbUserSession A03;

                        {
                            FbUserSession fbUserSession5 = c150786zu.A00;
                            if (fbUserSession5 == null) {
                                Preconditions.checkNotNull(fbUserSession5);
                                throw C0RU.createAndThrow();
                            }
                            this.A03 = fbUserSession5;
                            this.A01 = null;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public /* bridge */ /* synthetic */ Set Aqu() {
                            HashSet hashSet = this.A01;
                            if (hashSet != null) {
                                return hashSet;
                            }
                            HashSet hashSet2 = new HashSet(Arrays.asList(SelectionChangedGalleryEvent.class));
                            this.A01 = hashSet2;
                            return hashSet2;
                        }

                        @Override // p000X.InterfaceC164527mK
                        public String BKa() {
                            return "GalleryPreFetchPlugin";
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                            C2CD c2cdA00;
                            if (composerEvent instanceof SelectionChangedGalleryEvent) {
                                if (!this.A02) {
                                    this.A00 = new C271918d(c137236bs.A00, 101086);
                                    this.A02 = true;
                                }
                                SelectionChangedGalleryEvent selectionChangedGalleryEvent = (SelectionChangedGalleryEvent) composerEvent;
                                C41739Jmk c41739Jmk = (C41739Jmk) this.A00.get();
                                FbUserSession fbUserSession5 = this.A03;
                                C18Q.A0W(selectionChangedGalleryEvent, c41739Jmk, fbUserSession5);
                                GalleryMediaItem galleryMediaItem = selectionChangedGalleryEvent.A02;
                                String str2 = galleryMediaItem.A09;
                                C24750yX.A0C(str2);
                                if (C24750yX.A0W("video", 1, str2)) {
                                    ConcurrentHashMap concurrentHashMap = ((C200089dB) C1C7.A05(fbUserSession5, 69573)).A01;
                                    if (!galleryMediaItem.A0B) {
                                        String strA03 = C24750yX.A03(galleryMediaItem.A06);
                                        C24750yX.A0G(concurrentHashMap, 0);
                                        long size = concurrentHashMap.size();
                                        C1BN.A0A();
                                        if (size > C18N.A0B(C1CO.A08(), 36598885213213404L)) {
                                            concurrentHashMap.remove(strA03);
                                            return;
                                        }
                                        return;
                                    }
                                    if (concurrentHashMap != null) {
                                        Uri uri = galleryMediaItem.A06;
                                        if (concurrentHashMap.containsKey(uri.toString()) || (c2cdA00 = C2CD.A00(uri)) == null) {
                                            return;
                                        }
                                        C2F8 c2f8A02 = C2F8.A02(c2cdA00);
                                        c2f8A02.A0B = EnumC49242Fa.DISK_CACHE;
                                        C2CD c2cdA04 = c2f8A02.A04();
                                        C24750yX.A0F(c2cdA04);
                                        c41739Jmk.A02(c2cdA04, new C35886H5y(fbUserSession5, galleryMediaItem, concurrentHashMap));
                                    }
                                }
                            }
                        }

                        @Override // p000X.InterfaceC164527mK
                        public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                            if (z || this.A02) {
                                return;
                            }
                            this.A00 = new C271918d(c137236bs.A00, 101086);
                            this.A02 = true;
                        }
                    };
                }
                Preconditions.checkNotNull(fbUserSession4);
                throw C0RU.createAndThrow();
            case 3:
                final C150806zw c150806zw = (C150806zw) obj;
                C140636i0 c140636i04 = (C140636i0) this.A00;
                ImmutableSet immutableSet4 = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession5 = c140636i04.A07;
                context = fbUserSession5;
                if (fbUserSession5 != 0) {
                    c150806zw.A00 = fbUserSession5;
                    ThreadKey threadKey4 = ((AbstractC22421AlL) c140636i04).A0a;
                    if (threadKey4 != null) {
                        c150806zw.A01 = threadKey4;
                        return new InterfaceC164527mK(c150806zw) { // from class: X.6zx
                            public HashSet A00;
                            public boolean A01;
                            public final FbUserSession A02;
                            public final ThreadKey A03;

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                ThreadKey threadKey5 = c150806zw.A01;
                                ThreadKey threadKey6 = threadKey5;
                                if (threadKey5 != null) {
                                    this.A03 = threadKey5;
                                    FbUserSession fbUserSession6 = c150806zw.A00;
                                    threadKey6 = fbUserSession6;
                                    if (fbUserSession6 != 0) {
                                        this.A02 = fbUserSession6;
                                        this.A00 = null;
                                        return;
                                    }
                                }
                                Preconditions.checkNotNull(threadKey6);
                                throw C0RU.createAndThrow();
                            }

                            @Override // p000X.InterfaceC164527mK
                            public /* bridge */ /* synthetic */ Set Aqu() {
                                HashSet hashSet = this.A00;
                                if (hashSet != null) {
                                    return hashSet;
                                }
                                HashSet hashSet2 = new HashSet(Arrays.asList(CtaClickEvent.class));
                                this.A00 = hashSet2;
                                return hashSet2;
                            }

                            @Override // p000X.InterfaceC164527mK
                            public String BKa() {
                                return "GroupChatUpgradeComposerHandlerPlugin";
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                                if (composerEvent instanceof CtaClickEvent) {
                                    if (!this.A01) {
                                        this.A01 = true;
                                    }
                                    CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
                                    FbUserSession fbUserSession6 = this.A02;
                                    ThreadKey threadKey5 = this.A03;
                                    C24750yX.A0G(c137236bs, 0);
                                    C24750yX.A0G(ctaClickEvent, 1);
                                    C18O.A1L(fbUserSession6, 2, threadKey5);
                                    int iOrdinal = InterfaceC1519178w.A00(ctaClickEvent).ordinal();
                                    if (iOrdinal == 81) {
                                        Context context3 = c137236bs.A00;
                                        C22724AqU c22724AqU = (C22724AqU) AbstractC272018e.A05(83048);
                                        C52742Wq c52742Wq = (C52742Wq) C1C7.A02(null, fbUserSession6, 65699);
                                        C273418w c273418wA00 = C273318u.A00(83051);
                                        c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, null, null, C18O.A0g(threadKey5), null, "see_community_button", "group_chat_thread_view", "navigate_to_community", "messenger", null, null));
                                        c52742Wq.A00(null, threadKey5.A04).addResultCallback(new C22442Alh(5, context3, fbUserSession6, c273418wA00));
                                        return;
                                    }
                                    if (iOrdinal == 82) {
                                        Context context4 = c137236bs.A00;
                                        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context4, 66203);
                                        AbstractC272018e.A05(68401);
                                        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession6, 65699);
                                        C24750yX.A0I(context4, migColorScheme);
                                        C23061AwO c23061AwO = new C23061AwO(context4, migColorScheme);
                                        C273418w c273418wA002 = C273318u.A00(83048);
                                        c23061AwO.A0P(context4.getString(2132031819));
                                        c23061AwO.A0J(context4.getString(2132031817));
                                        c23061AwO.A0G(new GTW(0, c273418wA02, threadKey5, c273418wA002), context4.getString(2132031818));
                                        c23061AwO.A0E(new DialogInterface.OnClickListener() { // from class: X.7bH
                                            @Override // android.content.DialogInterface.OnClickListener
                                            public final void onClick(DialogInterface dialogInterface, int i3) {
                                                dialogInterface.dismiss();
                                            }
                                        }, context4.getString(2132031816));
                                        c23061AwO.A03();
                                    }
                                }
                            }

                            @Override // p000X.InterfaceC164527mK
                            public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
                                if (z || this.A01) {
                                    return;
                                }
                                this.A01 = true;
                            }
                        };
                    }
                    Preconditions.checkNotNull(threadKey4);
                }
                throw C0RU.createAndThrow();
            case 4:
                C206869ra c206869ra = (C206869ra) obj;
                C140636i0 c140636i05 = (C140636i0) this.A00;
                ImmutableSet immutableSet5 = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession6 = c140636i05.A07;
                Preconditions.checkNotNull(fbUserSession6);
                c206869ra.A00 = fbUserSession6;
                ThreadKey threadKey5 = ((AbstractC22421AlL) c140636i05).A0a;
                Preconditions.checkNotNull(threadKey5);
                c206869ra.A01 = threadKey5;
                return new AJo(c206869ra);
            case 5:
                C207389sp c207389sp = (C207389sp) obj;
                C140636i0 c140636i06 = (C140636i0) this.A00;
                ImmutableSet immutableSet6 = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession7 = c140636i06.A07;
                Preconditions.checkNotNull(fbUserSession7);
                c207389sp.A01 = fbUserSession7;
                C0X0 c0x02 = c140636i06.A06;
                Preconditions.checkNotNull(c0x02);
                c207389sp.A00 = c0x02;
                ThreadKey threadKey6 = ((AbstractC22421AlL) c140636i06).A0a;
                Preconditions.checkNotNull(threadKey6);
                c207389sp.A02 = threadKey6;
                return new AJq(c207389sp);
            case 6:
                C207369sn c207369sn = (C207369sn) obj;
                C140636i0 c140636i07 = (C140636i0) this.A00;
                ImmutableSet immutableSet7 = AbstractC22421AlL.A1Z;
                Context context3 = c140636i07.A0T.A0C;
                Preconditions.checkNotNull(context3);
                c207369sn.A00 = context3;
                FbUserSession fbUserSession8 = c140636i07.A07;
                Preconditions.checkNotNull(fbUserSession8);
                c207369sn.A01 = fbUserSession8;
                ThreadKey threadKey7 = ((AbstractC22421AlL) c140636i07).A0a;
                Preconditions.checkNotNull(threadKey7);
                c207369sn.A02 = threadKey7;
                return new AJp(c207369sn);
            case 7:
                EnumC177648We enumC177648We = (EnumC177648We) obj;
                C24750yX.A0G(enumC177648We, 0);
                C145706r8 c145706r8 = (C145706r8) this.A00;
                ((C9WV) AbstractC29061Hl.A06(c145706r8.A05, 67740)).A00(enumC177648We, c145706r8.A08);
                return C0Es.A00;
            case 8:
                C191098z7 c191098z7 = (C191098z7) obj;
                InterfaceC21958AdH interfaceC21958AdH = (InterfaceC21958AdH) this.A00;
                C2JT c2jt = null;
                if (c191098z7 != null) {
                    c2js = c191098z7.A00;
                    c2jt = c191098z7.A01;
                } else {
                    c2js = null;
                }
                interfaceC21958AdH.CQK(c2js, c2jt);
                return C0Es.A00;
            case 9:
                C200109dD c200109dD = (C200109dD) obj;
                C24750yX.A0G(c200109dD, 0);
                C186848qi.A05(c200109dD, this.A00);
                return C0Es.A00;
            case 10:
                c2yd = (C2YD) obj;
                C24750yX.A0G(c2yd, 0);
                Object obj2 = this.A00;
                c2yd.A00(C149956yZ.class, new C188458uW(obj2, 2));
                c2yd.A00(C139186fT.class, new C188458uW(obj2, 3));
                function0 = C140586ht.A00;
                c2yd.A02(function0);
                return C0Es.A00;
            case 11:
                String str2 = (String) obj;
                C24750yX.A0G(str2, 0);
                C4H5 c4h5Adn = ((C149256xQ) this.A00).A0W.Adn();
                if (c4h5Adn != null) {
                    AbstractC169187vW.A01(c4h5Adn, str2, "xma", null, false);
                }
                return C0Es.A00;
            case 12:
                c2yd = (C2YD) obj;
                C24750yX.A0G(c2yd, 0);
                Object obj3 = this.A00;
                c2yd.A00(C149956yZ.class, new C188458uW(obj3, 34));
                c2yd.A00(C139186fT.class, new C188458uW(obj3, 35));
                function0 = C140596hu.A00;
                c2yd.A02(function0);
                return C0Es.A00;
            case 13:
                interfaceC186928qq = (InterfaceC186928qq) obj;
                C24750yX.A0G(interfaceC186928qq, 0);
                C78343kV.A03.A05("RsysRtcEngine", "Multi-call accepted", new Object[0]);
                c8rr = (C8RR) this.A00;
                C8MU c8mu = c8rr.A0U;
                if (c8mu != null) {
                    c8mu.ARD(1, "multi_call_answered");
                    String strAwk = c8mu.A02.Awk();
                    if (strAwk != null) {
                        AbstractC184828mf.A02(strAwk, C21800Aab.A00, C21801Aac.A00, new HK8(interfaceC186928qq, c8rr, strAwk, 15), 10000L);
                        return C0Es.A00;
                    }
                }
                str = "onCallAccepted: no current active call";
                C8RR.A06(c8rr, interfaceC186928qq, str);
                return C0Es.A00;
            case 14:
                interfaceC186928qq = (InterfaceC186928qq) obj;
                C24750yX.A0G(interfaceC186928qq, 0);
                c8rr = (C8RR) this.A00;
                str = "onMultiCallAutoTransitionToActive";
                C8RR.A06(c8rr, interfaceC186928qq, str);
                return C0Es.A00;
            case 15:
                c189608wU = (C189608wU) obj;
                C24750yX.A0G(c189608wU, 0);
                C8GI c8gi = (C8GI) this.A00;
                C1917691t c1917691t = new C1917691t(c8gi, 0);
                C02M.A05("SubscriptionInitializerV3.selectAction", 686503135);
                try {
                    c189608wU.A02.put(C185308nZ.class, c1917691t);
                    C02M.A00(1707931625);
                    C8x4 c8x4 = C8x4.A00;
                    C22595AoE c22595AoE = new C22595AoE(c8gi, 31);
                    C02M.A05("SubscriptionInitializerV3.selectProperty", -225722585);
                    try {
                        C187748sS c187748sS = new C187748sS(c22595AoE, 0);
                        C06A c06a3 = c189608wU.A03;
                        Object arrayList2 = c06a3.get(CallModel.class);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            c06a3.put(CallModel.class, arrayList2);
                        }
                        C07260Aa.A04(c8x4, 1);
                        ((List) arrayList2).add(c8x4);
                        C06A c06a4 = c189608wU.A05;
                        C07260Aa.A04(c8x4, 1);
                        c06a4.put(c8x4, c187748sS);
                        C02M.A00(-1176891506);
                        if (((Boolean) ((C1918291z) c8gi.A0P.A00.get()).A02.getValue()).booleanValue()) {
                            C189928x6 c189928x6 = C189928x6.A00;
                            C02M.A05("SubscriptionInitializerV3.selectProperty", -1551701075);
                            C02M.A05("SubscriptionInitializerV3.selectProperty", 867267623);
                            objA0w = c06a3.get(CallModel.class);
                            if (objA0w == null) {
                            }
                            C07260Aa.A04(c189928x6, 1);
                            ((List) objA0w).add(c189928x6);
                            C07260Aa.A04(c189928x6, 1);
                            c06a4.put(c189928x6, null);
                            C02M.A00(1653146043);
                            C02M.A00(-379464460);
                            C1917991w c1917991w = new C072509z() { // from class: X.91w
                                @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                                public Object get(Object obj4) {
                                    return Boolean.valueOf(((C189438w9) obj4).A00());
                                }
                            };
                            C22595AoE c22595AoE2 = new C22595AoE(c8gi, 33);
                            C02M.A05("SubscriptionInitializerV3.selectProperty", -1047246973);
                            C187748sS c187748sS2 = new C187748sS(c22595AoE2, 2);
                            arrayList = c06a3.get(C189438w9.class);
                            if (arrayList == null) {
                            }
                            C07260Aa.A04(c1917991w, 1);
                            ((List) arrayList).add(c1917991w);
                            C07260Aa.A04(c1917991w, 1);
                            c06a4.put(c1917991w, c187748sS2);
                            C02M.A00(-1272516526);
                            c189358w1 = new C189358w1(c8gi, 0);
                            if (c189608wU.A00 != null) {
                            }
                            c189608wU.A00 = c189358w1;
                        } else {
                            C189948x8 c189948x8 = new C072509z() { // from class: X.8x8
                                @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                                public Object get(Object obj4) {
                                    return Integer.valueOf(((CallModel) obj4).connectionQuality);
                                }
                            };
                            C22595AoE c22595AoE3 = new C22595AoE(c8gi, 32);
                            C02M.A05("SubscriptionInitializerV3.selectProperty", 1280784091);
                            try {
                                C187748sS c187748sS3 = new C187748sS(c22595AoE3, 1);
                                Object objA0w2 = c06a3.get(CallModel.class);
                                if (objA0w2 == null) {
                                    objA0w2 = AbstractC165617oR.A0w(CallModel.class, c06a3);
                                }
                                C07260Aa.A04(c189948x8, 1);
                                ((List) objA0w2).add(c189948x8);
                                C07260Aa.A04(c189948x8, 1);
                                c06a4.put(c189948x8, c187748sS3);
                                C02M.A00(-2126330047);
                                C189928x6 c189928x62 = C189928x6.A00;
                                C02M.A05("SubscriptionInitializerV3.selectProperty", -1551701075);
                                try {
                                    C02M.A05("SubscriptionInitializerV3.selectProperty", 867267623);
                                    try {
                                        objA0w = c06a3.get(CallModel.class);
                                        if (objA0w == null) {
                                            objA0w = AbstractC165617oR.A0w(CallModel.class, c06a3);
                                        }
                                        C07260Aa.A04(c189928x62, 1);
                                        ((List) objA0w).add(c189928x62);
                                        C07260Aa.A04(c189928x62, 1);
                                        c06a4.put(c189928x62, null);
                                        C02M.A00(1653146043);
                                        C02M.A00(-379464460);
                                        C1917991w c1917991w2 = new C072509z() { // from class: X.91w
                                            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                                            public Object get(Object obj4) {
                                                return Boolean.valueOf(((C189438w9) obj4).A00());
                                            }
                                        };
                                        C22595AoE c22595AoE22 = new C22595AoE(c8gi, 33);
                                        C02M.A05("SubscriptionInitializerV3.selectProperty", -1047246973);
                                        try {
                                            C187748sS c187748sS22 = new C187748sS(c22595AoE22, 2);
                                            arrayList = c06a3.get(C189438w9.class);
                                            if (arrayList == null) {
                                                arrayList = new ArrayList();
                                                c06a3.put(C189438w9.class, arrayList);
                                            }
                                            C07260Aa.A04(c1917991w2, 1);
                                            ((List) arrayList).add(c1917991w2);
                                            C07260Aa.A04(c1917991w2, 1);
                                            c06a4.put(c1917991w2, c187748sS22);
                                            C02M.A00(-1272516526);
                                            c189358w1 = new C189358w1(c8gi, 0);
                                            if (c189608wU.A00 != null) {
                                                throw AbstractC165607oQ.A10();
                                            }
                                            c189608wU.A00 = c189358w1;
                                        } catch (Throwable th) {
                                            th = th;
                                            i = 1968792539;
                                            C02M.A00(i);
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        C02M.A00(-1117194648);
                                        throw th2;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    i = -1410577039;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                i = 986184037;
                                C02M.A00(i);
                                throw th;
                            }
                        }
                        return C0Es.A00;
                    } catch (Throwable th5) {
                        th = th5;
                        i = -1362485060;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    i = -1548212498;
                }
            case 16:
                C189608wU c189608wU2 = (C189608wU) obj;
                C24750yX.A0G(c189608wU2, 0);
                AnonymousClass983 anonymousClass983 = new C072509z() { // from class: X.983
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj4) {
                        return Boolean.valueOf(((C189438w9) obj4).A00());
                    }
                };
                Object obj4 = this.A00;
                C22446Alm c22446Alm2 = new C22446Alm(obj4, 6);
                C02M.A05("SubscriptionInitializerV3.selectProperty", -309542385);
                try {
                    C187748sS c187748sS4 = new C187748sS(c22446Alm2, 4);
                    c06a = c189608wU2.A03;
                    Object arrayList3 = c06a.get(C189438w9.class);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        c06a.put(C189438w9.class, arrayList3);
                    }
                    C07260Aa.A04(anonymousClass983, 1);
                    ((List) arrayList3).add(anonymousClass983);
                    c06a2 = c189608wU2.A05;
                    C07260Aa.A04(anonymousClass983, 1);
                    c06a2.put(anonymousClass983, c187748sS4);
                    C02M.A00(-916227390);
                    c22573Ans = C22573Ans.A00;
                    c22446Alm = new C22446Alm(obj4, 7);
                    C02M.A05("SubscriptionInitializerV3.selectProperty", 382159914);
                } catch (Throwable th7) {
                    th = th7;
                    i = 1568006721;
                }
                try {
                    C187748sS c187748sS5 = new C187748sS(c22446Alm, 5);
                    Object arrayList4 = c06a.get(CallModel.class);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                        c06a.put(CallModel.class, arrayList4);
                    }
                    C07260Aa.A04(c22573Ans, 1);
                    ((List) arrayList4).add(c22573Ans);
                    C07260Aa.A04(c22573Ans, 1);
                    c06a2.put(c22573Ans, c187748sS5);
                    C02M.A00(1220774269);
                    return C0Es.A00;
                } catch (Throwable th8) {
                    th = th8;
                    i = 1217872107;
                    C02M.A00(i);
                    throw th;
                }
            case 17:
                c189608wU = (C189608wU) obj;
                C24750yX.A0G(c189608wU, 0);
                C02M.A05("SubscriptionInitializerV3.selectModel", -1422990949);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectModel", -531614422);
                    try {
                        c189608wU.A04.put(C9v0.class, null);
                        C02M.A00(-1376791035);
                        C02M.A00(-1595905188);
                        C189788wm c189788wm = new C072509z() { // from class: X.8wm
                            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                            public Object get(Object obj5) {
                                return ((C189528wK) obj5).A00;
                            }
                        };
                        C02M.A05("SubscriptionInitializerV3.selectProperty", -1286921765);
                        try {
                            C02M.A05("SubscriptionInitializerV3.selectProperty", 1344692946);
                            try {
                                C06A c06a5 = c189608wU.A03;
                                Object arrayList5 = c06a5.get(C189528wK.class);
                                if (arrayList5 == null) {
                                    arrayList5 = new ArrayList();
                                    c06a5.put(C189528wK.class, arrayList5);
                                }
                                C07260Aa.A04(c189788wm, 1);
                                ((List) arrayList5).add(c189788wm);
                                C06A c06a6 = c189608wU.A05;
                                C07260Aa.A04(c189788wm, 1);
                                c06a6.put(c189788wm, null);
                                C02M.A00(1117802764);
                                C02M.A00(1280492593);
                                C189958x9 c189958x9 = C189958x9.A00;
                                Object obj5 = this.A00;
                                C22446Alm c22446Alm3 = new C22446Alm(obj5, 8);
                                C02M.A05("SubscriptionInitializerV3.selectProperty", 1577211771);
                                try {
                                    C187748sS c187748sS6 = new C187748sS(c22446Alm3, 6);
                                    Object arrayList6 = c06a5.get(CallModel.class);
                                    if (arrayList6 == null) {
                                        arrayList6 = new ArrayList();
                                        c06a5.put(CallModel.class, arrayList6);
                                    }
                                    C07260Aa.A04(c189958x9, 1);
                                    ((List) arrayList6).add(c189958x9);
                                    C07260Aa.A04(c189958x9, 1);
                                    c06a6.put(c189958x9, c187748sS6);
                                    C02M.A00(-127518944);
                                    C22574Ant c22574Ant = new C072509z() { // from class: X.Ant
                                        @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                                        public Object get(Object obj6) {
                                            return Integer.valueOf(((CallModel) obj6).inCallState);
                                        }
                                    };
                                    C02M.A05("SubscriptionInitializerV3.selectProperty", 703197335);
                                    try {
                                        C02M.A05("SubscriptionInitializerV3.selectProperty", 734705409);
                                        try {
                                            Object objA0w3 = c06a5.get(CallModel.class);
                                            if (objA0w3 == null) {
                                                objA0w3 = AbstractC165617oR.A0w(CallModel.class, c06a5);
                                            }
                                            C07260Aa.A04(c22574Ant, 1);
                                            ((List) objA0w3).add(c22574Ant);
                                            C07260Aa.A04(c22574Ant, 1);
                                            c06a6.put(c22574Ant, null);
                                            C02M.A00(1575903750);
                                            C02M.A00(2061847353);
                                            c189358w1 = new C189358w1(obj5, 5);
                                            if (c189608wU.A00 != null) {
                                                throw AbstractC165607oQ.A10();
                                            }
                                            c189608wU.A00 = c189358w1;
                                            return C0Es.A00;
                                        } catch (Throwable th9) {
                                            C02M.A00(172659548);
                                            throw th9;
                                        }
                                    } catch (Throwable th10) {
                                        th = th10;
                                        i = -1586884761;
                                        C02M.A00(i);
                                        throw th;
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                    i = -1928811256;
                                }
                            } catch (Throwable th12) {
                                C02M.A00(1970797818);
                                throw th12;
                            }
                        } catch (Throwable th13) {
                            th = th13;
                            i = 889523686;
                        }
                    } catch (Throwable th14) {
                        C02M.A00(-1619705169);
                        throw th14;
                    }
                } catch (Throwable th15) {
                    th = th15;
                    i = 976580692;
                }
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            default:
                return A01(obj, this, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C181688gr c181688gr = (C181688gr) this.A00;
                C208999wX c208999wXA00 = c181688gr.A01.A00(c181688gr.A00, c181688gr.A02, c181688gr.A03);
                return Boolean.valueOf(c208999wXA00 != null ? c208999wXA00.A00() : false);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return A00(obj, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C89744Gn c89744Gn = ((C125005uV) this.A00).A02;
                if (c89744Gn != null) {
                    c89744Gn.A00(new C4b5());
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj);
                UBW ubw = ((C5EL) this.A00).A00.A02;
                if (ubw != null) {
                    ubw.onClick(c4b5A0F.A00());
                }
                return C0Es.A00;
            case 44:
                C208549vb c208549vb = (C208549vb) obj;
                C24750yX.A0G(c208549vb, 0);
                InterfaceC22004Ae1 interfaceC22004Ae1 = ((C5EL) this.A00).A00.A03;
                if (interfaceC22004Ae1 != null) {
                    interfaceC22004Ae1.CDU(c208549vb.A00());
                }
                return AnonymousClass001.A0K();
        }
    }
}
