package p000X;

import android.os.SystemClock;
import android.util.Pair;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.fbgrootplayer.FbGrootDebugDataModel;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Deprecated;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Fw */
/* loaded from: classes4.dex */
public final class C131276Fw {
    public static final Map A0N;
    public C115585c8 A00;
    public C131296Fy A01;
    public C6G0 A02;
    public boolean A03;
    public C7S4 A04;
    public final C131286Fx A0D;
    public final C82973t2 A0E;
    public final HashMap A0F;
    public final LinkedList A0G;
    public final AtomicReference A0I;
    public final AtomicReference A0J;
    public volatile FbGrootDebugDataModel A0K;
    public volatile C167227rv A0L;
    public volatile WeakReference A0M;
    public final C273418w A0C = C273318u.A00(65552);
    public final C273418w A08 = C273518x.A00(69201);
    public final C273418w A07 = C273518x.A00(67590);
    public final C273418w A0B = C273318u.A00(49647);
    public final C273418w A05 = C273318u.A00(148129);
    public final C273418w A0A = C273518x.A00(69304);
    public final C273418w A09 = C273518x.A00(67591);
    public final C273418w A06 = C273518x.A00(16406);
    public final AtomicBoolean A0H = new AtomicBoolean(false);

    static {
        PlayerOrigin playerOrigin = PlayerOrigin.A0W;
        PlayerOrigin playerOrigin2 = PlayerOrigin.A0Y;
        A0N = AbstractC93754aD.A0y(playerOrigin2, playerOrigin, C18N.A17(playerOrigin, playerOrigin2));
    }

    public C131276Fw() {
        C02M.A05("VideoStateManager.ctor", 1489835939);
        try {
            this.A0D = new C131286Fx(200);
            this.A01 = new C131296Fy();
            this.A03 = ((Boolean) AbstractC272018e.A05(65945)).booleanValue() || AbstractC272018e.A05(66263) == TriState.YES;
            this.A02 = ((C131306Fz) this.A0A.A00.get()).A00();
            this.A00 = AbstractC203929mD.A00();
            C02M.A00(1354170505);
            this.A0J = new AtomicReference(null);
            this.A0M = new WeakReference(null);
            this.A0I = new AtomicReference(null);
            this.A0G = new LinkedList();
            this.A0F = new HashMap();
            C37991kY c37991kYA00 = C37991kY.A00();
            this.A0E = new C82973t2(c37991kYA00, c37991kYA00._serializationConfig).A02();
        } catch (Throwable th) {
            C02M.A00(1692989983);
            throw th;
        }
    }

    public static final void A00(C167327sI c167327sI, C167227rv c167227rv) {
        C89A c89a;
        C6I3 c6i3 = c167227rv.A0F;
        if (c6i3 != null) {
            c167327sI.A1F(c6i3);
        }
        ViewGroup viewGroupA03 = c167227rv.A03();
        if (viewGroupA03 == null || c167227rv.A07() == null) {
            c167227rv.A07();
            return;
        }
        C167327sI.A0I(viewGroupA03, EnumC1736588z.A04, c167327sI, c167227rv, c167227rv.A0R, c167227rv.A0S);
        if (c167227rv.A03() == null || c167227rv.A07() == null) {
            return;
        }
        c167327sI.A1L(c167227rv.A05());
        WeakReference weakReference = c167227rv.A0W;
        if (weakReference != null && (c89a = (C89A) weakReference.get()) != null) {
            c89a.A00 = c167327sI;
        }
        WeakReference weakReference2 = c167227rv.A0V;
        if (weakReference2 != null) {
            weakReference2.get();
        }
    }

    public static final void A01(C167227rv c167227rv, C131276Fw c131276Fw) {
        boolean zA1V;
        Pair pair = (Pair) c131276Fw.A0G.getLast();
        boolean z = c167227rv == null || (AbstractC93744aC.A1X(c167227rv, pair.second) && C24750yX.areEqual(((C167207rt) pair.first).A01, c167227rv.BNI()));
        if (((C167227rv) pair.second).A0U == C0RG.A01 && z) {
            C115585c8 c115585c8 = c131276Fw.A00;
            if (c115585c8.A3w) {
                zA1V = c115585c8.A3v;
            } else {
                zA1V = C18N.A1V(C1DO.A09, c115585c8.A4q, 36311624951139840L);
                c115585c8.A3v = zA1V;
                c115585c8.A3w = true;
            }
            C167227rv c167227rv2 = (C167227rv) pair.second;
            if (zA1V ? c167227rv2.A04() != c167227rv2.A04.get() : c167227rv2.A04() != null) {
                c167227rv2.A0A((C167327sI) c167227rv2.A04.get());
            }
            C167227rv c167227rv3 = (C167227rv) pair.second;
            Integer num = C0RG.A0C;
            C24750yX.A0G(num, 0);
            c167227rv3.A0U = num;
            C167227rv c167227rv4 = (C167227rv) pair.second;
            c167227rv4.A00 = c167227rv;
            if (c167227rv != null) {
                c167227rv.A01 = c167227rv4;
            }
            C7ZN c7zn = (C7ZN) C273418w.A0D(c131276Fw.A0B);
            C167207rt c167207rt = (C167207rt) pair.first;
            String str = c167207rt.A01;
            String string = c167207rt.A00.toString();
            String strA00 = AbstractC18990nK.A00(pair.second);
            String strA002 = AbstractC18990nK.A00(c167227rv);
            if (AbstractC131976Ja.A00()) {
                C273418w.A0C(c7zn.A00).markEventBuilder(1900625, "close_transition").annotate(TraceFieldType.VideoId, str).annotate("player_origin", string).annotate("transition_state_id", strA00).annotate("destination_state_id", strA002).report();
            }
            Object obj = pair.first;
            C24750yX.A0B(obj);
            A02((C167207rt) obj, c131276Fw);
        }
    }

    public static final void A02(C167207rt c167207rt, C131276Fw c131276Fw) {
        C24750yX.A0G(c167207rt, 0);
        if (c131276Fw.A03) {
            C273418w.A0E(c131276Fw.A06).execute(new RunnableC54929RTi(C1BN.A03(), c167207rt, c131276Fw));
        }
    }

    public static final boolean A03(C167227rv c167227rv, C131276Fw c131276Fw) {
        int i;
        C02M.A05("VideoStateManager.resetCurrentTransition", 1933948056);
        try {
            LinkedList linkedList = c131276Fw.A0G;
            if (linkedList.isEmpty()) {
                i = -335015266;
            } else {
                Pair pair = (Pair) linkedList.getLast();
                if (Objects.equal(c167227rv, ((C167227rv) pair.second).A00)) {
                    int iIntValue = ((C167227rv) pair.second).A0U.intValue();
                    boolean z = true;
                    if (iIntValue == 1) {
                        C1BN.A09();
                        A01(c167227rv, c131276Fw);
                        C167227rv c167227rv2 = (C167227rv) pair.second;
                        Integer num = C0RG.A0N;
                        C24750yX.A0G(num, 0);
                        c167227rv2.A0U = num;
                        C7ZN c7zn = (C7ZN) C273418w.A0D(c131276Fw.A0B);
                        C167207rt c167207rt = (C167207rt) pair.first;
                        c7zn.A00(c167207rt.A01, c167207rt.A00.toString(), AbstractC18990nK.A00(pair.second), AbstractC18990nK.A00(c167227rv));
                    } else {
                        if (iIntValue != 2) {
                            z = false;
                            Object obj = pair.first;
                            C24750yX.A0B(obj);
                            A02((C167207rt) obj, c131276Fw);
                            C02M.A00(835274355);
                            return z;
                        }
                        C167227rv c167227rv3 = (C167227rv) pair.second;
                        Integer num2 = C0RG.A0N;
                        C24750yX.A0G(num2, 0);
                        c167227rv3.A0U = num2;
                        C7ZN c7zn2 = (C7ZN) C273418w.A0D(c131276Fw.A0B);
                        C167207rt c167207rt2 = (C167207rt) pair.first;
                        c7zn2.A00(c167207rt2.A01, c167207rt2.A00.toString(), AbstractC18990nK.A00(pair.second), AbstractC18990nK.A00(c167227rv));
                    }
                    if (c167227rv != null) {
                        C167227rv.A01(c167227rv);
                        C167327sI c167327sIA04 = c167227rv.A04();
                        if (c167327sIA04 != null) {
                            c167327sIA04.A1j.set(false);
                        }
                        c167227rv.A0A((C167327sI) c167227rv.A04.get());
                        C167227rv c167227rv4 = c167227rv.A01;
                        if (c167227rv4 != null) {
                            c167227rv4.A0i = false;
                        }
                    }
                    Object obj2 = pair.first;
                    C24750yX.A0B(obj2);
                    A02((C167207rt) obj2, c131276Fw);
                    C02M.A00(835274355);
                    return z;
                }
                i = -211330460;
            }
            C02M.A00(i);
            return false;
        } catch (Throwable th) {
            C02M.A00(121204401);
            throw th;
        }
    }

    public final int A04(String str) {
        C0M4 c0m4 = this.A08.A00;
        Number number = (Number) ((C189188vj) c0m4.get()).A02.A04(str);
        if (number == null && (number = (Number) ((C189188vj) c0m4.get()).A00.A03(str)) == null) {
            return 0;
        }
        return number.intValue();
    }

    public final int A05(String str) {
        if (str == null) {
            return 0;
        }
        C0M4 c0m4 = this.A08.A00;
        Number number = (Number) ((C189188vj) c0m4.get()).A02.A03(str);
        if (number == null && (number = (Number) ((C189188vj) c0m4.get()).A00.A03(str)) == null) {
            return 0;
        }
        return number.intValue();
    }

    public final C167327sI A06(PlayerOrigin playerOrigin, String str) {
        C24750yX.A0G(playerOrigin, 1);
        if (str == null) {
            str = "";
        }
        return A08(new C167207rt(playerOrigin, str)).A04();
    }

    public final C167227rv A07(PlayerOrigin playerOrigin, String str) {
        C24750yX.A0G(playerOrigin, 1);
        C02M.A05("VideoStateManager.getVideoState", 1035762948);
        if (str == null) {
            str = "";
        }
        try {
            C167227rv c167227rvA08 = A08(new C167207rt(playerOrigin, str));
            C02M.A00(647901510);
            return c167227rvA08;
        } catch (Throwable th) {
            C02M.A00(1261735082);
            throw th;
        }
    }

    public final C167227rv A08(C167207rt c167207rt) {
        boolean zA1V;
        C24750yX.A0G(c167207rt, 0);
        C131286Fx c131286Fx = this.A0D;
        C167227rv c167227rv = (C167227rv) c131286Fx.A03(c167207rt);
        if (c167227rv != null) {
            return c167227rv;
        }
        if (AbstractC18130li.A0V(c167207rt.toString(), PlayerOrigin.A0m.toString(), false)) {
            C115585c8 c115585c8 = this.A00;
            if (c115585c8.A1s) {
                zA1V = c115585c8.A1r;
            } else {
                zA1V = C18N.A1V(C1DO.A09, c115585c8.A4q, 36312995029915947L);
                c115585c8.A1r = zA1V;
                c115585c8.A1s = true;
            }
            if (zA1V) {
                Iterator itA10 = AnonymousClass001.A10(c131286Fx.A06());
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    Object key = entryA13.getKey();
                    C24750yX.A0C(key);
                    C167207rt c167207rt2 = (C167207rt) key;
                    C24750yX.A0G(c167207rt2, 0);
                    if (C24750yX.areEqual(c167207rt2.A01, c167207rt.A01) && C24750yX.areEqual(c167207rt2.A00.A00, c167207rt.A00.A00)) {
                        Object value = entryA13.getValue();
                        C24750yX.A0C(value);
                        return (C167227rv) value;
                    }
                }
            }
        }
        return new C167227rv(null);
    }

    public final J0W A09(PlayerOrigin playerOrigin, String str) {
        if (str == null || playerOrigin == null) {
            return null;
        }
        A08(new C167207rt(playerOrigin, str));
        return null;
    }

    public final A79 A0A(PlayerOrigin playerOrigin, String str) {
        if (str == null || playerOrigin == null) {
            return null;
        }
        A08(new C167207rt(playerOrigin, str));
        return null;
    }

    public final ImmutableSet A0B() {
        C02M.A05("VideoStateManager.getVideoStates", 1297963605);
        try {
            ImmutableSet immutableSetA08 = ImmutableSet.A08(this.A0D.A06().values());
            if (immutableSetA08 == null) {
                immutableSetA08 = ImmutableSet.A08(C18170lm.A00);
                C24750yX.A0C(immutableSetA08);
            }
            C02M.A00(1167276953);
            return immutableSetA08;
        } catch (Throwable th) {
            C02M.A00(964286588);
            throw th;
        }
    }

    @Deprecated(message = "")
    public final Object A0C(PlayerOrigin playerOrigin, Class cls, String str) {
        Reference reference;
        if (str == null || playerOrigin == null || (reference = (Reference) A07(playerOrigin, str).A0C.get(cls)) == null) {
            return null;
        }
        return cls.cast(reference.get());
    }

    public final synchronized String A0D(FbUserSession fbUserSession) {
        String strA03;
        C24750yX.A0G(fbUserSession, 0);
        try {
            FbGrootDebugDataModel fbGrootDebugDataModel = this.A0K;
            if (fbGrootDebugDataModel == null) {
                fbGrootDebugDataModel = new FbGrootDebugDataModel(this);
            }
            strA03 = this.A0E.A03(fbGrootDebugDataModel);
            C24750yX.A0C(strA03);
        } catch (AbstractC79203mA e) {
            C18960nH.A0H("VideoStateManager", "Cannot parse Groot debug info", e);
            strA03 = null;
        }
        this.A0K = null;
        return strA03;
    }

    public final void A0E() {
        A0H(null, C17700kr.A00);
    }

    public final void A0F(C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9, String str, boolean z, boolean z2) {
        C7S4 c7s4;
        if (str == null || playerOrigin == null || c6j9 == null) {
            return;
        }
        C7S4 c7s42 = this.A04;
        if (C24750yX.areEqual(c7s42 != null ? c7s42.A03 : null, str)) {
            C7S4 c7s43 = this.A04;
            if (C24750yX.areEqual(c7s43 != null ? c7s43.A01 : null, playerOrigin) && (c7s4 = this.A04) != null && c7s4.A00 == c6i3 && c7s4.A05 == z && c7s4.A04 == z2) {
                return;
            }
        }
        ImmutableMap immutableMap = c6j9.A04;
        if (immutableMap != null) {
            String strA00 = AbstractC36434HSp.A00(180);
            if (immutableMap.containsKey(strA00)) {
                ImmutableMap.Builder builderA0O = C18O.A0O();
                C4GG c4ggA0e = C18N.A0e((ImmutableCollection) immutableMap.keySet());
                while (c4ggA0e.hasNext()) {
                    Object next = c4ggA0e.next();
                    if (!C24750yX.areEqual(next, strA00)) {
                        Object obj = immutableMap.get(next);
                        if (obj == null) {
                            obj = "";
                        }
                        builderA0O.put(next, obj);
                    }
                }
                C6J8 c6j8 = new C6J8(c6j9.A01);
                c6j8.A03(c6j9);
                ImmutableMap immutableMapBuild = builderA0O.build();
                Map map = c6j8.A08;
                map.clear();
                map.putAll(immutableMapBuild);
                c6j9 = c6j8.A01();
            }
        }
        if (c6j9 != null) {
            C273418w.A0C(((C206399qf) C273418w.A0D(this.A09)).A00).currentMonotonicTimestamp();
            C7S4 c7s44 = new C7S4();
            c7s44.A03 = str;
            c7s44.A01 = playerOrigin;
            c7s44.A00 = c6i3;
            c7s44.A02 = c6j9;
            c7s44.A05 = z;
            c7s44.A04 = z2;
            if (!z) {
                SystemClock.elapsedRealtime();
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A04 = c7s44;
            if (z) {
                this.A0I.set(new C167207rt(playerOrigin, str));
            }
        }
    }

    public final void A0G(PlayerOrigin playerOrigin, String str) {
        if (str == null || playerOrigin == null) {
            return;
        }
        A08(new C167207rt(playerOrigin, str));
        C273418w.A0G(this.A05);
    }

    public final void A0H(C167327sI c167327sI, List list) {
        C167327sI c167327sIA04;
        String str;
        C24750yX.A0G(list, 2);
        C4GG c4ggA0e = C18N.A0e(A0B());
        while (c4ggA0e.hasNext()) {
            C167227rv c167227rv = (C167227rv) c4ggA0e.next();
            C6IX c6ixA06 = c167227rv.A06();
            if (c6ixA06 != null && c6ixA06.A00() && (c167327sIA04 = c167227rv.A04()) != null && (c167327sI == null || !c167327sI.equals(c167327sIA04))) {
                if (!c167327sIA04.A1Y.get() && ((str = c167327sIA04.B6J().A01) == null || !AbstractC12100Xa.A15(list, str))) {
                    c167327sIA04.Cgd(EnumC105054wK.A22);
                }
            }
        }
    }

    public final void A0I(String str) {
        C167207rt c167207rt;
        C02M.A05("VideoStateManager.maybeEndTransitionMarker", 1367600351);
        try {
            Pair pair = (Pair) this.A0G.peekLast();
            C24750yX.areEqual((pair == null || (c167207rt = (C167207rt) pair.first) == null) ? null : c167207rt.A01, str);
            C02M.A00(823144906);
        } catch (Throwable th) {
            C02M.A00(-483459099);
            throw th;
        }
    }

    public final void A0J(String str, int i) {
        if (str != null) {
            ((C189188vj) C273418w.A0D(this.A08)).A00.A05(str, Integer.valueOf(i));
        }
    }

    public final void A0K(String str, int i) {
        ((C189188vj) C273418w.A0D(this.A08)).A02.A05(str, Integer.valueOf(i));
    }

    public final void A0L(String str, int i, int i2, int i3, boolean z) {
        if (i2 > 0 || i > 0 || i3 > 0) {
            C1BN.A09();
            C17340kF c17340kF = ((C189188vj) C273418w.A0D(this.A08)).A01;
            C200319e1 c200319e1 = new C200319e1();
            c200319e1.A01 = i;
            c200319e1.A00 = i2;
            c200319e1.A02 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c17340kF.A05(str, c200319e1);
        }
    }

    public final boolean A0M(C167227rv c167227rv) {
        C02M.A05("VideoStateManager.resetCurrentTransition", 1929773695);
        try {
            boolean zA03 = A03(c167227rv, this);
            C02M.A00(-815536586);
            return zA03;
        } catch (Throwable th) {
            C02M.A00(1939364732);
            throw th;
        }
    }
}
