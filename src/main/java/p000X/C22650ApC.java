package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.ApC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22650ApC extends AbstractC874845h {

    @Comparable(type = 0)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C44811xz A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C22648ApA A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EDW A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C22487AmR A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EAE A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Map A0A;

    public C22650ApC() {
        super("FriendsTabMontageSection");
    }

    public static final C45141yZ A00(FbUserSession fbUserSession, C44101wk c44101wk, EAE eae, MigColorScheme migColorScheme) {
        C24190Bbn c24190Bbn = new C24190Bbn();
        c24190Bbn.A00 = fbUserSession;
        c24190Bbn.A02 = migColorScheme;
        c24190Bbn.A01 = eae;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        c51502PvA00.A05(c24190Bbn);
        return AbstractC22356AkH.A0O(AbstractC22352AkD.A0W(), c51502PvA00.A01());
    }

    public static final C45141yZ A01(C44101wk c44101wk, C22489AmT c22489AmT, MigColorScheme migColorScheme, int i) {
        Context contextA00 = C41681s6.A00(c44101wk);
        double dA00 = c22489AmT.A00(contextA00, i, 2);
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        BZ9 bz9A05 = C25444Bwi.A05(c44101wk);
        C39014Iem c39014IemA0o = AbstractC22362AkN.A0o();
        c39014IemA0o.A02(0.6f);
        bz9A05.A2Q(c39014IemA0o.A00());
        bz9A05.A0T();
        int i2 = (int) dA00;
        int i3 = (int) (dA00 / 0.75d);
        contextA00.getResources();
        C24491Bge c24491Bge = new C24491Bge();
        c24491Bge.A03 = i2;
        c24491Bge.A01 = i3;
        c24491Bge.A02 = 6;
        c24491Bge.A00 = 2;
        c24491Bge.A04 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bz9A05.A2P(c24491Bge);
        c51502PvA00.A04(bz9A05);
        return AbstractC22356AkH.A0O(AbstractC22352AkD.A0W(), c51502PvA00.A01());
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C2Pu c2PuA01;
        MigColorScheme migColorScheme = this.A09;
        EDW edw = this.A06;
        C22487AmR c22487AmR = this.A07;
        C44811xz c44811xz = this.A04;
        int i = this.A02;
        int i2 = this.A01;
        Map map = this.A0A;
        EAE eae = this.A08;
        C22648ApA c22648ApA = this.A05;
        FbUserSession fbUserSession = this.A03;
        float f = this.A00;
        boolean zA0Q = C24750yX.A0Q(0, c44101wk, migColorScheme);
        AbstractC93764aE.A0k(2, edw, c22487AmR, c44811xz);
        AbstractC22362AkN.A1U(map, eae, c22648ApA);
        C24750yX.A0G(fbUserSession, 10);
        C271918d c271918dA00 = C271918d.A00(82572);
        C271918d c271918dA002 = C271918d.A00(131784);
        C22489AmT c22489AmT = (C22489AmT) C272118f.A01(83031);
        Object objA02 = C1C7.A02(null, fbUserSession, 100809);
        AnonymousClass643 anonymousClass643 = (AnonymousClass643) objA02;
        int iOrdinal = edw.ordinal();
        if (iOrdinal == 0) {
            synchronized (objA02) {
                if (AnonymousClass643.A01(anonymousClass643).isMarkerOn(5510782)) {
                    AnonymousClass643.A01(anonymousClass643).markerPoint(5510782, "loaded_state_with_shimmer");
                } else {
                    C18960nH.A0E("PeopleMontageTrayRenderTTILogger", "markMontageShimmerRendered called before starting marker");
                }
            }
            return A01(c44101wk, c22489AmT, migColorScheme, i);
        }
        if (iOrdinal != zA0Q) {
            if (iOrdinal != 2) {
                throw AnonymousClass001.A0P("Invalid loader state");
            }
            C45141yZ c45141yZA00 = A00(fbUserSession, c44101wk, eae, migColorScheme);
            synchronized (objA02) {
                if (AnonymousClass643.A01(anonymousClass643).isMarkerOn(5510782)) {
                    AnonymousClass643.A01(anonymousClass643).markerPoint(5510782, "loaded_null_state");
                    AnonymousClass643.A01(anonymousClass643).markerAnnotate(5510782, "end_reason", AbstractC76793hO.A00(198));
                    AnonymousClass643.A01(anonymousClass643).markerEnd(5510782, (short) 2);
                    anonymousClass643.A02.set(false);
                    AnonymousClass643.A02(anonymousClass643);
                } else {
                    C18960nH.A0G("PeopleMontageTrayRenderTTILogger", "markMontageShimmerRendered called before starting marker");
                }
            }
            Ca1 ca1 = (Ca1) c271918dA002.get();
            ((InterfaceC88614Az) C272118f.A01(147528)).DDo(C0RG.A0N, C0RG.A01, new RunnableC22653ApF(ca1), "montage_homebase_voltron_prefetch");
            return c45141yZA00;
        }
        c271918dA00.get();
        C35991gy c35991gy = (C35991gy) C272118f.A01(67888);
        C58502jj c58502jj = (C58502jj) C272118f.A01(67412);
        int iA01 = c22489AmT.A01(i);
        ImmutableList immutableListA00 = C22651ApD.A00(fbUserSession, c22487AmR, migColorScheme, null, map);
        Context contextA00 = C41681s6.A00(c44101wk);
        double dA00 = c22489AmT.A00(contextA00, i, iA01);
        double d = dA00 / 0.75d;
        ImmutableList immutableList = c22487AmR.A02;
        if (c35991gy.A00()) {
            int size = immutableList.size();
            synchronized (c58502jj.A03) {
                c58502jj.A02 = size;
            }
        }
        C22652ApE c22652ApE = new C22652ApE();
        c22652ApE.A09 = c22487AmR;
        c22652ApE.A0B = immutableListA00;
        c22652ApE.A07 = c44811xz;
        c22652ApE.A0A = migColorScheme;
        c22652ApE.A05 = (int) dA00;
        c22652ApE.A03 = (int) d;
        contextA00.getResources();
        c22652ApE.A04 = 6;
        c22652ApE.A01 = 12;
        c22652ApE.A02 = iA01;
        c22652ApE.A08 = c22648ApA;
        c22652ApE.A00 = i2;
        c22652ApE.A06 = fbUserSession;
        Ca1 ca12 = (Ca1) c271918dA002.get();
        ((InterfaceC88614Az) C272118f.A01(147528)).DDo(C0RG.A0N, C0RG.A01, new RunnableC22653ApF(ca12), "montage_homebase_voltron_prefetch");
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        c45131yYA0W.A01(c22652ApE);
        if (f > 0.0f) {
            C51502Pv c51502PvA00 = C2Pu.A00(new C44101wk(c44101wk));
            AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c44101wk);
            anonymousClass273A00.A0a(f);
            c51502PvA00.A05(anonymousClass273A00.A00);
            c2PuA01 = c51502PvA00.A01();
        } else {
            c2PuA01 = null;
        }
        return AbstractC22356AkH.A0O(c45131yYA0W, c2PuA01);
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C22650ApC c22650ApC = (C22650ApC) abstractC874845h;
                FbUserSession fbUserSession = this.A03;
                FbUserSession fbUserSession2 = c22650ApC.A03;
                if (fbUserSession != null) {
                    if (fbUserSession.equals(fbUserSession2)) {
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A01 == c22650ApC.A01) {
                    C44811xz c44811xz = this.A04;
                    C44811xz c44811xz2 = c22650ApC.A04;
                    if (c44811xz != null) {
                        if (!c44811xz.equals(c44811xz2)) {
                            return false;
                        }
                    } else if (c44811xz2 != null) {
                        return false;
                    }
                    EDW edw = this.A06;
                    EDW edw2 = c22650ApC.A06;
                    if (edw != null) {
                        if (!edw.equals(edw2)) {
                            return false;
                        }
                    } else if (edw2 != null) {
                        return false;
                    }
                    MigColorScheme migColorScheme = this.A09;
                    MigColorScheme migColorScheme2 = c22650ApC.A09;
                    if (migColorScheme != null) {
                        if (!migColorScheme.equals(migColorScheme2)) {
                            return false;
                        }
                    } else if (migColorScheme2 != null) {
                        return false;
                    }
                    C22487AmR c22487AmR = this.A07;
                    C22487AmR c22487AmR2 = c22650ApC.A07;
                    if (c22487AmR != null) {
                        if (!c22487AmR.equals(c22487AmR2)) {
                            return false;
                        }
                    } else if (c22487AmR2 != null) {
                        return false;
                    }
                    EAE eae = this.A08;
                    EAE eae2 = c22650ApC.A08;
                    if (eae != null) {
                        if (!eae.equals(eae2)) {
                            return false;
                        }
                    } else if (eae2 != null) {
                        return false;
                    }
                    Map map = this.A0A;
                    Map map2 = c22650ApC.A0A;
                    if (map != null) {
                        if (!map.equals(map2)) {
                            return false;
                        }
                    } else if (map2 != null) {
                        return false;
                    }
                    C22648ApA c22648ApA = this.A05;
                    C22648ApA c22648ApA2 = c22650ApC.A05;
                    if (c22648ApA != null) {
                        if (!c22648ApA.equals(c22648ApA2)) {
                            return false;
                        }
                    } else if (c22648ApA2 != null) {
                        return false;
                    }
                    if (Float.compare(this.A00, c22650ApC.A00) != 0 || this.A02 != c22650ApC.A02) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
