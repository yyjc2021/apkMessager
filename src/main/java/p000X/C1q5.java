package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.user.model.AlohaUser;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.model.WorkUserForeignEntityInfo;
import com.facebook.user.model.WorkUserInfo;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;

/* renamed from: X.1q5 */
/* loaded from: classes2.dex */
public final class C1q5 implements InterfaceC88954Cv {
    public C1q6 A00;
    public boolean A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C1q7 A0D;
    public final Comparator A0E;
    public final Map A0F;
    public final Set A0G;

    public C1q5(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0C = C273518x.A00(16398);
        this.A06 = C273518x.A00(65750);
        this.A03 = C273518x.A00(32776);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 65971);
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 65715);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0B = C273318u.A01(contextA00, 69055);
        this.A0A = C273518x.A00(66506);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 68192);
        Map mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        C24750yX.A0C(mapSynchronizedMap);
        this.A0F = mapSynchronizedMap;
        this.A00 = C1q6.UNKNOWN;
        this.A02 = fbUserSession;
        this.A0D = new C1q7();
        this.A04 = C273318u.A00(66123);
        this.A0G = new CopyOnWriteArraySet();
        this.A0E = new C62702se(7);
    }

    private final C8M9 A00(C1q6 c1q6, String str) {
        C8M9 c8m9 = new C8M9();
        HashSet hashSet = new HashSet();
        if (str == null) {
            C2N6.A07(str, "id");
            throw C0RU.createAndThrow();
        }
        if (!hashSet.contains("participantState")) {
            HashSet hashSet2 = new HashSet(hashSet);
            hashSet = hashSet2;
            hashSet2.add("participantState");
        }
        c8m9.A03 = new C8MA(c1q6, null, null, str, null, hashSet, false, false, false, false, false);
        c8m9.A02 = ((C0Js) this.A06.A00.get()).now();
        c8m9.A01(C0RG.A01);
        this.A04.A00.get();
        this.A0A.A00.get();
        return c8m9;
    }

    private final String A01() {
        return ((C8M8) this.A05.A00.get()).A00();
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(C1q5 c1q5, User user, C8MC c8mc, boolean z) {
        Integer num;
        if (z && user.A1s) {
            String strA01 = c1q5.A01();
            ImmutableList immutableList = user.A0v;
            C24750yX.A0C(immutableList);
            if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                Iterator<E> it = immutableList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (C24750yX.areEqual(((AlohaUser) it.next()).fbId, strA01)) {
                        if (c1q5.AdI().size() == 1) {
                            C0M4 c0m4 = c1q5.A08.A00;
                            ((C40531pn) c0m4.get()).A0L = true;
                            ((C40531pn) c0m4.get()).A04(null);
                            C40531pn c40531pn = (C40531pn) c0m4.get();
                            if (!AbstractC54002ao.A01(c40531pn.A06, null)) {
                                c40531pn.A06 = null;
                                C40531pn.A00(C8MT.A00, c40531pn);
                            }
                        }
                    }
                }
            }
        }
        Name name = user.A0a;
        if (name != null) {
            C8M9 c8m9 = new C8M9(c8mc);
            if (C1CR.A05 == user.A0X) {
                String str = name.displayName;
                c8m9.A08 = str;
                c8m9.A09 = str;
                c8m9.A07 = str;
                c8m9.A01(C0RG.A0N);
            } else {
                c8m9.A08 = name.firstName;
                c8m9.A09 = name.A00();
                c8m9.A07 = name.displayName;
            }
            if ("call_guest".equals(user.A1Z)) {
                c8m9.A01(C0RG.A0C);
            }
            WorkUserInfo workUserInfo = user.A0q;
            if (workUserInfo != null) {
                c8m9.A0B = workUserInfo.A01;
            }
            WorkUserForeignEntityInfo workUserForeignEntityInfo = user.A0p;
            if (workUserForeignEntityInfo != null && workUserForeignEntityInfo.A00 == EnumC28091Ch.LIMITED) {
                String str2 = workUserForeignEntityInfo.A01;
                if ("LIMITED_ACCOUNT".equals(str2) || ECE.A00(373).equals(str2)) {
                    num = C0RG.A0Y;
                }
                c8m9.A00(num);
            } else if (workUserInfo != null) {
                c1q5.A04.A00.get();
                num = workUserInfo.A03 ? C0RG.A0C : workUserInfo.A04 ? C0RG.A0N : C0RG.A01;
                c8m9.A00(num);
            }
            c1q5.A04(new C8MC(c8m9));
        }
    }

    private final void A03(ImmutableList immutableList, ImmutableList immutableList2, String str, boolean z) {
        String strA01 = A01();
        this.A01 = true;
        C4GG it = immutableList.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str2 != null && str2.length() != 0 && !str2.equals(strA01) && !str2.equals(str)) {
                A05(immutableList2.contains(str2) ? C1q6.CONTACTING : C1q6.UNKNOWN, str2);
            }
        }
        C1q7 c1q7 = this.A0D;
        int i = c1q7.A00;
        if (i == 0) {
            c1q7.A03 = false;
            c1q7.A01 = false;
            c1q7.A02 = false;
        }
        c1q7.A00 = i + 1;
        try {
            if (!C24750yX.areEqual(str, strA01)) {
                A05(C1q6.CONNECTING, str);
            }
            A05(C1q6.CONNECTED, strA01);
            C0M4 c0m4 = this.A0B.A00;
            byte[] bArrA02 = ((C177098Ra) c0m4.get()).A02(this.A02);
            C8MC c8mc = (C8MC) this.A0F.get(strA01);
            if (c8mc != null) {
                C8M9 c8m9 = new C8M9(c8mc);
                c8m9.A04 = ((C177098Ra) c0m4.get()).A00(bArrA02);
                A04(new C8MC(c8m9));
            }
            int i2 = c1q7.A00 - 1;
            c1q7.A00 = i2;
            if (i2 == 0) {
                if (c1q7.A02) {
                    c1q7.A02 = false;
                    c1q7.CJE();
                }
                if (c1q7.A01) {
                    c1q7.A01 = false;
                    c1q7.CJD();
                }
                if (c1q7.A03) {
                    c1q7.A03 = false;
                    c1q7.CJG();
                }
            }
            ATQ(z);
            ((C4N0) this.A03.A00.get()).A03(this);
        } catch (Throwable th) {
            int i3 = c1q7.A00 - 1;
            c1q7.A00 = i3;
            if (i3 == 0) {
                C1q7.A02(c1q7);
                C1q7.A00(c1q7);
                C1q7.A01(c1q7);
            }
            throw th;
        }
    }

    private boolean A04(C8MC c8mc) {
        C78353kW c78353kW;
        Object[] objArr;
        String str;
        C1q6 c1q6A00;
        C191188zH c191188zH;
        Map map;
        String str2;
        String str3;
        if (this.A01) {
            C8MA c8ma = c8mc.A03;
            String str4 = c8ma.A03;
            C24750yX.A0C(str4);
            Map map2 = this.A0F;
            C8MC c8mc2 = (C8MC) map2.get(str4);
            if (c8mc2 == null || !c8mc2.equals(c8mc)) {
                map2.put(str4, c8mc);
                if (!str4.equals(A01())) {
                    C1q6 c1q6A002 = c8ma.A00();
                    C24750yX.A0C(c1q6A002);
                    if (c8mc2 != null) {
                        c1q6A00 = c8mc2.A03.A00();
                        C24750yX.A0C(c1q6A00);
                    } else {
                        c1q6A00 = C1q6.UNKNOWN;
                    }
                    if (c1q6A002 != c1q6A00) {
                        Comparator comparator = this.A0E;
                        int iCompare = comparator.compare(c1q6A002, this.A00);
                        if (iCompare > 0 || (iCompare == 0 && c1q6A002 == C1q6.CONNECTED)) {
                            this.A00 = c1q6A002;
                        } else if (c1q6A00 == this.A00) {
                            c1q6A002 = C1q6.UNKNOWN;
                            C4GG c4ggA0e = C18N.A0e(AdI());
                            while (c4ggA0e.hasNext()) {
                                C1q6 c1q6A003 = ((C8MC) c4ggA0e.next()).A03.A00();
                                if (comparator.compare(c1q6A003, c1q6A002) > 0) {
                                    c1q6A002 = c1q6A003;
                                }
                            }
                            C24750yX.A0G(c1q6A002, 0);
                            this.A00 = c1q6A002;
                            if (c1q6A00 != c1q6A002) {
                            }
                        }
                        int iOrdinal = c1q6A002.ordinal();
                        if (iOrdinal != 9) {
                            if (iOrdinal == 8) {
                                c191188zH = (C191188zH) ((InterfaceC22288Aj8) this.A09.A00.get());
                                map = null;
                                str2 = "MWS";
                                str3 = "CONNECTING";
                            } else if (iOrdinal == 7) {
                                c191188zH = (C191188zH) ((InterfaceC22288Aj8) C273418w.A0D(this.A09));
                                map = null;
                                str2 = "MWS";
                                str3 = "RINGING";
                            } else if (iOrdinal == 6) {
                                c191188zH = (C191188zH) ((InterfaceC22288Aj8) this.A09.A00.get());
                                map = null;
                                str2 = "MWS";
                                str3 = "CONTACTING";
                            }
                            C191188zH.A03(c191188zH, str2, str3, map);
                        } else {
                            CallModel callModelA01 = C8QN.A01(((C40561pr) C273418w.A0D(this.A07)).A01());
                            if (callModelA01 != null) {
                                int size = C8R2.A0A(callModelA01, true).size();
                                if (size == 2) {
                                    c191188zH = (C191188zH) ((InterfaceC22288Aj8) C273418w.A0D(this.A09));
                                    map = null;
                                    str2 = "MWS";
                                    str3 = "CONNECTED";
                                } else if (size == 3) {
                                    c191188zH = (C191188zH) ((InterfaceC22288Aj8) C273418w.A0D(this.A09));
                                    map = null;
                                    str2 = "MWS";
                                    str3 = "CONNECTED_3_PLUS";
                                }
                                C191188zH.A03(c191188zH, str2, str3, map);
                            }
                        }
                    }
                }
                Iterator it = this.A0G.iterator();
                if (c8mc2 == null) {
                    while (it.hasNext()) {
                        ((InterfaceC76243eo) it.next()).CJC(c8mc);
                    }
                    this.A0D.CJG();
                    c78353kW = C78343kV.A03;
                    objArr = new Object[]{c8mc.toString()};
                    str = "Added new participant: %s";
                } else {
                    while (it.hasNext()) {
                        ((InterfaceC76243eo) it.next()).CJF(c8mc2, c8mc);
                    }
                    this.A0D.CJD();
                    c78353kW = C78343kV.A03;
                    objArr = new Object[]{c8mc.toString()};
                    str = "Updated existing participant: %s";
                }
                c78353kW.A05("RtcCallParticipantsManager", str, objArr);
                return true;
            }
        } else {
            C78343kV.A03.A08("RtcCallParticipantsManager", "addOrUpdateParticipant when participants manager is not initialized.", new Object[0]);
        }
        return false;
    }

    private boolean A05(C1q6 c1q6, String str) {
        C24750yX.A0G(str, 0);
        return A04(new C8MC(A00(c1q6, str)));
    }

    @Override // p000X.C4FH
    public void A5e(InterfaceC76243eo interfaceC76243eo) {
        C24750yX.A0G(interfaceC76243eo, 0);
        this.A0G.add(interfaceC76243eo);
    }

    @Override // p000X.InterfaceC89804Gu
    public void A6Q(C4H8 c4h8) {
        C24750yX.A0G(c4h8, 0);
        this.A0D.A04.add(c4h8);
    }

    @Override // p000X.InterfaceC88954Cv
    public void ATQ(final boolean z) {
        String str;
        Map map = this.A0F;
        if (map.values().size() != 0) {
            HashSet hashSet = new HashSet();
            ImmutableList.Builder builder = ImmutableList.builder();
            C1q7 c1q7 = this.A0D;
            int i = c1q7.A00;
            if (i == 0) {
                c1q7.A03 = false;
                c1q7.A01 = false;
                c1q7.A02 = false;
            }
            c1q7.A00 = i + 1;
            try {
                for (C8MC c8mc : map.values()) {
                    String str2 = c8mc.A08;
                    if (str2 == null || str2.length() == 0 || (str = c8mc.A09) == null || str.length() == 0) {
                        UserKey userKey = new UserKey(EnumC27841Bf.FACEBOOK, c8mc.A03.A03);
                        User userA00 = ((C8BU) this.A0A.A00.get()).A00(this.A02, userKey);
                        if (userA00 == null) {
                            hashSet.add(userKey);
                            builder.add((Object) userKey.f3830id);
                        } else {
                            A02(this, userA00, c8mc, z);
                        }
                    }
                }
                int i2 = c1q7.A00 - 1;
                c1q7.A00 = i2;
                if (i2 == 0) {
                    if (c1q7.A02) {
                        c1q7.A02 = false;
                        c1q7.CJE();
                    }
                    if (c1q7.A01) {
                        c1q7.A01 = false;
                        c1q7.CJD();
                    }
                    if (c1q7.A03) {
                        c1q7.A03 = false;
                        c1q7.CJG();
                    }
                }
                if (hashSet.isEmpty()) {
                    return;
                }
                ImmutableList immutableListBuild = builder.build();
                C24750yX.A0C(immutableListBuild);
                C1E6.A0E(new C4LW() { // from class: X.2xB
                    @Override // p000X.C4LW
                    public void onFailure(Throwable th) {
                        C24750yX.A0G(th, 0);
                        C78343kV.A03.A02("RtcCallParticipantsManager", "Failed to fetch new users from server", th, new Object[0]);
                    }

                    @Override // p000X.C4LW
                    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                        ImmutableCollection immutableCollection = (ImmutableCollection) obj;
                        if (C0DB.A01(immutableCollection)) {
                            C78343kV.A03.A06("RtcCallParticipantsManager", "Successfully finished server fetch for users but yielded no results", C18N.A1Z());
                            return;
                        }
                        C1q5 c1q5 = this.A00;
                        C1q7 c1q72 = c1q5.A0D;
                        boolean z2 = z;
                        int i3 = c1q72.A00;
                        if (i3 == 0) {
                            c1q72.A03 = false;
                            c1q72.A01 = false;
                            c1q72.A02 = false;
                        }
                        c1q72.A00 = i3 + 1;
                        try {
                            C24750yX.A0F(immutableCollection);
                            C4GG c4ggA0e = C18N.A0e(immutableCollection);
                            while (c4ggA0e.hasNext()) {
                                User userA0Z = C18N.A0Z(c4ggA0e);
                                String str3 = userA0Z.A17;
                                C24750yX.A0C(str3);
                                C8MC c8mcB4a = c1q5.B4a(str3);
                                if (c8mcB4a != null) {
                                    C1q5.A02(c1q5, userA0Z, c8mcB4a, z2);
                                }
                            }
                            int i4 = c1q72.A00 - 1;
                            c1q72.A00 = i4;
                            if (i4 == 0) {
                                C1q7.A02(c1q72);
                                C1q7.A00(c1q72);
                                if (c1q72.A03) {
                                    c1q72.A03 = false;
                                    c1q72.CJG();
                                }
                            }
                        } catch (Throwable th) {
                            int i5 = c1q72.A00 - 1;
                            c1q72.A00 = i5;
                            if (i5 == 0) {
                                C1q7.A02(c1q72);
                                C1q7.A00(c1q72);
                                C1q7.A01(c1q72);
                            }
                            throw th;
                        }
                    }
                }, ((C8BU) this.A0A.A00.get()).A01(this.A02, immutableListBuild), (Executor) this.A0C.A00.get());
            } catch (Throwable th) {
                int i3 = c1q7.A00 - 1;
                c1q7.A00 = i3;
                if (i3 == 0) {
                    C1q7.A02(c1q7);
                    C1q7.A00(c1q7);
                    C1q7.A01(c1q7);
                }
                throw th;
            }
        }
    }

    @Override // p000X.C4FH
    public C8MC AUH() {
        Object next;
        String strA01 = A01();
        Iterator it = this.A0F.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C8MC c8mc = (C8MC) next;
            if (C8MF.A03(c8mc) && !C24750yX.areEqual(c8mc.A03.A03, strA01)) {
                break;
            }
        }
        return (C8MC) next;
    }

    @Override // p000X.C4FH
    public ImmutableList AdH() {
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(this.A0F.values());
        C24750yX.A0C(immutableListCopyOf);
        return immutableListCopyOf;
    }

    @Override // p000X.C4FH
    public ImmutableList AdI() {
        ImmutableList immutableListCopyOf;
        ArrayList arrayList = new ArrayList(this.A0F.values());
        if (arrayList.isEmpty()) {
            immutableListCopyOf = ImmutableList.m410of();
        } else {
            C8MC c8mcB4a = B4a(A01());
            if (c8mcB4a != null) {
                arrayList.remove(c8mcB4a);
            }
            immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList);
        }
        C24750yX.A0C(immutableListCopyOf);
        return immutableListCopyOf;
    }

    @Override // p000X.C4FH
    public ImmutableList AdJ(C1q6 c1q6) {
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(AbstractC53412Zr.A00(new C62792sn(new C187868si(c1q6, 12), 3), this.A0F.values()));
        C24750yX.A0C(immutableListCopyOf);
        return immutableListCopyOf;
    }

    @Override // p000X.C4FH
    public C8MC B4a(String str) {
        C24750yX.A0G(str, 0);
        return (C8MC) this.A0F.get(str);
    }

    @Override // p000X.C4FH
    public ImmutableList B9T() {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        C4GG it = AdI().iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            C8MC c8mc = (C8MC) it.next();
            if (C8MF.A03(c8mc)) {
                builder.add((Object) c8mc);
            }
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    @Override // p000X.C4FH
    public ImmutableList B9U() {
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(AbstractC53412Zr.A00(new C62792sn(C75183cc.A00, 3), AdI()));
        C24750yX.A0C(immutableListCopyOf);
        return immutableListCopyOf;
    }

    @Override // p000X.InterfaceC88954Cv
    public void BU3(ImmutableList immutableList, String str) {
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of);
        A03(immutableList, immutableListM410of, str, true);
    }

    @Override // p000X.InterfaceC88954Cv
    public void BU4(ImmutableList immutableList, ImmutableList immutableList2) {
        A03(immutableList, immutableList2, A01(), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00c0  */
    @Override // p000X.InterfaceC88954Cv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C69683Gx CES(int[] iArr, long[] jArr, String[] strArr, String[] strArr2, boolean[] zArr, boolean[] zArr2, boolean[] zArr3) {
        String str;
        C24750yX.A0G(jArr, 0);
        C18Q.A0J(1, strArr, strArr2, iArr, zArr);
        C18O.A1O(zArr2, 5, zArr3);
        if (!this.A01) {
            return null;
        }
        C69683Gx c69683Gx = new C69683Gx();
        C1q7 c1q7 = this.A0D;
        int i = c1q7.A00;
        if (i == 0) {
            c1q7.A03 = false;
            c1q7.A01 = false;
            c1q7.A02 = false;
        }
        c1q7.A00 = i + 1;
        try {
            String strA01 = A01();
            int length = jArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                Map map = this.A0F;
                C8MC c8mc = (C8MC) map.get(strArr[i2]);
                if (c8mc == null) {
                    String str2 = strArr[i2];
                    C24750yX.A0G(str2, 0);
                    A05(C1q6.UNKNOWN, str2);
                    Object obj = map.get(strArr[i2]);
                    if (obj == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c8mc = (C8MC) obj;
                }
                C8MA c8ma = c8mc.A03;
                String str3 = c8ma.A03;
                if (!C24750yX.areEqual(str3, strA01)) {
                    C8M9 c8m9 = new C8M9(c8mc);
                    new HashSet();
                    boolean z = c8ma.A06;
                    C1q6 c1q6 = c8ma.A00;
                    boolean z2 = c8ma.A07;
                    Optional optional = c8ma.A01;
                    String str4 = c8ma.A04;
                    boolean z3 = c8ma.A08;
                    boolean z4 = c8ma.A09;
                    boolean z5 = c8ma.A0A;
                    Optional optionalM407of = c8ma.A02;
                    HashSet hashSetA0y = C18N.A0y(c8ma.A05);
                    int i3 = iArr[i2];
                    if (i3 == 1) {
                        if (!zArr[i2] || (str = strArr2[i2]) == null) {
                            z3 = false;
                            if (c69683Gx.A00) {
                                boolean z6 = z3;
                                c69683Gx.A00 = z6;
                                optionalM407of = Optional.m407of(Long.valueOf(jArr[i2]));
                                C2N6.A07(optionalM407of, "videoSsrc");
                                hashSetA0y = C18P.A0s("videoSsrc", hashSetA0y, hashSetA0y);
                                str4 = strArr2[i2];
                                z5 = zArr2[i2];
                                z4 = zArr3[i2];
                            }
                        } else {
                            z3 = true;
                            if (str.length() == 0) {
                            }
                            if (c69683Gx.A00) {
                            }
                        }
                    } else if (i3 == 0) {
                        z = zArr[i2];
                    }
                    c8m9.A03 = new C8MA(c1q6, optional, optionalM407of, str3, str4, hashSetA0y, z, z2, z3, z4, z5);
                    if (A04(new C8MC(c8m9))) {
                        c1q7.CJE();
                    }
                }
            }
            int i4 = c1q7.A00 - 1;
            c1q7.A00 = i4;
            if (i4 != 0) {
                return c69683Gx;
            }
            C1q7.A02(c1q7);
            C1q7.A00(c1q7);
            if (!c1q7.A03) {
                return c69683Gx;
            }
            c1q7.A03 = false;
            c1q7.CJG();
            return c69683Gx;
        } catch (Throwable th) {
            int i5 = c1q7.A00 - 1;
            c1q7.A00 = i5;
            if (i5 == 0) {
                C1q7.A02(c1q7);
                C1q7.A00(c1q7);
                C1q7.A01(c1q7);
            }
            throw th;
        }
    }

    @Override // p000X.InterfaceC88954Cv
    public C8p8 Cd8(int[] iArr, String[] strArr, byte[][] bArr) {
        C1q6 c1q6A00;
        C8M9 c8m9A00;
        boolean z;
        boolean z2;
        C24750yX.A0G(strArr, 0);
        C18P.A1I(iArr, bArr);
        if (!this.A01) {
            BU4(C18N.A0c(), C18N.A0c());
        }
        C1q7 c1q7 = this.A0D;
        int i = c1q7.A00;
        if (i == 0) {
            c1q7.A03 = false;
            c1q7.A01 = false;
            c1q7.A02 = false;
        }
        c1q7.A00 = i + 1;
        try {
            String strA01 = A01();
            ImmutableList.Builder builder = ImmutableList.builder();
            ImmutableList.Builder builder2 = ImmutableList.builder();
            ImmutableList.Builder builder3 = ImmutableList.builder();
            ImmutableList.Builder builder4 = ImmutableList.builder();
            ImmutableList.Builder builder5 = ImmutableList.builder();
            ImmutableList.Builder builder6 = ImmutableList.builder();
            ImmutableList.Builder builder7 = ImmutableList.builder();
            int length = strArr.length;
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                String str = strArr[i3];
                if (!C24750yX.areEqual(str, strA01)) {
                    Map map = this.A0F;
                    C8MC c8mc = (C8MC) map.get(str);
                    if (c8mc != null) {
                        c1q6A00 = c8mc.A03.A00();
                        C24750yX.A0C(c1q6A00);
                    } else {
                        c1q6A00 = C1q6.UNKNOWN;
                    }
                    int i4 = iArr[i3];
                    C1q6 c1q6 = C1q6.UNKNOWN;
                    C1q6 c1q62 = c1q6;
                    if (i4 >= 0) {
                        C1q6[] c1q6Arr = C1q6.A00;
                        if (i4 < c1q6Arr.length) {
                            c1q62 = c1q6Arr[i4];
                        }
                    }
                    C24750yX.A0C(c1q62);
                    C8MC c8mc2 = (C8MC) map.get(str);
                    if (c8mc2 != null) {
                        c8m9A00 = new C8M9(c8mc2);
                        C8MA c8ma = c8mc2.A03;
                        new HashSet();
                        if (c8ma == null) {
                            C2N6.A06(c8ma);
                            throw C0RU.createAndThrow();
                        }
                        boolean z3 = c8ma.A06;
                        String str2 = c8ma.A03;
                        boolean z4 = c8ma.A07;
                        Optional optional = c8ma.A01;
                        String str3 = c8ma.A04;
                        boolean z5 = c8ma.A08;
                        boolean z6 = c8ma.A09;
                        boolean z7 = c8ma.A0A;
                        Optional optional2 = c8ma.A02;
                        HashSet hashSetA0y = C18N.A0y(c8ma.A05);
                        c8m9A00.A03 = new C8MA(c1q62, optional, optional2, str2, str3, C18P.A0s("participantState", hashSetA0y, hashSetA0y), z3, z4, z5, z6, z7);
                    } else {
                        c8m9A00 = A00(c1q62, str);
                    }
                    ImmutableMap immutableMapA00 = ((C177098Ra) C273418w.A0D(this.A0B)).A00(bArr[i3]);
                    if (c8mc2 == null || !immutableMapA00.isEmpty()) {
                        c8m9A00.A04 = immutableMapA00;
                    }
                    C1q6 c1q63 = C1q6.CONNECTED;
                    if (c1q62 == c1q63) {
                        i2++;
                    }
                    if (c1q6A00 == c1q63 || c1q62 != c1q63) {
                        z = false;
                    } else {
                        c8m9A00.A00 = C273418w.A01(this.A06);
                        C273418w.A0G(this.A09);
                        z = true;
                    }
                    if (c1q6A00 != c1q63 || c1q62 == c1q63) {
                        z2 = false;
                    } else {
                        C273418w.A0G(this.A09);
                        z2 = true;
                    }
                    C8MC c8mc3 = new C8MC(c8m9A00);
                    if (z) {
                        builder.add((Object) c8mc3);
                    }
                    if (z2) {
                        builder2.add((Object) c8mc3);
                    }
                    if ((c1q6A00 == C1q6.CONTACTING || c1q6A00 == c1q6) && c1q62 == C1q6.RING_TYPE_UNSUPPORTED) {
                        builder3.add((Object) c8mc3);
                    }
                    if ((c1q62 == C1q6.IN_ANOTHER_CALL || c1q62 == C1q6.REJECTED) && c1q62 != c1q6A00) {
                        builder4.add((Object) c8mc3);
                    }
                    if (c1q62 == C1q6.NO_ANSWER && c1q62 != c1q6A00) {
                        builder5.add((Object) c8mc3);
                    }
                    if (c1q62 == C1q6.PENDING_APPROVAL && c1q62 != c1q6A00) {
                        builder6.add((Object) c8mc3);
                    }
                    A04(c8mc3);
                }
            }
            C8p8 c8p8 = new C8p8(C1C4.A01(builder), C1C4.A01(builder2), C1C4.A01(builder3), C1C4.A01(builder4), C1C4.A01(builder5), C1C4.A01(builder6), C1C4.A01(builder7), i2);
            int i5 = c1q7.A00 - 1;
            c1q7.A00 = i5;
            if (i5 == 0) {
                C1q7.A02(c1q7);
                C1q7.A00(c1q7);
                if (c1q7.A03) {
                    c1q7.A03 = false;
                    c1q7.CJG();
                }
            }
            return c8p8;
        } catch (Throwable th) {
            int i6 = c1q7.A00 - 1;
            c1q7.A00 = i6;
            if (i6 == 0) {
                C1q7.A02(c1q7);
                C1q7.A00(c1q7);
                C1q7.A01(c1q7);
            }
            throw th;
        }
    }

    @Override // p000X.InterfaceC88954Cv
    public boolean CgH(ImmutableList immutableList) {
        C4GG c4ggA0e = C18N.A0e(immutableList);
        boolean z = false;
        while (c4ggA0e.hasNext()) {
            String strA0h = AnonymousClass001.A0h(c4ggA0e);
            C24750yX.A0F(strA0h);
            if (A05(C1q6.CONTACTING, strA0h)) {
                z = true;
            }
        }
        ATQ(false);
        return z;
    }

    @Override // p000X.C4AN
    public Map Cih() {
        String strA01 = A01();
        if (!this.A01) {
            Map mapEmptyMap = Collections.emptyMap();
            C24750yX.A0C(mapEmptyMap);
            return mapEmptyMap;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator itA0u = C18O.A0u(this.A0F);
        while (itA0u.hasNext()) {
            C8MC c8mc = (C8MC) itA0u.next();
            C8MA c8ma = c8mc.A03;
            String str = c8ma.A03;
            boolean zAreEqual = C24750yX.areEqual(str, strA01);
            sbA0k.append("\n\t");
            sbA0k.append("Participant Type: ");
            sbA0k.append(zAreEqual ? "Self" : "Remote");
            sbA0k.append(" - ID: ");
            sbA0k.append(str);
            sbA0k.append(" - Participant Call State: ");
            sbA0k.append(c8ma.A00());
            sbA0k.append(" - Last connected time: ");
            sbA0k.append(c8mc.A00);
            sbA0k.append(" - Last dominant speaker time: ");
            sbA0k.append(c8mc.A01);
            sbA0k.append(" - Video On: ");
            sbA0k.append(c8ma.A08);
            sbA0k.append(" - Video cname: ");
            sbA0k.append(c8ma.A04);
            sbA0k.append(" - Participant Source: ");
            sbA0k.append(C8MD.A00(c8mc.A01()));
        }
        return C18O.A0x("Call Participants Info", sbA0k.toString());
    }

    @Override // p000X.C4FH
    public void CoT(InterfaceC76243eo interfaceC76243eo) {
        C24750yX.A0G(interfaceC76243eo, 0);
        this.A0G.remove(interfaceC76243eo);
    }

    @Override // p000X.InterfaceC89804Gu
    public void Coy(C4H8 c4h8) {
        C24750yX.A0G(c4h8, 0);
        this.A0D.A04.remove(c4h8);
    }

    @Override // p000X.InterfaceC88954Cv
    public void D4V(boolean z) {
        C8MC c8mcB4a = B4a(A01());
        if (c8mcB4a != null) {
            C8M9 c8m9 = new C8M9(c8mcB4a);
            C8MA c8ma = c8mcB4a.A03;
            new HashSet();
            if (c8ma == null) {
                C2N6.A06(c8ma);
                throw C0RU.createAndThrow();
            }
            boolean z2 = c8ma.A06;
            String str = c8ma.A03;
            C1q6 c1q6 = c8ma.A00;
            boolean z3 = c8ma.A07;
            c8m9.A03 = new C8MA(c1q6, c8ma.A01, c8ma.A02, str, c8ma.A04, new HashSet(c8ma.A05), z2, z3, z, c8ma.A09, c8ma.A0A);
            if (A04(new C8MC(c8m9))) {
                this.A0D.CJE();
            }
        }
    }

    @Override // p000X.InterfaceC88954Cv
    public C8MC DIi(String str) {
        Map map = this.A0F;
        C8MC c8mc = (C8MC) map.get(str);
        if (c8mc == null) {
            return null;
        }
        C8M9 c8m9 = new C8M9(c8mc);
        c8m9.A01 = C273418w.A01(this.A06);
        C8MC c8mc2 = new C8MC(c8m9);
        map.put(str, c8mc2);
        Iterator it = this.A0G.iterator();
        while (it.hasNext()) {
            ((InterfaceC76243eo) it.next()).CJF(c8mc, c8mc2);
        }
        this.A0D.CJD();
        C78343kV.A03.A05("RtcCallParticipantsManager", "Updated dominant speaker time for participant: %s", c8mc2.toString());
        return c8mc2;
    }

    @Override // p000X.InterfaceC88954Cv
    public void DIj(ImmutableList immutableList) {
        C1q7 c1q7 = this.A0D;
        int i = c1q7.A00;
        if (i == 0) {
            c1q7.A03 = false;
            c1q7.A01 = false;
            c1q7.A02 = false;
        }
        c1q7.A00 = i + 1;
        try {
            C4GG it = immutableList.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                String str = (String) it.next();
                C24750yX.A0F(str);
                C8MC c8mcB4a = B4a(str);
                if (c8mcB4a != null) {
                    C8MA c8ma = c8mcB4a.A03;
                    if (c8ma.A00() == C1q6.UNKNOWN) {
                        C1q6 c1q6 = C1q6.CONTACTING;
                        C8M9 c8m9 = new C8M9(c8mcB4a);
                        new HashSet();
                        boolean z = c8ma.A06;
                        String str2 = c8ma.A03;
                        boolean z2 = c8ma.A07;
                        Optional optional = c8ma.A01;
                        String str3 = c8ma.A04;
                        boolean z3 = c8ma.A08;
                        boolean z4 = c8ma.A09;
                        boolean z5 = c8ma.A0A;
                        Optional optional2 = c8ma.A02;
                        HashSet hashSetA0y = C18N.A0y(c8ma.A05);
                        c8m9.A03 = new C8MA(c1q6, optional, optional2, str2, str3, C18P.A0s("participantState", hashSetA0y, hashSetA0y), z, z2, z3, z4, z5);
                        A04(new C8MC(c8m9));
                    }
                }
            }
            int i2 = c1q7.A00 - 1;
            c1q7.A00 = i2;
            if (i2 == 0) {
                if (c1q7.A02) {
                    c1q7.A02 = false;
                    c1q7.CJE();
                }
                if (c1q7.A01) {
                    c1q7.A01 = false;
                    c1q7.CJD();
                }
                if (c1q7.A03) {
                    c1q7.A03 = false;
                    c1q7.CJG();
                }
            }
        } catch (Throwable th) {
            int i3 = c1q7.A00 - 1;
            c1q7.A00 = i3;
            if (i3 == 0) {
                C1q7.A02(c1q7);
                C1q7.A00(c1q7);
                C1q7.A01(c1q7);
            }
            throw th;
        }
    }

    @Override // p000X.InterfaceC88954Cv
    public void reset() {
        this.A0F.clear();
        this.A01 = false;
        this.A00 = C1q6.UNKNOWN;
        this.A0D.CJG();
        ((C4N0) this.A03.A00.get()).A04(this);
    }
}
