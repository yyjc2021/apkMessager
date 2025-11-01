package p000X;

import androidx.compose.foundation.lazy.LazyListState;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikInternals;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TSP {
    public static int A00(InterfaceC10960Sg interfaceC10960Sg, int i) {
        interfaceC10960Sg.ARK();
        int i2 = i >> 3;
        return (i & 14) | DalvikInternals.IOPRIO_BACKGROUND | (i & 112) | (i & 896) | (i & 7168) | (458752 & i2) | (3670016 & i2) | (i2 & 29360128);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a3  */
    /* JADX WARN: Type inference failed for: r7v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(U7J u7j, InterfaceC60047U5h interfaceC60047U5h, U92 u92, UBB ubb, LazyListState lazyListState, InterfaceC10960Sg interfaceC10960Sg, U64 u64, UCC ucc, Function1 function1, int i, int i2, boolean z, boolean z2) {
        UBB ubb2;
        UBB ubb3;
        U7J u7jA00 = u7j;
        boolean z3 = z2;
        InterfaceC60047U5h interfaceC60047U5hA00 = interfaceC60047U5h;
        U64 u642 = u64;
        U92 u922 = u92;
        boolean z4 = z;
        TZB tzb = ubb;
        LazyListState lazyListState2 = lazyListState;
        UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(-1884325601);
        int i3 = i2 & 1;
        int iA03 = i3 != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, ucc2) | i : i;
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                int i4 = interfaceC10960Sg.AEg(lazyListState2) ? 32 : 16;
                iA03 |= i4;
            }
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            iA03 |= 384;
        } else if ((i & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A0D(interfaceC10960Sg, tzb);
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            iA03 |= 3072;
        } else if ((i & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0I(interfaceC10960Sg, z4);
        }
        if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            if ((i2 & 16) == 0) {
                boolean zAEg = interfaceC10960Sg.AEg(u922);
                int i7 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
                if (!zAEg) {
                    i7 = Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                }
                iA03 |= i7;
            }
        }
        int i8 = i2 & 32;
        int iA0G = 196608;
        if (i8 != 0) {
            iA03 |= iA0G;
        } else if ((i & 196608) == 0) {
            iA0G = AbstractC56226RyZ.A0G(interfaceC10960Sg, u642);
            iA03 |= iA0G;
        }
        if ((1572864 & i) == 0) {
            if ((i2 & 64) == 0) {
                boolean zAEg2 = interfaceC10960Sg.AEg(interfaceC60047U5hA00);
                int i9 = Constants.LOAD_RESULT_NEED_REOPTIMIZATION;
                if (!zAEg2) {
                    i9 = Constants.LOAD_RESULT_WITH_VDEX_ODEX;
                }
                iA03 |= i9;
            }
        }
        int i10 = i2 & 128;
        int iA0E = 12582912;
        if (i10 != 0) {
            iA03 |= iA0E;
        } else if ((i & 12582912) == 0) {
            iA0E = AbstractC56225RyY.A0E(interfaceC10960Sg.AEh(z3) ? 1 : 0);
            iA03 |= iA0E;
        }
        if ((100663296 & i) == 0) {
            if ((i2 & 256) == 0) {
                int i11 = interfaceC10960Sg.AEg(u7jA00) ? 67108864 : 33554432;
                iA03 |= i11;
            }
        }
        int iA07 = 805306368;
        if ((i2 & 512) != 0) {
            iA03 |= iA07;
        } else if ((i & 805306368) == 0) {
            iA07 = AbstractC56225RyY.A07(interfaceC10960Sg.AEi(function1) ? 1 : 0);
            iA03 |= iA07;
        }
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA03, AbstractC93754aD.A1U(306783379 & iA03, 306783378))) {
            interfaceC10960Sg.DBz();
            if ((i & 1) == 0 || interfaceC10960Sg.AjO()) {
                if (i3 != 0) {
                    ucc2 = UCC.A00;
                }
                if ((i2 & 2) != 0) {
                    C58709TbL c58709TbL = AbstractC57744SuS.A00;
                    Object[] objArr = new Object[0];
                    U9A u9a = LazyListState.A0O;
                    boolean zA1X = AbstractC50864Ofz.A1X(interfaceC10960Sg.AEe(0) ? 1 : 0) | (interfaceC10960Sg.AEe(0));
                    C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
                    Object objA0G = C11000Sk.A0G(c11000Sk);
                    if (zA1X || objA0G == C10950Sf.A00) {
                        objA0G = new C59815Ty7(3);
                        C11000Sk.A0n(c11000Sk, objA0G);
                    }
                    lazyListState2 = (LazyListState) AbstractC57380SmK.A00(interfaceC10960Sg, u9a, (Function0) objA0G, Arrays.copyOf(objArr, 0));
                    iA03 &= -113;
                }
                if (i5 != 0) {
                    tzb = new TZB();
                    tzb.A02 = 0.0f;
                    tzb.A03 = 0.0f;
                    tzb.A01 = 0.0f;
                    tzb.A00 = 0.0f;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                if (i6 != 0) {
                    z4 = false;
                }
                if ((i2 & 16) != 0) {
                    u922 = !z4 ? TRh.A01 : TRh.A00;
                    iA03 &= -57345;
                }
                if (i8 != 0) {
                    u642 = C58514TKj.A03;
                }
                if ((i2 & 64) != 0) {
                    interfaceC60047U5hA00 = AbstractC57356Slw.A00(interfaceC10960Sg);
                    iA03 &= -3670017;
                }
                if (i10 != 0) {
                    z3 = true;
                }
                ubb3 = tzb;
                if ((i2 & 256) != 0) {
                    u7jA00 = TIZ.A00(interfaceC10960Sg);
                    iA03 &= -234881025;
                    ubb3 = tzb;
                }
            } else {
                interfaceC10960Sg.DB8();
                if ((i2 & 2) != 0) {
                    iA03 &= -113;
                }
                if ((i2 & 16) != 0) {
                    iA03 &= -57345;
                }
                if ((i2 & 64) != 0) {
                    iA03 &= -3670017;
                }
                ubb3 = tzb;
                if ((i2 & 256) != 0) {
                    iA03 &= -234881025;
                    ubb3 = tzb;
                }
            }
            AbstractC57361Sm1.A00(u7jA00, interfaceC60047U5hA00, u922, null, ubb3, lazyListState2, interfaceC10960Sg, null, u642, ucc2, function1, 0, A00(interfaceC10960Sg, iA03), ((iA03 >> 12) & 112) | ((iA03 >> 6) & 896) | ((iA03 >> 18) & 7168), 1792, z4, false, z3);
            ubb2 = ubb3;
        } else {
            interfaceC10960Sg.DB8();
            ubb2 = tzb;
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59838TyU(u7jA00, interfaceC60047U5hA00, u922, ubb2, lazyListState2, u642, ucc2, function1, i, i2, 1, z4, z3));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a3  */
    /* JADX WARN: Type inference failed for: r7v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(U7J u7j, InterfaceC60047U5h interfaceC60047U5h, U93 u93, UBB ubb, LazyListState lazyListState, InterfaceC10960Sg interfaceC10960Sg, InterfaceC60084U7b interfaceC60084U7b, UCC ucc, Function1 function1, int i, int i2, boolean z, boolean z2) {
        UBB ubb2;
        UBB ubb3;
        U7J u7jA00 = u7j;
        boolean z3 = z2;
        InterfaceC60047U5h interfaceC60047U5hA00 = interfaceC60047U5h;
        InterfaceC60084U7b interfaceC60084U7b2 = interfaceC60084U7b;
        U93 u932 = u93;
        boolean z4 = z;
        TZB tzb = ubb;
        LazyListState lazyListState2 = lazyListState;
        UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(53695811);
        int i3 = i2 & 1;
        int iA03 = i3 != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, ucc2) | i : i;
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                int i4 = interfaceC10960Sg.AEg(lazyListState2) ? 32 : 16;
                iA03 |= i4;
            }
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            iA03 |= 384;
        } else if ((i & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A0D(interfaceC10960Sg, tzb);
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            iA03 |= 3072;
        } else if ((i & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0I(interfaceC10960Sg, z4);
        }
        if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            if ((i2 & 16) == 0) {
                boolean zAEg = interfaceC10960Sg.AEg(u932);
                int i7 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
                if (!zAEg) {
                    i7 = Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                }
                iA03 |= i7;
            }
        }
        int i8 = i2 & 32;
        int iA0G = 196608;
        if (i8 != 0) {
            iA03 |= iA0G;
        } else if ((i & 196608) == 0) {
            iA0G = AbstractC56226RyZ.A0G(interfaceC10960Sg, interfaceC60084U7b2);
            iA03 |= iA0G;
        }
        if ((1572864 & i) == 0) {
            if ((i2 & 64) == 0) {
                boolean zAEg2 = interfaceC10960Sg.AEg(interfaceC60047U5hA00);
                int i9 = Constants.LOAD_RESULT_NEED_REOPTIMIZATION;
                if (!zAEg2) {
                    i9 = Constants.LOAD_RESULT_WITH_VDEX_ODEX;
                }
                iA03 |= i9;
            }
        }
        int i10 = i2 & 128;
        int iA0E = 12582912;
        if (i10 != 0) {
            iA03 |= iA0E;
        } else if ((i & 12582912) == 0) {
            iA0E = AbstractC56225RyY.A0E(interfaceC10960Sg.AEh(z3) ? 1 : 0);
            iA03 |= iA0E;
        }
        if ((100663296 & i) == 0) {
            if ((i2 & 256) == 0) {
                int i11 = interfaceC10960Sg.AEg(u7jA00) ? 67108864 : 33554432;
                iA03 |= i11;
            }
        }
        int iA07 = 805306368;
        if ((i2 & 512) != 0) {
            iA03 |= iA07;
        } else if ((i & 805306368) == 0) {
            iA07 = AbstractC56225RyY.A07(interfaceC10960Sg.AEi(function1) ? 1 : 0);
            iA03 |= iA07;
        }
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA03, AbstractC93754aD.A1U(306783379 & iA03, 306783378))) {
            interfaceC10960Sg.DBz();
            if ((i & 1) == 0 || interfaceC10960Sg.AjO()) {
                if (i3 != 0) {
                    ucc2 = UCC.A00;
                }
                if ((i2 & 2) != 0) {
                    C58709TbL c58709TbL = AbstractC57744SuS.A00;
                    Object[] objArr = new Object[0];
                    U9A u9a = LazyListState.A0O;
                    boolean zA1X = AbstractC50864Ofz.A1X(interfaceC10960Sg.AEe(0) ? 1 : 0) | (interfaceC10960Sg.AEe(0));
                    C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
                    Object objA0G = C11000Sk.A0G(c11000Sk);
                    if (zA1X || objA0G == C10950Sf.A00) {
                        objA0G = new C59815Ty7(3);
                        C11000Sk.A0n(c11000Sk, objA0G);
                    }
                    lazyListState2 = (LazyListState) AbstractC57380SmK.A00(interfaceC10960Sg, u9a, (Function0) objA0G, Arrays.copyOf(objArr, 0));
                    iA03 &= -113;
                }
                if (i5 != 0) {
                    tzb = new TZB();
                    tzb.A02 = 0.0f;
                    tzb.A03 = 0.0f;
                    tzb.A01 = 0.0f;
                    tzb.A00 = 0.0f;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                if (i6 != 0) {
                    z4 = false;
                }
                if ((i2 & 16) != 0) {
                    u932 = !z4 ? TRh.A05 : TRh.A04;
                    iA03 &= -57345;
                }
                if (i8 != 0) {
                    interfaceC60084U7b2 = C58514TKj.A01;
                }
                if ((i2 & 64) != 0) {
                    interfaceC60047U5hA00 = AbstractC57356Slw.A00(interfaceC10960Sg);
                    iA03 &= -3670017;
                }
                if (i10 != 0) {
                    z3 = true;
                }
                ubb3 = tzb;
                if ((i2 & 256) != 0) {
                    u7jA00 = TIZ.A00(interfaceC10960Sg);
                    iA03 &= -234881025;
                    ubb3 = tzb;
                }
            } else {
                interfaceC10960Sg.DB8();
                if ((i2 & 2) != 0) {
                    iA03 &= -113;
                }
                if ((i2 & 16) != 0) {
                    iA03 &= -57345;
                }
                if ((i2 & 64) != 0) {
                    iA03 &= -3670017;
                }
                ubb3 = tzb;
                if ((i2 & 256) != 0) {
                    iA03 &= -234881025;
                    ubb3 = tzb;
                }
            }
            AbstractC57361Sm1.A00(u7jA00, interfaceC60047U5hA00, null, u932, ubb3, lazyListState2, interfaceC10960Sg, interfaceC60084U7b2, null, ucc2, function1, 0, A00(interfaceC10960Sg, iA03) | ((iA03 << 12) & 1879048192), ((iA03 >> 12) & 14) | ((iA03 >> 18) & 7168), 6400, z4, true, z3);
            ubb2 = ubb3;
        } else {
            interfaceC10960Sg.DB8();
            ubb2 = tzb;
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59838TyU(u7jA00, interfaceC60047U5hA00, u932, ubb2, lazyListState2, interfaceC60084U7b2, ucc2, function1, i, i2, 0, z4, z3));
        }
    }

    public static final void A03(InterfaceC10960Sg interfaceC10960Sg, Function1 function1) {
        A02(null, null, null, null, null, interfaceC10960Sg, null, null, function1, 0, 511, false, false);
    }
}
