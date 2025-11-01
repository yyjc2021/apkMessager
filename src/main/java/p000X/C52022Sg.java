package p000X;

import android.content.Context;
import android.util.Pair;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxTrayRendered;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.2Sg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C52022Sg extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public LifecycleOwner A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C44791xx A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC881948z A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC90114Ij A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27542Cx3 A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C4DP A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C2QP A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A08;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A09;

    public C52022Sg() {
        super("FriendsInboxUnitSection");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007f A[LOOP:1: B:16:0x0079->B:18:0x007f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C45141yZ A00(C44101wk c44101wk, @Prop ImmutableList immutableList, @Prop FbUserSession fbUserSession, @Prop MigColorScheme migColorScheme, @Prop LifecycleOwner lifecycleOwner, @Prop C27542Cx3 c27542Cx3, @Prop C4DP c4dp) {
        C4GG it;
        C45131yY c45131yY;
        C78453ki c78453ki;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(immutableList, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(migColorScheme, 3);
        C24750yX.A0G(lifecycleOwner, 4);
        C272118f.A01(68148);
        C31991Xn c31991Xn = (C31991Xn) C272118f.A01(68262);
        Iterator<E> it2 = immutableList.iterator();
        boolean z = false;
        int i = 0;
        while (it2.hasNext()) {
            C2SJ c2sj = (C2SJ) it2.next();
            if (c2sj.A00 == 0 && ((c78453ki = c2sj.A02) == null || c78453ki.A06 == null)) {
                if (i != -1 && ((MobileConfigUnsafeContext) C31991Xn.A01(c31991Xn)).Ac4(72340009621000077L)) {
                    z = true;
                }
                boolean zAc4 = ((MobileConfigUnsafeContext) C31991Xn.A01(c31991Xn)).Ac4(72340009621983127L);
                C2Q1 c2q1A00 = C2Q0.A00(c44101wk);
                ImmutableList.Builder builder = ImmutableList.builder();
                it = immutableList.iterator();
                C24750yX.A0C(it);
                while (it.hasNext()) {
                    builder.add((Object) new Pair(migColorScheme, it.next()));
                }
                ImmutableList immutableListBuild = builder.build();
                C24750yX.A0C(immutableListBuild);
                c2q1A00.A06(immutableListBuild);
                C1GE c1ge = C1GE.A02;
                c2q1A00.A04(AbstractC90174Ip.A05(c1ge, c44101wk, C52022Sg.class, "FriendsInboxUnitSection", null, 947264300));
                c2q1A00.A03(AbstractC90174Ip.A05(c1ge, c44101wk, C52022Sg.class, "FriendsInboxUnitSection", null, 851046848));
                c2q1A00.A05(AbstractC90174Ip.A05(c1ge, c44101wk, C52022Sg.class, "FriendsInboxUnitSection", new Object[]{Boolean.valueOf(z), Boolean.valueOf(zAc4)}, 239257522));
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342990319789447L)) {
                    c45131yY = new C45131yY();
                } else {
                    C24411BfM c24411BfM = new C24411BfM();
                    c24411BfM.A03 = migColorScheme;
                    c24411BfM.A00 = lifecycleOwner;
                    c24411BfM.A01 = fbUserSession;
                    c24411BfM.A02 = c27542Cx3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c45131yY = new C45131yY();
                    C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
                    c51502PvA00.A05(c24411BfM);
                    ((C4DK) c51502PvA00).A00.A07 = "quick_snap_section";
                    c45131yY.A01(c51502PvA00.A01());
                }
                c45131yY.A00(c2q1A00);
                C45141yZ c45141yZ = c45131yY.A00;
                C24750yX.A0C(c45141yZ);
                return c45141yZ;
            }
            i++;
        }
        boolean zAc42 = ((MobileConfigUnsafeContext) C31991Xn.A01(c31991Xn)).Ac4(72340009621983127L);
        C2Q1 c2q1A002 = C2Q0.A00(c44101wk);
        ImmutableList.Builder builder2 = ImmutableList.builder();
        it = immutableList.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
        }
        ImmutableList immutableListBuild2 = builder2.build();
        C24750yX.A0C(immutableListBuild2);
        c2q1A002.A06(immutableListBuild2);
        C1GE c1ge2 = C1GE.A02;
        c2q1A002.A04(AbstractC90174Ip.A05(c1ge2, c44101wk, C52022Sg.class, "FriendsInboxUnitSection", null, 947264300));
        c2q1A002.A03(AbstractC90174Ip.A05(c1ge2, c44101wk, C52022Sg.class, "FriendsInboxUnitSection", null, 851046848));
        c2q1A002.A05(AbstractC90174Ip.A05(c1ge2, c44101wk, C52022Sg.class, "FriendsInboxUnitSection", new Object[]{Boolean.valueOf(z), Boolean.valueOf(zAc42)}, 239257522));
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342990319789447L)) {
        }
        c45131yY.A00(c2q1A002);
        C45141yZ c45141yZ2 = c45131yY.A00;
        C24750yX.A0C(c45141yZ2);
        return c45141yZ2;
    }

    public static final boolean A01(C2SJ c2sj, C2SJ c2sj2) {
        int i = c2sj.A00;
        if (i == 0) {
            if (c2sj2.A00 != 0) {
                return false;
            }
            C78453ki c78453ki = c2sj.A02;
            C24750yX.A0K(c78453ki, "null cannot be cast to non-null type com.facebook.messaging.montage.inboxunit.activenow.model.FriendsInboxUnitActiveNowItem");
            C78453ki c78453ki2 = c2sj2.A02;
            C24750yX.A0K(c78453ki2, "null cannot be cast to non-null type com.facebook.messaging.montage.inboxunit.activenow.model.FriendsInboxUnitActiveNowItem");
            return c78453ki.Baq(c78453ki2);
        }
        if (i == 3) {
            if (c2sj2.A00 != 3) {
                return false;
            }
            C24750yX.A0K(null, "null cannot be cast to non-null type com.facebook.messaging.montage.inboxunit.InboxMontageItem");
            throw C0RU.createAndThrow();
        }
        if (i == 8) {
            if (c2sj2.A00 != 8) {
                return false;
            }
            C35801gd c35801gd = c2sj.A04;
            C24750yX.A0K(c35801gd, "null cannot be cast to non-null type com.facebook.messaging.montage.inboxunit.activenow.model.InboxStatusComposeItem");
            C35801gd c35801gd2 = c2sj2.A04;
            C24750yX.A0K(c35801gd2, "null cannot be cast to non-null type com.facebook.messaging.montage.inboxunit.activenow.model.InboxStatusComposeItem");
            return c35801gd.Baq(c35801gd2);
        }
        if (i == 15) {
            if (c2sj2.A00 != 15) {
                return false;
            }
            C78463kj c78463kj = c2sj.A07;
            C24750yX.A0K(c78463kj, "null cannot be cast to non-null type com.facebook.messaging.tray.combinedpogs.model.CombinedOnlineNowPogItem");
            C78463kj c78463kj2 = c2sj2.A07;
            C24750yX.A0K(c78463kj2, "null cannot be cast to non-null type com.facebook.messaging.tray.combinedpogs.model.CombinedOnlineNowPogItem");
            return c78463kj.Baq(c78463kj2);
        }
        int i2 = c2sj2.A00;
        if (i != 16) {
            return i == i2;
        }
        if (i2 != 16) {
            return false;
        }
        C78473kk c78473kk = c2sj.A08;
        C24750yX.A0K(c78473kk, "null cannot be cast to non-null type com.facebook.messaging.tray.combinedpogs.model.CombinedSeeMorePogItem");
        C78473kk c78473kk2 = c2sj2.A08;
        C24750yX.A0K(c78473kk2, "null cannot be cast to non-null type com.facebook.messaging.tray.combinedpogs.model.CombinedSeeMorePogItem");
        return c78473kk.Baq(c78473kk2);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00e5  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        boolean z;
        C78453ki c78453ki;
        boolean zEquals;
        int i = c89744Gn.A01;
        if (i != 239257522) {
            if (i == 851046848) {
                C82803sj c82803sj = (C82803sj) obj;
                Object obj2 = c82803sj.A01;
                Object obj3 = c82803sj.A00;
                C24750yX.A0G(obj2, 1);
                C24750yX.A0G(obj3, 2);
                zEquals = obj2.equals(obj3);
            } else {
                if (i != 947264300) {
                    return null;
                }
                C2QD c2qd = (C2QD) obj;
                Pair pair = (Pair) c2qd.A01;
                Pair pair2 = (Pair) c2qd.A00;
                C24750yX.A0G(pair, 1);
                C24750yX.A0G(pair2, 2);
                C2SJ c2sj = (C2SJ) pair.second;
                C2SJ c2sj2 = (C2SJ) pair2.second;
                if (c2sj == null || c2sj2 == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                zEquals = A01(c2sj, c2sj2);
            }
            return Boolean.valueOf(zEquals);
        }
        C2QO c2qo = (C2QO) obj;
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        Pair pair3 = (Pair) c2qo.A01;
        int i2 = c2qo.A00;
        Object[] objArr = c89744Gn.A03;
        boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
        boolean zBooleanValue2 = ((Boolean) objArr[1]).booleanValue();
        C52022Sg c52022Sg = (C52022Sg) c4aq;
        FbUserSession fbUserSession = c52022Sg.A01;
        C44791xx c44791xx = c52022Sg.A02;
        C2QP c2qp = c52022Sg.A07;
        InterfaceC90114Ij interfaceC90114Ij = c52022Sg.A04;
        InterfaceC881948z interfaceC881948z = c52022Sg.A03;
        MigColorScheme migColorScheme = c52022Sg.A08;
        C4DP c4dp = c52022Sg.A06;
        ImmutableList immutableList = c52022Sg.A09;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c44791xx, 2);
        C24750yX.A0G(c2qp, 3);
        C24750yX.A0G(interfaceC90114Ij, 4);
        C24750yX.A0G(interfaceC881948z, 5);
        C24750yX.A0G(migColorScheme, 6);
        C24750yX.A0G(c4dp, 7);
        C24750yX.A0G(immutableList, 8);
        C24750yX.A0G(pair3, 9);
        C52132Ss c52132Ss = (C52132Ss) C272118f.A01(67427);
        int i3 = -1;
        if (i2 != -1) {
            Iterator<E> it = immutableList.iterator();
            int i4 = 0;
            while (it.hasNext()) {
                C2SJ c2sj3 = (C2SJ) it.next();
                if (c2sj3.A00 == 0 && ((c78453ki = c2sj3.A02) == null || c78453ki.A06 == null)) {
                    i3 = i4;
                    break;
                }
                i4++;
            }
            if (i2 == i3) {
                z = zBooleanValue;
            }
        }
        Object obj4 = pair3.second;
        C24750yX.A0B(obj4);
        C1GB c1gbA00 = C52132Ss.A00(fbUserSession, c41681s6, c44791xx, c52132Ss, interfaceC881948z, (C2SJ) obj4, interfaceC90114Ij, c4dp, null, c2qp, migColorScheme, z, zBooleanValue2);
        if (c1gbA00 == null) {
            return null;
        }
        C2Q5 c2q5 = new C2Q5();
        c2q5.A00 = c1gbA00;
        return new C2Q6(c2q5);
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        ((C52032Sh) abstractC64162vT2).A00 = ((C52032Sh) abstractC64162vT).A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0271 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x026b  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0X(C45201yg c45201yg, C44101wk c44101wk, int i, int i2, int i3, long j, boolean z, boolean z2) {
        Integer num;
        C78453ki c78453ki;
        C56512ft c56512ft;
        C52032Sh c52032Sh = (C52032Sh) super.A03;
        FbUserSession fbUserSession = this.A01;
        ImmutableList immutableList = this.A09;
        ImmutableList immutableList2 = c52032Sh.A00;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c45201yg, 6);
        C24750yX.A0G(fbUserSession, 8);
        C24750yX.A0G(immutableList, 9);
        C24750yX.A0G(immutableList2, 10);
        C272118f.A01(68148);
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342990319789447L) && i == 0) {
            AbstractC90174Ip.A0M(c44101wk, "quick_snap_section", 0, -C09670Ly.A01(D24.A00(fbUserSession) * c44101wk.A0C.getResources().getDisplayMetrics().density * 0.75f));
        }
        C55062d0 c55062d0 = (C55062d0) C1C7.A01(null, null, fbUserSession, 68024);
        C21C c21c = (C21C) C1C7.A01(null, null, fbUserSession, 100807);
        C26I c26i = (C26I) C1C7.A01(null, null, fbUserSession, 67940);
        synchronized (c21c.A00) {
        }
        Context context = c26i.A00;
        float f = context.getResources().getDisplayMetrics().widthPixels;
        C24750yX.A0C(context.getResources());
        int iA01 = C09670Ly.A01((f / AbstractC81593qX.A04(r1, 75.0f)) - 1.0f);
        int iA00 = AbstractC120545mB.A00(immutableList2, immutableList, Integer.MAX_VALUE);
        int iA002 = AbstractC120545mB.A00(immutableList2, immutableList, iA01);
        C4GG it = immutableList.iterator();
        C24750yX.A0C(it);
        int i4 = 0;
        while (it.hasNext()) {
            int i5 = ((C2SJ) it.next()).A00;
            if (i5 == 6 || i5 == 0) {
                i4++;
            }
        }
        if (!immutableList.isEmpty() && (!((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c55062d0.A03.A00.get())).Ac4(72340009616674677L) || ((C56442fb) c55062d0.A08.A00.get()).A01)) {
            boolean z3 = immutableList instanceof Collection;
            int i6 = 0;
            if (!z3 || !immutableList.isEmpty()) {
                Iterator<E> it2 = immutableList.iterator();
                while (it2.hasNext()) {
                    C2SJ c2sj = (C2SJ) it2.next();
                    C78453ki c78453ki2 = c2sj.A02;
                    if ((c78453ki2 != null && c78453ki2.A03() != null) || ((c56512ft = c2sj.A06) != null && c56512ft.A02 != null)) {
                        i6++;
                        if (i6 < 0) {
                            AbstractC16250gj.A1K();
                            throw C0RU.createAndThrow();
                        }
                    }
                }
            }
            boolean z4 = false;
            if (!z3 || !immutableList.isEmpty()) {
                Iterator<E> it3 = immutableList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    } else if (((C2SJ) it3.next()).A00 == 6) {
                        z4 = true;
                        break;
                    }
                }
            }
            if (z4) {
                int size = immutableList.size();
                C31941Xh c31941Xh = (C31941Xh) c55062d0.A01.A00.get();
                synchronized (c31941Xh) {
                    if (!c31941Xh.A02) {
                        c31941Xh.A02 = true;
                        C31941Xh.A01(c31941Xh, "cc_render_end", "cc_render_end");
                    }
                }
                ((C31931Xg) c55062d0.A04.A00.get()).A02("close_connections", size, i6);
                ((C1RX) c55062d0.A07.A00.get()).A0e("close_connections", size, i6);
                C1ON.A00().Cjl(new OnInboxTrayRendered("close_connections", size));
                ((AnonymousClass214) c55062d0.A06.A00.get()).A02("FriendsInboxUnitSectionSpec", "%d close contact items rendered", Integer.valueOf(size));
            }
            int iA003 = C55062d0.A00(immutableList);
            if (iA003 > 0) {
                C31941Xh c31941Xh2 = (C31941Xh) c55062d0.A01.A00.get();
                synchronized (c31941Xh2) {
                    if (C31941Xh.A00(c31941Xh2).isMarkerOn(91358261, true)) {
                        synchronized (c31941Xh2) {
                            C31941Xh.A02(c31941Xh2, "view_render_end", new String[0], iA003);
                            if (c31941Xh2.A00 != null) {
                                C31941Xh.A00(c31941Xh2).markerEnd(91358261, (short) 2);
                            }
                        }
                    }
                }
                ((C31931Xg) c55062d0.A04.A00.get()).A02("active_now", iA003, i6);
                ((C1RX) c55062d0.A07.A00.get()).A0e("active_now", iA003, i6);
                C1ON.A00().Cjl(new OnInboxTrayRendered("active_now", iA003));
                ((AnonymousClass214) c55062d0.A06.A00.get()).A02("FriendsInboxUnitSectionSpec", "%d active now items rendered", Integer.valueOf(iA003));
            }
        }
        int iA004 = C55062d0.A00(immutableList2);
        if (iA00 != 0) {
            C4GG it4 = immutableList.iterator();
            C24750yX.A0C(it4);
            int i7 = 0;
            int i8 = 0;
            while (it4.hasNext()) {
                C2SJ c2sj2 = (C2SJ) it4.next();
                if (c2sj2.A00 == 0 && (c78453ki = c2sj2.A02) != null) {
                    if (c78453ki.A09) {
                        i7++;
                    } else if (c78453ki.A0A) {
                        i8++;
                    }
                }
            }
            if (iA004 == 0) {
                num = (i7 == 0 && i8 == 0) ? C0RG.A00 : C0RG.A0C;
                C26J c26j = C26J.A02;
                synchronized (c26i) {
                    C24750yX.A0G(num, 1);
                    C26K c26k = (C26K) c26i.A02.get(c26j);
                    if (c26k != null && !c26k.A02) {
                        String str = c26k.A03;
                        int i9 = c26k.A00;
                        long jNow = ((InterfaceC17960lN) c26i.A01.A00.get()).now();
                        long j2 = c26k.A01;
                        long j3 = j2 == -1 ? 0L : jNow - j2;
                        C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) C272118f.A01(16518)), C1OD.A02, "msgr_an_tray_update");
                        if (c62112rgA00.isSampled()) {
                            c62112rgA00.A7f("msgr_an_tray_session_id", str);
                            c62112rgA00.A7f("surface_type", "inbox_tray");
                            int iIntValue = num.intValue();
                            c62112rgA00.A7f(AbstractC36434HSp.A00(132), iIntValue != 0 ? iIntValue != 1 ? "full_update" : "partial_update" : "close_connection");
                            c62112rgA00.A6X("sequence_number", Long.valueOf(i9));
                            c62112rgA00.A6X("num_of_updates", Long.valueOf(iA00));
                            c62112rgA00.A6X("num_of_updates_seen", Long.valueOf(iA002));
                            c62112rgA00.A6X("num_of_active_now", Long.valueOf(i7));
                            c62112rgA00.A6X("num_of_recently_active", Long.valueOf(i8));
                            c62112rgA00.A6X("time_from_previous_update", Long.valueOf(j3));
                            c62112rgA00.A6X("total_tray_inventory", Long.valueOf(i4));
                            c62112rgA00.Beo();
                        }
                        c26k.A00++;
                        c26k.A01 = jNow;
                    }
                }
            } else {
                if (i7 != 0 || i8 != 0) {
                    num = C0RG.A01;
                }
                C26J c26j2 = C26J.A02;
                synchronized (c26i) {
                }
            }
        }
        if (c44101wk.A0V() != null) {
            c44101wk.A0R(new C52122Sr(new Object[]{immutableList}, Integer.MIN_VALUE));
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        ((C52032Sh) super.A03).A00 = ImmutableList.m410of();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC90174Ip
    public void A0f(C44101wk c44101wk, int i, int i2, int i3, int i4, int i5) throws NumberFormatException {
        ImmutableList immutableListM410of;
        FbUserSession fbUserSession = this.A01;
        ImmutableList immutableList = this.A09;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(fbUserSession, 6);
        C24750yX.A0G(immutableList, 7);
        AbstractC272018e.A05(32865);
        Map map = (Map) ((C36001gz) C1C7.A01(c44101wk.A0C, null, fbUserSession, 16665)).A03.get(EnumC36231hP.A0C);
        try {
            long j = Long.parseLong(((FbUserSessionImpl) fbUserSession).A00);
            ImmutableList.Builder builder = new ImmutableList.Builder();
            C35991gy c35991gy = (C35991gy) C272118f.A01(67888);
            double dAkJ = i == 0 ? ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c35991gy.A01.A00.get())).AkJ(37157072046719332L) : ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c35991gy.A01.A00.get())).AkJ(37157072046588259L);
            while (i < immutableList.size() && i <= i2) {
                C2SJ c2sj = (C2SJ) immutableList.get(i);
                if (c2sj.A00 == 0) {
                    C78453ki c78453ki = c2sj.A02;
                    Preconditions.checkNotNull(c78453ki);
                    if (c78453ki.A04() != null) {
                        String str = c78453ki.A04().A17;
                        if (((map == null || !map.containsKey(str)) ? 1.0d : C18N.A00(map.get(str))) >= dAkJ) {
                            builder.add((Object) ThreadKey.A0N(Long.parseLong(str), j));
                        }
                    }
                }
                i++;
            }
            immutableListM410of = builder.build();
        } catch (NumberFormatException unused) {
            immutableListM410of = ImmutableList.m410of();
        }
        C24750yX.A0C(immutableListM410of);
        if (immutableListM410of.isEmpty()) {
            return;
        }
        ((C476427v) C272118f.A01(67668)).A03(new C125045uZ(immutableListM410of));
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        return A00(c44101wk, this.A09, this.A01, this.A08, this.A00, this.A05, this.A06);
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C52032Sh();
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        AbstractC874845h abstractC874845hA0k = super.A0k(z);
        if (!z) {
            abstractC874845hA0k.A03 = new C52032Sh();
        }
        return abstractC874845hA0k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C52022Sg c52022Sg = (C52022Sg) abstractC874845h;
                InterfaceC881948z interfaceC881948z = this.A03;
                InterfaceC881948z interfaceC881948z2 = c52022Sg.A03;
                if (interfaceC881948z == null) {
                    if (interfaceC881948z2 != null) {
                        return false;
                    }
                }
                C4DP c4dp = this.A06;
                C4DP c4dp2 = c52022Sg.A06;
                if (c4dp != null) {
                    if (!c4dp.equals(c4dp2)) {
                        return false;
                    }
                } else if (c4dp2 != null) {
                    return false;
                }
                ImmutableList immutableList = this.A09;
                ImmutableList immutableList2 = c52022Sg.A09;
                if (immutableList != null) {
                    if (!immutableList.equals(immutableList2)) {
                        return false;
                    }
                } else if (immutableList2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A01;
                FbUserSession fbUserSession2 = c52022Sg.A01;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                C44791xx c44791xx = this.A02;
                C44791xx c44791xx2 = c52022Sg.A02;
                if (c44791xx != null) {
                    if (!c44791xx.equals(c44791xx2)) {
                        return false;
                    }
                } else if (c44791xx2 != null) {
                    return false;
                }
                C2QP c2qp = this.A07;
                C2QP c2qp2 = c52022Sg.A07;
                if (c2qp != null) {
                    if (!c2qp.equals(c2qp2)) {
                        return false;
                    }
                } else if (c2qp2 != null) {
                    return false;
                }
                LifecycleOwner lifecycleOwner = this.A00;
                LifecycleOwner lifecycleOwner2 = c52022Sg.A00;
                if (lifecycleOwner != null) {
                    if (!lifecycleOwner.equals(lifecycleOwner2)) {
                        return false;
                    }
                } else if (lifecycleOwner2 != null) {
                    return false;
                }
                MigColorScheme migColorScheme = this.A08;
                MigColorScheme migColorScheme2 = c52022Sg.A08;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                InterfaceC90114Ij interfaceC90114Ij = this.A04;
                InterfaceC90114Ij interfaceC90114Ij2 = c52022Sg.A04;
                if (interfaceC90114Ij != null) {
                    if (!interfaceC90114Ij.equals(interfaceC90114Ij2)) {
                        return false;
                    }
                } else if (interfaceC90114Ij2 != null) {
                    return false;
                }
                C27542Cx3 c27542Cx3 = this.A05;
                C27542Cx3 c27542Cx32 = c52022Sg.A05;
                if (c27542Cx3 != null) {
                    if (!c27542Cx3.equals(c27542Cx32)) {
                        return false;
                    }
                } else if (c27542Cx32 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
