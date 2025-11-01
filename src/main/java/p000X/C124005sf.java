package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.5sf */
/* loaded from: classes4.dex */
public final class C124005sf {
    public C7N6 A00;
    public InterfaceC163637km A01;
    public HP2 A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public C124045sj A06;
    public final C273418w A07 = C273518x.A00(147528);
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C124025sh A0H;
    public final C124015sg A0I;

    public C124005sf() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0E = C273318u.A01(contextA00, 67042);
        this.A08 = C273518x.A00(131160);
        this.A0F = C273518x.A00(82004);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A0B = C273318u.A01(contextA002, 49530);
        this.A0A = C273518x.A00(82272);
        this.A0D = C273518x.A00(68015);
        this.A0G = C273518x.A00(16421);
        this.A09 = C273318u.A00(16396);
        this.A0I = (C124015sg) AbstractC272018e.A05(68691);
        this.A0H = new C124025sh();
        this.A0C = C273318u.A00(100820);
        String string = AbstractC066106z.A00().toString();
        C24750yX.A0C(string);
        this.A03 = string;
        this.A00 = C124035si.A00;
    }

    public static final int A00(List list, long j) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            MontageBucketPreview montageBucketPreview = (MontageBucketPreview) obj;
            if (montageBucketPreview.A0B && montageBucketPreview.A04.A05 >= j) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    public static final C7N6 A01(FbUserSession fbUserSession, C124005sf c124005sf, AnonymousClass644 anonymousClass644) {
        ImmutableList immutableList = anonymousClass644.A00.A00;
        C24750yX.A0B(immutableList);
        int iA00 = A00(immutableList, ((C64A) c124005sf.A0E.A00.get()).A00(fbUserSession));
        return iA00 >= 2 ? new C139436ft(iA00) : C64D.A00;
    }

    public static final HP2 A02(C124005sf c124005sf) {
        if (c124005sf.A02 == null) {
            synchronized (c124005sf) {
                c124005sf.A02 = (HP2) AbstractC93754aD.A0l(98306);
            }
        }
        HP2 hp2 = c124005sf.A02;
        if (hp2 != null) {
            return hp2;
        }
        C24750yX.A0O("montageListFetcher");
        throw C0RU.createAndThrow();
    }

    public static final void A03(final FbUserSession fbUserSession, final C7N6 c7n6, final C124005sf c124005sf) {
        ((C131226Fj) c124005sf.A0B.A00.get()).A01(new HN4() { // from class: X.6fh
            @Override // p000X.HN4
            public final void C63(boolean z) {
                if (z) {
                    final C124005sf c124005sf2 = c124005sf;
                    final String strA0U = ((C78543ks) c124005sf2.A0F.A00.get()).A0U(C0RG.A04, ((InterfaceC17960lN) c124005sf2.A08.A00.get()).now());
                    C24750yX.A0C(strA0U);
                    Executor executor = (Executor) c124005sf2.A0G.A00.get();
                    final FbUserSession fbUserSession2 = fbUserSession;
                    final C7N6 c7n62 = c7n6;
                    executor.execute(new Runnable() { // from class: X.6fq
                        public static final String __redex_internal_original_name = "MontageTabBadgeManager$maybeShowBadge$1$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C124005sf c124005sf3 = c124005sf2;
                            FbUserSession fbUserSession3 = fbUserSession2;
                            C7N6 c7n63 = c7n62;
                            String str = strA0U;
                            C0M4 c0m4 = c124005sf3.A0E.A00;
                            C64A c64a = (C64A) c0m4.get();
                            C24750yX.A0G(fbUserSession3, 0);
                            C64B c64b = (C64B) c64a.A00.A00.get();
                            C28061Ce c28061Ce = C64A.A03;
                            String strBGH = C64B.A00(c64b).BGH(C64B.A01(fbUserSession3, c28061Ce));
                            if (!(strBGH != null ? strBGH : "").equals(str)) {
                                C48c c48cEdit = C64B.A00((C64B) C273418w.A0D(((C64A) c0m4.get()).A00)).edit();
                                c48cEdit.CkF(C64B.A01(fbUserSession3, c28061Ce), str);
                                c48cEdit.commit();
                                C64B c64b2 = (C64B) C273418w.A0D(((C64A) c0m4.get()).A00);
                                C28061Ce c28061Ce2 = C64A.A02;
                                C48c c48cEdit2 = C64B.A00(c64b2).edit();
                                c48cEdit2.Ck8(C64B.A01(fbUserSession3, c28061Ce2), 0);
                                c48cEdit2.commit();
                            }
                            if (c7n63 instanceof C139436ft) {
                                C139436ft c139436ft = (C139436ft) c7n63;
                                C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A02, "msgr_stories_tab_badge_appeared");
                                if (c62112rgA00.isSampled()) {
                                    c62112rgA00.A7f("msgr_stories_tab_session_id", c124005sf3.A03);
                                    c62112rgA00.A6X("num_unseen_stories_bucket", C18N.A0l(c139436ft.A00));
                                    c62112rgA00.Beo();
                                }
                                InterfaceC163637km interfaceC163637km = c124005sf3.A01;
                                if (interfaceC163637km != null) {
                                    interfaceC163637km.CUM(c139436ft.A00);
                                }
                            } else if (c7n63 instanceof C64D) {
                                if (c124005sf3.A00 instanceof C139436ft) {
                                    C124005sf.A05(fbUserSession3, c124005sf3, "dropped_below_threshold");
                                }
                            } else if (!(c7n63 instanceof C124035si)) {
                                throw C18N.A16();
                            }
                            c124005sf3.A00 = c7n63;
                        }
                    });
                    return;
                }
                if (c7n6 instanceof C139436ft) {
                    C62112rg c62112rgA0A = C18O.A0A(((G89) C273418w.A0D(c124005sf.A0C)).A00, ECE.A00(138));
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f(TraceFieldType.AdhocEventName, "badge_controls_prevented");
                        c62112rgA0A.A7f("reason", "settings_disabled");
                        c62112rgA0A.Beo();
                    }
                }
            }
        });
    }

    public static final void A04(FbUserSession fbUserSession, C124005sf c124005sf) {
        if (c124005sf.A05) {
            return;
        }
        C0M4 c0m4 = c124005sf.A0D.A00;
        c0m4.get();
        if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341693240516091L)) {
            ((C131226Fj) C273418w.A0D(c124005sf.A0B)).A01(new ACR(fbUserSession, c124005sf));
            return;
        }
        c124005sf.A0A.A00.get();
        c0m4.get();
        C124065sl.A00(fbUserSession, new C186668qQ(11, fbUserSession, c124005sf), ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72623168217285911L) * 1000, true);
    }

    public static final void A05(FbUserSession fbUserSession, C124005sf c124005sf, String str) {
        C24750yX.A0G(fbUserSession, 0);
        c124005sf.A04 = true;
        if (!str.equals("badging_disabled")) {
            C0M4 c0m4 = c124005sf.A0E.A00;
            C64A c64a = (C64A) c0m4.get();
            ((C64B) c64a.A00.A00.get()).A04(C64A.A04, ((InterfaceC17960lN) c124005sf.A08.A00.get()).now());
            C0M4 c0m42 = ((C64A) c0m4.get()).A00.A00;
            C64B c64b = (C64B) c0m42.get();
            C28061Ce c28061Ce = C64A.A02;
            int iAtr = C64B.A00((C64B) c0m42.get()).Atr(C64B.A01(fbUserSession, c28061Ce), 0) + 1;
            C48c c48cEdit = C64B.A00(c64b).edit();
            c48cEdit.Ck8(C64B.A01(fbUserSession, c28061Ce), iAtr);
            c48cEdit.commit();
        }
        ((Handler) c124005sf.A09.A00.get()).removeCallbacksAndMessages(null);
        c124005sf.A00 = C64D.A00;
        InterfaceC163637km interfaceC163637km = c124005sf.A01;
        if (interfaceC163637km != null) {
            interfaceC163637km.BuS();
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1881));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("msgr_stories_tab_session_id", c124005sf.A03);
                c62112rgA0A.A7f("reason", str);
                c62112rgA0A.Beo();
            }
        }
        c124005sf.A03 = AbstractC066106z.A00().toString();
    }

    public static final void A06(final FbUserSession fbUserSession, final C124005sf c124005sf, boolean z) {
        if (!z) {
            if (C24750yX.areEqual(c124005sf.A00, C64D.A00)) {
                return;
            }
            C273418w.A0E(c124005sf.A0G).execute(new Runnable() { // from class: X.4Xp
                public static final String __redex_internal_original_name = "MontageTabBadgeManager$applyBadging$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C124005sf.A05(fbUserSession, c124005sf, "badging_disabled");
                }
            });
        } else {
            final U9Y u9y = new U9Y() { // from class: X.5tn
                @Override // p000X.U9Y
                public void CFm(AnonymousClass644 anonymousClass644) {
                    C24750yX.A0G(anonymousClass644, 0);
                    C124005sf c124005sf2 = c124005sf;
                    FbUserSession fbUserSession2 = fbUserSession;
                    C124005sf.A03(fbUserSession2, C124005sf.A01(fbUserSession2, c124005sf2, anonymousClass644), c124005sf2);
                }

                @Override // p000X.U9Y
                public void CFo(AnonymousClass644 anonymousClass644) {
                    C24750yX.A0G(anonymousClass644, 0);
                    C124005sf c124005sf2 = c124005sf;
                    FbUserSession fbUserSession2 = fbUserSession;
                    C124005sf.A03(fbUserSession2, C124005sf.A01(fbUserSession2, c124005sf2, anonymousClass644), c124005sf2);
                }
            };
            ((InterfaceC88614Az) c124005sf.A07.A00.get()).DDo(C0RG.A0N, C0RG.A01, new Runnable() { // from class: X.5to
                public static final String __redex_internal_original_name = "MontageTabBadgeManager$submitRefreshBadgeTask$1";

                @Override // java.lang.Runnable
                public final void run() {
                    EnumC476227t enumC476227t = EnumC476227t.A02;
                    C124005sf c124005sf2 = c124005sf;
                    HP2 hp2A02 = c124005sf2.A02;
                    if (hp2A02 == null) {
                        hp2A02 = C124005sf.A02(c124005sf2);
                    }
                    U9Y u9y2 = u9y;
                    FbUserSession fbUserSession2 = fbUserSession;
                    C124005sf.A03(fbUserSession2, C124005sf.A01(fbUserSession2, c124005sf2, hp2A02.DC7(fbUserSession2, u9y2, enumC476227t)), c124005sf2);
                }
            }, "stories_tab_stories_fetch");
        }
    }

    public final void A07() {
        this.A01 = null;
        AbstractC93754aD.A0I(this.A09).removeCallbacksAndMessages(null);
        C124045sj c124045sj = this.A06;
        if (c124045sj != null) {
            c124045sj.A00();
        }
        this.A06 = null;
        this.A0H.A00.removeCallbacksAndMessages(null);
    }

    public final void A08(final FbUserSession fbUserSession, InterfaceC163637km interfaceC163637km) {
        C24750yX.A0G(interfaceC163637km, 1);
        this.A01 = interfaceC163637km;
        C124045sj c124045sj = new C124045sj(fbUserSession, FbInjector.A00());
        this.A06 = c124045sj;
        c124045sj.A01(new InterfaceC36281HMh() { // from class: X.5sk
            @Override // p000X.InterfaceC36281HMh
            public void COw() {
                C124005sf.A04(fbUserSession, this);
            }
        });
        A04(fbUserSession, this);
    }
}
