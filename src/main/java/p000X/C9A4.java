package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.litho.LithoView;
import com.facebook.messaging.rtc.incall.impl.active.drawer.plugins.roster.RosterSheetView$FadingEdgeRecyclerView;
import com.facebook.messaging.rtc.incall.impl.active.drawer.plugins.roster.RosterSheetView$ScrollingControlledLayoutManager;
import com.facebook.messaging.rtc.incall.impl.active.drawer.plugins.roster.header.RosterSheetHeaderView;
import com.facebook.messaging.rtc.links.api.VideoChatLinkRingableParticipant;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.9A4, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9A4 extends FrameLayout implements InterfaceC22317Aje {
    public View A00;
    public View A01;
    public LithoView A02;
    public C30465EOp A03;
    public RosterSheetView$FadingEdgeRecyclerView A04;
    public RosterSheetView$ScrollingControlledLayoutManager A05;
    public AbstractC197339Rg A06;
    public RosterSheetHeaderView A07;
    public boolean A08;
    public final FbUserSession A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C0K4 A0E;
    public final ViewTreeObserver.OnGlobalLayoutListener A0F;

    public C9A4(Context context) {
        super(context);
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(this, "RosterSheetView");
        this.A09 = fbUserSessionA01;
        this.A0C = C273318u.A00(69348);
        Context context2 = getContext();
        this.A0A = C273318u.A01(context2, 66204);
        this.A0D = C273318u.A01(context2, 69349);
        this.A0B = C273518x.A00(82053);
        Integer num = C0RG.A0C;
        this.A0E = AnonymousClass016.A00(num, new EGH(this, 45));
        this.A0F = new A8F(this, 0);
        AbstractC272018e.A05(69353);
        String strA01 = C8J1.A01(this);
        FbUserSession fbUserSessionA012 = AbstractC175878It.A01(this, "RosterSheetView");
        int iA0A = AbstractC165627oS.A0A(fbUserSessionA012, context2, 2);
        C176308Kz c176308Kz = new C176308Kz(strA01);
        c176308Kz.A01 = fbUserSessionA012;
        c176308Kz.A00 = context2;
        c176308Kz.A03 = AbstractC29061Hl.A00(context2, fbUserSessionA012, 66419);
        c176308Kz.A04 = C273318u.A01(context2, 66403);
        c176308Kz.A09 = C273318u.A01(context2, 69061);
        c176308Kz.A05 = C273318u.A01(context2, 65696);
        c176308Kz.A08 = C273318u.A01(context2, 99153);
        c176308Kz.A0D = C273518x.A00(16434);
        c176308Kz.A07 = C273318u.A01(context2, 68145);
        c176308Kz.A0B = AbstractC165607oQ.A0R(context2, fbUserSessionA012);
        c176308Kz.A02 = C273318u.A01(context2, 147557);
        c176308Kz.A0C = C273318u.A01(context2, 131336);
        c176308Kz.A06 = C273318u.A01(context2, 66848);
        c176308Kz.A0A = C273518x.A00(82053);
        c176308Kz.A0F = new C9RA(c176308Kz, 2);
        c176308Kz.A0G = new F35(c176308Kz, 1);
        c176308Kz.A0E = new C205979ps(c176308Kz);
        c176308Kz.A0H = new C9RM(c176308Kz, 1);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A06 = c176308Kz;
        View viewInflate = LayoutInflater.from(context2).inflate(C01932._name_removed__res_0x7f1e06dc, (ViewGroup) null);
        this.A00 = viewInflate;
        addView(viewInflate);
        this.A07 = (RosterSheetHeaderView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1348);
        boolean zA0I = C8r3.A0L((C176308Kz) this.A06).A0I();
        C24750yX.A0G(fbUserSessionA01, iA0A);
        C30465EOp c30465EOp = new C30465EOp();
        c30465EOp.A01 = fbUserSessionA01;
        c30465EOp.A0B = AnonymousClass016.A00(num, new C90W(20, context2, c30465EOp));
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSessionA01, 69350);
        c30465EOp.A02 = c273418wA02;
        InterfaceC22213Ahq interfaceC22213Ahq = zA0I ? (C9AI) c30465EOp.A0B.getValue() : (C9AH) C273418w.A0D(c273418wA02);
        C24750yX.A0G(interfaceC22213Ahq, 1);
        C199499bo c199499bo = new C199499bo();
        c199499bo.A00 = interfaceC22213Ahq;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30465EOp.A05 = c199499bo;
        c30465EOp.A00 = new TS8(zA0I ? (C9AI) c30465EOp.A0B.getValue() : (C9AH) C273418w.A0D(c30465EOp.A02), c30465EOp);
        c30465EOp.A03 = C273518x.A00(82053);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c30465EOp;
        this.A02 = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1347);
        this.A04 = (RosterSheetView$FadingEdgeRecyclerView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1349);
        RosterSheetView$ScrollingControlledLayoutManager rosterSheetView$ScrollingControlledLayoutManager = new RosterSheetView$ScrollingControlledLayoutManager(context2);
        rosterSheetView$ScrollingControlledLayoutManager.A00 = true;
        this.A05 = rosterSheetView$ScrollingControlledLayoutManager;
        this.A04.A1G(rosterSheetView$ScrollingControlledLayoutManager);
        this.A04.A19(this.A03);
        this.A04.setNestedScrollingEnabled(true);
        C30465EOp c30465EOp2 = this.A03;
        c30465EOp2.A04 = new C205989pt(this);
        c30465EOp2.A09 = new AEJ(this, 2);
        c30465EOp2.A08 = new AEJ(this, iA0A);
        c30465EOp2.A06 = new AEJ(this, 4);
        c30465EOp2.A07 = new AEJ(this, 5);
        c30465EOp2.A0A = new AEJ(this, 6);
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x02f2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02ff A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02bd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02bd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0346  */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) throws Resources.NotFoundException {
        boolean z;
        int i;
        boolean z2;
        ImmutableList immutableListM410of;
        int i2;
        C186868qk c186868qk = (C186868qk) interfaceC21880Abz;
        C24750yX.A0G(c186868qk, 0);
        View view = this.A01;
        if (view == null) {
            this.A00.setVisibility(0);
        } else if (!c186868qk.A0J) {
            removeView(view);
            this.A01 = null;
            this.A00.setVisibility(0);
        }
        if (c186868qk.A0J) {
            if (this.A01 == null) {
                G2X g2x = (G2X) C273418w.A0D(this.A0D);
                FbUserSession fbUserSession = this.A09;
                Context context = getContext();
                AbstractC197339Rg abstractC197339Rg = this.A06;
                Object objA0D = C273418w.A0D(this.A0A);
                C24750yX.A0G(fbUserSession, 0);
                AbstractC165637oT.A1P(context, abstractC197339Rg, objA0D);
                View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e06db, (ViewGroup) this, false);
                C24750yX.A0C(viewInflate);
                String strA0k = AbstractC93744aC.A0k(context.getResources(), 2132032320);
                LithoView lithoView = (LithoView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b134c);
                C41681s6 c41681s6 = lithoView.A0A;
                AbstractC165627oS.A1J(new AnonymousClass209(c41681s6), lithoView, false);
                BZC bzcA05 = C25466Bx4.A05(c41681s6);
                bzcA05.A2P(fbUserSession);
                bzcA05.A2Q(strA0k);
                lithoView.A11(bzcA05.A2N());
                ImageView imageView = (ImageView) AbstractC165617oR.A0B(viewInflate, R.id._name_removed__res_0x7f0b134a);
                imageView.setImageDrawable(((C30389EKx) C273418w.A0D(g2x.A01)).A02(C18N.A0F(context)));
                A8B.A01(imageView, abstractC197339Rg, 33);
                LithoView lithoView2 = (LithoView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b134b);
                C41681s6 c41681s62 = lithoView2.A0A;
                AbstractC165627oS.A1J(new AnonymousClass209(c41681s62), lithoView2, false);
                C26u c26uA00 = C26D.A00(c41681s62);
                C24750yX.A0C(c41681s62);
                c26uA00.A2P(G2X.A00(fbUserSession, c41681s62, g2x, new AEK(objA0D, abstractC197339Rg, 2), 2132032336, 2132032337));
                lithoView2.A11(AbstractC165607oQ.A0X(c26uA00, G2X.A00(fbUserSession, c41681s62, g2x, new AEK(objA0D, abstractC197339Rg, 3), 2132032338, 2132032339)));
                this.A01 = viewInflate;
                this.A00.setVisibility(8);
                addView(this.A01);
                return;
            }
            return;
        }
        C273418w.A0G(this.A0B);
        FbUserSession fbUserSession2 = this.A09;
        this.A00.setVisibility(0);
        boolean z3 = c186868qk.A0I;
        RosterSheetHeaderView rosterSheetHeaderView = this.A07;
        if (z3) {
            rosterSheetHeaderView.setVisibility(0);
        } else {
            rosterSheetHeaderView.setVisibility(8);
        }
        this.A08 = c186868qk.A0B;
        RosterSheetView$ScrollingControlledLayoutManager rosterSheetView$ScrollingControlledLayoutManager = this.A05;
        boolean z4 = c186868qk.A0F;
        rosterSheetView$ScrollingControlledLayoutManager.A00 = z4;
        RosterSheetView$FadingEdgeRecyclerView rosterSheetView$FadingEdgeRecyclerView = this.A04;
        rosterSheetView$FadingEdgeRecyclerView.setNestedScrollingEnabled(z4);
        boolean z5 = c186868qk.A0E;
        LithoView lithoView3 = this.A02;
        if (z5) {
            C41681s6 c41681s63 = lithoView3.A0A;
            C196719Oq c196719Oq = new C196719Oq();
            C195199Is c195199Is = new C195199Is(c196719Oq, c41681s63, 0, 0);
            c195199Is.A03 = new String[]{"colorScheme", "fbUserSession", "text"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(3);
            c195199Is.A02 = bitSetA1D;
            c195199Is.A01 = c196719Oq;
            c195199Is.A00 = c41681s63;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c196719Oq.A00 = fbUserSession2;
            bitSetA1D.set(1);
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A0A);
            C196719Oq c196719Oq2 = c195199Is.A01;
            c196719Oq2.A01 = migColorSchemeA0o;
            c195199Is.A02.set(0);
            c196719Oq2.A02 = ((AbstractC88894Cm) c195199Is).A02.A0C(2132032047);
            BitSet bitSet = c195199Is.A02;
            bitSet.set(2);
            AbstractC88894Cm.A05(bitSet, c195199Is.A03, 3);
            c195199Is.A0D();
            lithoView3.A10(c195199Is.A01);
            lithoView3.setVisibility(0);
            rosterSheetView$FadingEdgeRecyclerView.setPadding(0, 0, 0, lithoView3.getHeight());
        } else {
            lithoView3.setVisibility(8);
            rosterSheetView$FadingEdgeRecyclerView.setPadding(0, 0, 0, 0);
        }
        A4S a4s = (A4S) C273418w.A0D(this.A0C);
        Context context2 = getContext();
        C80113nm c80113nm = (C80113nm) this.A0E.getValue();
        ImmutableList immutableList = c186868qk.A01;
        C24750yX.A0C(immutableList);
        boolean z6 = c186868qk.A0A;
        ImmutableSet immutableSet = c186868qk.A05;
        C24750yX.A0C(immutableSet);
        Object obj = c186868qk.A07;
        ImmutableList immutableList2 = c186868qk.A00;
        ImmutableList immutableList3 = c186868qk.A02;
        ImmutableList immutableList4 = c186868qk.A03;
        C24750yX.A0C(immutableList4);
        boolean z7 = c186868qk.A09;
        boolean z8 = c186868qk.A08;
        boolean z9 = c186868qk.A0G;
        ImmutableMap immutableMap = c186868qk.A04;
        C24750yX.A0C(immutableMap);
        boolean zA0Q = C24750yX.A0Q(0, context2, fbUserSession2);
        C24750yX.A0G(c80113nm, 2);
        ImmutableList.Builder builder = ImmutableList.builder();
        HashMap mapA0w = AnonymousClass001.A0w();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        if (immutableList2 != null) {
            Iterator<E> it = immutableList2.iterator();
            while (it.hasNext()) {
                VideoChatLinkRingableParticipant videoChatLinkRingableParticipant = (VideoChatLinkRingableParticipant) it.next();
                String str = videoChatLinkRingableParticipant.A00.A17;
                C24750yX.A0C(str);
                if (immutableList3 != null) {
                    z2 = immutableList3.contains(str);
                }
                boolean zA01 = A4S.A01(immutableSet, str);
                C36571hz c36571hz = (C36571hz) C1C7.A02(null, fbUserSession2, 16670);
                HashSet hashSetA0x = AnonymousClass001.A0x();
                ImmutableList.m410of();
                User user = videoChatLinkRingableParticipant.A00;
                String str2 = user.A17;
                C2N6.A07(str2, "participantId");
                String strA00 = user.A0a.A00();
                C2N6.A07(strA00, "name");
                C51332Ox c51332OxA0K = c36571hz.A0K(C18N.A0a(str2));
                ImmutableList.Builder builder2 = ImmutableList.builder();
                boolean z10 = videoChatLinkRingableParticipant.A03;
                if (z2) {
                    i2 = 7;
                } else if (z10) {
                    i2 = 1;
                } else {
                    immutableListM410of = ImmutableList.m410of();
                    C24750yX.A0C(immutableListM410of);
                    builder2.addAll(immutableListM410of);
                    mapA0w.put(str, new AD2(c51332OxA0K, C1C4.A01(builder2), null, null, null, strA00, str2, null, null, hashSetA0x, 0, zA01, false, false, zA0Q, false, false, false, false, false));
                    mapA0w2.put(str, videoChatLinkRingableParticipant);
                }
                immutableListM410of = ImmutableList.m411of((Object) Integer.valueOf(i2));
                C24750yX.A0C(immutableListM410of);
                builder2.addAll(immutableListM410of);
                mapA0w.put(str, new AD2(c51332OxA0K, C1C4.A01(builder2), null, null, null, strA00, str2, null, null, hashSetA0x, 0, zA01, false, false, zA0Q, false, false, false, false, false));
                mapA0w2.put(str, videoChatLinkRingableParticipant);
            }
        }
        boolean zA00 = ((Ff3) C1C7.A02(null, fbUserSession2, 100573)).A00();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashMap mapA0w3 = AnonymousClass001.A0w();
        Iterator<E> it2 = immutableList.iterator();
        while (it2.hasNext()) {
            CallParticipant callParticipant = (CallParticipant) it2.next();
            C8JU c8ju = (C8JU) C1C7.A02(null, fbUserSession2, 66083);
            UserKey userKeyA0a = C18N.A0a(callParticipant.userId);
            if (c8ju.A0A.keySet().contains(userKeyA0a)) {
                z = false;
            } else if (c8ju.A0D.contains(userKeyA0a)) {
                z = true;
            } else {
                C0BN c0bn = new C0BN();
                Context contextA00 = FbInjector.A00();
                C2BR c2brA0L = AbstractC165617oR.A0L(c8ju.A04);
                FbUserSession fbUserSession3 = c8ju.A02;
                C24750yX.A0F(contextA00);
                C24750yX.A0F(userKeyA0a);
                c2brA0L.A00(contextA00, fbUserSession3, userKeyA0a).A01(new C187978st(c0bn, 2));
                z = c0bn.element;
            }
            if (z6) {
                if (!z) {
                    i = callParticipant.state;
                    switch (i) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 18:
                        case 19:
                            if (callParticipant.state == 17) {
                                arrayListA0t.add(callParticipant);
                            } else {
                                String str3 = callParticipant.userId;
                                if (mapA0w.containsKey(str3)) {
                                    boolean z11 = callParticipant.state != 7;
                                    Number number = (Number) immutableMap.get(callParticipant.userId);
                                    int iIntValue = number != null ? number.intValue() : 0;
                                    VideoChatLinkRingableParticipant videoChatLinkRingableParticipant2 = z11 ? (VideoChatLinkRingableParticipant) mapA0w2.get(str3) : null;
                                    C24750yX.A0F(str3);
                                    if (immutableList3 != null) {
                                        boolean z12 = immutableList3.contains(str3);
                                        AD2 ad2A00 = A4S.A00(fbUserSession2, a4s, videoChatLinkRingableParticipant2, c80113nm, callParticipant, iIntValue, z8, z7, z12, !immutableSet.isEmpty() ? A4S.A01(immutableSet, ((FbUserSessionImpl) fbUserSession2).A00) : true, A4S.A01(immutableSet, str3), z9, zA00);
                                        builder.add((Object) ad2A00);
                                        mapA0w3.put(str3, ad2A00);
                                    }
                                }
                            }
                            mapA0w.remove(callParticipant.userId);
                            break;
                        case 17:
                            C273418w.A0G(a4s.A01);
                            if (C189648wY.A00(fbUserSession2)) {
                                break;
                            } else {
                                if (callParticipant.state == 17) {
                                }
                                mapA0w.remove(callParticipant.userId);
                                break;
                            }
                        default:
                            if (i == 17) {
                                break;
                            } else {
                                C273418w.A0G(a4s.A01);
                                if (C189648wY.A00(fbUserSession2)) {
                                }
                            }
                            break;
                    }
                }
            } else if (!z) {
                i = callParticipant.state;
                if (i == 7 || !callParticipant.userProfile.isGuest) {
                    if (callParticipant.state == 17) {
                    }
                    mapA0w.remove(callParticipant.userId);
                }
                if (i == 17) {
                }
            }
        }
        Iterator<E> it3 = immutableList4.iterator();
        while (it3.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it3);
            AD2 ad2 = (AD2) mapA0w3.get(strA0h);
            if (ad2 != null) {
                Integer num = ad2.A03;
                boolean z13 = ad2.A0B;
                boolean z14 = ad2.A0C;
                boolean z15 = ad2.A0E;
                boolean z16 = ad2.A0F;
                boolean z17 = ad2.A0G;
                boolean z18 = ad2.A0H;
                boolean z19 = ad2.A0I;
                boolean z20 = ad2.A0J;
                String str4 = ad2.A06;
                List list = ad2.A09;
                String str5 = ad2.A07;
                int i3 = ad2.A00;
                Integer num2 = ad2.A04;
                InterfaceC78183kB interfaceC78183kB = ad2.A01;
                String str6 = ad2.A08;
                HashSet hashSetA0y = C18N.A0y(ad2.A0A);
                C189728wg c189728wg = (C189728wg) C273418w.A0D(a4s.A02);
                String strA0U = null;
                if (strA0h != null && !AbstractC18130li.A0Q(strA0h)) {
                    List<C46114Lqg> list2 = ((C190238xc) C1C7.A02(null, fbUserSession2, 66503)).A01;
                    LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC93764aE.A03(list2));
                    for (C46114Lqg c46114Lqg : list2) {
                        AnonymousClass001.A1B(c46114Lqg.A01, c46114Lqg.A00, linkedHashMap);
                    }
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    Number number2 = (Number) linkedHashMap.get(strA0h);
                    if (number2 != null) {
                        long millis = timeUnit.toMillis(number2.longValue());
                        if (!C189728wg.A00(fbUserSession2).isEmpty()) {
                            strA0U = ((C78543ks) C273418w.A0D(c189728wg.A00)).A0U(C0RG.A0C, millis);
                        }
                    }
                }
                ImmutableList immutableListM410of2 = ImmutableList.m410of();
                C2N6.A07(immutableListM410of2, "accessoryTypes");
                builder.add((Object) new AD2(interfaceC78183kB, immutableListM410of2, num, num2, strA0U, str4, str5, str6, list, hashSetA0y, i3, z13, z14, zA0Q, z15, z16, z17, z18, z19, z20));
            }
        }
        if (arrayListA0t.size() < 5) {
            Iterator it4 = arrayListA0t.iterator();
            while (it4.hasNext()) {
                CallParticipant callParticipant2 = (CallParticipant) it4.next();
                boolean zA012 = !immutableSet.isEmpty() ? A4S.A01(immutableSet, ((FbUserSessionImpl) fbUserSession2).A00) : true;
                String str7 = callParticipant2.userId;
                C24750yX.A0B(str7);
                builder.add((Object) A4S.A00(fbUserSession2, a4s, null, c80113nm, callParticipant2, 0, z8, z7, false, zA012, A4S.A01(immutableSet, str7), z9, zA00));
            }
        } else {
            String string = context2.getString(2132032327, AnonymousClass001.A1Z(arrayListA0t.size()));
            C2N6.A07(string, "titleString");
            builder.add((Object) new AD1(5, null, string));
        }
        if (obj != null && mapA0w.get(obj) != null) {
            builder.add(mapA0w.get(obj));
            mapA0w.remove(obj);
        }
        builder.addAll(mapA0w.values());
        ImmutableList immutableListA01 = C1C4.A01(builder);
        ImmutableList.Builder builder3 = ImmutableList.builder();
        if (c186868qk.A0D) {
            if (c186868qk.A0C) {
                String string2 = context2.getString(2132032325);
                C2N6.A07(string2, "titleString");
                builder3.add((Object) new AD1(2, null, string2));
            }
            if (c186868qk.A0K) {
                String string3 = context2.getString(2132032336);
                C2N6.A07(string3, "titleString");
                builder3.add((Object) new AD1(zA0Q ? 1 : 0, context2.getString(2132032337), string3));
            }
            if (c186868qk.A0L) {
                String string4 = context2.getString(2132032338);
                C2N6.A07(string4, "titleString");
                builder3.add((Object) new AD1(3, context2.getString(2132032339), string4));
            }
            if (c186868qk.A0H) {
                String string5 = context2.getString(2132032320);
                C2N6.A07(string5, "titleString");
                builder3.add((Object) new AD1(4, null, string5));
            }
        }
        builder3.addAll(immutableListA01);
        C30465EOp c30465EOp = this.A03;
        ImmutableList immutableListA012 = C1C4.A01(builder3);
        C273418w.A0G(c30465EOp.A03);
        C199499bo c199499bo = c30465EOp.A05;
        C24750yX.A0G(c30465EOp.A01, 0);
        if (!immutableListA012.isEmpty()) {
            C0SJ c0sj = new C0SJ(0);
            C4GG c4ggA0e = C18N.A0e(immutableListA012);
            while (c4ggA0e.hasNext()) {
                Object next = c4ggA0e.next();
                Object objBEk = c199499bo.A00.BEk(next);
                Collection collection = (Collection) c0sj.get(objBEk);
                ArrayList arrayListA0v = collection != null ? AnonymousClass001.A0v(collection) : AnonymousClass001.A0t();
                arrayListA0v.add(next);
                c0sj.put(objBEk, arrayListA0v);
            }
            InterfaceC22213Ahq interfaceC22213Ahq = c199499bo.A00;
            ImmutableList immutableListBEl = interfaceC22213Ahq.BEl();
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            Iterator<E> it5 = immutableListBEl.iterator();
            while (it5.hasNext()) {
                List list3 = (List) c0sj.get(it5.next());
                if (list3 != null && AbstractC165607oQ.A1b(list3) == zA0Q) {
                    builderA0x.addAll(list3);
                }
            }
            ImmutableList immutableListA013 = C1C4.A01(builderA0x);
            C0SJ c0sj2 = new C0SJ(0);
            C4GG c4ggA0e2 = C18N.A0e(immutableListA013);
            while (c4ggA0e2.hasNext()) {
                Object next2 = c4ggA0e2.next();
                Object objAqf = c199499bo.A00.Aqf(next2);
                if (objAqf != null) {
                    Collection collection2 = (Collection) c0sj2.get(objAqf);
                    ArrayList arrayListA0v2 = collection2 != null ? AnonymousClass001.A0v(collection2) : AnonymousClass001.A0t();
                    arrayListA0v2.add(next2);
                    c0sj2.put(objAqf, arrayListA0v2);
                }
            }
            ImmutableList immutableListAqi = interfaceC22213Ahq.Aqi();
            ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
            Iterator<E> it6 = immutableListAqi.iterator();
            while (it6.hasNext()) {
                Enum r3 = (Enum) it6.next();
                List list4 = (List) c0sj2.get(r3);
                if (list4 != null && AbstractC165607oQ.A1b(list4) == zA0Q) {
                    Object objArF = c199499bo.A00.ArF(r3, list4);
                    if (objArF != null) {
                        builderA0x2.add(objArF);
                    }
                    builderA0x2.addAll(list4);
                }
            }
            immutableListA012 = C1C4.A01(builderA0x2);
        }
        c30465EOp.A00.A00(new RunnableC21512APo(c30465EOp), immutableListA012);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(-2029063946);
        super.onAttachedToWindow();
        this.A06.A0Z(this);
        C0DX.A0C(-1065217759, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1464666624);
        this.A06.A0X();
        this.A04.getViewTreeObserver().removeOnGlobalLayoutListener(this.A0F);
        super.onDetachedFromWindow();
        C0DX.A0C(-1718277147, iA06);
    }
}
