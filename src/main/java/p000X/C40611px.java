package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.messaging.rtc.links.api.VideoChatLinkRingableParticipant;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.1px */
/* loaded from: classes2.dex */
public final class C40611px {
    public int A00;
    public VideoChatLink A01;
    public ImmutableList A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public C3Bw A0A;
    public boolean A0B;
    public final C0M4 A0C;
    public final C0M4 A0D;
    public final C0M4 A0E;
    public final C0M4 A0F;
    public final C0M4 A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C1q0 A0L;
    public final C4I1 A0M;
    public final Set A0N;
    public final Context A0O;
    public final FbUserSession A0P;
    public final C4BO A0Q;
    public final C1q2 A0R;
    public final C1q0 A0S;
    public final C4H8 A0T;

    public C40611px(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0P = fbUserSession;
        this.A0I = C273318u.A00(148183);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        this.A0J = C273318u.A01(contextA00, 148488);
        Context contextA002 = FbInjector.A00();
        C24750yX.A0C(contextA002);
        this.A0O = contextA002;
        this.A0K = C273518x.A00(16426);
        C273418w c273418wA00 = C273318u.A00(100204);
        this.A0H = c273418wA00;
        c273418wA00.A00.get();
        this.A0S = new C1q0(contextA002, new C4AF() { // from class: X.1pz
            public C40631pz() {
            }

            @Override // p000X.C4AF
            public /* bridge */ /* synthetic */ void AUq(Object obj) {
                EnumC32488FMg enumC32488FMg = (EnumC32488FMg) obj;
                C24750yX.A0G(enumC32488FMg, 0);
                C40611px c40611px = this.A00;
                VideoChatLink videoChatLink = c40611px.A01;
                if (videoChatLink == null || enumC32488FMg == videoChatLink.A04) {
                    return;
                }
                long j = videoChatLink.A02;
                ImmutableList immutableList = videoChatLink.A07;
                Long l = videoChatLink.A0C;
                boolean z = videoChatLink.A0R;
                String str = videoChatLink.A0D;
                User user = videoChatLink.A06;
                String str2 = videoChatLink.A0E;
                String str3 = videoChatLink.A0F;
                Integer num = videoChatLink.A0B;
                String str4 = videoChatLink.A0G;
                String str5 = videoChatLink.A0H;
                boolean z2 = videoChatLink.A0S;
                boolean z3 = videoChatLink.A0T;
                boolean z4 = videoChatLink.A0U;
                boolean z5 = videoChatLink.A0V;
                boolean z6 = videoChatLink.A0W;
                boolean z7 = videoChatLink.A0X;
                boolean z8 = videoChatLink.A0Y;
                boolean z9 = videoChatLink.A0Z;
                boolean z10 = videoChatLink.A0a;
                boolean z11 = videoChatLink.A0b;
                boolean z12 = videoChatLink.A0c;
                boolean z13 = videoChatLink.A0d;
                boolean z14 = videoChatLink.A0e;
                boolean z15 = videoChatLink.A0f;
                boolean z16 = videoChatLink.A0g;
                long j2 = videoChatLink.A03;
                String str6 = videoChatLink.A0I;
                String str7 = videoChatLink.A0J;
                C31275Ejv c31275Ejv = videoChatLink.A05;
                String str8 = videoChatLink.A0K;
                String str9 = videoChatLink.A0L;
                String str10 = videoChatLink.A0M;
                String str11 = videoChatLink.A0N;
                ImmutableList immutableList2 = videoChatLink.A08;
                ImmutableList immutableList3 = videoChatLink.A09;
                boolean z17 = videoChatLink.A0h;
                boolean z18 = videoChatLink.A0i;
                C40611px.A04(c40611px, new VideoChatLink(enumC32488FMg, c31275Ejv, user, immutableList, immutableList2, immutableList3, videoChatLink.A0A, num, l, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, videoChatLink.A0O, videoChatLink.A0P, C18N.A0y(videoChatLink.A0Q), videoChatLink.A00, videoChatLink.A01, j, j2, z, z2, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, z13, z14, z15, z16, z17, z18));
                Iterator it = c40611px.A0N.iterator();
                while (it.hasNext()) {
                    ((AbstractC89654Ge) it.next()).A09();
                }
            }
        }, (ScheduledExecutorService) this.A0K.A00.get());
        this.A0N = new CopyOnWriteArraySet();
        C2u1 c2u1 = new C2u1(this, 0);
        this.A0Q = c2u1;
        C1q1 c1q1 = new C4IT() { // from class: X.1q1
            public C1q1() {
            }

            @Override // p000X.C4H8
            public void CJD() {
                C40611px c40611px = this.A00;
                C40611px.A03(c40611px);
                C40611px.A01(c40611px);
            }

            @Override // p000X.C4IT, p000X.C4H8
            public void CJE() {
                C40611px.A01(this.A00);
            }

            @Override // p000X.C4IT, p000X.C4H8
            public void CJG() {
                C40611px c40611px = this.A00;
                C40611px.A03(c40611px);
                C40611px.A01(c40611px);
            }
        };
        this.A0T = c1q1;
        this.A0R = new C1q2(this);
        this.A0M = new C187198rN(this, 0);
        this.A0C = AbstractC29061Hl.A02(fbUserSession, 68187);
        this.A0D = AbstractC29061Hl.A02(fbUserSession, 65971);
        this.A0F = AbstractC29061Hl.A02(fbUserSession, 100574);
        this.A0E = AbstractC29061Hl.A02(fbUserSession, 65715);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 65714);
        C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A0G = c273418wA022;
        this.A0H.A00.get();
        this.A0L = new C1q0(contextA002, new C4AF() { // from class: X.1q3
            public C40641q3() {
            }

            /* JADX WARN: Removed duplicated region for block: B:250:0x0230  */
            @Override // p000X.C4AF
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ void AUq(Object obj) {
                ImmutableList immutableListA02;
                C68713Cs c68713Cs = (C68713Cs) obj;
                C24750yX.A0G(c68713Cs, 0);
                C40611px c40611px = this.A00;
                VideoChatLink videoChatLink = c40611px.A01;
                if (videoChatLink != null) {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    if (!Objects.equal(c68713Cs.A06, videoChatLink.A0M)) {
                        C1C4.A03(builder, 1);
                    }
                    if (!Objects.equal(c68713Cs.A05, videoChatLink.A0E)) {
                        C1C4.A03(builder, 2);
                    }
                    if (c68713Cs.A01 != videoChatLink.A04) {
                        C1C4.A03(builder, 3);
                    }
                    if (c68713Cs.A07 != videoChatLink.A0S) {
                        C1C4.A03(builder, 5);
                    }
                    if (c68713Cs.A0A != videoChatLink.A0Y) {
                        C1C4.A03(builder, 6);
                    }
                    if (!Objects.equal(c68713Cs.A03, videoChatLink.A07)) {
                        C1C4.A03(builder, 10);
                    }
                    if (videoChatLink.A02 != c68713Cs.A00) {
                        C1C4.A03(builder, 9);
                    }
                    ImmutableList immutableList = videoChatLink.A08;
                    ImmutableList immutableList2 = c68713Cs.A04;
                    if (immutableList != null) {
                        if (immutableList2 != null) {
                            C1F6 c1f6 = new C1F6();
                            C1F6 c1f62 = new C1F6();
                            C4GG it = immutableList.iterator();
                            while (it.hasNext()) {
                                c1f6.A08(((VideoChatLinkRingableParticipant) it.next()).A00.A17);
                            }
                            C4GG it2 = immutableList2.iterator();
                            while (it2.hasNext()) {
                                c1f62.A08(((VideoChatLinkRingableParticipant) it2.next()).A00.A17);
                            }
                            if (!Objects.equal(c1f6.build(), c1f62.build())) {
                                C1C4.A03(builder, 8);
                            }
                        }
                    } else if (immutableList2 != null) {
                    }
                    if (!Objects.equal(Boolean.valueOf(c68713Cs.A08), Boolean.valueOf(videoChatLink.A0V))) {
                        C1C4.A03(builder, 13);
                    }
                    if (!Objects.equal(Boolean.valueOf(c68713Cs.A0B), Boolean.valueOf(videoChatLink.A0Z))) {
                        C1C4.A03(builder, 14);
                    }
                    C31275Ejv c31275Ejv = c68713Cs.A02;
                    String strA0v = c31275Ejv == null ? null : c31275Ejv.A0v(GraphQLStringDefUtil.A00(), "GraphQLRoomsLiveStreamStatus", 756133218);
                    C31275Ejv c31275Ejv2 = videoChatLink.A05;
                    if (!Objects.equal(strA0v, c31275Ejv2 != null ? c31275Ejv2.A0v(GraphQLStringDefUtil.A00(), "GraphQLRoomsLiveStreamStatus", 756133218) : null)) {
                        C1C4.A03(builder, 11);
                    }
                    if (c68713Cs.A09 != videoChatLink.A0X) {
                        C1C4.A03(builder, 7);
                    }
                    ImmutableList immutableListA01 = C1C4.A01(builder);
                    if (!immutableListA01.isEmpty()) {
                        VideoChatLink videoChatLink2 = c40611px.A01;
                        if (videoChatLink2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        Long l = videoChatLink2.A0C;
                        boolean z = videoChatLink2.A0R;
                        String str = videoChatLink2.A0D;
                        User user = videoChatLink2.A06;
                        String str2 = videoChatLink2.A0F;
                        Integer num = videoChatLink2.A0B;
                        String str3 = videoChatLink2.A0G;
                        String str4 = videoChatLink2.A0H;
                        boolean z2 = videoChatLink2.A0T;
                        boolean z3 = videoChatLink2.A0U;
                        boolean z4 = videoChatLink2.A0W;
                        boolean z5 = videoChatLink2.A0a;
                        boolean z6 = videoChatLink2.A0b;
                        boolean z7 = videoChatLink2.A0c;
                        boolean z8 = videoChatLink2.A0d;
                        boolean z9 = videoChatLink2.A0e;
                        boolean z10 = videoChatLink2.A0f;
                        boolean z11 = videoChatLink2.A0g;
                        long j = videoChatLink2.A03;
                        String str5 = videoChatLink2.A0I;
                        String str6 = videoChatLink2.A0J;
                        String str7 = videoChatLink2.A0K;
                        String str8 = videoChatLink2.A0L;
                        String str9 = videoChatLink2.A0N;
                        ImmutableList immutableList3 = videoChatLink2.A09;
                        boolean z12 = videoChatLink2.A0h;
                        boolean z13 = videoChatLink2.A0i;
                        ImmutableList immutableList4 = videoChatLink2.A0A;
                        String str10 = videoChatLink2.A0O;
                        String str11 = videoChatLink2.A0P;
                        int i = videoChatLink2.A00;
                        int i2 = videoChatLink2.A01;
                        HashSet hashSetA0y = C18N.A0y(videoChatLink2.A0Q);
                        String str12 = c68713Cs.A06;
                        String str13 = c68713Cs.A05;
                        EnumC32488FMg enumC32488FMg = c68713Cs.A01;
                        boolean z14 = c68713Cs.A07;
                        boolean z15 = c68713Cs.A0A;
                        boolean z16 = c68713Cs.A09;
                        ImmutableList immutableList5 = c68713Cs.A04;
                        long j2 = c68713Cs.A00;
                        ImmutableList immutableList6 = c68713Cs.A03;
                        C2N6.A07(immutableList6, ECE.A00(414));
                        C40611px.A04(c40611px, new VideoChatLink(enumC32488FMg, c68713Cs.A02, user, immutableList6, immutableList5, immutableList3, immutableList4, num, l, str, str13, str2, str3, str4, str5, str6, str7, str8, str12, str9, str10, str11, hashSetA0y, i, i2, j2, j, z, z14, z2, z3, c68713Cs.A08, z4, z16, z15, c68713Cs.A0B, z5, z6, z7, z8, z9, z10, z11, z12, z13));
                    }
                    if (C18O.A1Z(immutableListA01, 1)) {
                        Iterator it3 = c40611px.A0N.iterator();
                        while (it3.hasNext()) {
                            it3.next();
                        }
                    }
                    if (C18O.A1Z(immutableListA01, 6)) {
                        Iterator it4 = c40611px.A0N.iterator();
                        while (it4.hasNext()) {
                            ((AbstractC89654Ge) it4.next()).A07();
                        }
                    }
                    if (C18O.A1Z(immutableListA01, 3)) {
                        Iterator it5 = c40611px.A0N.iterator();
                        while (it5.hasNext()) {
                            ((AbstractC89654Ge) it5.next()).A09();
                        }
                    }
                    if (C18O.A1Z(immutableListA01, 10)) {
                        Iterator it6 = c40611px.A0N.iterator();
                        while (it6.hasNext()) {
                            ((AbstractC89654Ge) it6.next()).A03();
                        }
                        C40611px.A05(c40611px, c68713Cs);
                    }
                    if (C18O.A1Z(immutableListA01, 9)) {
                        Iterator it7 = c40611px.A0N.iterator();
                        while (it7.hasNext()) {
                            ((AbstractC89654Ge) it7.next()).A02();
                        }
                    }
                    if (C18O.A1Z(immutableListA01, 8)) {
                        VideoChatLink videoChatLink3 = c40611px.A01;
                        if (videoChatLink3 == null || (immutableListA02 = videoChatLink3.A08) == null) {
                            c40611px.A02 = null;
                        } else {
                            C0M4 c0m4 = c40611px.A0E;
                            RtcCallStartParams rtcCallStartParams = ((C40531pn) c0m4.get()).A08;
                            if (rtcCallStartParams != null && rtcCallStartParams.A06 != null) {
                                RtcCallStartParams rtcCallStartParams2 = ((C40531pn) c0m4.get()).A08;
                                HashSet hashSetA0y2 = C18N.A0y(rtcCallStartParams2 != null ? rtcCallStartParams2.A06 : null);
                                if (!hashSetA0y2.isEmpty()) {
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    C4GG c4ggA0e = C18N.A0e(immutableListA02);
                                    while (c4ggA0e.hasNext()) {
                                        VideoChatLinkRingableParticipant videoChatLinkRingableParticipant = (VideoChatLinkRingableParticipant) c4ggA0e.next();
                                        if (hashSetA0y2.contains(videoChatLinkRingableParticipant.A00.A17)) {
                                            arrayListA0t.add(videoChatLinkRingableParticipant);
                                        } else {
                                            arrayListA0t2.add(videoChatLinkRingableParticipant);
                                        }
                                    }
                                    ImmutableList.Builder builder2 = ImmutableList.builder();
                                    builder2.addAll(arrayListA0t);
                                    immutableListA02 = C1C4.A02(builder2, arrayListA0t2);
                                }
                            }
                            c40611px.A02 = immutableListA02;
                            if (immutableListA02 != null && !immutableListA02.isEmpty() && c40611px.A07() == 4) {
                                C8JM c8jm = (C8JM) c40611px.A0C.get();
                                String strA09 = c40611px.A09();
                                C56332fO c56332fOA00 = C8JM.A00(c8jm, "room_ring_invitees_list_shown");
                                if (c56332fOA00 != null) {
                                    c56332fOA00.A0C(AbstractC165597oP.A00(100), strA09);
                                    c56332fOA00.Beo();
                                }
                                C78343kV.A03.A05(AbstractC165597oP.A00(72), AbstractC165597oP.A00(62), "room_ring_invitees_list_shown", strA09);
                            }
                        }
                        Iterator it8 = c40611px.A0N.iterator();
                        while (it8.hasNext()) {
                            ((AbstractC89654Ge) it8.next()).A0B();
                        }
                    }
                    if (C18O.A1Z(immutableListA01, 11)) {
                        Iterator it9 = c40611px.A0N.iterator();
                        while (it9.hasNext()) {
                            ((AbstractC89654Ge) it9.next()).A0C();
                        }
                        C40611px.A05(c40611px, c68713Cs);
                    }
                    if (C18O.A1Z(immutableListA01, 7)) {
                        Iterator it10 = c40611px.A0N.iterator();
                        while (it10.hasNext()) {
                            ((AbstractC89654Ge) it10.next()).A06();
                        }
                    }
                    if (C18O.A1Z(immutableListA01, 13)) {
                        Iterator it11 = c40611px.A0N.iterator();
                        while (it11.hasNext()) {
                            ((AbstractC89654Ge) it11.next()).A05();
                        }
                    }
                    if (C18O.A1Z(immutableListA01, 14)) {
                        Iterator it12 = c40611px.A0N.iterator();
                        while (it12.hasNext()) {
                            ((AbstractC89654Ge) it12.next()).A08();
                        }
                    }
                }
            }
        }, (ScheduledExecutorService) this.A0K.A00.get());
        ((InterfaceC89804Gu) c273418wA02.A00.get()).A6Q(c1q1);
        ((C40561pr) c273418wA022.A00.get()).A03(c2u1, C18170lm.A00);
        A00();
    }

    private final void A00() {
        boolean zA06 = A06();
        if (zA06 != this.A08) {
            this.A08 = zA06;
            Iterator it = this.A0N.iterator();
            while (it.hasNext()) {
                ((AbstractC89654Ge) it.next()).A01();
            }
            A02(this);
        }
    }

    public static final void A01(C40611px c40611px) {
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c40611px.A0G.get()).A01();
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        boolean zA0M = C8R2.A0M((CallModel) abstractC186988qxA01.A05(interfaceC881448s), false);
        if (c40611px.A0B != zA0M) {
            c40611px.A0B = zA0M;
            Iterator it = c40611px.A0N.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    public static final void A02(C40611px c40611px) {
        Iterator it = c40611px.A0N.iterator();
        while (it.hasNext()) {
            ((AbstractC89654Ge) it.next()).A0A();
        }
    }

    public static final void A03(C40611px c40611px) {
        c40611px.A00();
        C0M4 c0m4 = c40611px.A0G;
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c0m4.get()).A01();
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        CallModel callModel = (CallModel) abstractC186988qxA01.A05(interfaceC881448s);
        if (((C40531pn) ((C49W) c40611px.A0E.get())).A0Q && C8R2.A0A(callModel, true).size() > 1) {
            C18N.A1I(C273418w.A0A(((QFC) C273418w.A0D(c40611px.A0I)).A00), C3G1.A00, true);
        }
        AbstractC186988qx abstractC186988qxA012 = ((C40561pr) c0m4.get()).A01();
        InterfaceC881448s interfaceC881448s2 = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s2);
        CallModel callModel2 = (CallModel) abstractC186988qxA012.A05(interfaceC881448s2);
        if (!c40611px.A04 && C8R2.A0A(callModel2, true).size() > 1) {
            String strA09 = c40611px.A09();
            if (strA09 != null && strA09.length() != 0 && c40611px.A0I()) {
                C0M4 c0m42 = c40611px.A0C;
                C56332fO c56332fOA00 = C8JM.A00((C8JM) c0m42.get(), "connected_to_another_participant");
                if (c56332fOA00 != null) {
                    c56332fOA00.A0C(AbstractC165597oP.A00(100), strA09);
                    c56332fOA00.Beo();
                }
                C78343kV.A03.A05(AbstractC165597oP.A00(72), AbstractC165597oP.A00(320), "connected_to_another_participant", strA09);
                C8JM.A06((C8JM) c0m42.get(), "milestone_join_session_room_connect");
            }
            c40611px.A04 = true;
            Iterator it = c40611px.A0N.iterator();
            while (it.hasNext()) {
                ((AbstractC89654Ge) it.next()).A04();
            }
            A02(c40611px);
        }
        A02(c40611px);
    }

    public static void A04(C40611px c40611px, VideoChatLink videoChatLink) {
        if (C24750yX.areEqual(c40611px.A01, videoChatLink)) {
            return;
        }
        c40611px.A01 = videoChatLink;
        Iterator it = c40611px.A0N.iterator();
        while (it.hasNext()) {
            ((AbstractC89654Ge) it.next()).A0D();
        }
        A02(c40611px);
    }

    public static final void A05(C40611px c40611px, C68713Cs c68713Cs) {
        final String strA0t;
        C31275Ejv c31275Ejv = c68713Cs.A02;
        if (c31275Ejv == null || (strA0t = c31275Ejv.A0t(627247311)) == null) {
            ((C54036Qmh) C273418w.A0D(((C52593Pq0) C273418w.A0D(c40611px.A0J)).A01)).A05();
            ((Fe8) c40611px.A0F.get()).A00(0);
            return;
        }
        C0M4 c0m4 = c40611px.A0J.A00;
        C52593Pq0 c52593Pq0 = (C52593Pq0) c0m4.get();
        C69553Gh c69553Gh = new C69553Gh(c40611px);
        Set set = c52593Pq0.A03;
        if (set.isEmpty()) {
            ((C54036Qmh) C273418w.A0D(c52593Pq0.A01)).A0H = c52593Pq0.A02;
        }
        set.add(c69553Gh);
        C52593Pq0 c52593Pq02 = (C52593Pq0) c0m4.get();
        final FbUserSession fbUserSession = c40611px.A0P;
        C54036Qmh.A04((C54036Qmh) C273418w.A0D(c52593Pq02.A01));
        final C54036Qmh c54036Qmh = (C54036Qmh) C273418w.A0D(c52593Pq02.A01);
        c54036Qmh.A0U = "broadcaster";
        Boolean boolA0b = c54036Qmh.A0K;
        if (boolA0b == null) {
            boolA0b = C18P.A0b(C1CO.A08(), 36311298493189107L);
            c54036Qmh.A0K = boolA0b;
        }
        C24750yX.A0K(boolA0b, "null cannot be cast to non-null type kotlin.Boolean");
        if (!boolA0b.booleanValue()) {
            C54036Qmh.A03(fbUserSession, c54036Qmh, strA0t);
            return;
        }
        if (c54036Qmh.A0S != null) {
            C273418w.A07(c54036Qmh.A05).A05(c54036Qmh.A0S);
        }
        c54036Qmh.A0S = new Runnable() { // from class: X.3Yo
            public static final String __redex_internal_original_name = "LiveStatusPoller$startPolling$1";

            @Override // java.lang.Runnable
            public final void run() {
                C54036Qmh.A03(fbUserSession, c54036Qmh, strA0t);
            }
        };
        C273418w.A07(c54036Qmh.A05).A06(c54036Qmh.A0S);
    }

    private final boolean A06() {
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) this.A0G.get()).A01();
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        return this.A03 && ((C40531pn) ((C49W) this.A0E.get())).A0Q && C8R2.A0A((CallModel) abstractC186988qxA01.A05(interfaceC881448s), true).size() <= 1;
    }

    public int A07() {
        if (this.A05) {
            return 8;
        }
        A0F();
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) this.A0G.get()).A01();
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        CallModel callModel = (CallModel) abstractC186988qxA01.A05(interfaceC881448s);
        boolean z = callModel != null && callModel.inCallState == 6;
        if (this.A01 != null && !A0F() && z) {
            return 3;
        }
        if (this.A01 != null) {
            A0F();
        }
        C0M4 c0m4 = this.A0E;
        if (((C49W) c0m4.get()).BV1() && this.A04 && A06() && !A0F()) {
            return 7;
        }
        if (((C49W) c0m4.get()).BV1() && A0F() && A06()) {
            return 4;
        }
        return ((C49W) c0m4.get()).BV1() ? 6 : 0;
    }

    @NeverInline
    public UserKey A08() {
        User user;
        VideoChatLink videoChatLink = this.A01;
        if (videoChatLink == null || (user = videoChatLink.A06) == null) {
            return null;
        }
        return user.A0n;
    }

    public String A09() {
        VideoChatLink videoChatLink = this.A01;
        if (videoChatLink != null) {
            return videoChatLink.A0P;
        }
        return null;
    }

    /* JADX WARN: Finally extract failed */
    public void A0A() {
        if (this.A01 != null) {
            C3Bw c3Bw = this.A0A;
            String strA09 = A09();
            if (c3Bw == null || !C0FU.A00(c3Bw.A05, strA09)) {
                A0B();
                C4MP c4mp = (C4MP) AbstractC272018e.A05(733);
                Context contextA00 = FbInjector.A00();
                VideoChatLink videoChatLink = this.A01;
                if (videoChatLink == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String str = videoChatLink.A0P;
                C1q2 c1q2 = this.A0R;
                AbstractC272018e.A0F(c4mp);
                try {
                    C3Bw c3Bw2 = new C3Bw();
                    c3Bw2.A03 = C271818c.A00(16421);
                    c3Bw2.A02 = C271818c.A00(16824);
                    c3Bw2.A00 = contextA00;
                    c3Bw2.A01 = (C95214d3) C18N.A0n(contextA00, 49560);
                    c3Bw2.A05 = str;
                    c3Bw2.A04 = c1q2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    this.A0A = c3Bw2;
                    FbUserSession fbUserSession = this.A0P;
                    C64352vo c64352vo = new C64352vo(79);
                    c64352vo.A0A(c3Bw2.A05, "url");
                    C0M4 c0m4 = c3Bw2.A02;
                    c64352vo.A07(ECE.A00(196), Integer.valueOf(((C56662gH) c0m4.get()).A01()));
                    c64352vo.A07(ECE.A00(195), Integer.valueOf(((C56662gH) c0m4.get()).A00()));
                    c64352vo.A07(ECE.A00(194), Integer.valueOf(((C56662gH) c0m4.get()).A02(320)));
                    C95214d3 c95214d3 = c3Bw2.A01;
                    String strA0Z = AbstractC10760Rg.A0Z("room_subscription_key_", c3Bw2.A05);
                    C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
                    c84793wtA00.A07 = new C53582a8(322006035685628L);
                    c95214d3.A09(fbUserSession, new C63942v2(c3Bw2, 5), new EG3(c3Bw2, fbUserSession, 3), c84793wtA00, strA0Z, (Executor) c3Bw2.A03.get());
                } catch (Throwable th) {
                    AbstractC272018e.A0D();
                    throw th;
                }
            }
        }
    }

    public void A0B() {
        C3Bw c3Bw = this.A0A;
        if (c3Bw != null) {
            c3Bw.A01.A0E(AbstractC10760Rg.A0Z("room_subscription_key_", c3Bw.A05));
        }
        this.A0A = null;
    }

    public void A0C(AbstractC89654Ge abstractC89654Ge) {
        C24750yX.A0G(abstractC89654Ge, 0);
        this.A0N.add(abstractC89654Ge);
    }

    public void A0D(AbstractC89654Ge abstractC89654Ge) {
        C24750yX.A0G(abstractC89654Ge, 0);
        this.A0N.remove(abstractC89654Ge);
    }

    public boolean A0E() {
        if (!A0I()) {
            return false;
        }
        if (A0F()) {
            VideoChatLink videoChatLink = this.A01;
            if (videoChatLink != null) {
                return videoChatLink.A0V;
            }
            return false;
        }
        VideoChatLink videoChatLink2 = this.A01;
        if (videoChatLink2 != null) {
            return videoChatLink2.A0Z;
        }
        return false;
    }

    public boolean A0F() {
        VideoChatLink videoChatLink = this.A01;
        return (videoChatLink == null || videoChatLink.A06 == null || !C24750yX.areEqual(AbstractC272018e.A05(66272), A08())) ? false : true;
    }

    public boolean A0G() {
        C31275Ejv c31275Ejv;
        VideoChatLink videoChatLink = this.A01;
        return (videoChatLink == null || (c31275Ejv = videoChatLink.A05) == null || !"IN_PROGRESS".equals(c31275Ejv.A0v(GraphQLStringDefUtil.A00(), "GraphQLRoomsLiveStreamStatus", 756133218))) ? false : true;
    }

    public boolean A0H() {
        int iA07 = A07();
        return iA07 == 1 || iA07 == 2 || iA07 == 3 || iA07 == 4 || iA07 == 5 || iA07 == 8;
    }

    public boolean A0I() {
        return ((C40531pn) ((C49W) this.A0E.get())).A0Q;
    }
}
