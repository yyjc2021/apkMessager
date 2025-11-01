package p000X;

import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.TZc */
/* loaded from: classes11.dex */
public final class C58604TZc implements InterfaceC60165UBv, U98, InterfaceC60164UBu {
    public int A00;
    public C42121sv A01;
    public Function2 A02;
    public boolean A03;
    public final C42121sv A04;
    public final C42121sv A05;
    public final C11000Sk A06;
    public final THR A07;
    public final TsZ A08;
    public final C58611TZk A09;
    public final Set A0B;
    public final C42121sv A0D;
    public final C2JQ A0E;
    public final C2JQ A0F;
    public final U5y A0G;
    public final C57093Sdk A0H;
    public final C56397S4r A0I;
    public final C56397S4r A0J;
    public final AtomicReference A0C = new AtomicReference(null);
    public final Object A0A = AnonymousClass001.A0S();

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d4  */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0Sj] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C58604TZc(U5y u5y, THR thr) {
        boolean z;
        this.A07 = thr;
        this.A0G = u5y;
        C2JQ c2jq = new C2JQ(6);
        C56377S3w c56377S3w = new C56377S3w(c2jq);
        c56377S3w.A00 = c2jq;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = c56377S3w;
        TsZ tsZ = new TsZ();
        if (thr.A0L()) {
            tsZ.A02();
        }
        boolean zA0N = thr.A0N();
        if (zA0N) {
            tsZ.A03();
        }
        this.A08 = tsZ;
        long[] jArr = AbstractC42111su.A00;
        this.A05 = new C42121sv(6);
        this.A0F = new C2JQ(6);
        this.A0E = new C2JQ(6);
        this.A04 = new C42121sv(6);
        C56397S4r c56397S4r = new C56397S4r();
        this.A0I = c56397S4r;
        C56397S4r c56397S4r2 = new C56397S4r();
        this.A0J = c56397S4r2;
        this.A0D = new C42121sv(6);
        this.A01 = new C42121sv(6);
        C57093Sdk c57093Sdk = new C57093Sdk();
        c57093Sdk.A00 = thr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0H = c57093Sdk;
        this.A09 = new C58611TZk();
        final C11000Sk c11000Sk = new C11000Sk();
        c11000Sk.A06 = u5y;
        c11000Sk.A08 = thr;
        c11000Sk.A0I = tsZ;
        c11000Sk.A0T = c56377S3w;
        c11000Sk.A0K = c56397S4r;
        c11000Sk.A0M = c56397S4r2;
        c11000Sk.A0A = c57093Sdk;
        c11000Sk.A09 = this;
        c11000Sk.A0R = AnonymousClass001.A0t();
        c11000Sk.A0C = new TH6();
        c11000Sk.A0S = AnonymousClass001.A0t();
        c11000Sk.A0B = new TH6();
        c11000Sk.A0F = S52.A00;
        c11000Sk.A0D = new TH6();
        c11000Sk.A02 = -1;
        if (!zA0N) {
            z = thr.A0L();
        }
        c11000Sk.A0b = z;
        c11000Sk.A07 = new U97() { // from class: X.0Sj
            @Override // p000X.U97
            public void APH() {
                C11000Sk c11000Sk2 = c11000Sk;
                c11000Sk2.A00--;
            }

            @Override // p000X.U97
            public void DBo() {
                c11000Sk.A00++;
            }
        };
        c11000Sk.A0Q = AnonymousClass001.A0t();
        THU thuA00 = tsZ.A00();
        thuA00.A0P();
        c11000Sk.A0G = thuA00;
        TsZ tsZ2 = new TsZ();
        if (zA0N) {
            tsZ2.A03();
        }
        if (thr.A0L()) {
            tsZ2.A02();
        }
        c11000Sk.A0H = tsZ2;
        TWI twiA01 = tsZ2.A01();
        twiA01.A0i(true);
        c11000Sk.A0J = twiA01;
        C56397S4r c56397S4r3 = c11000Sk.A0K;
        TUs tUs = new TUs();
        tUs.A04 = c11000Sk;
        tUs.A06 = c56397S4r3;
        tUs.A05 = new TH6();
        tUs.A07 = AnonymousClass001.A0t();
        tUs.A02 = -1;
        tUs.A00 = -1;
        tUs.A01 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c11000Sk.A0N = tUs;
        THU thuA002 = c11000Sk.A0H.A00();
        try {
            C57296Skj c57296SkjA0F = thuA002.A0F(0);
            thuA002.A0P();
            c11000Sk.A05 = c57296SkjA0F;
            c11000Sk.A0O = new C56398S4s();
            C59844Tyb c59844Tyb = new C59844Tyb();
            c59844Tyb.A00 = c11000Sk;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c11000Sk.A0P = c59844Tyb;
            InterfaceC09530Lf interfaceC09530LfA0B = thr.A0B();
            InterfaceC09530Lf interfaceC09530LfA0x = c11000Sk.A0x();
            c11000Sk.A0U = interfaceC09530LfA0B.plus(interfaceC09530LfA0x == null ? C0AR.A00 : interfaceC09530LfA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            thr.A0E(c11000Sk);
            this.A06 = c11000Sk;
            this.A02 = T8T.A01;
        } catch (Throwable th) {
            thuA002.A0P();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00() {
        boolean zA06;
        C42121sv c42121sv = this.A04;
        long[] jArr = c42121sv.A02;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((AbstractC56224RyX.A0N(j, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA09 = AbstractC56224RyX.A09(i, length);
                    for (int i2 = 0; i2 < iA09; i2++) {
                        if ((j & 255) < 128) {
                            int i3 = (i << 3) + i2;
                            Object obj = c42121sv.A04[i3];
                            if (obj instanceof C2JQ) {
                                C24750yX.A0K(obj, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                C2JQ c2jq = (C2JQ) obj;
                                Object[] objArr = c2jq.A03;
                                long[] jArr2 = c2jq.A02;
                                int length2 = jArr2.length - 2;
                                if (length2 >= 0) {
                                    int i4 = 0;
                                    while (true) {
                                        long j2 = jArr2[i4];
                                        if ((AbstractC56224RyX.A0N(j2, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int iA092 = AbstractC56224RyX.A09(i4, length2);
                                            for (int i5 = 0; i5 < iA092; i5++) {
                                                if ((j2 & 255) < 128) {
                                                    int i6 = (i4 << 3) + i5;
                                                    if (!this.A05.A06(objArr[i6])) {
                                                        c2jq.A07(i6);
                                                    }
                                                }
                                                j2 >>= 8;
                                            }
                                            if (iA092 != 8) {
                                                break;
                                            } else if (i4 == length2) {
                                                break;
                                            } else {
                                                i4++;
                                            }
                                        }
                                    }
                                }
                                zA06 = c2jq.A01;
                            } else {
                                C24750yX.A0K(obj, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                zA06 = this.A05.A06(obj);
                            }
                            if (!zA06) {
                                c42121sv.A09(i3);
                            }
                        }
                        j >>= 8;
                    }
                    if (iA09 != 8) {
                        break;
                    } else if (i == length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        C2JQ c2jq2 = this.A0E;
        if (c2jq2.A01 == 0) {
            return;
        }
        Object[] objArr2 = c2jq2.A03;
        long[] jArr3 = c2jq2.A02;
        int length3 = jArr3.length - 2;
        if (length3 < 0) {
            return;
        }
        int i7 = 0;
        while (true) {
            long j3 = jArr3[i7];
            if ((((j3 ^ (-1)) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int iA093 = AbstractC56224RyX.A09(i7, length3);
                for (int i8 = 0; i8 < iA093; i8++) {
                    if ((j3 & 255) < 128) {
                        int i9 = (i7 << 3) + i8;
                        if (((C58610TZj) objArr2[i9]).A03 == null) {
                            c2jq2.A07(i9);
                        }
                    }
                    j3 >>= 8;
                }
                if (iA093 != 8) {
                    return;
                }
            }
            if (i7 == length3) {
                return;
            } else {
                i7++;
            }
        }
    }

    public static final void A01(C58604TZc c58604TZc) {
        String strA0Z;
        AtomicReference atomicReference = c58604TZc.A0C;
        Object obj = AbstractC57751SuZ.A00;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                strA0Z = "pending composition has not been applied";
            } else {
                if (andSet instanceof Set) {
                    c58604TZc.A06((Set) andSet, true);
                    return;
                }
                if (andSet instanceof Object[]) {
                    for (Set set : (Set[]) andSet) {
                        c58604TZc.A06(set, true);
                    }
                    return;
                }
                strA0Z = AnonymousClass001.A0Z(atomicReference, "corrupt pendingModifications drain: ", AnonymousClass001.A0k());
            }
            AbstractC11020Sm.A0I(strA0Z);
            throw C0RU.createAndThrow();
        }
    }

    public static final void A02(C58604TZc c58604TZc) {
        AtomicReference atomicReference = c58604TZc.A0C;
        Object andSet = atomicReference.getAndSet(null);
        if (C24750yX.areEqual(andSet, AbstractC57751SuZ.A00)) {
            return;
        }
        if (andSet instanceof Set) {
            c58604TZc.A06((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            AbstractC11020Sm.A0I(andSet == null ? "calling recordModificationsOf and applyChanges concurrently is not supported" : AnonymousClass001.A0Z(atomicReference, "corrupt pendingModifications drain: ", AnonymousClass001.A0k()));
            throw C0RU.createAndThrow();
        }
        for (Set set : (Set[]) andSet) {
            c58604TZc.A06(set, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x013b A[Catch: all -> 0x016a, TryCatch #4 {all -> 0x016a, blocks: (B:129:0x0029, B:131:0x003a, B:133:0x0047, B:147:0x0085, B:149:0x0092, B:156:0x00bc, B:158:0x00c7, B:161:0x00dc, B:169:0x00f9, B:171:0x0104, B:173:0x0108, B:176:0x010f, B:177:0x0112, B:181:0x011e, B:189:0x0137, B:191:0x013b, B:182:0x0121, B:184:0x012c, B:186:0x0130, B:192:0x013e, B:196:0x014c, B:197:0x0150, B:205:0x0166, B:206:0x0169, B:130:0x0032), top: B:224:0x0029, outer: #1, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A03(C56397S4r c56397S4r) {
        C57296Skj c57296Skj;
        C57296Skj c57296Skj2;
        C58611TZk c58611TZk = this.A09;
        Set set = this.A0B;
        C11000Sk c11000Sk = this.A06;
        c58611TZk.A03(c11000Sk.A0x(), set);
        try {
            C56399S4t c56399S4t = c56397S4r.A00;
            if (c56399S4t.A02 != 0) {
                C0T6.A01("Compose:applyChanges", 782949260);
                try {
                    U5y u5y = this.A0G;
                    TWI twiA01 = this.A08.A01();
                    int i = 0;
                    try {
                        c56399S4t.A02(u5y, c58611TZk, twiA01, c11000Sk.A0x());
                        twiA01.A0i(true);
                        UCE uce = ((C58734Tbl) ((TZZ) u5y).A01).A0F;
                        if (uce != null) {
                            uce.C2t();
                        }
                        C0T6.A00(-2031735698);
                        c58611TZk.A02();
                        C59779TxW c59779TxW = c58611TZk.A07;
                        if (c59779TxW.A00 != 0) {
                            C0T6.A01("Compose:sideeffects", 782949260);
                            try {
                                Object[] objArr = c59779TxW.A01;
                                int i2 = c59779TxW.A00;
                                for (int i3 = 0; i3 < i2; i3++) {
                                    ((Function0) objArr[i3]).invoke();
                                }
                                c59779TxW.A08();
                                C0T6.A00(-2031735698);
                            } catch (Throwable th) {
                                C0T6.A00(-2031735698);
                                throw th;
                            }
                        }
                        if (this.A03) {
                            C0T6.A01("Compose:unobserve", 782949260);
                            this.A03 = false;
                            C42121sv c42121sv = this.A05;
                            long[] jArr = c42121sv.A02;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                while (true) {
                                    long j = jArr[i];
                                    if ((((j ^ (-1)) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int iA09 = AbstractC56224RyX.A09(i, length);
                                        for (int i4 = 0; i4 < iA09; i4++) {
                                            if ((j & 255) < 128) {
                                                int i5 = (i << 3) + i4;
                                                Object obj = c42121sv.A04[i5];
                                                if (obj instanceof C2JQ) {
                                                    C24750yX.A0K(obj, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                                    C2JQ c2jq = (C2JQ) obj;
                                                    Object[] objArr2 = c2jq.A03;
                                                    long[] jArr2 = c2jq.A02;
                                                    int length2 = jArr2.length - 2;
                                                    if (length2 >= 0) {
                                                        int i6 = 0;
                                                        while (true) {
                                                            long j2 = jArr2[i6];
                                                            if ((AbstractC56224RyX.A0N(j2, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                int iA092 = AbstractC56224RyX.A09(i6, length2);
                                                                for (int i7 = 0; i7 < iA092; i7++) {
                                                                    if ((j2 & 255) < 128) {
                                                                        int i8 = (i6 << 3) + i7;
                                                                        C58610TZj c58610TZj = (C58610TZj) objArr2[i8];
                                                                        if (c58610TZj.A05 == null || (c57296Skj2 = c58610TZj.A04) == null || !c57296Skj2.A01()) {
                                                                            c2jq.A07(i8);
                                                                        }
                                                                    }
                                                                    j2 >>= 8;
                                                                }
                                                                if (iA092 != 8) {
                                                                    break;
                                                                } else if (i6 == length2) {
                                                                    break;
                                                                } else {
                                                                    i6++;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    if (c2jq.A01 == 0) {
                                                        c42121sv.A09(i5);
                                                    }
                                                } else {
                                                    C24750yX.A0K(obj, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                                    C58610TZj c58610TZj2 = (C58610TZj) obj;
                                                    if (c58610TZj2.A05 == null || (c57296Skj = c58610TZj2.A04) == null || !c57296Skj.A01()) {
                                                    }
                                                }
                                            }
                                            j >>= 8;
                                        }
                                        if (iA09 != 8) {
                                            break;
                                        } else if (i == length) {
                                            break;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            A00();
                            C0T6.A00(-2031735698);
                        }
                        if (this.A0J.A00.A02 == 0) {
                            c58611TZk.A01();
                        }
                    } catch (Throwable th2) {
                        twiA01.A0i(false);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    C0T6.A00(-2031735698);
                    throw th3;
                }
            } else if (this.A0J.A00.A02 == 0) {
                c58611TZk.A01();
            }
        } catch (Throwable th4) {
            if (this.A0J.A00.A02 == 0) {
                c58611TZk.A01();
            }
            throw th4;
        } finally {
            c58611TZk.A00();
        }
    }

    private final void A04(Object obj) {
        Object objA04 = this.A05.A04(obj);
        if (objA04 == null) {
            return;
        }
        if (!(objA04 instanceof C2JQ)) {
            C58610TZj c58610TZj = (C58610TZj) objA04;
            U98 u98 = c58610TZj.A05;
            if ((u98 != null ? u98.BUW(c58610TZj, obj) : C0RG.A00) == C0RG.A0N) {
                AbstractC58544TNc.A01(this.A0D, obj, c58610TZj);
                return;
            }
            return;
        }
        AbstractC56240Ryp abstractC56240Ryp = (AbstractC56240Ryp) objA04;
        Object[] objArr = abstractC56240Ryp.A03;
        long[] jArr = abstractC56240Ryp.A02;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                for (int i2 = 0; i2 < iA06; i2++) {
                    if ((255 & j) < 128) {
                        C58610TZj c58610TZj2 = (C58610TZj) AbstractC56224RyX.A0g(objArr, i, i2);
                        U98 u982 = c58610TZj2.A05;
                        if ((u982 != null ? u982.BUW(c58610TZj2, obj) : C0RG.A00) == C0RG.A0N) {
                            AbstractC58544TNc.A01(this.A0D, obj, c58610TZj2);
                        }
                    }
                    j >>= 8;
                }
                if (iA06 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    private final void A05(Object obj, boolean z) {
        Object objA04 = this.A05.A04(obj);
        if (objA04 == null) {
            return;
        }
        if (!(objA04 instanceof C2JQ)) {
            C58610TZj c58610TZj = (C58610TZj) objA04;
            if (AbstractC58544TNc.A02(this.A0D, obj, c58610TZj)) {
                return;
            }
            U98 u98 = c58610TZj.A05;
            if ((u98 != null ? u98.BUW(c58610TZj, obj) : C0RG.A00) != C0RG.A00) {
                ((c58610TZj.A03 == null || z) ? this.A0F : this.A0E).A0C(c58610TZj);
                return;
            }
            return;
        }
        AbstractC56240Ryp abstractC56240Ryp = (AbstractC56240Ryp) objA04;
        Object[] objArr = abstractC56240Ryp.A03;
        long[] jArr = abstractC56240Ryp.A02;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                for (int i2 = 0; i2 < iA06; i2++) {
                    if ((255 & j) < 128) {
                        C58610TZj c58610TZj2 = (C58610TZj) AbstractC56224RyX.A0g(objArr, i, i2);
                        if (!AbstractC58544TNc.A02(this.A0D, obj, c58610TZj2)) {
                            U98 u982 = c58610TZj2.A05;
                            if ((u982 != null ? u982.BUW(c58610TZj2, obj) : C0RG.A00) != C0RG.A00) {
                                ((c58610TZj2.A03 == null || z) ? this.A0F : this.A0E).A0C(c58610TZj2);
                            }
                        }
                    }
                    j >>= 8;
                }
                if (iA06 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:260:0x00a5 A[EDGE_INSN: B:260:0x00a5->B:397:0x005a BREAK  A[LOOP:2: B:251:0x007b->B:261:0x00a7]] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0117 A[EDGE_INSN: B:290:0x0117->B:441:0x00ba BREAK  A[LOOP:13: B:281:0x00ee->B:291:0x0119]] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x02b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A06(Set set, boolean z) {
        int i;
        int i2;
        if (set instanceof C59780TxX) {
            AbstractC56240Ryp abstractC56240Ryp = ((C59780TxX) set).A00;
            Object[] objArr = abstractC56240Ryp.A03;
            long[] jArr = abstractC56240Ryp.A02;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j = jArr[i3];
                    if ((AbstractC56224RyX.A0N(j, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                        int iA09 = AbstractC56224RyX.A09(i3, length);
                        for (int i4 = 0; i4 < iA09; i4++) {
                            if ((j & 255) < 128) {
                                Object objA0g = AbstractC56224RyX.A0g(objArr, i3, i4);
                                if (objA0g instanceof C58610TZj) {
                                    C58610TZj c58610TZj = (C58610TZj) objA0g;
                                    U98 u98 = c58610TZj.A05;
                                    if (u98 != null) {
                                        u98.BUW(c58610TZj, null);
                                    }
                                } else {
                                    A05(objA0g, z);
                                    Object objA04 = this.A04.A04(objA0g);
                                    if (objA04 != null) {
                                        if (objA04 instanceof C2JQ) {
                                            AbstractC56240Ryp abstractC56240Ryp2 = (AbstractC56240Ryp) objA04;
                                            Object[] objArr2 = abstractC56240Ryp2.A03;
                                            long[] jArr2 = abstractC56240Ryp2.A02;
                                            int length2 = jArr2.length - 2;
                                            if (length2 >= 0) {
                                                while (true) {
                                                    long j2 = jArr2[i2];
                                                    if ((AbstractC56224RyX.A0N(j2, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int iA092 = AbstractC56224RyX.A09(i2, length2);
                                                        for (int i5 = 0; i5 < iA092; i5++) {
                                                            if ((j2 & 255) < 128) {
                                                                A05(AbstractC56224RyX.A0g(objArr2, i2, i5), z);
                                                            }
                                                            j2 >>= 8;
                                                        }
                                                        if (iA092 == 8) {
                                                            i2 = i2 != length2 ? i2 + 1 : 0;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            A05(objA04, z);
                                        }
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (iA09 != 8) {
                            break;
                        } else if (i3 == length) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
            }
        } else {
            for (Object obj : set) {
                if (obj instanceof C58610TZj) {
                    C58610TZj c58610TZj2 = (C58610TZj) obj;
                    U98 u982 = c58610TZj2.A05;
                    if (u982 != null) {
                        u982.BUW(c58610TZj2, null);
                    }
                } else {
                    A05(obj, z);
                    Object objA042 = this.A04.A04(obj);
                    if (objA042 != null) {
                        if (objA042 instanceof C2JQ) {
                            AbstractC56240Ryp abstractC56240Ryp3 = (AbstractC56240Ryp) objA042;
                            Object[] objArr3 = abstractC56240Ryp3.A03;
                            long[] jArr3 = abstractC56240Ryp3.A02;
                            int length3 = jArr3.length - 2;
                            if (length3 >= 0) {
                                while (true) {
                                    long j3 = jArr3[i];
                                    if ((((j3 ^ (-1)) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int iA093 = AbstractC56224RyX.A09(i, length3);
                                        for (int i6 = 0; i6 < iA093; i6++) {
                                            if ((j3 & 255) < 128) {
                                                A05(AbstractC56224RyX.A0g(objArr3, i, i6), z);
                                            }
                                            j3 >>= 8;
                                        }
                                        if (iA093 == 8) {
                                            i = i != length3 ? i + 1 : 0;
                                        }
                                    }
                                }
                            }
                        } else {
                            A05(objA042, z);
                        }
                    }
                }
            }
        }
        C2JQ c2jq = this.A0E;
        C2JQ c2jq2 = this.A0F;
        if (!z || c2jq.A01 == 0) {
            if (c2jq2.A01 != 0) {
                C42121sv c42121sv = this.A05;
                long[] jArr4 = c42121sv.A02;
                int length4 = jArr4.length - 2;
                if (length4 >= 0) {
                    int i7 = 0;
                    while (true) {
                        long j4 = jArr4[i7];
                        if ((((j4 ^ (-1)) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int iA094 = AbstractC56224RyX.A09(i7, length4);
                            for (int i8 = 0; i8 < iA094; i8++) {
                                if ((j4 & 255) < 128) {
                                    int i9 = (i7 << 3) + i8;
                                    Object obj2 = c42121sv.A04[i9];
                                    if (obj2 instanceof C2JQ) {
                                        C24750yX.A0K(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                        C2JQ c2jq3 = (C2JQ) obj2;
                                        Object[] objArr4 = c2jq3.A03;
                                        long[] jArr5 = c2jq3.A02;
                                        int length5 = jArr5.length - 2;
                                        if (length5 >= 0) {
                                            int i10 = 0;
                                            while (true) {
                                                long j5 = jArr5[i10];
                                                if ((AbstractC56224RyX.A0N(j5, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int iA095 = AbstractC56224RyX.A09(i10, length5);
                                                    for (int i11 = 0; i11 < iA095; i11++) {
                                                        if ((j5 & 255) < 128) {
                                                            int i12 = (i10 << 3) + i11;
                                                            if (c2jq2.A05(objArr4[i12])) {
                                                                c2jq3.A07(i12);
                                                            }
                                                        }
                                                        j5 >>= 8;
                                                    }
                                                    if (iA095 != 8) {
                                                        break;
                                                    } else if (i10 == length5) {
                                                        break;
                                                    } else {
                                                        i10++;
                                                    }
                                                }
                                            }
                                        }
                                        if (c2jq3.A01 == 0) {
                                            c42121sv.A09(i9);
                                        }
                                    } else {
                                        C24750yX.A0K(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                        if (c2jq2.A05(obj2)) {
                                        }
                                    }
                                }
                                j4 >>= 8;
                            }
                            if (iA094 != 8) {
                                break;
                            } else if (i7 == length4) {
                                break;
                            } else {
                                i7++;
                            }
                        }
                    }
                }
                A00();
                c2jq2.A06();
                return;
            }
            return;
        }
        C42121sv c42121sv2 = this.A05;
        long[] jArr6 = c42121sv2.A02;
        int length6 = jArr6.length - 2;
        if (length6 >= 0) {
            int i13 = 0;
            while (true) {
                long j6 = jArr6[i13];
                if ((((j6 ^ (-1)) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA096 = AbstractC56224RyX.A09(i13, length6);
                    for (int i14 = 0; i14 < iA096; i14++) {
                        if ((j6 & 255) < 128) {
                            int i15 = (i13 << 3) + i14;
                            Object obj3 = c42121sv2.A04[i15];
                            if (obj3 instanceof C2JQ) {
                                C24750yX.A0K(obj3, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                C2JQ c2jq4 = (C2JQ) obj3;
                                Object[] objArr5 = c2jq4.A03;
                                long[] jArr7 = c2jq4.A02;
                                int length7 = jArr7.length - 2;
                                if (length7 >= 0) {
                                    int i16 = 0;
                                    while (true) {
                                        long j7 = jArr7[i16];
                                        if ((AbstractC56224RyX.A0N(j7, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int iA097 = AbstractC56224RyX.A09(i16, length7);
                                            for (int i17 = 0; i17 < iA097; i17++) {
                                                if ((j7 & 255) < 128) {
                                                    int i18 = (i16 << 3) + i17;
                                                    Object obj4 = objArr5[i18];
                                                    if (c2jq.A05(obj4) || c2jq2.A05(obj4)) {
                                                        c2jq4.A07(i18);
                                                    }
                                                }
                                                j7 >>= 8;
                                            }
                                            if (iA097 != 8) {
                                                break;
                                            } else if (i16 == length7) {
                                                break;
                                            } else {
                                                i16++;
                                            }
                                        }
                                    }
                                }
                                if (c2jq4.A01 == 0) {
                                    c42121sv2.A09(i15);
                                }
                            } else {
                                C24750yX.A0K(obj3, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                if (c2jq.A05(obj3) || c2jq2.A05(obj3)) {
                                }
                            }
                        }
                        j6 >>= 8;
                    }
                    if (iA096 != 8) {
                        break;
                    } else if (i13 == length6) {
                        break;
                    } else {
                        i13++;
                    }
                }
            }
        }
        c2jq.A06();
        A00();
    }

    public final C57093Sdk A07() {
        return this.A0H;
    }

    public final TsZ A08() {
        return this.A08;
    }

    public final void A09() {
        synchronized (this.A0A) {
            AtomicReference atomicReference = this.A0C;
            Object andSet = atomicReference.getAndSet(C18170lm.A00);
            if (!C24750yX.areEqual(andSet, AbstractC57751SuZ.A00) && andSet != null) {
                if (andSet instanceof Set) {
                    A06((Set) andSet, false);
                } else {
                    if (!(andSet instanceof Object[])) {
                        AbstractC11020Sm.A0I(AnonymousClass001.A0Z(atomicReference, "corrupt pendingModifications drain: ", AnonymousClass001.A0k()));
                        throw C0RU.createAndThrow();
                    }
                    for (Set set : (Set[]) andSet) {
                        A06(set, false);
                    }
                }
            }
            C42121sv c42121sv = this.A01;
            this.A01 = AbstractC56237Ryl.A03();
            try {
                this.A06.A0z(c42121sv);
            } catch (Throwable th) {
                this.A01 = c42121sv;
                throw th;
            }
        }
    }

    @Override // p000X.InterfaceC60165UBv
    public void A3a() {
        this.A0C.set(null);
        this.A0I.A00.A01();
        this.A0J.A00.A01();
        Set set = this.A0B;
        if (set.isEmpty()) {
            return;
        }
        C58611TZk c58611TZk = this.A09;
        try {
            c58611TZk.A03(this.A06.A0x(), set);
            c58611TZk.A01();
        } finally {
            c58611TZk.A00();
        }
    }

    @Override // p000X.InterfaceC60165UBv
    public void A90() {
        synchronized (this.A0A) {
            try {
                A03(this.A0I);
                A02(this);
            } catch (Throwable th) {
                try {
                    Set set = this.A0B;
                    if (set.isEmpty()) {
                        throw th;
                    }
                    C58611TZk c58611TZk = this.A09;
                    try {
                        c58611TZk.A03(this.A06.A0x(), set);
                        c58611TZk.A01();
                        c58611TZk.A00();
                        throw th;
                    } catch (Throwable th2) {
                        c58611TZk.A00();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    A3a();
                    throw th3;
                }
            }
        }
    }

    @Override // p000X.InterfaceC60165UBv
    public void A98() {
        synchronized (this.A0A) {
            try {
                C56397S4r c56397S4r = this.A0J;
                if (c56397S4r.A00.A02 != 0) {
                    A03(c56397S4r);
                }
            } catch (Throwable th) {
                try {
                    Set set = this.A0B;
                    if (set.isEmpty()) {
                        throw th;
                    }
                    C58611TZk c58611TZk = this.A09;
                    try {
                        c58611TZk.A03(this.A06.A0x(), set);
                        c58611TZk.A01();
                        c58611TZk.A00();
                        throw th;
                    } catch (Throwable th2) {
                        c58611TZk.A00();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    A3a();
                    throw th3;
                }
            }
        }
    }

    @Override // p000X.InterfaceC60165UBv
    public void AEj() {
        C58611TZk c58611TZk;
        synchronized (this.A0A) {
            try {
                C11000Sk c11000Sk = this.A06;
                c11000Sk.A04 = null;
                Set set = this.A0B;
                if (!set.isEmpty()) {
                    c58611TZk = this.A09;
                    try {
                        c58611TZk.A03(c11000Sk.A0x(), set);
                        c58611TZk.A01();
                        c58611TZk.A00();
                    } finally {
                        c58611TZk.A00();
                    }
                }
            } catch (Throwable th) {
                try {
                    Set set2 = this.A0B;
                    if (set2.isEmpty()) {
                        throw th;
                    }
                    c58611TZk = this.A09;
                    try {
                        c58611TZk.A03(this.A06.A0x(), set2);
                        c58611TZk.A01();
                        c58611TZk.A00();
                        throw th;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } catch (Throwable th3) {
                    A3a();
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x00fb A[Catch: all -> 0x0110, EDGE_INSN: B:186:0x00fb->B:173:0x00fb BREAK  A[LOOP:0: B:155:0x00bc->B:169:0x00f3], EDGE_INSN: B:187:0x00fb->B:173:0x00fb BREAK  A[LOOP:0: B:155:0x00bc->B:169:0x00f3], TRY_LEAVE, TryCatch #0 {, blocks: (B:120:0x004a, B:122:0x0052, B:124:0x0056, B:126:0x005e, B:131:0x0074, B:128:0x0068, B:130:0x006e, B:132:0x0075, B:134:0x007b, B:136:0x007f, B:140:0x008a, B:144:0x0090, B:145:0x0098, B:147:0x009c, B:148:0x00a4, B:150:0x00ac, B:152:0x00b0, B:155:0x00bc, B:162:0x00dd, B:165:0x00e6, B:169:0x00f3, B:170:0x00f6, B:173:0x00fb), top: B:184:0x004a }] */
    @Override // p000X.U98
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Integer BUW(C58610TZj c58610TZj, Object obj) {
        boolean z;
        C57296Skj c57296Skj;
        if (AnonymousClass001.A1N(c58610TZj.A01 & 2)) {
            c58610TZj.A0D(true);
        }
        C57296Skj c57296Skj2 = c58610TZj.A04;
        if (c57296Skj2 != null && c57296Skj2.A01()) {
            TsZ tsZ = this.A08;
            ArrayList arrayList = tsZ.A05;
            int iA00 = AbstractC57374SmE.A00(arrayList, c57296Skj2.A00, tsZ.A00);
            if (iA00 >= 0) {
                boolean z2 = C24750yX.areEqual(arrayList.get(iA00), c57296Skj2);
                if (!z2) {
                    synchronized (this.A0A) {
                    }
                } else if (AnonymousClass001.A1S(c58610TZj.A06)) {
                    synchronized (this.A0A) {
                        C11000Sk c11000Sk = this.A06;
                        if (!c11000Sk.A0X || (c57296Skj = c58610TZj.A04) == null) {
                            z = false;
                        } else {
                            THU thu = c11000Sk.A0G;
                            if (thu.A07.A07) {
                                AbstractC11020Sm.A0H("Use active SlotWriter to determine anchor location instead");
                                throw C0RU.createAndThrow();
                            }
                            if (!c57296Skj.A01()) {
                                throw AnonymousClass001.A0L("Anchor refers to a group that was removed");
                            }
                            int i = c57296Skj.A00;
                            if (c11000Sk.A0X && i >= thu.A01) {
                                AbstractC11020Sm.A0E(c58610TZj, obj, c11000Sk.A0S, i);
                                z = true;
                            }
                        }
                        if (z) {
                            return C0RG.A0N;
                        }
                        if (obj != null && (obj instanceof UC0)) {
                            Object objA04 = this.A01.A04(c58610TZj);
                            if (objA04 == null) {
                                AbstractC58544TNc.A01(this.A01, c58610TZj, obj);
                            } else if (objA04 instanceof C2JQ) {
                                C2JQ c2jq = (C2JQ) objA04;
                                Object[] objArr = c2jq.A03;
                                long[] jArr = c2jq.A02;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i2 = 0;
                                    loop0: while (true) {
                                        long j = jArr[i2];
                                        if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int iA09 = AbstractC56224RyX.A09(i2, length);
                                            for (int i3 = 0; i3 < iA09; i3++) {
                                                if ((j & 255) < 128 && AbstractC56224RyX.A0g(objArr, i2, i3) == C58477TIh.A00) {
                                                    break loop0;
                                                }
                                                j >>= 8;
                                            }
                                            if (iA09 != 8) {
                                                break;
                                            }
                                            if (i2 == length) {
                                                break;
                                            }
                                            i2++;
                                        }
                                    }
                                    AbstractC58544TNc.A01(this.A01, c58610TZj, obj);
                                }
                            } else if (objA04 == C58477TIh.A00) {
                            }
                        } else {
                            this.A01.A0E(c58610TZj, C58477TIh.A00);
                        }
                        this.A07.A0G(this);
                        return c11000Sk.A0X ? C0RG.A0C : C0RG.A01;
                    }
                }
            }
        }
        return C0RG.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x00ac  */
    @Override // p000X.InterfaceC60165UBv, p000X.U98
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void ClX(Object obj) {
        C58610TZj c58610TZjA0w;
        C11000Sk c11000Sk = this.A06;
        if (c11000Sk.A00 > 0 || (c58610TZjA0w = c11000Sk.A0w()) == null) {
            return;
        }
        int i = c58610TZjA0w.A01 | 1;
        c58610TZjA0w.A01 = i;
        if ((i & 32) == 0) {
            C56375S3u c56375S3uA02 = c58610TZjA0w.A02;
            if (c56375S3uA02 == null) {
                c56375S3uA02 = C56375S3u.A02();
                c58610TZjA0w.A02 = c56375S3uA02;
            }
            int i2 = c58610TZjA0w.A00;
            int i3 = -1;
            int iA01 = C56375S3u.A01(c56375S3uA02, obj);
            if (iA01 < 0) {
                iA01 ^= -1;
            } else {
                i3 = c56375S3uA02.A02[iA01];
            }
            c56375S3uA02.A04[iA01] = obj;
            c56375S3uA02.A02[iA01] = i2;
            if (i3 == c58610TZjA0w.A00) {
                return;
            }
        }
        if (obj instanceof AbstractC58634Ta7) {
            ((AbstractC58634Ta7) obj).A04(1);
        }
        AbstractC58544TNc.A01(this.A05, obj, c58610TZjA0w);
        if (obj instanceof UC0) {
            UC0 uc0 = (UC0) obj;
            S5Z s5zAhv = uc0.Ahv();
            C42121sv c42121sv = this.A04;
            AbstractC58544TNc.A00(c42121sv, obj);
            THL thl = s5zAhv.A03;
            Object[] objArr = thl.A04;
            long[] jArr = thl.A03;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j = jArr[i4];
                    if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                        int iA09 = AbstractC56224RyX.A09(i4, length);
                        for (int i5 = 0; i5 < iA09; i5++) {
                            if ((255 & j) < 128) {
                                UA8 ua8 = (UA8) AbstractC56224RyX.A0g(objArr, i4, i5);
                                if (ua8 instanceof AbstractC58634Ta7) {
                                    ((AbstractC58634Ta7) ua8).A04(1);
                                }
                                AbstractC58544TNc.A01(c42121sv, ua8, obj);
                            }
                            j >>= 8;
                        }
                        if (iA09 != 8) {
                            break;
                        } else if (i4 == length) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
            }
            Object obj2 = s5zAhv.A04;
            C42121sv c42121sv2 = c58610TZjA0w.A03;
            if (c42121sv2 == null) {
                c42121sv2 = new C42121sv(6);
                c58610TZjA0w.A03 = c42121sv2;
            }
            c42121sv2.A0E(uc0, obj2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0053  */
    @Override // p000X.InterfaceC60165UBv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Clb(Object obj) {
        synchronized (this.A0A) {
            A04(obj);
            Object objA04 = this.A04.A04(obj);
            if (objA04 != null) {
                if (objA04 instanceof C2JQ) {
                    C2JQ c2jq = (C2JQ) objA04;
                    Object[] objArr = c2jq.A03;
                    long[] jArr = c2jq.A02;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i = 0;
                        while (true) {
                            long j = jArr[i];
                            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                                for (int i2 = 0; i2 < iA06; i2++) {
                                    if ((255 & j) < 128) {
                                        A04((UC0) AbstractC56224RyX.A0g(objArr, i, i2));
                                    }
                                    j >>= 8;
                                }
                                if (iA06 != 8) {
                                    break;
                                } else if (i == length) {
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                } else {
                    A04((UC0) objA04);
                }
            }
        }
    }

    @Override // p000X.U96
    public void Cxg(Function2 function2) {
        boolean z;
        synchronized (this.A0A) {
            z = true;
            if (this.A00 == 1) {
                this.A00 = 0;
            } else {
                z = false;
            }
        }
        int i = this.A00;
        if (i != 0) {
            throw AnonymousClass001.A0P(i != 1 ? i != 2 ? "The composition is disposed" : "A previous pausable composition for this composition was cancelled. This composition must be disposed." : "The composition should be activated before setting content.");
        }
        if (!z) {
            this.A02 = function2;
            this.A07.A0J(this, function2);
            return;
        }
        C11000Sk c11000Sk = this.A06;
        c11000Sk.A02 = 100;
        c11000Sk.A0a = true;
        this.A02 = function2;
        this.A07.A0J(this, function2);
        if (c11000Sk.A0X || c11000Sk.A02 != 100) {
            throw AnonymousClass001.A0L("Cannot disable reuse from root if it was caused by other groups");
        }
        c11000Sk.A02 = -1;
        c11000Sk.A0a = false;
    }

    @Override // p000X.InterfaceC60164UBu
    public void deactivate() {
        C58611TZk c58611TZk;
        synchronized (this.A0A) {
            TsZ tsZ = this.A08;
            boolean z = true;
            try {
                try {
                    if (tsZ.A00 <= 0) {
                        z = false;
                        if (!this.A0B.isEmpty()) {
                        }
                        this.A05.A0B();
                        this.A04.A0B();
                        this.A01.A0B();
                        this.A0I.A00.A01();
                        this.A0J.A00.A01();
                        C11000Sk c11000Sk = this.A06;
                        c11000Sk.A0Q.clear();
                        c11000Sk.A0S.clear();
                        c11000Sk.A0K.A00.A01();
                        c11000Sk.A04 = null;
                        this.A00 = 1;
                    }
                    c58611TZk.A03(this.A06.A0x(), this.A0B);
                    if (z) {
                        U5y u5y = this.A0G;
                        TWI twiA01 = tsZ.A01();
                        try {
                            twiA01.A0h(new C11010Sl(c58611TZk, twiA01), twiA01.A00);
                            twiA01.A0i(true);
                            UCE uce = ((C58734Tbl) ((TZZ) u5y).A01).A0F;
                            if (uce != null) {
                                uce.C2t();
                            }
                            c58611TZk.A02();
                        } catch (Throwable th) {
                            twiA01.A0i(false);
                            throw th;
                        }
                    }
                    c58611TZk.A01();
                    c58611TZk.A00();
                    this.A05.A0B();
                    this.A04.A0B();
                    this.A01.A0B();
                    this.A0I.A00.A01();
                    this.A0J.A00.A01();
                    C11000Sk c11000Sk2 = this.A06;
                    c11000Sk2.A0Q.clear();
                    c11000Sk2.A0S.clear();
                    c11000Sk2.A0K.A00.A01();
                    c11000Sk2.A04 = null;
                    this.A00 = 1;
                } catch (Throwable th2) {
                    c58611TZk.A00();
                    throw th2;
                }
                c58611TZk = this.A09;
            } finally {
                C0T6.A00(-2031735698);
            }
            C0T6.A01("Compose:deactivate", 782949260);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0032, code lost:
    
        if (r10.A0B.isEmpty() == false) goto L69;
     */
    @Override // p000X.U96
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void dispose() {
        synchronized (this.A0A) {
            C11000Sk c11000Sk = this.A06;
            if (c11000Sk.A0X) {
                throw AnonymousClass001.A0P("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
            }
            if (this.A00 != 3) {
                this.A00 = 3;
                this.A02 = T8T.A00;
                C56397S4r c56397S4r = c11000Sk.A0L;
                if (c56397S4r != null) {
                    A03(c56397S4r);
                }
                TsZ tsZ = this.A08;
                boolean z = tsZ.A00 > 0;
                C58611TZk c58611TZk = this.A09;
                try {
                    c58611TZk.A03(c11000Sk.A0x(), this.A0B);
                    if (z) {
                        U5y u5y = this.A0G;
                        TWI twiA01 = tsZ.A01();
                        try {
                            twiA01.A0h(new C264615g(c58611TZk, 0), twiA01.A00);
                            twiA01.A0X();
                            twiA01.A0i(true);
                            TZZ tzz = (TZZ) u5y;
                            tzz.A02.clear();
                            Object obj = tzz.A01;
                            tzz.A00 = obj;
                            ((C58734Tbl) obj).A0Q();
                            UCE uce = ((C58734Tbl) tzz.A01).A0F;
                            if (uce != null) {
                                uce.C2t();
                            }
                            c58611TZk.A02();
                        } catch (Throwable th) {
                            twiA01.A0i(false);
                            throw th;
                        }
                    }
                    c58611TZk.A01();
                    c58611TZk.A00();
                    C0T6.A01("Compose:Composer.dispose", 782949260);
                    try {
                        c11000Sk.A08.A0F(c11000Sk);
                        c11000Sk.A0Q.clear();
                        c11000Sk.A0S.clear();
                        c11000Sk.A0K.A00.A01();
                        c11000Sk.A04 = null;
                        TZZ tzz2 = (TZZ) c11000Sk.A06;
                        tzz2.A02.clear();
                        Object obj2 = tzz2.A01;
                        tzz2.A00 = obj2;
                        ((C58734Tbl) obj2).A0Q();
                        C0T6.A00(-2031735698);
                    } catch (Throwable th2) {
                        C0T6.A00(-2031735698);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    c58611TZk.A00();
                    throw th3;
                }
            }
        }
        this.A07.A0I(this);
    }
}
