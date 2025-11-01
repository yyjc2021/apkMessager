package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1h5 */
/* loaded from: classes2.dex */
public final class C36051h5 implements C4EX {
    public C475727j A00;
    public C4G2 A01;
    public C36041h4 A02;
    public C36061h6 A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public final C0NH A07;
    public final C1Ae A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final Executor A0L;
    public final C273418w A0M;
    public final C46M A0N;
    public final AtomicBoolean isLoading;

    public C36051h5(C1Ae c1Ae) {
        this.A08 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A0M = C273318u.A03(interfaceC76673fl, 16740);
        this.A0C = C273318u.A03(interfaceC76673fl, 16926);
        this.A0G = C273318u.A03(interfaceC76673fl, 49319);
        this.A0K = C273318u.A03(interfaceC76673fl, 65763);
        this.A0J = C273318u.A03(interfaceC76673fl, 65764);
        this.A0B = C273518x.A00(82800);
        this.A0D = C273518x.A00(67028);
        this.A0A = C273518x.A00(67977);
        this.A0E = C273518x.A00(16403);
        this.A0I = C273518x.A00(16414);
        this.A0H = C273518x.A00(16413);
        this.A09 = C273518x.A00(16423);
        this.A0F = C273518x.A00(68262);
        this.A03 = C36061h6.A0F;
        this.isLoading = new AtomicBoolean(false);
        C46M c46m = (C46M) C272118f.A01(65608);
        Executor executor = (Executor) C272118f.A01(16398);
        C0NH c0nh = (C0NH) C272118f.A01(65727);
        this.A0N = c46m;
        this.A0L = executor;
        this.A07 = c0nh;
    }

    public static final C472926b A00(C36051h5 c36051h5) {
        return (C472926b) c36051h5.A0M.A00.get();
    }

    public static final ImmutableList A01(C36051h5 c36051h5, ImmutableList immutableList, Map map) {
        Integer numValueOf;
        if (immutableList == null || immutableList.isEmpty()) {
            ImmutableList immutableListM410of = ImmutableList.m410of();
            C24750yX.A0C(immutableListM410of);
            return immutableListM410of;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C36041h4 c36041h4 = c36051h5.A02;
        if (c36041h4 != null) {
            int i = c36041h4.A00;
            if (i == -1) {
                numValueOf = 20;
            } else {
                numValueOf = Integer.valueOf(i);
                if (numValueOf != null) {
                }
            }
            int size = immutableList.size();
            int iIntValue = numValueOf.intValue();
            if (size > iIntValue) {
                immutableList = immutableList.subList(0, iIntValue);
            }
        }
        builder.addAll(immutableList);
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return A02(immutableListBuild, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ImmutableList A02(List list, Map map) {
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            User user = (User) it.next();
            UserKey userKey = user.A0n;
            Object obj = map.get(userKey);
            if (obj == 0) {
                map.put(userKey, user);
            } else {
                user = obj;
            }
            builder.add((Object) user);
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    public static C2AC A03(final FbUserSession fbUserSession, final C36051h5 c36051h5, final Map map, final int i) {
        return c36051h5.A04(new Supplier(fbUserSession, c36051h5, map, i) { // from class: X.3V4

            /* renamed from: $t */
            public final int f325$t;
            public final Object A00;
            public final Object A01;
            public final Object A02;

            {
                this.f325$t = i;
                this.A02 = c36051h5;
                this.A00 = fbUserSession;
                this.A01 = map;
            }

            @Override // com.google.common.base.Supplier
            public /* bridge */ /* synthetic */ Object get() throws Throwable {
                int i2;
                ListenableFuture listenableFutureA06;
                C62552sP c62552sP;
                Object obj;
                int i3;
                int i4;
                int i5;
                int i6;
                int i7;
                ImmutableList immutableListA01;
                ListenableFuture listenableFutureA09;
                C2AH c2ahA02;
                int i8;
                int i9 = this.f325$t;
                C36051h5 c36051h52 = (C36051h5) this.A02;
                switch (i9) {
                    case 0:
                        FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                        Object obj2 = this.A01;
                        C02M.A05("getSpecificUsers", -1904567336);
                        try {
                            boolean zA1X = C18N.A1X(C1CO.A08(), 36325446115219941L);
                            C57082h2 c57082h2 = (C57082h2) C273418w.A0D(c36051h52.A0K);
                            if (zA1X) {
                                ImmutableList immutableList = c57082h2.A00;
                                if (immutableList == null) {
                                    listenableFutureA09 = C1E6.A09(ImmutableList.m410of());
                                    C24750yX.A0F(listenableFutureA09);
                                } else {
                                    C36721iF c36721iFA03 = UserKey.A03(immutableList);
                                    C0M4 c0m4 = c57082h2.A02.A00;
                                    ((C1CI) c0m4.get()).A00();
                                    ((C1CI) c0m4.get()).A00();
                                    C473126d c473126dA00 = ((C472926b) C273418w.A0D(c57082h2.A03)).A00("room audience");
                                    c473126dA00.A06 = c36721iFA03;
                                    c473126dA00.A05 = C26W.A00;
                                    c473126dA00.A0H = true;
                                    C2AH c2ahA03 = c57082h2.A01.A03(fbUserSession2, c473126dA00);
                                    C24750yX.A0C(c2ahA03);
                                    C1E5 c1e5 = C1E5.A01;
                                    listenableFutureA09 = C2AA.A00(new EL1(new C22732Aqe(36, c36721iFA03, c57082h2, fbUserSession2), 4), C2AA.A02(new C28510Dc0((Function1) new ECX(2), 2), c2ahA03, c1e5), c1e5);
                                }
                            } else {
                                C24750yX.A0G(fbUserSession2, 0);
                                ImmutableList immutableList2 = c57082h2.A00;
                                if (immutableList2 == null) {
                                    immutableListA01 = ImmutableList.m410of();
                                    C24750yX.A0F(immutableListA01);
                                } else {
                                    immutableListA01 = c57082h2.A01(fbUserSession2, UserKey.A03(immutableList2));
                                }
                                listenableFutureA09 = C1E6.A09(immutableListA01);
                                C24750yX.A0F(listenableFutureA09);
                            }
                            c2ahA02 = C2AA.A02(new C62552sP((Function1) new C29706Dwz(9, obj2, c36051h52), 2), listenableFutureA09, C26G.A01);
                            i8 = -1376481004;
                            C02M.A00(i8);
                            return c2ahA02;
                        } catch (Throwable th) {
                            th = th;
                            i2 = -1317752805;
                            C02M.A00(i2);
                            throw th;
                        }
                    case 1:
                        FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                        obj = this.A01;
                        C02M.A05("getInstagramContacts", -1845166439);
                        try {
                            C473126d c473126dA002 = C36051h5.A00(c36051h52).A00("all instagram contacts");
                            c473126dA002.A05 = ImmutableList.m411of((Object) C26W.A09);
                            c473126dA002.A07 = true;
                            c473126dA002.A09 = true;
                            c473126dA002.A01 = EnumC473326g.A04;
                            C36041h4 c36041h4 = c36051h52.A02;
                            if (c36041h4 == null || (i7 = c36041h4.A00) == -1) {
                                i7 = C3F8.A00;
                            }
                            c473126dA002.A00 = i7;
                            listenableFutureA06 = C36051h5.A06(fbUserSession3, c473126dA002, c36051h52);
                            C02M.A00(1460341045);
                            i3 = 5;
                            c62552sP = new C62552sP((Function1) new C29706Dwz(i3, obj, c36051h52), 2);
                            return C2AA.A02(c62552sP, listenableFutureA06, C26G.A01);
                        } catch (Throwable th2) {
                            th = th2;
                            i2 = 2032428203;
                            C02M.A00(i2);
                            throw th;
                        }
                    case 2:
                        FbUserSession fbUserSession4 = (FbUserSession) this.A00;
                        obj = this.A01;
                        C02M.A05("getInstagramFollowing", -89397787);
                        try {
                            C473126d c473126dA003 = C36051h5.A00(c36051h52).A00("all instagram followings");
                            c473126dA003.A05 = ImmutableList.m411of((Object) C26W.A09);
                            c473126dA003.A07 = true;
                            c473126dA003.A0D = true;
                            c473126dA003.A01 = EnumC473326g.A04;
                            C36041h4 c36041h42 = c36051h52.A02;
                            if (c36041h42 == null || (i6 = c36041h42.A00) == -1) {
                                i6 = C3F8.A00;
                            }
                            c473126dA003.A00 = i6;
                            listenableFutureA06 = C36051h5.A06(fbUserSession4, c473126dA003, c36051h52);
                            C02M.A00(-1710929832);
                            i3 = 6;
                            c62552sP = new C62552sP((Function1) new C29706Dwz(i3, obj, c36051h52), 2);
                            return C2AA.A02(c62552sP, listenableFutureA06, C26G.A01);
                        } catch (Throwable th3) {
                            th = th3;
                            i2 = 7872926;
                            C02M.A00(i2);
                            throw th;
                        }
                    case 3:
                        FbUserSession fbUserSession5 = (FbUserSession) this.A00;
                        obj = this.A01;
                        C02M.A05("getOnMessenger", 1867143512);
                        try {
                            C473126d c473126dA004 = C36051h5.A00(c36051h52).A00("on messenger friends");
                            c473126dA004.A05 = C26W.A05;
                            c473126dA004.A07 = true;
                            c473126dA004.A08 = true;
                            c473126dA004.A09 = true;
                            c473126dA004.A0C = true;
                            c473126dA004.A01 = EnumC473326g.A06;
                            listenableFutureA06 = C36051h5.A06(fbUserSession5, c473126dA004, c36051h52);
                            C02M.A00(755340665);
                            i3 = 8;
                            c62552sP = new C62552sP((Function1) new C29706Dwz(i3, obj, c36051h52), 2);
                            return C2AA.A02(c62552sP, listenableFutureA06, C26G.A01);
                        } catch (Throwable th4) {
                            th = th4;
                            i2 = 578433508;
                            C02M.A00(i2);
                            throw th;
                        }
                    case 4:
                        FbUserSession fbUserSession6 = (FbUserSession) this.A00;
                        obj = this.A01;
                        C02M.A05("getTopFriends", 52341698);
                        try {
                            C472926b c472926bA00 = C36051h5.A00(c36051h52);
                            ImmutableList immutableList3 = C26W.A05;
                            C36041h4 c36041h43 = c36051h52.A02;
                            if (c36041h43 == null || (i5 = c36041h43.A00) == -1) {
                                i5 = C3F8.A00;
                            }
                            C473126d c473126dA005 = c472926bA00.A00("contacts loader top friends");
                            c473126dA005.A05 = immutableList3;
                            c473126dA005.A01 = EnumC473326g.A03;
                            c473126dA005.A0I = true;
                            c473126dA005.A00 = i5;
                            listenableFutureA06 = C36051h5.A06(fbUserSession6, c473126dA005, c36051h52);
                            C02M.A00(-1570448440);
                            i3 = 11;
                            c62552sP = new C62552sP((Function1) new C29706Dwz(i3, obj, c36051h52), 2);
                            return C2AA.A02(c62552sP, listenableFutureA06, C26G.A01);
                        } catch (Throwable th5) {
                            th = th5;
                            i2 = 2104010322;
                            C02M.A00(i2);
                            throw th;
                        }
                    case 5:
                        FbUserSession fbUserSession7 = (FbUserSession) this.A00;
                        obj = this.A01;
                        C02M.A05("getTopOnMessenger", 1058718849);
                        try {
                            C473126d c473126dA006 = C36051h5.A00(c36051h52).A00("top on messenger friends");
                            c473126dA006.A05 = C26W.A05;
                            c473126dA006.A07 = true;
                            c473126dA006.A08 = true;
                            c473126dA006.A09 = true;
                            c473126dA006.A01 = EnumC473326g.A03;
                            c473126dA006.A0I = true;
                            c473126dA006.A00 = 15;
                            listenableFutureA06 = C36051h5.A06(fbUserSession7, c473126dA006, c36051h52);
                            C02M.A00(-989264767);
                            i3 = 12;
                            c62552sP = new C62552sP((Function1) new C29706Dwz(i3, obj, c36051h52), 2);
                            return C2AA.A02(c62552sP, listenableFutureA06, C26G.A01);
                        } catch (Throwable th6) {
                            th = th6;
                            i2 = 1349226350;
                            C02M.A00(i2);
                            throw th;
                        }
                    case 6:
                        FbUserSession fbUserSession8 = (FbUserSession) this.A00;
                        obj = this.A01;
                        C02M.A05("getTopContacts", 1183014227);
                        try {
                            C472926b c472926bA002 = C36051h5.A00(c36051h52);
                            C36041h4 c36041h44 = c36051h52.A02;
                            int i10 = 15;
                            if (c36041h44 != null && (i4 = c36041h44.A00) != -1) {
                                i10 = i4;
                            }
                            C473126d c473126dA007 = c472926bA002.A00("top contacts");
                            c473126dA007.A05 = C26W.A05;
                            c473126dA007.A07 = true;
                            c473126dA007.A09 = true;
                            c473126dA007.A01 = EnumC473326g.A03;
                            c473126dA007.A0I = true;
                            c473126dA007.A00 = i10;
                            listenableFutureA06 = C36051h5.A06(fbUserSession8, c473126dA007, c36051h52);
                            C02M.A00(-152816008);
                            i3 = 10;
                            c62552sP = new C62552sP((Function1) new C29706Dwz(i3, obj, c36051h52), 2);
                            return C2AA.A02(c62552sP, listenableFutureA06, C26G.A01);
                        } catch (Throwable th7) {
                            th = th7;
                            i2 = -1777334019;
                            C02M.A00(i2);
                            throw th;
                        }
                    case 7:
                        FbUserSession fbUserSession9 = (FbUserSession) this.A00;
                        Object obj3 = this.A01;
                        C02M.A05("getAllInteropMessagableContacts", 785416103);
                        try {
                            C473126d c473126dA008 = C36051h5.A00(c36051h52).A00("all interop messagable contacts");
                            c473126dA008.A05 = C26W.A04;
                            c473126dA008.A07 = true;
                            c473126dA008.A09 = true;
                            c473126dA008.A0C = true;
                            c473126dA008.A01 = EnumC473326g.A06;
                            listenableFutureA06 = C36051h5.A06(fbUserSession9, c473126dA008, c36051h52);
                            C02M.A00(-84091426);
                            c62552sP = new C62552sP((Function1) new C29706Dwz(2, obj3, c36051h52), 2);
                            return C2AA.A02(c62552sP, listenableFutureA06, C26G.A01);
                        } catch (Throwable th8) {
                            th = th8;
                            i2 = 1925464712;
                            C02M.A00(i2);
                            throw th;
                        }
                    default:
                        FbUserSession fbUserSession10 = (FbUserSession) this.A00;
                        Object obj4 = this.A01;
                        C02M.A05("getAllMessengerContacts", 832967387);
                        try {
                            C473126d c473126dA009 = C36051h5.A00(c36051h52).A00("all messenger contacts");
                            c473126dA009.A05 = C26W.A05;
                            c473126dA009.A07 = true;
                            c473126dA009.A09 = true;
                            c473126dA009.A0C = true;
                            c473126dA009.A0A = false;
                            c473126dA009.A01 = EnumC473326g.A06;
                            c2ahA02 = C2AA.A02(new C62552sP((Function1) new C29706Dwz(3, obj4, c36051h52), 2), C36051h5.A06(fbUserSession10, c473126dA009, c36051h52), C26G.A01);
                            i8 = 620451007;
                            C02M.A00(i8);
                            return c2ahA02;
                        } catch (Throwable th9) {
                            th = th9;
                            i2 = -872038646;
                            C02M.A00(i2);
                            throw th;
                        }
                }
            }
        });
    }

    private final C2AC A04(Supplier supplier) {
        return C2AA.A00(new C63752ui(C120265lf.A00, 0), A08(supplier), ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325446115482089L) ? (Executor) this.A0I.A00.get() : C26G.A01);
    }

    public static final C2AH A05(FbUserSession fbUserSession, C36051h5 c36051h5) {
        int iAxI;
        C46M c46m = c36051h5.A0N;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) c46m.B3L());
        InterfaceC76673fl interfaceC76673fl = c36051h5.A08.A00.A00;
        User user = (User) AbstractC272018e.A08(null, interfaceC76673fl, 66265);
        if (user == null || user.A0H >= ((int) ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c36051h5.A0F.A00.get())).AxI(72621484596462228L))) {
            c36051h5.A0A.A00.get();
            iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36592189361488472L);
        } else {
            iAxI = ((C36011h1) c36051h5.A0A.A00.get()).A00();
        }
        ImmutableList immutableListCopyOf2 = iAxI > 0 ? ImmutableList.copyOf((Collection) c46m.B91(iAxI)) : ImmutableList.m410of();
        C2A2 c2a2 = (C2A2) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 66048);
        C24750yX.A0F(immutableListCopyOf);
        C24750yX.A0F(immutableListCopyOf2);
        ConcurrentMap concurrentMap = ((DefaultPresenceManager) c46m).A0x;
        C24750yX.A0G(immutableListCopyOf, 0);
        C24750yX.A0G(immutableListCopyOf2, 1);
        C24750yX.A0G(concurrentMap, 2);
        C0M4 c0m4 = c2a2.A01.A00;
        ListenableFuture listenableFutureSubmit = ((AnonymousClass469) c0m4.get()).submit(new Callable() { // from class: X.2A5
            public final /* synthetic */ List A01;
            public final /* synthetic */ List A02;

            public C2A5(List immutableListCopyOf3, List immutableListCopyOf22) {
                list = immutableListCopyOf3;
                list = immutableListCopyOf22;
            }

            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                InterfaceC88924Cq interfaceC88924CqA08;
                long j;
                C2A2 c2a22 = c2a2;
                List list = list;
                List list2 = list;
                C43921wR c43921wR = (C43921wR) c2a22.A03.A00.get();
                FbUserSession fbUserSession2 = c2a22.A00;
                String strBGD = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) ((C35991gy) c43921wR.A00.A00.get()).A01.A00.get())).BGD(36873664336494766L);
                C24750yX.A0C(strBGD);
                if (strBGD.length() == 0) {
                    strBGD = "{\"ctr_multiply_values\" : {\"base_values\" : {\"is_active || is_recently_active\" : {\"viewed\" : \"inbox_active_now\"}, \"top_threads && top_threads_bound\": {\"viewed\": \"-500\"}}},\"ctr_value_features\": {\"inbox_active_now\": \"inbox_active_now\", \"is_active\": \"is_active\", \"is_recently_active\": \"is_recently_active\", \"top_threads\": \"top_thread_index>-1\", \"top_threads_bound\": \"top_thread_index<3\"}}";
                }
                C0M4 c0m42 = c2a22.A06.A00;
                C48162Af c48162Af = (C48162Af) c0m42.get();
                AbstractC877746t abstractC877746t = AbstractC48232An.A01;
                List listSubList = C48162Af.A00(fbUserSession2, abstractC877746t, c48162Af, strBGD, list, new String[0], true, true, true).A00;
                C24750yX.A0B(listSubList);
                C0M4 c0m43 = c2a22.A02.A00;
                C36011h1 c36011h1 = (C36011h1) c0m43.get();
                C0M4 c0m44 = c36011h1.A00.A00;
                C31991Xn c31991Xn = (C31991Xn) c0m44.get();
                if (!((MobileConfigUnsafeContext) C31991Xn.A01(c31991Xn)).Ac4(72340009619230589L) || ((MobileConfigUnsafeContext) C31991Xn.A01(c31991Xn)).Ac4(72340009622114200L)) {
                    interfaceC88924CqA08 = C1CO.A08();
                    j = 36592189356573268L;
                } else {
                    interfaceC88924CqA08 = C31991Xn.A01((C31991Xn) c0m44.get());
                    j = 72621484596003474L;
                }
                int iAxI2 = (int) ((MobileConfigUnsafeContext) interfaceC88924CqA08).AxI(j);
                C31931Xg c31931Xg = (C31931Xg) AbstractC272018e.A05(67933);
                c31931Xg.A01("load_active_users_limit_count", iAxI2);
                C0M4 c0m45 = c36011h1.A02.A00;
                c0m45.get();
                c0m45.get();
                int iAxI3 = iAxI2 + ((int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36598520137060934L)) + ((int) ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m44.get())).AxI(72621484598887066L));
                c31931Xg.A01("load_active_users_limit_final_count", iAxI3);
                if (iAxI3 >= 0 && iAxI3 < listSubList.size()) {
                    listSubList = listSubList.subList(0, iAxI3);
                }
                List listSubList2 = C48162Af.A00(fbUserSession2, abstractC877746t, (C48162Af) c0m42.get(), strBGD, list2, new String[0], true, true, true).A00;
                C24750yX.A0B(listSubList2);
                c0m43.get();
                int iAxI4 = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36592189361816154L);
                if (iAxI4 >= 0 && iAxI4 < listSubList2.size()) {
                    listSubList2 = listSubList2.subList(0, iAxI4);
                }
                return AbstractC12100Xa.A0e(listSubList2, listSubList);
            }
        });
        C24750yX.A0C(listenableFutureSubmit);
        return C2AA.A02(new C62552sP((Function1) new C61882rI(7, c2a2, concurrentMap), 10), C2AA.A00(new InterfaceC878647k() { // from class: X.2A8
            public C2A8() {
            }

            @Override // p000X.InterfaceC878647k
            public final /* synthetic */ ListenableFuture A8o(Object obj) {
                return (ListenableFuture) function1.invoke(obj);
            }
        }, listenableFutureSubmit, (Executor) c0m4.get()), (Executor) c0m4.get());
    }

    public static ListenableFuture A06(FbUserSession fbUserSession, C473126d c473126d, C36051h5 c36051h5) {
        c473126d.A0A = c36051h5.A05;
        c473126d.A0B = c36051h5.A04;
        return A07(fbUserSession, c473126d, c36051h5);
    }

    public static final ListenableFuture A07(FbUserSession fbUserSession, C473126d c473126d, C36051h5 c36051h5) {
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325446115154404L);
        C118305hR c118305hR = (C118305hR) c36051h5.A0B.A00.get();
        return zAc4 ? c118305hR.A01(fbUserSession, c473126d) : C1E6.A09(c118305hR.A00(fbUserSession, c473126d));
    }

    private final ListenableFuture A08(Supplier supplier) {
        CallableC62292rz callableC62292rz = new CallableC62292rz(supplier, 1);
        C1I7 c1i7 = (C1I7) AbstractC272018e.A08(null, this.A08.A00.A00, 67032);
        c1i7.A05 = callableC62292rz;
        c1i7.A03("ContactsLoader");
        c1i7.A02(this.A06 ? "Foreground" : ServerW3CShippingAddressConstants.DEFAULT);
        return ((C1IT) this.A0D.A00.get()).A03(c1i7.A01(), "None");
    }

    public static final void A09(ImmutableList immutableList, SettableFuture settableFuture) {
        try {
            settableFuture.set(new C36061h6(null, null, null, null, null, null, null, null, null, immutableList, null, null, null, null, false));
        } catch (Exception e) {
            PRELoggingEvent.A01(e);
            e.getMessage();
        }
    }

    public void A0A() {
        C36041h4 c36041h4;
        final FbUserSession fbUserSession;
        ListenableFuture listenableFuture;
        ListenableFuture listenableFutureA02;
        ListenableFuture listenableFutureA04;
        C273418w c273418w;
        Executor executor;
        C4G2 c4g2;
        if (this.A02 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C36061h6 c36061h6 = this.A03;
        if (c36061h6 != null && c36061h6 != C36061h6.A0F && (c4g2 = this.A01) != null) {
            c4g2.CHR(null, c36061h6);
        }
        if (this.A00 != null || (c36041h4 = this.A02) == null || (fbUserSession = c36041h4.A01) == null) {
            return;
        }
        final int i = 1;
        C24750yX.A0G(C0RG.A01, 1);
        ListenableFuture listenableFutureA05 = C1FJ.A01;
        ListenableFuture listenableFutureA03 = listenableFutureA05;
        ListenableFuture listenableFutureA032 = listenableFutureA05;
        ListenableFuture listenableFutureA033 = listenableFutureA05;
        ListenableFuture listenableFutureA08 = listenableFutureA05;
        ListenableFuture listenableFutureA034 = listenableFutureA05;
        ListenableFuture listenableFutureA035 = listenableFutureA05;
        ListenableFuture listenableFutureA036 = listenableFutureA05;
        ListenableFuture listenableFutureA037 = listenableFutureA05;
        C2AC c2acA04 = listenableFutureA05;
        C2AC c2acA042 = listenableFutureA05;
        ListenableFuture listenableFutureA082 = A08(new C62532sN(this, 3));
        ListenableFuture listenableFutureA038 = listenableFutureA05;
        C02M.A05("ANL:ContactsLoader:loadLocalData", -1581749281);
        try {
            final HashMap map = new HashMap();
            C475027a c475027a = (C475027a) C1C7.A01(null, this.A08.A00.A00, fbUserSession, 81952);
            final C36041h4 c36041h42 = this.A02;
            if (c36041h42 != null) {
                if (c36041h42.A02.contains(EnumC36031h3.A0D)) {
                    listenableFutureA038 = A03(fbUserSession, this, map, 4);
                }
                EnumSet enumSet = c36041h42.A02;
                EnumC36031h3 enumC36031h3 = EnumC36031h3.A05;
                listenableFutureA02 = (enumSet.contains(enumC36031h3) || enumSet.contains(EnumC36031h3.A0E)) ? C2AA.A02(new C62552sP((Function1) new C29963E3e(c475027a, 17), 2), A03(fbUserSession, this, map, 5), C26G.A01) : listenableFutureA05;
                if (enumSet.contains(EnumC36031h3.A0A)) {
                    final int i2 = 2;
                    listenableFutureA04 = A04(new Supplier(fbUserSession, c36041h42, this, map, i2) { // from class: X.2vq

                        /* renamed from: $t */
                        public final int f272$t;
                        public final Object A00;
                        public final Object A01;
                        public final Object A02;
                        public final Object A03;

                        {
                            this.f272$t = i2;
                            this.A03 = this;
                            this.A00 = fbUserSession;
                            this.A02 = map;
                            this.A01 = c36041h42;
                        }

                        @Override // com.google.common.base.Supplier
                        public /* bridge */ /* synthetic */ Object get() throws Throwable {
                            Object obj;
                            int i3;
                            ListenableFuture listenableFutureA07;
                            int i4;
                            C62552sP c62552sP;
                            int i5 = this.f272$t;
                            C36051h5 c36051h5 = (C36051h5) this.A03;
                            switch (i5) {
                                case 0:
                                    FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                                    obj = this.A02;
                                    int i6 = ((C36041h4) this.A01).A00;
                                    C02M.A05("getBroadcastFlowTopThreads", 333130238);
                                    try {
                                        C473126d c473126dA00 = C36051h5.A00(c36051h5).A00("broadcast flow top threads");
                                        c473126dA00.A05 = C26W.A05;
                                        c473126dA00.A07 = true;
                                        c473126dA00.A08 = true;
                                        c473126dA00.A09 = true;
                                        c473126dA00.A01 = EnumC473326g.A02;
                                        c473126dA00.A0I = true;
                                        c473126dA00.A00 = i6;
                                        listenableFutureA07 = C36051h5.A06(fbUserSession2, c473126dA00, c36051h5);
                                        C02M.A00(-1258737932);
                                        i4 = 4;
                                        c62552sP = new C62552sP((Function1) new C29706Dwz(i4, obj, c36051h5), 2);
                                        return C2AA.A02(c62552sP, listenableFutureA07, C26G.A01);
                                    } catch (Throwable th) {
                                        th = th;
                                        i3 = -1323947058;
                                        C02M.A00(i3);
                                        throw th;
                                    }
                                case 1:
                                    FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                                    obj = this.A02;
                                    C02M.A05("getMsplitImportedContacts", -1461676761);
                                    try {
                                        C473126d c473126dA002 = C36051h5.A00(c36051h5).A00("msplit imported contacts");
                                        c473126dA002.A05 = C26W.A05;
                                        c473126dA002.A07 = true;
                                        c473126dA002.A09 = true;
                                        c473126dA002.A01 = EnumC473326g.A03;
                                        c473126dA002.A0I = true;
                                        c473126dA002.A0E = true;
                                        listenableFutureA07 = C36051h5.A07(fbUserSession3, c473126dA002, c36051h5);
                                        C02M.A00(-734941015);
                                        i4 = 7;
                                        c62552sP = new C62552sP((Function1) new C29706Dwz(i4, obj, c36051h5), 2);
                                        return C2AA.A02(c62552sP, listenableFutureA07, C26G.A01);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        i3 = 2044059503;
                                        C02M.A00(i3);
                                        throw th;
                                    }
                                default:
                                    FbUserSession fbUserSession4 = (FbUserSession) this.A00;
                                    Object obj2 = this.A02;
                                    int i7 = ((C36041h4) this.A01).A00;
                                    C02M.A05("getPHATContacts", 426338108);
                                    try {
                                        C473126d c473126dA003 = C36051h5.A00(c36051h5).A00("phat contacts");
                                        c473126dA003.A05 = C26W.A05;
                                        c473126dA003.A07 = true;
                                        c473126dA003.A08 = true;
                                        c473126dA003.A09 = true;
                                        c473126dA003.A01 = EnumC473326g.A08;
                                        c473126dA003.A0I = true;
                                        c473126dA003.A00 = i7;
                                        listenableFutureA07 = C36051h5.A06(fbUserSession4, c473126dA003, c36051h5);
                                        C02M.A00(-1853268976);
                                        c62552sP = new C62552sP((Function1) new C61882rI(2, c36051h5, obj2), 2);
                                        return C2AA.A02(c62552sP, listenableFutureA07, C26G.A01);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        i3 = 737138107;
                                        C02M.A00(i3);
                                        throw th;
                                    }
                            }
                        }
                    });
                } else {
                    listenableFutureA04 = listenableFutureA05;
                }
                if (enumSet.contains(EnumC36031h3.A0C)) {
                    listenableFutureA032 = A03(fbUserSession, this, map, 6);
                }
                if (enumSet.contains(EnumC36031h3.A02)) {
                    listenableFutureA033 = A03(fbUserSession, this, map, 7);
                }
                if (enumSet.contains(EnumC36031h3.A0F)) {
                    listenableFutureA08 = A08(new Supplier() { // from class: X.3V3
                        @Override // com.google.common.base.Supplier
                        public /* bridge */ /* synthetic */ Object get() {
                            C36171hI c36171hIA00;
                            int i3;
                            Cursor cursorA00;
                            C36051h5 c36051h5 = this;
                            FbUserSession fbUserSession2 = fbUserSession;
                            C02M.A05("getTopRtcContacts", -1165710542);
                            try {
                                FUO fuo = (FUO) AbstractC29061Hl.A05(c36051h5.A08.A00.A00, fbUserSession2, 99342);
                                EnumC36231hP enumC36231hP = EnumC36231hP.A0Q;
                                C36641i6 c36641i6 = (C36641i6) C273418w.A0D(((C36621i4) C273418w.A0D(fuo.A01)).A00);
                                ((C1CI) c36641i6.A00.get()).A09("MessagingContactsRankingStoreHelper must not be called on the main thread");
                                ImmutableList.Builder builder = ImmutableList.builder();
                                String strA03 = null;
                                try {
                                    SQLiteDatabase sQLiteDatabase = c36641i6.A03.get();
                                    strA03 = C36641i6.A03(sQLiteDatabase, enumC36231hP);
                                    cursorA00 = C36641i6.A00(sQLiteDatabase, enumC36231hP, null, null, C36671i9.A01);
                                } catch (Exception e) {
                                    C18N.A0I(c36641i6.A01).softReport("MessagingContactsRankingStoreHelper_exception_getting_ranked_fbids", e);
                                }
                                try {
                                    if (cursorA00.moveToFirst()) {
                                        do {
                                            builder.add((Object) AbstractC36691iB.A06.A01(cursorA00));
                                        } while (cursorA00.moveToNext());
                                    }
                                    cursorA00.close();
                                    ImmutableList immutableList = (ImmutableList) new BTR(builder.build(), strA03, 6).A00;
                                    if (immutableList.isEmpty()) {
                                        c36171hIA00 = C36171hI.A03;
                                        C24750yX.A0C(c36171hIA00);
                                        i3 = 1792214302;
                                    } else {
                                        C36721iF c36721iFA03 = UserKey.A03(immutableList);
                                        AnonymousClass649 anonymousClass649 = (AnonymousClass649) C273418w.A0D(c36051h5.A0G);
                                        C57082h2 c57082h2 = (C57082h2) C273418w.A0D(c36051h5.A0K);
                                        C24750yX.A0F(c36721iFA03);
                                        c36171hIA00 = AnonymousClass649.A00(fbUserSession2, AbstractC48232An.A00, anonymousClass649, enumC36231hP, null, c57082h2.A01(fbUserSession2, c36721iFA03));
                                        i3 = 1395139163;
                                    }
                                    C02M.A00(i3);
                                    return c36171hIA00;
                                } catch (Throwable th) {
                                    if (cursorA00 != null) {
                                        try {
                                            cursorA00.close();
                                        } catch (Throwable th2) {
                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                C02M.A00(1051425692);
                                throw th3;
                            }
                        }
                    });
                }
                if (enumSet.contains(EnumC36031h3.A03)) {
                    listenableFutureA034 = A03(fbUserSession, this, map, 8);
                }
                if (enumSet.contains(EnumC36031h3.A0B)) {
                    listenableFutureA035 = A03(fbUserSession, this, map, 0);
                }
                if (enumSet.contains(EnumC36031h3.A06)) {
                    listenableFutureA036 = A03(fbUserSession, this, map, 1);
                }
                if (enumSet.contains(EnumC36031h3.A07)) {
                    listenableFutureA037 = A03(fbUserSession, this, map, 2);
                }
                if (enumSet.contains(EnumC36031h3.A04)) {
                    final int i3 = 0;
                    c2acA04 = A04(new Supplier(fbUserSession, c36041h42, this, map, i3) { // from class: X.2vq

                        /* renamed from: $t */
                        public final int f272$t;
                        public final Object A00;
                        public final Object A01;
                        public final Object A02;
                        public final Object A03;

                        {
                            this.f272$t = i3;
                            this.A03 = this;
                            this.A00 = fbUserSession;
                            this.A02 = map;
                            this.A01 = c36041h42;
                        }

                        @Override // com.google.common.base.Supplier
                        public /* bridge */ /* synthetic */ Object get() throws Throwable {
                            Object obj;
                            int i32;
                            ListenableFuture listenableFutureA07;
                            int i4;
                            C62552sP c62552sP;
                            int i5 = this.f272$t;
                            C36051h5 c36051h5 = (C36051h5) this.A03;
                            switch (i5) {
                                case 0:
                                    FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                                    obj = this.A02;
                                    int i6 = ((C36041h4) this.A01).A00;
                                    C02M.A05("getBroadcastFlowTopThreads", 333130238);
                                    try {
                                        C473126d c473126dA00 = C36051h5.A00(c36051h5).A00("broadcast flow top threads");
                                        c473126dA00.A05 = C26W.A05;
                                        c473126dA00.A07 = true;
                                        c473126dA00.A08 = true;
                                        c473126dA00.A09 = true;
                                        c473126dA00.A01 = EnumC473326g.A02;
                                        c473126dA00.A0I = true;
                                        c473126dA00.A00 = i6;
                                        listenableFutureA07 = C36051h5.A06(fbUserSession2, c473126dA00, c36051h5);
                                        C02M.A00(-1258737932);
                                        i4 = 4;
                                        c62552sP = new C62552sP((Function1) new C29706Dwz(i4, obj, c36051h5), 2);
                                        return C2AA.A02(c62552sP, listenableFutureA07, C26G.A01);
                                    } catch (Throwable th) {
                                        th = th;
                                        i32 = -1323947058;
                                        C02M.A00(i32);
                                        throw th;
                                    }
                                case 1:
                                    FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                                    obj = this.A02;
                                    C02M.A05("getMsplitImportedContacts", -1461676761);
                                    try {
                                        C473126d c473126dA002 = C36051h5.A00(c36051h5).A00("msplit imported contacts");
                                        c473126dA002.A05 = C26W.A05;
                                        c473126dA002.A07 = true;
                                        c473126dA002.A09 = true;
                                        c473126dA002.A01 = EnumC473326g.A03;
                                        c473126dA002.A0I = true;
                                        c473126dA002.A0E = true;
                                        listenableFutureA07 = C36051h5.A07(fbUserSession3, c473126dA002, c36051h5);
                                        C02M.A00(-734941015);
                                        i4 = 7;
                                        c62552sP = new C62552sP((Function1) new C29706Dwz(i4, obj, c36051h5), 2);
                                        return C2AA.A02(c62552sP, listenableFutureA07, C26G.A01);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        i32 = 2044059503;
                                        C02M.A00(i32);
                                        throw th;
                                    }
                                default:
                                    FbUserSession fbUserSession4 = (FbUserSession) this.A00;
                                    Object obj2 = this.A02;
                                    int i7 = ((C36041h4) this.A01).A00;
                                    C02M.A05("getPHATContacts", 426338108);
                                    try {
                                        C473126d c473126dA003 = C36051h5.A00(c36051h5).A00("phat contacts");
                                        c473126dA003.A05 = C26W.A05;
                                        c473126dA003.A07 = true;
                                        c473126dA003.A08 = true;
                                        c473126dA003.A09 = true;
                                        c473126dA003.A01 = EnumC473326g.A08;
                                        c473126dA003.A0I = true;
                                        c473126dA003.A00 = i7;
                                        listenableFutureA07 = C36051h5.A06(fbUserSession4, c473126dA003, c36051h5);
                                        C02M.A00(-1853268976);
                                        c62552sP = new C62552sP((Function1) new C61882rI(2, c36051h5, obj2), 2);
                                        return C2AA.A02(c62552sP, listenableFutureA07, C26G.A01);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        i32 = 737138107;
                                        C02M.A00(i32);
                                        throw th;
                                    }
                            }
                        }
                    });
                }
                if (enumSet.contains(EnumC36031h3.A08)) {
                    c2acA042 = A04(new Supplier(fbUserSession, c36041h42, this, map, i) { // from class: X.2vq

                        /* renamed from: $t */
                        public final int f272$t;
                        public final Object A00;
                        public final Object A01;
                        public final Object A02;
                        public final Object A03;

                        {
                            this.f272$t = i;
                            this.A03 = this;
                            this.A00 = fbUserSession;
                            this.A02 = map;
                            this.A01 = c36041h42;
                        }

                        @Override // com.google.common.base.Supplier
                        public /* bridge */ /* synthetic */ Object get() throws Throwable {
                            Object obj;
                            int i32;
                            ListenableFuture listenableFutureA07;
                            int i4;
                            C62552sP c62552sP;
                            int i5 = this.f272$t;
                            C36051h5 c36051h5 = (C36051h5) this.A03;
                            switch (i5) {
                                case 0:
                                    FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                                    obj = this.A02;
                                    int i6 = ((C36041h4) this.A01).A00;
                                    C02M.A05("getBroadcastFlowTopThreads", 333130238);
                                    try {
                                        C473126d c473126dA00 = C36051h5.A00(c36051h5).A00("broadcast flow top threads");
                                        c473126dA00.A05 = C26W.A05;
                                        c473126dA00.A07 = true;
                                        c473126dA00.A08 = true;
                                        c473126dA00.A09 = true;
                                        c473126dA00.A01 = EnumC473326g.A02;
                                        c473126dA00.A0I = true;
                                        c473126dA00.A00 = i6;
                                        listenableFutureA07 = C36051h5.A06(fbUserSession2, c473126dA00, c36051h5);
                                        C02M.A00(-1258737932);
                                        i4 = 4;
                                        c62552sP = new C62552sP((Function1) new C29706Dwz(i4, obj, c36051h5), 2);
                                        return C2AA.A02(c62552sP, listenableFutureA07, C26G.A01);
                                    } catch (Throwable th) {
                                        th = th;
                                        i32 = -1323947058;
                                        C02M.A00(i32);
                                        throw th;
                                    }
                                case 1:
                                    FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                                    obj = this.A02;
                                    C02M.A05("getMsplitImportedContacts", -1461676761);
                                    try {
                                        C473126d c473126dA002 = C36051h5.A00(c36051h5).A00("msplit imported contacts");
                                        c473126dA002.A05 = C26W.A05;
                                        c473126dA002.A07 = true;
                                        c473126dA002.A09 = true;
                                        c473126dA002.A01 = EnumC473326g.A03;
                                        c473126dA002.A0I = true;
                                        c473126dA002.A0E = true;
                                        listenableFutureA07 = C36051h5.A07(fbUserSession3, c473126dA002, c36051h5);
                                        C02M.A00(-734941015);
                                        i4 = 7;
                                        c62552sP = new C62552sP((Function1) new C29706Dwz(i4, obj, c36051h5), 2);
                                        return C2AA.A02(c62552sP, listenableFutureA07, C26G.A01);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        i32 = 2044059503;
                                        C02M.A00(i32);
                                        throw th;
                                    }
                                default:
                                    FbUserSession fbUserSession4 = (FbUserSession) this.A00;
                                    Object obj2 = this.A02;
                                    int i7 = ((C36041h4) this.A01).A00;
                                    C02M.A05("getPHATContacts", 426338108);
                                    try {
                                        C473126d c473126dA003 = C36051h5.A00(c36051h5).A00("phat contacts");
                                        c473126dA003.A05 = C26W.A05;
                                        c473126dA003.A07 = true;
                                        c473126dA003.A08 = true;
                                        c473126dA003.A09 = true;
                                        c473126dA003.A01 = EnumC473326g.A08;
                                        c473126dA003.A0I = true;
                                        c473126dA003.A00 = i7;
                                        listenableFutureA07 = C36051h5.A06(fbUserSession4, c473126dA003, c36051h5);
                                        C02M.A00(-1853268976);
                                        c62552sP = new C62552sP((Function1) new C61882rI(2, c36051h5, obj2), 2);
                                        return C2AA.A02(c62552sP, listenableFutureA07, C26G.A01);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        i32 = 737138107;
                                        C02M.A00(i32);
                                        throw th;
                                    }
                            }
                        }
                    });
                }
                if (enumSet.contains(enumC36031h3)) {
                    listenableFutureA03 = A03(fbUserSession, this, map, 3);
                }
                if (enumSet.contains(EnumC36031h3.A09)) {
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325446115351015L)) {
                        C475127c c475127c = new C4AA() { // from class: X.27c
                            public final /* synthetic */ FbUserSession A00;
                            public final /* synthetic */ C36051h5 A01;

                            public C475127c(final FbUserSession fbUserSession2, final C36051h5 this) {
                                c36051h5 = this;
                                fbUserSession = fbUserSession2;
                            }

                            @Override // p000X.C4AA
                            public final ListenableFuture ADF() {
                                return C36051h5.A05(fbUserSession, c36051h5);
                            }
                        };
                        int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72624439526950528L);
                        if (iAxI == 0) {
                            c273418w = this.A0I;
                            executor = (ExecutorService) c273418w.A00.get();
                            listenableFutureA05 = C1E6.A0A(c475127c, executor);
                        } else {
                            if (iAxI == 1) {
                                c273418w = this.A0H;
                            } else if (iAxI != 2) {
                                if (iAxI == 3) {
                                    executor = (C4H7) C273418w.A0D(this.A0E);
                                    listenableFutureA05 = C1E6.A0A(c475127c, executor);
                                }
                                c273418w = this.A0I;
                            } else {
                                c273418w = this.A09;
                            }
                            executor = (ExecutorService) c273418w.A00.get();
                            listenableFutureA05 = C1E6.A0A(c475127c, executor);
                        }
                    } else {
                        listenableFutureA05 = A05(fbUserSession2, this);
                    }
                }
                listenableFuture = listenableFutureA037;
                listenableFutureA037 = listenableFutureA036;
                listenableFutureA036 = listenableFutureA035;
                listenableFutureA035 = listenableFutureA034;
                listenableFutureA034 = listenableFutureA08;
                listenableFutureA08 = listenableFutureA033;
                listenableFutureA033 = listenableFutureA032;
                listenableFutureA032 = listenableFutureA04;
            } else {
                listenableFuture = listenableFutureA05;
                listenableFutureA02 = listenableFutureA05;
            }
            C24750yX.A0E(listenableFutureA034);
            C1RC c1rcA01 = C1E6.A05(listenableFutureA038, listenableFutureA05, listenableFutureA03, listenableFutureA02, listenableFutureA032, listenableFutureA033, listenableFutureA08, listenableFutureA034, listenableFutureA035, listenableFutureA036, listenableFutureA037, listenableFuture, c2acA04, c2acA042, listenableFutureA082).A01(new Callable() { // from class: X.27h
                public final /* synthetic */ ListenableFuture A00;
                public final /* synthetic */ ListenableFuture A01;
                public final /* synthetic */ ListenableFuture A02;
                public final /* synthetic */ ListenableFuture A03;
                public final /* synthetic */ ListenableFuture A04;
                public final /* synthetic */ ListenableFuture A05;
                public final /* synthetic */ ListenableFuture A06;
                public final /* synthetic */ ListenableFuture A07;
                public final /* synthetic */ ListenableFuture A08;
                public final /* synthetic */ ListenableFuture A09;
                public final /* synthetic */ ListenableFuture A0A;
                public final /* synthetic */ ListenableFuture A0B;
                public final /* synthetic */ ListenableFuture A0D;
                public final /* synthetic */ ListenableFuture A0E;

                public CallableC475627h(ListenableFuture listenableFutureA052, ListenableFuture listenableFutureA039, ListenableFuture listenableFutureA022, ListenableFuture listenableFutureA0322, ListenableFuture listenableFutureA0332, ListenableFuture listenableFutureA083, ListenableFuture listenableFutureA0342, ListenableFuture listenableFutureA0352, ListenableFuture listenableFutureA0362, ListenableFuture listenableFutureA0372, ListenableFuture listenableFuture2, ListenableFuture c2acA043, ListenableFuture c2acA0422, ListenableFuture listenableFutureA0822) {
                    listenableFuture = listenableFutureA052;
                    listenableFuture = listenableFutureA039;
                    listenableFuture = listenableFutureA022;
                    listenableFuture = listenableFutureA0322;
                    listenableFuture = listenableFutureA0332;
                    listenableFuture = listenableFutureA083;
                    listenableFuture = listenableFutureA0342;
                    listenableFuture = listenableFutureA0352;
                    listenableFuture = listenableFutureA0362;
                    listenableFuture = listenableFutureA0372;
                    listenableFuture = listenableFuture2;
                    listenableFuture = c2acA043;
                    listenableFuture = c2acA0422;
                    listenableFuture = listenableFutureA0822;
                }

                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ Object call() {
                    ImmutableList immutableList = (ImmutableList) C1E6.A0B(listenableFuture);
                    C36171hI c36171hI = (C36171hI) C1E6.A0B(listenableFuture);
                    ImmutableList immutableList2 = (ImmutableList) C1E6.A0B(listenableFuture);
                    ImmutableList immutableList3 = (ImmutableList) C1E6.A0B(listenableFuture);
                    ImmutableList immutableList4 = (ImmutableList) C1E6.A0B(listenableFuture);
                    ImmutableList immutableList5 = (ImmutableList) C1E6.A0B(listenableFuture);
                    ImmutableList immutableList6 = (ImmutableList) C1E6.A0B(listenableFuture);
                    C36171hI c36171hI2 = (C36171hI) C1E6.A0B(listenableFuture);
                    ImmutableList immutableList7 = (ImmutableList) C1E6.A0B(listenableFuture);
                    ImmutableList immutableList8 = (ImmutableList) C1E6.A0B(listenableFuture);
                    ImmutableList immutableList9 = (ImmutableList) C1E6.A0B(listenableFuture);
                    ImmutableList immutableList10 = (ImmutableList) C1E6.A0B(listenableFuture);
                    ImmutableList immutableList11 = (ImmutableList) C1E6.A0B(listenableFuture);
                    ImmutableList immutableList12 = (ImmutableList) C1E6.A0B(listenableFuture);
                    Object objA0B = C1E6.A0B(listenableFuture);
                    C24750yX.A0C(objA0B);
                    return new C36061h6(c36171hI, c36171hI2, immutableList, immutableList2, immutableList3, immutableList4, immutableList5, immutableList6, immutableList7, immutableList8, immutableList9, immutableList10, immutableList11, immutableList12, ((Boolean) objA0B).booleanValue());
                }
            }, C26G.A01);
            C02M.A00(652918167);
            C4G2 c4g22 = this.A01;
            if (c4g22 != null) {
                c4g22.CD3(c1rcA01, null);
            }
            C63042tE c63042tE = new C63042tE(this, 1);
            C1E6.A0E(c63042tE, c1rcA01, this.A06 ? C1E5.A01 : this.A0L);
            this.A00 = new C475727j(c63042tE, c1rcA01);
        } catch (Throwable th) {
            C02M.A00(-1736837792);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x011b A[Catch: all -> 0x017a, TRY_LEAVE, TryCatch #2 {all -> 0x017a, blocks: (B:68:0x0008, B:70:0x0019, B:73:0x0026, B:74:0x002c, B:77:0x0032, B:79:0x0036, B:81:0x003a, B:83:0x003e, B:84:0x0042, B:86:0x0073, B:118:0x0170, B:114:0x015d, B:91:0x00b3, B:88:0x0081, B:89:0x00ac, B:90:0x00af, B:92:0x00b4, B:100:0x0100, B:102:0x0106, B:104:0x011b, B:103:0x0113, B:93:0x00b8, B:99:0x00fb, B:94:0x00c0, B:95:0x00c8, B:96:0x00d0, B:97:0x00de, B:98:0x00ee, B:87:0x007c, B:105:0x0125, B:107:0x012b, B:108:0x0139, B:110:0x0143, B:112:0x0150), top: B:124:0x0008, inners: #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0106 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0032 A[Catch: all -> 0x017a, TRY_ENTER, TryCatch #2 {all -> 0x017a, blocks: (B:68:0x0008, B:70:0x0019, B:73:0x0026, B:74:0x002c, B:77:0x0032, B:79:0x0036, B:81:0x003a, B:83:0x003e, B:84:0x0042, B:86:0x0073, B:118:0x0170, B:114:0x015d, B:91:0x00b3, B:88:0x0081, B:89:0x00ac, B:90:0x00af, B:92:0x00b4, B:100:0x0100, B:102:0x0106, B:104:0x011b, B:103:0x0113, B:93:0x00b8, B:99:0x00fb, B:94:0x00c0, B:95:0x00c8, B:96:0x00d0, B:97:0x00de, B:98:0x00ee, B:87:0x007c, B:105:0x0125, B:107:0x012b, B:108:0x0139, B:110:0x0143, B:112:0x0150), top: B:124:0x0008, inners: #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x007c A[Catch: all -> 0x017a, TryCatch #2 {all -> 0x017a, blocks: (B:68:0x0008, B:70:0x0019, B:73:0x0026, B:74:0x002c, B:77:0x0032, B:79:0x0036, B:81:0x003a, B:83:0x003e, B:84:0x0042, B:86:0x0073, B:118:0x0170, B:114:0x015d, B:91:0x00b3, B:88:0x0081, B:89:0x00ac, B:90:0x00af, B:92:0x00b4, B:100:0x0100, B:102:0x0106, B:104:0x011b, B:103:0x0113, B:93:0x00b8, B:99:0x00fb, B:94:0x00c0, B:95:0x00c8, B:96:0x00d0, B:97:0x00de, B:98:0x00ee, B:87:0x007c, B:105:0x0125, B:107:0x012b, B:108:0x0139, B:110:0x0143, B:112:0x0150), top: B:124:0x0008, inners: #3, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0B(final FbUserSession fbUserSession) {
        Executor executor;
        Runnable c26e;
        int i;
        int i2;
        C4G2 c4g2;
        C02M.A05("ContactsLoader.startLoadForCloseConnections", 606604789);
        try {
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342964550051187L)) {
                if (this.isLoading.get()) {
                    i2 = 1384321059;
                } else {
                    this.isLoading.set(true);
                    if (this.A02 != null) {
                    }
                }
            } else {
                if (this.A02 != null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C36061h6 c36061h6 = this.A03;
                if (c36061h6 != null && c36061h6 != C36061h6.A0F && (c4g2 = this.A01) != null) {
                    c4g2.CHR(null, c36061h6);
                }
                HashMap map = new HashMap();
                C02M.A05("getSpecificUsersWithUrgentLoad", 1518830085);
                SettableFuture settableFuture = new SettableFuture();
                C62602sU c62602sU = new C62602sU(this, 0);
                C1E5 c1e5 = C1E5.A01;
                C1E6.A0E(c62602sU, settableFuture, c1e5);
                final C36071h7 c36071h7 = (C36071h7) this.A0J.A00.get();
                SettableFuture settableFuture2 = new SettableFuture();
                ImmutableList immutableList = c36071h7.A00;
                if (immutableList == null) {
                    settableFuture2.set(ImmutableList.m410of());
                } else {
                    final C36721iF c36721iFA03 = UserKey.A03(immutableList);
                    final SettableFuture settableFuture3 = new SettableFuture();
                    switch (C26C.A00((int) ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c36071h7.A05.A00.get())).AxI(72624439527409281L)).intValue()) {
                        case 0:
                        case 4:
                            C36071h7.A03(fbUserSession, c36071h7, settableFuture3, c36721iFA03);
                            if (!settableFuture3.isDone()) {
                                settableFuture3.addListener(new Runnable() { // from class: X.26F
                                    public static final String __redex_internal_original_name = "SpecificUsersInboxTrayUrgentLoader$fetchUsersWithUrgentLoad$1";
                                    public final /* synthetic */ FbUserSession A00;
                                    public final /* synthetic */ C36071h7 A01;
                                    public final /* synthetic */ SettableFuture A02;
                                    public final /* synthetic */ SettableFuture A03;
                                    public final /* synthetic */ Collection A04;

                                    public C26F(final FbUserSession fbUserSession2, final C36071h7 c36071h72, final SettableFuture settableFuture32, SettableFuture settableFuture22, final Collection c36721iFA032) {
                                        settableFuture = settableFuture32;
                                        c36071h7 = c36071h72;
                                        fbUserSession = fbUserSession2;
                                        collection = c36721iFA032;
                                        settableFuture = settableFuture22;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        try {
                                            ImmutableList immutableList2 = (ImmutableList) settableFuture.get();
                                            C36071h7 c36071h72 = c36071h7;
                                            FbUserSession fbUserSession2 = fbUserSession;
                                            if (immutableList2 == null) {
                                                C24750yX.A08();
                                                throw C0RU.createAndThrow();
                                            }
                                            C36071h7.A02(fbUserSession2, c36071h72, immutableList2, settableFuture, collection);
                                        } catch (Exception unused) {
                                            settableFuture.set(ImmutableList.m410of());
                                        }
                                    }
                                }, C26G.A01);
                                break;
                            } else {
                                try {
                                    ImmutableList immutableList2 = (ImmutableList) settableFuture32.get();
                                    C24750yX.A0F(immutableList2);
                                    C36071h7.A02(fbUserSession2, c36071h72, immutableList2, settableFuture22, c36721iFA032);
                                    break;
                                } catch (Exception unused) {
                                    settableFuture22.set(ImmutableList.m410of());
                                    break;
                                }
                            }
                        case 1:
                            executor = (C4H7) C273418w.A0D(c36071h72.A02);
                            c26e = new Runnable() { // from class: X.3Za
                                public static final String __redex_internal_original_name = "SpecificUsersInboxTrayUrgentLoader$loadUsersFromDbWithUrgentLoad$4";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C36071h7 c36071h72 = c36071h72;
                                    C36071h7.A03(fbUserSession2, c36071h72, settableFuture32, c36721iFA032);
                                }
                            };
                            executor.execute(c26e);
                            if (!settableFuture32.isDone()) {
                            }
                            break;
                        case 2:
                            executor = (AnonymousClass469) c36071h72.A04.A00.get();
                            c26e = new Runnable() { // from class: X.26E
                                public static final String __redex_internal_original_name = "SpecificUsersInboxTrayUrgentLoader$loadUsersFromDbWithUrgentLoad$5";
                                public final /* synthetic */ FbUserSession A00;
                                public final /* synthetic */ C36071h7 A01;
                                public final /* synthetic */ SettableFuture A02;
                                public final /* synthetic */ Collection A03;

                                public C26E(final FbUserSession fbUserSession2, final C36071h7 c36071h72, final SettableFuture settableFuture32, final Collection c36721iFA032) {
                                    c36071h7 = c36071h72;
                                    fbUserSession = fbUserSession2;
                                    collection = c36721iFA032;
                                    settableFuture = settableFuture32;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C36071h7 c36071h72 = c36071h7;
                                    C36071h7.A03(fbUserSession, c36071h72, settableFuture, collection);
                                }
                            };
                            executor.execute(c26e);
                            if (!settableFuture32.isDone()) {
                            }
                            break;
                        case 3:
                            executor = (AnonymousClass469) C273418w.A0D(c36071h72.A01);
                            c26e = new Runnable() { // from class: X.3Zb
                                public static final String __redex_internal_original_name = "SpecificUsersInboxTrayUrgentLoader$loadUsersFromDbWithUrgentLoad$6";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C36071h7 c36071h72 = c36071h72;
                                    C36071h7.A03(fbUserSession2, c36071h72, settableFuture32, c36721iFA032);
                                }
                            };
                            executor.execute(c26e);
                            if (!settableFuture32.isDone()) {
                            }
                            break;
                        case 5:
                            executor = c36071h72.A06;
                            c26e = new Runnable() { // from class: X.3ZX
                                public static final String __redex_internal_original_name = "SpecificUsersInboxTrayUrgentLoader$loadUsersFromDbWithUrgentLoad$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C36071h7 c36071h72 = c36071h72;
                                    C36071h7.A03(fbUserSession2, c36071h72, settableFuture32, c36721iFA032);
                                }
                            };
                            executor.execute(c26e);
                            if (!settableFuture32.isDone()) {
                            }
                            break;
                        case 6:
                            executor = c36071h72.A07;
                            c26e = new Runnable() { // from class: X.3ZY
                                public static final String __redex_internal_original_name = "SpecificUsersInboxTrayUrgentLoader$loadUsersFromDbWithUrgentLoad$2";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C36071h7 c36071h72 = c36071h72;
                                    C36071h7.A03(fbUserSession2, c36071h72, settableFuture32, c36721iFA032);
                                }
                            };
                            executor.execute(c26e);
                            if (!settableFuture32.isDone()) {
                            }
                            break;
                        case 7:
                            executor = c36071h72.A08;
                            c26e = new Runnable() { // from class: X.3ZZ
                                public static final String __redex_internal_original_name = "SpecificUsersInboxTrayUrgentLoader$loadUsersFromDbWithUrgentLoad$3";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C36071h7 c36071h72 = c36071h72;
                                    C36071h7.A03(fbUserSession2, c36071h72, settableFuture32, c36721iFA032);
                                }
                            };
                            executor.execute(c26e);
                            if (!settableFuture32.isDone()) {
                            }
                            break;
                        default:
                            throw C18N.A16();
                    }
                }
                try {
                    try {
                        if (settableFuture22.isDone()) {
                            A09(A01(this, (ImmutableList) settableFuture22.get(), map), settableFuture);
                        } else {
                            C1E6.A0E(new C4LW() { // from class: X.26H
                                public final /* synthetic */ FbUserSession A00;
                                public final /* synthetic */ C36051h5 A01;
                                public final /* synthetic */ SettableFuture A02;
                                public final /* synthetic */ Map A03;

                                public C26H(final FbUserSession fbUserSession2, C36051h5 this, SettableFuture settableFuture4, Map map2) {
                                    c36051h5 = this;
                                    fbUserSession = fbUserSession2;
                                    map = map2;
                                    settableFuture = settableFuture4;
                                }

                                @Override // p000X.C4LW
                                public void onFailure(Throwable th) {
                                    settableFuture.set(C36061h6.A0F);
                                }

                                @Override // p000X.C4LW
                                public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                                    C36051h5.A09(C36051h5.A01(c36051h5, (ImmutableList) obj, map), settableFuture);
                                }
                            }, settableFuture22, c1e5);
                        }
                        i = 458149852;
                    } catch (InterruptedException e) {
                        PRELoggingEvent.A01(e);
                        e.getMessage();
                        settableFuture4.set(C36061h6.A0F);
                        i = -624448195;
                    } catch (ExecutionException e2) {
                        PRELoggingEvent.A01(e2);
                        e2.getMessage();
                        settableFuture4.set(C36061h6.A0F);
                        i = -2136182977;
                    }
                    C02M.A00(i);
                    i2 = 1484132195;
                } catch (Throwable th) {
                    C02M.A00(-1659210487);
                    throw th;
                }
            }
            C02M.A00(i2);
        } catch (Throwable th2) {
            C02M.A00(-1195674577);
            throw th2;
        }
    }

    public final void A0C(ImmutableList immutableList) {
        ((C36071h7) this.A0J.A00.get()).A00 = immutableList;
    }

    @Override // p000X.C4EX
    public void AEA() {
        C475727j c475727j = this.A00;
        if (c475727j != null) {
            c475727j.A00(false);
            this.A00 = null;
        }
        C36061h6 c36061h6 = this.A03;
        if (c36061h6 == null || !c36061h6.A0A) {
            return;
        }
        this.A03 = C36061h6.A0F;
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        this.A01 = c4g2;
    }

    @Override // p000X.C4EX
    public /* bridge */ /* synthetic */ void DCN(Object obj) {
        throw C0RU.createAndThrow();
    }
}
