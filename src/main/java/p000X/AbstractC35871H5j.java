package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.business.search.model.PlatformSearchData;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.SearchUserParams;
import com.facebook.messaging.service.model.SearchUserResult;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserFbidIdentifier;
import com.facebook.user.model.UserIdentifier;
import com.facebook.user.profilepic.PicSquare;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.collect.SingletonImmutableSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutionException;
import redex.C$StoreFenceHelper;

/* renamed from: X.H5j, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC35871H5j implements HQQ {
    public int A00;
    public Handler A01;
    public Handler A02;
    public C1BC A03;
    public Integer A04;
    public Object A05;
    public int A06;

    public static C34381GKv A02(C34040G1i c34040G1i, ImmutableList immutableList, CharSequence charSequence) {
        c34040G1i.A00 = immutableList.size();
        return C34381GKv.A00(immutableList, charSequence);
    }

    public static AbstractC88604Ay A03(EY3 ey3, GT2 gt2, ImmutableSet immutableSet, String str) {
        return AbstractC88604Ay.A01(gt2.A07(ey3.A01, immutableSet, str, -1)).A03(ey3.A07);
    }

    public static void A04(HMN hmn, ImmutableList.Builder builder, Object obj, int i) {
        InterfaceC36419HRz interfaceC36419HRzAJL = hmn.AJL(new C34793GfQ(i), obj);
        if (interfaceC36419HRzAJL != null) {
            builder.add((Object) interfaceC36419HRzAJL);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0841  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0845 A[Catch: RuntimeException -> 0x08a8, all -> 0x08bf, PHI: r3
      0x0845: PHI (r3v57 java.lang.String) = (r3v50 java.lang.String), (r3v59 java.lang.String) binds: [B:360:0x083f, B:362:0x0843] A[DONT_GENERATE, DONT_INLINE], TryCatch #11 {RuntimeException -> 0x08a8, blocks: (B:344:0x0812, B:346:0x0818, B:351:0x0825, B:359:0x083b, B:363:0x0845, B:365:0x084b, B:366:0x0883, B:367:0x0893), top: B:560:0x0812, outer: #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0893 A[Catch: RuntimeException -> 0x08a8, all -> 0x08bf, TryCatch #11 {RuntimeException -> 0x08a8, blocks: (B:344:0x0812, B:346:0x0818, B:351:0x0825, B:359:0x083b, B:363:0x0845, B:365:0x084b, B:366:0x0883, B:367:0x0893), top: B:560:0x0812, outer: #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:395:0x08f9  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0906  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0959  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0a44  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x0c36  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x0c3e  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0c53 A[PHI: r1
      0x0c53: PHI (r1v24 X.G1i) = (r1v1 X.G1i), (r1v6 X.G1i), (r1v14 X.G1i), (r1v26 X.G1i), (r1v26 X.G1i) binds: [B:537:0x0c3c, B:397:0x0904, B:316:0x06e7, B:103:0x0215, B:105:0x021b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:548:0x03e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:558:0x06e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:568:0x0961 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0184 A[PHI: r7
      0x0184: PHI (r7v27 java.lang.String) = (r7v26 java.lang.String), (r7v29 java.lang.String) binds: [B:50:0x0157, B:67:0x0182] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C34040G1i A05(CharSequence charSequence) throws Throwable {
        C34040G1i c34040G1i;
        String strA0o;
        int size;
        String string;
        C34381GKv c34381GKvA00;
        C34040G1i c34040G1i2;
        int i;
        int i2;
        String strA0o2;
        ImmutableList immutableListM410of;
        ImmutableList immutableListA05;
        String string2;
        String strA0o3;
        String string3;
        int i3;
        String strA0o4;
        ImmutableList immutableListA0c;
        C58462jc c58462jcA0K;
        C58462jc c58462jcA0K2;
        String string4;
        int i4;
        String strA0o5;
        ImmutableList immutableListM410of2;
        ImmutableList immutableListBuild;
        C34794GfR c34794GfR;
        EFP efp;
        String string5;
        String strA0o6;
        User userA0Y;
        C58462jc c58462jcA0K3;
        C58462jc c58462jcA0K4;
        String string6;
        String strA0o7;
        UserFbidIdentifier userFbidIdentifier;
        if (this instanceof EY0) {
            EY0 ey0 = (EY0) this;
            c34040G1i2 = new C34040G1i();
            C02M.A05("ContactPickerWorkplaceBotsFilter.Filtering", 2102791686);
            try {
                if (charSequence != null) {
                    try {
                        try {
                            try {
                                String string7 = charSequence.toString();
                                if (string7 != null) {
                                    int length = string7.length() - 1;
                                    int i5 = 0;
                                    boolean z = false;
                                    while (i5 <= length) {
                                        int i6 = length;
                                        if (!z) {
                                            i6 = i5;
                                        }
                                        boolean zA1Z = ECH.A1Z(ECI.A05(string7, i6));
                                        if (z) {
                                            if (!zA1Z) {
                                                break;
                                            }
                                            length--;
                                        } else if (zA1Z) {
                                            i5++;
                                        } else {
                                            z = true;
                                        }
                                    }
                                    String strA0o8 = AbstractC93754aD.A0o(length, i5, string7);
                                    if (strA0o8 == null) {
                                        strA0o8 = "";
                                    }
                                    if (strA0o8.length() == 0) {
                                        c34040G1i2.A01 = new C34381GKv(null, charSequence, C0RG.A01);
                                        c34040G1i2.A00 = -1;
                                    } else {
                                        ImmutableList.Builder builder = ImmutableList.builder();
                                        String str = ((FFw) ey0).A02;
                                        if (str != null) {
                                            G3P g3p = (G3P) C273418w.A0D(ey0.A02);
                                            FbUserSession fbUserSession = ey0.A01;
                                            C64352vo c64352voA00 = C64352vo.A00(81);
                                            c64352voA00.A08("search_query", strA0o8);
                                            c64352voA00.A04(ImmutableList.m411of((Object) "page"), "entity_types");
                                            c64352voA00.A04(ImmutableList.m411of((Object) "WORKPLACE_BOT"), "page_category");
                                            c64352voA00.A08("session_id", str);
                                            g3p.A03.A02(c64352voA00);
                                            C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
                                            g3p.A02.A00(fbUserSession, c84793wtA00);
                                            ECI.A1J(c84793wtA00);
                                            AbstractC93734aB.A1N(c84793wtA00, 2971616476299527L);
                                            g3p.A01.get();
                                            C1OB c1obA02 = C1O9.A02(fbUserSession);
                                            AbstractC93734aB.A1N(c84793wtA00, 2971616476299527L);
                                            C4GG c4ggA0e = C18N.A0e((ImmutableList) ECI.A0o(g3p.A00, new C30351EJj(g3p, fbUserSession, 7), c1obA02.A06(c84793wtA00)).get());
                                            while (c4ggA0e.hasNext()) {
                                                User userA0Z = C18N.A0Z(c4ggA0e);
                                                UserIdentifier userIdentifier = userA0Z.A0l;
                                                if ((userIdentifier instanceof UserFbidIdentifier) && (userFbidIdentifier = (UserFbidIdentifier) userIdentifier) != null && !ey0.A08(userFbidIdentifier)) {
                                                    A04(((FFw) ey0).A00, builder, userA0Z, 3);
                                                }
                                            }
                                        }
                                        c34040G1i2.A01 = A02(c34040G1i2, builder.build(), charSequence);
                                    }
                                    i2 = -2070050396;
                                }
                            } catch (ExecutionException e) {
                                C18960nH.A0I("ContactPickerWorkplaceBotsFilter", "Exception during filtering bots", e);
                                c34040G1i2.A01 = new C34381GKv(null, charSequence, C0RG.A0C);
                                c34040G1i2.A00 = 0;
                                i2 = 774909359;
                            }
                        } catch (InterruptedException e2) {
                            C18960nH.A0I("ContactPickerWorkplaceBotsFilter", "Exception during filtering bots", e2);
                            c34040G1i2.A01 = new C34381GKv(null, charSequence, C0RG.A0C);
                            c34040G1i2.A00 = 0;
                            i2 = -869283149;
                        }
                    } catch (RuntimeException e3) {
                        C18960nH.A0I("ContactPickerWorkplaceBotsFilter", "Exception during filtering bots", e3);
                        c34040G1i2.A01 = new C34381GKv(null, charSequence, C0RG.A0C);
                        c34040G1i2.A00 = 0;
                        i2 = -914361625;
                    }
                }
                C02M.A00(i2);
                return c34040G1i2;
            } catch (Throwable th) {
                th = th;
                i = -81623858;
                C02M.A00(i);
                throw th;
            }
        }
        if (!(this instanceof EXz)) {
            if (this instanceof EXy) {
                EXy eXy = (EXy) this;
                if (charSequence == null || (string6 = charSequence.toString()) == null) {
                    strA0o6 = null;
                } else {
                    int iA01 = ECH.A01(string6);
                    int i7 = 0;
                    boolean z2 = false;
                    while (i7 <= iA01) {
                        int i8 = iA01;
                        if (!z2) {
                            i8 = i7;
                        }
                        boolean zA1K = AbstractC93764aE.A1K(string6, i8);
                        if (z2) {
                            if (!zA1K) {
                                break;
                            }
                            iA01--;
                        } else if (zA1K) {
                            i7++;
                        } else {
                            z2 = true;
                        }
                    }
                    strA0o6 = AbstractC93754aD.A0o(iA01, i7, string6);
                }
                c34040G1i = new C34040G1i();
                if (strA0o6 != null && strA0o6.length() != 0) {
                    try {
                        C32774FbP c32774FbP = (C32774FbP) C273418w.A0D(eXy.A02);
                        FbUserSession fbUserSession2 = eXy.A01;
                        String str2 = ((FFw) eXy).A02;
                        C24750yX.A0G(fbUserSession2, 0);
                        C273418w.A07(c32774FbP.A01).A00();
                        C64352vo c64352voA002 = C64352vo.A00(37);
                        c64352voA002.A07("results_limit", 6);
                        c64352voA002.A08("name_search_string", strA0o6);
                        c64352voA002.A06("include_full_user_info", true);
                        c64352voA002.A08("session_id", str2);
                        ((EEH) C273418w.A0D(c32774FbP.A02)).A01(c64352voA002);
                        C84793wt c84793wtA002 = C84793wt.A00(c64352voA002);
                        c84793wtA002.A0C(600L);
                        c84793wtA002.A0B(600L);
                        ((G8X) C273418w.A0D(c32774FbP.A05)).A00(fbUserSession2, c84793wtA002);
                        C273418w.A0G(c32774FbP.A03);
                        C58462jc c58462jc = (C58462jc) ECG.A0u(AbstractC93744aC.A0T(fbUserSession2, c84793wtA002));
                        ImmutableList immutableListM410of3 = (c58462jc == null || (c58462jcA0K3 = C18N.A0K(c58462jc, 269348155, -1768078100)) == null || (c58462jcA0K4 = C18N.A0K(c58462jcA0K3, 1252597855, -1772396098)) == null) ? ImmutableList.m410of() : c58462jcA0K4.A0b(-2140148591, C58462jc.class);
                        C24750yX.A0C(immutableListM410of3);
                        ImmutableList.Builder builder2 = ImmutableList.builder();
                        C4GG c4ggA0e2 = C18N.A0e(immutableListM410of3);
                        while (c4ggA0e2.hasNext()) {
                            C58462jc c58462jcA0S = ECF.A0S(c4ggA0e2);
                            C273418w.A0G(c32774FbP.A04);
                            C31679Eqg c31679Eqg = (C31679Eqg) c58462jcA0S.A0T(C31679Eqg.class, -481519439);
                            if (c31679Eqg == null) {
                                throw AnonymousClass001.A0O();
                            }
                            builder2.add((Object) GEW.A00(c31679Eqg));
                        }
                        ImmutableList immutableListA01 = C1C4.A01(builder2);
                        ImmutableList.Builder builder3 = ImmutableList.builder();
                        if (!immutableListA01.isEmpty() && (userA0Y = C18P.A0Y()) != null) {
                            long jA09 = AbstractC93734aB.A09(userA0Y.A0n.f3830id);
                            HashSet hashSetA0x = AnonymousClass001.A0x();
                            C4GG c4ggA0e3 = C18N.A0e(immutableListA01);
                            while (c4ggA0e3.hasNext()) {
                                PlatformSearchData platformSearchData = (PlatformSearchData) c4ggA0e3.next();
                                if (platformSearchData instanceof PlatformSearchUserData) {
                                    String str3 = ((PlatformSearchUserData) platformSearchData).A05;
                                    if (ECF.A0p(ThreadKey.A0N(Long.parseLong(str3), jA09), AbstractC29061Hl.A06(fbUserSession2, 16671)) != null) {
                                        hashSetA0x.add(str3);
                                    }
                                }
                            }
                            if (hashSetA0x.size() != immutableListA01.size()) {
                                ImmutableList.Builder builder4 = ImmutableList.builder();
                                ImmutableList.Builder builder5 = ImmutableList.builder();
                                C4GG c4ggA0e4 = C18N.A0e(immutableListA01);
                                while (c4ggA0e4.hasNext()) {
                                    PlatformSearchData platformSearchData2 = (PlatformSearchData) c4ggA0e4.next();
                                    if ((platformSearchData2 instanceof PlatformSearchUserData) && hashSetA0x.contains(((PlatformSearchUserData) platformSearchData2).A05)) {
                                        builder4.add((Object) platformSearchData2);
                                    } else {
                                        builder5.add((Object) platformSearchData2);
                                    }
                                }
                                immutableListA01 = ECH.A0n(builder4.build(), builder5.build());
                                C24750yX.A0C(immutableListA01);
                            }
                        }
                        C4GG c4ggA0e5 = C18N.A0e(immutableListA01);
                        while (c4ggA0e5.hasNext()) {
                            A04(((FFw) eXy).A00, builder3, (PlatformSearchData) c4ggA0e5.next(), 1);
                        }
                        c34040G1i.A01 = A02(c34040G1i, builder3.build(), charSequence);
                        return c34040G1i;
                    } catch (Exception unused) {
                        c34040G1i.A00 = 0;
                        c34381GKvA00 = new C34381GKv(null, charSequence, C0RG.A0C);
                        c34040G1i.A01 = c34381GKvA00;
                        return c34040G1i;
                    }
                }
                c34040G1i.A01 = new C34381GKv(null, charSequence, C0RG.A01);
                size = -1;
                c34040G1i.A00 = size;
                return c34040G1i;
            }
            if (this instanceof EY1) {
                EY1 ey1 = (EY1) this;
                c34040G1i = new C34040G1i();
                size = 0;
                if (charSequence == null || (string5 = charSequence.toString()) == null) {
                    strA0o5 = "";
                    if (strA0o5.length() != 0) {
                        try {
                            GK7 gk7 = ey1.A08;
                            String str4 = ((FFw) ey1).A02;
                            ImmutableList immutableListM410of4 = ImmutableList.m410of();
                            RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
                            C32814Fca c32814Fca = new C32814Fca();
                            c32814Fca.A06 = strA0o5;
                            c32814Fca.A02 = gk7;
                            c32814Fca.A01 = 20;
                            c32814Fca.A00 = 6;
                            c32814Fca.A08 = str4;
                            c32814Fca.A03 = immutableListM410of4;
                            c32814Fca.A07 = "UNIVERSAL_ALL";
                            c32814Fca.A04 = regularImmutableSet;
                            c32814Fca.A05 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            immutableListM410of2 = (ImmutableList) ey1.A07.A00(c32814Fca).get();
                        } catch (Exception e4) {
                            C18960nH.A0I("ContactPickerServerBlendedSearchFilter", "Exception during filtering", e4);
                            immutableListM410of2 = ImmutableList.m410of();
                        }
                        if (immutableListM410of2.isEmpty()) {
                            c34040G1i.A00 = 0;
                            c34381GKvA00 = new C34381GKv(null, charSequence, C0RG.A01);
                        } else {
                            if (ey1.A06 != null) {
                                C4GG c4ggA0e6 = C18N.A0e(immutableListM410of2);
                                while (c4ggA0e6.hasNext()) {
                                    Object obj = ((G48) c4ggA0e6.next()).A02;
                                    if (obj != null && (efp = ey1.A06) != null) {
                                        synchronized (efp.A03) {
                                            LinkedHashMap linkedHashMap = efp.A04;
                                            if (linkedHashMap.size() < 10000) {
                                                HQC hqc = efp.A00;
                                                String strAd4 = hqc.Ad4(obj);
                                                if (strAd4 == null) {
                                                    C18960nH.A0E("QueryCache", "Result has no cache key, ignoring");
                                                } else if (!linkedHashMap.containsKey(strAd4)) {
                                                    Object objBNz = hqc.BNz(obj);
                                                    if (objBNz == null) {
                                                        C18960nH.A0E("QueryCache", "Result could not create a view model, ignoring");
                                                    } else {
                                                        linkedHashMap.put(strAd4, new G46(efp, hqc.B2N(obj), obj, objBNz, strAd4));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (immutableListM410of2.isEmpty()) {
                                immutableListBuild = ImmutableList.m410of();
                            } else {
                                ImmutableList.Builder builder6 = ImmutableList.builder();
                                C4GG c4ggA0e7 = C18N.A0e(immutableListM410of2);
                                String str5 = null;
                                while (c4ggA0e7.hasNext()) {
                                    G48 g48 = (G48) c4ggA0e7.next();
                                    String str6 = g48.A04;
                                    if (str6 != null && !C24750yX.areEqual(str5, str6)) {
                                        builder6.add((Object) new C34806Gfd(str6, g48.A03));
                                    }
                                    Object obj2 = g48.A02;
                                    if (obj2 != null) {
                                        if (obj2 instanceof User) {
                                            Integer num = ((User) obj2).A10;
                                            if (num == null) {
                                                c34794GfR = ey1.A03;
                                            } else {
                                                int iIntValue = num.intValue();
                                                if (iIntValue == 1) {
                                                    c34794GfR = ey1.A01;
                                                } else if (iIntValue == 2) {
                                                    c34794GfR = ey1.A05;
                                                }
                                            }
                                        } else if (obj2 instanceof ThreadSummary) {
                                            c34794GfR = ey1.A02;
                                        } else if (obj2 instanceof PlatformSearchUserData) {
                                            c34794GfR = ey1.A04;
                                        }
                                        if (c34794GfR != null) {
                                            if (str6 != null) {
                                                C35297Gpf c35297Gpf = new C35297Gpf();
                                                c35297Gpf.A00 = str6;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                c34794GfR = new C34794GfR(c34794GfR.A00, c35297Gpf);
                                            }
                                            InterfaceC36419HRz interfaceC36419HRzAJL = ((FFw) ey1).A00.AJL(c34794GfR, obj2);
                                            if (interfaceC36419HRzAJL != null) {
                                                builder6.add((Object) interfaceC36419HRzAJL);
                                            }
                                        }
                                    }
                                    str5 = str6;
                                }
                                immutableListBuild = builder6.build();
                            }
                            C24750yX.A0C(immutableListBuild);
                            c34381GKvA00 = A02(c34040G1i, immutableListBuild, charSequence);
                        }
                    }
                    c34040G1i.A01 = new C34381GKv(null, charSequence, C0RG.A01);
                } else {
                    int iA012 = ECH.A01(string5);
                    int i9 = 0;
                    boolean z3 = false;
                    while (i9 <= iA012) {
                        int i10 = iA012;
                        if (!z3) {
                            i10 = i9;
                        }
                        boolean zA1K2 = AbstractC93764aE.A1K(string5, i10);
                        if (z3) {
                            if (!zA1K2) {
                                break;
                            }
                            iA012--;
                        } else if (zA1K2) {
                            i9++;
                        } else {
                            z3 = true;
                        }
                    }
                    strA0o5 = AbstractC93754aD.A0o(iA012, i9, string5);
                    if (strA0o5 == null) {
                    }
                    if (strA0o5.length() != 0) {
                    }
                    c34040G1i.A01 = new C34381GKv(null, charSequence, C0RG.A01);
                }
            } else {
                if (this instanceof EY7) {
                    EY7 ey7 = (EY7) this;
                    c34040G1i2 = new C34040G1i();
                    C02M.A05("ContactPickerNonFriendUsersFilter.Filtering", -17265841);
                    if (charSequence != null) {
                        try {
                            try {
                                String string8 = charSequence.toString();
                                if (string8 != null) {
                                    int iA013 = ECH.A01(string8);
                                    int i11 = 0;
                                    boolean z4 = false;
                                    while (i11 <= iA013) {
                                        int i12 = iA013;
                                        if (!z4) {
                                            i12 = i11;
                                        }
                                        boolean zA1Z2 = ECH.A1Z(ECI.A05(string8, i12));
                                        if (z4) {
                                            if (!zA1Z2) {
                                                break;
                                            }
                                            iA013--;
                                        } else if (zA1Z2) {
                                            i11++;
                                        } else {
                                            z4 = true;
                                        }
                                    }
                                    String strA0o9 = AbstractC93754aD.A0o(iA013, i11, string8);
                                    if (strA0o9 == null) {
                                        strA0o9 = "";
                                    }
                                    if (strA0o9.length() != 0) {
                                        ImmutableList.Builder builder7 = ImmutableList.builder();
                                        ImmutableList.Builder builder8 = ImmutableList.builder();
                                        ImmutableList.Builder builder9 = ImmutableList.builder();
                                        try {
                                            HashSet hashSetA0x2 = AnonymousClass001.A0x();
                                            ImmutableSet immutableSet = EY7.A04;
                                            String str7 = ((FFw) ey7).A02;
                                            SearchUserParams searchUserParams = new SearchUserParams();
                                            searchUserParams.A01 = immutableSet;
                                            searchUserParams.A02 = strA0o9;
                                            searchUserParams.A03 = str7;
                                            searchUserParams.A00 = 20;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            C32750Far c32750Far = ey7.A03;
                                            C64352vo c64352voA003 = C64352vo.A00(81);
                                            c64352voA003.A08("search_query", strA0o9);
                                            c64352voA003.A04(ImmutableList.m411of((Object) "user"), "entity_types");
                                            c64352voA003.A07("results_limit", 20);
                                            c64352voA003.A08("session_id", str7);
                                            c32750Far.A04.A02(c64352voA003);
                                            C84793wt c84793wtA003 = C84793wt.A00(c64352voA003);
                                            c32750Far.A03.A00(c32750Far.A01, c84793wtA003);
                                            ECI.A1J(c84793wtA003);
                                            AbstractC93734aB.A1N(c84793wtA003, 2971616476299527L);
                                            C1OB c1obA022 = C1O9.A02(c32750Far.A01);
                                            AbstractC93734aB.A1N(c84793wtA003, 2971616476299527L);
                                            SearchUserResult searchUserResult = (SearchUserResult) ECI.A0o(c32750Far.A02, new C30351EJj(c32750Far, searchUserParams, 6), c1obA022.A06(c84793wtA003)).get();
                                            ImmutableList immutableList = searchUserResult.A00;
                                            C24750yX.A0C(immutableList);
                                            EY7.A00(ey7, builder8, immutableList, hashSetA0x2);
                                            ImmutableList immutableList2 = searchUserResult.A02;
                                            C24750yX.A0C(immutableList2);
                                            EY7.A00(ey7, builder7, immutableList2, hashSetA0x2);
                                            ImmutableList immutableList3 = searchUserResult.A03;
                                            C24750yX.A0C(immutableList3);
                                            EY7.A00(ey7, builder9, immutableList3, hashSetA0x2);
                                        } catch (Exception unused2) {
                                        }
                                        ImmutableList.Builder builder10 = ImmutableList.builder();
                                        Context context = ey7.A01;
                                        Resources resources = context.getResources();
                                        C273418w.A0G(ey7.A02);
                                        String strA0k = AbstractC93744aC.A0k(resources, 2132021109);
                                        ImmutableList immutableListBuild2 = builder8.build();
                                        if (!ey7.A00) {
                                            strA0k = null;
                                        }
                                        C32657FTw c32657FTw = new C32657FTw();
                                        c32657FTw.A00 = immutableListBuild2;
                                        c32657FTw.A01 = strA0k;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        builder10.add((Object) c32657FTw);
                                        ImmutableList immutableListA02 = C1C4.A02(builder7, builder9.build());
                                        String string9 = ey7.A00 ? context.getResources().getString(2132027029) : null;
                                        C32657FTw c32657FTw2 = new C32657FTw();
                                        c32657FTw2.A00 = immutableListA02;
                                        c32657FTw2.A01 = string9;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        C34381GKv c34381GKv = new C34381GKv(ECF.A14(builder10, c32657FTw2), charSequence, C0RG.A00);
                                        c34040G1i2.A01 = c34381GKv;
                                        i4 = c34381GKv.A00;
                                    } else {
                                        c34040G1i2.A01 = new C34381GKv(null, charSequence, C0RG.A01);
                                        i4 = -1;
                                    }
                                    c34040G1i2.A00 = i4;
                                    i2 = -470698179;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                i = -272957612;
                                C02M.A00(i);
                                throw th;
                            }
                        } catch (Exception e5) {
                            C18960nH.A0I(EY7.__redex_internal_original_name, "Exception during filtering", e5);
                            c34040G1i2.A01 = new C34381GKv(null, charSequence, C0RG.A0C);
                            c34040G1i2.A00 = 0;
                            i2 = -1302501128;
                        }
                    }
                    C02M.A00(i2);
                    return c34040G1i2;
                }
                if (this instanceof EXx) {
                    EXx eXx = (EXx) this;
                    if (charSequence != null && (string4 = charSequence.toString()) != null) {
                        int iA014 = ECH.A01(string4);
                        int i13 = 0;
                        boolean z5 = false;
                        while (i13 <= iA014) {
                            int i14 = iA014;
                            if (!z5) {
                                i14 = i13;
                            }
                            boolean zA1K3 = AbstractC93764aE.A1K(string4, i14);
                            if (z5) {
                                if (!zA1K3) {
                                    break;
                                }
                                iA014--;
                            } else if (zA1K3) {
                                i13++;
                            } else {
                                z5 = true;
                            }
                        }
                        strA0o4 = AbstractC93754aD.A0o(iA014, i13, string4);
                        if (strA0o4 == null) {
                        }
                        FbUserSession fbUserSessionA0A = ECJ.A0A(eXx.A00);
                        c34040G1i = new C34040G1i();
                        if (strA0o4.length() != 0) {
                            try {
                                FYZ fyz = (FYZ) C273418w.A0D(eXx.A01);
                                ImmutableList.Builder builderA0j = ECG.A0j(fbUserSessionA0A, 0);
                                C273418w.A07(fyz.A02).A00();
                                C64352vo c64352voA004 = C64352vo.A00(21);
                                c64352voA004.A08("search_query", strA0o4);
                                c64352voA004.A09("results_limit", 10);
                                fyz.A03.A01(c64352voA004);
                                C84793wt c84793wtA004 = C84793wt.A00(c64352voA004);
                                c84793wtA004.A0C(600L);
                                c84793wtA004.A0B(600L);
                                AbstractC93734aB.A1N(c84793wtA004, 353464328990974L);
                                C1OB c1obA023 = C1O9.A02(fbUserSessionA0A);
                                AbstractC93734aB.A1N(c84793wtA004, 353464328990974L);
                                C58462jc c58462jc2 = (C58462jc) ECG.A0u(c1obA023.A06(c84793wtA004));
                                if (c58462jc2 == null || (c58462jcA0K = C18N.A0K(c58462jc2, 269348155, 72864704)) == null || (c58462jcA0K2 = C18N.A0K(c58462jcA0K, 1252597855, 1164050169)) == null || (immutableListA0c = c58462jcA0K2.A0a(-1779849306, C31686Eqn.class)) == null) {
                                    immutableListA0c = C18N.A0c();
                                }
                                Iterator<E> it = immutableListA0c.iterator();
                                while (it.hasNext()) {
                                    C31686Eqn c31686Eqn = (C31686Eqn) it.next();
                                    PicSquare picSquareA00 = ELA.A00(C18N.A0K(c31686Eqn, -1058332932, 1679342960), C18N.A0K(c31686Eqn, 1372341280, 1679342960), C18N.A0K(c31686Eqn, -1065138896, 1679342960));
                                    C1CP c1cpA0g = AbstractC22352AkD.A0g();
                                    c1cpA0g.A04(c31686Eqn.A0m());
                                    c1cpA0g.A0S = new Name(c31686Eqn.A0l());
                                    c1cpA0g.A0P = C1CR.A08;
                                    c1cpA0g.A0h = picSquareA00;
                                    c1cpA0g.A1b = false;
                                    c1cpA0g.A1d = false;
                                    c1cpA0g.A2L = false;
                                    ECH.A1U(c1cpA0g, builderA0j);
                                }
                                ImmutableList immutableListA012 = C1C4.A01(builderA0j);
                                immutableListA012.size();
                                ImmutableList.Builder builder11 = ImmutableList.builder();
                                C4GG c4ggA0e8 = C18N.A0e(immutableListA012);
                                while (c4ggA0e8.hasNext()) {
                                    A04(((FFw) eXx).A00, builder11, c4ggA0e8.next(), 0);
                                }
                                c34381GKvA00 = A02(c34040G1i, builder11.build(), charSequence);
                            } catch (Exception e6) {
                                C18960nH.A0I("ContactPickerInternalBotPageFilter", "exception with filtering internal bot pages", e6);
                                c34040G1i.A00 = 0;
                                c34381GKvA00 = new C34381GKv(null, charSequence, C0RG.A0C);
                                c34040G1i.A01 = c34381GKvA00;
                                return c34040G1i;
                            }
                        }
                        c34040G1i.A01 = new C34381GKv(null, charSequence, C0RG.A01);
                        size = -1;
                    }
                    strA0o4 = "";
                    FbUserSession fbUserSessionA0A2 = ECJ.A0A(eXx.A00);
                    c34040G1i = new C34040G1i();
                    if (strA0o4.length() != 0) {
                    }
                    c34040G1i.A01 = new C34381GKv(null, charSequence, C0RG.A01);
                    size = -1;
                } else {
                    if (this instanceof EY6) {
                        EY6 ey6 = (EY6) this;
                        C02M.A05("ContactPickerFriendFilter.Filtering", -75567787);
                        c34040G1i2 = new C34040G1i();
                        if (charSequence != null) {
                            try {
                                try {
                                    String string10 = charSequence.toString();
                                    if (string10 != null) {
                                        int length2 = string10.length() - 1;
                                        int i15 = 0;
                                        boolean z6 = false;
                                        while (i15 <= length2) {
                                            int i16 = length2;
                                            if (!z6) {
                                                i16 = i15;
                                            }
                                            boolean zA1Z3 = ECH.A1Z(ECI.A05(string10, i16));
                                            if (z6) {
                                                if (!zA1Z3) {
                                                    break;
                                                }
                                                length2--;
                                            } else if (zA1Z3) {
                                                i15++;
                                            } else {
                                                z6 = true;
                                            }
                                        }
                                        String strA0o10 = AbstractC93754aD.A0o(length2, i15, string10);
                                        if (strA0o10 == null) {
                                            strA0o10 = "";
                                            if (charSequence != null) {
                                                if (strA0o10.length() != 0) {
                                                    FbUserSession fbUserSession3 = ey6.A00;
                                                    C24750yX.A0G(fbUserSession3, 0);
                                                    ArrayList arrayListA0A = ey6.A0A(fbUserSession3, strA0o10);
                                                    ImmutableList immutableListA09 = ey6.A09(fbUserSession3, arrayListA0A, false);
                                                    C36118HFi c36118HFi = new C36118HFi();
                                                    c36118HFi.A00 = new C36131HFv(arrayListA0A);
                                                    ImmutableList immutableList4 = AnonymousClass649.A00(fbUserSession3, EY6.A07, (AnonymousClass649) C273418w.A0D(ey6.A02), EnumC36231hP.A08, c36118HFi, immutableListA09).A00;
                                                    C24750yX.A0B(immutableList4);
                                                    C34381GKv c34381GKvA002 = C34381GKv.A00(immutableList4, charSequence);
                                                    c34040G1i2.A01 = c34381GKvA002;
                                                    i3 = c34381GKvA002.A00;
                                                    c34040G1i2.A00 = i3;
                                                } else {
                                                    c34040G1i2.A01 = new C34381GKv(null, charSequence, C0RG.A01);
                                                    c34040G1i2.A00 = -1;
                                                    i3 = -1;
                                                    if (charSequence != null) {
                                                    }
                                                    i2 = 1296552185;
                                                }
                                                EY6.A00(ey6.A00, "performFiltering(\"%s\") returned %d results", charSequence, Integer.valueOf(i3));
                                                i2 = 1296552185;
                                            }
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    i = -1654214360;
                                    C02M.A00(i);
                                    throw th;
                                }
                            } catch (RuntimeException e7) {
                                C18960nH.A0J("orca:ContactPickerFriendFilter", "Exception while filtering", e7);
                                c34040G1i2.A01 = new C34381GKv(null, charSequence, C0RG.A0C);
                                c34040G1i2.A00 = -1;
                                i2 = 679652531;
                            }
                        }
                        C02M.A00(i2);
                        return c34040G1i2;
                    }
                    if (this instanceof EY2) {
                        EY2 ey2 = (EY2) this;
                        if (charSequence == null || (string3 = charSequence.toString()) == null) {
                            strA0o3 = "";
                            c34040G1i = new C34040G1i();
                            if (strA0o3.length() != 0) {
                                ImmutableList immutableListA092 = ey2.A09(strA0o3, false);
                                if (immutableListA092 != null) {
                                    c34381GKvA00 = A02(c34040G1i, immutableListA092, charSequence);
                                } else {
                                    c34040G1i.A00 = 0;
                                    c34381GKvA00 = new C34381GKv(null, charSequence, C0RG.A0C);
                                }
                            }
                            c34040G1i.A01 = new C34381GKv(null, charSequence, C0RG.A01);
                            size = -1;
                        } else {
                            int iA015 = ECH.A01(string3);
                            int i17 = 0;
                            boolean z7 = false;
                            while (i17 <= iA015) {
                                int i18 = iA015;
                                if (!z7) {
                                    i18 = i17;
                                }
                                boolean zA1K4 = AbstractC93764aE.A1K(string3, i18);
                                if (z7) {
                                    if (!zA1K4) {
                                        break;
                                    }
                                    iA015--;
                                } else if (zA1K4) {
                                    i17++;
                                } else {
                                    z7 = true;
                                }
                            }
                            strA0o3 = AbstractC93754aD.A0o(iA015, i17, string3);
                            if (strA0o3 == null) {
                            }
                            c34040G1i = new C34040G1i();
                            if (strA0o3.length() != 0) {
                            }
                            c34040G1i.A01 = new C34381GKv(null, charSequence, C0RG.A01);
                            size = -1;
                        }
                    } else if (this instanceof EY5) {
                        EY5 ey5 = (EY5) this;
                        c34040G1i = new C34040G1i();
                        size = 0;
                        if (charSequence == null || (string2 = charSequence.toString()) == null) {
                            strA0o2 = "";
                            if (strA0o2.length() != 0) {
                                try {
                                    EFP efp2 = (EFP) ey5.A04.getValue();
                                    if (efp2 != null) {
                                        Predicate predicate = ey5.A03;
                                        Function function = efp2.A02;
                                        ImmutableList immutableListA00 = efp2.A01.A00(strA0o2);
                                        if (immutableListA00.isEmpty()) {
                                            immutableListA05 = C18N.A0c();
                                        } else {
                                            synchronized (efp2.A03) {
                                                Collection collectionValues = efp2.A04.values();
                                                C24750yX.A0C(collectionValues);
                                                if (collectionValues.isEmpty()) {
                                                    immutableListA05 = C18N.A0c();
                                                } else {
                                                    AbstractC88604Ay abstractC88604AyA04 = AbstractC88604Ay.A01(collectionValues).A04(new C35921H7l(efp2, immutableListA00, 3));
                                                    if (predicate != null) {
                                                        abstractC88604AyA04 = abstractC88604AyA04.A04(new EEX(predicate, 18));
                                                    }
                                                    immutableListA05 = AbstractC88604Ay.A01(AbstractC53412Zr.A03((Iterable) abstractC88604AyA04.A00.mo10or(abstractC88604AyA04), 10)).A03(function).A05();
                                                    immutableListA05.size();
                                                }
                                            }
                                        }
                                        immutableListM410of = ImmutableList.copyOf((Collection) AbstractC12100Xa.A0j(immutableListA05));
                                    } else {
                                        immutableListM410of = ImmutableList.m410of();
                                    }
                                } catch (Exception e8) {
                                    C18960nH.A0J("ContactPickerServerBlendedResultCacheFilter", "Exception during filtering", e8);
                                    immutableListM410of = ImmutableList.m410of();
                                }
                                c34381GKvA00 = A02(c34040G1i, immutableListM410of, charSequence);
                            }
                            c34040G1i.A01 = new C34381GKv(null, charSequence, C0RG.A01);
                        } else {
                            int iA016 = ECH.A01(string2);
                            int i19 = 0;
                            boolean z8 = false;
                            while (i19 <= iA016) {
                                int i20 = iA016;
                                if (!z8) {
                                    i20 = i19;
                                }
                                boolean zA1K5 = AbstractC93764aE.A1K(string2, i20);
                                if (z8) {
                                    if (!zA1K5) {
                                        break;
                                    }
                                    iA016--;
                                } else if (zA1K5) {
                                    i19++;
                                } else {
                                    z8 = true;
                                }
                            }
                            strA0o2 = AbstractC93754aD.A0o(iA016, i19, string2);
                            if (strA0o2 == null) {
                            }
                            if (strA0o2.length() != 0) {
                            }
                            c34040G1i.A01 = new C34381GKv(null, charSequence, C0RG.A01);
                        }
                    } else {
                        if (this instanceof EY3) {
                            EY3 ey3 = (EY3) this;
                            C02M.A05("ContactPickerLocalBlendedSearchFilter.Filtering", 1560834059);
                            c34040G1i2 = new C34040G1i();
                            try {
                                if (charSequence != null) {
                                    try {
                                        String string11 = charSequence.toString();
                                        if (string11 != null) {
                                            int iA017 = ECH.A01(string11);
                                            int i21 = 0;
                                            boolean z9 = false;
                                            while (i21 <= iA017) {
                                                int i22 = iA017;
                                                if (!z9) {
                                                    i22 = i21;
                                                }
                                                boolean zA1Z4 = ECH.A1Z(ECI.A05(string11, i22));
                                                if (z9) {
                                                    if (!zA1Z4) {
                                                        break;
                                                    }
                                                    iA017--;
                                                } else if (zA1Z4) {
                                                    i21++;
                                                } else {
                                                    z9 = true;
                                                }
                                            }
                                            String strA0o11 = AbstractC93754aD.A0o(iA017, i21, string11);
                                            if (strA0o11 == null) {
                                                strA0o11 = "";
                                            }
                                            if (strA0o11.length() != 0) {
                                                FbUserSession fbUserSession4 = ey3.A01;
                                                EY6 ey62 = ey3.A06;
                                                ImmutableList immutableListA093 = ey62.A09(fbUserSession4, ey62.A0A(fbUserSession4, strA0o11), true);
                                                ImmutableList immutableListCopyOf = ImmutableList.copyOf(A03(ey3, (GT2) ey3.A03.get(), new SingletonImmutableSet(EnumC32503FMv.A06), strA0o11).A04(Predicates.ObjectPredicate.NOT_NULL));
                                                C24750yX.A0C(immutableListCopyOf);
                                                ImmutableList immutableListA0n = ECH.A0n(immutableListA093, immutableListCopyOf);
                                                C24750yX.A0C(immutableListA0n);
                                                ImmutableList immutableListSubList = immutableListA0n.subList(0, (int) Math.min(immutableListA0n.size(), 10.0d));
                                                C24750yX.A0C(immutableListSubList);
                                                ImmutableList immutableListA094 = ey3.A05.A09(strA0o11, true);
                                                if (immutableListA094 == null) {
                                                    immutableListA094 = C18N.A0c();
                                                }
                                                AbstractC88604Ay abstractC88604AyA03 = A03(ey3, (GT2) ey3.A03.get(), new SingletonImmutableSet(EnumC32503FMv.A09), strA0o11);
                                                Predicates.ObjectPredicate objectPredicate = Predicates.ObjectPredicate.NOT_NULL;
                                                ImmutableList immutableListCopyOf2 = ImmutableList.copyOf(abstractC88604AyA03.A04(objectPredicate));
                                                C24750yX.A0C(immutableListCopyOf2);
                                                ImmutableList immutableListA0n2 = ECH.A0n(immutableListA094, immutableListCopyOf2);
                                                C24750yX.A0C(immutableListA0n2);
                                                EWX ewxA00 = ((GK9) ey3.A02.get()).A00(ey3.A01, strA0o11);
                                                try {
                                                    ImmutableList immutableListA0d = C18N.A0d(AbstractC12100Xa.A0j(AbstractC53412Zr.A01(ECW.A01(new C29963E3e(ey3, 19), 9), ewxA00)));
                                                    ewxA00.close();
                                                    C1F6 c1f6A17 = ECF.A17();
                                                    c1f6A17.A08(EnumC32503FMv.A0C);
                                                    c1f6A17.A08(EnumC32503FMv.A0A);
                                                    ImmutableSet immutableSetBuild = c1f6A17.build();
                                                    C24750yX.A0C(immutableSetBuild);
                                                    ImmutableList immutableListM410of5 = immutableSetBuild.isEmpty() ? ImmutableList.m410of() : ImmutableList.copyOf(A03(ey3, (GT2) ey3.A03.get(), immutableSetBuild, strA0o11).A04(objectPredicate));
                                                    C24750yX.A0C(immutableListM410of5);
                                                    ImmutableList immutableListA0n3 = ECH.A0n(immutableListA0d, immutableListM410of5);
                                                    C24750yX.A0C(immutableListA0n3);
                                                    ImmutableList immutableListCopyOf3 = ImmutableList.copyOf(A03(ey3, (GT2) ey3.A03.get(), new SingletonImmutableSet(EnumC32503FMv.A0D), strA0o11).A04(Predicates.ObjectPredicate.NOT_NULL));
                                                    C24750yX.A0C(immutableListCopyOf3);
                                                    Iterable[] iterableArr = {immutableListSubList, immutableListA0n3, immutableListA0n2, immutableListCopyOf3};
                                                    int i23 = 0;
                                                    do {
                                                        Iterable iterable = iterableArr[i23];
                                                        if (iterable == null) {
                                                            Preconditions.checkNotNull(iterable);
                                                            throw C0RU.createAndThrow();
                                                        }
                                                        i23++;
                                                    } while (i23 < 4);
                                                    ImmutableList immutableListCopyOf4 = ImmutableList.copyOf(new C4NR(iterableArr));
                                                    C24750yX.A0C(immutableListCopyOf4);
                                                    ImmutableList immutableListA0d2 = C18N.A0d(AbstractC1072852c.A00(ey3.A08, immutableListCopyOf4));
                                                    c34040G1i2.A01 = C34381GKv.A00(immutableListA0d2, charSequence);
                                                    c34040G1i2.A00 = immutableListA0d2.size();
                                                } catch (Throwable th4) {
                                                    try {
                                                        throw th4;
                                                    } catch (Throwable th5) {
                                                        C0GM.A00(ewxA00, th4);
                                                        throw th5;
                                                    }
                                                }
                                            } else {
                                                c34040G1i2.A01 = new C34381GKv(null, charSequence, C0RG.A01);
                                                c34040G1i2.A00 = -1;
                                            }
                                            i2 = 2107064701;
                                        }
                                    } catch (RuntimeException e9) {
                                        C18960nH.A0J("ContactPickerLocalBlendedSearchFilter", "Exception while filtering", e9);
                                        c34040G1i2.A01 = new C34381GKv(null, charSequence, C0RG.A0C);
                                        c34040G1i2.A00 = -1;
                                        i2 = -1453899604;
                                    }
                                }
                                C02M.A00(i2);
                                return c34040G1i2;
                            } catch (Throwable th6) {
                                th = th6;
                                i = -2098298545;
                                C02M.A00(i);
                                throw th;
                            }
                        }
                        EY4 ey4 = (EY4) this;
                        c34040G1i = new C34040G1i();
                        int i24 = 0;
                        if (!ey4.A00.A00()) {
                            C18960nH.A0G("ContactPickerTincanThreadsFilter", "Filtering called on a disabled filter.");
                            c34040G1i.A00 = 0;
                            c34381GKvA00 = new C34381GKv(null, charSequence, C0RG.A0C);
                        } else if (!((FFw) ey4).A03.isEmpty()) {
                            c34040G1i.A00 = 0;
                            c34381GKvA00 = C34381GKv.A00(ImmutableList.m410of(), charSequence);
                        } else if (charSequence == null || (string = charSequence.toString()) == null) {
                            strA0o = "";
                            if (strA0o.length() == 0) {
                                ImmutableList immutableListBuild3 = AbstractC93734aB.A0x().build();
                                c34040G1i.A01 = C34381GKv.A00(immutableListBuild3, charSequence);
                                size = immutableListBuild3.size();
                            } else {
                                c34040G1i.A01 = new C34381GKv(null, charSequence, C0RG.A01);
                                size = -1;
                            }
                        } else {
                            int iA018 = ECH.A01(string);
                            boolean z10 = false;
                            while (i24 <= iA018) {
                                int i25 = iA018;
                                if (!z10) {
                                    i25 = i24;
                                }
                                boolean zA1K6 = AbstractC93764aE.A1K(string, i25);
                                if (z10) {
                                    if (!zA1K6) {
                                        break;
                                    }
                                    iA018--;
                                } else if (zA1K6) {
                                    i24++;
                                } else {
                                    z10 = true;
                                }
                            }
                            strA0o = AbstractC93754aD.A0o(iA018, i24, string);
                            if (strA0o == null) {
                            }
                            if (strA0o.length() == 0) {
                            }
                        }
                    }
                }
            }
            c34040G1i.A00 = size;
            return c34040G1i;
        }
        EXz eXz = (EXz) this;
        c34040G1i = new C34040G1i();
        strA0o7 = "";
        if (charSequence != null) {
            String string12 = charSequence.toString();
            strA0o7 = string12 != null ? string12 : "";
            int iA019 = ECH.A01(strA0o7);
            int i26 = 0;
            boolean z11 = false;
            while (i26 <= iA019) {
                int i27 = iA019;
                if (!z11) {
                    i27 = i26;
                }
                boolean zA1K7 = AbstractC93764aE.A1K(strA0o7, i27);
                if (z11) {
                    if (!zA1K7) {
                        break;
                    }
                    iA019--;
                } else if (zA1K7) {
                    i26++;
                } else {
                    z11 = true;
                }
            }
            strA0o7 = AbstractC93754aD.A0o(iA019, i26, strA0o7);
            if (strA0o7 != null) {
            }
        } else if (strA0o7.length() != 0) {
            try {
                InterfaceC36289HMp interfaceC36289HMp = eXz.A02;
                FbUserSession fbUserSession5 = eXz.A01;
                ImmutableCollection immutableCollection = (ImmutableCollection) interfaceC36289HMp.ATa(fbUserSession5, strA0o7, eXz.A00).get();
                ImmutableList.Builder builder12 = ImmutableList.builder();
                String str8 = ((FbUserSessionImpl) fbUserSession5).A00;
                C4GG c4ggA0e9 = C18N.A0e(immutableCollection);
                while (c4ggA0e9.hasNext()) {
                    User userA0Z2 = C18N.A0Z(c4ggA0e9);
                    if (!C24750yX.areEqual(userA0Z2.A17, str8) && !eXz.A08(userA0Z2.A0l)) {
                        A04(((FFw) eXz).A00, builder12, userA0Z2, 2);
                    }
                }
                c34381GKvA00 = A02(c34040G1i, C1C4.A01(builder12), strA0o7);
            } catch (InterruptedException | ExecutionException unused3) {
                c34040G1i.A01 = new C34381GKv(null, charSequence, C0RG.A0C);
                return c34040G1i;
            }
        } else {
            c34381GKvA00 = new C34381GKv(null, charSequence, C0RG.A01);
        }
        c34040G1i.A01 = c34381GKvA00;
        return c34040G1i;
    }

    public void A06(C34040G1i c34040G1i, CharSequence charSequence) {
        FFw fFw = (FFw) this;
        if (c34040G1i == null) {
            C18960nH.A0N("AbstractContactPickerListFilter", "Received null results in publishResultsOnWorkerThread()! Class name: %s", fFw.getClass().getCanonicalName());
            return;
        }
        Object obj = c34040G1i.A01;
        if (obj != null) {
            fFw.A04.BzG(ECG.A0Z(((C34381GKv) obj).A01()), fFw, null, charSequence == null ? null : charSequence.toString());
        }
    }

    @Override // p000X.HQQ
    public final void ATy(CharSequence charSequence) {
        AU0(null, charSequence);
    }

    @Override // p000X.HQQ
    public final void AU0(InterfaceC36365HPq interfaceC36365HPq, CharSequence charSequence) {
        synchronized (this.A05) {
            Handler eo6 = this.A02;
            if (eo6 == null) {
                HandlerThread handlerThreadA02 = this.A03.A02("Filter", EnumC275419y.A02.androidThreadPriority);
                handlerThreadA02.start();
                eo6 = new EO6(handlerThreadA02.getLooper(), this);
                this.A02 = eo6;
            }
            Message messageObtainMessage = eo6.obtainMessage(-791613427);
            G3Y g3y = new G3Y();
            g3y.A03 = charSequence != null ? charSequence.toString() : null;
            g3y.A01 = interfaceC36365HPq;
            int i = this.A06;
            this.A06 = i + 1;
            g3y.A00 = i;
            this.A00 = i;
            Integer num = this.A04;
            Integer num2 = C0RG.A00;
            if (num != num2) {
                this.A04 = num2;
                if (interfaceC36365HPq != null) {
                    interfaceC36365HPq.CWG(num2);
                }
            }
            messageObtainMessage.obj = g3y;
            this.A02.removeMessages(-791613427);
            this.A02.removeMessages(-559038737);
            this.A02.sendMessageDelayed(messageObtainMessage, 0L);
        }
    }

    @Override // p000X.HQQ
    public Integer BFO() {
        return this.A04;
    }

    public void BUY() {
        this.A00 = -1;
    }
}
