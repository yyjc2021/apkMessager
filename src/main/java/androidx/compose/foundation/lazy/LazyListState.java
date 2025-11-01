package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.Snapshot;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC12100Xa;
import p000X.AbstractC42681u7;
import p000X.AbstractC57431SnA;
import p000X.AbstractC57744SuS;
import p000X.AbstractC58511TKg;
import p000X.AbstractC58634Ta7;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C07260Aa;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C22613AoX;
import p000X.C44832L7p;
import p000X.C4D0;
import p000X.C58319T9l;
import p000X.C58592TYp;
import p000X.C58601TYz;
import p000X.C58614TZn;
import p000X.C58616TZp;
import p000X.C58620TZt;
import p000X.C58632Ta5;
import p000X.C58709TbL;
import p000X.C58714TbR;
import p000X.C59765TxH;
import p000X.C59820TyC;
import p000X.C59821TyD;
import p000X.C59831TyN;
import p000X.C59832TyO;
import p000X.C59839TyV;
import p000X.EnumC39729Ity;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC60053U5n;
import p000X.InterfaceC60054U5o;
import p000X.InterfaceC60055U5p;
import p000X.InterfaceC60090U7k;
import p000X.InterfaceC60138UAd;
import p000X.InterfaceC60160UBq;
import p000X.InterfaceC60178UCi;
import p000X.InterfaceC880948m;
import p000X.S40;
import p000X.TBW;
import p000X.TDQ;
import p000X.TRp;
import p000X.TS9;
import p000X.TUt;
import p000X.TZG;
import p000X.TZH;
import p000X.TZO;
import p000X.U7N;
import p000X.U94;
import p000X.U9A;
import p000X.UC6;

/* loaded from: classes11.dex */
public final class LazyListState implements InterfaceC60138UAd {
    public static final U9A A0O;
    public float A00;
    public C58709TbL A01;
    public InterfaceC60090U7k A02;
    public boolean A03;
    public boolean A04;
    public int A05;
    public boolean A06;
    public final InterfaceC60160UBq A07;
    public final InterfaceC60055U5p A08;
    public final TRp A09;
    public final AwaitFirstLayoutModifier A0A;
    public final C58319T9l A0B;
    public final TS9 A0C;
    public final C59765TxH A0D;
    public final TDQ A0E;
    public final TBW A0F;
    public final MutableState A0G;
    public final MutableState A0H;
    public final MutableState A0I;
    public final MutableState A0J;
    public final MutableState A0K;
    public final UC6 A0L;
    public final InterfaceC60138UAd A0M;
    public final U7N A0N;

    static {
        C59839TyV c59839TyV = new C59839TyV(2);
        C59820TyC c59820TyC = new C59820TyC(33);
        C59832TyO c59832TyO = new C59832TyO(c59839TyV, 6);
        C07260Aa.A04(c59820TyC, 1);
        A0O = new C58632Ta5(c59820TyC, c59832TyO);
    }

    public LazyListState(InterfaceC60055U5p interfaceC60055U5p, int i, int i2) {
        this.A08 = interfaceC60055U5p;
        this.A09 = new TRp(i, i2);
        C58709TbL c58709TbL = AbstractC57744SuS.A00;
        C58614TZn c58614TZn = C58614TZn.A00;
        this.A0I = AbstractC58634Ta7.A02(c58614TZn, c58709TbL, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.neverEqualPolicy>");
        this.A07 = new C58601TYz();
        this.A0M = new C58592TYp(C59831TyN.A00(this, 13));
        this.A06 = true;
        this.A0L = new C58714TbR(this);
        this.A0A = new AwaitFirstLayoutModifier();
        this.A0C = new TS9();
        this.A0B = new C58319T9l();
        C59821TyD c59821TyD = new C59821TyD(i, 0, this);
        TDQ tdq = new TDQ();
        tdq.A04 = c59821TyD;
        this.A0E = tdq;
        this.A0N = new TZG(this);
        this.A0D = new C59765TxH();
        C0Es c0Es = C0Es.A00;
        this.A0J = AbstractC58634Ta7.A02(c58614TZn, c0Es, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.neverEqualPolicy>");
        C58616TZp c58616TZp = C58616TZp.A00;
        this.A0H = AbstractC58634Ta7.A02(c58616TZp, false, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
        this.A0G = AbstractC58634Ta7.A02(c58616TZp, false, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
        this.A0K = AbstractC58634Ta7.A02(c58614TZn, c0Es, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.neverEqualPolicy>");
        this.A0F = new TBW();
    }

    public static final void A00(InterfaceC60054U5o interfaceC60054U5o, LazyListState lazyListState, float f) {
        boolean zA1S;
        int iA00;
        int i;
        U94 u94;
        if (lazyListState.A06) {
            InterfaceC60055U5p interfaceC60055U5p = lazyListState.A08;
            U7N u7n = lazyListState.A0N;
            TZH tzh = (TZH) interfaceC60055U5p;
            C58709TbL c58709TbL = (C58709TbL) interfaceC60054U5o;
            List list = c58709TbL.A0D;
            if (!list.isEmpty() && (iA00 = TZH.A00(interfaceC60054U5o, (zA1S = AbstractC93754aD.A1S((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)))))) >= 0 && iA00 < c58709TbL.A05) {
                if (iA00 != tzh.A01) {
                    if (tzh.A05 != zA1S) {
                        tzh.A01 = -1;
                        U94 u942 = tzh.A04;
                        if (u942 != null) {
                            u942.cancel();
                        }
                        tzh.A04 = null;
                    }
                    tzh.A05 = zA1S;
                    tzh.A01 = iA00;
                    tzh.A04 = u7n.Cu3(iA00);
                }
                if (zA1S) {
                    TZO tzo = (TZO) ((InterfaceC60053U5n) AbstractC12100Xa.A0W(list));
                    i = ((((tzo.A04 + tzo.A05) + c58709TbL.A04) - c58709TbL.A06) > (-f) ? 1 : ((((tzo.A04 + tzo.A05) + c58709TbL.A04) - c58709TbL.A06) == (-f) ? 0 : -1));
                } else {
                    i = ((c58709TbL.A07 - ((TZO) ((InterfaceC60053U5n) AbstractC12100Xa.A0U(list))).A04) > f ? 1 : ((c58709TbL.A07 - ((TZO) ((InterfaceC60053U5n) AbstractC12100Xa.A0U(list))).A04) == f ? 0 : -1));
                }
                if (i < 0 && (u94 = tzh.A04) != null) {
                    u94.BiD();
                }
            }
            tzh.A00 = f;
        }
    }

    public static final void A01(C58709TbL c58709TbL, LazyListState lazyListState, boolean z, boolean z2) {
        int iA00;
        Snapshot snapshotA02;
        Function1 function1A07;
        Snapshot snapshotA03;
        TZO tzo;
        TDQ tdq = lazyListState.A0E;
        List list = c58709TbL.A0D;
        tdq.A00 = list.size();
        if (z) {
            lazyListState.A04 = true;
        } else if (lazyListState.A04) {
            lazyListState.A01 = c58709TbL;
            snapshotA02 = TUt.A02();
            function1A07 = snapshotA02 != null ? snapshotA02.A07() : null;
            snapshotA03 = TUt.A03(snapshotA02);
            try {
                TBW tbw = lazyListState.A0F;
                if (C58620TZt.A00(tbw.A00) != 0.0f && (tzo = c58709TbL.A0A) != null) {
                    int i = tzo.A01;
                    TRp tRp = lazyListState.A09;
                    if (i == tRp.A03.Atu() && c58709TbL.A03 == tRp.A04.Atu()) {
                        InterfaceC880948m interfaceC880948m = tbw.A01;
                        if (interfaceC880948m != null) {
                            interfaceC880948m.ADv(null);
                        }
                        tbw.A00 = new C58620TZt(null, AbstractC58511TKg.A02, Float.valueOf(0.0f), Long.MIN_VALUE, Long.MIN_VALUE, false);
                    }
                }
                return;
            } finally {
            }
        }
        TZO tzo2 = c58709TbL.A0A;
        MutableState.A01(lazyListState.A0G, ((tzo2 == null || tzo2.A01 == 0) && c58709TbL.A03 == 0) ? false : true);
        MutableState.A01(lazyListState.A0H, c58709TbL.A0F);
        lazyListState.A00 -= c58709TbL.A00;
        lazyListState.A0I.D60(c58709TbL);
        if (z2) {
            TRp tRp2 = lazyListState.A09;
            int i2 = c58709TbL.A03;
            if (i2 < 0.0f) {
                throw AnonymousClass001.A0P("scrollOffset should be non-negative");
            }
            tRp2.A04.D0D(i2);
        } else {
            TZO tzo3 = (TZO) AbstractC12100Xa.A0V(list);
            TZO tzo4 = (TZO) AbstractC12100Xa.A0X(list);
            AbstractC57431SnA.A00("firstVisibleItem:index", tzo3 != null ? tzo3.A01 : -1L);
            AbstractC57431SnA.A00("lastVisibleItem:index", tzo4 != null ? tzo4.A01 : -1L);
            TRp tRp3 = lazyListState.A09;
            tRp3.A00 = tzo2 != null ? tzo2.A0E : null;
            if (tRp3.A01 || c58709TbL.A05 > 0) {
                tRp3.A01 = true;
                int i3 = c58709TbL.A03;
                if (i3 < 0.0f) {
                    throw AnonymousClass001.A0P("scrollOffset should be non-negative");
                }
                TRp.A00(tRp3, tzo2 != null ? tzo2.A01 : 0, i3);
            }
            if (lazyListState.A06) {
                InterfaceC60055U5p interfaceC60055U5p = lazyListState.A08;
                U7N u7n = lazyListState.A0N;
                TZH tzh = (TZH) interfaceC60055U5p;
                int i4 = tzh.A01;
                boolean z3 = tzh.A05;
                if (i4 != -1 && !list.isEmpty() && i4 != TZH.A00(c58709TbL, z3)) {
                    tzh.A01 = -1;
                    U94 u94 = tzh.A04;
                    if (u94 != null) {
                        u94.cancel();
                    }
                    tzh.A04 = null;
                }
                int i5 = c58709TbL.A05;
                int i6 = tzh.A03;
                if (i6 != -1 && tzh.A00 != 0.0f && i6 != i5 && !list.isEmpty() && (iA00 = TZH.A00(c58709TbL, AbstractC93754aD.A1S((tzh.A00 > 0.0f ? 1 : (tzh.A00 == 0.0f ? 0 : -1))))) >= 0 && iA00 < i5) {
                    tzh.A01 = iA00;
                    tzh.A04 = u7n.Cu3(iA00);
                }
                tzh.A03 = i5;
            }
        }
        if (z) {
            TBW tbw2 = lazyListState.A0F;
            float f = c58709TbL.A01;
            InterfaceC60178UCi interfaceC60178UCi = c58709TbL.A0C;
            C4D0 c4d0 = c58709TbL.A0E;
            if (f > interfaceC60178UCi.DFA(1.0f)) {
                snapshotA02 = TUt.A02();
                function1A07 = snapshotA02 != null ? snapshotA02.A07() : null;
                snapshotA03 = TUt.A03(snapshotA02);
                try {
                    float fA00 = C58620TZt.A00(tbw2.A00);
                    InterfaceC880948m interfaceC880948m2 = tbw2.A01;
                    if (interfaceC880948m2 != null) {
                        interfaceC880948m2.ADv(null);
                    }
                    C58620TZt c58620TZt = tbw2.A00;
                    boolean z4 = c58620TZt.A03;
                    if (z4) {
                        tbw2.A00 = new C58620TZt(S40.A00(((S40) c58620TZt.A02).A00), c58620TZt.A04, Float.valueOf(fA00 - f), c58620TZt.A01, c58620TZt.A00, z4);
                    } else {
                        tbw2.A00 = new C58620TZt(null, AbstractC58511TKg.A02, Float.valueOf(-f), Long.MIN_VALUE, Long.MIN_VALUE, false);
                    }
                    tbw2.A01 = AbstractC42681u7.A02(null, null, new C44832L7p(tbw2, null, 19), c4d0, 3);
                } finally {
                }
            }
        }
        lazyListState.A05++;
    }

    @Override // p000X.InterfaceC60138UAd
    public float AP0(float f) {
        return this.A0M.AP0(f);
    }

    @Override // p000X.InterfaceC60138UAd
    public boolean Adp() {
        return MutableState.A02(this.A0G);
    }

    @Override // p000X.InterfaceC60138UAd
    public boolean Adq() {
        return MutableState.A02(this.A0H);
    }

    @Override // p000X.InterfaceC60138UAd
    public boolean Bax() {
        return this.A0M.Bax();
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0055  */
    @Override // p000X.InterfaceC60138UAd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object Cu8(EnumC39729Ity enumC39729Ity, InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        C22613AoX c22613AoX;
        if (C22613AoX.A03(1, interfaceC09350Kg)) {
            c22613AoX = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoX.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoX.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoX = new C22613AoX(this, interfaceC09350Kg, 1);
            }
        }
        Object obj = c22613AoX.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoX.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            AwaitFirstLayoutModifier awaitFirstLayoutModifier = this.A0A;
            c22613AoX.A01 = enumC39729Ity;
            c22613AoX.A02 = function2;
            c22613AoX.A00 = 1;
            if (awaitFirstLayoutModifier.A00(c22613AoX) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C0Es.A00;
            }
            function2 = (Function2) c22613AoX.A02;
            enumC39729Ity = (EnumC39729Ity) c22613AoX.A01;
            C0AX.A01(obj);
        }
        InterfaceC60138UAd interfaceC60138UAd = this.A0M;
        c22613AoX.A01 = null;
        c22613AoX.A02 = null;
        c22613AoX.A00 = 2;
        if (interfaceC60138UAd.Cu8(enumC39729Ity, c22613AoX, function2) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    public LazyListState() {
        this(TZH.A01(), 0, 0);
    }
}
